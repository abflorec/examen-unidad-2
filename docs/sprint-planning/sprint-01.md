# Sprint 1 — Base del proyecto y admisión al servicio médico

| Campo | Valor |
|---|---|
| Duración | 1 semana |
| Capacidad | 4 integrantes × 12 h = 48 h |
| Objetivo | Dejar el repositorio operativo con CI y entregar HU-001 (admisión). |
| Historias | HU-001 (8 SP) |
| Estado | Completado |

## Sprint Backlog

| Código | Tarea | Responsable | Horas | Issue |
|---|---|---|---:|---|
| SB-101 | Configurar Maven, Cucumber, estructura de carpetas y CI | Desarrollo | 4 | #2 |
| SB-102 | Modelar PacienteUniversitario, Admision y TipoMiembro | Desarrollo | 8 | #3 |
| SB-103 | Implementar AdmisionService y validaciones | Desarrollo | 10 | #3 |
| SB-104 | Redactar `admision.feature` y step definitions | QA / Desarrollo | 8 | #4 |
| SB-105 | Ejecutar pruebas, corregir y verificar 5 escenarios | QA | 8 | #4 |
| SB-106 | Revisión de pares, PR y cumplimiento de DoD | Scrum Master | 4 | #1 |
| SB-107 | Documentar HU-001, INVEST y trazabilidad inicial | Análisis | 6 | #1 |
| **Total** |  |  | **48** |  |

## Resultado

- HU-001 entregada en el PR #12.
- 5 escenarios de admisión aprobados.
- Flujo de admisión disponible para ser reutilizado por la derivación en el Sprint 2.

## Riesgos materializados

- La dependencia de admisión para la derivación quedó resuelta con el antecedente BDD reutilizable del Sprint 2.
