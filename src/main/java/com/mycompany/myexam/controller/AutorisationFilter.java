/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebFilter(urlPatterns = "/faces/interfaces/EspacesRoles/*")
public class AutorisationFilter implements Filter {

    private static final String PAGE_CONNEXION =
            "/faces/interfaces/auth/Login.xhtml";

    private static final Map<String, String> ESPACES = new HashMap<>();

    static {
        ESPACES.put(
                "ADMINISTRATEUR",
                "/faces/interfaces/EspacesRoles/EspaceAdmin.xhtml"
        );

        ESPACES.put(
                "RESPONSABLE",
                "/faces/interfaces/EspacesRoles/EspaceResponsable.xhtml"
        );

        ESPACES.put(
                "ENSEIGNANT",
                "/faces/interfaces/EspacesRoles/EspaceEnseignant.xhtml"
        );

        ESPACES.put(
                "ETUDIANT",
                "/faces/interfaces/EspacesRoles/EspaceEtudiant.xhtml"
        );
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialisation du filtre
    }

    @Override
    public void doFilter(
            jakarta.servlet.ServletRequest request,
            jakarta.servlet.ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        HttpSession session = httpRequest.getSession(false);

        // Vérifier si l'utilisateur possède une session authentifiée
        if (session == null
                || session.getAttribute("roleConnecte") == null) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath() + PAGE_CONNEXION
            );
            return;
        }

        String role = session.getAttribute("roleConnecte")
                .toString()
                .trim()
                .toUpperCase();

        String espaceAutorise = ESPACES.get(role);

        // Vérifier si le rôle est reconnu
        if (espaceAutorise == null) {
            session.invalidate();

            httpResponse.sendRedirect(
                    httpRequest.getContextPath() + PAGE_CONNEXION
            );
            return;
        }

        // Identifier la page demandée
        String cheminDemande = httpRequest.getRequestURI()
                .substring(httpRequest.getContextPath().length());

        // Empêcher l'accès à l'espace d'un autre rôle
        if (!cheminDemande.equals(espaceAutorise)) {

            httpResponse.sendRedirect(
                    httpRequest.getContextPath() + espaceAutorise
            );
            return;
        }

        // L'utilisateur possède le droit d'accéder à cette page
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Nettoyage éventuel
    }
}
