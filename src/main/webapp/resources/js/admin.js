/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

(() => {
    "use strict";

    const $ = (selector, parent = document) =>
        parent.querySelector(selector);

    const $$ = (selector, parent = document) =>
        [...parent.querySelectorAll(selector)];

    const escapeHTML = value => String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[char]);

    const initials = name =>
        String(name || "")
            .trim()
            .split(/\s+/)
            .slice(0, 2)
            .map(part => part.charAt(0).toUpperCase())
            .join("") || "-";

    const formatNumber = value =>
        new Intl.NumberFormat("fr-FR").format(Number(value) || 0);

    const today = new Date();

    const formatDate = value => {
        if (!value) return "-";

        const date = new Date(value + (String(value).length === 10 ? "T00:00:00" : ""));

        if (Number.isNaN(date.getTime())) return value;

        return new Intl.DateTimeFormat("fr-FR", {
            day: "2-digit",
            month: "short",
            year: "numeric"
        }).format(date);
    };

    const slugify = value =>
        String(value || "")
            .normalize("NFD")
            .replace(/[\u0300-\u036f]/g, "")
            .toLowerCase()
            .replace(/[^a-z0-9]+/g, "-")
            .replace(/(^-|-$)/g, "");

    function toast(message, type = "success") {
        const region = $("#toastRegion");
        if (!region) return;

        const icon = type === "error"
            ? "fa-circle-exclamation"
            : type === "warning"
                ? "fa-triangle-exclamation"
                : "fa-circle-check";

        const element = document.createElement("div");
        element.className = `toast ${type}`;
        element.innerHTML = `
            <i class="fa-solid ${icon}"></i>
            <span>${escapeHTML(message)}</span>
        `;

        region.appendChild(element);

        window.setTimeout(() => {
            element.style.opacity = "0";
            element.style.transform = "translateX(15px)";

            window.setTimeout(() => element.remove(), 250);
        }, 3500);
    }

    function statusClass(value) {
        const status = String(value || "").toLowerCase();

        if (
            ["actif", "active", "validée", "validee", "validé",
             "validé(e)", "terminée", "terminee", "généré",
             "genere", "disponible", "en cours"].includes(status)
        ) {
            return "status-active";
        }

        if (
            ["en attente", "programmée", "programmee", "brouillon",
             "prévue", "prevue", "à venir", "a venir", "planifiée",
             "planifiee"].includes(status)
        ) {
            return "status-pending";
        }

        if (
            ["annulée", "annulee", "inactif", "inactive",
             "archivée", "archivee", "clôturée", "cloturee"].includes(status)
        ) {
            return "status-inactive";
        }

        if (["refusée", "refusee", "supprimée", "supprimee"].includes(status)) {
            return "status-danger";
        }

        return "status-info";
    }

    function statusHTML(value) {
        return `<span class="status-pill ${statusClass(value)}">${escapeHTML(value || "Non défini")}</span>`;
    }

    function entityHTML(name, secondary = "") {
        return `
            <div class="entity-cell">
                <div class="entity-avatar">${escapeHTML(initials(name))}</div>
                <div>
                    <span class="entity-name">${escapeHTML(name)}</span>
                    ${secondary ? `<span class="entity-meta">${escapeHTML(secondary)}</span>` : ""}
                </div>
            </div>
        `;
    }

    /* =====================================================
       2. DONNÉES DE DÉMONSTRATION
       ===================================================== */

    const data = {

        students: [
            {
                id: 1,
                matricule: "ETU-2026-001",
                name: "Jin Woo",
                email: "aicha.soglo@gmaill.com",
                phone: "+229 01 90 00 00 01",
                gender: "Féminin",
                status: "Actif"
            },
            {
                id: 2,
                matricule: "ETU-2026-002",
                name: "Kévin Hounkpatin",
                email: "kevin.h@gmail.com",
                phone: "+229 01 90 00 00 02",
                gender: "Masculin",
                status: "Actif"
            },
            {
                id: 3,
                matricule: "ETU-2026-003",
                name: "Grâce Adjakpa",
                email: "grace.adjakpa@gmail.com",
                phone: "+229 01 90 00 00 03",
                gender: "Féminin",
                status: "Actif"
            },
            {
                id: 4,
                matricule: "ETU-2026-004",
                name: "David Ahouandjinou",
                email: "david.a@gmail.com",
                phone: "+229 01 90 00 00 04",
                gender: "Masculin",
                status: "Inactif"
            },
            {
                id: 5,
                matricule: "ETU-2026-005",
                name: "Mireille Dossou",
                email: "mireille.d@gmail.com",
                phone: "+229 01 90 00 00 05",
                gender: "Féminin",
                status: "Actif"
            }
        ],

        teachers: [
            {
                id: 1,
                matricule: "ENS-001",
                name: "Dr. Jean Koffi",
                specialty: "Informatique",
                email: "jean.koffi@gmail.com",
                phone: "+229 01 91 00 00 01",
                status: "Actif"
            },
            {
                id: 2,
                matricule: "ENS-002",
                name: "Mme. Clarisse Mensah",
                specialty: "Mathématiques",
                email: "clarisse.m@gmail.com",
                phone: "+229 01 91 00 00 02",
                status: "Actif"
            },
            {
                id: 3,
                matricule: "ENS-003",
                name: "M. Arnaud Zinsou",
                specialty: "Réseaux",
                email: "arnaud.z@gmail.com",
                phone: "+229 01 91 00 00 03",
                status: "Inactif"
            },
            {
                id: 4,
                matricule: "ENS-004",
                name: "Mme. Nadia Tchibozo",
                specialty: "Gestion",
                email: "nadia.t@gmail.com",
                phone: "+229 01 91 00 00 04",
                status: "Actif"
            }
        ],

        managers: [
            {
                id: 1,
                name: "M. Pascal Agossou",
                email: "pascal.agossou@gmail.com",
                scope: "Filière Informatique",
                phone: "+229 01 92 00 00 01",
                status: "Actif"
            },
            {
                id: 2,
                name: "Mme. Élodie Hounsa",
                email: "elodie.h@gmail.com",
                scope: "Filière Gestion",
                phone: "+229 01 92 00 00 02",
                status: "Actif"
            }
        ],

        enrollments: [
            {
                id: 1,
                student: "Aïcha Soglo",
                matricule: "ETU-2026-001",
                academicYear: "2026-2027",
                track: "Informatique",
                level: "Licence 2",
                className: "SIL-L2-A",
                date: "2026-09-15",
                status: "Validée"
            },
            {
                id: 2,
                student: "Kévin Hounkpatin",
                matricule: "ETU-2026-002",
                academicYear: "2026-2027",
                track: "Informatique",
                level: "Licence 2",
                className: "SIL-L2-A",
                date: "2026-09-16",
                status: "Validée"
            },
            {
                id: 3,
                student: "Grâce Adjakpa",
                matricule: "ETU-2026-003",
                academicYear: "2026-2027",
                track: "Gestion",
                level: "Licence 1",
                className: "GEST-L1",
                date: "2026-09-20",
                status: "En attente"
            },
            {
                id: 4,
                student: "David Ahouandjinou",
                matricule: "ETU-2026-004",
                academicYear: "2025-2026",
                track: "Informatique",
                level: "Licence 1",
                className: "SIL-L1-A",
                date: "2025-09-10",
                status: "Validée"
            }
        ],

        academicYears: [
            {
                id: 1,
                label: "2026-2027",
                startDate: "2026-09-01",
                endDate: "2027-07-31",
                status: "Active"
            },
            {
                id: 2,
                label: "2025-2026",
                startDate: "2025-09-01",
                endDate: "2026-07-31",
                status: "Clôturée"
            },
            {
                id: 3,
                label: "2024-2025",
                startDate: "2024-09-01",
                endDate: "2025-07-31",
                status: "Clôturée"
            }
        ],

        tracks: [
            {
                id: 1,
                code: "SIL",
                label: "Systèmes Informatiques et Logiciels",
                establishment: "Établissement principal",
                status: "Active"
            },
            {
                id: 2,
                code: "GEST",
                label: "Gestion des entreprises",
                establishment: "Établissement principal",
                status: "Active"
            },
            {
                id: 3,
                code: "RIT",
                label: "Réseaux et Infrastructures",
                establishment: "Établissement principal",
                status: "Active"
            }
        ],

        levels: [
            {
                id: 1,
                label: "Licence 1",
                code: "L1",
                track: "SIL",
                cycle: "Licence",
                status: "Actif"
            },
            {
                id: 2,
                label: "Licence 2",
                code: "L2",
                track: "SIL",
                cycle: "Licence",
                status: "Actif"
            },
            {
                id: 3,
                label: "Licence 3",
                code: "L3",
                track: "SIL",
                cycle: "Licence",
                status: "Actif"
            },
            {
                id: 4,
                label: "Licence 1",
                code: "L1",
                track: "GEST",
                cycle: "Licence",
                status: "Actif"
            }
        ],

        classes: [
            {
                id: 1,
                code: "SIL-L1-A",
                label: "SIL Licence 1 - Groupe A",
                track: "SIL",
                level: "Licence 1",
                capacity: 45,
                status: "Active"
            },
            {
                id: 2,
                code: "SIL-L2-A",
                label: "SIL Licence 2 - Groupe A",
                track: "SIL",
                level: "Licence 2",
                capacity: 40,
                status: "Active"
            },
            {
                id: 3,
                code: "SIL-L3-A",
                label: "SIL Licence 3 - Groupe A",
                track: "SIL",
                level: "Licence 3",
                capacity: 35,
                status: "Active"
            },
            {
                id: 4,
                code: "GEST-L1",
                label: "Gestion Licence 1",
                track: "GEST",
                level: "Licence 1",
                capacity: 50,
                status: "Active"
            }
        ],

        semesters: [
            {
                id: 1,
                label: "Semestre 1",
                code: "S1",
                academicYear: "2026-2027",
                startDate: "2026-09-15",
                endDate: "2027-01-15",
                status: "En cours"
            },
            {
                id: 2,
                label: "Semestre 2",
                code: "S2",
                academicYear: "2026-2027",
                startDate: "2027-02-01",
                endDate: "2027-06-30",
                status: "À venir"
            }
        ],

        ues: [
            {
                id: 1,
                code: "UE-SIL-101",
                label: "Fondamentaux de l'informatique",
                semester: "Semestre 1",
                program: "SIL - Licence 1",
                subjectCount: 3,
                status: "Active"
            },
            {
                id: 2,
                code: "UE-SIL-201",
                label: "Développement logiciel",
                semester: "Semestre 1",
                program: "SIL - Licence 2",
                subjectCount: 3,
                status: "Active"
            },
            {
                id: 3,
                code: "UE-SIL-202",
                label: "Bases de données",
                semester: "Semestre 1",
                program: "SIL - Licence 2",
                subjectCount: 2,
                status: "Active"
            },
            {
                id: 4,
                code: "UE-GEST-101",
                label: "Fondamentaux de gestion",
                semester: "Semestre 1",
                program: "GEST - Licence 1",
                subjectCount: 2,
                status: "Active"
            }
        ],

        subjects: [
            {
                id: 1,
                code: "MAT-201",
                label: "Algorithmique avancée",
                ue: "Développement logiciel",
                semester: "Semestre 1",
                credits: 4,
                status: "Active"
            },
            {
                id: 2,
                code: "DEV-202",
                label: "Programmation Java",
                ue: "Développement logiciel",
                semester: "Semestre 1",
                credits: 5,
                status: "Active"
            },
            {
                id: 3,
                code: "BDD-201",
                label: "Bases de données relationnelles",
                ue: "Bases de données",
                semester: "Semestre 1",
                credits: 4,
                status: "Active"
            },
            {
                id: 4,
                code: "BDD-202",
                label: "Administration des bases de données",
                ue: "Bases de données",
                semester: "Semestre 1",
                credits: 3,
                status: "Active"
            },
            {
                id: 5,
                code: "GEST-101",
                label: "Introduction à la gestion",
                ue: "Fondamentaux de gestion",
                semester: "Semestre 1",
                credits: 4,
                status: "Active"
            }
        ],

        programVersions: [
            {
                id: 1,
                label: "Programme SIL L1",
                track: "SIL",
                level: "Licence 1",
                academicYear: "2026-2027",
                version: "V2.0",
                date: "2026-08-20",
                status: "Active"
            },
            {
                id: 2,
                label: "Programme SIL L2",
                track: "SIL",
                level: "Licence 2",
                academicYear: "2026-2027",
                version: "V1.0",
                date: "2026-08-22",
                status: "Active"
            },
            {
                id: 3,
                label: "Programme SIL L1",
                track: "SIL",
                level: "Licence 1",
                academicYear: "2025-2026",
                version: "V1.0",
                date: "2025-08-15",
                status: "Archivée"
            }
        ],

        assignments: [
            {
                id: 1,
                teacher: "Dr. Jean Koffi",
                subject: "Programmation Java",
                className: "SIL-L2-A",
                academicYear: "2026-2027",
                startDate: "2026-09-10",
                endDate: "2027-07-15",
                status: "Active"
            },
            {
                id: 2,
                teacher: "Dr. Jean Koffi",
                subject: "Algorithmique avancée",
                className: "SIL-L2-A",
                academicYear: "2026-2027",
                startDate: "2026-09-10",
                endDate: "2027-07-15",
                status: "Active"
            },
            {
                id: 3,
                teacher: "Mme. Clarisse Mensah",
                subject: "Bases de données relationnelles",
                className: "SIL-L2-A",
                academicYear: "2026-2027",
                startDate: "2026-09-10",
                endDate: "2027-07-15",
                status: "Active"
            },
            {
                id: 4,
                teacher: "M. Arnaud Zinsou",
                subject: "Réseaux informatiques",
                className: "SIL-L1-A",
                academicYear: "2025-2026",
                startDate: "2025-09-10",
                endDate: "2026-07-15",
                status: "Archivée"
            }
        ],

        sessions: [
            {
                id: 1,
                label: "Session normale - S1",
                type: "Normale",
                semester: "Semestre 1",
                academicYear: "2026-2027",
                startDate: "2026-11-16",
                endDate: "2026-12-05",
                status: "Programmée"
            },
            {
                id: 2,
                label: "Session de rattrapage - S1",
                type: "Rattrapage",
                semester: "Semestre 1",
                academicYear: "2026-2027",
                startDate: "2027-01-20",
                endDate: "2027-01-30",
                status: "À venir"
            },
            {
                id: 3,
                label: "Session normale - S2",
                type: "Normale",
                semester: "Semestre 2",
                academicYear: "2026-2027",
                startDate: "2027-05-15",
                endDate: "2027-06-05",
                status: "À venir"
            }
        ],

        evaluations: [
            {
                id: 1,
                label: "Devoir de programmation Java",
                type: "Devoir",
                subject: "Programmation Java",
                className: "SIL-L2-A",
                date: "2026-11-18",
                startTime: "08:00",
                duration: "02:00",
                room: "Salle A101",
                status: "Programmée"
            },
            {
                id: 2,
                label: "Composition de bases de données",
                type: "Composition",
                subject: "Bases de données relationnelles",
                className: "SIL-L2-A",
                date: "2026-11-21",
                startTime: "10:00",
                duration: "02:00",
                room: "Salle B202",
                status: "Programmée"
            },
            {
                id: 3,
                label: "Interrogation d'algorithmique",
                type: "Interrogation",
                subject: "Algorithmique avancée",
                className: "SIL-L2-A",
                date: "2026-11-24",
                startTime: "14:00",
                duration: "01:00",
                room: "Salle A101",
                status: "À venir"
            },
            {
                id: 4,
                label: "Devoir d'introduction à la gestion",
                type: "Devoir",
                subject: "Introduction à la gestion",
                className: "GEST-L1",
                date: "2026-10-20",
                startTime: "08:00",
                duration: "01:30",
                room: "Salle C103",
                status: "Terminée"
            }
        ],

        rooms: [
            {
                id: 1,
                code: "A101",
                label: "Salle A101",
                building: "Bâtiment A",
                capacity: 50,
                type: "Salle de cours",
                status: "Disponible"
            },
            {
                id: 2,
                code: "B202",
                label: "Salle B202",
                building: "Bâtiment B",
                capacity: 35,
                type: "Salle informatique",
                status: "Disponible"
            },
            {
                id: 3,
                code: "C103",
                label: "Salle C103",
                building: "Bâtiment C",
                capacity: 60,
                type: "Salle de cours",
                status: "Occupée"
            },
            {
                id: 4,
                code: "A204",
                label: "Salle A204",
                building: "Bâtiment A",
                capacity: 25,
                type: "Salle de réunion",
                status: "Disponible"
            }
        ],

        rules: [
            {
                id: 1,
                label: "Pondération devoir",
                category: "Calcul des notes",
                value: "40 %",
                description: "Part du devoir dans la note de la matière.",
                status: "Actif"
            },
            {
                id: 2,
                label: "Pondération composition",
                category: "Calcul des notes",
                value: "60 %",
                description: "Part de la composition dans la note de la matière.",
                status: "Actif"
            },
            {
                id: 3,
                label: "Note minimale de validation",
                category: "Validation",
                value: "10 / 20",
                description: "Seuil indicatif de validation d'une matière.",
                status: "Actif"
            },
            {
                id: 4,
                label: "Crédits semestriels",
                category: "Crédits",
                value: "30",
                description: "Objectif de crédits du semestre.",
                status: "Actif"
            },
            {
                id: 5,
                label: "Rattrapage",
                category: "Évaluations",
                value: "Devoir / Composition",
                description: "Le rattrapage porte sur l'évaluation principale concernée.",
                status: "Actif"
            }
        ],

        bulletins: [
            {
                id: 1,
                student: "Aïcha Soglo",
                matricule: "ETU-2026-001",
                academicYear: "2025-2026",
                semester: "Semestre 1",
                generatedAt: "2026-02-10",
                status: "Généré"
            },
            {
                id: 2,
                student: "Kévin Hounkpatin",
                matricule: "ETU-2026-002",
                academicYear: "2025-2026",
                semester: "Semestre 1",
                generatedAt: "2026-02-10",
                status: "Généré"
            },
            {
                id: 3,
                student: "Grâce Adjakpa",
                matricule: "ETU-2026-003",
                academicYear: "2025-2026",
                semester: "Semestre 2",
                generatedAt: "2026-07-05",
                status: "Généré"
            }
        ],

        settings: [
            {
                id: 1,
                label: "Nom de la plateforme",
                value: "MYEXAM",
                description: "Nom affiché dans l'application."
            },
            {
                id: 2,
                label: "Format des dates",
                value: "JJ/MM/AAAA",
                description: "Format d'affichage des dates."
            },
            {
                id: 3,
                label: "Devise",
                value: "FCFA",
                description: "Devise utilisée pour les informations financières éventuelles."
            }
        ]
    };

    /* =====================================================
       3. CONFIGURATION DES RUBRIQUES
       ===================================================== */

    function lireChampJSON(id, fallback = []) {
        const champ = document.getElementById(`adminDataForm:${id}`);
        if (!champ || !champ.value) return fallback;
        try { return JSON.parse(champ.value); } catch (e) { console.error("JSON invalide", id, e); return fallback; }
    }

    function actualiserDonneesPlanification() {
        data.assignments = lireChampJSON("affectationsPlanificationJson");
        data.sessions = lireChampJSON("sessionsPlanificationJson");
        data.evaluations = lireChampJSON("evaluationsPlanificationJson");
        data.bulletins = lireChampJSON("bulletinsPlanificationJson");
    }
    actualiserDonneesPlanification();

    function actualiserDonneesProfils() {
        const traduireStatutCompte = s => String(s || "").toUpperCase() === "ACTIF" ? "Actif" : "Inactif";
        data.students = lireChampJSON("profilsEtudiantsJson").map(x => ({...x, status: traduireStatutCompte(x.status)}));
        data.teachers = lireChampJSON("profilsEnseignantsJson").map(x => ({...x, status: traduireStatutCompte(x.status)}));
        data.managers = lireChampJSON("profilsResponsablesJson").map(x => ({...x, status: traduireStatutCompte(x.status)}));
        data.enrollments = lireChampJSON("profilsInscriptionsJson").map(x => ({
            ...x, statusCode: x.status,
            status: ({ACTIVE: "Active", ANNULEE: "Annulée", TERMINEE: "Terminée", SUSPENDUE: "Suspendue"})[x.status] || x.status
        }));
    }
    actualiserDonneesProfils();

    const pages = {

        students: {
            title: "Gestion des étudiants",
            eyebrow: "Utilisateurs / Étudiants",
            description: "Consultez et gérez les dossiers individuels des étudiants. Les inscriptions académiques sont gérées séparément.",
            collection: "students",
            addLabel: "",
            icon: "fa-user-graduate",
            stats: [
                ["Effectif total", d => d.students.length, "Dossiers étudiants", "fa-users", "lime"],
                ["Étudiants actifs", d => d.students.filter(x => x.status === "Actif").length, "Comptes actifs", "fa-user-check", "green"],
                ["Étudiants inactifs", d => d.students.filter(x => x.status === "Inactif").length, "Comptes désactivés", "fa-user-slash", "coral"],
                ["Sans inscription active", d => Math.max(0, d.students.length - new Set(d.enrollments.filter(x => x.statusCode === "ACTIVE").map(x => x.studentId)).size), "Tous les parcours confondus", "fa-user-clock", "dark"]
            ],
            columns: [
                ["matricule", "Matricule"],
                ["name", "Étudiant", "entity"],
                ["email", "Adresse e-mail"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["matricule", "Matricule", "text", true]
            ]
        },

        teachers: {
            title: "Gestion des enseignants",
            eyebrow: "Utilisateurs / Enseignants",
            description: "Gérez les profils des enseignants et leurs informations professionnelles. Les matières enseignées sont suivies dans les affectations.",
            collection: "teachers",
            addLabel: "",
            icon: "fa-chalkboard-user",
            stats: [
                ["Enseignants", d => d.teachers.length, "Profils enregistrés", "fa-chalkboard-user", "lime"],
                ["Enseignants actifs", d => d.teachers.filter(x => x.status === "Actif").length, "Profils actifs", "fa-user-check", "green"],
                ["Spécialités", d => new Set(d.teachers.map(x => x.specialty)).size, "Domaines représentés", "fa-book-open", "coral"],
                ["Spécialités renseignées", d => d.teachers.filter(x => x.specialty).length, "Profils documentés", "fa-book-open", "dark"]
            ],
            columns: [
                ["matricule", "Matricule"],
                ["name", "Enseignant", "entity"],
                ["specialty", "Spécialité"],
                ["email", "E-mail"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["matricule", "Matricule", "text", true],
                ["specialty", "Spécialité", "text"]
            ]
        },

        managers: {
            title: "Gestion des responsables",
            eyebrow: "Utilisateurs / Responsables",
            description: "Gérez les profils des responsables académiques et leur périmètre de responsabilité.",
            collection: "managers",
            addLabel: "",
            icon: "fa-user-tie",
            stats: [
                ["Responsables", d => d.managers.length, "Profils enregistrés", "fa-user-tie", "lime"],
                ["Actifs", d => d.managers.filter(x => x.status === "Actif").length, "Responsables actifs", "fa-user-check", "green"],
                ["Comptes inactifs", d => d.managers.filter(x => x.status === "Inactif").length, "Accès désactivés", "fa-user-slash", "coral"],
                ["Profils consultables", d => d.managers.length, "Responsables rattachés", "fa-graduation-cap", "dark"]
            ],
            columns: [
                ["name", "Responsable", "entity"],
                ["email", "E-mail"],
                ["status", "Statut", "status"]
            ],
            fields: []
        },

        enrollments: {
            title: "Inscriptions académiques",
            eyebrow: "Utilisateurs / Inscriptions",
            description: "Suivez les inscriptions des étudiants par année académique, filière, niveau et classe. Un étudiant peut avoir plusieurs inscriptions au fil des années.",
            collection: "enrollments",
            addLabel: "Nouvelle inscription",
            icon: "fa-file-signature",
            stats: [
                ["Inscriptions", d => d.enrollments.length, "Toutes années confondues", "fa-file-signature", "lime"],
                ["Inscriptions actives", d => d.enrollments.filter(x => x.statusCode === "ACTIVE").length, "Rattachements en cours", "fa-calendar-check", "green"],
                ["Annulées", d => d.enrollments.filter(x => x.statusCode === "ANNULEE").length, "Historique conservé", "fa-box-archive", "coral"],
                ["Années couvertes", d => new Set(d.enrollments.map(x => x.academicYear)).size, "Parcours archivés", "fa-clock", "dark"]
            ],
            columns: [
                ["matricule", "Matricule"],
                ["student", "Étudiant", "entity"],
                ["academicYear", "Année académique"],
                ["track", "Filière"],
                ["level", "Niveau"],
                ["className", "Classe"],
                ["date", "Date", "date"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["student", "Étudiant", "text", true],
                ["matricule", "Matricule étudiant", "text", true],
                ["academicYear", "Année académique", "text", true],
                ["track", "Filière", "text", true],
                ["level", "Niveau", "text", true],
                ["className", "Classe", "text", true],
                ["date", "Date d'inscription", "date"],
                ["status", "Statut", "select", false, ["En attente", "Validée", "Annulée"]]
            ]
        },

        "academic-years": {
            title: "Années académiques",
            eyebrow: "Organisation académique",
            description: "Définissez les périodes académiques et identifiez l'année active. Les anciennes années sont conservées pour l'historique.",
            collection: "academicYears",
            addLabel: "Nouvelle année",
            icon: "fa-calendar-days",
            stats: [
                ["Années enregistrées", d => d.academicYears.length, "Historique disponible", "fa-calendar-days", "lime"],
                ["Année active", d => d.academicYears.filter(x => x.status === "Active").length, "Année en cours", "fa-calendar-check", "green"],
                ["Années clôturées", d => d.academicYears.filter(x => x.status === "Clôturée").length, "Archives académiques", "fa-box-archive", "coral"],
                ["Semestres", d => d.semesters.length, "Semestres", "fa-calendar-week", "dark"]
            ],
            columns: [
                ["label", "Année académique"],
                ["startDate", "Date de début", "date"],
                ["endDate", "Date de fin", "date"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["label", "Libellé de l'année", "text", true],
                ["startDate", "Date de début", "date", true],
                ["endDate", "Date de fin", "date", true],
                ["status", "Statut", "select", false, ["Active", "Clôturée"]]
            ]
        },

        tracks: {
            title: "Filières de formation",
            eyebrow: "Organisation académique",
            description: "Organisez les formations de l'établissement. Chaque filière peut comporter plusieurs niveaux et classes.",
            collection: "tracks",
            addLabel: "Nouvelle filière",
            icon: "fa-graduation-cap",
            stats: [
                ["Filières", d => d.tracks.length, "Formations enregistrées", "fa-graduation-cap", "lime"],
                ["Filières actives", d => d.tracks.filter(x => x.status === "Active").length, "Formations ouvertes", "fa-circle-check", "green"],
                ["Niveaux", d => d.levels.length, "Niveaux associés", "fa-layer-group", "coral"],
                ["Classes", d => d.classes.length, "Groupes de formation", "fa-people-group", "dark"]
            ],
            columns: [
                ["code", "Code"],
                ["label", "Filière", "entity"],
                ["establishment", "Établissement"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["code", "Code de la filière", "text", true],
                ["label", "Libellé", "text", true],
                ["establishment", "Établissement", "text", true],
                ["status", "Statut", "select", false, ["Active", "Inactive"]]
            ]
        },

        levels: {
            title: "Niveaux de formation",
            eyebrow: "Organisation académique",
            description: "Définissez les niveaux rattachés aux filières et organisez les parcours de formation.",
            collection: "levels",
            addLabel: "Nouveau niveau",
            icon: "fa-layer-group",
            stats: [
                ["Niveaux", d => d.levels.length, "Niveaux définis", "fa-layer-group", "lime"],
                ["Filières concernées", d => new Set(d.levels.map(x => x.track)).size, "Filières représentées", "fa-graduation-cap", "green"],
                ["Cycles", d => new Set(d.levels.map(x => x.cycle)).size, "Cycles de formation", "fa-diagram-project", "coral"],
                ["Classes", d => d.classes.length, "Classes associées", "fa-people-group", "dark"]
            ],
            columns: [
                ["code", "Code"],
                ["label", "Niveau"],
                ["track", "Filière"],
                ["cycle", "Cycle"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["code", "Code", "text", true],
                ["label", "Libellé du niveau", "text", true],
                ["track", "Filière", "text", true],
                ["cycle", "Cycle", "text", true],
                ["status", "Statut", "select", false, ["Actif", "Inactif"]]
            ]
        },

        classes: {
            title: "Classes et groupes",
            eyebrow: "Organisation académique",
            description: "Gérez les classes en respectant leur rattachement à une filière et à un niveau de formation.",
            collection: "classes",
            addLabel: "Nouvelle classe",
            icon: "fa-people-group",
            stats: [
                ["Classes", d => d.classes.length, "Groupes enregistrés", "fa-people-group", "lime"],
                ["Classes actives", d => d.classes.filter(x => x.status === "Active").length, "Groupes ouverts", "fa-circle-check", "green"],
                ["Capacité totale", d => d.classes.reduce((sum, x) => sum + Number(x.capacity || 0), 0), "Places théoriques", "fa-chair", "coral"],
                ["Filières", d => new Set(d.classes.map(x => x.track)).size, "Filières représentées", "fa-graduation-cap", "dark"]
            ],
            columns: [
                ["code", "Code"],
                ["label", "Classe", "entity"],
                ["track", "Filière"],
                ["level", "Niveau"],
                ["capacity", "Capacité"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["code", "Code de la classe", "text", true],
                ["label", "Libellé", "text", true],
                ["track", "Filière", "text", true],
                ["level", "Niveau", "text", true],
                ["capacity", "Capacité", "number", true],
                ["status", "Statut", "select", false, ["Active", "Inactive"]]
            ]
        },

        semesters: {
            title: "Semestres académiques",
            eyebrow: "Programmes pédagogiques",
            description: "Définissez les semestres associés aux années académiques et suivez leurs périodes.",
            collection: "semesters",
            addLabel: "Nouveau semestre",
            icon: "fa-calendar-week",
            stats: [
                ["Semestres", d => d.semesters.length, "Périodes définies", "fa-calendar-week", "lime"],
                ["En cours", d => d.semesters.filter(x => x.status === "En cours").length, "Semestres actifs", "fa-play", "green"],
                ["À venir", d => d.semesters.filter(x => x.status === "À venir").length, "Périodes futures", "fa-clock", "coral"],
                ["Années concernées", d => new Set(d.semesters.map(x => x.academicYear)).size, "Années académiques", "fa-calendar-days", "dark"]
            ],
            columns: [
                ["code", "Code"],
                ["label", "Semestre"],
                ["academicYear", "Année académique"],
                ["startDate", "Début", "date"],
                ["endDate", "Fin", "date"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["code", "Code", "text", true],
                ["label", "Libellé", "text", true],
                ["academicYear", "Année académique", "text", true],
                ["startDate", "Date de début", "date", true],
                ["endDate", "Date de fin", "date", true],
                ["status", "Statut", "select", false, ["En cours", "À venir", "Clôturé"]]
            ]
        },

        ues: {
            title: "Unités d'enseignement", eyebrow: "Programmes pédagogiques",
            description: "Gérez le catalogue des unités d'enseignement de l'établissement.",
            collection: "ues", addLabel: "Nouvelle UE", icon: "fa-book",
            stats: [["Unités d'enseignement", d => d.ues.length, "UE enregistrées", "fa-book", "lime"], ["Matières rattachées", d => d.ues.reduce((n,x) => n + Number(x.subjectCount || 0), 0), "Rattachements dans les programmes", "fa-book-open-reader", "green"]],
            columns: [["code","Code UE"],["label","Unité d'enseignement","entity"],["description","Description"],["subjectCount","Rattachements"]],
            fields: [["code","Code UE","text",true],["label","Libellé de l'UE","text",true],["description","Description","textarea"]]
        },
        subjects: {
            title: "Matières et enseignements", eyebrow: "Programmes pédagogiques",
            description: "Gérez le catalogue des matières. Les crédits seront définis lors de leur intégration dans un programme.",
            collection: "subjects", addLabel: "Nouvelle matière", icon: "fa-book-open-reader",
            stats: [["Matières", d => d.subjects.length, "Matières enregistrées", "fa-book-open-reader", "lime"]],
            columns: [["code","Code"],["label","Matière","entity"],["description","Description"]],
            fields: [["code","Code matière","text",true],["label","Libellé de la matière","text",true],["description","Description","textarea"]]
        },

        assignments: {
            title: "Affectations des enseignants",
            eyebrow: "Organisation pédagogique",
            description: "Suivez les affectations des enseignants aux matières et aux classes. Les anciennes affectations sont conservées dans l'historique.",
            collection: "assignments",
            addLabel: "Nouvelle affectation",
            icon: "fa-user-check",
            stats: [
                ["Affectations", d => d.assignments.length, "Historique compris", "fa-link", "lime"],
                ["Actives", d => d.assignments.filter(x => x.status === "Active").length, "Affectations en cours", "fa-circle-check", "green"],
                ["Archivées", d => d.assignments.filter(x => x.status === "Archivée").length, "Anciennes affectations", "fa-box-archive", "coral"],
                ["Enseignants concernés", d => new Set(d.assignments.map(x => x.teacher)).size, "Profils affectés", "fa-chalkboard-user", "dark"]
            ],
            columns: [
                ["teacher", "Enseignant", "entity"],
                ["subject", "Matière"],
                ["className", "Classe"],
                ["academicYear", "Année académique"],
                ["startDate", "Début", "date"],
                ["endDate", "Fin", "date"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["teacher", "Enseignant", "text", true],
                ["subject", "Matière", "text", true],
                ["className", "Classe", "text", true],
                ["academicYear", "Année académique", "text", true],
                ["startDate", "Début de l'affectation", "date"],
                ["endDate", "Fin de l'affectation", "date"],
                ["status", "Statut", "select", false, ["Active", "Archivée"]]
            ]
        },

        sessions: {
            title: "Sessions d'évaluation",
            eyebrow: "Évaluations",
            description: "Organisez les sessions par type, semestre et année académique. Une session peut concerner plusieurs programmes ou classes.",
            collection: "sessions",
            addLabel: "Nouvelle session",
            icon: "fa-calendar-alt",
            stats: [
                ["Sessions", d => d.sessions.length, "Sessions définies", "fa-calendar-alt", "lime"],
                ["Programmées", d => d.sessions.filter(x => x.status === "Programmée").length, "Sessions planifiées", "fa-calendar-check", "green"],
                ["À venir", d => d.sessions.filter(x => x.status === "À venir").length, "Sessions futures", "fa-clock", "coral"],
                ["Types", d => new Set(d.sessions.map(x => x.type)).size, "Types de sessions", "fa-layer-group", "dark"]
            ],
            columns: [
                ["label", "Session", "entity"],
                ["type", "Type"],
                ["programmes", "Programmes concernés"],
                ["startDate", "Début", "date"],
                ["endDate", "Fin", "date"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["label", "Libellé de la session", "text", true],
                ["type", "Type", "select", true, ["Normale", "Rattrapage", "Autre"]],
                ["semester", "Semestre", "text", true],
                ["academicYear", "Année académique", "text", true],
                ["startDate", "Date de début", "date", true],
                ["endDate", "Date de fin", "date", true],
                ["status", "Statut", "select", false, ["Programmée", "À venir", "Terminée", "Annulée"]]
            ]
        },

        evaluations: {
            title: "Évaluations programmées",
            eyebrow: "Évaluations",
            description: "Consultez les devoirs, compositions et interrogations. Chaque évaluation individuelle est liée à une matière, une date, une durée et une salle.",
            collection: "evaluations",
            addLabel: "Programmer une évaluation",
            icon: "fa-pen-to-square",
            stats: [
                ["Évaluations", d => d.evaluations.length, "Évaluations", "fa-clipboard-list", "lime"],
                ["Programmées", d => d.evaluations.filter(x => x.status === "Programmée").length, "Évaluations planifiées", "fa-calendar-check", "green"],
                ["À venir", d => d.evaluations.filter(x => x.status === "À venir").length, "Évaluations futures", "fa-clock", "coral"],
                ["Terminées", d => d.evaluations.filter(x => x.status === "Terminée").length, "Évaluations passées", "fa-check-double", "dark"]
            ],
            columns: [
                ["label", "Évaluation", "entity"],
                ["type", "Type"],
                ["subject", "Matière"],
                ["className", "Classe"],
                ["date", "Date", "date"],
                ["startTime", "Heure"],
                ["duration", "Durée"],
                ["room", "Salle"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["label", "Intitulé", "text", true],
                ["type", "Type d'évaluation", "select", true, ["Devoir", "Composition", "Interrogation"]],
                ["subject", "Matière", "text", true],
                ["className", "Classe", "text", true],
                ["date", "Date", "date", true],
                ["startTime", "Heure de début", "time", true],
                ["duration", "Durée", "text", true],
                ["room", "Salle", "text", true],
                ["status", "Statut", "select", false, ["Programmée", "À venir", "Terminée", "Annulée"]]
            ]
        },

        rooms: {
            title: "Gestion des salles", eyebrow: "Évaluations / Salles",
            description: "Gérez les salles utilisées pour les évaluations.",
            collection: "rooms", addLabel: "Nouvelle salle", icon: "fa-door-open",
            stats: [["Salles", d => d.rooms.length, "Espaces enregistrés", "fa-door-open", "lime"], ["Capacité totale", d => d.rooms.reduce((sum,x) => sum + Number(x.capacity || 0), 0), "Places théoriques", "fa-chair", "green"]],
            columns: [["code","Code"],["label","Salle","entity"],["building","Localisation"],["capacity","Capacité"],["usageCount","Évaluations liées"]],
            fields: [["code","Code de la salle","text",true],["capacity","Capacité","number",true],["building","Localisation","text"]]
        },

        rules: {
            title: "Règles académiques",
            eyebrow: "Configuration",
            description: "Consultez les paramètres de calcul et de validation des résultats. Les règles doivent rester configurables selon les établissements et leurs règlements.",
            collection: "rules",
            addLabel: "Ajouter une règle",
            icon: "fa-sliders",
            stats: [
                ["Paramètres", d => d.rules.length, "Règles", "fa-sliders", "lime"],
                ["Actifs", d => d.rules.filter(x => x.status === "Actif").length, "Paramètres activés", "fa-circle-check", "green"],
                ["Catégories", d => new Set(d.rules.map(x => x.category)).size, "Domaines de configuration", "fa-layer-group", "coral"],
                ["Règles de note", d => d.rules.filter(x => x.category === "Calcul des notes").length, "Paramètres de calcul", "fa-calculator", "dark"]
            ],
            columns: [
                ["label", "Paramètre"],
                ["category", "Catégorie"],
                ["value", "Valeur"],
                ["description", "Description"],
                ["status", "Statut", "status"]
            ],
            fields: [
                ["label", "Nom du paramètre", "text", true],
                ["category", "Catégorie", "text", true],
                ["value", "Valeur", "text", true],
                ["description", "Description", "textarea"],
                ["status", "Statut", "select", false, ["Actif", "Inactif"]]
            ]
        },

        bulletins: {
            title: "Bulletins et archives",
            eyebrow: "Configuration / Bulletins",
            description: "Consultez les bulletins semestriels générés et conservez l'historique documentaire des résultats.",
            collection: "bulletins",
            addLabel: "Ajouter un bulletin",
            icon: "fa-file-pdf",
            stats: [
                ["Bulletins", d => d.bulletins.length, "Documents", "fa-file-pdf", "lime"],
                ["Générés", d => d.bulletins.filter(x => x.status === "Généré").length, "Documents disponibles", "fa-file-circle-check", "green"],
                ["Étudiants concernés", d => new Set(d.bulletins.map(x => x.matricule)).size, "Dossiers distincts", "fa-user-graduate", "coral"],
                ["Semestres archivés", d => new Set(d.bulletins.map(x => x.semester)).size, "Périodes représentées", "fa-box-archive", "dark"]
            ],
            columns: [
                ["matricule", "Matricule"],
                ["student", "Étudiant", "entity"],
                ["academicYear", "Année académique"],
                ["semester", "Semestre"],
                ["generatedAt", "Généré le", "date"],
                ["status", "État", "status"]
            ],
            fields: [
                ["student", "Étudiant", "text", true],
                ["matricule", "Matricule", "text", true],
                ["academicYear", "Année académique", "text", true],
                ["semester", "Semestre", "text", true],
                ["generatedAt", "Date de génération", "date"],
                ["status", "État", "select", false, ["Généré", "En attente"]]
            ]
        },

        settings: {
            title: "Paramètres du compte",
            eyebrow: "Configuration",
            description: "Consultez les informations générales de l'espace administrateur et les préférences de l'interface.",
            collection: "settings",
            addLabel: "Ajouter un paramètre",
            icon: "fa-gear",
            stats: [
                ["Profil", () => "Administrateur", "Rôle", "fa-user-shield", "lime"],
                ["Paramètres", d => d.settings.length, "Préférences disponibles", "fa-sliders", "green"],
                ["Interface", () => "MYEXAM", "Identité de la plateforme", "fa-display", "coral"],
                ["Sécurité", () => "Role", "Autorisation par rôle", "fa-shield-halved", "dark"]
            ],
            columns: [
                ["label", "Paramètre"],
                ["value", "Valeur"],
                ["description", "Description"]
            ],
            fields: [
                ["label", "Nom du paramètre", "text", true],
                ["value", "Valeur", "text", true],
                ["description", "Description", "textarea"]
            ]
        }
    };

    function chargerDonneesCatalogueSalles() {
        const lire = id => { const el=document.getElementById("adminDataForm:"+id); if(!el||!el.value)return []; try{return JSON.parse(el.value);}catch(e){console.error("JSON invalide : "+id,e);return [];} };
        data.ues=lire("uesJson"); data.subjects=lire("matieresJson"); data.rooms=lire("sallesJson");
    }
    function executerOperationCatalogueSalles(action, record, values = {}) {
        const p="adminDataForm:", set=(id,v)=>{const e=document.getElementById(p+id);if(e)e.value=v==null?"":String(v);};
        set("catalogueAction",action); set("catalogueId",record&&record.id?record.id:""); set("catalogueCode",values.code||""); set("catalogueLibelle",values.label||""); set("catalogueDescription",values.description||""); set("catalogueCapacite",values.capacity||""); set("catalogueLocalisation",values.building||"");
        const b=document.getElementById(p+"gererCatalogueSalles"); if(b)b.click();
    }

    /* =====================================================
       4. NAVIGATION
       ===================================================== */

    let currentPage = "overview";
    let currentSearch = "";
    let editingRecord = null;

    const navigation = $("#mainNavigation");
    const pageContent = $("#pageContent");
       
    function lireComptesUtilisateurs() {
        const champ = document.getElementById(
            "adminDataForm:comptesUtilisateursJson"
        );

        if (!champ || !champ.value) return [];

        try {
            const comptes = JSON.parse(champ.value);
            return Array.isArray(comptes) ? comptes : [];
        } catch (erreur) {
            console.error("Données des comptes invalides :", erreur);
            return [];
        }
    }


    function updateNavigation(pageKey) {
        $$(".nav-link, .nav-sublink", navigation).forEach(link => {
            link.classList.toggle("active", link.dataset.page === pageKey);
        });

        const activeLink = $(`[data-page="${pageKey}"]`, navigation);
        const parentGroup = activeLink?.closest(".nav-group");

        $$(".nav-group", navigation).forEach(group => {
            group.classList.toggle("open", group === parentGroup);
        });

        const label = activeLink
            ? activeLink.textContent.trim().replace(/\s+/g, " ")
            : "Vue d'ensemble";

        $("#breadcrumbCurrent").textContent = label;
    }

    
    
    function lireJsonAdmin(id, defaut = []) {
        const el = document.getElementById(`adminDataForm:${id}`);
        if (!el || !el.value) return defaut;
        try { return JSON.parse(el.value); } catch (_) { return defaut; }
    }

    function envoyerOperationProgramme(action, values = {}) {
        const set = (id, value) => { const el = document.getElementById(`adminDataForm:${id}`); if (el) el.value = value ?? ""; };
        set("programmeAction", action);
        set("programmeId", values.programmeId);
        set("programmeClasseId", values.classeId);
        set("programmeAnneeId", values.anneeId);
        set("programmeSemestreId", values.semestreId);
        set("programmeUeId", values.ueId);
        set("programmeMatiereId", values.matiereId);
        set("programmeCredits", values.credits);
        set("programmeRattachementId", values.rattachementId);
        const button = document.getElementById("adminDataForm:gererProgrammes");
        if (button) button.click();
    }

    window.actualiserProgrammesApresAjax = function(data) {
        if (!data || data.status !== "success") return;
        const result = document.getElementById("adminDataForm:programmeOperationResult")?.value || "";
        if (result.startsWith("ERREUR:")) window.alert(result.substring(7));
        else if (result.startsWith("SUCCES:")) window.alert(result.substring(7));
        if (currentPage === "program-versions") rendreProgrammesAcademiques();
    }

    function rendreProgrammesAcademiques() {
        const programmes = lireJsonAdmin("programmesJson");
        const classes = lireJsonAdmin("programmesClassesJson");
        const annees = lireJsonAdmin("programmesAnneesJson");
        const semestres = lireJsonAdmin("programmesSemestresJson");
        const ues = lireJsonAdmin("programmesUesJson");
        const matieres = lireJsonAdmin("programmesMatieresJson");
        const select = (items, name, placeholder) => `<select id="${name}" class="form-control" required><option value="">${placeholder}</option>${items.map(x => `<option value="${escapeHTML(x.id)}">${escapeHTML(x.label)}</option>`).join("")}</select>`;
        const cards = programmes.map(p => `
            <article class="content-card" style="margin-bottom:18px">
                <div class="content-card-header" style="display:flex;justify-content:space-between;gap:16px;align-items:center;flex-wrap:wrap">
                    <div><h3>${escapeHTML(p.track)} · ${escapeHTML(p.level)} · ${escapeHTML(p.className)}</h3>
                    <p>${escapeHTML(p.academicYear)} — Version ${escapeHTML(p.version)} — Créée le ${escapeHTML(p.dateCreation || "")}</p></div>
                    <div style="display:flex;gap:8px;align-items:center;flex-wrap:wrap"><span class="status-badge">${escapeHTML(p.status)}</span>
                    ${p.status === "BROUILLON" ? `<button class="btn btn-primary" data-action="programme-activate" data-id="${p.id}">Activer</button>` : ""}
                    ${p.status === "BROUILLON" ? `<button class="btn btn-secondary" data-action="programme-archive" data-id="${p.id}">Archiver</button>` : ""}</div>
                </div>
                <div style="padding:16px">
                    ${(p.ues || []).map(u => `<div style="border:1px solid var(--border);border-radius:12px;padding:14px;margin-bottom:12px">
                        <div style="display:flex;justify-content:space-between;gap:10px;flex-wrap:wrap"><strong>${escapeHTML(u.ueCode)} — ${escapeHTML(u.ueLabel)}</strong><span>${escapeHTML(u.semester)}</span>
                        ${p.status === "BROUILLON" ? `<button class="btn btn-danger btn-sm" data-action="programme-remove-ue" data-id="${u.id}" data-programme="${p.id}">Retirer l'UE</button>` : ""}</div>
                        <div style="margin-top:10px">${(u.subjects || []).map(m => `<div style="display:flex;justify-content:space-between;padding:7px 0;border-top:1px solid var(--border)"><span>${escapeHTML(m.code)} — ${escapeHTML(m.label)}</span><span>${escapeHTML(m.credits)} crédits ${p.status === "BROUILLON" ? `<button class="btn btn-link" data-action="programme-remove-subject" data-id="${m.id}" data-programme="${p.id}">Retirer</button>` : ""}</span></div>`).join("") || `<p class="text-muted">Aucune matière rattachée.</p>`}
                        </div>
                        ${p.status === "BROUILLON" ? `<form class="programme-add-subject" data-programme="${p.id}" data-rattachement="${u.id}" style="display:flex;gap:8px;flex-wrap:wrap;margin-top:12px">${select(matieres,"matiere-"+p.id+"-"+u.id,"Choisir une matière")}<input class="form-control" name="credits" type="number" min="0.01" step="0.01" placeholder="Crédits" required style="max-width:130px"><button class="btn btn-secondary" type="submit">Ajouter matière</button></form>` : ""}
                    </div>`).join("") || `<p class="text-muted">Aucune UE dans ce programme.</p>`}
                    ${p.status === "BROUILLON" ? `<form class="programme-add-ue" data-programme="${p.id}" style="display:flex;gap:8px;flex-wrap:wrap;margin-top:12px">${select(ues,"ue-"+p.id,"Choisir une UE")}${select(semestres,"semestre-"+p.id,"Choisir un semestre")}<button class="btn btn-secondary" type="submit">Ajouter l'UE</button></form>` : ""}
                </div>
            </article>`).join("");
        const content = document.getElementById("pageContent");
        if (!content) return;
        content.innerHTML = `${pageHeader("Versions des programmes", "Programmes pédagogiques", "Créez les versions des programmes par classe et année, puis organisez les UE, matières, semestres et crédits.")}
            <section class="content-card" style="padding:20px;margin-bottom:20px"><h3>Créer une nouvelle version</h3><p class="text-muted">Une nouvelle version est créée en brouillon. Les versions antérieures sont conservées.</p>
            <form id="programme-create-form" style="display:grid;grid-template-columns:repeat(auto-fit,minmax(220px,1fr));gap:12px">${select(classes,"programme-new-class","Choisir une classe")}${select(annees,"programme-new-year","Choisir une année académique")}<button class="btn btn-primary" type="submit">Créer le brouillon</button></form></section>
            <div class="section-heading"><h2>Programmes enregistrés</h2><span>${programmes.length} version(s)</span></div>${cards || `<div class="empty-state">Aucun programme enregistré pour cet établissement.</div>`}`;
    }

    function navigateTo(pageKey) {
        const pagesPersonnalisees = [
            "overview",
            "accounts",
            "academic-years",
            "tracks",
            "levels",
            "classes"
        ];

        if (!pagesPersonnalisees.includes(pageKey) && !pages[pageKey]) {
            return;
        }

        currentPage = pageKey;
        currentSearch = "";

        $("#globalSearch").value = "";

        updateNavigation(pageKey);

        if (pageKey === "overview") {
            renderOverview();

        } else if (pageKey === "accounts") {
            renderAccountsPage();

        } else if (pageKey === "academic-years") {
            rendreRubriqueAnneesAcademiques();

        } else if (pageKey === "tracks") {
            rendreRubriqueStructure("tracks");

        } else if (pageKey === "levels") {
            rendreRubriqueStructure("levels");

        } else if (pageKey === "classes") {
            rendreRubriqueStructure("classes");

        } else if (pageKey === "program-versions") {
            rendreProgrammesAcademiques();

        } else if (pageKey === "rules") {
            renderRulesPage();

        } else if (pageKey === "settings") {
            renderEstablishmentSettings();

        } else {
            renderConfiguredPage(pageKey);
        }

        closeSidebarMobile();

        window.scrollTo({ top: 0, behavior: "smooth" });
    }

    /* =====================================================
       5. COMPOSANTS HTML
       ===================================================== */

    function pageHeader(title, eyebrow, description, actionHTML = "") {
        return `
            <div class="page-header">
                <div class="page-heading-text">
                    <div class="eyebrow">${escapeHTML(eyebrow)}</div>
                    <h1 class="page-title">${escapeHTML(title)}</h1>
                    <p class="page-description">${escapeHTML(description)}</p>
                </div>
                <div class="page-actions">${actionHTML}</div>
            </div>
        `;
    }

    function statCard(label, value, foot, icon, color = "lime", index = 0) {
        const palettes = {
            lime: { tint: "rgba(213,237,114,.22)", color: "#6f7d34" },
            green: { tint: "rgba(54,135,106,.12)", color: "#36876a" },
            coral: { tint: "rgba(240,120,93,.14)", color: "#d96b52" },
            dark: { tint: "rgba(25,27,36,.08)", color: "#303443" }
        };

        const palette = palettes[color] || palettes.lime;

        return `
            <article class="stat-card" style="
                --stat-tint:${palette.tint};
                --stat-color:${palette.color};
                animation-delay:${index * 55}ms">
                <div class="stat-top">
                    <span class="stat-label">${escapeHTML(label)}</span>
                    <span class="stat-icon"><i class="fa-solid ${escapeHTML(icon)}"></i></span>
                </div>
                <div class="stat-value">${escapeHTML(value)}</div>
                <div class="stat-foot">${escapeHTML(foot)}</div>
            </article>
        `;
    }

    function renderStats(config) {
        return `
            <div class="stats-grid">
                ${config.stats.map((stat, index) => {
                    const value = typeof stat[1] === "function"
                        ? stat[1](data)
                        : stat[1];

                    return statCard(
                        stat[0],
                        typeof value === "number" ? formatNumber(value) : value,
                        stat[2],
                        stat[3],
                        stat[4],
                        index
                    );
                }).join("")}
            </div>
        `;
    }
    
    

    function renderAccountRows(comptes) {
        if (!comptes.length) {
            return `
                <tr>
                    <td colspan="7">
                        <div class="empty-state">
                            <i class="fa-regular fa-folder-open"></i>
                            <strong>Aucun compte trouvé</strong>
                            <span>Aucun utilisateur ne correspond à cette recherche.</span>
                        </div>
                    </td>
                </tr>
            `;
        }

        return comptes.map(compte => {
            const nomComplet =
                `${compte.prenom || ""} ${compte.nom || ""}`.trim();

            const actif =
                String(compte.statut).toUpperCase() === "ACTIF";

            return `
                <tr>
                    <td>
                        <div class="entity-cell">
                            <div class="entity-avatar">
                                ${escapeHTML(initials(nomComplet))}
                            </div>
                            <div>
                                <div class="entity-name">
                                    ${escapeHTML(nomComplet || "Nom non renseigné")}
                                </div>
                                <div class="entity-meta">
                                    ID : ${escapeHTML(compte.id)}
                                </div>
                            </div>
                        </div>
                    </td>

                    <td>${escapeHTML(compte.email || "-")}</td>
                    <td>${escapeHTML(compte.role || "-")}</td>
                    <td>${escapeHTML(compte.etablissement || "-")}</td>

                    <td>
                        <span class="status-pill ${
                            actif ? "status-active" : "status-inactive"
                        }">
                            ${actif ? "Actif" : "Inactif"}
                        </span>
                    </td>

                    <td>${escapeHTML(formatDate(compte.dateCreation))}</td>

                    <td>
                        <div class="row-actions">

                            <button
                                class="icon-action"
                                type="button"
                                title="Modifier"
                                data-action="edit-account"
                                data-id="${escapeHTML(compte.id)}">
                                <i class="fa-solid fa-pen"></i>
                            </button>

                            <button
                                class="icon-action"
                                type="button"
                                title="${actif ? "Désactiver" : "Activer"}"
                                data-action="toggle-account"
                                data-id="${escapeHTML(compte.id)}">
                                <i class="fa-solid ${
                                    actif ? "fa-user-slash" : "fa-user-check"
                                }"></i>
                            </button>

                        </div>
                    </td>
                </tr>
            `;
        }).join("");
    }

    function renderAccountsPage() {
        const comptes = lireComptesUtilisateurs();

        const actifs = comptes.filter(
            compte => String(compte.statut).toUpperCase() === "ACTIF"
        ).length;

        const inactifs = comptes.length - actifs;

        const roles = new Set(
            comptes.map(compte => compte.role).filter(Boolean)
        ).size;

        pageContent.innerHTML = `
            ${pageHeader(
                    "Comptes utilisateurs",
                    "Utilisateurs / Administration",
                    "Consultez les comptes enregistrés dans MYEXAM, leurs rôles et leur statut.",
                    `
                        <button type="button"
                                class="button button-primary"
                                data-action="add-account">
                            <i class="fas fa-user-plus"></i>
                            Nouveau compte
                        </button>
                    `
            )}
            
            
    
    

            <div class="stats-grid">
                ${statCard(
                    "Comptes enregistrés",
                    formatNumber(comptes.length),
                    "Tous les utilisateurs",
                    "fa-users",
                    "lime",
                    0
                )}

                ${statCard(
                    "Comptes actifs",
                    formatNumber(actifs),
                    "Accès actuellement actifs",
                    "fa-user-check",
                    "green",
                    1
                )}

                ${statCard(
                    "Comptes inactifs",
                    formatNumber(inactifs),
                    "Accès désactivés ou autres statuts",
                    "fa-user-slash",
                    "coral",
                    2
                )}

                ${statCard(
                    "Rôles représentés",
                    formatNumber(roles),
                    "Types de comptes présents",
                    "fa-shield-halved",
                    "dark",
                    3
                )}
            </div>

            <section class="panel table-panel">
                <div class="table-toolbar">
                    <div class="toolbar-left">
                        <h2 class="table-title">Liste des comptes</h2>
                        <span class="table-count" id="tableCount">
                            ${comptes.length} compte(s)
                        </span>
                    </div>

                    <div class="toolbar-right">
                        <label class="search-inline">
                            <i class="fa-solid fa-magnifying-glass"></i>
                            <input
                                type="search"
                                id="tableSearch"
                                placeholder="Nom, e-mail ou rôle..."
                                value="${escapeHTML(currentSearch)}">
                        </label>

                        <button
                            class="button button-secondary button-small"
                            type="button"
                            data-action="reset-search">
                            <i class="fa-solid fa-rotate-left"></i>
                            Réinitialiser
                        </button>
                    </div>
                </div>

                <div class="table-wrap">
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>Utilisateur</th>
                                <th>Adresse e-mail</th>
                                <th>Rôle</th>
                                <th>Établissement</th>
                                <th>Statut</th>
                                <th>Date de création</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody id="tableBody">
                            ${renderAccountRows(comptes)}
                        </tbody>
                    </table>
                </div>

                <div class="table-footer">
                    <span id="tableFooterCount">
                        ${comptes.length} résultat(s) affiché(s)
                    </span>
                </div>
            </section>
        `;

        bindTableSearch("accounts");
    }
    
    
        function ouvrirFormulaireCompte(compte) {
            $("#modalRoot").innerHTML = `
                <div class="modal-backdrop" id="modalBackdrop">
                    <section class="modal modal-large" role="dialog" aria-modal="true">

                        <div class="modal-header">
                            <div>
                                <h2>Modifier le compte</h2>
                                <p>Informations générales de l'utilisateur</p>
                            </div>

                            <button class="modal-close"
                                    type="button"
                                    data-action="close-modal">
                                <i class="fa-solid fa-xmark"></i>
                            </button>
                        </div>

                        <form id="accountEditForm">

                            <div class="modal-body">
                                <div class="form-grid">

                                    <div class="form-group">
                                        <label>Prénom</label>
                                        <input class="form-control"
                                               name="prenom"
                                               required
                                               value="${escapeHTML(compte.prenom)}">
                                    </div>

                                    <div class="form-group">
                                        <label>Nom</label>
                                        <input class="form-control"
                                               name="nom"
                                               required
                                               value="${escapeHTML(compte.nom)}">
                                    </div>

                                    <div class="form-group">
                                        <label>Adresse e-mail</label>
                                        <input class="form-control"
                                               type="email"
                                               name="email"
                                               required
                                               value="${escapeHTML(compte.email)}">
                                    </div>

                                    <div class="form-group">
                                        <label>Rôle</label>
                                        <input class="form-control"
                                               value="${escapeHTML(compte.role)}"
                                               disabled>
                                    </div>

                                    <div class="form-group">
                                        <label>Statut</label>
                                        <input class="form-control"
                                               value="${escapeHTML(compte.statut)}"
                                               disabled>
                                    </div>

                                </div>
                            </div>

                            <div class="modal-actions">
                                <button class="button button-secondary"
                                        type="button"
                                        data-action="close-modal">
                                    Annuler
                                </button>

                                <button class="button button-primary" type="submit">
                                    <i class="fa-solid fa-check"></i>
                                    Enregistrer
                                </button>
                            </div>

                        </form>
                    </section>
                </div>
            `;

            $("#accountEditForm").addEventListener("submit", event => {
                event.preventDefault();

                const form = event.currentTarget;

                if (!form.reportValidity()) return;

                const donnees = new FormData(form);

                envoyerModificationCompte({
                    id: compte.id,
                    nom: donnees.get("nom"),
                    prenom: donnees.get("prenom"),
                    email: donnees.get("email"),
                    statut: compte.statut
                });
            });
        }
        
        
        
        function ouvrirFormulaireCreationCompte() {
            const modalRoot = $("#modalRoot");

            if (!modalRoot) return;

            modalRoot.innerHTML = `
                <div class="modal-backdrop" id="creationCompteBackdrop">
                    <div class="modal" id="creationCompteModal"
                         role="dialog" aria-modal="true"
                         aria-labelledby="creationCompteTitre">

                        <div class="modal-header">
                            <div>
                                <h2 id="creationCompteTitre">Nouveau compte</h2>
                                <p>Créer un nouvel utilisateur dans MYEXAM</p>
                            </div>

                            <button type="button" class="icon-button"
                                    id="creationCompteClose"
                                    aria-label="Fermer">
                                <i class="fas fa-times"></i>
                            </button>
                        </div>

                        <div class="modal-body">

                            <div id="creationCompteErreur"
                                 class="form-error"
                                 role="alert"
                                 style="display:none;"></div>

                            <div class="form-two-columns">

                                <div>
                                    <label class="field-label" for="creationPrenom">
                                        Prénom *
                                    </label>
                                    <input class="form-control" id="creationPrenom"
                                           type="text" required maxlength="100"
                                           placeholder="Prénom">
                                </div>

                                <div>
                                    <label class="field-label" for="creationNom">
                                        Nom *
                                    </label>
                                    <input class="form-control" id="creationNom"
                                           type="text" required maxlength="100"
                                           placeholder="Nom">
                                </div>

                                <div>
                                    <label class="field-label" for="creationEmail">
                                        Adresse e-mail *
                                    </label>
                                    <input class="form-control" id="creationEmail"
                                           type="email" required maxlength="150"
                                           placeholder="exemple@myexam.com">
                                </div>

                                <div>
                                    <label class="field-label" for="creationRole">
                                        Rôle *
                                    </label>
                                    <select class="form-control" id="creationRole"
                                            required>
                                        <option value="">Sélectionner un rôle</option>
                                        <option value="ADMINISTRATEUR">Administrateur</option>
                                        <option value="RESPONSABLE">Responsable</option>
                                        <option value="ENSEIGNANT">Enseignant</option>
                                        <option value="ETUDIANT">Étudiant</option>
                                    </select>
                                </div>

                                <div id="creationMatriculeGroup" style="display:none;">
                                    <label class="field-label" for="creationMatricule">
                                        Matricule *
                                    </label>
                                    <input class="form-control" id="creationMatricule"
                                           type="text" maxlength="100"
                                           placeholder="Matricule">
                                </div>

                                <div id="creationSpecialiteGroup" style="display:none;">
                                    <label class="field-label" for="creationSpecialite">
                                        Spécialité
                                    </label>
                                    <input class="form-control" id="creationSpecialite"
                                           type="text" maxlength="150"
                                           placeholder="Spécialité de l'enseignant">
                                </div>

                                <div>
                                    <label class="field-label" for="creationMotDePasse">
                                        Mot de passe *
                                    </label>
                                    <input class="form-control"
                                           id="creationMotDePasse"
                                           type="password" required minlength="8"
                                           autocomplete="new-password"
                                           placeholder="8 caractères minimum">
                                </div>

                                <div>
                                    <label class="field-label" for="creationConfirmation">
                                        Confirmer le mot de passe *
                                    </label>
                                    <input class="form-control"
                                           id="creationConfirmation"
                                           type="password" required minlength="8"
                                           autocomplete="new-password"
                                           placeholder="Confirmer le mot de passe">
                                </div>

                            </div>

                            <p class="form-note">
                                Le compte sera automatiquement rattaché à
                                l'établissement de l'administrateur connecté.
                            </p>
                        </div>

                        <div class="modal-actions">
                            <button type="button"
                                    class="button button-secondary"
                                    id="creationCompteCancel">
                                Annuler
                            </button>

                            <button type="button"
                                    class="button button-primary"
                                    id="creationCompteSubmit">
                                <i class="fas fa-user-plus"></i>
                                Créer le compte
                            </button>
                        </div>

                    </div>
                </div>
            `;

            // Gestion du rôle
            $("#creationRole").addEventListener(
                "change",
                actualiserChampsProfil
            );

            // Fermeture de la fenêtre
            $("#creationCompteClose").addEventListener("click", closeModal);
            $("#creationCompteCancel").addEventListener("click", closeModal);

            // Fermeture en cliquant sur l'arrière-plan
            $("#creationCompteBackdrop").addEventListener("click", event => {
                if (event.target.id === "creationCompteBackdrop") {
                    closeModal();
                }
            });

            // Création du compte
            $("#creationCompteSubmit").addEventListener(
                "click",
                envoyerCreationCompte
            );
        }
 
        function actualiserChampsProfil() {
            const role = $("#creationRole")?.value || "";

            const matriculeGroup = $("#creationMatriculeGroup");
            const specialiteGroup = $("#creationSpecialiteGroup");
            const matriculeInput = $("#creationMatricule");

            const besoinMatricule =
                role === "ETUDIANT" || role === "ENSEIGNANT";

            if (matriculeGroup) {
                matriculeGroup.style.display = besoinMatricule ? "" : "none";
            }

            if (specialiteGroup) {
                specialiteGroup.style.display =
                    role === "ENSEIGNANT" ? "" : "none";
            }

            if (matriculeInput) {
                matriculeInput.required = besoinMatricule;

                if (!besoinMatricule) {
                    matriculeInput.value = "";
                }
            }

            if (role !== "ENSEIGNANT" && $("#creationSpecialite")) {
                $("#creationSpecialite").value = "";
            }
        }

        
        function envoyerCreationCompte() {
            const nom = $("#creationNom")?.value.trim() || "";
            const prenom = $("#creationPrenom")?.value.trim() || "";
            const email = $("#creationEmail")?.value.trim() || "";
            const role = $("#creationRole")?.value || "";
            const matricule = $("#creationMatricule")?.value.trim() || "";
            const specialite = $("#creationSpecialite")?.value.trim() || "";
            const motDePasse = $("#creationMotDePasse")?.value || "";
            const confirmation = $("#creationConfirmation")?.value || "";

            const erreur = $("#creationCompteErreur");

            const afficherErreur = (message) => {
                if (erreur) {
                    erreur.textContent = message;
                    erreur.style.display = "block";
                }
            };

            if (!nom || !prenom || !email || !role
                    || !motDePasse || !confirmation) {
                afficherErreur("Veuillez remplir tous les champs obligatoires.");
                return;
            }

            if (!/^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/.test(email)) {
                afficherErreur("Veuillez saisir une adresse e-mail valide.");
                return;
            }

            if (motDePasse.length < 8) {
                afficherErreur("Le mot de passe doit contenir au moins 8 caractères.");
                return;
            }

            if (motDePasse !== confirmation) {
                afficherErreur("Les deux mots de passe ne correspondent pas.");
                return;
            }

            if ((role === "ETUDIANT" || role === "ENSEIGNANT") && !matricule) {
                afficherErreur("Le matricule est obligatoire pour ce rôle.");
                return;
            }

            const champs = {
                "adminDataForm:nouveauNom": nom,
                "adminDataForm:nouveauPrenom": prenom,
                "adminDataForm:nouvelEmail": email,
                "adminDataForm:nouveauMotDePasse": motDePasse,
                "adminDataForm:confirmationMotDePasse": confirmation,
                "adminDataForm:nouveauRole": role,
                "adminDataForm:matricule": matricule,
                "adminDataForm:specialite": specialite
            };

            for (const [id, value] of Object.entries(champs)) {
                const input = document.getElementById(id);

                if (!input) {
                    afficherErreur("Un champ technique est introuvable : " + id);
                    return;
                }

                input.value = value;
            }

            const bouton = document.getElementById("adminDataForm:creerCompte");

            if (!bouton) {
                afficherErreur("Le bouton de création JSF est introuvable.");
                return;
            }

            bouton.click();
        }


        function envoyerModificationCompte(compte) {
            $("#adminDataForm\\:compteId").value = compte.id;
            $("#adminDataForm\\:nom").value = compte.nom;
            $("#adminDataForm\\:prenom").value = compte.prenom;
            $("#adminDataForm\\:email").value = compte.email;
            $("#adminDataForm\\:statut").value = compte.statut;

            $("#adminDataForm\\:enregistrerCompte").click();
        }

        function changerStatutCompte(compte) {
            const actif =
                String(compte.statut).toUpperCase() === "ACTIF";

            const nouveauStatut = actif ? "INACTIF" : "ACTIF";

            const confirmation = window.confirm(
                `Voulez-vous vraiment ${
                    actif ? "désactiver" : "activer"
                } le compte de ${compte.prenom} ${compte.nom} ?`
            );

            if (!confirmation) return;

            envoyerModificationCompte({
                id: compte.id,
                nom: compte.nom,
                prenom: compte.prenom,
                email: compte.email,
                statut: nouveauStatut
            });
        }

        window.actualiserComptesApresAjax = function(data) {
            if (data.status !== "success") return;

            const resultat = $(
                "#adminDataForm\\:operationResult"
            );

            if (!resultat || resultat.value !== "OK") {
                toast(
                    "L'opération a échoué. Vérifie les informations saisies.",
                    "error"
                );
                return;
            }

            const champ = $(
                "#adminDataForm\\:comptesUtilisateursJson"
            );

            if (!champ) return;

            try {
                JSON.parse(champ.value);

                closeModal();
                currentSearch = "";
                renderAccountsPage();

                toast("Compte mis à jour avec succès.", "success");

            } catch (erreur) {
                console.error(erreur);
                toast("Impossible d'actualiser la liste des comptes.", "error");
            }
        };


    function renderColumnValue(record, column) {
        const [key, , type] = column;
        const value = record[key];

        if (type === "status") return statusHTML(value);
        if (type === "date") return escapeHTML(formatDate(value));
        if (type === "entity") return entityHTML(value, record.matricule || record.code || "");
        if (type === "number") return formatNumber(value);

        return escapeHTML(value ?? "-");
    }

    function renderTable(config, records, pageKey) {
        const columns = config.columns;

        return `
            <section class="panel table-panel">
                <div class="table-toolbar">
                    <div class="toolbar-left">
                        <h2 class="table-title">${escapeHTML(config.tableTitle || "Liste des éléments")}</h2>
                        <span class="table-count" id="tableCount">${records.length} élément(s)</span>
                    </div>

                    <div class="toolbar-right">
                        <label class="search-inline">
                            <i class="fa-solid fa-magnifying-glass"></i>
                            <input type="search" id="tableSearch"
                                   placeholder="Rechercher..."
                                   value="${escapeHTML(currentSearch)}">
                        </label>

                        <button class="button button-secondary button-small"
                                type="button" data-action="reset-search">
                            <i class="fa-solid fa-rotate-left"></i>
                            Réinitialiser
                        </button>
                    </div>
                </div>

                <div class="table-wrap">
                    <table class="data-table">
                        <thead>
                            <tr>
                                ${columns.map(column => `<th>${escapeHTML(column[1])}</th>`).join("")}
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody id="tableBody">
                            ${renderRows(records, config, pageKey)}
                        </tbody>
                    </table>
                </div>

                <div class="table-footer">
                    <span id="tableFooterCount">${records.length} résultat(s) affiché(s)</span>
                    <span>Informations</span>
                </div>
            </section>
        `;
    }

    function renderRows(records, config, pageKey) {
        if (!records.length) {
            return `
                <tr>
                    <td colspan="${config.columns.length + 1}">
                        <div class="empty-state">
                            <i class="fa-regular fa-folder-open"></i>
                            <strong>Aucun résultat</strong>
                            <span>Aucune donnée ne correspond à votre recherche.</span>
                        </div>
                    </td>
                </tr>
            `;
        }

        return records.map(record => `
            <tr>
                ${config.columns.map(column => `
                    <td>${renderColumnValue(record, column)}</td>
                `).join("")}

                <td>
                    <div class="row-actions">
                        <button class="icon-action" type="button" title="Consulter"
                                data-action="view" data-id="${record.id}" data-page="${pageKey}">
                            <i class="fa-regular fa-eye"></i>
                        </button>
                        ${["students", "teachers"].includes(pageKey) ? `
                            <button class="icon-action" type="button" title="Modifier le profil"
                                    data-action="edit" data-id="${record.id}" data-page="${pageKey}">
                                <i class="fa-solid fa-pen"></i>
                            </button>` : ""}
                        ${pageKey === "enrollments" && record.statusCode === "ACTIVE" ? `
                            <button class="icon-action" type="button" title="Changer de classe"
                                    data-action="change-class" data-id="${record.id}">
                                <i class="fa-solid fa-arrow-right-arrow-left"></i>
                            </button>
                            <button class="icon-action delete" type="button" title="Annuler l'inscription"
                                    data-action="cancel-enrollment" data-id="${record.id}">
                                <i class="fa-solid fa-ban"></i>
                            </button>` : ""}
                        ${pageKey === "assignments" && record.statusCode === "ACTIVE" ? `<button class="icon-action" type="button" title="Clôturer l'affectation" data-action="close-assignment" data-id="${record.id}"><i class="fa-solid fa-box-archive"></i></button>` : ""}
                        ${pageKey === "sessions" ? `<button class="icon-action" type="button" title="Modifier la session" data-action="edit" data-id="${record.id}" data-page="${pageKey}"><i class="fa-solid fa-pen"></i></button>` : ""}
                        ${pageKey === "evaluations" && Number(record.notesCount || 0) === 0 ? `<button class="icon-action" type="button" title="Modifier l'évaluation" data-action="edit" data-id="${record.id}" data-page="${pageKey}"><i class="fa-solid fa-pen"></i></button>` : ""}
                    </div>
                </td>
            </tr>
        `).join("");
    }

    function renderConfiguredPage(pageKey) {
        const config = pages[pageKey];
        const collection = data[config.collection] || [];
        const actionHTML = pageKey === "enrollments" ? `
            <button class="button button-primary" type="button" data-action="add-enrollment"><i class="fa-solid fa-plus"></i> Nouvelle inscription</button>
        ` : pageKey === "assignments" ? `
            <button class="button button-primary" type="button" data-action="add"><i class="fa-solid fa-plus"></i> Nouvelle affectation</button>
        ` : pageKey === "sessions" ? `
            <button class="button button-primary" type="button" data-action="add"><i class="fa-solid fa-plus"></i> Nouvelle session</button>
        ` : pageKey === "evaluations" ? `
            <button class="button button-primary" type="button" data-action="add"><i class="fa-solid fa-plus"></i> Programmer une évaluation</button>
        ` : "";

        pageContent.innerHTML = `
            ${pageHeader(config.title, config.eyebrow, config.description, actionHTML)}
            ${renderStats(config)}
            ${renderTable(config, collection, pageKey)}
            ${renderContextPanel(pageKey)}
        `;

        bindTableSearch(pageKey);
    }

    /* =====================================================
       6. CONTENU COMPLÉMENTAIRE SPÉCIFIQUE
       ===================================================== */

    function renderContextPanel(pageKey) {
        const contexts = {

            students: {
                title: "À propos des dossiers étudiants",
                subtitle: "Séparation entre identité et parcours académique",
                items: [
                    ["fa-id-card", "Dossier individuel", "Les informations personnelles sont conservées indépendamment des inscriptions."],
                    ["fa-calendar-check", "Parcours académique", "Les inscriptions sont consultables dans la rubrique dédiée."],
                    ["fa-clock", "Historique", "Un étudiant peut être inscrit sur plusieurs années académiques."]
                ]
            },

            teachers: {
                title: "Suivi des enseignants",
                subtitle: "Profils et activités pédagogiques",
                items: [
                    ["fa-user", "Profil professionnel", "Les coordonnées et la spécialité sont rattachées au profil."],
                    ["fa-link", "Affectations", "Les matières et les classes sont gérées dans les affectations."],
                    ["fa-box-archive", "Historique", "Les anciennes affectations peuvent être conservées."]
                ]
            },

            managers: {
                title: "Responsabilités académiques",
                subtitle: "Organisation des périmètres de suivi",
                items: [
                    ["fa-sitemap", "Périmètre", "Un responsable est associé à un domaine de responsabilité."],
                    ["fa-clipboard-check", "Suivi", "Le responsable intervient dans le suivi académique selon ses attributions."],
                    ["fa-user-shield", "Accès", "Les droits effectifs seront gérés lors de l'intégration de l'authentification."]
                ]
            },

            enrollments: {
                title: "Cycle de vie d'une inscription",
                subtitle: "Une inscription représente le rattachement annuel d'un étudiant",
                items: [
                    ["fa-user-plus", "Étudiant", "Le dossier étudiant doit exister avant son inscription."],
                    ["fa-calendar-days", "Année académique", "Chaque inscription concerne une année déterminée."],
                    ["fa-graduation-cap", "Classe et filière", "Le rattachement académique précise la filière, le niveau et la classe."]
                ]
            },

            "academic-years": {
                title: "Gestion du calendrier académique",
                subtitle: "Continuité des données d'une année à l'autre",
                items: [
                    ["fa-calendar-plus", "Création", "Définir les dates de début et de fin de chaque année."],
                    ["fa-calendar-check", "Année active", "Une seule année doit être considérée comme année courante selon les règles retenues."],
                    ["fa-box-archive", "Historique", "Les années précédentes doivent rester consultables."]
                ]
            },

            tracks: {
                title: "Organisation des formations",
                subtitle: "Structure des filières",
                items: [
                    ["fa-building", "Établissement", "Une filière est rattachée à un établissement."],
                    ["fa-layer-group", "Niveaux", "Une filière peut comporter plusieurs niveaux."],
                    ["fa-people-group", "Classes", "Les classes sont organisées à partir de la filière et du niveau."]
                ]
            },

            levels: {
                title: "Structure des niveaux",
                subtitle: "Parcours de formation",
                items: [
                    ["fa-graduation-cap", "Cycle", "Le niveau est associé à un cycle de formation."],
                    ["fa-sitemap", "Filière", "Un niveau appartient à une filière."],
                    ["fa-users", "Classes", "Les classes sont rattachées au niveau correspondant."]
                ]
            },

            classes: {
                title: "Organisation des classes",
                subtitle: "Groupes d'étudiants",
                items: [
                    ["fa-graduation-cap", "Filière", "La classe appartient à une filière."],
                    ["fa-layer-group", "Niveau", "La classe est associée à un niveau de formation."],
                    ["fa-chair", "Capacité", "La capacité représente le nombre de places théoriques."]
                ]
            },

            semesters: {
                title: "Périodes pédagogiques",
                subtitle: "Organisation de l'année académique",
                items: [
                    ["fa-calendar", "Période", "Chaque semestre possède une période de début et de fin."],
                    ["fa-book", "Programmes", "Les UE et matières sont organisées en fonction du programme."],
                    ["fa-clipboard-list", "Évaluations", "Les sessions sont rattachées à un semestre."]
                ]
            },

            ues: {
                title: "Organisation des unités d'enseignement",
                subtitle: "Regroupement pédagogique",
                items: [
                    ["fa-book", "Unité d'enseignement", "Une UE regroupe plusieurs matières."],
                    ["fa-book-open", "Matières", "Les matières sont définies séparément."],
                    ["fa-award", "Crédits", "Les crédits sont associés aux matières dans le programme."]
                ]
            },

            subjects: {
                title: "Structure des matières",
                subtitle: "Éléments d'évaluation et de validation",
                items: [
                    ["fa-book", "UE de rattachement", "Chaque matière appartient à une unité d'enseignement dans le programme."],
                    ["fa-award", "Crédits", "Les crédits sont définis pour la matière dans le programme concerné."],
                    ["fa-user-check", "Enseignant", "L'enseignant est déterminé par l'affectation, pas par la fiche matière."]
                ]
            },

            "program-versions": {
                title: "Historique des programmes",
                subtitle: "Conservation des versions successives",
                items: [
                    ["fa-code-branch", "Version", "Une nouvelle version permet de conserver l'ancienne organisation."],
                    ["fa-calendar-days", "Année académique", "Chaque version est associée à une année académique."],
                    ["fa-box-archive", "Archivage", "Les versions anciennes restent consultables."]
                ]
            },

            assignments: {
                title: "Historique des affectations",
                subtitle: "Lien entre enseignant, matière et classe",
                items: [
                    ["fa-chalkboard-user", "Enseignant", "Un enseignant est affecté à une matière."],
                    ["fa-book-open", "Matière et classe", "L'affectation concerne une matière et une classe déterminées."],
                    ["fa-clock-rotate-left", "Historique", "Les anciennes affectations ne doivent pas être écrasées."]
                ]
            },

            sessions: {
                title: "Organisation des sessions",
                subtitle: "Périodes de programmation des évaluations",
                items: [
                    ["fa-calendar-alt", "Session", "Une session est définie par un type et une période."],
                    ["fa-layer-group", "Programmes concernés", "Une session peut concerner plusieurs programmes ou classes."],
                    ["fa-pen-to-square", "Évaluations", "Les évaluations individuelles sont programmées dans le cadre de la session."]
                ]
            },

            evaluations: {
                title: "Organisation des évaluations",
                subtitle: "Planification des épreuves individuelles",
                items: [
                    ["fa-book-open", "Matière", "Une évaluation concerne une matière et une classe."],
                    ["fa-calendar-check", "Date et durée", "La programmation précise la date, l'heure et la durée."],
                    ["fa-door-open", "Salle", "Chaque évaluation est associée à une salle."]
                ]
            },

            rooms: {
                title: "Occupation des salles",
                subtitle: "Ressources physiques de l'établissement",
                items: [
                    ["fa-door-open", "Espaces", "Les salles sont identifiées par un code et un libellé."],
                    ["fa-users", "Capacité", "La capacité permet de vérifier l'adéquation avec les effectifs."],
                    ["fa-calendar-check", "Programmation", "La disponibilité réelle dépendra des évaluations programmées."]
                ]
            },

            rules: {
                title: "Paramétrage des résultats",
                subtitle: "Règles configurables selon le règlement académique",
                items: [
                    ["fa-calculator", "Calcul des notes", "Les pondérations du devoir et de la composition doivent respecter le règlement."],
                    ["fa-rotate", "Rattrapage", "Le rattrapage concerne la note de l'évaluation principale prévue à cet effet."],
                    ["fa-award", "Validation et crédits", "Les règles de validation et de compensation doivent rester configurables."]
                ]
            },

            bulletins: {
                title: "Archives des bulletins",
                subtitle: "Documents semestriels et décisions annuelles",
                items: [
                    ["fa-file-pdf", "Document semestriel", "Un bulletin est produit pour chaque étudiant et chaque semestre."],
                    ["fa-list-check", "Détails des résultats", "Les résultats sont présentés par matière, UE et semestre."],
                    ["fa-scale-balanced", "Décision annuelle", "La décision du conseil apparaît sur le bulletin du second semestre."]
                ]
            },

            settings: {
                title: "Environnement de la plateforme",
                subtitle: "Préférences générales du compte",
                items: [
                    ["fa-user-shield", "Compte administrateur", "Les informations affichées sont actuellement fictives."],
                    ["fa-lock", "Sécurité", "L'authentification et les droits seront intégrés ultérieurement."]
                ]
            }
        };

        const context = contexts[pageKey];
        if (!context) return "";

        return `
            <section class="panel" style="margin-top:18px">
                <div class="panel-heading">
                    <div>
                        <h2 class="panel-title">${escapeHTML(context.title)}</h2>
                        <p class="panel-subtitle">${escapeHTML(context.subtitle)}</p>
                    </div>
                </div>

                <div class="info-list">
                    ${context.items.map(item => `
                        <div class="info-list-item">
                            <div class="info-list-icon">
                                <i class="fa-solid ${escapeHTML(item[0])}"></i>
                            </div>
                            <div class="info-list-content">
                                <strong>${escapeHTML(item[1])}</strong>
                                <span>${escapeHTML(item[2])}</span>
                            </div>
                        </div>
                    `).join("")}
                </div>
            </section>
        `;
    }

    /* =====================================================
       7. TABLEAU DE BORD
       ===================================================== */

    function renderOverview() {
        const activeEnrollments = data.enrollments.filter(
            x => x.academicYear === "2026-2027"
        ).length;

        const activeTeachers = data.teachers.filter(
            x => x.status === "Actif"
        ).length;

        const upcomingEvaluations = data.evaluations.filter(
            x => x.status === "Programmée" || x.status === "À venir"
        );

        pageContent.innerHTML = `
            <section class="welcome-panel">
                <div class="welcome-content">
                    <div class="welcome-kicker">Espace de pilotage académique</div>
                    <h1 class="welcome-title">Bienvenue dans MYEXAM.</h1>
                    <p class="welcome-description">
                        Gérez l'organisation académique, les programmes pédagogiques,
                        les affectations et la programmation des évaluations depuis
                        un espace centralisé.
                    </p>
                </div>
                <div class="welcome-decoration">
                    <i class="fa-solid fa-graduation-cap"></i>
                </div>
            </section>

            <div class="page-header">
                <div class="page-heading-text">
                    <div class="eyebrow">Vue d'ensemble</div>
                    <h2 class="page-title">Indicateurs académiques</h2>
                    <p class="page-description">
                        Aperçu des principales données.
                    </p>
                </div>
            </div>

            <div class="stats-grid">
                ${statCard("Étudiants", data.students.length, "Dossiers", "fa-user-graduate", "lime", 0)}
                ${statCard("Enseignants actifs", activeTeachers, "Profils actifs", "fa-chalkboard-user", "green", 1)}
                ${statCard("Inscriptions 2026-2027", activeEnrollments, "Inscriptions de l'année courante", "fa-file-signature", "coral", 2)}
                ${statCard("Évaluations à venir", upcomingEvaluations.length, "Programmées ou prévues", "fa-clipboard-list", "dark", 3)}
            </div>

            <div class="content-grid">

                <section class="panel">
                    <div class="panel-heading">
                        <div>
                            <h2 class="panel-title">Programmation des évaluations</h2>
                            <p class="panel-subtitle">Évaluations</p>
                        </div>
                        <a href="#" class="panel-link" data-page-link="evaluations">
                            Voir tout <i class="fa-solid fa-arrow-right"></i>
                        </a>
                    </div>

                    <div class="info-list">
                        ${upcomingEvaluations.slice(0, 4).map(item => `
                            <div class="info-list-item">
                                <div class="info-list-icon">
                                    <i class="fa-solid fa-pen-to-square"></i>
                                </div>
                                <div class="info-list-content">
                                    <strong>${escapeHTML(item.label)}</strong>
                                    <span>${escapeHTML(item.className)} · ${escapeHTML(formatDate(item.date))} à ${escapeHTML(item.startTime)}</span>
                                </div>
                                ${statusHTML(item.status)}
                            </div>
                        `).join("")}
                    </div>
                </section>

                <section class="panel">
                    <div class="panel-heading">
                        <div>
                            <h2 class="panel-title">Structure pédagogique</h2>
                            <p class="panel-subtitle">Répartition des éléments de formation</p>
                        </div>
                    </div>

                    <div class="metric-row">
                        <div class="metric-head">
                            <span>Filières</span>
                            <strong>${data.tracks.length}</strong>
                        </div>
                        <div class="progress-track">
                            <div class="progress-fill" style="width:75%"></div>
                        </div>
                    </div>

                    <div class="metric-row">
                        <div class="metric-head">
                            <span>Classes</span>
                            <strong>${data.classes.length}</strong>
                        </div>
                        <div class="progress-track">
                            <div class="progress-fill coral" style="width:60%"></div>
                        </div>
                    </div>

                    <div class="metric-row">
                        <div class="metric-head">
                            <span>Unités d'enseignement</span>
                            <strong>${data.ues.length}</strong>
                        </div>
                        <div class="progress-track">
                            <div class="progress-fill dark" style="width:80%"></div>
                        </div>
                    </div>

                    <div class="metric-row">
                        <div class="metric-head">
                            <span>Matières</span>
                            <strong>${data.subjects.length}</strong>
                        </div>
                        <div class="progress-track">
                            <div class="progress-fill" style="width:65%"></div>
                        </div>
                    </div>
                </section>
            </div>

            <section class="panel" style="margin-bottom:18px">
                <div class="panel-heading">
                    <div>
                        <h2 class="panel-title">Accès rapides</h2>
                        <p class="panel-subtitle">Accédez directement aux principales opérations administratives.</p>
                    </div>
                </div>

                <div class="shortcut-grid">
                    ${shortcut("fa-user-graduate", "Étudiants", "Consulter les dossiers", "students")}
                    ${shortcut("fa-file-signature", "Inscriptions", "Suivre les inscriptions", "enrollments")}
                    ${shortcut("fa-book-open", "Programmes", "Gérer les UE et matières", "ues")}
                    ${shortcut("fa-user-check", "Affectations", "Suivre les enseignants", "assignments")}
                    ${shortcut("fa-calendar-alt", "Sessions", "Organiser les sessions", "sessions")}
                    ${shortcut("fa-pen-to-square", "Évaluations", "Programmer les épreuves", "evaluations")}
                    ${shortcut("fa-door-open", "Salles", "Gérer les espaces", "rooms")}
                    ${shortcut("fa-file-pdf", "Bulletins", "Consulter les archives", "bulletins")}
                </div>
            </section>

            <div class="panel-grid">
                <section class="panel">
                    <div class="panel-heading">
                        <div>
                            <h2 class="panel-title">Activité des utilisateurs</h2>
                            <p class="panel-subtitle">Répartition des profils</p>
                        </div>
                    </div>

                    ${overviewMetric("Étudiants", data.students.length, "fa-user-graduate")}
                    ${overviewMetric("Enseignants", data.teachers.length, "fa-chalkboard-user")}
                    ${overviewMetric("Responsables", data.managers.length, "fa-user-tie")}
                </section>

                <section class="panel">
                    <div class="panel-heading">
                        <div>
                            <h2 class="panel-title">Année académique</h2>
                            <p class="panel-subtitle">Période configurée</p>
                        </div>
                    </div>

                    <div class="detail-grid">
                        <div class="detail-item">
                            <span>Année active</span>
                            <strong>2026-2027</strong>
                        </div>
                        <div class="detail-item">
                            <span>Semestres</span>
                            <strong>${data.semesters.length}</strong>
                        </div>
                        <div class="detail-item">
                            <span>Programmes</span>
                            <strong>${data.programVersions.length}</strong>
                        </div>
                    </div>
                </section>
            </div>
        `;
    }

    function shortcut(icon, title, description, pageKey) {
        return `
            <button type="button" class="shortcut-card" data-page-link="${pageKey}">
                <span class="shortcut-icon"><i class="fa-solid ${icon}"></i></span>
                <strong>${escapeHTML(title)}</strong>
                <span>${escapeHTML(description)}</span>
            </button>
        `;
    }

    function overviewMetric(label, value, icon) {
        return `
            <div class="info-list-item">
                <div class="info-list-icon"><i class="fa-solid ${icon}"></i></div>
                <div class="info-list-content">
                    <strong>${escapeHTML(label)}</strong>
                    <span>Éléments enregistrés</span>
                </div>
                <span class="info-list-value">${formatNumber(value)}</span>
            </div>
        `;
    }

    /* =====================================================
       8. RECHERCHE DANS LES TABLEAUX
       ===================================================== */

    function bindTableSearch(pageKey) {
        const input = $("#tableSearch");
        if (!input) return;

        input.addEventListener("input", () => {
            currentSearch = input.value.trim().toLowerCase();
            applyTableSearch(pageKey);
        });
    }

    function applyTableSearch(pageKey) {
        const config = pages[pageKey];
        
        if (pageKey === "accounts") {
        const comptes = lireComptesUtilisateurs();

        const filtered = comptes.filter(compte =>
            Object.values(compte).some(value =>
                String(value ?? "").toLowerCase().includes(currentSearch)
            )
        );

        const body = $("#tableBody");
        if (body) body.innerHTML = renderAccountRows(filtered);

        const count = $("#tableCount");
        const footer = $("#tableFooterCount");

        if (count) count.textContent = `${filtered.length} compte(s)`;
        if (footer) {
            footer.textContent =
                `${filtered.length} résultat(s) affiché(s)`;
        }

        return;
        }
            const records = data[config.collection] || [];

            const filtered = records.filter(record =>
                Object.values(record).some(value =>
                    String(value ?? "").toLowerCase().includes(currentSearch)
                )
            );

            const body = $("#tableBody");
            if (body) body.innerHTML = renderRows(filtered, config, pageKey);

            const count = $("#tableCount");
            const footer = $("#tableFooterCount");

            if (count) count.textContent = `${filtered.length} élément(s)`;
            if (footer) footer.textContent = `${filtered.length} résultat(s) affiché(s)`;
        }

    /* =====================================================
       9. FORMULAIRES ET MODALES
       ===================================================== */

    function fieldHTML(field, value = "") {
        const [key, label, type, required, options] = field;

        const requiredAttr = required ? "required" : "";
        const safeValue = escapeHTML(value ?? "");

        if (type === "select") {
            return `
                <div class="form-field">
                    <label for="field-${key}">${escapeHTML(label)}${required ? " *" : ""}</label>
                    <select class="form-control" id="field-${key}" name="${key}" ${requiredAttr}>
                        <option value="">Choisir...</option>
                        ${(options || []).map(option => `
                            <option value="${escapeHTML(option)}"
                                ${String(value) === option ? "selected" : ""}>
                                ${escapeHTML(option)}
                            </option>
                        `).join("")}
                    </select>
                </div>
            `;
        }

        if (type === "textarea") {
            return `
                <div class="form-field full">
                    <label for="field-${key}">${escapeHTML(label)}${required ? " *" : ""}</label>
                    <textarea class="form-control" id="field-${key}"
                              name="${key}" ${requiredAttr}>${safeValue}</textarea>
                </div>
            `;
        }

        return `
            <div class="form-field">
                <label for="field-${key}">${escapeHTML(label)}${required ? " *" : ""}</label>
                <input class="form-control"
                       type="${escapeHTML(type || "text")}"
                       id="field-${key}"
                       name="${key}"
                       value="${safeValue}"
                       ${requiredAttr}>
            </div>
        `;
    }

    function openForm(pageKey, record = null) {
        if (["assignments", "sessions", "evaluations"].includes(pageKey)) {
            ouvrirFormulairePlanification(pageKey, record);
            return;
        }
        const config = pages[pageKey];
        if (!config) return;

        editingRecord = record
            ? { pageKey, id: record.id }
            : null;

        const isEditing = Boolean(record);

        const fields = config.fields.map(field =>
            fieldHTML(field, record ? record[field[0]] : "")
        ).join("");

        $("#modalRoot").innerHTML = `
            <div class="modal-backdrop" id="modalBackdrop">
                <section class="modal modal-large" role="dialog" aria-modal="true">

                    <div class="modal-header">
                        <div>
                            <h2>${isEditing ? "Modifier" : "Ajouter"} - ${escapeHTML(config.title)}</h2>
                            <p>
                                Formulaire
                            </p>
                        </div>

                        <button class="modal-close" type="button" data-action="close-modal">
                            <i class="fa-solid fa-xmark"></i>
                        </button>
                    </div>

                    <form id="recordForm">
                        <div class="modal-body">
                            <div class="form-grid">
                                ${fields}
                            </div>
                        </div>

                        <div class="modal-actions">
                            <button class="button button-secondary" type="button"
                                    data-action="close-modal">
                                Annuler
                            </button>

                            <button class="button button-primary" type="submit">
                                <i class="fa-solid fa-check"></i>
                                ${isEditing ? "Enregistrer les modifications" : "Ajouter"}
                            </button>
                        </div>
                    </form>

                </section>
            </div>
        `;

        $("#recordForm").addEventListener("submit", event => {
            event.preventDefault();
            saveRecord(pageKey, record);
        });
    }

    function saveRecord(pageKey, record) {
        const config = pages[pageKey];
        if (["ues", "subjects", "rooms"].includes(pageKey)) {
            const form=$("#recordForm"); if(!form.reportValidity())return;
            const values=Object.fromEntries(new FormData(form).entries());
            const prefix=pageKey==="ues"?"UE":pageKey==="subjects"?"MATIERE":"SALLE";
            executerOperationCatalogueSalles(prefix+"_ENREGISTRER",record,values); return;
        }
        const collection = data[config.collection];
        const form = $("#recordForm");

        if (!form.reportValidity()) return;

        const formData = new FormData(form);
        if (["students", "teachers"].includes(pageKey)) {
            const valeurs = Object.fromEntries(formData.entries());
            envoyerOperationProfil(pageKey === "students" ? "modifier-etudiant" : "modifier-enseignant", {
                profilId: record.id,
                matricule: valeurs.matricule,
                specialite: valeurs.specialty || ""
            });
            return;
        }
        const newRecord = {};

        config.fields.forEach(field => {
            const key = field[0];
            let value = formData.get(key);

            if (field[2] === "number" && value !== "") {
                value = Number(value);
            }

            newRecord[key] = value;
        });

        if (record) {
            const index = collection.findIndex(item => item.id === record.id);

            if (index !== -1) {
                collection[index] = {
                    ...collection[index],
                    ...newRecord,
                    id: record.id
                };
            }
        } else {
            const nextId = collection.length
                ? Math.max(...collection.map(item => Number(item.id) || 0)) + 1
                : 1;

            collection.push({
                id: nextId,
                ...newRecord
            });
        }

        closeModal();
        renderConfiguredPage(pageKey);

        toast(
            "Modification effectuée.",
            "warning"
        );
    }

    function envoyerOperationProfil(action, valeurs = {}) {
        const prefix = "adminDataForm:profils";
        const champs = {
            Action: action, ProfilId: valeurs.profilId || "", Matricule: valeurs.matricule || "",
            Specialite: valeurs.specialite || "", InscriptionId: valeurs.inscriptionId || "",
            EtudiantId: valeurs.etudiantId || "", ClasseId: valeurs.classeId || "", AnneeId: valeurs.anneeId || ""
        };
        Object.entries(champs).forEach(([k,v]) => {
            const el = document.getElementById(`${prefix}${k}`);
            if (el) el.value = v;
        });
        document.getElementById("adminDataForm:gererProfils")?.click();
    }

    function ouvrirFormulaireInscription(record = null, changement = false) {
        const etudiants = lireChampJSON("profilsEtudiantsOptionsJson");
        const classes = lireChampJSON("profilsClassesOptionsJson");
        const annees = lireChampJSON("profilsAnneesOptionsJson");
        const ancien = record ? `<p class="form-hint">Inscription actuelle : ${escapeHTML(record.className)} — ${escapeHTML(record.academicYear)}</p>` : "";
        const options = (items, selected) => items.map(x => `<option value="${x.id}" ${String(x.id) === String(selected || "") ? "selected" : ""}>${escapeHTML(x.label)}</option>`).join("");
        const champsEtudiant = changement ? `<input type="hidden" name="studentId" value="${record.studentId}">` : `
            <div class="form-field"><label>Étudiant *</label><select class="form-control" name="studentId" required><option value="">Choisir un étudiant...</option>${options(etudiants)}</select></div>`;
        const anneesPourChangement = changement ? `<input type="hidden" name="yearId" value="${record.yearId}">` : `
            <div class="form-field"><label>Année académique *</label><select class="form-control" name="yearId" required><option value="">Choisir une année...</option>${options(annees)}</select></div>`;
        const annee = changement ? `<div class="form-field"><label>Année académique</label><input class="form-control" value="${escapeHTML(record.academicYear)}" disabled></div>` : anneesPourChangement;
        $("#modalRoot").innerHTML = `
            <div class="modal-backdrop" id="modalBackdrop"><section class="modal modal-large" role="dialog" aria-modal="true">
                <div class="modal-header"><div><h2>${changement ? "Changement de classe" : "Nouvelle inscription"}</h2><p>Les données seront enregistrées dans PostgreSQL.</p></div>
                    <button class="modal-close" type="button" data-action="close-modal"><i class="fa-solid fa-xmark"></i></button></div>
                <form id="enrollmentForm"><div class="modal-body"><div class="form-grid">
                    ${ancien}${champsEtudiant}${annee}
                    <div class="form-field full"><label>Nouvelle classe *</label><select class="form-control" name="classId" required><option value="">Choisir une classe...</option>${options(classes, "")}</select></div>
                </div></div><div class="modal-actions"><button class="button button-secondary" type="button" data-action="close-modal">Annuler</button>
                    <button class="button button-primary" type="submit">${changement ? "Confirmer le changement" : "Créer l'inscription"}</button></div></form>
            </section></div>`;
        $("#enrollmentForm").addEventListener("submit", ev => {
            ev.preventDefault(); if (!ev.currentTarget.reportValidity()) return;
            const v = Object.fromEntries(new FormData(ev.currentTarget).entries());
            envoyerOperationProfil(changement ? "changer-classe" : "creer-inscription", {
                inscriptionId: record?.id || "", etudiantId: v.studentId, classeId: v.classId, anneeId: v.yearId
            });
        });
    }

    function envoyerOperationPlanification(action, values = {}) {
        const mapping = {
            action: "Action", id: "Id", enseignantId: "EnseignantId", ueMatiereId: "UeMatiereId",
            dateDebut: "DateDebut", dateFin: "DateFin", typeSession: "TypeSession", libelle: "Libelle",
            programmeIds: "ProgrammeIds", sessionId: "SessionId", affectationId: "AffectationId",
            salleId: "SalleId", typeEvaluation: "TypeEvaluation", dateEvaluation: "DateEvaluation",
            heureDebut: "HeureDebut", duree: "Duree", evaluationOrigineId: "EvaluationOrigineId"
        };
        const payload = { ...values, action };
        Object.entries(mapping).forEach(([key, suffix]) => {
            const field = document.getElementById("adminDataForm:planif" + suffix);
            if (field) field.value = payload[key] ?? "";
        });
        document.getElementById("adminDataForm:gererPlanification")?.click();
    }

    function ouvrirFormulairePlanification(pageKey, record = null) {
        const enseignants = lireChampJSON("planifEnseignantsOptionsJson");
        const ueMatieres = lireChampJSON("planifUeMatieresOptionsJson");
        const programmes = lireChampJSON("planifProgrammesOptionsJson");
        const salles = lireChampJSON("planifSallesOptionsJson");
        const affectations = lireChampJSON("planifAffectationsOptionsJson");
        const sessions = lireChampJSON("planifSessionsOptionsJson");
        const evaluations = lireChampJSON("planifEvaluationsOptionsJson");
        const options = (items, selected = "") => items.map(x => `<option value="${x.id}" ${String(x.id) === String(selected ?? "") ? "selected" : ""}>${escapeHTML(x.label)}</option>`).join("");
        const select = (name, label, items, selected = "", required = true) => `<label class="form-field">${label}${required ? " *" : ""}<select class="form-control" name="${name}" ${required ? "required" : ""}><option value="">Choisir...</option>${options(items, selected)}</select></label>`;
        let title = "", fields = "", submitLabel = record ? "Enregistrer" : "Créer";
        if (pageKey === "assignments") {
            title = "Nouvelle affectation pédagogique";
            fields = select("enseignantId", "Enseignant", enseignants, "") + select("ueMatiereId", "Matière et programme actif", ueMatieres, "") +
                `<label class="form-field">Date de début *<input class="form-control" type="date" name="dateDebut" required></label><label class="form-field">Date de fin (facultative)<input class="form-control" type="date" name="dateFin"></label>`;
        } else if (pageKey === "sessions") {
            title = record ? "Modifier une session" : "Nouvelle session d'évaluation";
            const types = [{id:"DEVOIR",label:"Devoir"},{id:"COMPOSITION",label:"Composition"},{id:"RATTRAPAGE",label:"Rattrapage"},{id:"AUTRE",label:"Autre"}];
            fields = `<label class="form-field full">Libellé *<input class="form-control" name="libelle" maxlength="150" required value="${escapeHTML(record?.label || "")}"></label>` +
                select("typeSession", "Type", types, record?.type || "DEVOIR") +
                `<label class="form-field">Date de début *<input class="form-control" type="date" name="dateDebut" required value="${escapeHTML(record?.startDate || "")}"></label><label class="form-field">Date de fin *<input class="form-control" type="date" name="dateFin" required value="${escapeHTML(record?.endDate || "")}"></label>`;
            if (!record) fields += `<label class="form-field full">Programmes concernés *<select class="form-control" name="programmeIds" multiple required size="5">${options(programmes.filter(x => x.status === "ACTIF"))}</select><small class="form-hint">Maintenez Ctrl pour sélectionner plusieurs programmes actifs.</small></label>`;
        } else {
            title = record ? "Modifier une évaluation" : "Programmer une évaluation";
            const types = [{id:"INTERROGATION",label:"Interrogation"},{id:"DEVOIR",label:"Devoir"},{id:"COMPOSITION",label:"Composition"},{id:"RATTRAPAGE",label:"Rattrapage"}];
            fields = `<label class="form-field full">Intitulé *<input class="form-control" name="libelle" maxlength="150" required value="${escapeHTML(record?.label || "")}"></label>` +
                select("typeEvaluation", "Type d'évaluation", types, record?.type || "DEVOIR") + select("affectationId", "Affectation active", affectations, record?.assignmentId || "") +
                select("sessionId", "Session (facultative)", sessions, record?.sessionId || "", false) + select("salleId", "Salle", salles, record?.roomId || "") +
                `<label class="form-field">Date *<input class="form-control" type="date" name="dateEvaluation" required value="${escapeHTML(record?.date || "")}"></label><label class="form-field">Heure de début *<input class="form-control" type="time" name="heureDebut" required value="${escapeHTML(record?.startTime || "08:00")}"></label><label class="form-field">Durée (minutes) *<input class="form-control" type="number" name="duree" min="1" max="600" required value="${escapeHTML(record?.durationMinutes || 120)}"></label>` +
                select("evaluationOrigineId", "Évaluation d'origine (rattrapage)", evaluations.filter(x => String(x.id) !== String(record?.id || "")), record?.originId || "", false);
        }
        const formId = "planificationForm";
        $("#modalRoot").innerHTML = `<div class="modal-backdrop" id="modalBackdrop"><section class="modal modal-large" role="dialog" aria-modal="true"><div class="modal-header"><div><h2>${escapeHTML(title)}</h2><p>Les informations seront enregistrées dans PostgreSQL.</p></div><button class="modal-close" type="button" data-action="close-modal"><i class="fa-solid fa-xmark"></i></button></div><form id="${formId}"><div class="modal-body"><div class="form-grid">${fields}</div><p id="planificationError" class="form-hint" style="display:none;color:#b42318"></p></div><div class="modal-actions"><button class="button button-secondary" type="button" data-action="close-modal">Annuler</button><button class="button button-primary" type="submit">${submitLabel}</button></div></form></section></div>`;
        document.getElementById(formId).addEventListener("submit", ev => {
            ev.preventDefault(); const form = ev.currentTarget; if (!form.reportValidity()) return;
            const fd = new FormData(form); const v = Object.fromEntries(fd.entries());
            if (pageKey === "assignments") envoyerOperationPlanification("AFFECTATION_CREER", v);
            else if (pageKey === "sessions") {
                const action = record ? "SESSION_MODIFIER" : "SESSION_CREER";
                const programmeSelect = form.elements.programmeIds;
                if (programmeSelect) v.programmeIds = Array.from(programmeSelect.selectedOptions).map(o => o.value).join(",");
                envoyerOperationPlanification(action, { ...v, id: record?.id || "" });
            } else envoyerOperationPlanification(record ? "EVALUATION_MODIFIER" : "EVALUATION_CREER", { ...v, id: record?.id || "" });
        });
    }

    function closeModal() {
        $("#modalRoot").innerHTML = "";
        editingRecord = null;
    }

    function viewRecord(pageKey, record) {
        const config = pages[pageKey];
        if (!config || !record) return;

        const details = config.columns.map(column => `
            <div class="detail-item">
                <span>${escapeHTML(column[1])}</span>
                <strong>${column[2] === "date"
                    ? escapeHTML(formatDate(record[column[0]]))
                    : escapeHTML(record[column[0]] ?? "-")}</strong>
            </div>
        `).join("");

        $("#modalRoot").innerHTML = `
            <div class="modal-backdrop" id="modalBackdrop">
                <section class="modal modal-large" role="dialog" aria-modal="true">
                    <div class="modal-header">
                        <div>
                            <h2>Détails de l'élément</h2>
                            <p>${escapeHTML(config.title)}</p>
                        </div>
                        <button class="modal-close" type="button" data-action="close-modal">
                            <i class="fa-solid fa-xmark"></i>
                        </button>
                    </div>

                    <div class="modal-body">
                        <div class="detail-grid">
                            ${details}
                        </div>
                    </div>

                    <div class="modal-actions">
                        <button class="button button-secondary" type="button"
                                data-action="close-modal">
                            Fermer
                        </button>
                        ${["students", "teachers", "assignments", "sessions", "evaluations"].includes(pageKey) && !(pageKey === "evaluations" && Number(record.notesCount || 0) > 0) ? `<button class="button button-primary" type="button" data-action="edit-from-view" data-page="${pageKey}" data-id="${record.id}"><i class="fa-solid fa-pen"></i> Modifier</button>` : ""}
                    </div>
                </section>
            </div>
        `;
    }

    function deleteRecord(pageKey, id) {
        if (["ues", "subjects", "rooms"].includes(pageKey)) {
            const record=(data[pages[pageKey].collection]||[]).find(x=>Number(x.id)===Number(id)); if(!record)return;
            const label=record.label||record.code||("#"+id);
            if(!window.confirm(`Supprimer « ${label} » ? L'opération sera refusée si l'élément est déjà utilisé.`))return;
            const prefix=pageKey==="ues"?"UE":pageKey==="subjects"?"MATIERE":"SALLE";
            executerOperationCatalogueSalles(prefix+"_SUPPRIMER",record); return;
        }
        const config = pages[pageKey];
        if (!config) return;

        const record = data[config.collection].find(item => item.id === id);
        if (!record) return;

        const name = record.name || record.label || record.code || `#${id}`;

        const confirmed = window.confirm(
            `Supprimer « ${name} »?`
        );

        if (!confirmed) return;

        data[config.collection] = data[config.collection].filter(
            item => item.id !== id
        );

        renderConfiguredPage(pageKey);

        toast(
            "Élément supprimé.",
            "warning"
        );
    }

    /* =====================================================
       10. GESTION DES ACTIONS
       ===================================================== */

    document.addEventListener("submit", event => {
        if (event.target.id === "programme-create-form") {
            event.preventDefault();
            envoyerOperationProgramme("CREER_PROGRAMME", { classeId: document.getElementById("programme-new-class")?.value, anneeId: document.getElementById("programme-new-year")?.value });
        } else if (event.target.classList.contains("programme-add-ue")) {
            event.preventDefault(); const f=event.target; const p=f.dataset.programme;
            envoyerOperationProgramme("AJOUTER_UE", { programmeId:p, ueId:f.querySelector("select:nth-of-type(1)")?.value, semestreId:f.querySelector("select:nth-of-type(2)")?.value });
        } else if (event.target.classList.contains("programme-add-subject")) {
            event.preventDefault(); const f=event.target; const p=f.dataset.programme;
            envoyerOperationProgramme("AJOUTER_MATIERE", { programmeId:p, rattachementId:f.dataset.rattachement, matiereId:f.querySelector("select")?.value, credits:f.querySelector("[name=credits]")?.value });
        }
    });

    document.addEventListener("click", event => {

        const pageLink = event.target.closest("[data-page-link]");
        if (pageLink) {
            event.preventDefault();
            navigateTo(pageLink.dataset.pageLink);
            return;
        }

        const navLink = event.target.closest("[data-page]");
        if (navLink && navigation.contains(navLink)) {
            event.preventDefault();
            navigateTo(navLink.dataset.page);
            return;
        }

        const groupToggle = event.target.closest(".nav-group-toggle");
        if (groupToggle) {
            groupToggle.closest(".nav-group").classList.toggle("open");
            return;
        }

        const actionButton = event.target.closest("[data-action]");
        if (!actionButton) return;

        const action = actionButton.dataset.action;
        const pageKey = actionButton.dataset.page || currentPage;
        const id = Number(actionButton.dataset.id);

        if (action === "programme-activate") { envoyerOperationProgramme("ACTIVER_PROGRAMME", { programmeId: actionButton.dataset.id }); return; }
        if (action === "programme-archive") { if (window.confirm("Archiver ce brouillon ?")) envoyerOperationProgramme("ARCHIVER_PROGRAMME", { programmeId: actionButton.dataset.id }); return; }
        if (action === "programme-remove-ue") { if (window.confirm("Retirer cette UE du brouillon ?")) envoyerOperationProgramme("RETIRER_UE", { programmeId: actionButton.dataset.programme, rattachementId: actionButton.dataset.id }); return; }
        if (action === "programme-remove-subject") { if (window.confirm("Retirer cette matière du brouillon ?")) envoyerOperationProgramme("RETIRER_MATIERE", { programmeId: actionButton.dataset.programme, rattachementId: actionButton.dataset.id }); return; }

        
        // Ouverture du formulaire de création d'un compte
            if (action === "add-account") {
                event.preventDefault();
                ouvrirFormulaireCreationCompte();
                return;
            }

            if (action === "edit-account") {
            const compte = lireComptesUtilisateurs().find(
            item => Number(item.id) === id
            );

            if (compte) ouvrirFormulaireCompte(compte);
            return;
            }

            if (action === "toggle-account") {
            const compte = lireComptesUtilisateurs().find(
            item => Number(item.id) === id
            );

            if (compte) changerStatutCompte(compte);
            return;
            }

        if (action === "close-assignment") {
            const item = data.assignments.find(x => Number(x.id) === id);
            if (item && window.confirm(`Clôturer l'affectation de ${item.teacher} pour ${item.subject} ?`)) envoyerOperationPlanification("AFFECTATION_TERMINER", { id });
            return;
        }

        if (action === "add-enrollment") {
            ouvrirFormulaireInscription();
            return;
        }
        if (action === "change-class") {
            const record = data.enrollments.find(x => Number(x.id) === id);
            if (record) ouvrirFormulaireInscription(record, true);
            return;
        }
        if (action === "cancel-enrollment") {
            const record = data.enrollments.find(x => Number(x.id) === id);
            if (record && window.confirm(`Annuler l'inscription de ${record.student} ? L'historique sera conservé.`)) {
                envoyerOperationProfil("annuler-inscription", { inscriptionId: record.id });
            }
            return;
        }
        if (action === "add") {
            openForm(pageKey);
        }

        if (action === "edit") {
            const config = pages[pageKey];
            const record = data[config.collection].find(item => item.id === id);
            if (record) openForm(pageKey, record);
        }

        if (action === "view") {
            const config = pages[pageKey];
            const record = data[config.collection].find(item => item.id === id);
            if (record) viewRecord(pageKey, record);
        }

        if (action === "delete") {
            deleteRecord(pageKey, id);
        }

        if (action === "edit-from-view") {
            const config = pages[pageKey];
            const record = data[config.collection].find(item => item.id === id);
            if (record) openForm(pageKey, record);
        }

        if (action === "close-modal") {
            closeModal();
        }

        if (action === "reset-search") {
            currentSearch = "";

            const input = $("#tableSearch");
            if (input) input.value = "";

            applyTableSearch(currentPage);
        }
    });

    /* =====================================================
       11. FERMETURE DES MODALES
       ===================================================== */

    document.addEventListener("click", event => {
        if (event.target.id === "modalBackdrop") {
            closeModal();
        }
    });

    document.addEventListener("keydown", event => {
        if (event.key === "Escape") {
            closeModal();
            closeSidebarMobile();
        }

        if ((event.ctrlKey || event.metaKey) && event.key.toLowerCase() === "k") {
            event.preventDefault();
            $("#globalSearch").focus();
        }
    });

   /* =====================================================
       12. RECHERCHE GLOBALE
       ===================================================== */

    const globalSearch = $("#globalSearch");

    if (globalSearch) {
        globalSearch.addEventListener("input", event => {
            if (currentPage === "overview") {
                return;
            }

            currentSearch = event.target.value.trim().toLowerCase();

            const tableSearch = $("#tableSearch");
            if (tableSearch) tableSearch.value = currentSearch;

            applyTableSearch(currentPage);
        });

        globalSearch.addEventListener("focus", () => {
            if (window.innerWidth <= 600) {
                const container = globalSearch.closest(".global-search, .topbar-search") || globalSearch;
                container.style.width = "180px";
                container.style.border = "1px solid var(--border)";
                container.style.background = "white";
                container.style.padding = "0 10px";
                if (globalSearch.tagName !== "INPUT") {
                    const innerInput = $("input", globalSearch);
                    if (innerInput) innerInput.style.display = "block";
                }
            }
        });
    }

    /* =====================================================
       13. MENU MOBILE
       ===================================================== */

    const sidebar = $("#sidebar");
    const sidebarOverlay = $("#sidebarOverlay");

    function openSidebarMobile() {
        if (sidebar) sidebar.classList.add("open");
        if (sidebarOverlay) sidebarOverlay.classList.add("visible");
    }

    function closeSidebarMobile() {
        if (sidebar) sidebar.classList.remove("open");
        if (sidebarOverlay) sidebarOverlay.classList.remove("visible");
    }

    const menuToggle = $("#menuToggle");
    if (menuToggle) menuToggle.addEventListener("click", openSidebarMobile);

    const sidebarClose = $("#sidebarClose");
    if (sidebarClose) sidebarClose.addEventListener("click", closeSidebarMobile);

    if (sidebarOverlay) sidebarOverlay.addEventListener("click", closeSidebarMobile);

    /* =====================================================
       14. DATE ET PROFIL
       ===================================================== */

    function updateHeaderMeta() {
        const todayDateEl = $("#todayDate");
        if (todayDateEl) {
            const span = todayDateEl.querySelector("span") || todayDateEl;
            span.textContent = new Intl.DateTimeFormat("fr-FR", {
                weekday: "short",
                day: "2-digit",
                month: "short",
                year: "numeric"
            }).format(today);
        }

        const profileMenuButton = $("#profileMenuButton");
        if (profileMenuButton) {
            profileMenuButton.addEventListener("click", () => {
                toast("Les paramètres du compte sont accessibles depuis le menu latéral.", "warning");
            });
        }
    }
        
    /* =====================================================
       15. INITIALISATION
       ===================================================== */

    function initAdmin() {
        if (!pageContent) {
            window.setTimeout(initAdmin, 50);
            return;
        }

        try {
            updateHeaderMeta();
            chargerDonneesCatalogueSalles();
            updateNavigation("overview");
            renderOverview();
        } catch (err) {
            console.error("Erreur lors de l'initialisation de l'espace administrateur :", err);
        }
    }

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initAdmin);
    } else {
        initAdmin();
    }
    /* =====================================================
       16. RETOUR AJAX : CREATION D'UN COMPTE
       ===================================================== */

    window.actualiserApresCreationCompte = function (data) {

        if (data.status !== "success") {
            return;
        }

        const resultat = document.getElementById(
            "adminDataForm:operationResult"
        );

        if (!resultat || resultat.value !== "OK") {
            const erreur = document.getElementById("creationCompteErreur");

            if (erreur) {
                erreur.textContent =
                    "La création a échoué. Vérifiez les informations saisies.";
                erreur.style.display = "block";
            }

            return;
        }

        // Fermer la fenêtre de création
        closeModal();

        // Réinitialiser la recherche
        currentSearch = "";

        const recherche = $("#tableSearch");
        if (recherche) recherche.value = "";

        const rechercheGlobale = $("#globalSearch");
        if (rechercheGlobale) rechercheGlobale.value = "";

        // Actualiser la liste des comptes depuis les données JSF
        renderAccountsPage();

        toast("Le compte a été créé avec succès.", "success");
    };
    
    /* =========================================================
       STRUCTURE ACADÉMIQUE : FILIÈRES, NIVEAUX ET CLASSES
       ========================================================= */

    let structurePageActuelle = null;
    let structureRecherche = "";

    function lireDonneesStructure(type) {
        const champs = {
            tracks: "adminDataForm:filieresJson",
            levels: "adminDataForm:niveauxJson",
            classes: "adminDataForm:classesJson"
        };

        const champ = document.getElementById(champs[type]);

        if (!champ || !champ.value) {
            return [];
        }

        try {
            const donnees = JSON.parse(champ.value);
            return Array.isArray(donnees) ? donnees : [];
        } catch (error) {
            console.error("Erreur de lecture des données académiques :", error);
            return [];
        }
    }

    function structureEchapper(valeur) {
        if (typeof escapeHTML === "function") {
            return escapeHTML(String(valeur ?? ""));
        }

        return String(valeur ?? "").replace(/[&<>"']/g, caractere => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        })[caractere]);
    }

    function structureToast(message, type = "success") {
        if (typeof toast === "function") {
            toast(message, type);
        } else {
            console.log(message);
        }
    }

    function structurePageHeader(type) {
        const configurations = {
            tracks: {
                titre: "Gestion des filières",
                description: "Organisez les parcours de formation de votre établissement.",
                bouton: "Nouvelle filière"
            },
            levels: {
                titre: "Gestion des niveaux",
                description: "Configurez les différents niveaux de formation.",
                bouton: "Nouveau niveau"
            },
            classes: {
                titre: "Gestion des classes",
                description: "Organisez les classes par filière et niveau.",
                bouton: "Nouvelle classe"
            }
        };

        const config = configurations[type];

        return pageHeader(
            config.titre,
            config.description,
            "Organisation académique",
            `<button type="button"
                     class="button button-primary"
                     data-structure-action="create"
                     data-structure-type="${type}">
                <i class="fas fa-plus"></i>
                ${config.bouton}
            </button>`
        );
    }

    function structureStatistiques(type, donnees) {
        const nombre = donnees.length;

        let libelle = "élément(s) enregistré(s)";
        if (type === "tracks") libelle = "filière(s) enregistrée(s)";
        if (type === "levels") libelle = "niveau(x) enregistré(s)";
        if (type === "classes") libelle = "classe(s) enregistrée(s)";

        return `
            <div class="panel" style="margin-bottom: 20px;">
                <div style="display:flex;align-items:center;gap:12px;">
                    <div class="brand-mark">
                        <i class="fas fa-database"></i>
                    </div>
                    <div>
                        <strong style="font-size:22px;">${nombre}</strong>
                        <div style="color:var(--text-muted, #777);font-size:13px;">
                            ${libelle}
                        </div>
                    </div>
                </div>
            </div>
        `;
    }

    function structureTableau(type, donnees) {
        let colonnes = "";
        let lignes = "";

        if (type === "tracks") {
            colonnes = `
                <th>Code</th>
                <th>Libellé</th>
                <th>Établissement</th>
                <th>Actions</th>
            `;

            lignes = donnees.map(item => `
                <tr>
                    <td><strong>${structureEchapper(item.code)}</strong></td>
                    <td>${structureEchapper(item.libelle)}</td>
                    <td>${structureEchapper(item.etablissement)}</td>
                    <td>
                        ${structureActionsLigne(type, item.id)}
                    </td>
                </tr>
            `).join("");
        }

        if (type === "levels") {
            colonnes = `
                <th>Ordre</th>
                <th>Libellé du niveau</th>
                <th>Actions</th>
            `;

            lignes = donnees.map(item => `
                <tr>
                    <td>${structureEchapper(item.ordre)}</td>
                    <td><strong>${structureEchapper(item.libelle)}</strong></td>
                    <td>
                        ${structureActionsLigne(type, item.id)}
                    </td>
                </tr>
            `).join("");
        }

        if (type === "classes") {
            colonnes = `
                <th>Classe</th>
                <th>Filière</th>
                <th>Niveau</th>
                <th>Actions</th>
            `;

            lignes = donnees.map(item => `
                <tr>
                    <td><strong>${structureEchapper(item.libelle)}</strong></td>
                    <td>
                        ${structureEchapper(item.filiereCode)}
                        <span style="display:block;font-size:12px;color:var(--text-muted, #777);">
                            ${structureEchapper(item.filiereLibelle)}
                        </span>
                    </td>
                    <td>${structureEchapper(item.niveauLibelle)}</td>
                    <td>
                        ${structureActionsLigne(type, item.id)}
                    </td>
                </tr>
            `).join("");
        }

        if (!lignes) {
            lignes = `
                <tr>
                    <td colspan="${type === "tracks" || type === "classes" ? 4 : 3}"
                        style="text-align:center;padding:30px;">
                        Aucune donnée enregistrée pour le moment.
                    </td>
                </tr>
            `;
        }

        return `
            <div class="panel table-panel">
                <div class="table-toolbar">
                    <div>
                        <input type="search"
                               class="form-control"
                               id="structureTableSearch"
                               placeholder="Rechercher..."
                               value="${structureEchapper(structureRecherche)}"/>
                    </div>
                    <span>${donnees.length} résultat(s)</span>
                </div>

                <div class="table-responsive">
                    <table class="data-table">
                        <thead>
                            <tr>${colonnes}</tr>
                        </thead>
                        <tbody id="structureTableBody">
                            ${lignes}
                        </tbody>
                    </table>
                </div>
            </div>
        `;
    }

    function structureActionsLigne(type, id) {
        return `
            <div class="row-actions">
                <button type="button"
                        class="icon-action"
                        title="Modifier"
                        data-structure-action="edit"
                        data-structure-type="${type}"
                        data-structure-id="${id}">
                    <i class="fas fa-pen"></i>
                </button>

                <button type="button"
                        class="icon-action"
                        title="Supprimer"
                        data-structure-action="delete"
                        data-structure-type="${type}"
                        data-structure-id="${id}">
                    <i class="fas fa-trash"></i>
                </button>
            </div>
        `;
    }

    function rendreRubriqueStructure(type) {
        structurePageActuelle = type;
        structureRecherche = "";

        const conteneur = document.getElementById("pageContent");
        if (!conteneur) return;

        const donnees = lireDonneesStructure(type);

        conteneur.innerHTML = `
            ${structurePageHeader(type)}
            ${structureStatistiques(type, donnees)}
            ${structureTableau(type, donnees)}
        `;

        structureBrancherRecherche();
    }

    function structureBrancherRecherche() {
        const champ = document.getElementById("structureTableSearch");

        if (!champ) return;

        champ.addEventListener("input", () => {
            structureRecherche = champ.value.toLowerCase().trim();
            structureActualiserLignes();
        });
    }

    function structureActualiserLignes() {
        const type = structurePageActuelle;
        const toutesLesDonnees = lireDonneesStructure(type);

        const donnees = toutesLesDonnees.filter(item => {
            const texte = type === "tracks"
                ? `${item.code} ${item.libelle} ${item.etablissement}`
                : type === "levels"
                    ? `${item.libelle} ${item.ordre}`
                    : `${item.libelle} ${item.filiereCode} ${item.filiereLibelle} ${item.niveauLibelle}`;

            return texte.toLowerCase().includes(structureRecherche);
        });

        const temporaire = document.createElement("div");
        temporaire.innerHTML = structureTableau(type, donnees);

        const nouveauCorps = temporaire.querySelector("#structureTableBody");
        const ancienCorps = document.getElementById("structureTableBody");

        if (nouveauCorps && ancienCorps) {
            ancienCorps.innerHTML = nouveauCorps.innerHTML;
        }

        const compteur = document.querySelector(".table-toolbar span");
        if (compteur) {
            compteur.textContent = `${donnees.length} résultat(s)`;
        }
    }

    /* =========================================================
       FORMULAIRES DE LA STRUCTURE ACADÉMIQUE
       ========================================================= */

    function structureChamp(label, name, value = "", type = "text", required = true) {
        return `
            <div class="form-field">
                <label class="field-label" for="structure_${name}">
                    ${label}${required ? " *" : ""}
                </label>
                <input
                    type="${type}"
                    id="structure_${name}"
                    name="${name}"
                    class="form-control"
                    value="${structureEchapper(value)}"
                    ${required ? "required" : ""}
                    autocomplete="off"/>
            </div>
        `;
    }

    function structureSelect(label, name, options, selected = "") {
        return `
            <div class="form-field">
                <label class="field-label" for="structure_${name}">
                    ${label} *
                </label>
                <select id="structure_${name}"
                        name="${name}"
                        class="form-control"
                        required>
                    <option value="">Sélectionner...</option>
                    ${options.map(option => `
                        <option value="${structureEchapper(option.value)}"
                                ${String(option.value) === String(selected) ? "selected" : ""}>
                            ${structureEchapper(option.label)}
                        </option>
                    `).join("")}
                </select>
            </div>
        `;
    }

    function structureOuvrirFormulaire(type, id = null) {
        const donnees = lireDonneesStructure(type);
        const element = id
            ? donnees.find(item => String(item.id) === String(id))
            : null;

        if (id && !element) {
            structureToast("L'élément demandé est introuvable.", "error");
            return;
        }

        const edition = Boolean(element);

        let titre = "";
        let champs = "";

        if (type === "tracks") {
            titre = edition ? "Modifier une filière" : "Nouvelle filière";

            champs = `
                <div class="form-two-columns">
                    ${structureChamp("Code de la filière", "code", element?.code || "")}
                    ${structureChamp("Libellé", "libelle", element?.libelle || "")}
                </div>
            `;
        }

        if (type === "levels") {
            titre = edition ? "Modifier un niveau" : "Nouveau niveau";

            champs = `
                <div class="form-two-columns">
                    ${structureChamp("Libellé du niveau", "libelle", element?.libelle || "")}
                    ${structureChamp("Ordre", "ordre", element?.ordre ?? "", "number")}
                </div>
                <p class="form-note">
                    L'ordre détermine la position du niveau dans la progression académique.
                </p>
            `;
        }

        if (type === "classes") {
            titre = edition ? "Modifier une classe" : "Nouvelle classe";

            const filieres = lireDonneesStructure("tracks");
            const niveaux = lireDonneesStructure("levels");

            const optionsFilieres = filieres.map(f => ({
                value: f.id,
                label: `${f.code} - ${f.libelle}`
            }));

            const optionsNiveaux = niveaux.map(n => ({
                value: n.id,
                label: `${n.libelle} (ordre ${n.ordre})`
            }));

            champs = `
                ${structureChamp("Nom de la classe", "libelle", element?.libelle || "")}

                <div class="form-two-columns">
                    ${structureSelect(
                        "Filière",
                        "filiereId",
                        optionsFilieres,
                        element?.filiereId || ""
                    )}

                    ${structureSelect(
                        "Niveau",
                        "niveauId",
                        optionsNiveaux,
                        element?.niveauId || ""
                    )}
                </div>

                ${filieres.length === 0 || niveaux.length === 0
                    ? `<p class="form-note">
                        Vous devez d'abord créer au moins une filière et un niveau
                        avant de pouvoir créer une classe.
                       </p>`
                    : ""}
            `;
        }

        const modalRoot = document.getElementById("modalRoot");
        if (!modalRoot) return;

        modalRoot.innerHTML = `
            <div class="modal-backdrop" id="structureModalBackdrop">
                <div class="modal" role="dialog" aria-modal="true">
                    <div class="modal-header">
                        <div>
                            <h2>${titre}</h2>
                            <p>Organisation académique</p>
                        </div>

                        <button type="button"
                                class="icon-button"
                                id="structureModalClose"
                                aria-label="Fermer">
                            <i class="fas fa-times"></i>
                        </button>
                    </div>

                    <form id="structureModalForm">
                        <div class="modal-body">
                            ${champs}
                            <div id="structureFormError"
                                 class="form-error"
                                 style="display:none;"></div>
                        </div>

                        <div class="modal-actions">
                            <button type="button"
                                    class="button button-secondary"
                                    id="structureModalCancel">
                                Annuler
                            </button>

                            <button type="submit"
                                    class="button button-primary"
                                    id="structureModalSubmit"
                                    ${type === "classes" &&
                                      (lireDonneesStructure("tracks").length === 0 ||
                                       lireDonneesStructure("levels").length === 0)
                                      ? "disabled" : ""}>
                                ${edition ? "Enregistrer les modifications" : "Créer"}
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        `;

        const fermer = () => {
            if (typeof closeModal === "function") {
                closeModal();
            } else {
                modalRoot.innerHTML = "";
            }
        };

        document.getElementById("structureModalClose")
            ?.addEventListener("click", fermer);

        document.getElementById("structureModalCancel")
            ?.addEventListener("click", fermer);

        document.getElementById("structureModalBackdrop")
            ?.addEventListener("click", event => {
                if (event.target.id === "structureModalBackdrop") {
                    fermer();
                }
            });

        document.getElementById("structureModalForm")
            ?.addEventListener("submit", event => {
                event.preventDefault();

                const form = event.currentTarget;
                const donneesFormulaire = new FormData(form);

                const valeurs = {
                    code: donneesFormulaire.get("code") || "",
                    libelle: donneesFormulaire.get("libelle") || "",
                    ordre: donneesFormulaire.get("ordre") || "",
                    filiereId: donneesFormulaire.get("filiereId") || "",
                    niveauId: donneesFormulaire.get("niveauId") || ""
                };

                const erreur = structureValiderFormulaire(type, valeurs);

                const zoneErreur = document.getElementById("structureFormError");

                if (erreur) {
                    zoneErreur.textContent = erreur;
                    zoneErreur.style.display = "block";
                    return;
                }

                const action = `${edition ? "modifier" : "creer"}-${type === "tracks"
                    ? "filiere"
                    : type === "levels"
                        ? "niveau"
                        : "classe"}`;

                structureEnvoyerOperation(action, {
                    id: element?.id || "",
                    ...valeurs
                });
            });
    }

    function structureValiderFormulaire(type, valeurs) {
        if (type === "tracks") {
            if (!valeurs.code.trim() || !valeurs.libelle.trim()) {
                return "Veuillez renseigner le code et le libellé de la filière.";
            }

            if (valeurs.code.trim().length > 30) {
                return "Le code ne doit pas dépasser 30 caractères.";
            }

            if (valeurs.libelle.trim().length > 150) {
                return "Le libellé ne doit pas dépasser 150 caractères.";
            }
        }

        if (type === "levels") {
            if (!valeurs.libelle.trim() || !valeurs.ordre) {
                return "Veuillez renseigner le libellé et l'ordre du niveau.";
            }

            const ordre = Number(valeurs.ordre);

            if (!Number.isInteger(ordre) || ordre < 1 || ordre > 32767) {
                return "L'ordre doit être un entier compris entre 1 et 32767.";
            }

            if (valeurs.libelle.trim().length > 50) {
                return "Le libellé ne doit pas dépasser 50 caractères.";
            }
        }

        if (type === "classes") {
            if (!valeurs.libelle.trim()
                    || !valeurs.filiereId
                    || !valeurs.niveauId) {
                return "Veuillez renseigner le nom, la filière et le niveau.";
            }

            if (valeurs.libelle.trim().length > 100) {
                return "Le nom de la classe ne doit pas dépasser 100 caractères.";
            }
        }

        return "";
    }


    /* =========================================================
       ENVOI DES OPÉRATIONS VERS JSF / POSTGRESQL
       ========================================================= */

    function structureEnvoyerOperation(action, valeurs = {}) {
        const champs = {
            "adminDataForm:structureAction": action,
            "adminDataForm:structureId": valeurs.id ?? "",
            "adminDataForm:structureCode": valeurs.code ?? "",
            "adminDataForm:structureLibelle": valeurs.libelle ?? "",
            "adminDataForm:structureOrdre": valeurs.ordre ?? "",
            "adminDataForm:structureFiliereId": valeurs.filiereId ?? "",
            "adminDataForm:structureNiveauId": valeurs.niveauId ?? ""
        };

        for (const [id, valeur] of Object.entries(champs)) {
            const champ = document.getElementById(id);

            if (!champ) {
                structureToast("Un champ technique est introuvable : " + id, "error");
                return;
            }

            champ.value = valeur;
        }

        const resultat = document.getElementById("adminDataForm:structureOperationResult");
        if (resultat) resultat.value = "";

        const bouton = document.getElementById("adminDataForm:gererStructure");

        if (!bouton) {
            structureToast("La commande de gestion académique est introuvable.", "error");
            return;
        }

        bouton.click();
    }

    /* =========================================================
       SUPPRESSION
       ========================================================= */

    function structureConfirmerSuppression(type, id) {
        const donnees = lireDonneesStructure(type);
        const element = donnees.find(item => String(item.id) === String(id));

        if (!element) {
            structureToast("Élément introuvable.", "error");
            return;
        }

        const nom = element.libelle;

        const confirmation = confirm(
            `Voulez-vous vraiment supprimer "${nom}" ?\n\n`
            + "Cette opération sera refusée si des données académiques en dépendent."
        );

        if (!confirmation) return;

        const action = type === "tracks"
            ? "supprimer-filiere"
            : type === "levels"
                ? "supprimer-niveau"
                : "supprimer-classe";

        structureEnvoyerOperation(action, { id });
    }

    /* =========================================================
       GESTION DES CLICS DES TROIS RUBRIQUES
       ========================================================= */

    document.addEventListener("click", event => {
        const bouton = event.target.closest("[data-structure-action]");
        if (!bouton) return;

        const action = bouton.dataset.structureAction;
        const type = bouton.dataset.structureType;
        const id = bouton.dataset.structureId;

        if (!["tracks", "levels", "classes"].includes(type)) return;

        event.preventDefault();

        if (action === "create") {
            structureOuvrirFormulaire(type);
            return;
        }

        if (action === "edit") {
            structureOuvrirFormulaire(type, id);
            return;
        }

        if (action === "delete") {
            structureConfirmerSuppression(type, id);
        }
    });

    /* =========================================================
       RETOUR DE L'AJAX JSF
       ========================================================= */

    window.actualiserStructureApresAjax = function(data) {
        if (data.status !== "success") return;

        const resultat = document.getElementById(
            "adminDataForm:structureOperationResult"
        );

        if (!resultat) return;

        const message = resultat.value || "";

        if (message === "OK") {
            if (typeof closeModal === "function") {
                closeModal();
            }

            structureRecherche = "";

            if (structurePageActuelle) {
                rendreRubriqueStructure(structurePageActuelle);
            }

            structureToast("Opération effectuée avec succès.", "success");

            resultat.value = "";
            return;
        }

        if (message.startsWith("ERREUR:")) {
            structureToast(message.substring(7), "error");
            resultat.value = "";
        }
    };
    
        /* =========================================================
       17. GESTION DES ANNEES ACADEMIQUES
       ========================================================= */

    let anneeRecherche = "";
    let anneeFiltreStatut = "TOUS";

    /* ---------------------------------------------------------
       LECTURE DES DONNEES
       --------------------------------------------------------- */

    function lireAnneesAcademiques() {
        const champ = document.getElementById(
            "adminDataForm:anneesJson"
        );

        if (!champ || !champ.value) {
            return [];
        }

        try {
            const donnees = JSON.parse(champ.value);
            return Array.isArray(donnees) ? donnees : [];
        } catch (error) {
            console.error("Erreur de lecture des années académiques :", error);
            return [];
        }
    }

    function anneeEchapper(valeur) {
        return String(valeur ?? "").replace(/[&<>"']/g, caractere => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        })[caractere]);
    }

    function anneeDateFrancaise(valeur) {
        if (!valeur) return "—";

        const date = new Date(valeur + "T00:00:00");

        if (Number.isNaN(date.getTime())) {
            return valeur;
        }

        return new Intl.DateTimeFormat("fr-FR", {
            day: "2-digit",
            month: "short",
            year: "numeric"
        }).format(date);
    }

    function anneeStatutLibelle(statut) {
        const libelles = {
            PLANIFIEE: "Planifiée",
            EN_COURS: "En cours",
            CLOTUREE: "Clôturée"
        };

        return libelles[statut] || statut || "Inconnu";
    }

    function anneeStatutStyle(statut) {
        const styles = {
            PLANIFIEE: "background:#fff3cd;color:#856404;",
            EN_COURS: "background:#d1e7dd;color:#0f5132;",
            CLOTUREE: "background:#e2e3e5;color:#41464b;"
        };

        return styles[statut] || "background:#eee;color:#555;";
    }

    /* ---------------------------------------------------------
       EN-TETE DE LA RUBRIQUE
       --------------------------------------------------------- */

    function anneePageHeader() {
        return pageHeader(
            "Années académiques",
            "Planifiez et gérez les périodes académiques de votre établissement.",
            "Gestion pédagogique",
            `
                <button type="button"
                        class="button button-primary"
                        data-annee-action="create">
                    <i class="fas fa-plus"></i>
                    Nouvelle année
                </button>
            `
        );
    }

    /* ---------------------------------------------------------
       STATISTIQUES
       --------------------------------------------------------- */

    function anneeStatistiques(annees) {
        const total = annees.length;

        const planifiees = annees.filter(
            a => a.statut === "PLANIFIEE"
        ).length;

        const enCours = annees.filter(
            a => a.statut === "EN_COURS"
        ).length;

        const cloturees = annees.filter(
            a => a.statut === "CLOTUREE"
        ).length;

        return `
            <div class="stats-grid" style="margin-bottom:22px;">

                <div class="stat-card">
                    <div class="stat-card-icon">
                        <i class="fas fa-calendar-alt"></i>
                    </div>
                    <div>
                        <span class="stat-label">Total des années</span>
                        <strong class="stat-value">${total}</strong>
                    </div>
                </div>

                <div class="stat-card">
                    <div class="stat-card-icon">
                        <i class="fas fa-calendar-plus"></i>
                    </div>
                    <div>
                        <span class="stat-label">Planifiées</span>
                        <strong class="stat-value">${planifiees}</strong>
                    </div>
                </div>

                <div class="stat-card">
                    <div class="stat-card-icon">
                        <i class="fas fa-calendar-check"></i>
                    </div>
                    <div>
                        <span class="stat-label">En cours</span>
                        <strong class="stat-value">${enCours}</strong>
                    </div>
                </div>

                <div class="stat-card">
                    <div class="stat-card-icon">
                        <i class="fas fa-calendar-times"></i>
                    </div>
                    <div>
                        <span class="stat-label">Clôturées</span>
                        <strong class="stat-value">${cloturees}</strong>
                    </div>
                </div>

            </div>
        `;
    }

    /* ---------------------------------------------------------
       TABLEAU
       --------------------------------------------------------- */

    function anneeTableau(annees) {
        let lignes = "";

        if (annees.length === 0) {
            lignes = `
                <tr>
                    <td colspan="5"
                        style="text-align:center;padding:35px;">
                        <i class="fas fa-calendar-alt"
                           style="font-size:25px;color:var(--text-muted,#888);"></i>

                        <p style="margin-top:12px;">
                            Aucune année académique enregistrée.
                        </p>
                    </td>
                </tr>
            `;
        } else {
            lignes = annees.map(annee => `
                <tr>
                    <td>
                        <strong>${anneeEchapper(annee.libelle)}</strong>
                    </td>

                    <td>${anneeDateFrancaise(annee.dateDebut)}</td>

                    <td>${anneeDateFrancaise(annee.dateFin)}</td>

                    <td>
                        <span style="
                            display:inline-block;
                            padding:6px 11px;
                            border-radius:20px;
                            font-size:12px;
                            font-weight:600;
                            ${anneeStatutStyle(annee.statut)}
                        ">
                            ${anneeStatutLibelle(annee.statut)}
                        </span>
                    </td>

                    <td>
                        <div class="row-actions">
                            <button type="button"
                                    class="icon-action"
                                    title="Modifier"
                                    data-annee-action="edit"
                                    data-annee-id="${annee.idAnnee}">
                                <i class="fas fa-pen"></i>
                            </button>
                        </div>
                    </td>
                </tr>
            `).join("");
        }

        return `
            <div class="panel table-panel">

                <div class="table-toolbar">
                    <div style="
                        display:flex;
                        gap:10px;
                        flex-wrap:wrap;
                        flex:1;
                    ">
                        <input type="search"
                               id="anneeTableSearch"
                               class="form-control"
                               placeholder="Rechercher une année..."
                               value="${anneeEchapper(anneeRecherche)}"
                               style="max-width:300px;">

                        <select id="anneeTableFilter"
                                class="form-control"
                                style="max-width:180px;">
                            <option value="TOUS"
                                ${anneeFiltreStatut === "TOUS" ? "selected" : ""}>
                                Tous les statuts
                            </option>

                            <option value="PLANIFIEE"
                                ${anneeFiltreStatut === "PLANIFIEE" ? "selected" : ""}>
                                Planifiées
                            </option>

                            <option value="EN_COURS"
                                ${anneeFiltreStatut === "EN_COURS" ? "selected" : ""}>
                                En cours
                            </option>

                            <option value="CLOTUREE"
                                ${anneeFiltreStatut === "CLOTUREE" ? "selected" : ""}>
                                Clôturées
                            </option>
                        </select>
                    </div>

                    <span>${annees.length} résultat(s)</span>
                </div>

                <div class="table-responsive">
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>Année académique</th>
                                <th>Date de début</th>
                                <th>Date de fin</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody id="anneeTableBody">
                            ${lignes}
                        </tbody>
                    </table>
                </div>
            </div>
        `;
    }

    /* ---------------------------------------------------------
       AFFICHAGE DE LA RUBRIQUE
       --------------------------------------------------------- */

    function rendreRubriqueAnneesAcademiques() {
        anneeRecherche = "";
        anneeFiltreStatut = "TOUS";

        const conteneur = document.getElementById("pageContent");

        if (!conteneur) return;

        const annees = lireAnneesAcademiques();

        conteneur.innerHTML = `
            ${anneePageHeader()}
            ${anneeStatistiques(annees)}
            ${anneeTableau(annees)}
        `;

        anneeBrancherRecherche();
    }

    /* ---------------------------------------------------------
       RECHERCHE ET FILTRE
       --------------------------------------------------------- */

    function anneeBrancherRecherche() {
        const recherche = document.getElementById("anneeTableSearch");
        const filtre = document.getElementById("anneeTableFilter");

        if (recherche) {
            recherche.addEventListener("input", () => {
                anneeRecherche = recherche.value.trim().toLowerCase();
                anneeActualiserTableau();
            });
        }

        if (filtre) {
            filtre.addEventListener("change", () => {
                anneeFiltreStatut = filtre.value;
                anneeActualiserTableau();
            });
        }
    }

    function anneeActualiserTableau() {
        const toutesLesAnnees = lireAnneesAcademiques();

        const annees = toutesLesAnnees.filter(annee => {
            const texte = [
                annee.libelle,
                annee.dateDebut,
                annee.dateFin,
                anneeStatutLibelle(annee.statut)
            ].join(" ").toLowerCase();

            const correspondRecherche = texte.includes(anneeRecherche);

            const correspondStatut =
                anneeFiltreStatut === "TOUS"
                || annee.statut === anneeFiltreStatut;

            return correspondRecherche && correspondStatut;
        });

        const temporaire = document.createElement("div");
        temporaire.innerHTML = anneeTableau(annees);

        const nouveauCorps = temporaire.querySelector("#anneeTableBody");
        const ancienCorps = document.getElementById("anneeTableBody");

        if (nouveauCorps && ancienCorps) {
            ancienCorps.innerHTML = nouveauCorps.innerHTML;
        }

        const ancienCompteur = document.querySelector(
            "#pageContent .table-toolbar > span"
        );

        if (ancienCompteur) {
            ancienCompteur.textContent = `${annees.length} résultat(s)`;
        }
    }

    /* ---------------------------------------------------------
       CHAMPS DU FORMULAIRE
       --------------------------------------------------------- */

    function anneeChamp(label, name, value = "", type = "text") {
        return `
            <div class="form-field">
                <label class="field-label" for="annee_${name}">
                    ${label} *
                </label>

                <input type="${type}"
                       id="annee_${name}"
                       name="${name}"
                       class="form-control"
                       value="${anneeEchapper(value)}"
                       required
                       autocomplete="off">
            </div>
        `;
    }

    /* ---------------------------------------------------------
       FORMULAIRE DE CREATION / MODIFICATION
       --------------------------------------------------------- */

    function anneeOuvrirFormulaire(id = null) {
        const annees = lireAnneesAcademiques();

        const annee = id
            ? annees.find(item => String(item.idAnnee) === String(id))
            : null;

        if (id && !annee) {
            toast("Année académique introuvable.", "error");
            return;
        }

        const edition = Boolean(annee);

        const modalRoot = document.getElementById("modalRoot");

        if (!modalRoot) return;

        modalRoot.innerHTML = `
            <div class="modal-backdrop" id="anneeModalBackdrop">

                <div class="modal" role="dialog" aria-modal="true">

                    <div class="modal-header">
                        <div>
                            <h2>
                                ${edition
                                    ? "Modifier une année académique"
                                    : "Nouvelle année académique"}
                            </h2>

                            <p>Gestion des périodes académiques</p>
                        </div>

                        <button type="button"
                                class="icon-button"
                                id="anneeModalClose"
                                aria-label="Fermer">
                            <i class="fas fa-times"></i>
                        </button>
                    </div>

                    <form id="anneeModalForm">

                        <div class="modal-body">

                            ${anneeChamp(
                                "Libellé de l'année",
                                "libelle",
                                annee?.libelle || ""
                            )}

                            <div class="form-two-columns">
                                ${anneeChamp(
                                    "Date de début",
                                    "dateDebut",
                                    annee?.dateDebut || "",
                                    "date"
                                )}

                                ${anneeChamp(
                                    "Date de fin",
                                    "dateFin",
                                    annee?.dateFin || "",
                                    "date"
                                )}
                            </div>

                            <div class="form-field">
                                <label class="field-label" for="annee_statut">
                                    Statut *
                                </label>

                                <select id="annee_statut"
                                        name="statut"
                                        class="form-control"
                                        required>

                                    <option value="PLANIFIEE"
                                        ${annee?.statut === "PLANIFIEE" || !annee
                                            ? "selected" : ""}>
                                        Planifiée
                                    </option>

                                    <option value="EN_COURS"
                                        ${annee?.statut === "EN_COURS"
                                            ? "selected" : ""}>
                                        En cours
                                    </option>

                                    <option value="CLOTUREE"
                                        ${annee?.statut === "CLOTUREE"
                                            ? "selected" : ""}>
                                        Clôturée
                                    </option>
                                </select>
                            </div>

                            <div id="anneeFormError"
                                 class="form-error"
                                 style="display:none;">
                            </div>

                        </div>

                        <div class="modal-actions">

                            <button type="button"
                                    class="button button-secondary"
                                    id="anneeModalCancel">
                                Annuler
                            </button>

                            <button type="submit"
                                    class="button button-primary">
                                ${edition ? "Enregistrer les modifications" : "Créer l'année"}
                            </button>

                        </div>
                    </form>
                </div>
            </div>
        `;

        const fermer = () => closeModal();

        document.getElementById("anneeModalClose")
            ?.addEventListener("click", fermer);

        document.getElementById("anneeModalCancel")
            ?.addEventListener("click", fermer);

        document.getElementById("anneeModalBackdrop")
            ?.addEventListener("click", event => {
                if (event.target.id === "anneeModalBackdrop") {
                    fermer();
                }
            });

        document.getElementById("anneeModalForm")
            ?.addEventListener("submit", event => {
                event.preventDefault();

                const formulaire = event.currentTarget;
                const donnees = new FormData(formulaire);

                const valeurs = {
                    libelle: donnees.get("libelle") || "",
                    dateDebut: donnees.get("dateDebut") || "",
                    dateFin: donnees.get("dateFin") || "",
                    statut: donnees.get("statut") || ""
                };

                const erreur = anneeValiderFormulaire(valeurs);
                const zoneErreur = document.getElementById("anneeFormError");

                if (erreur) {
                    zoneErreur.textContent = erreur;
                    zoneErreur.style.display = "block";
                    return;
                }

                anneeEnvoyerOperation(
                    edition ? "modifier" : "creer",
                    {
                        id: annee?.idAnnee || "",
                        ...valeurs
                    }
                );
            });
    }

    /* ---------------------------------------------------------
       VALIDATION DU FORMULAIRE
       --------------------------------------------------------- */

    function anneeValiderFormulaire(valeurs) {
        if (!valeurs.libelle.trim()) {
            return "Veuillez renseigner le libellé de l'année académique.";
        }

        if (valeurs.libelle.trim().length > 30) {
            return "Le libellé ne doit pas dépasser 30 caractères.";
        }

        if (!valeurs.dateDebut || !valeurs.dateFin) {
            return "Veuillez renseigner les deux dates.";
        }

        if (valeurs.dateFin <= valeurs.dateDebut) {
            return "La date de fin doit être postérieure à la date de début.";
        }

        if (!["PLANIFIEE", "EN_COURS", "CLOTUREE"].includes(valeurs.statut)) {
            return "Le statut sélectionné est invalide.";
        }

        return "";
    }

    /* ---------------------------------------------------------
       ENVOI VERS JSF / POSTGRESQL
       --------------------------------------------------------- */

    function anneeEnvoyerOperation(action, valeurs = {}) {
        const champs = {
            "adminDataForm:anneeAction": action,
            "adminDataForm:anneeId": valeurs.id ?? "",
            "adminDataForm:anneeLibelle": valeurs.libelle ?? "",
            "adminDataForm:anneeDateDebut": valeurs.dateDebut ?? "",
            "adminDataForm:anneeDateFin": valeurs.dateFin ?? "",
            "adminDataForm:anneeStatut": valeurs.statut ?? ""
        };

        for (const [id, valeur] of Object.entries(champs)) {
            const champ = document.getElementById(id);

            if (!champ) {
                toast("Champ technique introuvable : " + id, "error");
                return;
            }

            champ.value = valeur;
        }

        const resultat = document.getElementById(
            "adminDataForm:anneeOperationResult"
        );

        if (resultat) {
            resultat.value = "";
        }

        const bouton = document.getElementById(
            "adminDataForm:gererAnnee"
        );

        if (!bouton) {
            toast("La commande de gestion des années est introuvable.", "error");
            return;
        }

        bouton.click();
    }

    /* ---------------------------------------------------------
       CLICS SUR LES ACTIONS
       --------------------------------------------------------- */

    document.addEventListener("click", event => {
        const bouton = event.target.closest("[data-annee-action]");

        if (!bouton) return;

        event.preventDefault();

        const action = bouton.dataset.anneeAction;
        const id = bouton.dataset.anneeId;

        if (action === "create") {
            anneeOuvrirFormulaire();
        }

        if (action === "edit") {
            anneeOuvrirFormulaire(id);
        }
    });

    /* ---------------------------------------------------------
       RETOUR AJAX JSF
       --------------------------------------------------------- */

    window.actualiserProfilsApresAjax = function(data) {
        if (data.status !== "success") return;
        const champ = document.getElementById("adminDataForm:profilsOperationResult");
        if (!champ) return;
        const message = champ.value || "";
        if (message.startsWith("SUCCESS|")) {
            actualiserDonneesProfils();
            closeModal();
            renderConfiguredPage(currentPage);
            toast(message.substring(8), "success");
            champ.value = "";
        } else if (message.startsWith("ERROR|")) {
            toast(message.substring(6), "error");
        }
    };

    window.actualiserAnneesApresAjax = function(data) {
        if (data.status !== "success") return;

        const resultat = document.getElementById(
            "adminDataForm:anneeOperationResult"
        );

        if (!resultat) return;

        const message = resultat.value || "";

        if (message.startsWith("SUCCESS|")) {
            const confirmation = message.substring(8);

            closeModal();

            anneeRecherche = "";
            anneeFiltreStatut = "TOUS";

            rendreRubriqueAnneesAcademiques();

            toast(confirmation, "success");

            resultat.value = "";
            return;
        }

        if (message.startsWith("ERROR|")) {
            const erreur = message.substring(6);
            const zoneErreur = document.getElementById("anneeFormError");

            if (zoneErreur) {
                zoneErreur.textContent = erreur;
                zoneErreur.style.display = "block";
            } else {
                toast(erreur, "error");
            }

            resultat.value = "";
        }
    };


    window.actualiserCatalogueSallesApresAjax = function (dataAjax) {
        if(dataAjax.status!=="success")return;
        const result=document.getElementById("adminDataForm:catalogueOperationResult"); if(!result)return;
        const message=result.value||"";
        if(message.startsWith("SUCCES:")) { chargerDonneesCatalogueSalles(); closeModal(); renderConfiguredPage(currentPage); toast(message.substring(7),"success"); result.value=""; }
        else if(message.startsWith("ERREUR:")) { toast(message.substring(7),"error"); result.value=""; }
    };

    /* =====================================================
       REGLES ACADEMIQUES - DONNEES REELLES POSTGRESQL
       ===================================================== */
    let rulesCache = [];
    let rulesProgramsCache = [];

    function lireJsonCache(id) {
        const el = document.getElementById("adminDataForm:" + id);
        if (!el || !el.value) return [];
        try { return JSON.parse(el.value); } catch (e) { console.error(e); return []; }
    }

    function renderRulesPage() {
        rulesCache = lireJsonCache("reglesJson");
        rulesProgramsCache = lireJsonCache("programmesReglesJson");
        const content = document.getElementById("pageContent");
        if (!content) return;

        const notations = rulesCache.filter(r => r.type === "NOTATION");
        const validations = rulesCache.filter(r => r.type === "VALIDATION");
        const ligne = (r, type) => `
            <tr>
                <td>${escapeHTML(type === "NOTATION" ? r.composante : r.niveauApplication)}</td>
                <td>${escapeHTML(type === "NOTATION" ? r.typeEvaluation : ("Seuil : " + r.moyenneMinimale + "/20"))}</td>
                <td>${escapeHTML(type === "NOTATION" ? (r.ponderation + " %") : (r.compensationAutorisee ? "Oui" : "Non"))}</td>
                <td>${escapeHTML(r.programme || "Générale")}</td>
                <td>${escapeHTML(r.dateDebut)}${r.dateFin ? " → " + escapeHTML(r.dateFin) : " → Sans fin"}</td>
                <td><button type="button" class="button button-secondary button-small" data-rule-edit="${r.id}" data-rule-type="${type}">Modifier</button></td>
            </tr>`;
        content.innerHTML = `
            ${pageHeader("Règles académiques", "Configuration", "Configurez les pondérations des évaluations et les critères de validation appliqués à l'établissement ou à un programme.", `
                <button class="button button-primary" type="button" data-rule-new="NOTATION">Nouvelle règle de notation</button>
                <button class="button button-secondary" type="button" data-rule-new="VALIDATION">Nouvelle règle de validation</button>
            `)}
            <section class="panel" style="margin-bottom:24px">
                <div class="panel-heading"><div><h2 class="panel-title">Règles de notation</h2><p class="panel-subtitle">Interrogations, devoirs, compositions et rattrapages.</p></div></div>
                <div class="table-wrap"><table class="data-table"><thead><tr><th>Composante</th><th>Évaluation</th><th>Pondération</th><th>Application</th><th>Période</th><th>Action</th></tr></thead>
                <tbody>${notations.length ? notations.map(r => ligne(r,"NOTATION")).join("") : '<tr><td colspan="6">Aucune règle de notation enregistrée.</td></tr>'}</tbody></table></div>
            </section>
            <section class="panel">
                <div class="panel-heading"><div><h2 class="panel-title">Règles de validation</h2><p class="panel-subtitle">Seuils par matière, UE ou semestre, compensation et notes éliminatoires.</p></div></div>
                <div class="table-wrap"><table class="data-table"><thead><tr><th>Niveau</th><th>Critère</th><th>Compensation</th><th>Application</th><th>Période</th><th>Action</th></tr></thead>
                <tbody>${validations.length ? validations.map(r => ligne(r,"VALIDATION")).join("") : '<tr><td colspan="6">Aucune règle de validation enregistrée.</td></tr>'}</tbody></table></div>
            </section>
            <div id="ruleEditorHost"></div>`;
    }

    function afficherEditeurRegle(type, record = null) {
        const host = document.getElementById("ruleEditorHost");
        if (!host) return;
        const programmeOptions = `<option value="">Règle générale (tous les programmes)</option>` +
            rulesProgramsCache.map(p => `<option value="${p.id}" ${String(record?.programmeId || "") === String(p.id) ? "selected" : ""}>${escapeHTML(p.label)}</option>`).join("");
        const common = `
            <label class="form-field">Programme concerné<select class="form-control" name="programmeId">${programmeOptions}</select></label>
            <label class="form-field">Date de début<input class="form-control" name="dateDebut" type="date" required value="${escapeHTML(record?.dateDebut || "")}"></label>
            <label class="form-field">Date de fin (facultative)<input class="form-control" name="dateFin" type="date" value="${escapeHTML(record?.dateFin || "")}"></label>`;
        const body = type === "NOTATION" ? `
            <label class="form-field">Composante<input class="form-control" name="composante" maxlength="50" required value="${escapeHTML(record?.composante || "")}" placeholder="Ex. Évaluation continue"></label>
            <label class="form-field">Type d'évaluation<select class="form-control" name="typeEvaluation" required>
                ${["INTERROGATION","DEVOIR","COMPOSITION","RATTRAPAGE"].map(v=>`<option ${record?.typeEvaluation===v?"selected":""}>${v}</option>`).join("")}
            </select></label>
            <label class="form-field">Pondération (%)<input class="form-control" name="ponderation" type="number" min="0" max="100" step="0.01" required value="${escapeHTML(record?.ponderation ?? "")}"></label>
            <label class="form-field">Ordre d'application<input class="form-control" name="ordre" type="number" min="1" step="1" required value="${escapeHTML(record?.ordre ?? 1)}"></label>
            <label class="form-field"><input name="obligatoire" type="checkbox" ${record?.obligatoire ? "checked" : ""}> Composante obligatoire</label>` : `
            <label class="form-field">Niveau d'application<select class="form-control" name="niveauApplication" required>
                ${["MATIERE","UE","SEMESTRE"].map(v=>`<option ${record?.niveauApplication===v?"selected":""}>${v}</option>`).join("")}
            </select></label>
            <label class="form-field">Moyenne minimale (/20)<input class="form-control" name="moyenneMinimale" type="number" min="0" max="20" step="0.01" required value="${escapeHTML(record?.moyenneMinimale ?? "10")}"></label>
            <label class="form-field"><input name="compensationAutorisee" type="checkbox" ${record?.compensationAutorisee ? "checked" : ""}> Compensation autorisée</label>
            <label class="form-field"><input name="noteEliminatoire" type="checkbox" ${record?.noteEliminatoire ? "checked" : ""}> Appliquer une note éliminatoire</label>
            <label class="form-field">Valeur de la note éliminatoire (/20)<input class="form-control" name="valeurNoteEliminatoire" type="number" min="0" max="20" step="0.01" value="${escapeHTML(record?.valeurNoteEliminatoire || "")}" ${record?.noteEliminatoire ? "required" : "disabled"}></label>`;
        host.innerHTML = `
            <div class="modal-backdrop" id="ruleEditorBackdrop">
                <section class="modal" role="dialog" aria-modal="true" aria-labelledby="ruleEditorTitle">
                    <header class="modal-header"><h2 id="ruleEditorTitle">${record ? "Modifier" : "Créer"} une règle ${type === "NOTATION" ? "de notation" : "de validation"}</h2>
                    <button type="button" class="modal-close" data-rule-close aria-label="Fermer">×</button></header>
                    <form id="ruleEditorForm" data-rule-kind="${type}" data-rule-id="${record?.id || ""}">
                        <div class="modal-body"><div class="form-grid">${body}${common}</div></div>
                        <p class="form-error" id="ruleEditorError" style="display:none"></p>
                        <footer class="modal-actions"><button type="button" class="button button-secondary" data-rule-close>Annuler</button><button type="submit" class="button button-primary">Enregistrer</button></footer>
                    </form>
                </section>
            </div>`;
        const checkbox = host.querySelector('[name="noteEliminatoire"]');
        if (checkbox) checkbox.addEventListener("change", () => {
            const input = host.querySelector('[name="valeurNoteEliminatoire"]');
            input.disabled = !checkbox.checked; input.required = checkbox.checked;
            if (!checkbox.checked) input.value = "";
        });
    }

    document.addEventListener("click", event => {
        const create = event.target.closest("[data-rule-new]");
        if (create) { afficherEditeurRegle(create.dataset.ruleNew); return; }
        const edit = event.target.closest("[data-rule-edit]");
        if (edit) {
            const record = rulesCache.find(r => r.type === edit.dataset.ruleType && String(r.id) === edit.dataset.ruleEdit);
            if (record) afficherEditeurRegle(record.type, record);
            return;
        }
        if (event.target.closest("[data-rule-close]") || event.target.id === "ruleEditorBackdrop") {
            const host = document.getElementById("ruleEditorHost"); if (host) host.innerHTML = "";
        }
    });

    document.addEventListener("submit", event => {
        const form = event.target.closest("#ruleEditorForm");
        if (!form) return;
        event.preventDefault();
        const values = new FormData(form);
        const type = form.dataset.ruleKind;
        const id = form.dataset.ruleId;
        const get = name => String(values.get(name) || "");
        const set = (name, value) => { const el = document.getElementById("adminDataForm:regle" + name); if (el) el.value = value; };
        document.getElementById("adminDataForm:regleAction").value = id ? "modifier" : "creer";
        document.getElementById("adminDataForm:regleType").value = type;
        set("Id", id); set("ProgrammeId", get("programmeId")); set("DateDebut", get("dateDebut")); set("DateFin", get("dateFin"));
        if (type === "NOTATION") {
            set("Composante", get("composante")); set("TypeEvaluation", get("typeEvaluation")); set("Ponderation", get("ponderation"));
            set("Obligatoire", values.has("obligatoire") ? "true" : "false"); set("Ordre", get("ordre"));
        } else {
            set("NiveauApplication", get("niveauApplication")); set("MoyenneMinimale", get("moyenneMinimale"));
            set("CompensationAutorisee", values.has("compensationAutorisee") ? "true" : "false");
            set("NoteEliminatoire", values.has("noteEliminatoire") ? "true" : "false"); set("ValeurNoteEliminatoire", get("valeurNoteEliminatoire"));
        }
        const button = document.getElementById("adminDataForm:gererRegle");
        if (button) button.click();
    });

    window.actualiserReglesApresAjax = function(data) {
        if (data.status !== "success") return;
        const result = document.getElementById("adminDataForm:regleOperationResult");
        if (!result) return;
        const message = result.value || "";
        if (message.startsWith("SUCCESS|")) {
            const host = document.getElementById("ruleEditorHost"); if (host) host.innerHTML = "";
            renderRulesPage(); toast(message.substring(8), "success"); result.value = "";
        } else if (message.startsWith("ERROR|")) {
            const error = document.getElementById("ruleEditorError");
            if (error) { error.textContent = message.substring(6); error.style.display = "block"; }
            else toast(message.substring(6), "error");
        }
    };




    /* =====================================================
       PARAMETRES DE L'ETABLISSEMENT CONNECTE
       ===================================================== */
    function lireEtablissement() {
        const champ = document.getElementById("adminDataForm:etablissementJson");
        if (!champ || !champ.value) return {};
        try { return JSON.parse(champ.value); } catch (e) { console.error(e); return {}; }
    }

    function renderEstablishmentSettings() {
        const e = lireEtablissement();
        const content = document.getElementById("pageContent");
        if (!content) return;
        content.innerHTML = `
            ${pageHeader("Paramètres de l'établissement", "Configuration", "Mettez à jour l'identité et les coordonnées de l'établissement associé à votre session.")}
            <section class="panel">
                <div class="panel-heading"><div><h2 class="panel-title">Informations générales</h2><p class="panel-subtitle">Ces informations sont partagées avec les espaces et les documents de l'établissement.</p></div>
                    <span class="status-badge">${escapeHTML(e.statut || "—")}</span>
                </div>
                <form id="establishmentSettingsForm">
                    <div class="form-grid">
                        <label class="form-field">Nom de l'établissement<input class="form-control" name="nom" maxlength="150" required value="${escapeHTML(e.nom || "")}"></label>
                        <label class="form-field">Sigle<input class="form-control" name="sigle" maxlength="30" value="${escapeHTML(e.sigle || "")}"></label>
                        <label class="form-field">Adresse e-mail<input class="form-control" name="email" type="email" maxlength="150" value="${escapeHTML(e.email || "")}"></label>
                        <label class="form-field">Téléphone<input class="form-control" name="telephone" maxlength="30" value="${escapeHTML(e.telephone || "")}"></label>
                        <label class="form-field" style="grid-column:1/-1">Adresse physique<textarea class="form-control" name="adresse" rows="3">${escapeHTML(e.adresse || "")}</textarea></label>
                    </div>
                    <p id="establishmentSettingsError" class="form-hint" style="display:none;color:#b42318;margin-top:12px"></p>
                    <div class="modal-actions" style="padding-left:0;padding-right:0;border-top:0;background:transparent">
                        <button type="submit" class="button button-primary">Enregistrer les modifications</button>
                    </div>
                </form>
            </section>
            <section class="panel" style="margin-top:18px">
                <div class="panel-heading"><div><h2 class="panel-title">Statut de l'établissement</h2><p class="panel-subtitle">Le statut est affiché en lecture seule afin d'éviter une désactivation accidentelle de tous les accès.</p></div></div>
                <p class="panel-subtitle">Statut actuel : <strong>${escapeHTML(e.statut || "Non renseigné")}</strong></p>
            </section>`;
    }

    document.addEventListener("submit", event => {
        const form = event.target.closest("#establishmentSettingsForm");
        if (!form) return;
        event.preventDefault();
        const values = new FormData(form);
        const mapping = { nom: "Nom", sigle: "Sigle", adresse: "Adresse", email: "Email", telephone: "Telephone" };
        Object.entries(mapping).forEach(([key, suffix]) => {
            const field = document.getElementById("adminDataForm:etablissement" + suffix);
            if (field) field.value = String(values.get(key) || "");
        });
        const button = document.getElementById("adminDataForm:enregistrerEtablissement");
        if (button) button.click();
    });

    window.actualiserEtablissementApresAjax = function(data) {
        if (data.status !== "success") return;
        const result = document.getElementById("adminDataForm:etablissementOperationResult");
        if (!result) return;
        const message = result.value || "";
        if (message.startsWith("SUCCESS|")) {
            renderEstablishmentSettings();
            toast(message.substring(8), "success");
            result.value = "";
        } else if (message.startsWith("ERROR|")) {
            const zone = document.getElementById("establishmentSettingsError");
            if (zone) { zone.textContent = message.substring(6); zone.style.display = "block"; }
            else toast(message.substring(6), "error");
        }
    };

    window.actualiserPlanificationApresAjax = function(dataAjax) {
        if (dataAjax.status !== "success") return;
        const result = document.getElementById("adminDataForm:planifOperationResult");
        if (!result) return;
        const message = result.value || "";
        if (message.startsWith("SUCCESS|")) {
            actualiserDonneesPlanification();
            closeModal();
            if (["assignments", "sessions", "evaluations", "bulletins"].includes(currentPage)) renderConfiguredPage(currentPage);
            toast(message.substring(8), "success"); result.value = "";
        } else if (message.startsWith("ERROR|")) {
            const zone = document.getElementById("planificationError");
            if (zone) { zone.textContent = message.substring(6); zone.style.display = "block"; }
            else toast(message.substring(6), "error");
        }
    };

})();