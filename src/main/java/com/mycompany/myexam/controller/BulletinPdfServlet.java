/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** Generation et telechargement securises des bulletins PDF. Aucun fichier n'est expose sous webapp. */
@WebServlet(name = "BulletinPdfServlet", urlPatterns = {"/bulletins"})
public class BulletinPdfServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Charset WIN = Charset.forName("windows-1252");

    @Override protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long etablissement = autoriser(req, resp);
        if (etablissement == null) return;
        if (!"telecharger".equals(req.getParameter("action"))) {
            resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "Utilisez POST pour generer un bulletin."); return;
        }
        try { telecharger(req, resp, etablissement.longValue()); }
        catch (Exception ex) {
            getServletContext().log("Erreur de telechargement du bulletin MYEXAM", ex);
            if (!resp.isCommitted()) resp.sendError(500, "Impossible de telecharger le bulletin.");
        }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long etablissement = autoriser(req, resp);
        if (etablissement == null) return;
        HttpSession session = req.getSession(false);
        Object attendu = session.getAttribute("bulletinCsrfToken");
        String recu = req.getParameter("csrfToken");
        if (attendu == null || recu == null || !attendu.toString().equals(recu)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Jeton de securite invalide. Rechargez la page et reessayez."); return;
        }
        if (!"generer".equals(req.getParameter("action"))) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action de generation inconnue."); return;
        }
        try { generer(req, resp, etablissement.longValue()); }
        catch (IllegalArgumentException ex) { resp.sendError(400, ex.getMessage()); }
        catch (Exception ex) {
            getServletContext().log("Erreur de generation du bulletin MYEXAM", ex);
            if (!resp.isCommitted()) resp.sendError(500, "Impossible de generer le bulletin. Verifiez les donnees et reessayez.");
        }
    }

    private Long autoriser(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("idUtilisateurConnecte") == null) {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Session expiree. Reconnectez-vous."); return null;
        }
        String role = String.valueOf(session.getAttribute("roleConnecte"));
        if (!"ADMINISTRATEUR".equals(role) && !"RESPONSABLE".equals(role)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acces reserve au personnel autorise."); return null;
        }
        Object etab = session.getAttribute("idEtablissementConnecte");
        if (!(etab instanceof Number)) { resp.sendError(403, "Etablissement de session introuvable."); return null; }
        return ((Number) etab).longValue();
    }

    private DataSource dataSource() throws Exception {
        return (DataSource) new InitialContext().lookup("java:/jdbc/MyExamDS");
    }

    private void generer(HttpServletRequest req, HttpServletResponse resp, long etablissement) throws Exception {
        long inscription = positive(req.getParameter("inscription"), "Inscription");
        long semestre = positive(req.getParameter("semestre"), "Semestre");
        Path directory = storageDirectory();
        Path generated = null;
        long generatedBulletinId = -1L;
        try (Connection c = dataSource().getConnection()) {
            c.setAutoCommit(false);
            try {
                // Verrouille l'inscription pendant la creation du bulletin afin d'eviter deux memes numeros concurrents.
                try (PreparedStatement lock=c.prepareStatement(
                    "SELECT i.id_inscription FROM inscription i JOIN classe cl ON cl.id_classe=i.id_classe " +
                    "JOIN filiere f ON f.id_filiere=cl.id_filiere WHERE i.id_inscription=? " +
                    "AND i.statut<>'ANNULEE' AND f.id_etablissement=? FOR UPDATE OF i")) {
                    lock.setLong(1,inscription); lock.setLong(2,etablissement);
                    try(ResultSet rs=lock.executeQuery()){if(!rs.next())throw new IllegalArgumentException("Cette inscription n'est pas accessible dans votre etablissement.");}
                }
                long idVersion;
                String studentName;
                String matricule;
                String className;
                String year;
                String semesterName;
                int calculationVersion;
                Timestamp calculationDate;
                Object[] summary;
                try (PreparedStatement ps = c.prepareStatement(
                    "SELECT vc.id_version_calcul,vc.numero_version,vc.date_calcul,et.matricule,u.prenom,u.nom,c.libelle,aa.libelle,s.libelle, " +
                    "rs.moyenne,rs.credits_totaux,rs.credits_acquis,rs.statut_validation " +
                    "FROM version_calcul vc JOIN inscription i ON i.id_inscription=vc.id_inscription " +
                    "JOIN etudiant et ON et.id_etudiant=i.id_etudiant JOIN utilisateur u ON u.id_utilisateur=et.id_utilisateur " +
                    "JOIN classe c ON c.id_classe=i.id_classe JOIN filiere f ON f.id_filiere=c.id_filiere " +
                    "JOIN annee_academique aa ON aa.id_annee=i.id_annee JOIN semestre s ON s.id_semestre=vc.id_semestre " +
                    "JOIN resultat_semestre rs ON rs.id_version_calcul=vc.id_version_calcul AND rs.id_semestre=vc.id_semestre " +
                    "WHERE vc.id_inscription=? AND vc.id_semestre=? AND vc.statut='COURANTE' AND f.id_etablissement=?")) {
                    ps.setLong(1, inscription); ps.setLong(2, semestre); ps.setLong(3, etablissement);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new IllegalArgumentException("Aucun calcul courant n'existe pour cette inscription et ce semestre. Lancez d'abord le calcul académique.");
                        idVersion=rs.getLong(1); calculationVersion=rs.getInt(2); calculationDate=rs.getTimestamp(3);
                        matricule=rs.getString(4); studentName=rs.getString(5)+" "+rs.getString(6); className=rs.getString(7);
                        year=rs.getString(8); semesterName=rs.getString(9);
                        summary=new Object[]{rs.getBigDecimal(10),rs.getBigDecimal(11),rs.getBigDecimal(12),rs.getString(13)};
                        if ("NON_EVALUE".equals(String.valueOf(summary[3])))
                            throw new IllegalArgumentException("Aucun resultat evalue n'est disponible pour produire ce bulletin.");
                    }
                }
                int bulletinVersion;
                try (PreparedStatement ps=c.prepareStatement("SELECT COALESCE(MAX(version),0)+1 FROM bulletin WHERE id_inscription=? AND id_semestre=?")) {
                    ps.setLong(1,inscription); ps.setLong(2,semestre); try(ResultSet rs=ps.executeQuery()){rs.next();bulletinVersion=rs.getInt(1);}
                }
                List<String> lines = new ArrayList<>();
                lines.add("MYEXAM - RELEVE DE NOTES");
                lines.add("Etablissement : " + establishmentName(c, etablissement));
                lines.add("Etudiant : " + studentName + "    Matricule : " + matricule);
                lines.add("Classe : " + className + "    Annee academique : " + year);
                lines.add("Periode : " + semesterName + "    Bulletin version : " + bulletinVersion);
                lines.add("Version du calcul : " + calculationVersion + "    Date : " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(calculationDate));
                lines.add(""); lines.add("RESULTATS PAR MATIERE");
                lines.add("Matiere | Unite d'enseignement | Credits | Moyenne /20 | Statut");
                lines.add("--------------------------------------------------------------------------");
                try (PreparedStatement ps=c.prepareStatement(
                    "SELECT m.libelle,ue.libelle,um.credits,rm.moyenne_finale,rm.statut_validation " +
                    "FROM resultat_matiere rm JOIN ue_matiere um ON um.id_ue_matiere=rm.id_ue_matiere " +
                    "JOIN matiere m ON m.id_matiere=um.id_matiere JOIN programme_ue pu ON pu.id_programme_ue=um.id_programme_ue " +
                    "JOIN unite_enseignement ue ON ue.id_ue=pu.id_ue " +
                    "WHERE rm.id_version_calcul=? ORDER BY ue.libelle,m.libelle")) {
                    ps.setLong(1,idVersion); try(ResultSet rs=ps.executeQuery()) {
                        while(rs.next()) lines.add(trim(rs.getString(1),25)+" | "+trim(rs.getString(2),24)+" | "+rs.getBigDecimal(3)+" | "+rs.getBigDecimal(4)+" | "+rs.getString(5));
                    }
                }
                lines.add(""); lines.add("RESULTATS PAR UNITE D'ENSEIGNEMENT");
                lines.add("Unite d'enseignement | Moyenne /20 | Credits acquis / totaux | Statut");
                lines.add("--------------------------------------------------------------------------");
                try (PreparedStatement ps=c.prepareStatement(
                    "SELECT ue.libelle,ru.moyenne,ru.credits_acquis,ru.credits_totaux,ru.statut_validation " +
                    "FROM resultat_ue ru JOIN programme_ue pu ON pu.id_programme_ue=ru.id_programme_ue " +
                    "JOIN unite_enseignement ue ON ue.id_ue=pu.id_ue WHERE ru.id_version_calcul=? ORDER BY ue.libelle")) {
                    ps.setLong(1,idVersion); try(ResultSet rs=ps.executeQuery()) {
                        while(rs.next()) lines.add(trim(rs.getString(1),28)+" | "+rs.getBigDecimal(2)+" | "+rs.getBigDecimal(3)+" / "+rs.getBigDecimal(4)+" | "+rs.getString(5));
                    }
                }
                lines.add(""); lines.add("SYNTHESE SEMESTRIELLE");
                lines.add("Moyenne generale : "+summary[0]+" / 20");
                lines.add("Credits acquis : "+summary[2]+" / "+summary[1]);
                lines.add("Resultat : "+summary[3]);
                // La decision du conseil est affichee si elle existe pour cette inscription.
                try (PreparedStatement ps=c.prepareStatement(
                    "SELECT dc.decision,COALESCE(dc.observation,''),dc.date_decision FROM decision_conseil dc " +
                    "WHERE dc.id_inscription=? AND (SELECT numero FROM semestre WHERE id_semestre=?)=(SELECT MAX(numero) FROM semestre) " +
                    "ORDER BY dc.date_decision DESC,dc.id_decision DESC LIMIT 1")) {
                    ps.setLong(1,inscription); ps.setLong(2,semestre); try(ResultSet rs=ps.executeQuery()) {
                        if(rs.next()) { lines.add(""); lines.add("DECISION DU CONSEIL DES PROFESSEURS");
                            lines.add("Decision : "+rs.getString(1)); lines.add("Date : "+rs.getDate(3));
                            if(rs.getString(2)!=null&&!rs.getString(2).isBlank()) lines.add("Observation : "+rs.getString(2)); }
                    }
                }
                lines.add(""); lines.add("Document genere automatiquement par MYEXAM.");
                byte[] pdf=SimplePdf.create(lines);
                generated=directory.resolve("bulletin-"+inscription+"-"+semestre+"-v"+bulletinVersion+"-"+System.nanoTime()+".pdf");
                Files.write(generated,pdf);
                try(PreparedStatement ps=c.prepareStatement(
                    "INSERT INTO bulletin(date_generation,chemin_fichier,version,statut,id_inscription,id_semestre,id_version_calcul) " +
                    "VALUES(CURRENT_TIMESTAMP,?,?,'VALIDE',?,?,?) RETURNING id_bulletin")) {
                    ps.setString(1,generated.toAbsolutePath().toString()); ps.setInt(2,bulletinVersion);
                    ps.setLong(3,inscription); ps.setLong(4,semestre); ps.setLong(5,idVersion);
                    try(ResultSet rs=ps.executeQuery()){rs.next();generatedBulletinId=rs.getLong(1);}
                }
                c.commit();
            } catch(Exception ex) {
                c.rollback(); if(generated!=null) Files.deleteIfExists(generated); throw ex;
            } finally { c.setAutoCommit(true); }
        }
        telechargerParId(generatedBulletinId,resp,etablissement);
    }

    private void telecharger(HttpServletRequest req,HttpServletResponse resp,long etablissement) throws Exception {
        telechargerParId(positive(req.getParameter("id"),"Bulletin"),resp,etablissement);
    }

    private void telechargerParId(long id,HttpServletResponse resp,long etablissement) throws Exception {
        try(Connection c=dataSource().getConnection(); PreparedStatement ps=c.prepareStatement(
            "SELECT b.chemin_fichier,et.matricule,u.prenom,u.nom,b.version FROM bulletin b " +
            "JOIN inscription i ON i.id_inscription=b.id_inscription JOIN etudiant et ON et.id_etudiant=i.id_etudiant " +
            "JOIN utilisateur u ON u.id_utilisateur=et.id_utilisateur JOIN classe cl ON cl.id_classe=i.id_classe " +
            "JOIN filiere f ON f.id_filiere=cl.id_filiere WHERE b.id_bulletin=? AND f.id_etablissement=?")) {
            ps.setLong(1,id);ps.setLong(2,etablissement);
            try(ResultSet rs=ps.executeQuery()) {
                if(!rs.next()){resp.sendError(404,"Bulletin introuvable.");return;}
                Path file=Paths.get(rs.getString(1)).toAbsolutePath().normalize();
                if(!file.startsWith(storageDirectory())||!Files.isRegularFile(file)){resp.sendError(404,"Fichier du bulletin indisponible.");return;}
                String filename="Bulletin-"+safe(rs.getString(2))+"-v"+rs.getInt(5)+".pdf";
                resp.setContentType("application/pdf");resp.setHeader("Content-Disposition","attachment; filename=\""+filename+"\"");
                resp.setContentLengthLong(Files.size(file));try(OutputStream out=resp.getOutputStream()){Files.copy(file,out);}
            }
        }
    }

    private Path storageDirectory() throws IOException {
        String root=System.getProperty("jboss.server.data.dir");
        if(root==null||root.isBlank())root=System.getProperty("user.home")+"/.myexam-data";
        Path dir=Paths.get(root,"myexam","bulletins").toAbsolutePath().normalize();Files.createDirectories(dir);return dir;
    }
    private static String establishmentName(Connection c,long id)throws Exception{
        try(PreparedStatement ps=c.prepareStatement("SELECT nom FROM etablissement WHERE id_etablissement=?")){ps.setLong(1,id);try(ResultSet rs=ps.executeQuery()){return rs.next()?rs.getString(1):"Etablissement";}}
    }
    private static long positive(String v,String label){try{long n=Long.parseLong(v);if(n<=0)throw new NumberFormatException();return n;}catch(Exception e){throw new IllegalArgumentException(label+" invalide.");}}
    private static String trim(String s,int n){if(s==null)return "";return s.length()<=n?s:s.substring(0,n-1)+"…";}
    private static String safe(String s){return s==null?"etudiant":s.replaceAll("[^A-Za-z0-9_-]","_");}

    /** Petit generateur PDF autonome (Helvetica/WinAnsi), sans dependance externe. */
    private static final class SimplePdf {
        static byte[] create(List<String> lines) throws IOException {
            List<List<String>> pages=new ArrayList<>();List<String> page=new ArrayList<>();
            for(String line:lines){for(String wrapped:wrap(line,92)){if(page.size()>=48){pages.add(page);page=new ArrayList<>();}page.add(wrapped);}}
            if(!page.isEmpty()||pages.isEmpty())pages.add(page);
            List<byte[]> objects=new ArrayList<>();
            objects.add(ascii("<< /Type /Catalog /Pages 2 0 R >>"));
            StringBuilder kids=new StringBuilder("[");for(int i=0;i<pages.size();i++)kids.append(4+i*2).append(" 0 R ");kids.append("]");
            objects.add(ascii("<< /Type /Pages /Kids "+kids+" /Count "+pages.size()+" >>"));
            objects.add(ascii("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>"));
            for(int i=0;i<pages.size();i++){
                int pageObj=4+i*2,contentObj=pageObj+1;
                objects.add(ascii("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] /Resources << /Font << /F1 3 0 R >> >> /Contents "+contentObj+" 0 R >>"));
                ByteArrayOutputStream stream=new ByteArrayOutputStream();
                stream.write(ascii("BT\n/F1 10 Tf\n45 800 Td\n14 TL\n"));
                for(int j=0;j<pages.get(i).size();j++){
                    String line=pages.get(i).get(j);
                    if(j==0 && i==0)stream.write(ascii("/F1 15 Tf\n"));
                    else if(j==1 && i==0)stream.write(ascii("/F1 10 Tf\n"));
                    stream.write(pdfString(line));stream.write(ascii(" Tj\nT*\n"));
                }
                stream.write(ascii("ET"));byte[] data=stream.toByteArray();
                ByteArrayOutputStream obj=new ByteArrayOutputStream();obj.write(ascii("<< /Length "+data.length+" >>\nstream\n"));obj.write(data);obj.write(ascii("\nendstream"));objects.add(obj.toByteArray());
            }
            ByteArrayOutputStream pdf=new ByteArrayOutputStream();pdf.write(ascii("%PDF-1.4\n%MYEXAM\n"));List<Integer> offsets=new ArrayList<>();offsets.add(0);
            for(int i=0;i<objects.size();i++){offsets.add(pdf.size());pdf.write(ascii((i+1)+" 0 obj\n"));pdf.write(objects.get(i));pdf.write(ascii("\nendobj\n"));}
            int xref=pdf.size();pdf.write(ascii("xref\n0 "+(objects.size()+1)+"\n0000000000 65535 f \n"));
            for(int i=1;i<offsets.size();i++)pdf.write(ascii(String.format("%010d 00000 n \n",offsets.get(i))));
            pdf.write(ascii("trailer\n<< /Size "+(objects.size()+1)+" /Root 1 0 R >>\nstartxref\n"+xref+"\n%%EOF"));return pdf.toByteArray();
        }
        private static List<String> wrap(String s,int max){List<String> out=new ArrayList<>();if(s==null||s.isEmpty()){out.add(" ");return out;}while(s.length()>max){int cut=s.lastIndexOf(' ',max);if(cut<1)cut=max;out.add(s.substring(0,cut));s=s.substring(cut).trim();}out.add(s);return out;}
        private static byte[] pdfString(String s)throws IOException{ByteArrayOutputStream out=new ByteArrayOutputStream();out.write('(');byte[] b=s.getBytes(WIN);for(byte x:b){int v=x&255;if(v=='('||v==')'||v=='\\'){out.write('\\');out.write(v);}else if(v<32||v>126){String oct=String.format("\\%03o",v);out.write(ascii(oct));}else out.write(v);}out.write(')');return out.toByteArray();}
        private static byte[] ascii(String s){return s.getBytes(Charset.forName("ISO-8859-1"));}
    }
}

