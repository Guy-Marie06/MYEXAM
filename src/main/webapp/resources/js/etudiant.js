

(() => {
    "use strict";


    const student = {
        firstName: "Bob",
        lastName: "Mensah",
        initials: "BM",
        matricule: "ETU-2024-0187",
        email: "bob.mensah@gmail.com",
        phone: "+229 01 00 00 00 00",
        birthDate: "12/05/2003",
        establishment: "UATM GASA",
        filiere: "Systèmes Informatiques et Logiciels",
        level: "Licence 2",
        className: "SIL L2 - Groupe A",
        academicYear: "2026 - 2027",
        currentSemester: "Semestre 1"
    };

    function dateAfterDays(numberOfDays) {
        const date = new Date();
        date.setHours(12, 0, 0, 0);
        date.setDate(date.getDate() + numberOfDays);

        const year = date.getFullYear();
        const month = String(date.getMonth() + 1).padStart(2, "0");
        const day = String(date.getDate()).padStart(2, "0");

        return `${year}-${month}-${day}`;
    }

    const evaluations = [
        {
            id: 1,
            subject: "Programmation Java",
            ue: "Développement logiciel",
            type: "Composition",
            date: dateAfterDays(2),
            time: "08:00",
            duration: "2 heures",
            room: "Salle A-204"
        },
        {
            id: 2,
            subject: "Bases de données",
            ue: "Systèmes de données",
            type: "Devoir",
            date: dateAfterDays(5),
            time: "10:00",
            duration: "1 heure 30",
            room: "Salle B-102"
        },
        {
            id: 3,
            subject: "Réseaux informatiques",
            ue: "Infrastructures informatiques",
            type: "Composition",
            date: dateAfterDays(9),
            time: "14:00",
            duration: "2 heures",
            room: "Salle A-105"
        },
        {
            id: 4,
            subject: "Analyse et conception UML",
            ue: "Méthodes de conception",
            type: "Devoir",
            date: dateAfterDays(13),
            time: "08:00",
            duration: "1 heure 30",
            room: "Salle C-201"
        },
        {
            id: 5,
            subject: "Développement web",
            ue: "Développement logiciel",
            type: "Composition",
            date: dateAfterDays(19),
            time: "09:00",
            duration: "2 heures",
            room: "Salle B-203"
        }
    ];

    /*
     * Notes fictives.
     *
     * Les crédits indiqués sont ceux des matières dans
     * leur UE. Aucun seuil de validation ni aucune règle
     * de compensation n'est imposé dans cette interface.
     */

    const results = {
        S1: {
            label: "Semestre 1",
            academicYear: "2026 - 2027",
            ues: [
                {
                    name: "UE - Développement logiciel",
                    code: "UE-SIL-201",
                    credits: 8,
                    subjects: [
                        {
                            name: "Programmation Java",
                            credits: 5,
                            mark: "14,50"
                        },
                        {
                            name: "Développement web",
                            credits: 3,
                            mark: "15,00"
                        }
                    ]
                },
                {
                    name: "UE - Systèmes de données",
                    code: "UE-SIL-202",
                    credits: 6,
                    subjects: [
                        {
                            name: "Bases de données",
                            credits: 4,
                            mark: "13,50"
                        },
                        {
                            name: "Administration des données",
                            credits: 2,
                            mark: "12,00"
                        }
                    ]
                },
                {
                    name: "UE - Infrastructures informatiques",
                    code: "UE-SIL-203",
                    credits: 5,
                    subjects: [
                        {
                            name: "Réseaux informatiques",
                            credits: 3,
                            mark: "14,00"
                        },
                        {
                            name: "Systèmes d'exploitation",
                            credits: 2,
                            mark: "13,00"
                        }
                    ]
                },
                {
                    name: "UE - Méthodes de conception",
                    code: "UE-SIL-204",
                    credits: 5,
                    subjects: [
                        {
                            name: "Analyse et conception UML",
                            credits: 3,
                            mark: "16,00"
                        },
                        {
                            name: "Algorithmique",
                            credits: 2,
                            mark: "14,00"
                        }
                    ]
                }
            ]
        },

        S2: {
            label: "Semestre 2",
            academicYear: "2026 - 2027",
            ues: [
                {
                    name: "UE - Génie logiciel",
                    code: "UE-SIL-251",
                    credits: 7,
                    subjects: [
                        {
                            name: "Architecture logicielle",
                            credits: 4,
                            mark: "-"
                        },
                        {
                            name: "Gestion de projets",
                            credits: 3,
                            mark: "-"
                        }
                    ]
                },
                {
                    name: "UE - Technologies web",
                    code: "UE-SIL-252",
                    credits: 6,
                    subjects: [
                        {
                            name: "Applications web Java",
                            credits: 4,
                            mark: "-"
                        },
                        {
                            name: "Frameworks web",
                            credits: 2,
                            mark: "-"
                        }
                    ]
                }
            ]
        }
    };

    const bulletins = [
        {
            id: "S1",
            semester: "Semestre 1",
            year: "2026 - 2027",
            description: "Relevé des résultats du premier semestre.",
            status: "Affichage",
            councilDecision: false
        },
        {
            id: "S2",
            semester: "Semestre 2",
            year: "2026 - 2027",
            description: "Relevé des résultats du second semestre.",
            status: "Affichage",
            councilDecision: true
        }
    ];

    /* -----------------------------------------------------
       ÉTAT DE L'INTERFACE
    ----------------------------------------------------- */

    let currentPage = "overview";
    let currentSemester = "S1";

    const now = new Date();

    let displayedMonth = new Date(
        now.getFullYear(),
        now.getMonth(),
        1
    );

    const pageTitles = {
        overview: "Accueil",
        calendar: "Mon calendrier",
        results: "Mes résultats",
        bulletins: "Mes bulletins",
        profile: "Mon profil"
    };

    const pageContent = document.getElementById("pageContent");
    const modalRoot = document.getElementById("modalRoot");
    const toastRegion = document.getElementById("toastRegion");
    const sidebar = document.getElementById("sidebar");
    const sidebarOverlay = document.getElementById("sidebarOverlay");

    /* -----------------------------------------------------
       OUTILS
    ----------------------------------------------------- */

    function escapeHTML(value) {
        return String(value ?? "").replace(/[&<>"']/g, character => {
            const entities = {
                "&": "&amp;",
                "<": "&lt;",
                ">": "&gt;",
                '"': "&quot;",
                "'": "&#039;"
            };

            return entities[character];
        });
    }

    function parseLocalDate(dateString) {
        const [year, month, day] = dateString.split("-").map(Number);

        return new Date(year, month - 1, day);
    }

    function formatDate(dateString, options = {}) {
        const date = parseLocalDate(dateString);

        return new Intl.DateTimeFormat("fr-FR", {
            day: "numeric",
            month: "long",
            ...options
        }).format(date);
    }

    function formatLongDate(dateString) {
        return new Intl.DateTimeFormat("fr-FR", {
            weekday: "long",
            day: "numeric",
            month: "long",
            year: "numeric"
        }).format(parseLocalDate(dateString));
    }

    function getMonthName(date) {
        return new Intl.DateTimeFormat("fr-FR", {
            month: "long",
            year: "numeric"
        }).format(date);
    }

    function getInitials(firstName, lastName) {
        return (
            (firstName?.[0] || "") +
            (lastName?.[0] || "")
        ).toUpperCase();
    }

    function getTotalSubjects() {
        return Object.values(results).reduce((total, semester) => {
            return total + semester.ues.reduce((ueTotal, ue) => {
                return ueTotal + ue.subjects.length;
            }, 0);
        }, 0);
    }

    function getPublishedSubjects(semesterKey) {
        const semester = results[semesterKey];

        return semester.ues.reduce((total, ue) => {
            return total + ue.subjects.filter(subject => {
                return subject.mark !== "-";
            }).length;
        }, 0);
    }

    function getCreditsProgrammed(semesterKey) {
        return results[semesterKey].ues.reduce((total, ue) => {
            return total + ue.credits;
        }, 0);
    }

    function getUpcomingEvaluations() {
        const today = new Date();
        today.setHours(0, 0, 0, 0);

        return evaluations
            .filter(evaluation => {
                const evaluationDate = parseLocalDate(evaluation.date);
                return evaluationDate >= today;
            })
            .sort((a, b) => a.date.localeCompare(b.date));
    }

    function showToast(message, type = "success") {
        const toast = document.createElement("div");
        toast.className = `toast ${type}`;

        let icon = "fa-circle-check";

        if (type === "error") {
            icon = "fa-circle-exclamation";
        } else if (type === "warning") {
            icon = "fa-circle-info";
        }

        toast.innerHTML = `
            <i class="fa-solid ${icon}"></i>
            <span>${escapeHTML(message)}</span>
        `;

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
                <section class="modal-card" role="dialog" aria-modal="true">

                    <div class="modal-header">
                        <h3>${escapeHTML(title)}</h3>

                        <button class="modal-close"
                                data-action="close-modal"
                                aria-label="Fermer">
                            <i class="fa-solid fa-xmark"></i>
                        </button>
                    </div>

                    <div class="modal-body">
                        ${body}
                    </div>

                    ${footer ? `
                        <div class="modal-footer">
                            ${footer}
                        </div>
                    ` : ""}

                </section>
            </div>
        `;
    }

    function closeModal() {
        modalRoot.innerHTML = "";
    }

    function closeSidebar() {
        sidebar.classList.remove("open");
        sidebarOverlay.classList.remove("visible");
    }

    function openSidebar() {
        sidebar.classList.add("open");
        sidebarOverlay.classList.add("visible");
    }

    /* -----------------------------------------------------
       ÉLÉMENTS GÉNÉRAUX
    ----------------------------------------------------- */

    function updateGeneralElements() {
        const dateElement = document.querySelector("#todayDate span");

        if (dateElement) {
            dateElement.textContent = new Intl.DateTimeFormat("fr-FR", {
                day: "numeric",
                month: "long",
                year: "numeric"
            }).format(new Date());
        }

        const currentYearEl = document.getElementById("currentYear");
        if (currentYearEl) {
            currentYearEl.textContent = new Date().getFullYear();
        }

        const fullName = `${student.firstName} ${student.lastName}`;

        const studentNameEl = document.getElementById("sidebarStudentName");
        if (studentNameEl) {
            studentNameEl.textContent = fullName;
        }

        document.querySelectorAll(".topbar-user-info strong").forEach(element => {
            element.textContent = fullName;
        });

        document.querySelectorAll(".topbar-avatar, .profile-avatar").forEach(element => {
            element.textContent = student.initials;
        });
    }
    
     /* -----------------------------------------------------
       NAVIGATION
    ----------------------------------------------------- */

    function navigate(page) {
        if (!pageTitles[page]) {
            return;
        }

        currentPage = page;

        document.querySelectorAll(".nav-link").forEach(link => {
            link.classList.toggle(
                "active",
                link.dataset.page === page
            );
        });

        const breadcrumb = document.getElementById("breadcrumbCurrent");
        if (breadcrumb) {
            breadcrumb.textContent = pageTitles[page];
        }

        closeSidebar();

        renderPage(page);

        const searchInput = document.getElementById("globalSearch");

        if (searchInput) {
            searchInput.value = "";
        }
    }

    function renderPage(page) {
        pageContent.innerHTML = "";

        switch (page) {
            case "overview":
                pageContent.innerHTML = renderOverview();
                break;

            case "calendar":
                pageContent.innerHTML = renderCalendarPage();
                break;

            case "results":
                pageContent.innerHTML = renderResultsPage();
                break;

            case "bulletins":
                pageContent.innerHTML = renderBulletinsPage();
                break;

            case "profile":
                pageContent.innerHTML = renderProfilePage();
                break;

            default:
                pageContent.innerHTML = renderOverview();
        }

        pageContent.scrollTop = 0;
    }

    /* -----------------------------------------------------
       PAGE 1 - VUE D'ENSEMBLE
    ----------------------------------------------------- */

    function renderOverview() {
        const upcoming = getUpcomingEvaluations();
        const publishedS1 = getPublishedSubjects("S1");
        const publishedS2 = getPublishedSubjects("S2");
        const publishedTotal = publishedS1 + publishedS2;

        const nextEvaluations = upcoming.slice(0, 3);

        const evaluationHTML = nextEvaluations.length
            ? nextEvaluations.map(evaluation => {
                const date = parseLocalDate(evaluation.date);
                const month = new Intl.DateTimeFormat("fr-FR", {
                    month: "short"
                }).format(date);

                return `
                    <button class="evaluation-item searchable"
                            data-action="show-evaluation"
                            data-id="${evaluation.id}">

                        <div class="date-box">
                            <strong>${date.getDate()}</strong>
                            <span>${escapeHTML(month)}</span>
                        </div>

                        <div class="evaluation-info">
                            <strong>${escapeHTML(evaluation.subject)}</strong>
                            <span>
                                ${escapeHTML(evaluation.type)}
                                · ${escapeHTML(evaluation.ue)}
                            </span>
                        </div>

                        <div class="evaluation-time">
                            ${escapeHTML(evaluation.time)}
                        </div>

                    </button>
                `;
            }).join("")
            : `
                <div class="empty-state">
                    <i class="fa-regular fa-calendar-check"></i>
                    <strong>Aucune évaluation à venir</strong>
                </div>
            `;

        return `
            <section class="welcome-panel">

                <div class="welcome-content">
                    <div class="welcome-label">
                        <i class="fa-solid fa-sparkles"></i>
                        VOTRE ESPACE ACADÉMIQUE
                    </div>

                    <h2>
                        Bienvenue, <span>dans votre espace MyExam</span> !
                    </h2>

                    <p>
                        Retrouvez ici votre calendrier d'évaluations,
                        vos résultats et vos bulletins semestriels.
                    </p>
                </div>

                <div class="welcome-period">
                    <span>ANNÉE ACADÉMIQUE</span>
                    <strong>${escapeHTML(student.academicYear)}</strong>
                </div>

            </section>

            <section class="academic-strip">

                <div class="academic-item">
                    <span>Filière</span>
                    <strong>${escapeHTML(student.filiere)}</strong>
                </div>

                <div class="academic-item">
                    <span>Niveau</span>
                    <strong>${escapeHTML(student.level)}</strong>
                </div>

                <div class="academic-item">
                    <span>Classe</span>
                    <strong>${escapeHTML(student.className)}</strong>
                </div>

            </section>

            <div class="section-heading">
                <div>
                    <h2>Votre situation académique</h2>
                    <p>Quelques indicateurs relatifs à votre inscription.</p>
                </div>
            </div>

            <section class="stats-grid">

                <article class="stat-card searchable">
                    <div class="stat-top">
                        <span class="stat-icon coral">
                            <i class="fa-regular fa-calendar"></i>
                        </span>
                    </div>
                    <div class="stat-label">Évaluations à venir</div>
                    <div class="stat-value">${upcoming.length}</div>
                    <div class="stat-detail">Dans votre calendrier personnel</div>
                </article>

                <article class="stat-card searchable">
                    <div class="stat-top">
                        <span class="stat-icon lime">
                            <i class="fa-solid fa-marker"></i>
                        </span>
                    </div>
                    <div class="stat-label">Notes publiées</div>
                    <div class="stat-value">${publishedTotal}</div>
                    <div class="stat-detail">Sur les deux semestres</div>
                </article>

                <article class="stat-card searchable">
                    <div class="stat-top">
                        <span class="stat-icon dark">
                            <i class="fa-regular fa-file-pdf"></i>
                        </span>
                    </div>
                    <div class="stat-label">Bulletins semestriels</div>
                    <div class="stat-value">${bulletins.length}</div>
                    <div class="stat-detail">Deux semestres présentés</div>
                </article>

                <article class="stat-card searchable">
                    <div class="stat-top">
                        <span class="stat-icon green">
                            <i class="fa-solid fa-book-open"></i>
                        </span>
                    </div>
                    <div class="stat-label">Crédits au programme</div>
                    <div class="stat-value">${getCreditsProgrammed("S1")}</div>
                    <div class="stat-detail">Crédits associés aux UE du S1</div>
                </article>

            </section>

            <section class="content-grid">

                <article class="panel">

                    <div class="panel-header">
                        <div>
                            <h3>Prochaines évaluations</h3>
                            <p>Les prochaines dates de votre calendrier.</p>
                        </div>

                        <button class="text-link" data-page="calendar">
                            Tout voir <i class="fa-solid fa-arrow-right"></i>
                        </button>
                    </div>

                    <div class="evaluation-list">
                        ${evaluationHTML}
                    </div>

                </article>

                <article class="panel">

                    <div class="panel-header">
                        <div>
                            <h3>Mon inscription</h3>
                            <p>Résumé de votre situation administrative.</p>
                        </div>

                        <span class="tag tag-green">
                            <i class="fa-solid fa-check"></i>
                        </span>
                    </div>

                    <div class="info-list">

                        <div class="info-row">
                            <span>Matricule</span>
                            <strong>${escapeHTML(student.matricule)}</strong>
                        </div>

                        <div class="info-row">
                            <span>Année académique</span>
                            <strong>${escapeHTML(student.academicYear)}</strong>
                        </div>

                        <div class="info-row">
                            <span>Semestre courant</span>
                            <strong>${escapeHTML(student.currentSemester)}</strong>
                        </div>

                        <div class="info-row">
                            <span>Filière</span>
                            <strong>${escapeHTML(student.filiere)}</strong>
                        </div>

                        <div class="info-row">
                            <span>Classe</span>
                            <strong>${escapeHTML(student.className)}</strong>
                        </div>

                    </div>

                    <button class="btn btn-secondary"
                            style="width:100%; margin-top:14px;"
                            data-page="profile">
                        Consulter mon profil
                        <i class="fa-solid fa-arrow-right"></i>
                    </button>

                </article>
            </section>

            <section class="panel" style="margin-top: 24px;">

                <div class="panel-header">
                    <div>
                        <h3>Accès rapide</h3>
                        <p>Accédez directement aux principales informations.</p>
                    </div>
                </div>

                <div class="page-actions">

                    <button class="btn btn-dark" data-page="calendar">
                        <i class="fa-regular fa-calendar-days"></i>
                        Mon calendrier
                    </button>

                    <button class="btn btn-secondary" data-page="results">
                        <i class="fa-solid fa-chart-column"></i>
                        Mes résultats
                    </button>

                    <button class="btn btn-secondary" data-page="bulletins">
                        <i class="fa-regular fa-file-pdf"></i>
                        Mes bulletins
                    </button>

                </div>

            </section>
        `;
    }

    /* -----------------------------------------------------
       PAGE 2 — CALENDRIER
    ----------------------------------------------------- */

    function renderCalendarPage() {
        return `
            <div class="page-heading">

                <div>
                    <div class="eyebrow">ORGANISATION PERSONNELLE</div>
                    <h1>Mon calendrier</h1>
                    <p>
                        Retrouvez les évaluations programmées pour votre
                        classe, avec leur date, leur horaire et leur salle.
                    </p>
                </div>

                <div class="page-actions">
                    <span class="tag tag-dark">
                        <i class="fa-regular fa-calendar"></i>
                        ${escapeHTML(student.academicYear)}
                    </span>
                </div>

            </div>

            <section class="calendar-layout">

                <article class="panel calendar-panel">

                    <div class="calendar-toolbar">
                        <h2 id="calendarMonthTitle"></h2>

                        <div class="calendar-controls">
                            <button data-action="previous-month"
                                    aria-label="Mois précédent">
                                <i class="fa-solid fa-chevron-left"></i>
                            </button>

                            <button data-action="current-month"
                                    title="Revenir au mois actuel">
                                <i class="fa-solid fa-calendar-day"></i>
                            </button>

                            <button data-action="next-month"
                                    aria-label="Mois suivant">
                                <i class="fa-solid fa-chevron-right"></i>
                            </button>
                        </div>
                    </div>

                    <div class="calendar-weekdays">
                        <span>Lun</span>
                        <span>Mar</span>
                        <span>Mer</span>
                        <span>Jeu</span>
                        <span>Ven</span>
                        <span>Sam</span>
                        <span>Dim</span>
                    </div>

                    <div class="calendar-grid" id="calendarGrid"></div>

                    <div class="calendar-legend">
                        <span class="legend-item">
                            <span class="legend-dot"></span>
                            Évaluation programmée
                        </span>

                        <span class="legend-item">
                            <span class="legend-dot today-dot"></span>
                            Aujourd'hui
                        </span>
                    </div>

                </article>

                <aside class="schedule-side">

                    <article class="panel">
                        <div class="panel-header">
                            <div>
                                <h3>À venir</h3>
                                <p>Votre programme d'évaluations.</p>
                            </div>
                            <span class="tag tag-coral">
                                ${getUpcomingEvaluations().length}
                            </span>
                        </div>

                        <div id="upcomingSchedule"></div>
                    </article>

                    <article class="panel">
                        <div class="panel-header">
                            <div>
                                <h3>Informations utiles</h3>
                                <p>Informations affichées pour chaque évaluation.</p>
                            </div>
                        </div>

                        <div class="info-list">
                            <div class="info-row">
                                <span>Intitulé</span>
                                <strong>Matière évaluée</strong>
                            </div>

                            <div class="info-row">
                                <span>Type</span>
                                <strong>Devoir ou composition</strong>
                            </div>

                            <div class="info-row">
                                <span>Horaire</span>
                                <strong>Heure de début</strong>
                            </div>

                            <div class="info-row">
                                <span>Lieu</span>
                                <strong>Salle programmée</strong>
                            </div>
                        </div>
                    </article>

                </aside>

            </section>
        `;
    }

    function renderCalendarGrid() {
        const grid = document.getElementById("calendarGrid");
        const title = document.getElementById("calendarMonthTitle");

        if (!grid || !title) {
            return;
        }

        title.textContent = getMonthName(displayedMonth);

        const year = displayedMonth.getFullYear();
        const month = displayedMonth.getMonth();

        const firstDay = new Date(year, month, 1);
        const mondayOffset = (firstDay.getDay() + 6) % 7;

        const daysInMonth = new Date(year, month + 1, 0).getDate();

        const previousMonthDays = new Date(year, month, 0).getDate();

        const today = new Date();
        const todayKey = [
            today.getFullYear(),
            String(today.getMonth() + 1).padStart(2, "0"),
            String(today.getDate()).padStart(2, "0")
        ].join("-");

        let html = "";

        for (let index = 0; index < 42; index++) {
            let dayNumber;
            let cellDate;
            let isMuted = false;

            if (index < mondayOffset) {
                dayNumber = previousMonthDays - mondayOffset + index + 1;
                cellDate = new Date(year, month - 1, dayNumber);
                isMuted = true;
            } else if (index >= mondayOffset + daysInMonth) {
                dayNumber = index - mondayOffset - daysInMonth + 1;
                cellDate = new Date(year, month + 1, dayNumber);
                isMuted = true;
            } else {
                dayNumber = index - mondayOffset + 1;
                cellDate = new Date(year, month, dayNumber);
            }

            const dateKey = [
                cellDate.getFullYear(),
                String(cellDate.getMonth() + 1).padStart(2, "0"),
                String(cellDate.getDate()).padStart(2, "0")
            ].join("-");

            const isToday = dateKey === todayKey;

            const dayEvaluations = evaluations.filter(evaluation => {
                return evaluation.date === dateKey;
            });

            const eventsHTML = dayEvaluations.map(evaluation => `
                <button class="calendar-event"
                        data-action="show-evaluation"
                        data-id="${evaluation.id}"
                        title="${escapeHTML(evaluation.subject)}">
                    ${escapeHTML(evaluation.subject)}
                </button>
            `).join("");

            html += `
                <div class="calendar-day
                    ${isMuted ? "muted" : ""}
                    ${isToday ? "today" : ""}">

                    <span class="day-number">${dayNumber}</span>

                    ${eventsHTML}

                </div>
            `;
        }

        grid.innerHTML = html;
    }

    function renderUpcomingSchedule() {
        const container = document.getElementById("upcomingSchedule");

        if (!container) {
            return;
        }

        const upcoming = getUpcomingEvaluations();

        if (upcoming.length === 0) {
            container.innerHTML = `
                <div class="empty-state">
                    <i class="fa-regular fa-calendar-check"></i>
                    <strong>Pas d'évaluation à venir</strong>
                    <p>Votre calendrier ne contient aucune évaluation future.</p>
                </div>
            `;
            return;
        }

        container.innerHTML = upcoming.map(evaluation => `
            <div class="schedule-date-item searchable">

                <div class="schedule-time">
                    ${escapeHTML(evaluation.time)}
                </div>

                <div class="schedule-detail">
                    <strong>${escapeHTML(evaluation.subject)}</strong>
                    <span>
                        ${escapeHTML(formatDate(evaluation.date))}
                        · ${escapeHTML(evaluation.type)}
                    </span>

                    <div style="margin-top:7px;">
                        <button class="text-link"
                                data-action="show-evaluation"
                                data-id="${evaluation.id}">
                            Détails
                            <i class="fa-solid fa-arrow-right"></i>
                        </button>
                    </div>
                </div>

            </div>
        `).join("");
    }

    function initializeCalendar() {
        displayedMonth = new Date(
            new Date().getFullYear(),
            new Date().getMonth(),
            1
        );

        renderCalendarGrid();
        renderUpcomingSchedule();
    }

    /* -----------------------------------------------------
       PAGE 3 — RÉSULTATS
    ----------------------------------------------------- */

    function renderResultsPage() {
        const published = getPublishedSubjects("S1") +
            getPublishedSubjects("S2");

        const totalSubjects = getTotalSubjects();

        return `
            <div class="page-heading">

                <div>
                    <div class="eyebrow">CONSULTATION ACADÉMIQUE</div>
                    <h1>Mes résultats</h1>
                    <p>
                        Consultez vos notes publiées par matière et les crédits
                        associés aux unités d'enseignement de chaque semestre.
                    </p>
                </div>

            </div>

            <div class="semester-tabs">
                <button class="semester-tab active" data-semester="S1">
                    Semestre 1
                </button>

                <button class="semester-tab" data-semester="S2">
                    Semestre 2
                </button>
            </div>

            <div id="resultsContent"></div>
        `;
    }

    function renderSemesterResults(semesterKey) {
        const container = document.getElementById("resultsContent");

        if (!container || !results[semesterKey]) {
            return;
        }

        currentSemester = semesterKey;

        document.querySelectorAll(".semester-tab").forEach(button => {
            button.classList.toggle(
                "active",
                button.dataset.semester === semesterKey
            );
        });

        const semester = results[semesterKey];

        const allSubjects = semester.ues.flatMap(ue => ue.subjects);

        const published = allSubjects.filter(subject => {
            return subject.mark !== "-";
        }).length;
        
        const totalCredits = semester.ues.reduce((total, ue) => {
        const creditsUE = ue.subjects.reduce((ueTotal, subject) => {
        return ueTotal + subject.credits;
        }, 0);

        return total + creditsUE;
        }, 0);
        let rowsHTML = "";

        semester.ues.forEach(ue => {
            rowsHTML += `
                <tr class="ue-header">
                    <td colspan="5">
                        ${escapeHTML(ue.name)}
                        <span style="margin-left:8px; color:#898B91; font-weight:500;">
                            ${escapeHTML(ue.code)}
                        </span>
                    </td>
                </tr>
            `;

            ue.subjects.forEach(subject => {
                const markPublished = subject.mark !== "-";

                rowsHTML += `
                    <tr class="searchable">

                        <td>
                            <strong>${escapeHTML(subject.name)}</strong>
                        </td>

                        <td>
                            ${escapeHTML(ue.name.replace("UE - ", ""))}
                        </td>

                        <td>
                            ${subject.credits}
                        </td>

                        <td>
                            <span class="grade-value">
                                ${escapeHTML(subject.mark)}
                            </span>
                            ${markPublished ? "/ 20" : ""}
                        </td>

                        <td>
                            <span class="tag ${markPublished ? "tag-green" : "tag-yellow"}">
                                ${markPublished ? "Publiée" : "En attente"}
                            </span>
                        </td>

                    </tr>
                `;
            });
        });

        container.innerHTML = `

            <section class="results-summary">

                <article class="result-summary-card">
                    <span>Notes publiées</span>
                    <strong>${published} / ${allSubjects.length}</strong>
                </article>

                <article class="result-summary-card">
                    <span>Unités d'enseignement</span>
                    <strong>${semester.ues.length}</strong>
                </article>

                <article class="result-summary-card">
                    <span>Crédits au programme</span>
                    <strong>${totalCredits}</strong>
                </article>

            </section>

            <section class="panel table-panel">

                <div class="table-panel-header">
                    <h3>
                        Détail des résultats - ${escapeHTML(semester.label)}
                    </h3>

                    <span class="tag tag-dark">
                        ${escapeHTML(semester.academicYear)}
                    </span>
                </div>

                <div class="table-responsive">

                    <table class="data-table">

                        <thead>
                            <tr>
                                <th>Matière</th>
                                <th>Unité d'enseignement</th>
                                <th>Crédits</th>
                                <th>Note</th>
                                <th>Publication</th>
                            </tr>
                        </thead>

                        <tbody>
                            ${rowsHTML}
                        </tbody>

                    </table>

                </div>

            </section>

            <div class="results-note">
                <i class="fa-solid fa-circle-info"></i>
                <span>
                    Les crédits affichés correspondent aux crédits des matières
                    dans leurs UE. Ils ne représentent pas nécessairement les
                    crédits acquis. La validation d'une UE ou d'un semestre
                    dépend des règles académiques applicables.
                </span>
            </div>
        `;
    }

    /* -----------------------------------------------------
       PAGE 4 — BULLETINS
    ----------------------------------------------------- */

    function renderBulletinsPage() {
        const cardsHTML = bulletins.map(bulletin => `
            <article class="bulletin-card searchable">

                <div class="bulletin-top">
                    <div class="bulletin-icon">
                        <i class="fa-regular fa-file-pdf"></i>
                    </div>

                    <span class="tag tag-yellow">
                        ${escapeHTML(bulletin.status)}
                    </span>
                </div>

                <h3>${escapeHTML(bulletin.semester)}</h3>

                <p>${escapeHTML(bulletin.description)}</p>

                <div class="bulletin-meta">

                    <div>
                        <span>Année académique</span>
                        <strong>${escapeHTML(bulletin.year)}</strong>
                    </div>

                    <div>
                        <span>Document</span>
                        <strong>Bulletin semestriel</strong>
                    </div>

                    ${bulletin.councilDecision ? `
                        <div style="grid-column: span 2;">
                            <span>Décision annuelle</span>
                            <strong>Présentée sur le bulletin du S2</strong>
                        </div>
                    ` : ""}

                </div>

                <div class="bulletin-actions">

                    <button class="btn btn-dark btn-small"
                            data-action="preview-bulletin"
                            data-id="${bulletin.id}">
                        <i class="fa-regular fa-eye"></i>
                        Aperçu
                    </button>

                    <button class="btn btn-secondary btn-small"
                            data-action="download-bulletin"
                            data-id="${bulletin.id}">
                        <i class="fa-solid fa-download"></i>
                        Télécharger PDF
                    </button>

                </div>

            </article>
        `).join("");

        return `
            <div class="page-heading">

                <div>
                    <div class="eyebrow">DOCUMENTS ACADÉMIQUES</div>
                    <h1>Mes bulletins</h1>
                    <p>
                        Retrouvez vos relevés de résultats semestriels.
                        Chaque semestre possède son propre bulletin.
                    </p>
                </div>

            </div>

            <section class="bulletins-grid">
                ${cardsHTML}
            </section>

            <div class="results-note" style="margin-top:20px;">
                <i class="fa-solid fa-circle-info"></i>
                <span>
                    Le bulletin du second semestre peut également présenter
                    la décision annuelle du conseil. Il ne s'agit pas d'un
                    bulletin annuel distinct.
                </span>
            </div>
        `;
    }

    function previewBulletin(bulletinId) {
        const bulletin = bulletins.find(item => item.id === bulletinId);

        if (!bulletin) {
            return;
        }

        const semester = results[bulletin.id];
        const subjectCount = semester.ues.reduce((total, ue) => {
            return total + ue.subjects.length;
        }, 0);

        const publishedCount = getPublishedSubjects(bulletin.id);
        const credits = getCreditsProgrammed(bulletin.id);

        const body = `
            <div style="text-align:center; padding:8px 0 16px;">
                <div class="bulletin-icon"
                     style="margin:0 auto 13px; width:55px; height:55px;">
                    <i class="fa-regular fa-file-pdf"></i>
                </div>

                <div class="eyebrow" style="justify-content:center;">
                    MYEXAM · DOCUMENT
                </div>

                <h2 style="font-family:Manrope,sans-serif; color:#191B24; font-size:20px;">
                    ${escapeHTML(bulletin.semester)}
                </h2>

                <p style="margin-top:7px; color:#686B77; font-size:11px;">
                    ${escapeHTML(student.firstName)}
                    ${escapeHTML(student.lastName)}
                </p>

                <p style="margin-top:5px; color:#9699A3; font-size:10px;">
                    ${escapeHTML(student.matricule)}
                </p>
            </div>

            <div class="modal-info">

                <div>
                    <span>Année académique</span>
                    <strong>${escapeHTML(bulletin.year)}</strong>
                </div>

                <div>
                    <span>Filière</span>
                    <strong>${escapeHTML(student.filiere)}</strong>
                </div>

                <div>
                    <span>Matières au programme</span>
                    <strong>${subjectCount}</strong>
                </div>

                <div>
                    <span>Notes publiées</span>
                    <strong>${publishedCount} / ${subjectCount}</strong>
                </div>

                <div>
                    <span>UE au programme</span>
                    <strong>${semester.ues.length}</strong>
                </div>

                <div>
                    <span>Crédits au programme</span>
                    <strong>${credits}</strong>
                </div>

            </div>

            ${bulletin.councilDecision ? `
            ` : ""}

            <p style="margin-top:17px; color:#9699A3; font-size:9px; text-align:center;">
                Aperçu des informations de votre bulletin.
            </p>
        `;

        openModal(
            "Aperçu du bulletin",
            body,
            `
                <button class="btn btn-secondary" data-action="close-modal">
                    Fermer
                </button>
            `
        );
    }

    /* -----------------------------------------------------
       PAGE 5 — PROFIL
    ----------------------------------------------------- */

    function renderProfilePage() {
        return `
            <div class="page-heading">

                <div>
                    <div class="eyebrow">INFORMATIONS PERSONNELLES</div>
                    <h1>Mon profil</h1>
                    <p>
                        Consultez vos informations personnelles ainsi que
                        les informations liées à votre inscription actuelle.
                    </p>
                </div>

            </div>

            <section class="profile-layout">

                <article class="profile-card">

                    <h3>Mon identité</h3>

                    <div class="profile-identity">

                        <div class="profile-large-avatar">
                            ${escapeHTML(student.initials)}
                        </div>

                        <div>
                            <h2>
                                ${escapeHTML(student.firstName)}
                                ${escapeHTML(student.lastName)}
                            </h2>

                            <p>
                                Étudiant(e) · Matricule
                                ${escapeHTML(student.matricule)}
                            </p>
                        </div>

                    </div>

                    <div class="profile-fields">

                        <div class="profile-field">
                            <span>Prénom</span>
                            <strong>${escapeHTML(student.firstName)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Nom</span>
                            <strong>${escapeHTML(student.lastName)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Matricule</span>
                            <strong>${escapeHTML(student.matricule)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Date de naissance</span>
                            <strong>${escapeHTML(student.birthDate)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Adresse électronique</span>
                            <strong>${escapeHTML(student.email)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Téléphone</span>
                            <strong>${escapeHTML(student.phone)}</strong>
                        </div>

                    </div>

                </article>

                <article class="profile-card enrollment-card">

                    <span class="enrollment-accent">
                        <i class="fa-solid fa-graduation-cap"></i>
                        INSCRIPTION ACTUELLE
                    </span>

                    <h3>Mon parcours académique</h3>

                    <div class="profile-fields">

                        <div class="profile-field">
                            <span>Établissement</span>
                            <strong>${escapeHTML(student.establishment)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Année académique</span>
                            <strong>${escapeHTML(student.academicYear)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Filière</span>
                            <strong>${escapeHTML(student.filiere)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Niveau</span>
                            <strong>${escapeHTML(student.level)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Classe</span>
                            <strong>${escapeHTML(student.className)}</strong>
                        </div>

                        <div class="profile-field">
                            <span>Semestre courant</span>
                            <strong>${escapeHTML(student.currentSemester)}</strong>
                        </div>

                    </div>

                </article>

            </section>
        `;
    }

    /* -----------------------------------------------------
       DÉTAILS D'UNE ÉVALUATION
    ----------------------------------------------------- */

    function showEvaluation(evaluationId) {
        const evaluation = evaluations.find(item => {
            return item.id === Number(evaluationId);
        });

        if (!evaluation) {
            return;
        }

        const body = `
            <div class="eyebrow">ÉVALUATION PROGRAMMÉE</div>

            <h2 style="font-family:Manrope,sans-serif; font-size:19px; color:#191B24;">
                ${escapeHTML(evaluation.subject)}
            </h2>

            <p style="margin-top:7px; color:#686B77; font-size:11px;">
                ${escapeHTML(evaluation.ue)}
            </p>

            <div class="modal-info">

                <div>
                    <span>Type d'évaluation</span>
                    <strong>${escapeHTML(evaluation.type)}</strong>
                </div>

                <div>
                    <span>Date</span>
                    <strong>${escapeHTML(formatLongDate(evaluation.date))}</strong>
                </div>

                <div>
                    <span>Heure de début</span>
                    <strong>${escapeHTML(evaluation.time)}</strong>
                </div>

                <div>
                    <span>Durée</span>
                    <strong>${escapeHTML(evaluation.duration)}</strong>
                </div>

                <div style="grid-column:span 2;">
                    <span>Salle</span>
                    <strong>${escapeHTML(evaluation.room)}</strong>
                </div>

            </div>
        `;

        openModal(
            "Détails de l'évaluation",
            body,
            `
                <button class="btn btn-secondary" data-action="close-modal">
                    Fermer
                </button>
            `
        );
    }

    /* -----------------------------------------------------
       RECHERCHE LOCALE
    ----------------------------------------------------- */

    function filterCurrentPage(query) {
        const normalizedQuery = query.trim().toLocaleLowerCase("fr");

        const searchableElements = pageContent.querySelectorAll(".searchable");

        searchableElements.forEach(element => {
            const content = element.textContent.toLocaleLowerCase("fr");

            element.classList.toggle(
                "search-hidden",
                normalizedQuery !== "" && !content.includes(normalizedQuery)
            );
        });
    }

    /* -----------------------------------------------------
       ÉVÉNEMENTS DE L'INTERFACE
    ----------------------------------------------------- */

    document.addEventListener("click", event => {

        const pageButton = event.target.closest("[data-page]");

        if (pageButton) {
            event.preventDefault();
            navigate(pageButton.dataset.page);
            return;
        }

        const semesterButton = event.target.closest("[data-semester]");

        if (semesterButton) {
            renderSemesterResults(semesterButton.dataset.semester);
            return;
        }

        const actionButton = event.target.closest("[data-action]");

        if (!actionButton) {
            return;
        }

        const action = actionButton.dataset.action;

        switch (action) {

            case "show-evaluation":
                showEvaluation(actionButton.dataset.id);
                break;

            case "previous-month":
                displayedMonth.setMonth(displayedMonth.getMonth() - 1);
                renderCalendarGrid();
                break;

            case "next-month":
                displayedMonth.setMonth(displayedMonth.getMonth() + 1);
                renderCalendarGrid();
                break;

            case "current-month":
                displayedMonth = new Date(
                    new Date().getFullYear(),
                    new Date().getMonth(),
                    1
                );
                renderCalendarGrid();
                break;

            case "preview-bulletin":
                previewBulletin(actionButton.dataset.id);
                break;

            case "download-bulletin":
                showToast(
                    "Le téléchargement PDF n'est pas encore disponible.",
                    "warning"
                );
                break;

            case "close-modal":
                closeModal();
                break;

            case "backdrop-close":
                if (event.target.classList.contains("modal-backdrop")) {
                    closeModal();
                }
                break;
        }
    });

    /* -----------------------------------------------------
       BARRE DE RECHERCHE
    ----------------------------------------------------- */

    const globalSearch = document.getElementById("globalSearch");

    if (globalSearch) {
        globalSearch.addEventListener("input", event => {
            filterCurrentPage(event.target.value);
        });
    }
    
     /* -----------------------------------------------------
       MENU RESPONSIVE
    ----------------------------------------------------- */

    const menuToggle = document.getElementById("menuToggle");
    if (menuToggle) {
        menuToggle.addEventListener("click", openSidebar);
    }

    const sidebarClose = document.getElementById("sidebarClose");
    if (sidebarClose) {
        sidebarClose.addEventListener("click", closeSidebar);
    }

    if (sidebarOverlay) {
        sidebarOverlay.addEventListener("click", closeSidebar);
    }

    /* -----------------------------------------------------
       INITIALISATION
    ----------------------------------------------------- */   

    function initialize() {
        updateGeneralElements();
        navigate("overview");
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initialize);
    } else {
        initialize();
    }

})();                                                 