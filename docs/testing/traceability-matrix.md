# Matriz de trazabilidad — DBUN-Salud

| CA | Historia | Regla de negocio | Escenario / Feature | Step definition | Implementación | Issue | PR | Resultado |
|---|---|---|---|---|---|---|---|---|
| CA-01 | HU-001 | Estudiante con datos válidos | Admitir estudiante / `admision.feature` | `AdmisionSteps` | `AdmisionService.registrarAdmision` | #1, #3, #4 | #12 | Aprobado |
| CA-02 | HU-001 | Docente con datos válidos | Admitir docente / `admision.feature` | `AdmisionSteps` | `AdmisionService.registrarAdmision`, `TipoMiembro.DOCENTE` | #1, #3, #4 | #12 | Aprobado |
| CA-03 | HU-001 | Código universitario obligatorio | Sin código universitario / `admision.feature` | `AdmisionSteps` | Validación en `AdmisionService` | #1, #3, #4 | #12 | Aprobado |
| CA-04 | HU-001 | DNI de 8 dígitos | DNI inválido / `admision.feature` | `AdmisionSteps` | Validación regex en `AdmisionService` | #1, #3, #4 | #12 | Aprobado |
| CA-05 | HU-001 | Una admisión activa por DNI | Segunda admisión activa / `admision.feature` | `AdmisionSteps` | Mapa `admisionesActivas` | #1, #3, #4 | #12 | Aprobado |
| CA-06 | HU-002 | Derivación a especialidad distinta | Especialidad diferente / `derivacion.feature` | `DerivacionSteps` | `DerivacionService.registrarDerivacion` | #5, #6 | #13 | Aprobado |
| CA-07 | HU-002 | Prioridad normal permitida | Prioridad normal / `derivacion.feature` | `DerivacionSteps` | `PrioridadDerivacion.NORMAL` | #5, #6 | #13 | Aprobado |
| CA-08 | HU-002 | Paciente debe estar admitido | Paciente no admitido / `derivacion.feature` | `DerivacionSteps` | `AdmisionService.estaAdmitido` | #5, #6 | #13 | Aprobado |
| CA-09 | HU-002 | Destino distinto de origen | Misma especialidad / `derivacion.feature` | `DerivacionSteps` | Validación en `DerivacionService` | #5, #6 | #13 | Aprobado |
| CA-10 | HU-002 | Motivo obligatorio | Sin motivo / `derivacion.feature` | `DerivacionSteps` | Validación en `DerivacionService` | #5, #6 | #13 | Aprobado |
| CA-11 | HU-003 | Señal crítica y reabastecimiento | Lote próximo a vencer / `kardex-vencimiento.feature` | `KardexSteps` | `senalesVencimiento`, `sugerenciasReabastecimiento` | #7, #8, #10 | #14 | Aprobado |
| CA-12 | HU-003 | Niveles por días restantes | Clasificación por nivel / `kardex-vencimiento.feature` | `KardexSteps` | `KardexService.nivelAlerta` | #7, #8 | #14 | Aprobado |
| CA-13 | HU-003 | Ventana de consulta | Vencimiento lejano / `kardex-vencimiento.feature` | `KardexSteps` | `Lote.venceEn` | #7, #8 | #14 | Aprobado |
| CA-14 | HU-003 | Stock bajo mínimo | Stock bajo mínimo / `kardex-vencimiento.feature` | `KardexSteps` | `configurarStockMinimo`, `registrarSalida` | #7, #8 | #14 | Aprobado |
| CA-15 | HU-003 | Salida FEFO | Salida FEFO / `kardex-vencimiento.feature` | `KardexSteps` | `lotesDisponibles`, `registrarSalida` | #7, #8 | #14 | Aprobado |

## Cobertura

- HU-001: 5/5 criterios aprobados (Sprint 1, PR #12).
- HU-002: 5/5 criterios aprobados (Sprint 2, PR #13).
- HU-003: 5/5 criterios aprobados (Sprint 2, PR #14).
- Total: **15/15**.
