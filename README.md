# FarmaSalud - Sistema Integral de Salud y Kardex para Farmacia

**Repositorio oficial:** https://github.com/abflorec/examen-unidad-2

Repositorio académico del proyecto final para la asignatura de Ingeniería de Software. El sistema integra la **gestión de inventario y kardex de medicamentos por lote**, la **dispensación de recetas médicas con descuento FEFO** y el **registro de la historia clínica del paciente** en una farmacia.

## 1. Descripción del proyecto

**Problema:** las farmacias pequeñas y medianas suelen controlar su inventario en hojas de cálculo o cuadernos, lo que dificulta conocer el stock real por lote y fecha de vencimiento, provoca pérdidas por medicamentos vencidos, quiebres de stock y errores al dispensar recetas.

**Solución:** FarmaSalud centraliza el kardex por lote, descuenta automáticamente el stock al dispensar una receta aplicando la regla **FEFO** (First Expired, First Out) y registra la atención clínica del paciente con validación de signos vitales. El proyecto se desarrolla con enfoque ágil **Scrum**, prácticas **BDD** (Behavior-Driven Development) con Gherkin/Cucumber e integración continua con **GitHub Actions**.

**Alcance de la entrega (3 requerimientos más relevantes):**

| Código | Historia de usuario | Épica | Sprint |
|---|---|---|---|
| HU-001 | Registrar entradas y salidas de kardex por lote con alertas de vencimiento y stock mínimo | EP-01 | Sprint 1 |
| HU-002 | Dispensar recetas médicas descontando stock FEFO y rechazar recetas sin stock | EP-02 | Sprint 2 |
| HU-003 | Registrar la atención del paciente en la historia clínica con validación de signos vitales | EP-03 | Sprint 2 |

## 2. Equipo y roles (4 integrantes)

> **Nota:** la cuenta verificada del Product Owner es `@abflorec`. Los otros tres usuarios (`@equipo-sm`, `@equipo-backend` y `@equipo-qa`) son marcadores de rol que deben reemplazarse por las cuentas reales de GitHub del equipo cuando se incorporen como colaboradores.

| # | Integrante | Usuario GitHub | Rol Scrum | Responsabilidades | Permisos en el repositorio |
|---|---|---|---|---|---|
| 1 | Alexander Bernabe Flores Cutipa | `@abflorec` | Product Owner | Gestionar el Product Backlog, priorizar historias, validar criterios de aceptación, aprobar cambios de alcance. | Admin (aprobador de `docs/` y `README.md`) |
| 2 | Integrante 2 | `@equipo-sm` (por confirmar) | Scrum Master / DevOps | Facilitar ceremonias, mantener tablero, configurar GitHub Actions, plantillas de issues/PR y ramas. | Maintain / Admin |
| 3 | Integrante 3 | `@equipo-backend` (por confirmar) | Backend Developer | Implementar el dominio y servicios (`src/main/java`), escribir pruebas BDD y revisar código. | Write (aprobador de `src/`) |
| 4 | Integrante 4 | `@equipo-qa` (por confirmar) | QA Engineer / Frontend | Diseñar escenarios Gherkin, ejecutar pruebas, validar DoD y documentar evidencia. | Write (aprobador de `tests/`) |

La asignación de propietarios por carpeta se encuentra en `.github/CODEOWNERS`.

## 3. Tecnologías utilizadas

- **Java 17** (núcleo de dominio y servicios)
- **Apache Maven 3.9** (gestión de dependencias y build)
- **Cucumber 7 + JUnit Platform Suite** (pruebas BDD en español Gherkin)
- **JUnit 5** (aserciones y soporte de pruebas)
- **GitHub Actions** (integración continua)
- **Scrum + INVEST + BDD + DoR/DoD** (gestión y calidad)

## 4. Estructura del repositorio

