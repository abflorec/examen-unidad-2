# Matriz de riesgos — DBUN-Salud

## 1. Escala

- **Probabilidad:** Baja (1), Media (2), Alta (3).
- **Impacto:** Bajo (1), Medio (2), Alto (3).
- **Severidad:** Probabilidad × Impacto (crítico ≥ 6, moderado 3–5, bajo ≤ 2).

## 2. Registro de riesgos

| ID | Riesgo | Prob. | Impacto | Severidad | Estrategia | Respuesta / evidencia |
|---|---|---:|---:|---|---|---|
| R-01 | Cambio o ambigüedad del alcance del proyecto | 2 | 3 | 6 | Mitigar | Alcance fijado en HU-001 a HU-003; acta de cierre y backlog versionado. |
| R-02 | Dependencia entre derivación y admisión | 2 | 2 | 4 | Mitigar | `DerivacionService` valida admisión activa y el antecedente BDD prepara el paciente. |
| R-03 | Señales de vencimiento imprecisas por fechas del sistema | 2 | 3 | 6 | Mitigar | Fecha de referencia inyectada (2026-06-15) y pruebas deterministas. |
| R-04 | Errores en descuento de stock por lotes | 2 | 3 | 6 | Mitigar | Salida FEFO cubierta por CP-15 y validación de stock insuficiente. |
| R-05 | Sugerencia de reabastecimiento incompleta | 2 | 3 | 6 | Corregir | Defecto #10 detectado y corregido; CP-11 valida el caso. |
| R-06 | Integrantes sin cuenta real de GitHub para CODEOWNERS | 3 | 1 | 3 | Aceptar | CODEOWNERS usa `@abflorec`; roles del equipo documentados en README. |
| R-07 | Retraso en revisión de PR o checks de CI | 1 | 2 | 2 | Mitigar | PR pequeños por historia y verificación local con `mvn clean test`. |
| R-08 | Pérdida de archivos por trabajo concurrente en el equipo | 2 | 3 | 6 | Mitigar | Commits incrementales por rama, PR y respaldo en repositorio remoto. |

## 3. Mapa de calor

| Probabilidad / Impacto | Bajo (1) | Medio (2) | Alto (3) |
|---|---|---|---|
| Alta (3) |  |  | R-06 |
| Media (2) |  | R-02 | R-01, R-03, R-04, R-05, R-08 |
| Baja (1) |  | R-07 |  |

## 4. Seguimiento

Los riesgos se revisaron al cierre de cada sprint. R-05 se materializó y se gestionó como defecto (#10); el resto se mantuvo controlado con las acciones indicadas.
