/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


"use strict";

(() => {


    const db = {

        teachers: [
            { id: 1, name: "Jean-Marc HOUNTON", email: "jm.hounton@gmail.com", specialty: "Algorithmique", subjects: "Algorithmique, Java", status: "Actif" },
            { id: 2, name: "Clarisse ADJOVI", email: "c.adjovi@gmail.com", specialty: "Bases de données", subjects: "SQL, Merise", status: "Actif" },
            { id: 3, name: "Arnaud KOUASSI", email: "a.kouassi@gmail.com", specialty: "Réseaux", subjects: "Réseaux, Sécurité", status: "Actif" },
            { id: 4, name: "Mireille SOGLO", email: "m.soglo@gmail.com", specialty: "Développement web", subjects: "HTML, CSS, PHP", status: "Actif" },
            { id: 5, name: "David AGBODJAN", email: "d.agbodjan@gmail.com", specialty: "Mathématiques", subjects: "Analyse, Algèbre", status: "Inactif" }
        ],

        assignments: [
            { id: 1, teacher: "Jean-Marc HOUNTON", subject: "Algorithmique", ue: "UE Fondamentaux informatiques", program: "SIL - Licence 2", year: "2026-2027", start: "01/09/2026", end: "30/06/2027", status: "Active" },
            { id: 2, teacher: "Clarisse ADJOVI", subject: "Bases de données", ue: "UE Systèmes d'information", program: "SIL - Licence 2", year: "2026-2027", start: "01/09/2026", end: "30/06/2027", status: "Active" },
            { id: 3, teacher: "Arnaud KOUASSI", subject: "Réseaux informatiques", ue: "UE Infrastructures", program: "SIL - Licence 3", year: "2026-2027", start: "01/09/2026", end: "30/06/2027", status: "Active" },
            { id: 4, teacher: "Mireille SOGLO", subject: "Développement web", ue: "UE Développement logiciel", program: "SIL - Licence 2", year: "2025-2026", start: "01/09/2025", end: "30/06/2026", status: "Historisée" },
            { id: 5, teacher: "David AGBODJAN", subject: "Analyse mathématique", ue: "UE Mathématiques", program: "SIL - Licence 1", year: "2026-2027", start: "01/09/2026", end: "30/06/2027", status: "Active" }
        ],

        programs: [
            { id: 1, code: "UE-FI-201", name: "Fondamentaux informatiques", subjectCount: 4, credits: 8, semester: "Semestre 3", version: "SIL-L2-2026", status: "Active" },
            { id: 2, code: "UE-SI-202", name: "Systèmes d'information", subjectCount: 3, credits: 6, semester: "Semestre 3", version: "SIL-L2-2026", status: "Active" },
            { id: 3, code: "UE-DEV-301", name: "Développement logiciel", subjectCount: 5, credits: 10, semester: "Semestre 5", version: "SIL-L3-2026", status: "Active" },
            { id: 4, code: "UE-RES-302", name: "Infrastructures réseaux", subjectCount: 3, credits: 6, semester: "Semestre 5", version: "SIL-L3-2026", status: "Active" },
            { id: 5, code: "UE-MATH-101", name: "Mathématiques générales", subjectCount: 2, credits: 4, semester: "Semestre 1", version: "SIL-L1-2025", status: "Archivée" }
        ],

        sessions: [
            { id: 1, name: "Session normale - Semestre 1", type: "Normale", semester: "Semestre 1", start: "10/11/2026", end: "25/11/2026", programs: "SIL L1, SIL L2", status: "Planifiée" },
            { id: 2, name: "Session normale - Semestre 3", type: "Normale", semester: "Semestre 3", start: "02/12/2026", end: "18/12/2026", programs: "SIL L2", status: "Planifiée" },
            { id: 3, name: "Session de rattrapage", type: "Rattrapage", semester: "Semestre 2", start: "15/07/2026", end: "25/07/2026", programs: "SIL L1, SIL L2", status: "Terminée" },
            { id: 4, name: "Session normale - Semestre 5", type: "Normale", semester: "Semestre 5", start: "05/01/2027", end: "20/01/2027", programs: "SIL L3", status: "Brouillon" }
        ],

        evaluations: [
            { id: 1, subject: "Algorithmique", session: "Session normale S3", program: "SIL - Licence 2", teacher: "Jean-Marc HOUNTON", room: "Amphi A", date: "12/11/2026", time: "08:00", duration: "2 h", status: "Planifiée" },
            { id: 2, subject: "Bases de données", session: "Session normale S3", program: "SIL - Licence 2", teacher: "Clarisse ADJOVI", room: "Salle B2", date: "14/11/2026", time: "10:00", duration: "2 h", status: "Planifiée" },
            { id: 3, subject: "Réseaux informatiques", session: "Session normale S5", program: "SIL - Licence 3", teacher: "Arnaud KOUASSI", room: "Amphi B", date: "16/11/2026", time: "08:00", duration: "2 h", status: "Planifiée" },
            { id: 4, subject: "Développement web", session: "Session normale S3", program: "SIL - Licence 2", teacher: "Mireille SOGLO", room: "Salle C1", date: "20/10/2026", time: "14:00", duration: "1 h 30", status: "Terminée" },
            { id: 5, subject: "Mathématiques générales", session: "Session normale S1", program: "SIL - Licence 1", teacher: "David AGBODJAN", room: "Salle A1", date: "22/11/2026", time: "08:00", duration: "2 h", status: "Brouillon" }
        ],

        results: [],
        resultHistory: [],

        councils: [
            { id: 1, program: "SIL - Licence 1", year: "2025-2026", semester: "Annuel", date: "28/07/2026", validated: 38, pending: 0, status: "Terminé" },
            { id: 2, program: "SIL - Licence 2", year: "2025-2026", semester: "Annuel", date: "30/07/2026", validated: 34, pending: 0, status: "Terminé" },
            { id: 3, program: "SIL - Licence 3", year: "2025-2026", semester: "Annuel", date: "02/08/2026", validated: 25, pending: 3, status: "En préparation" }
        ],

        bulletins: []
    };

    const currentYear = "2026-2027";

    /* =====================================================
       2. CONFIGURATION DES RUBRIQUES
       ===================================================== */

    const pages = {

        overview: {
            title: "Vue d'ensemble",
            eyebrow: "TABLEAU DE BORD PÉDAGOGIQUE",
            description: "Suivez les activités pédagogiques, les évaluations et l'avancement des résultats de votre établissement."
        },

        teachers: {
            title: "Enseignants",
            eyebrow: "RESSOURCES PÉDAGOGIQUES",
            description: "Consultez les enseignants, leurs domaines de spécialité et les matières qui leur sont associées.",
            collection: "teachers",
            addLabel: "Ajouter un enseignant",
            tableTitle: "Répertoire des enseignants",
            columns: [
                ["name", "Enseignant", "person"],
                ["email", "Adresse e-mail"],
                ["specialty", "Spécialité"],
                ["subjects", "Domaines enseignés"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["name", "Nom complet", "text"],
                ["email", "Adresse e-mail", "email"],
                ["specialty", "Spécialité", "text"],
                ["subjects", "Matières enseignées", "text"],
                ["status", "Statut", "select", ["Actif", "Inactif"]]
            ],
            stats: () => [
                stat("Enseignants recensés", db.teachers.length, "fa-chalkboard-user", "lime", "Effectif"),
                stat("En activité", count(db.teachers, "status", "Actif"), "fa-user-check", "Comptes actifs", "green"),
                stat("Inactifs", count(db.teachers, "status", "Inactif"), "fa-user-slash", "Comptes inactifs", "coral"),
                stat("Spécialités", uniqueCount(db.teachers, "specialty"), "fa-graduation-cap", "Domaines représentés", "blue")
            ]
        },

        assignments: {
            title: "Affectations des enseignants",
            eyebrow: "RÉPARTITION DES ENSEIGNEMENTS",
            description: "Suivez les associations entre enseignants, matières, unités d'enseignement et programmes pédagogiques.",
            collection: "assignments",
            addLabel: "Nouvelle affectation",
            tableTitle: "Historique des affectations",
            columns: [
                ["teacher", "Enseignant"],
                ["subject", "Matière"],
                ["ue", "Unité d'enseignement"],
                ["program", "Programme"],
                ["year", "Année académique"],
                ["start", "Début"],
                ["status", "État", "status"]
            ],
            fields: [
                ["teacher", "Enseignant", "text"],
                ["subject", "Matière", "text"],
                ["ue", "Unité d'enseignement", "text"],
                ["program", "Programme", "text"],
                ["year", "Année académique", "text"],
                ["start", "Date de début", "text"],
                ["end", "Date de fin", "text"],
                ["status", "État", "select", ["Active", "Historisée"]]
            ],
            stats: () => [
                stat("Affectations", db.assignments.length, "fa-link", "Enregistrements présentés"),
                stat("Actives", count(db.assignments, "status", "Active"), "fa-circle-check", "Affectations en cours", "green"),
                stat("Historisées", count(db.assignments, "status", "Historisée"), "fa-clock-rotate-left", "Anciennes affectations", "coral"),
                stat("Enseignants concernés", uniqueCount(db.assignments, "teacher"), "fa-users", "Sur les affectations présentées", "blue")
            ]
        },

        programs: {
            title: "Programmes pédagogiques",
            eyebrow: "STRUCTURE DES ENSEIGNEMENTS",
            description: "Consultez les unités d'enseignement, leur volume de matières, leurs crédits et les versions de programmes associées.",
            collection: "programs",
            addLabel: "Ajouter une UE",
            tableTitle: "Unités d'enseignement",
            columns: [
                ["code", "Code"],
                ["name", "Unité d'enseignement"],
                ["semester", "Semestre"],
                ["subjectCount", "Nombre de matières"],
                ["credits", "Crédits"],
                ["version", "Version du programme"],
                ["status", "État", "status"]
            ],
            fields: [
                ["code", "Code de l'UE", "text"],
                ["name", "Intitulé", "text"],
                ["subjectCount", "Nombre de matières", "number"],
                ["credits", "Crédits", "number"],
                ["semester", "Semestre", "text"],
                ["version", "Version du programme", "text"],
                ["status", "État", "select", ["Active", "Archivée"]]
            ],
            stats: () => [
                stat("Unités d'enseignement", db.programs.length, "fa-book-open", "UE présentées"),
                stat("Crédits cumulés", db.programs.reduce((s, x) => s + Number(x.credits), 0), "fa-award", "Sur les UE présentées", "green"),
                stat("Matières associées", db.programs.reduce((s, x) => s + Number(x.subjectCount), 0), "fa-book", "Volume pédagogique"),
                stat("Versions actives", count(db.programs, "status", "Active"), "fa-code-branch", "UE rattachées à une version active", "blue")
            ]
        },

        sessions: {
            title: "Sessions d'évaluation",
            eyebrow: "CALENDRIER ACADÉMIQUE",
            description: "Consultez les sessions normales et de rattrapage, leurs périodes et les programmes concernés.",
            collection: "sessions",
            addLabel: "Créer une session",
            tableTitle: "Sessions enregistrées",
            columns: [
                ["name", "Session"],
                ["type", "Type"],
                ["semester", "Semestre"],
                ["start", "Date de début"],
                ["end", "Date de fin"],
                ["programs", "Programmes concernés"],
                ["status", "État", "status"]
            ],
            fields: [
                ["name", "Nom de la session", "text"],
                ["type", "Type", "select", ["Normale", "Rattrapage"]],
                ["semester", "Semestre", "text"],
                ["start", "Date de début", "text"],
                ["end", "Date de fin", "text"],
                ["programs", "Programmes concernés", "text"],
                ["status", "État", "select", ["Brouillon", "Planifiée", "Terminée"]]
            ],
            stats: () => [
                stat("Sessions", db.sessions.length, "fa-calendar-days", "Sessions enregistrées"),
                stat("Planifiées", count(db.sessions, "status", "Planifiée"), "fa-calendar-check", "À venir", "green"),
                stat("Terminées", count(db.sessions, "status", "Terminée"), "fa-flag-checkered", "Sessions clôturées", "blue"),
                stat("Rattrapages", count(db.sessions, "type", "Rattrapage"), "fa-rotate", "Type de session", "coral")
            ]
        },

        evaluations: {
            title: "Évaluations programmées",
            eyebrow: "ORGANISATION DES ÉPREUVES",
            description: "Visualisez les évaluations par matière, session, enseignant, salle et créneau horaire.",
            collection: "evaluations",
            addLabel: "Programmer une évaluation",
            tableTitle: "Calendrier des évaluations",
            columns: [
                ["subject", "Matière"],
                ["session", "Session"],
                ["program", "Programme"],
                ["teacher", "Enseignant"],
                ["date", "Date"],
                ["time", "Heure"],
                ["room", "Salle"],
                ["status", "État", "status"]
            ],
            fields: [
                ["subject", "Matière", "text"],
                ["session", "Session", "text"],
                ["program", "Programme", "text"],
                ["teacher", "Enseignant", "text"],
                ["date", "Date", "text"],
                ["time", "Heure", "text"],
                ["room", "Salle", "text"],
                ["duration", "Durée", "text"],
                ["status", "État", "select", ["Brouillon", "Planifiée", "Terminée"]]
            ],
            stats: () => [
                stat("Évaluations", db.evaluations.length, "fa-pen-to-square", "Épreuves recensées"),
                stat("Planifiées", count(db.evaluations, "status", "Planifiée"), "fa-calendar-check", "Créneaux programmés", "green"),
                stat("Terminées", count(db.evaluations, "status", "Terminée"), "fa-check-double", "Épreuves réalisées", "blue"),
                stat("En brouillon", count(db.evaluations, "status", "Brouillon"), "fa-file-circle-question", "À finaliser", "coral")
            ]
        },

        results: {
            title: "Notes et résultats",
            eyebrow: "SUIVI DES RÉSULTATS",
            description: "Consultez les versions de calcul réellement enregistrées, leurs moyennes et les crédits acquis.",
            collection: "resultHistory",
            addLabel: null,
            tableTitle: "Historique des calculs académiques",
            fields: [
                ["etudiant", "Étudiant"], ["matricule", "Matricule"], ["classe", "Classe"],
                ["annee", "Année académique"], ["semestre", "Semestre"], ["version", "Version"],
                ["date", "Date du calcul"], ["motif", "Motif"], ["moyenne", "Moyenne semestrielle"],
                ["creditsAcquis", "Crédits acquis"], ["resultat", "Résultat"], ["statut", "État de la version"]
            ],
            columns: [
                ["etudiant", "Étudiant", "person"],
                ["matricule", "Matricule"],
                ["classe", "Classe"],
                ["annee", "Année"],
                ["semestre", "Semestre"],
                ["version", "Version"],
                ["moyenne", "Moyenne /20"],
                ["creditsAcquis", "Crédits acquis"],
                ["resultat", "Résultat", "status"]
            ],
            stats: () => [
                stat("Versions calculées", db.resultHistory.length, "fa-code-branch", "Historique conservé"),
                stat("Versions courantes", count(db.resultHistory, "statut", "COURANTE"), "fa-circle-check", "Derniers calculs", "green"),
                stat("Versions remplacées", count(db.resultHistory, "statut", "REMPLACEE"), "fa-clock-rotate-left", "Versions antérieures", "blue"),
                stat("Étudiants concernés", uniqueCount(db.resultHistory, "matricule"), "fa-users", "Inscriptions calculées", "coral")
            ]
        },

        councils: {
            title: "Conseils et décisions",
            eyebrow: "SUIVI DES DÉCISIONS ANNUELLES",
            description: "Consultez les décisions de conseil par programme et année académique, notamment les validations d'UE et de crédits.",
            collection: "councils",
            addLabel: null,
            tableTitle: "Suivi des conseils",
            columns: [
                ["program", "Programme"],
                ["year", "Année académique"],
                ["semester", "Période"],
                ["date", "Date du conseil"],
                ["validated", "UE validées"],
                ["pending", "UE en attente"],
                ["status", "État", "status"]
            ],
            stats: () => [
                stat("Conseils recensés", db.councils.length, "fa-users-rectangle", "Décisions présentées"),
                stat("Terminés", count(db.councils, "status", "Terminé"), "fa-check-circle", "Conseils achevés", "green"),
                stat("En préparation", count(db.councils, "status", "En préparation"), "fa-hourglass-half", "Suivi restant", "coral"),
                stat("UE en attente", db.councils.reduce((s, x) => s + Number(x.pending), 0), "fa-clock", "Sur les décisions présentées", "blue")
            ]
        },

        bulletins: {
            title: "Bulletins",
            eyebrow: "DOCUMENTS ACADÉMIQUES",
            description: "Consultez les bulletins disponibles par étudiant, semestre et année académique.",
            collection: "bulletins",
            addLabel: null,
            tableTitle: "Bulletins des étudiants",
            columns: [
                ["student", "Étudiant", "person"],
                ["matricule", "Matricule"],
                ["program", "Programme"],
                ["year", "Année académique"],
                ["semester", "Semestre"],
                ["date", "Date de génération"],
                ["status", "Disponibilité", "status"]
            ],
            stats: () => [
                stat("Bulletins recensés", db.bulletins.length, "fa-file-pdf", "Documents présentés"),
                stat("Disponibles", count(db.bulletins, "status", "Disponible"), "fa-file-circle-check", "Prêts à être consultés", "green"),
                stat("À générer", count(db.bulletins, "status", "À générer"), "fa-file-circle-exclamation", "Non disponibles", "coral"),
                stat("Semestres concernés", uniqueCount(db.bulletins, "semester"), "fa-calendar-week", "blue")
            ]
        },

        settings: {
            title: "Paramètres du compte",
            eyebrow: "ESPACE PERSONNEL",
            description: "Consultez les informations du compte responsable pédagogique et les préférences de votre espace.",
            special: "settings"
        }
    };

    /* =====================================================
       3. OUTILS GÉNÉRAUX
       ===================================================== */

    const $ = (selector, root = document) => root.querySelector(selector);

    const $$ = (selector, root = document) => [...root.querySelectorAll(selector)];

    const escapeHTML = value => String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[char]);

    function count(list, key, value) {
        return list.filter(item => item[key] === value).length;
    }

    function uniqueCount(list, key) {
        return new Set(list.map(item => item[key])).size;
    }

    function initials(name) {
        return String(name || "")
            .split(/\s+/)
            .filter(Boolean)
            .slice(0, 2)
            .map(part => part.charAt(0).toUpperCase())
            .join("");
    }

    function toast(message, type = "success") {
        const region = $("#toastRegion");
        if (!region) return;

        const icons = {
            success: "fa-circle-check",
            error: "fa-circle-exclamation",
            warning: "fa-triangle-exclamation"
        };

        const element = document.createElement("div");
        element.className = "toast " + (type === "error" ? "error" : type === "warning" ? "warning" : "");
        element.innerHTML = `
            <i class="fa-solid ${icons[type] || icons.success}"></i>
            <span>${escapeHTML(message)}</span>
        `;

        region.appendChild(element);

        setTimeout(() => {
            element.style.opacity = "0";
            element.style.transform = "translateX(15px)";
            setTimeout(() => element.remove(), 250);
        }, 3200);
    }

    function statusClass(value) {
        const v = String(value || "").toLowerCase();

        if (["actif", "active", "disponible", "complet", "terminé", "terminée", "validé", "validée"].includes(v)) {
            return "status-active";
        }

        if (["planifiée", "planifié", "en cours", "en préparation", "à générer", "brouillon", "historisée"].includes(v)) {
            return "status-pending";
        }

        if (["archivée", "archivé", "inactif", "inactive", "annulé", "annulée"].includes(v)) {
            return "status-inactive";
        }

        return "status-info";
    }

    function statusHTML(value) {
        return `<span class="status-pill ${statusClass(value)}">${escapeHTML(value)}</span>`;
    }

    function stat(label, value, icon, foot, color = "lime") {
        const colors = {
            lime: ["rgba(213,237,114,.18)", "#778b31"],
            green: ["rgba(54,135,106,.13)", "#36876a"],
            coral: ["rgba(240,120,93,.14)", "#f0785d"],
            blue: ["rgba(87,120,200,.13)", "#5778c8"]
        };

        const palette = colors[color] || colors.lime;

        return `
            <article class="stat-card">
                <div class="stat-top">
                    <span class="stat-label">${escapeHTML(label)}</span>
                    <span class="stat-icon" style="--stat-tint:${palette[0]};--stat-color:${palette[1]}">
                        <i class="fa-solid ${icon}"></i>
                    </span>
                </div>
                <div class="stat-value">${escapeHTML(value)}</div>
                <div class="stat-foot">${escapeHTML(foot || "")}</div>
            </article>
        `;
    }

    function panel(title, subtitle, content, extraClass = "") {
        return `
            <section class="panel ${extraClass}">
                <div class="panel-heading">
                    <div>
                        <h3 class="panel-title">${escapeHTML(title)}</h3>
                        <p class="panel-subtitle">${escapeHTML(subtitle || "")}</p>
                    </div>
                </div>
                ${content}
            </section>
        `;
    }

    function entityCell(name, meta = "") {
        return `
            <div class="entity-cell">
                <div class="entity-avatar">${escapeHTML(initials(name))}</div>
                <div>
                    <div class="entity-name">${escapeHTML(name)}</div>
                    ${meta ? `<span class="entity-meta">${escapeHTML(meta)}</span>` : ""}
                </div>
            </div>
        `;
    }

    /* =====================================================
       4. CONSTRUCTION DES TABLEAUX
       ===================================================== */

    function renderTable(pageKey, config, rows) {
        const columns = config.columns || [];

        const headings = columns.map(column =>
            `<th>${escapeHTML(column[1])}</th>`
        ).join("");

        const body = rows.map(item => {
            const cells = columns.map(column => {
                const key = column[0];
                const type = column[2];
                const value = item[key] ?? "-";

                if (type === "status") {
                    return `<td>${statusHTML(value)}</td>`;
                }

                if (type === "person") {
                    return `<td>${entityCell(value, item.email || item.matricule || "")}</td>`;
                }

                return `<td>${escapeHTML(value)}</td>`;
            }).join("");

            const actions = `
                <td>
                    <div class="row-actions">
                        ${pageKey === "bulletins" ? `<a class="icon-action" href="${escapeHTML(item.downloadUrl || "#")}" title="Télécharger le PDF"><i class="fa-solid fa-download"></i></a>` : `
                        <button class="icon-action" data-action="view" data-id="${item.id}" title="Consulter">
                            <i class="fa-regular fa-eye"></i>
                        </button>`}
                        ${pageKey !== "results" && pageKey !== "councils" && pageKey !== "bulletins" ? `
                            <button class="icon-action" data-action="edit" data-id="${item.id}" title="Modifier">
                                <i class="fa-regular fa-pen-to-square"></i>
                            </button>
                            <button class="icon-action delete" data-action="delete" data-id="${item.id}" title="Supprimer">
                                <i class="fa-regular fa-trash-can"></i>
                            </button>
                        ` : ""}
                    </div>
                </td>
            `;

            return `<tr data-row-id="${item.id}">${cells}${actions}</tr>`;
        }).join("");

        return `
            <section class="panel table-panel">
                <div class="table-toolbar">
                    <div class="toolbar-left">
                        <span class="table-title">${escapeHTML(config.tableTitle)}</span>
                        <span class="table-count">${rows.length} élément(s)</span>
                    </div>

                    <div class="toolbar-right">
                        <label class="search-inline">
                            <i class="fa-solid fa-magnifying-glass"></i>
                            <input type="search" class="table-search" placeholder="Filtrer ce tableau...">
                        </label>
                    </div>
                </div>

                <div class="table-wrap">
                    <table class="data-table">
                        <thead>
                            <tr>${headings}<th>Actions</th></tr>
                        </thead>
                        <tbody>
                            ${body || `<tr><td colspan="${columns.length + 1}">
                                <div class="empty-state">
                                    <i class="fa-regular fa-folder-open"></i>
                                    <span>Aucun enregistrement disponible.</span>
                                </div>
                            </td></tr>`}
                        </tbody>
                    </table>
                </div>

                <div class="table-footer">
                    <span class="table-visible-count">${rows.length} enregistrement(s) affiché(s)</span>
                </div>
            </section>
        `;
    }

    /* =====================================================
       5. PAGE D'ACCUEIL
       ===================================================== */

    function renderOverview() {
        const totalEvaluations = db.evaluations.length;
        const plannedEvaluations = count(db.evaluations, "status", "Planifiée");
        const completedResults = count(db.results, "status", "Complet");

        const totalExpected = db.results.reduce((sum, item) => sum + Number(item.students), 0);
        const totalEntered = db.results.reduce((sum, item) => sum + Number(item.entered), 0);
        const progress = Math.round(totalEntered / Math.max(totalExpected, 1) * 100);

        const upcoming = db.evaluations.filter(item => item.status === "Planifiée");

        return `
            <section class="welcome-panel">
                <div class="welcome-content">
                    <div class="welcome-kicker">MYEXAM · ESPACE PÉDAGOGIQUE</div>
                    <h1 class="welcome-title">Pilotez le suivi pédagogique.</h1>
                    <p class="welcome-description">
                        Retrouvez une vue synthétique des enseignements, des évaluations
                        et de l'avancement des résultats académiques.
                    </p>
                </div>
                <div class="welcome-decoration">
                    <i class="fa-solid fa-graduation-cap"></i>
                </div>
            </section>

            <div class="page-header">
                <div class="page-heading-text">
                    <span class="eyebrow">SYNTHÈSE DE L'ACTIVITÉ</span>
                    <h1 class="page-title">Vue d'ensemble</h1>
                    <p class="page-description">
                        Indicateurs pédagogiques de l'année académique ${currentYear}.
                    </p>
                </div>
                <div class="page-actions">
                    <span class="button button-secondary">
                        <i class="fa-regular fa-calendar"></i>
                        Année ${currentYear}
                    </span>
                </div>
            </div>

            <div class="stats-grid">
                ${stat("Enseignants actifs", count(db.teachers, "status", "Actif"), "fa-chalkboard-user", "Personnel pédagogique", "lime")}
                ${stat("Affectations actives", count(db.assignments, "status", "Active"), "fa-link", "Enseignements attribués", "green")}
                ${stat("Évaluations planifiées", plannedEvaluations, "fa-calendar-check", "Sur " + totalEvaluations + " évaluations", "blue")}
                ${stat("Saisie des notes", progress + "%", "fa-chart-line", totalEntered + " notes sur " + totalExpected, "coral")}
            </div>

            <div class="content-grid">
                ${panel(
                    "Évaluations à venir",
                    "Épreuves dont la programmation est indiquée comme planifiée.",
                    upcoming.length ? `
                        <div class="info-list">
                            ${upcoming.map(item => `
                                <div class="info-list-item">
                                    <div class="info-list-icon"><i class="fa-solid fa-file-pen"></i></div>
                                    <div class="info-list-content">
                                        <strong>${escapeHTML(item.subject)}</strong>
                                        <span>${escapeHTML(item.program)} · ${escapeHTML(item.room)}</span>
                                    </div>
                                    <div class="info-list-value">${escapeHTML(item.date)}</div>
                                </div>
                            `).join("")}
                        </div>
                    ` : `<div class="empty-state">Aucune évaluation planifiée.</div>`
                )}

                ${panel(
                    "Avancement de la saisie",
                    "Progression calculée.",
                    `
                        <div class="highlight-panel">
                            <div class="panel-title">Notes saisies</div>
                            <div class="highlight-number">${progress}%</div>
                            <div class="highlight-note">${totalEntered} notes renseignées sur ${totalExpected} attendues.</div>
                            <div class="progress-track" style="margin-top:15px;background:rgba(255,255,255,.15)">
                                <div class="progress-fill" style="width:${progress}%;background:var(--lime)"></div>
                            </div>
                        </div>
                        <div class="mini-breakdown" style="margin-top:17px">
                            <div class="breakdown-row">
                                <span class="breakdown-label"><span class="breakdown-dot"></span>Matières complètes</span>
                                <strong class="breakdown-value">${completedResults}</strong>
                            </div>
                            <div class="breakdown-row">
                                <span class="breakdown-label"><span class="breakdown-dot coral"></span>Matières en cours</span>
                                <strong class="breakdown-value">${count(db.results, "status", "En cours")}</strong>
                            </div>
                        </div>
                    `
                )}
            </div>

            <div class="panel-grid">
                ${panel(
                    "Répartition des affectations",
                    "Enseignants associés aux matières.",
                    `
                        <div class="detail-grid">
                            <div class="detail-item"><span>Affectations actives</span><strong>${count(db.assignments, "status", "Active")}</strong></div>
                            <div class="detail-item"><span>Historisées</span><strong>${count(db.assignments, "status", "Historisée")}</strong></div>
                            <div class="detail-item"><span>Enseignants concernés</span><strong>${uniqueCount(db.assignments, "teacher")}</strong></div>
                        </div>
                    `
                )}

                ${panel(
                    "Suivi des conseils",
                    "Décisions annuelles",
                    `
                        <div class="detail-grid">
                            <div class="detail-item"><span>Conseils recensés</span><strong>${db.councils.length}</strong></div>
                            <div class="detail-item"><span>Terminés</span><strong>${count(db.councils, "status", "Terminé")}</strong></div>
                            <div class="detail-item"><span>UE en attente</span><strong>${db.councils.reduce((s, x) => s + Number(x.pending), 0)}</strong></div>
                        </div>
                    `
                )}
            </div>

            <div class="panel">
                <div class="panel-heading">
                    <div>
                        <h3 class="panel-title">Accès rapides</h3>
                        <p class="panel-subtitle">Accédez directement aux principaux espaces de suivi.</p>
                    </div>
                </div>

                <div class="shortcut-grid">
                    <button class="shortcut-card" data-go="assignments">
                        <span class="shortcut-icon"><i class="fa-solid fa-user-check"></i></span>
                        <strong>Affectations</strong>
                        <span>Suivre les enseignants</span>
                    </button>

                    <button class="shortcut-card" data-go="evaluations">
                        <span class="shortcut-icon"><i class="fa-solid fa-calendar-days"></i></span>
                        <strong>Évaluations</strong>
                        <span>Consulter le calendrier</span>
                    </button>

                    <button class="shortcut-card" data-go="results">
                        <span class="shortcut-icon"><i class="fa-solid fa-square-poll-vertical"></i></span>
                        <strong>Notes et résultats</strong>
                        <span>Suivre les saisies</span>
                    </button>

                    <button class="shortcut-card" data-go="councils">
                        <span class="shortcut-icon"><i class="fa-solid fa-users-rectangle"></i></span>
                        <strong>Conseils</strong>
                        <span>Suivre les décisions</span>
                    </button>
                </div>
            </div>
        `;
    }

    /* =====================================================
       6. PAGE PARAMÈTRES
       ===================================================== */

    function renderSettings() {
        return `
            <div class="page-header">
                <div class="page-heading-text">
                    <span class="eyebrow">${pages.settings.eyebrow}</span>
                    <h1 class="page-title">${pages.settings.title}</h1>
                    <p class="page-description">${pages.settings.description}</p>
                </div>
            </div>

            <div class="content-grid">
                ${panel(
                    "Informations du profil",
                    "Informations du compte connecté.",
                    `
                        <div class="entity-cell" style="margin-bottom:20px">
                            <div class="entity-avatar" style="width:52px;height:52px;font-size:15px">RP</div>
                            <div>
                                <div class="entity-name" style="font-size:13px">Responsable pédagogique</div>
                                <span class="entity-meta">Compte responsable</span>
                            </div>
                        </div>
                        <div class="detail-grid">
                            <div class="detail-item"><span>Rôle</span><strong>Responsable</strong></div>
                            <div class="detail-item"><span>Identifiant</span><strong>RESP-001</strong></div>
                            <div class="detail-item"><span>Établissement</span><strong>Établissement</strong></div>
                        </div>
                        <button class="button button-primary" style="margin-top:18px" data-action="profile">
                            <i class="fa-regular fa-pen-to-square"></i> Modifier le profil
                        </button>
                    `
                )}

                ${panel(
                    "Sécurité du compte",
                    "Options de sécurité présentées.",
                    `
                        <div class="info-list">
                            <div class="info-list-item">
                                <div class="info-list-icon"><i class="fa-solid fa-lock"></i></div>
                                <div class="info-list-content">
                                    <strong>Mot de passe</strong>
                                    <span>Modification du mot de passe du compte</span>
                                </div>
                            </div>
                            <div class="info-list-item">
                                <div class="info-list-icon"><i class="fa-solid fa-shield-halved"></i></div>
                                <div class="info-list-content">
                                    <strong>Accès au compte</strong>
                                </div>
                            </div>
                        </div>
                        <button class="button button-secondary" style="margin-top:15px" data-action="password">
                            <i class="fa-solid fa-key"></i> Modifier le mot de passe
                        </button>
                    `
                )}
            </div>
        `;
    }

    /* =====================================================
       7. AFFICHAGE D'UNE RUBRIQUE
       ===================================================== */

    let currentPage = "overview";

    function renderPage(pageKey) {
        const page = pages[pageKey];
        if (!page) return;

        currentPage = pageKey;
        if (pageKey === "results" || pageKey === "bulletins") chargerDonneesResultats();

        const content = $("#pageContent");
        const breadcrumb = $("#breadcrumbCurrent");

        if (breadcrumb) breadcrumb.textContent = page.title;

        if (pageKey === "overview") {
            content.innerHTML = renderOverview();
        } else if (page.special === "settings") {
            content.innerHTML = renderSettings();
        } else {
            const rows = db[page.collection] || [];

            content.innerHTML = `
                <div class="page-header">
                    <div class="page-heading-text">
                        <span class="eyebrow">${escapeHTML(page.eyebrow)}</span>
                        <h1 class="page-title">${escapeHTML(page.title)}</h1>
                        <p class="page-description">${escapeHTML(page.description)}</p>
                    </div>

                    <div class="page-actions">
                        ${page.addLabel ? `
                            <button class="button button-primary" data-action="add">
                                <i class="fa-solid fa-plus"></i>
                                ${escapeHTML(page.addLabel)}
                            </button>
                        ` : ""}
                    </div>
                </div>

                <div class="stats-grid">
                    ${page.stats().join("")}
                </div>

                ${renderSpecificPanel(pageKey)}

                ${renderTable(pageKey, page, rows)}
            `;
        }

        if (pageKey === "results" || pageKey === "bulletins") {
            chargerDonneesResultats();
            remplirSelectCalcul("calculSelectInscription", "calculForm:inscriptionsJson", "Sélectionner une inscription");
            remplirSelectCalcul("calculSelectSemestre", "calculForm:semestresJson", "Sélectionner un semestre");
            remplirSelectCalcul("bulletinSelectInscription", "calculForm:inscriptionsJson", "Sélectionner une inscription");
            remplirSelectCalcul("bulletinSelectSemestre", "calculForm:semestresJson", "Sélectionner un semestre");
            if (pageKey === "results" || pageKey === "bulletins") {
                const refreshed = pages[pageKey];
                const rows = db[refreshed.collection] || [];
                const table = content.querySelector(".table-panel");
                if (table) table.outerHTML = renderTable(pageKey, refreshed, rows);
            }
        }

        updateNavigation(pageKey);

        const search = $("#globalSearch");
        if (search) search.value = "";

        content.scrollIntoView({ behavior: "smooth", block: "start" });
    }

    /* =====================================================
       8. PANNEAUX SPÉCIFIQUES AUX RUBRIQUES
       ===================================================== */

    function lireJSONServeur(id) {
        const node = document.getElementById("calculForm:" + id);
        if (!node) return [];
        try { return JSON.parse(node.textContent || "[]"); } catch (_) { return []; }
    }

    function chargerDonneesResultats() {
        db.resultHistory = lireJSONServeur("historiqueJson").map(row => ({
            ...row,
            statut: row.statut || "",
            moyenne: String(row.moyenne || "0") + " / 20",
            creditsAcquis: String(row.creditsAcquis || "0") + " / " + String(row.creditsTotaux || "0")
        }));
        db.bulletins = lireJSONServeur("bulletinsJson").map(row => ({
            ...row,
            date: row.date || "-",
            status: row.status === "VALIDE" ? "Disponible" : row.status,
            downloadUrl: String(row.downloadUrl || "").replaceAll("&amp;", "&")
        }));
    }

    function remplirSelectCalcul(selectId, sourceId, placeholder) {
        const select = document.getElementById(selectId);
        const source = document.getElementById(sourceId);
        if (!select || !source) return;
        let rows = [];
        try { rows = JSON.parse(source.textContent || "[]"); } catch (_) { rows = []; }
        select.innerHTML = `<option value="">${escapeHTML(placeholder)}</option>` + rows.map(row =>
            `<option value="${escapeHTML(row.id)}">${escapeHTML(row.label)}</option>`
        ).join("");
        if (!rows.length) {
            select.innerHTML = `<option value="">Aucune donnée disponible</option>`;
        }
    }

    function renderSpecificPanel(key) {

        if (key === "results") {
            const current = db.resultHistory.filter(row => row.statut === "COURANTE");
            const credits = current.reduce((sum, row) => sum + Number(String(row.creditsAcquis).split(" /")[0] || 0), 0);
            return `
                <div class="content-grid">
                    ${panel(
                        "État des calculs",
                        "Synthèse des versions enregistrées dans la base de données.",
                        `<div class="detail-grid">
                            <div class="detail-item"><span>Versions courantes</span><strong>${current.length}</strong></div>
                            <div class="detail-item"><span>Versions historisées</span><strong>${db.resultHistory.length - current.length}</strong></div>
                            <div class="detail-item"><span>Crédits acquis (versions courantes affichées)</span><strong>${credits.toFixed(2)}</strong></div>
                        </div>`
                    )}
                    ${panel(
                        "Conservation de l'historique",
                        "Chaque nouveau calcul remplace la version courante sans effacer les versions précédentes.",
                        `<div class="notice-card"><i class="fa-solid fa-clock-rotate-left"></i><div><strong>Traçabilité des résultats</strong><p>Le tableau ci-dessous présente les versions réellement enregistrées, avec leur date, leur motif, leur moyenne semestrielle et leurs crédits acquis.</p></div></div>`
                    )}
                </div>
            `;
        }

        if (key === "councils") {
            return `
                <div class="content-grid">
                    ${panel(
                        "Bilan des décisions",
                        "Synthèse des conseils",
                        `
                            <div class="detail-grid">
                                <div class="detail-item"><span>UE validées</span><strong>${db.councils.reduce((s, x) => s + Number(x.validated), 0)}</strong></div>
                                <div class="detail-item"><span>UE en attente</span><strong>${db.councils.reduce((s, x) => s + Number(x.pending), 0)}</strong></div>
                                <div class="detail-item"><span>Programmes concernés</span><strong>${uniqueCount(db.councils, "program")}</strong></div>
                            </div>
                        `
                    )}
                    ${panel(
                        "Décision annuelle",
                        "Rappel du fonctionnement prévu dans le modèle.",
                        `
                            <div class="notice-card">
                                <i class="fa-solid fa-scale-balanced"></i>
                                <div>
                                    <strong>Décision du conseil</strong>
                                    <p>Le conseil porte notamment sur la validation annuelle des UE et des crédits. Les règles applicables sont configurables selon l'établissement.</p>
                                </div>
                            </div>
                        `
                    )}
                </div>
            `;
        }

        if (key === "bulletins") {
            return `
                <section class="panel" style="margin-bottom:22px;">
                    <div class="panel-heading"><div><h3 class="panel-title">Générer un bulletin PDF</h3><p class="panel-subtitle">Le bulletin est créé à partir de la dernière version courante des résultats. Chaque génération conserve une nouvelle version du document.</p></div></div>
                    <div class="form-grid" style="padding:20px;">
                        <div class="form-field"><label for="bulletinSelectInscription">Étudiant / inscription</label><select id="bulletinSelectInscription" class="form-control"><option value="">Sélectionner une inscription</option></select></div>
                        <div class="form-field"><label for="bulletinSelectSemestre">Semestre</label><select id="bulletinSelectSemestre" class="form-control"><option value="">Sélectionner un semestre</option></select></div>
                        <div style="grid-column:1/-1;display:flex;align-items:center;gap:12px;flex-wrap:wrap;"><button type="button" class="button button-primary" data-action="generate-bulletin"><i class="fa-solid fa-file-pdf"></i> Générer et télécharger</button><span class="form-hint">Accès réservé aux utilisateurs autorisés de l'établissement.</span></div>
                    </div>
                </section>
                <div class="content-grid">
                    ${panel(
                        "Disponibilité des bulletins",
                        "État des documents dans les données présentées.",
                        `
                            <div class="detail-grid">
                                <div class="detail-item"><span>Disponibles</span><strong>${count(db.bulletins, "status", "Disponible")}</strong></div>
                                <div class="detail-item"><span>À générer</span><strong>${count(db.bulletins, "status", "À générer")}</strong></div>
                                <div class="detail-item"><span>Années concernées</span><strong>${uniqueCount(db.bulletins, "year")}</strong></div>
                            </div>
                        `
                    )}
                    ${panel(
                        "Contenu des bulletins",
                        "Informations académiques présentées.",
                        `
                            <div class="notice-card">
                                <i class="fa-solid fa-file-pdf"></i>
                                <div>
                                    <strong>Bulletin semestriel</strong>
                                    <p>Le bulletin présente les notes et crédits au niveau des matières, des UE et du semestre. Le second semestre peut inclure la décision annuelle du conseil.</p>
                                </div>
                            </div>
                        `
                    )}
                </div>
            `;
        }

        return "";
    }

    /* =====================================================
       9. NAVIGATION
       ===================================================== */

    function updateNavigation(pageKey) {
        $$(".nav-link").forEach(link => {
            link.classList.toggle("active", link.dataset.page === pageKey);
        });
    }

    function navigateTo(pageKey) {
        if (!pages[pageKey]) return;
        renderPage(pageKey);
        closeSidebar();
    }

    function closeSidebar() {
        $("#sidebar")?.classList.remove("open");
        $("#sidebarOverlay")?.classList.remove("visible");
    }

    /* =====================================================
       10. MODALES ET FORMULAIRES
       ===================================================== */

    function openModal(title, subtitle, body, footer = "") {
        const root = $("#modalRoot");

        root.innerHTML = `
            <div class="modal-backdrop" data-modal-backdrop>
                <div class="modal">
                    <div class="modal-header">
                        <div>
                            <h2>${escapeHTML(title)}</h2>
                            <p>${escapeHTML(subtitle || "")}</p>
                        </div>
                        <button class="modal-close" data-modal-close aria-label="Fermer">
                            <i class="fa-solid fa-xmark"></i>
                        </button>
                    </div>
                    <div class="modal-body">${body}</div>
                    ${footer ? `<div class="modal-actions">${footer}</div>` : ""}
                </div>
            </div>
        `;
    }

    function closeModal() {
        $("#modalRoot").innerHTML = "";
    }

    function openRecordForm(pageKey, record = null) {
        const config = pages[pageKey];
        if (!config || !config.fields) return;

        const editing = Boolean(record);

        const fieldsHTML = config.fields.map(field => {
            const [key, label, type, options] = field;
            const value = record ? record[key] ?? "" : "";

            let control = "";

            if (type === "select") {
                control = `
                    <select class="form-control" name="${escapeHTML(key)}">
                        ${(options || []).map(option => `
                            <option value="${escapeHTML(option)}" ${value === option ? "selected" : ""}>
                                ${escapeHTML(option)}
                            </option>
                        `).join("")}
                    </select>
                `;
            } else {
                control = `
                    <input class="form-control"
                           type="${escapeHTML(type)}"
                           name="${escapeHTML(key)}"
                           value="${escapeHTML(value)}"
                           ${key === "email" ? 'placeholder="nom@exemple.com"' : ""}>
                `;
            }

            return `
                <div class="form-field">
                    <label>${escapeHTML(label)}</label>
                    ${control}
                </div>
            `;
        }).join("");

        openModal(
            editing ? "Modifier l'enregistrement" : config.addLabel,
            editing ? "Modifiez les informations de cet élément." : "Renseignez les informations demandées.",
            `
                <form id="recordForm" data-page="${pageKey}" data-id="${record ? record.id : ""}">
                    <div class="form-grid">${fieldsHTML}</div>
                </form>
            `,
            `
                <button class="button button-secondary" data-modal-close>Annuler</button>
                <button class="button button-primary" type="submit" form="recordForm">
                    <i class="fa-solid fa-check"></i>
                    ${editing ? "Enregistrer" : "Ajouter"}
                </button>
            `
        );
    }

    function openRecordDetails(pageKey, record) {
        const config = pages[pageKey];

        if (!config || !record) return;

        const fields = (config.fields || []).map(field => {
            const key = field[0];
            const label = field[1];

            return `
                <div class="detail-item">
                    <span>${escapeHTML(label)}</span>
                    <strong>${escapeHTML(record[key] ?? "-")}</strong>
                </div>
            `;
        }).join("");

        openModal(
            "Détail de l'enregistrement",
            "Informations enregistrées",
            `<div class="detail-grid">${fields}</div>`,
            `<button class="button button-primary" data-modal-close>Fermer</button>`
        );
    }

    function saveRecord(form) {
        const pageKey = form.dataset.page;
        const config = pages[pageKey];
        const collection = db[config.collection];

        if (!collection) return;

        const formData = new FormData(form);
        const record = {};

        config.fields.forEach(field => {
            const key = field[0];
            record[key] = String(formData.get(key) || "").trim();
        });

        const id = form.dataset.id;

        if (id) {
            const index = collection.findIndex(item => String(item.id) === String(id));
            if (index !== -1) {
                collection[index] = { ...collection[index], ...record };
            }
            toast("Enregistrement modifié.");
        } else {
            record.id = Date.now();
            collection.unshift(record);
            toast("Nouvel enregistrement ajouté.");
        }

        closeModal();
        renderPage(pageKey);
    }

    /* =====================================================
       11. ACTIONS SUR LES ENREGISTREMENTS
       ===================================================== */

    function handleRowAction(button) {
        const action = button.dataset.action;
        const id = button.dataset.id;

        const page = pages[currentPage];
        if (!page || !page.collection) return;

        const collection = db[page.collection];
        const record = collection.find(item => String(item.id) === String(id));

        if (!record) return;

        if (action === "view") {
            openRecordDetails(currentPage, record);
        }

        if (action === "edit") {
            openRecordForm(currentPage, record);
        }

        if (action === "delete") {
            openModal(
                "Supprimer cet enregistrement ?",            
            `
                    <div class="notice-card">
                        <i class="fa-solid fa-triangle-exclamation"></i>
                        <div>
                            <strong>Confirmation requise</strong>
                            <p>Voulez-vous vraiment supprimer cet élément ?</p>
                        </div>
                    </div>
                `,
                `
                    <button class="button button-secondary" data-modal-close>Annuler</button>
                    <button class="button button-danger" data-confirm-delete="${id}">
                        <i class="fa-regular fa-trash-can"></i> Supprimer
                    </button>
                `
            );
        }
    }

    function confirmDelete(id) {
        const page = pages[currentPage];
        if (!page || !page.collection) return;

        const collection = db[page.collection];
        const index = collection.findIndex(item => String(item.id) === String(id));

        if (index !== -1) {
            collection.splice(index, 1);
            closeModal();
            renderPage(currentPage);
            toast("Enregistrement supprimé.", "warning");
        }
    }

    /* =====================================================
       12. RECHERCHE DANS LES TABLEAUX
       ===================================================== */

    function filterTable(input) {
        const table = input.closest(".table-panel");
        if (!table) return;

        const query = input.value.toLocaleLowerCase("fr");
        const rows = $$("tbody tr[data-row-id]", table);

        let visible = 0;

        rows.forEach(row => {
            const matches = row.textContent.toLocaleLowerCase("fr").includes(query);
            row.style.display = matches ? "" : "none";
            if (matches) visible++;
        });

        const counter = $(".table-visible-count", table);
        if (counter) {
            counter.textContent = `${visible} enregistrement(s) affiché(s)`;
        }
    }

    function globalSearch(value) {
        const tableSearch = $(".table-search");
        if (tableSearch) {
            tableSearch.value = value;
            filterTable(tableSearch);
        }
    }

    /* =====================================================
       13. ÉVÉNEMENTS
       ===================================================== */

    function bindEvents() {

        $("#mainNavigation")?.addEventListener("click", event => {
            const link = event.target.closest("[data-page]");
            if (!link) return;

            event.preventDefault();
            navigateTo(link.dataset.page);
        });

        $("#pageContent")?.addEventListener("click", event => {

            const goButton = event.target.closest("[data-go]");
            if (goButton) {
                navigateTo(goButton.dataset.go);
                return;
            }

            const actionButton = event.target.closest("[data-action]");

            if (actionButton && actionButton.dataset.action === "generate-bulletin") {
                const inscription = $("#bulletinSelectInscription")?.value;
                const semestre = $("#bulletinSelectSemestre")?.value;
                if (!inscription || !semestre) { toast("Sélectionnez une inscription et un semestre.", "warning"); return; }
                const endpointNode = document.getElementById("calculForm:bulletinEndpoint");
                const endpoint = endpointNode?.textContent?.trim();
                if (!endpoint) { toast("Le service de génération PDF est indisponible.", "error"); return; }
                const csrf = document.getElementById("calculForm:bulletinCsrfToken")?.textContent?.trim();
                if (!csrf) { toast("Jeton de sécurité absent. Rechargez la page.", "error"); return; }
                const form = document.createElement("form");
                form.method = "POST";
                form.action = endpoint;
                form.target = "_blank";
                [["action", "generer"], ["inscription", inscription], ["semestre", semestre], ["csrfToken", csrf]].forEach(([name, value]) => {
                    const field = document.createElement("input"); field.type = "hidden"; field.name = name; field.value = value; form.appendChild(field);
                });
                document.body.appendChild(form);
                form.submit();
                form.remove();
                toast("Demande de génération envoyée. Le PDF s'ouvrira dans un nouvel onglet si le calcul courant est disponible.", "info");
                return;
            }

            if (actionButton && actionButton.dataset.action === "run-calculation") {
                const inscription = $("#calculSelectInscription")?.value;
                const semestre = $("#calculSelectSemestre")?.value;
                if (!inscription || !semestre) {
                    toast("Sélectionnez une inscription et un semestre.", "warning");
                    return;
                }
                const idInscription = document.getElementById("calculForm:idInscription");
                const idSemestre = document.getElementById("calculForm:idSemestre");
                const motif = document.getElementById("calculForm:motif");
                const submit = document.getElementById("calculForm:lancerCalcul");
                if (!idInscription || !idSemestre || !motif || !submit) {
                    toast("Le formulaire de calcul n'est pas disponible. Rechargez la page.", "error");
                    return;
                }
                idInscription.value = inscription;
                idSemestre.value = semestre;
                motif.value = $("#calculMotif")?.value?.trim() || "Calcul académique";
                actionButton.disabled = true;
                actionButton.innerHTML = '<i class="fa-solid fa-spinner fa-spin"></i> Calcul en cours...';
                submit.click();
                return;
            }

            if (actionButton) {
                const action = actionButton.dataset.action;

                if (action === "add") {
                    openRecordForm(currentPage);
                    return;
                }

                if (action === "profile") {
                    toast("La modification du profil est indisponible.", "warning");
                    return;
                }

                if (action === "password") {
                    toast("La modification du mot de passe est indisponible.", "warning");
                    return;
                }

                if (["view", "edit", "delete"].includes(action)) {
                    handleRowAction(actionButton);
                    return;
                }
            }
        });

        $("#pageContent")?.addEventListener("input", event => {
            if (event.target.classList.contains("table-search")) {
                filterTable(event.target);
            }
        });

        $("#modalRoot")?.addEventListener("click", event => {
            if (event.target.closest("[data-modal-close]") ||
                event.target.matches("[data-modal-backdrop]")) {
                closeModal();
            }

            const deleteButton = event.target.closest("[data-confirm-delete]");
            if (deleteButton) {
                confirmDelete(deleteButton.dataset.confirmDelete);
            }
        });

        $("#modalRoot")?.addEventListener("submit", event => {
            if (event.target.id === "recordForm") {
                event.preventDefault();
                saveRecord(event.target);
            }
        });

        $("#globalSearch")?.addEventListener("input", event => {
            globalSearch(event.target.value);
        });

        $("#globalSearch")?.addEventListener("keydown", event => {
            if (event.key === "Enter") {
                globalSearch(event.target.value);
            }
        });

        $("#mobileMenuButton")?.addEventListener("click", () => {
            $("#sidebar")?.classList.add("open");
            $("#sidebarOverlay")?.classList.add("visible");
        });

        $("#sidebarClose")?.addEventListener("click", closeSidebar);
        $("#sidebarOverlay")?.addEventListener("click", closeSidebar);
        
        document.addEventListener("keydown", event => {
            if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "k") {
                event.preventDefault();
                $("#globalSearch")?.focus();
            }

            if (event.key === "Escape") {
                closeModal();
                closeSidebar();
            }
        });
    }
 
    /* =====================================================
       14. INITIALISATION
       ===================================================== */

    function displayDate() {
        const element = $("#todayDate");
        if (!element) return;

        element.textContent = new Intl.DateTimeFormat("fr-FR", {
            weekday: "short",
            day: "2-digit",
            month: "short",
            year: "numeric"
        }).format(new Date());
    }

    function init() {
        displayDate();
        bindEvents();
        window.traiterRetourCalcul = function (data) {
            if (!data || data.status !== "success") return;
            const result = document.getElementById("calculForm:operationResult")?.textContent || "";
            const button = document.querySelector('[data-action="run-calculation"]');
            if (button) {
                button.disabled = false;
                button.innerHTML = '<i class="fa-solid fa-calculator"></i> Lancer le calcul';
            }
            if (result.startsWith("SUCCESS|")) {
                toast(result.substring(8), "success");
                renderPage("results");
            } else if (result.startsWith("ERROR|")) {
                toast(result.substring(6), "error");
            } else {
                toast("Le serveur n'a pas retourné de résultat exploitable.", "error");
            }
        };
        renderPage("overview");
    }

    window.addEventListener("focus", () => {
        if (currentPage === "bulletins") renderPage("bulletins");
    });

    document.addEventListener("DOMContentLoaded", init);

})();