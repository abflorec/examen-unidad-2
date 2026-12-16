# Definition of Ready (DoR) — DBUN-Salud

Una historia está lista para ingresar a un sprint cuando cumple todos los puntos:

- [x] Tiene rol, funcionalidad y beneficio redactados en formato de historia de usuario.
- [x] Está asociada a una épica y priorizada en el Product Backlog.
- [x] Tiene criterios de aceptación en Gherkin, verificables y sin ambigüedad.
- [x] Cumple INVEST y cuenta con estimación en Story Points.
- [x] Las reglas de negocio y validaciones están identificadas.
- [x] Las dependencias están resueltas o explicitadas (por ejemplo, HU-002 requiere HU-001).
- [x] Existe claridad sobre cómo se probará (Cucumber + Maven).

## Evidencia por historia

| Historia | DoR | Observación |
|---|---|---|
| HU-001 | Cumple | 5 escenarios definidos desde el inicio; sin dependencias externas. |
| HU-002 | Cumple | Antecedente BDD reutiliza la admisión de HU-001. |
| HU-003 | Cumple | Fecha de referencia fija 2026-06-15 para alertas deterministas. |
