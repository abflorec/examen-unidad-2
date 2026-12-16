# DBUN-Salud — Sistema Integral de Salud y Kardex para Farmacia

Repositorio oficial del examen de la Unidad II: **Sistema Integral de DBUN-Salud y Kardex para Farmacia**, orientado a la gestión de admisión, derivación a especialistas y control de existencias con señales de vencimiento.

- Repositorio público: https://github.com/abflorec/examen-unidad-2
- Integrante responsable: Alexander Bernabe Flores Cutipa (@abflorec)
- Lenguaje: Java 17
- Pruebas: BDD con Cucumber 7.20.1 y JUnit Platform 1.11.3
- Estado de pruebas: **15 escenarios ejecutados, 15 aprobados, 0 fallidos**

## Alcance funcional

| Historia | Proceso | Valor entregado | Escenarios |
|---|---|---|---|
| HU-001 | Admisión al servicio médico | Registra a estudiantes, docentes y administrativos con validación de DNI, código universitario y atención única activa. | 5 |
| HU-002 | Derivación a especialistas | Deriva pacientes admitidos a otra especialidad con prioridad y motivo clínico. | 5 |
| HU-003 | Kardex con señales de vencimiento | Clasifica lotes próximos a vencer (CRÍTICO, ALTO, MEDIO), aplica salidas FEFO y sugiere reabastecimiento. | 5 |

## Reglas de negocio principales

- **Admisión:** DNI de 8 dígitos, código universitario y tipo de miembro obligatorios; no se permite una segunda admisión activa para el mismo DNI.
- **Derivación:** solo para pacientes admitidos, hacia una especialidad distinta a la de origen, con motivo obligatorio y prioridad NORMAL o URGENTE.
- **Kardex:** las señales consideran lotes con stock y vencimiento dentro de la ventana consultada; CRÍTICO ≤ 15 días, ALTO ≤ 30 días y MEDIO ≤ 60 días. Las salidas consumen primero el lote más próximo a vencer (FEFO).

## Estructura del proyecto

```text
sistema-proyecto-final/
├── .github/                       Plantillas de issues, PR, CODEOWNERS y workflows CI
├── docs/                          Gestión, requisitos, backlog, sprints y pruebas
├── src/main/java/com/dbunsalud/
│   ├── domain/                    Entidades y enumeraciones del negocio
│   └── service/                   Servicios de admisión, derivación y kardex
├── tests/
│   ├── features/                  admision.feature, derivacion.feature, kardex-vencimiento.feature
│   └── java/com/dbunsalud/        Runner de Cucumber y step definitions
├── pom.xml
└── README.md
```

## Ejecución de pruebas

Requisitos: JDK 17 y Maven 3.9 o superior.

```bash
mvn clean test
```

Resultado esperado:

```text
Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Equipo y roles

| Rol | Integrante | Usuario GitHub |
|---|---|---|
| Líder de proyecto / Desarrollo | Alexander Bernabe Flores Cutipa | @abflorec |
| Scrum Master / Análisis | Integrante 2 | @equipo-sm |
| Desarrollo Backend | Integrante 3 | @equipo-backend |
| QA / Pruebas | Integrante 4 | @equipo-qa |

## Documentación

- [Requisitos y actores](docs/requirements/actors.md)
- [Épicas](docs/requirements/epics.md)
- [Product Backlog](docs/product-backlog/backlog.md)
- [Historias de usuario](docs/user-stories/HU-001.md)
- [Sprint 1](docs/sprint-planning/sprint-01.md) y [Sprint 2](docs/sprint-planning/sprint-02.md)
- [Plan de pruebas](docs/testing/test-plan.md) y [matriz de trazabilidad](docs/testing/traceability-matrix.md)
- [Issues y Pull Requests](docs/issues-prs.md)
- [Costos](docs/management/costos.md) y [riesgos](docs/management/riesgos.md)

## Historial de integración

Los PR #11 a #15 documentan la construcción incremental: estructura base, HU-001, HU-002, HU-003 y cierre documental. Los issues #1 a #10 registran historias, tareas y el defecto corregido durante el Sprint 2.
