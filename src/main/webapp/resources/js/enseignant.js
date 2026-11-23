/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


(() => {
    "use strict";

    const teacher = {
        firstName: "Marc",
        lastName: "Ahouansou",
        initials: "MA",
        matricule: "ENS-2023-004",
        email: "marc.ahouansou@gmail.com",
        phone: "+229 01 00 00 00 00",
        speciality: "Développement logiciel",
        establishment: "UATM GASA"
    };

    const assignments = [
        {
            id: 1,
            code: "SIL-301",
            subject: "Programmation Java",
            ue: "Développement logiciel",
            className: "SIL L3 - Groupe A",
            level: "Licence 3",
            academicYear: "2026 - 2027",
            startDate: "2026-09-15",
            endDate: null,
            status: "ACTIVE",
            studentCount: 36
        },
        {
            id: 2,
            code: "SIL-204",
            subject: "Bases de données",
            ue: "Systèmes de données",
            className: "SIL L2 - Groupe A",
            level: "Licence 2",
            academicYear: "2026 - 2027",
            startDate: "2026-09-15",
            endDate: null,
            status: "ACTIVE",
            studentCount: 42
        },
        {
            id: 3,
            code: "SIL-302",
            subject: "Développement web",
            ue: "Développement logiciel",
            className: "SIL L3 - Groupe A",
            level: "Licence 3",
            academicYear: "2026 - 2027",
            startDate: "2026-09-15",
            endDate: null,
            status: "ACTIVE",
            studentCount: 36
        },
        {
            id: 4,
            code: "SIL-205",
            subject: "Analyse et conception UML",
            ue: "Méthodes de conception",
            className: "SIL L2 - Groupe B",
            level: "Licence 2",
            academicYear: "2026 - 2027",
            startDate: "2026-09-15",
            endDate: null,
            status: "ACTIVE",
            studentCount: 31
        }
    ];

    function dateRelativeToToday(offsetDays) {
        const date = new Date();
        date.setHours(12, 0, 0, 0);
        date.setDate(date.getDate() + offsetDays);
        return [
            date.getFullYear(),
            String(date.getMonth() + 1).padStart(2, "0"),
            String(date.getDate()).padStart(2, "0")
        ].join("-");
    }

    const evaluations = [
        {
            id: 501,
            label: "Devoir de Programmation Java",
            type: "DEVOIR",
            assignmentId: 1,
            date: dateRelativeToToday(-6),
            time: "08:00",
            durationMinutes: 90,
            room: "A-204",
            session: "Session de devoirs",
            originalEvaluationId: null
        },
        {
            id: 502,
            label: "Composition de Programmation Java",
            type: "COMPOSITION",
            assignmentId: 1,
            date: dateRelativeToToday(6),
            time: "08:00",
            durationMinutes: 120,
            room: "A-204",
            session: "Session de composition",
            originalEvaluationId: null
        },
        {
            id: 503,
            label: "Interrogation de Bases de données",
            type: "INTERROGATION",
            assignmentId: 2,
            date: dateRelativeToToday(3),
            time: "10:00",
            durationMinutes: 45,
            room: "B-102",
            session: "Interrogation indépendante",
            originalEvaluationId: null
        },
        {
            id: 504,
            label: "Devoir de Développement web",
            type: "DEVOIR",
            assignmentId: 3,
            date: dateRelativeToToday(10),
            time: "14:00",
            durationMinutes: 90,
            room: "B-203",
            session: "Session de devoirs",
            originalEvaluationId: null
        },
        {
            id: 505,
            label: "Rattrapage de Programmation Java",
            type: "RATTRAPAGE",
            assignmentId: 1,
            date: dateRelativeToToday(18),
            time: "08:00",
            durationMinutes: 90,
            room: "A-204",
            session: "Session de rattrapage",
            originalEvaluationId: 501
        }
    ];

    /*
     * Liste volontairement réduite pour la démonstration.
     * Ce ne sont pas les effectifs complets des classes.
     */
    const demoStudents = {
        1: [
            { id: 1001, matricule: "ETU-2024-001", firstName: "Aïcha", lastName: "Mensah" },
            { id: 1002, matricule: "ETU-2024-002", firstName: "Samuel", lastName: "Kouassi" },
            { id: 1003, matricule: "ETU-2024-003", firstName: "Nadia", lastName: "Adjovi" },
            { id: 1004, matricule: "ETU-2024-004", firstName: "Yannick", lastName: "Hounkpe" },
            { id: 1005, matricule: "ETU-2024-005", firstName: "Mireille", lastName: "Agossou" }
        ],
        2: [
            { id: 2001, matricule: "ETU-2025-021", firstName: "Ruth", lastName: "Dossou" },
            { id: 2002, matricule: "ETU-2025-022", firstName: "David", lastName: "Sossa" },
            { id: 2003, matricule: "ETU-2025-023", firstName: "Grâce", lastName: "Hountondji" },
            { id: 2004, matricule: "ETU-2025-024", firstName: "Arnaud", lastName: "Zinsou" },
            { id: 2005, matricule: "ETU-2025-025", firstName: "Estelle", lastName: "Tossou" }
        ],
        3: [
            { id: 1001, matricule: "ETU-2024-001", firstName: "Aïcha", lastName: "Mensah" },
            { id: 1002, matricule: "ETU-2024-002", firstName: "Samuel", lastName: "Kouassi" },
            { id: 1003, matricule: "ETU-2024-003", firstName: "Nadia", lastName: "Adjovi" },
            { id: 1004, matricule: "ETU-2024-004", firstName: "Yannick", lastName: "Hounkpe" },
            { id: 1005, matricule: "ETU-2024-005", firstName: "Mireille", lastName: "Agossou" }
        ],
        4: [
            { id: 3001, matricule: "ETU-2025-041", firstName: "Éric", lastName: "Gandonou" },
            { id: 3002, matricule: "ETU-2025-042", firstName: "Carole", lastName: "Boko" },
            { id: 3003, matricule: "ETU-2025-043", firstName: "Franck", lastName: "Kpadé" },
            { id: 3004, matricule: "ETU-2025-044", firstName: "Mélanie", lastName: "Yèhouénou" },
            { id: 3005, matricule: "ETU-2025-045", firstName: "Pascal", lastName: "Ahouandjinou" }
        ]
    };

    /* Notes d'exemple déjà saisies pour une partie des étudiants. */
    const gradeStore = {
        501: { 1001: "14.50", 1002: "12.00", 1003: "16.00" },
        503: { 2001: "15.00", 2002: "13.50" }
    };

    /* -----------------------------------------------------
       ÉTAT ET SÉLECTEURS
    ----------------------------------------------------- */

    const pageTitles = {
        overview: "Accueil",
        assignments: "Mes enseignements",
        evaluations: "Évaluations programmées",
        grades: "Saisie des notes",
        profile: "Mon profil"
    };

    const pageDescriptions = {
        overview: "Suivez vos affectations pédagogiques, vos évaluations et les saisies de notes à effectuer.",
        assignments: "Consultez les matières qui vous sont affectées, les UE et les classes concernées.",
        evaluations: "Retrouvez les évaluations programmées pour les matières dont vous avez la charge.",
        grades: "Saisissez les notes des étudiants pour une évaluation précise qui vous est affectée.",
        profile: "Consultez vos informations personnelles et les informations associées à votre compte enseignant."
    };

    let currentPage = "overview";
    let selectedEvaluationId = evaluations[0].id;

    const pageContent = document.getElementById("pageContent");
    const modalRoot = document.getElementById("modalRoot");
    const toastRegion = document.getElementById("toastRegion");
    const sidebar = document.getElementById("sidebar");
    const sidebarOverlay = document.getElementById("sidebarOverlay");
    const globalSearch = document.getElementById("globalSearch");

    /* -----------------------------------------------------
       OUTILS
    ----------------------------------------------------- */

    function escapeHTML(value) {
        return String(value ?? "").replace(/[&<>"']/g, character => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        })[character]);
    }

    function parseLocalDate(dateString) {
        const [year, month, day] = dateString.split("-").map(Number);
        return new Date(year, month - 1, day);
    }

    function formatDate(dateString, options = {}) {
        return new Intl.DateTimeFormat("fr-FR", {
            day: "numeric",
            month: "long",
            ...options
        }).format(parseLocalDate(dateString));
    }

    function formatLongDate(dateString) {
        return new Intl.DateTimeFormat("fr-FR", {
            weekday: "long",
            day: "numeric",
            month: "long",
            year: "numeric"
        }).format(parseLocalDate(dateString));
    }

    function formatDuration(minutes) {
        const hours = Math.floor(minutes / 60);
        const remaining = minutes % 60;
        if (hours && remaining) return `${hours} h ${remaining} min`;
        if (hours) return `${hours} h`;
        return `${remaining} min`;
    }

    function getAssignment(assignmentId) {
        return assignments.find(item => item.id === Number(assignmentId));
    }

    function getEvaluation(evaluationId) {
        return evaluations.find(item => item.id === Number(evaluationId));
    }

    function getStudentsForEvaluation(evaluation) {
        return demoStudents[evaluation.assignmentId] || [];
    }

    function getMarksForEvaluation(evaluationId) {
        return gradeStore[evaluationId] || {};
    }

    function getEnteredCount(evaluation) {
        const marks = getMarksForEvaluation(evaluation.id);
        return getStudentsForEvaluation(evaluation).filter(student => {
            return Object.prototype.hasOwnProperty.call(marks, student.id) && marks[student.id] !== "";
        }).length;
    }

    function getEvaluationsToComplete() {
        return evaluations.filter(evaluation => {
            return getEnteredCount(evaluation) < getStudentsForEvaluation(evaluation).length;
        }).length;
    }

    function getUpcomingEvaluations() {
        const today = new Date();
        today.setHours(0, 0, 0, 0);
        return evaluations
            .filter(evaluation => parseLocalDate(evaluation.date) >= today)
            .sort((a, b) => a.date.localeCompare(b.date));
    }

    function getTypeLabel(type) {
        const labels = {
            INTERROGATION: "Interrogation",
            DEVOIR: "Devoir",
            COMPOSITION: "Composition",
            RATTRAPAGE: "Rattrapage"
        };
        return labels[type] || type;
    }

    function getTypeClass(type) {
        if (type === "RATTRAPAGE") return "tag-coral";
        if (type === "COMPOSITION") return "tag-dark";
        if (type === "INTERROGATION") return "tag-yellow";
        return "tag-green";
    }

    function showToast(message, type = "success") {
        const toast = document.createElement("div");
        toast.className = `toast ${type}`;
        const icon = type === "error"
            ? "fa-circle-exclamation"
            : type === "warning"
                ? "fa-circle-info"
                : "fa-circle-check";

        toast.innerHTML = `<i class="fa-solid ${icon}"></i><span>${escapeHTML(message)}</span>`;
        toastRegion.appendChild(toast);

        window.setTimeout(() => {
            toast.style.opacity = "0";
            toast.style.transform = "translateX(12px)";
            window.setTimeout(() => toast.remove(), 250);
        }, 3500);
    }

    function openModal(title, body, footer = "") {
        modalRoot.innerHTML = `
            <div class="modal-backdrop" data-action="backdrop-close">
                <section class="modal-card" role="dialog" aria-modal="true" aria-labelledby="modalTitle">
                    <div class="modal-header">
                        <h3 id="modalTitle">${escapeHTML(title)}</h3>
                        <button class="modal-close" data-action="close-modal" aria-label="Fermer">
                            <i class="fa-solid fa-xmark"></i>
                        </button>
                    </div>
                    <div class="modal-body">${body}</div>
                    ${footer ? `<div class="modal-footer">${footer}</div>` : ""}
                </section>
            </div>`;
    }

    function closeModal() {
        modalRoot.innerHTML = "";
    }

    function closeSidebar() {
        sidebar.classList.remove("open");
        sidebarOverlay.classList.remove("visible");
    }

    function updateGlobalHeader() {
        const fullName = `${teacher.firstName} ${teacher.lastName}`;
        
        const setTxt = (id, val) => {
            const el = document.getElementById(id);
            if (el) el.textContent = val;
        };

        setTxt("sidebarTeacherName", fullName);
        setTxt("topbarTeacherName", fullName);
        setTxt("sidebarAvatar", teacher.initials);
        setTxt("topbarAvatar", teacher.initials);
        setTxt("currentYear", new Date().getFullYear());

        const todayDateEl = document.querySelector("#todayDate span");
        if (todayDateEl) {
            todayDateEl.textContent = new Intl.DateTimeFormat("fr-FR", {
                day: "numeric", month: "long", year: "numeric"
            }).format(new Date());
        }
    }

    /* -----------------------------------------------------
       EN-TÊTE DE PAGE COMMUN À TOUTES LES RUBRIQUES
       C'est cet élément qui manquait / n'était pas uniforme.
    ----------------------------------------------------- */

    function renderPageHeading(page, actionHTML = "") {
        return `
            <header class="page-heading">
                <div class="page-heading-main">
                    <div class="eyebrow">ESPACE ENSEIGNANT · MYEXAM</div>
                    <h1>${escapeHTML(pageTitles[page])}</h1>
                    <p>${escapeHTML(pageDescriptions[page])}</p>
                </div>
                ${actionHTML ? `<div class="page-heading-actions">${actionHTML}</div>` : ""}
            </header>`;
    }

    /* -----------------------------------------------------
       NAVIGATION ET RENDU
    ----------------------------------------------------- */

    function navigate(page) {
        if (!pageTitles[page]) return;

        currentPage = page;
        document.querySelectorAll(".nav-link").forEach(link => {
            link.classList.toggle("active", link.dataset.page === page);
        });
        document.getElementById("breadcrumbCurrent").textContent = pageTitles[page];
        closeSidebar();
        globalSearch.value = "";
        renderPage(page);
        pageContent.focus({ preventScroll: true });
    }

    function renderPage(page) {
        const renderers = {
            overview: renderOverview,
            assignments: renderAssignments,
            evaluations: renderEvaluations,
            grades: renderGrades,
            profile: renderProfile
        };
        pageContent.innerHTML = (renderers[page] || renderOverview)();
        if (page === "grades") renderGradeEntry();
    }

    /* -----------------------------------------------------
       PAGE 1 — VUE D'ENSEMBLE
    ----------------------------------------------------- */

    function renderOverview() {
        const upcoming = getUpcomingEvaluations().slice(0, 4);
        const assignedSubjects = new Set(assignments.map(item => item.subject)).size;
        const upcomingHTML = upcoming.length
            ? upcoming.map(evaluation => {
                const assignment = getAssignment(evaluation.assignmentId);
                const date = parseLocalDate(evaluation.date);
                const month = new Intl.DateTimeFormat("fr-FR", { month: "short" }).format(date);
                return `
                    <button class="list-item searchable" data-action="show-evaluation" data-id="${evaluation.id}">
                        <span class="item-icon"><i class="fa-regular fa-calendar-check"></i></span>
                        <span class="item-main">
                            <strong>${escapeHTML(evaluation.label)}</strong>
                            <span>${escapeHTML(assignment?.className || "Classe non précisée")} · ${escapeHTML(getTypeLabel(evaluation.type))}</span>
                        </span>
                        <span class="item-side"><strong>${date.getDate()} ${escapeHTML(month)}</strong><span>${escapeHTML(evaluation.time)}</span></span>
                    </button>`;
            }).join("")
            : `<div class="empty-state"><i class="fa-regular fa-calendar-check"></i><strong>Aucune évaluation à venir</strong><p>Votre calendrier ne contient aucune évaluation future.</p></div>`;

        return `
            ${renderPageHeading("overview", `
                <button class="btn btn-secondary" data-page="evaluations"><i class="fa-regular fa-calendar-days"></i> Voir mes évaluations</button>
                <button class="btn btn-primary" data-page="grades"><i class="fa-solid fa-pen-to-square"></i> Saisir des notes</button>
            `)}

            <section class="welcome-panel">
                <div class="welcome-content">
                    <div class="welcome-label"><i class="fa-solid fa-sparkles"></i> VOTRE ESPACE PÉDAGOGIQUE</div>
                    <h2>Bonjour, <span>${escapeHTML(teacher.firstName)}</span> !</h2>
                    <p>Retrouvez vos enseignements, les évaluations associées à vos affectations et les saisies de notes à effectuer.</p>
                </div>
                <div class="welcome-period">
                    <span>ANNÉE ACADÉMIQUE</span>
                    <strong>2026 - 2027</strong>
                </div>
            </section>

            <div class="section-heading">
                <div><h2>Vue synthétique de votre activité</h2></div>
            </div>

            <section class="stats-grid">
                <article class="stat-card searchable">
                    <div class="stat-top"><span class="stat-icon lime"><i class="fa-solid fa-book-open"></i></span></div>
                    <div class="stat-label">Affectations actives</div>
                    <div class="stat-value">${assignments.filter(item => item.status === "ACTIVE").length}</div>
                    <div class="stat-detail">Matières qui vous sont affectées</div>
                </article>
                <article class="stat-card searchable">
                    <div class="stat-top"><span class="stat-icon coral"><i class="fa-regular fa-calendar-days"></i></span></div>
                    <div class="stat-label">Évaluations à venir</div>
                    <div class="stat-value">${getUpcomingEvaluations().length}</div>
                    <div class="stat-detail">Programmées dans votre périmètre</div>
                </article>
                <article class="stat-card searchable">
                    <div class="stat-top"><span class="stat-icon dark"><i class="fa-solid fa-pen-to-square"></i></span></div>
                    <div class="stat-label">Évaluations à compléter</div>
                    <div class="stat-value">${getEvaluationsToComplete()}</div>
                    <div class="stat-detail">Au moins une note non saisie</div>
                </article>
                <article class="stat-card searchable">
                    <div class="stat-top"><span class="stat-icon green"><i class="fa-solid fa-layer-group"></i></span></div>
                    <div class="stat-label">Matières enseignées</div>
                    <div class="stat-value">${assignedSubjects}</div>
                    <div class="stat-detail">Matières distinctes dans les affectations</div>
                </article>
            </section>

            <section class="content-grid">
                <article class="panel">
                    <div class="panel-header">
                        <div><h3>Prochaines évaluations</h3><p>Évaluations programmées pour vos matières.</p></div>
                        <button class="text-link" data-page="evaluations">Tout voir <i class="fa-solid fa-arrow-right"></i></button>
                    </div>
                    <div class="item-list">${upcomingHTML}</div>
                </article>

                <article class="panel">
                    <div class="panel-header"><div><h3>Mes affectations</h3><p>Résumé de votre périmètre pédagogique.</p></div></div>
                    <div class="info-list">
                        <div class="info-row"><span>Enseignant</span><strong>${escapeHTML(teacher.firstName)} ${escapeHTML(teacher.lastName)}</strong></div>
                        <div class="info-row"><span>Matricule</span><strong>${escapeHTML(teacher.matricule)}</strong></div>
                        <div class="info-row"><span>Spécialité</span><strong>${escapeHTML(teacher.speciality)}</strong></div>
                        <div class="info-row"><span>Classes concernées</span><strong>${new Set(assignments.map(item => item.className)).size}</strong></div>
                        <div class="info-row"><span>Évaluations programmées</span><strong>${evaluations.length}</strong></div>
                    </div>
                    <button class="btn btn-secondary" style="width:100%; margin-top:14px;" data-page="assignments">Consulter mes enseignements <i class="fa-solid fa-arrow-right"></i></button>
                </article>
            </section>

            <section class="panel">
                <div class="panel-header"><div><h3>Accès rapide</h3><p>Accédez directement aux rubriques principales.</p></div></div>
                <div class="page-heading-actions">
                    <button class="btn btn-dark" data-page="assignments"><i class="fa-solid fa-book-open"></i> Mes enseignements</button>
                    <button class="btn btn-secondary" data-page="evaluations"><i class="fa-regular fa-calendar-days"></i> Évaluations programmées</button>
                    <button class="btn btn-secondary" data-page="grades"><i class="fa-solid fa-pen-to-square"></i> Saisie des notes</button>
                </div>
            </section>`;
    }

    /* -----------------------------------------------------
       PAGE 2 — MES ENSEIGNEMENTS
    ----------------------------------------------------- */

    function renderAssignments() {
        const rows = assignments.map(assignment => `
            <tr class="searchable">
                <td><strong>${escapeHTML(assignment.subject)}</strong><span class="table-subtext">${escapeHTML(assignment.code)}</span></td>
                <td>${escapeHTML(assignment.ue)}</td>
                <td><strong>${escapeHTML(assignment.className)}</strong><span class="table-subtext">${escapeHTML(assignment.level)}</span></td>
                <td>${escapeHTML(assignment.academicYear)}</td>
                <td>${escapeHTML(formatDate(assignment.startDate))}</td>
                <td><span class="tag ${assignment.status === "ACTIVE" ? "tag-green" : "tag-dark"}">${assignment.status === "ACTIVE" ? "Active" : "Terminée"}</span></td>
                <td><button class="icon-action" title="Voir les détails" data-action="show-assignment" data-id="${assignment.id}"><i class="fa-regular fa-eye"></i></button></td>
            </tr>`).join("");

        return `
            ${renderPageHeading("assignments", `<span class="tag tag-dark"><i class="fa-solid fa-book-open"></i> ${assignments.length} affectations</span>`)}
            <section class="stats-grid">
                <article class="stat-card"><div class="stat-top"><span class="stat-icon lime"><i class="fa-solid fa-book"></i></span></div><div class="stat-label">Affectations actives</div><div class="stat-value">${assignments.filter(a => a.status === "ACTIVE").length}</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon coral"><i class="fa-solid fa-users"></i></span></div><div class="stat-label">Classes concernées</div><div class="stat-value">${new Set(assignments.map(a => a.className)).size}</div><div class="stat-detail">Groupes pédagogiques distincts</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon dark"><i class="fa-solid fa-layer-group"></i></span></div><div class="stat-label">UE concernées</div><div class="stat-value">${new Set(assignments.map(a => a.ue)).size}</div><div class="stat-detail">Unités d'enseignement</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon green"><i class="fa-solid fa-calendar-check"></i></span></div><div class="stat-label">Évaluations liées</div><div class="stat-value">${evaluations.length}</div><div class="stat-detail">Programmations</div></article>
            </section>
            <section class="panel table-panel">
                <div class="table-panel-header"><h3>Liste de mes affectations</h3><span class="tag tag-green">Affectations pédagogiques</span></div>
                <div class="table-responsive">
                    <table class="data-table">
                        <thead><tr><th>Matière</th><th>UE</th><th>Classe</th><th>Année académique</th><th>Début</th><th>Statut</th><th>Détails</th></tr></thead>
                        <tbody>${rows}</tbody>
                    </table>
                </div>
            </section>`;
    }

    function showAssignment(assignmentId) {
        const assignment = getAssignment(assignmentId);
        if (!assignment) return;
        const relatedEvaluations = evaluations.filter(item => item.assignmentId === assignment.id);
        const body = `
            <div class="eyebrow">AFFECTATION PÉDAGOGIQUE</div>
            <h2 style="font:800 19px 'Manrope',sans-serif; color:#191B24;">${escapeHTML(assignment.subject)}</h2>
            <p style="margin-top:7px; color:#686B77; font-size:11px;">${escapeHTML(assignment.ue)}</p>
            <div class="modal-info">
                <div><span>Classe</span><strong>${escapeHTML(assignment.className)}</strong></div>
                <div><span>Niveau</span><strong>${escapeHTML(assignment.level)}</strong></div>
                <div><span>Année académique</span><strong>${escapeHTML(assignment.academicYear)}</strong></div>
                <div><span>Date de début</span><strong>${escapeHTML(formatLongDate(assignment.startDate))}</strong></div>
                <div><span>Effectif indicatif</span><strong>${assignment.studentCount} étudiants</strong></div>
                <div><span>Statut</span><strong>${assignment.status === "ACTIVE" ? "Active" : "Terminée"}</strong></div>
            </div>
            <div class="grade-footnote"><i class="fa-solid fa-circle-info"></i><span>${relatedEvaluations.length} évaluation(s)sont associées à cette affectation.</span></div>`;
        openModal("Détails de l'affectation", body, `<button class="btn btn-secondary" data-action="close-modal">Fermer</button>`);
    }

    /* -----------------------------------------------------
       PAGE 3 — ÉVALUATIONS PROGRAMMÉES
    ----------------------------------------------------- */

    function renderEvaluations() {
        const sorted = [...evaluations].sort((a, b) => a.date.localeCompare(b.date));
        const rows = sorted.map(evaluation => {
            const assignment = getAssignment(evaluation.assignmentId);
            const entered = getEnteredCount(evaluation);
            const total = getStudentsForEvaluation(evaluation).length;
            const origin = evaluation.originalEvaluationId
                ? `<span class="table-subtext">Origine : ${escapeHTML(getEvaluation(evaluation.originalEvaluationId)?.label || "évaluation antérieure")}</span>`
                : "";
            return `
                <tr class="searchable">
                    <td><strong>${escapeHTML(evaluation.label)}</strong>${origin}</td>
                    <td><span class="tag ${getTypeClass(evaluation.type)}">${escapeHTML(getTypeLabel(evaluation.type))}</span></td>
                    <td>${escapeHTML(assignment?.className || "—")}</td>
                    <td>${escapeHTML(formatLongDate(evaluation.date))}</td>
                    <td>${escapeHTML(evaluation.time)}</td>
                    <td>${escapeHTML(evaluation.room)}</td>
                    <td>${entered}/${total}</td>
                    <td><div class="table-actions"><button class="icon-action" title="Détails" data-action="show-evaluation" data-id="${evaluation.id}"><i class="fa-regular fa-eye"></i></button><button class="icon-action" title="Saisir les notes" data-action="grade-evaluation" data-id="${evaluation.id}"><i class="fa-solid fa-pen"></i></button></div></td>
                </tr>`;
        }).join("");

        return `
            ${renderPageHeading("evaluations", `<button class="btn btn-primary" data-page="grades"><i class="fa-solid fa-pen-to-square"></i> Accéder à la saisie</button>`)}
            <section class="stats-grid">
                <article class="stat-card"><div class="stat-top"><span class="stat-icon lime"><i class="fa-regular fa-calendar"></i></span></div><div class="stat-label">Total programmé</div><div class="stat-value">${evaluations.length}</div><div class="stat-detail">Toutes dates confondues</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon coral"><i class="fa-solid fa-hourglass-half"></i></span></div><div class="stat-label">À venir</div><div class="stat-value">${getUpcomingEvaluations().length}</div><div class="stat-detail">À partir d'aujourd'hui</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon dark"><i class="fa-solid fa-rotate"></i></span></div><div class="stat-label">Rattrapages</div><div class="stat-value">${evaluations.filter(e => e.type === "RATTRAPAGE").length}</div><div class="stat-detail">Liés à une évaluation d'origine</div></article>
                <article class="stat-card"><div class="stat-top"><span class="stat-icon green"><i class="fa-solid fa-pen-to-square"></i></span></div><div class="stat-label">Saisies à compléter</div><div class="stat-value">${getEvaluationsToComplete()}</div></article>
            </section>
            <section class="panel table-panel">
                <div class="table-panel-header"><h3>Mes évaluations</h3></div>
                <div class="table-responsive">
                    <table class="data-table">
                        <thead><tr><th>Évaluation</th><th>Type</th><th>Classe</th><th>Date</th><th>Heure</th><th>Salle</th><th>Notes saisies</th><th>Actions</th></tr></thead>
                        <tbody>${rows}</tbody>
                    </table>
                </div>
            </section>
            <div class="grade-footnote"><i class="fa-solid fa-circle-info"></i><span>Une évaluation possède une date, une heure, une durée, une salle et une affectation de référence. Le rattrapage est rattaché à l'évaluation d'origine ; il ne constitue pas un module séparé.</span></div>`;
    }

    function showEvaluation(evaluationId) {
        const evaluation = getEvaluation(evaluationId);
        if (!evaluation) return;
        const assignment = getAssignment(evaluation.assignmentId);
        const origin = evaluation.originalEvaluationId ? getEvaluation(evaluation.originalEvaluationId) : null;
        const body = `
            <div class="eyebrow">ÉVALUATION PROGRAMMÉE</div>
            <h2 style="font:800 19px 'Manrope',sans-serif; color:#191B24;">${escapeHTML(evaluation.label)}</h2>
            <p style="margin-top:7px; color:#686B77; font-size:11px;">${escapeHTML(assignment?.subject || "Matière non précisée")} · ${escapeHTML(assignment?.className || "Classe non précisée")}</p>
            <div class="modal-info">
                <div><span>Type</span><strong>${escapeHTML(getTypeLabel(evaluation.type))}</strong></div>
                <div><span>Date</span><strong>${escapeHTML(formatLongDate(evaluation.date))}</strong></div>
                <div><span>Heure de début</span><strong>${escapeHTML(evaluation.time)}</strong></div>
                <div><span>Durée</span><strong>${escapeHTML(formatDuration(evaluation.durationMinutes))}</strong></div>
                <div><span>Salle</span><strong>${escapeHTML(evaluation.room)}</strong></div>
                <div><span>Session</span><strong>${escapeHTML(evaluation.session)}</strong></div>
                ${origin ? `<div style="grid-column:span 2;"><span>Évaluation d'origine</span><strong>${escapeHTML(origin.label)}</strong></div>` : ""}
            </div>`;
        openModal("Détails de l'évaluation", body, `
            <button class="btn btn-secondary" data-action="close-modal">Fermer</button>
            <button class="btn btn-primary" data-action="grade-evaluation" data-id="${evaluation.id}"><i class="fa-solid fa-pen-to-square"></i> Saisir les notes</button>`);
    }

    /* -----------------------------------------------------
       PAGE 4 — SAISIE DES NOTES
       Une ligne de note appartient à une évaluation et une
       inscription. Pas de colonne de note finale inventée.
    ----------------------------------------------------- */

    function renderGrades() {
        const options = evaluations.map(evaluation => {
            const assignment = getAssignment(evaluation.assignmentId);
            return `<option value="${evaluation.id}" ${evaluation.id === selectedEvaluationId ? "selected" : ""}>${escapeHTML(evaluation.label)} — ${escapeHTML(assignment?.className || "")}</option>`;
        }).join("");

        return `
            ${renderPageHeading("grades", `<span class="tag tag-yellow"><i class="fa-solid fa-flask"></i>`)}
            <section class="panel">
                <div class="toolbar-row">
                    <div class="field-group" style="flex:1; min-width:230px;">
                        <label for="evaluationSelect">CHOISIR UNE ÉVALUATION</label>
                        <select class="field-control" id="evaluationSelect" style="width:100%;">
                            ${options}
                        </select>
                    </div>
                    <div class="page-heading-actions">
                        <button class="btn btn-secondary" data-action="show-selected-evaluation"><i class="fa-regular fa-eye"></i> Détails</button>
                    </div>
                </div>
                <div id="gradeEvaluationMeta"></div>
            </section>
            <div id="gradeEntryArea" style="margin-top:16px;"></div>`;
    }

    function renderGradeEntry() {
        const container = document.getElementById("gradeEntryArea");
        const meta = document.getElementById("gradeEvaluationMeta");
        const evaluation = getEvaluation(selectedEvaluationId);
        if (!container || !meta || !evaluation) return;

        const assignment = getAssignment(evaluation.assignmentId);
        const students = getStudentsForEvaluation(evaluation);
        const marks = getMarksForEvaluation(evaluation.id);
        const entered = getEnteredCount(evaluation);

        meta.innerHTML = `
            <div class="info-list" style="margin-top:14px;">
                <div class="info-row"><span>Évaluation</span><strong>${escapeHTML(evaluation.label)}</strong></div>
                <div class="info-row"><span>Matière / UE</span><strong>${escapeHTML(assignment?.subject || "—")} · ${escapeHTML(assignment?.ue || "—")}</strong></div>
                <div class="info-row"><span>Classe</span><strong>${escapeHTML(assignment?.className || "—")}</strong></div>
                <div class="info-row"><span>Type / Date</span><strong>${escapeHTML(getTypeLabel(evaluation.type))} · ${escapeHTML(formatLongDate(evaluation.date))}</strong></div>
            </div>`;

        const rows = students.map((student, index) => {
            const value = Object.prototype.hasOwnProperty.call(marks, student.id) ? marks[student.id] : "";
            return `
                <tr class="searchable">
                    <td>${index + 1}</td>
                    <td><strong>${escapeHTML(student.lastName)} ${escapeHTML(student.firstName)}</strong></td>
                    <td>${escapeHTML(student.matricule)}</td>
                    <td><input class="grade-input" type="number" min="0" max="20" step="0.01" inputmode="decimal" data-grade-student="${student.id}" value="${escapeHTML(value)}" aria-label="Note de ${escapeHTML(student.firstName)} ${escapeHTML(student.lastName)} sur 20"></td>
                    <td><span class="tag ${value !== "" ? "tag-green" : "tag-yellow"}">${value !== "" ? "Saisie" : "À saisir"}</span></td>
                </tr>`;
        }).join("");

        container.innerHTML = `
            <section class="grade-summary">
                <article class="grade-summary-card"><span>Étudiants de l'extrait</span><strong>${students.length}</strong></article>
                <article class="grade-summary-card"><span>Notes saisies</span><strong>${entered} / ${students.length}</strong></article>
                <article class="grade-summary-card"><span>Notes restantes</span><strong>${Math.max(0, students.length - entered)}</strong></article>
            </section>
            <section class="panel table-panel">
                <div class="table-panel-header">
                    <h3>Notes de l'évaluation sélectionnée</h3>
                    <span class="tag tag-dark">Barème : 0 à 20</span>
                </div>
                <div class="table-responsive">
                    <table class="data-table" style="min-width:650px;">
                        <thead><tr><th>N°</th><th>Étudiant</th><th>Matricule</th><th>Note / 20</th><th>État de la saisie</th></tr></thead>
                        <tbody>${rows}</tbody>
                    </table>
                </div>
                <div style="display:flex; justify-content:flex-end; padding:15px 18px;">
                    <button class="btn btn-primary" data-action="save-grades"><i class="fa-solid fa-floppy-disk"></i> Enregistrer la saisie</button>
                </div>
            </section> `;
    }

    function saveGradesLocally() {
        const evaluation = getEvaluation(selectedEvaluationId);
        if (!evaluation) return;

        const inputs = [...pageContent.querySelectorAll("[data-grade-student]")];
        const updated = { ...getMarksForEvaluation(evaluation.id) };
        let hasError = false;

        inputs.forEach(input => {
            input.classList.remove("invalid");
            const raw = input.value.trim();
            const studentId = input.dataset.gradeStudent;

            if (raw === "") {
                delete updated[studentId];
                return;
            }

            const numeric = Number(raw);
            if (!Number.isFinite(numeric) || numeric < 0 || numeric > 20) {
                input.classList.add("invalid");
                hasError = true;
                return;
            }

            updated[studentId] = numeric.toFixed(2);
        });

        if (hasError) {
            showToast("Certaines notes sont invalides. Saisissez une valeur comprise entre 0 et 20.", "error");
            return;
        }

        gradeStore[evaluation.id] = updated;
        renderGradeEntry();
        showToast("Saisie mise à jour.", "warning");
    }

    /* -----------------------------------------------------
       PAGE 5 — PROFIL
    ----------------------------------------------------- */

    function renderProfile() {
        return `
            ${renderPageHeading("profile")}
            <section class="profile-layout">
                <article class="profile-card">
                    <h3>Informations personnelles</h3>
                    <div class="profile-identity">
                        <div class="profile-large-avatar">${escapeHTML(teacher.initials)}</div>
                        <div><h2>${escapeHTML(teacher.firstName)} ${escapeHTML(teacher.lastName)}</h2><p>Enseignant · ${escapeHTML(teacher.matricule)}</p></div>
                    </div>
                    <div class="profile-fields">
                        <div class="profile-field"><span>Prénom</span><strong>${escapeHTML(teacher.firstName)}</strong></div>
                        <div class="profile-field"><span>Nom</span><strong>${escapeHTML(teacher.lastName)}</strong></div>
                        <div class="profile-field"><span>Matricule enseignant</span><strong>${escapeHTML(teacher.matricule)}</strong></div>
                        <div class="profile-field"><span>Spécialité</span><strong>${escapeHTML(teacher.speciality)}</strong></div>
                        <div class="profile-field"><span>Adresse électronique</span><strong>${escapeHTML(teacher.email)}</strong></div>
                        <div class="profile-field"><span>Téléphone</span><strong>${escapeHTML(teacher.phone)}</strong></div>
                    </div>
                </article>
                <article class="profile-card profile-card-dark">
                    <span class="profile-accent"><i class="fa-solid fa-chalkboard-user"></i> COMPTE ENSEIGNANT</span>
                    <h3>Informations professionnelles</h3>
                    <div class="profile-fields">
                        <div class="profile-field"><span>Rôle</span><strong>Enseignant</strong></div>
                        <div class="profile-field"><span>Établissement</span><strong>${escapeHTML(teacher.establishment)}</strong></div>
                        <div class="profile-field"><span>Affectations</span><strong>${assignments.length}</strong></div>
                        <div class="profile-field"><span>Matières distinctes</span><strong>${new Set(assignments.map(a => a.subject)).size}</strong></div>
                    </div>
                </article>
            </section>`;
    }

    /* -----------------------------------------------------
       RECHERCHE DANS LA RUBRIQUE ACTIVE
    ----------------------------------------------------- */

    function filterCurrentPage(query) {
        const normalized = query.trim().toLocaleLowerCase("fr");
        pageContent.querySelectorAll(".searchable").forEach(element => {
            const text = element.textContent.toLocaleLowerCase("fr");
            element.classList.toggle("search-hidden", normalized !== "" && !text.includes(normalized));
        });
    }

    document.addEventListener("click", event => {
        const pageButton = event.target.closest("[data-page]");
        if (pageButton) {
            event.preventDefault();
            navigate(pageButton.dataset.page);
            return;
        }

        const actionButton = event.target.closest("[data-action]");
        if (!actionButton) return;

        const action = actionButton.dataset.action;
        const id = actionButton.dataset.id;

        switch (action) {
            case "show-assignment":
                showAssignment(id);
                break;
            case "show-evaluation":
                showEvaluation(id);
                break;
            case "grade-evaluation":
                selectedEvaluationId = Number(id);
                closeModal();
                navigate("grades");
                break;
            case "show-selected-evaluation":
                showEvaluation(selectedEvaluationId);
                break;
            case "save-grades":
                saveGradesLocally();
                break;
            case "close-modal":
                closeModal();
                break;
            case "backdrop-close":
                if (event.target.classList.contains("modal-backdrop")) closeModal();
                break;
        }
    });

    document.addEventListener("change", event => {
        if (event.target.id === "evaluationSelect") {
            selectedEvaluationId = Number(event.target.value);
            renderGradeEntry();
        }
    });

    if (globalSearch) {
        globalSearch.addEventListener("input", event => filterCurrentPage(event.target.value));
    }

    document.addEventListener("keydown", event => {
        if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "k") {
            event.preventDefault();
            if (globalSearch) globalSearch.focus();
        }
        if (event.key === "Escape") {
            closeModal();
            closeSidebar();
        }
    });

    const menuToggle = document.getElementById("menuToggle");
    if (menuToggle) {
        menuToggle.addEventListener("click", () => {
            if (sidebar) sidebar.classList.add("open");
            if (sidebarOverlay) sidebarOverlay.classList.add("visible");
        });
    }

    const sidebarClose = document.getElementById("sidebarClose");
    if (sidebarClose) {
        sidebarClose.addEventListener("click", closeSidebar);
    }

    if (sidebarOverlay) {
        sidebarOverlay.addEventListener("click", closeSidebar);
    }
    
    const logoutButton = document.getElementById("logoutButton");
    if (logoutButton) {
        logoutButton.addEventListener("click", () => {
            // Optionnel : afficher un toast de déconnexion
            if (typeof showToast === "function") {
                showToast("Fermeture de la session...", "warning");
            }
            
            // Simulation d'un délai avant la redirection (ou immédiat)
            setTimeout(() => {
                // Redirection vers votre page de connexion
                window.location.href = "../auth/Login.xhtml"; 
            }, 800);
        });
    } 

    /* -----------------------------------------------------
       INITIALISATION ULTRA-SÉCURISÉE
    ----------------------------------------------------- */

    function initialize() {
        const contentContainer = document.getElementById("pageContent");
        if (!contentContainer) {
            setTimeout(initialize, 50);
            return;
        }

        try {
            updateGlobalHeader();
            navigate("overview");
        } catch (e) {
            console.error("Erreur lors de l'initialisation de l'enseignant :", e);
        }
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initialize);
    } else {
        initialize();
    }

})();