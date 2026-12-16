# Issues y Pull Requests — DBUN-Salud

Repositorio: https://github.com/abflorec/examen-unidad-2

## Issues

| Issue | Tipo | Título | Sprint | Estado |
|---|---|---|---|---|
| [#1](https://github.com/abflorec/examen-unidad-2/issues/1) | user-story | HU-001 Admisión al servicio médico de DBUN-Salud | Sprint 1 | Cerrado |
| [#2](https://github.com/abflorec/examen-unidad-2/issues/2) | task | Configurar estructura Maven/Cucumber, CI y plantillas del repositorio | Sprint 1 | Cerrado |
| [#3](https://github.com/abflorec/examen-unidad-2/issues/3) | task | Implementar dominio y AdmisionService con validaciones | Sprint 1 | Cerrado |
| [#4](https://github.com/abflorec/examen-unidad-2/issues/4) | task | Implementar feature, steps y pruebas BDD de admisión | Sprint 1 | Cerrado |
| [#5](https://github.com/abflorec/examen-unidad-2/issues/5) | user-story | HU-002 Derivación de pacientes a especialistas | Sprint 2 | Cerrado |
| [#6](https://github.com/abflorec/examen-unidad-2/issues/6) | task | Implementar dominio, DerivacionService y pruebas BDD de derivación | Sprint 2 | Cerrado |
| [#7](https://github.com/abflorec/examen-unidad-2/issues/7) | user-story | HU-003 Kardex con señales de vencimiento para reabastecimiento | Sprint 2 | Cerrado |
| [#8](https://github.com/abflorec/examen-unidad-2/issues/8) | task | Implementar dominio y KardexService: lotes, señales, FEFO y reabastecimiento | Sprint 2 | Cerrado |
| [#9](https://github.com/abflorec/examen-unidad-2/issues/9) | task | Actualizar documentación de gestión, matriz de trazabilidad y Word final | Sprint 2 | Cerrado |
| [#10](https://github.com/abflorec/examen-unidad-2/issues/10) | bug | Reabastecimiento no sugerido para lote próximo a vencer | Sprint 2 | Cerrado |

> GitHub comparte la numeración entre issues y pull requests. Por eso los issues ocupan #1–#10 y los PR ocupan #11–#15.

## Pull Requests

| PR | Título | Contenido | Estado |
|---|---|---|---|
| [#11](https://github.com/abflorec/examen-unidad-2/pull/11) | chore: estructura inicial del repositorio, plantillas y CI | README, plantillas, CODEOWNERS, workflows y documentación base | Fusionado |
| [#12](https://github.com/abflorec/examen-unidad-2/pull/12) | feat(HU-001): admisión al servicio médico de DBUN-Salud | Dominio, servicio, feature y steps de admisión (5 escenarios) | Fusionado |
| [#13](https://github.com/abflorec/examen-unidad-2/pull/13) | feat(HU-002): derivación de pacientes a especialistas | Dominio, servicio, feature y steps de derivación (5 escenarios) | Fusionado |
| [#14](https://github.com/abflorec/examen-unidad-2/pull/14) | feat(HU-003): kardex con señales de vencimiento y reabastecimiento | Dominio, KardexService, feature y steps (5 escenarios) | Fusionado |
| [#15](https://github.com/abflorec/examen-unidad-2/pull/15) | docs: cierre de documentación, costos, riesgos y trazabilidad | Documentación de gestión, pruebas, actas y enlace al Word | Fusionado |

## Flujo de trabajo aplicado

1. Cada historia se registró como issue con criterios Gherkin.
2. Las tareas técnicas se vincularon al issue de su historia.
3. El desarrollo se realizó en ramas `feature/HU-00x-*`.
4. Cada rama se integró mediante Pull Request con revisión y checks de CI.
5. Los PR se fusionaron en `main` manteniendo historial incremental.
6. El cierre se documentó en el PR #15.
