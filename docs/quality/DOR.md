# Definition of Ready (DoR)

Una historia de usuario está **lista para entrar a un Sprint** cuando cumple todos los criterios siguientes. El Product Owner y el equipo Scrum revisan esta lista durante la refinación del backlog.

## 1. Checklist general

- [ ] La historia tiene código único, título descriptivo, épica y rol identificado.
- [ ] Está redactada en formato: *Como \<rol\>, quiero \<funcionalidad\> para \<beneficio\>*.
- [ ] El valor de negocio y el beneficio para el usuario son claros.
- [ ] Los criterios de aceptación están escritos en Gherkin (`Dado / Cuando / Entonces`) y son verificables.
- [ ] Las reglas de negocio y validaciones están documentadas.
- [ ] La historia fue evaluada con los criterios INVEST.
- [ ] El equipo la estimó en Story Points (Planning Poker).
- [ ] Se identificaron dependencias, riesgos y datos de prueba necesarios.
- [ ] El equipo cuenta con el ambiente, las herramientas y el acceso al repositorio.
- [ ] La historia fue aceptada por el Product Owner para el Sprint.

## 2. Verificación de las historias seleccionadas

| Criterio DoR | HU-001 | HU-002 | HU-003 |
|---|---|---|---|
| Código, título, épica y rol definidos | Sí | Sí | Sí |
| Formato de historia de usuario | Sí | Sí | Sí |
| Valor de negocio claro | Sí | Sí | Sí |
| Criterios de aceptación en Gherkin | 6 escenarios | 2 escenarios | 3 escenarios |
| Reglas de negocio documentadas | Sí | Sí | Sí |
| Evaluación INVEST | Cumple | Cumple | Cumple |
| Estimación en Story Points | 8 SP | 5 SP | 5 SP |
| Dependencias identificadas | Ninguna crítica | Requiere `KardexService` (HU-001) | Ninguna |
| Datos de prueba definidos | Lotes, vencimientos, stock mínimo | Recetas, DNI, medicamentos | DNI, signos vitales, diagnóstico |
| Aceptada por el Product Owner | Sí | Sí | Sí |

## 3. Evidencia documental

- Fichas: `docs/user-stories/HU-001.md`, `HU-002.md`, `HU-003.md`.
- Backlog priorizado: `docs/product-backlog/backlog.md`.
- Evaluación INVEST: `docs/quality/INVEST.md`.
- Escenarios Gherkin: `tests/features/*.feature`.