```text
sistema-proyecto-final/
│
├── .github/
│   ├── ISSUE_TEMPLATE/
│   │   ├── user-story.yml
│   │   ├── task.yml
│   │   └── bug-report.yml
│   ├── workflows/
│   │   ├── ci.yml
│   │   └── gherkin-tests.yml
│   ├── CODEOWNERS
│   └── pull_request_template.md
│
├── docs/
│   ├── requirements/
│   │   ├── actors.md
│   │   └── epics.md
│   ├── user-stories/
│   │   ├── HU-001.md
│   │   ├── HU-002.md
│   │   └── HU-003.md
│   ├── product-backlog/
│   │   └── backlog.md
│   ├── sprint-planning/
│   │   ├── sprint-01.md
│   │   └── sprint-02.md
│   ├── testing/
│   │   ├── test-plan.md
│   │   └── traceability-matrix.md
│   ├── quality/
│   │   ├── INVEST.md
│   │   ├── DOR.md
│   │   └── DOD.md
│   ├── management/
│   │   ├── costos.md
│   │   └── riesgos.md
│   └── issues-prs.md
│
├── tests/
│   ├── features/
│   │   ├── kardex.feature
│   │   ├── dispensacion.feature
│   │   └── historia-clinica.feature
│   └── java/
│       └── com/farmasalud/
│           ├── RunCucumberTest.java
│           └── steps/
│               ├── KardexSteps.java
│               ├── DispensacionSteps.java
│               └── HistoriaClinicaSteps.java
│
├── src/
│   └── main/java/com/farmasalud/
│       ├── domain/
│       │   ├── Lote.java
│       │   ├── MovimientoKardex.java
│       │   ├── ItemReceta.java
│       │   ├── Receta.java
│       │   └── AtencionClinica.java
│       └── service/
│           ├── KardexService.java
│           ├── DispensacionService.java
│           ├── HistoriaClinicaService.java
│           ├── StockInsuficienteException.java
│           └── ValidacionClinicaException.java
│
├── pom.xml
└── README.md
```

## 5. Trazabilidad resumida

| HU | INVEST | BDD / Gherkin | Sprint / Backlog | Issue | PR | Prueba | CI | DoD |
|---|---|---|---|---|---|---|---|---|
| HU-001 | `docs/quality/INVEST.md` | `tests/features/kardex.feature` (6 escenarios) | `sprint-01.md` | #1, #3, #4 | #2 | `KardexSteps.java` | `ci.yml` / `gherkin-tests.yml` | Cumplido |
| HU-002 | `docs/quality/INVEST.md` | `tests/features/dispensacion.feature` (2 escenarios) | `sprint-02.md` | #5, #6, #10 | #3 | `DispensacionSteps.java` | `ci.yml` / `gherkin-tests.yml` | Cumplido |
| HU-003 | `docs/quality/INVEST.md` | `tests/features/historia-clinica.feature` (3 escenarios) | `sprint-02.md` | #7, #8 | #4 | `HistoriaClinicaSteps.java` | `ci.yml` / `gherkin-tests.yml` | Cumplido |

Matriz completa: [`docs/testing/traceability-matrix.md`](docs/testing/traceability-matrix.md)

## 6. Ejecución de pruebas

Requisitos: JDK 17 y Maven 3.9+.

```bash
mvn test
```

Resultado esperado: **11 escenarios Gherkin aprobados** (6 de kardex, 2 de dispensación y 3 de historia clínica).

Reportes generados:

- `target/cucumber-report.html`
- `target/cucumber.json`
- `target/surefire-reports/`

## 7. Integración continua (GitHub Actions)

- **`ci.yml`**: se ejecuta en cada `push` y `pull_request` hacia `main`/`develop`; configura JDK 17, ejecuta `mvn -B clean verify` y publica los reportes de pruebas como artefactos.
- **`gherkin-tests.yml`**: se ejecuta cuando cambian los escenarios, step definitions, código fuente o `pom.xml`; ejecuta `mvn -B test` y publica el reporte HTML/JSON de Cucumber.

La rama `main` debe protegerse exigiendo que ambos workflows estén en verde y al menos una revisión aprobada antes del merge.

## 8. Gestión del proyecto

- [Product Backlog](docs/product-backlog/backlog.md)
- [Historias de usuario](docs/user-stories/HU-001.md)
- [Criterios INVEST](docs/quality/INVEST.md)
- [Definition of Ready](docs/quality/DOR.md)
- [Definition of Done](docs/quality/DOD.md)
- [Sprint 1](docs/sprint-planning/sprint-01.md) / [Sprint 2](docs/sprint-planning/sprint-02.md)
- [Plan de pruebas](docs/testing/test-plan.md)
- [Matriz de trazabilidad](docs/testing/traceability-matrix.md)
- [Registro de Issues y Pull Requests](docs/issues-prs.md)
- [Costeo del proyecto por hitos](docs/management/costos.md)
- [Matriz de riesgos](docs/management/riesgos.md)

---

Proyecto académico - Ingeniería en Informática y Sistemas - 2026.
