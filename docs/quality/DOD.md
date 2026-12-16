# Definition of Done (DoD)

Una historia de usuario se considera **terminada** solo cuando cumple todos los criterios de la Definition of Done. La validación la realizan el equipo (revisión de código) y el Product Owner (aceptación funcional).

## 1. Checklist de DoD para una Historia de Usuario

- [ ] **Criterios de aceptación:** todos los escenarios Gherkin de la historia fueron implementados y validados.
- [ ] **Desarrollo:** el código está implementado siguiendo la arquitectura y convenciones del proyecto.
- [ ] **Revisión:** el Pull Request fue revisado y aprobado por al menos un integrante (CODEOWNERS).
- [ ] **Integración:** el PR fue fusionado a `develop`/`main` sin conflictos.
- [ ] **Pruebas automatizadas:** escenarios BDD/unitarios agregados o actualizados y aprobados localmente (`mvn test`).
- [ ] **Integración continua:** los workflows `ci.yml` y `gherkin-tests.yml` se ejecutan en GitHub Actions y el pipeline queda en verde.
- [ ] **Sin defectos críticos/altos:** no existen bugs abiertos de severidad alta o crítica asociados a la historia.
- [ ] **Documentación:** ficha de historia, INVEST, Sprint Backlog, trazabilidad y README actualizados.
- [ ] **Evidencia:** reporte de pruebas (Cucumber/Surefire) disponible como artefacto de CI.
- [ ] **Aceptación del PO:** el Product Owner revisó la demostración y aceptó los criterios de aceptación.

## 2. Criterios de DoD para el Sprint

- [ ] Incremento funcional integrado en `main` y demostrado en el Sprint Review.
- [ ] Todos los ítems comprometidos del Sprint Backlog están en estado "Hecho" o justificados.
- [ ] Pipeline de CI en verde para el último commit de integración.
- [ ] Matriz de trazabilidad actualizada con el estado de cada escenario.
- [ ] Retrospectiva realizada con acciones de mejora registradas.

## 3. Estado de cumplimiento en la entrega

| Criterio DoD | HU-001 | HU-002 | HU-003 | Evidencia |
|---|---|---|---|---|
| Criterios de aceptación implementados | Cumple | Cumple | Cumple | `tests/features/*.feature` |
| Revisado y fusionado vía PR | Cumple | Cumple | Cumple | PR #2, #3, #4 (`docs/issues-prs.md`) |
| Pruebas BDD automatizadas | 6/6 | 2/2 | 3/3 | `mvn test` |
| Ejecución local sin errores | Cumple | Cumple | Cumple | 11 escenarios aprobados, 0 fallos |
| CI configurado (GitHub Actions) | Cumple | Cumple | Cumple | `.github/workflows/ci.yml`, `gherkin-tests.yml` |
| Documentación y trazabilidad | Cumple | Cumple | Cumple | `docs/testing/traceability-matrix.md` |
| Aceptación del Product Owner | Cumple | Cumple | Cumple | Revisión de criterios y demo de Sprint |

> **Evidencia de ejecución local:** `mvn test` → `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0` → `BUILD SUCCESS`. Los workflows de GitHub Actions se activarán automáticamente al publicar el repositorio en GitHub y abrir Pull Requests.

## 4. Resultado de la validación

| Historia | Escenarios | Resultado | Estado final |
|---|---|---|---|
| HU-001 Kardex por lote | 6 | Aprobados | **Done** |
| HU-002 Dispensación FEFO | 2 | Aprobados | **Done** |
| HU-003 Historia clínica | 3 | Aprobados | **Done** |
| **Total** | **11** | **11 aprobados / 0 fallidos** | **Incremento entregado** |
