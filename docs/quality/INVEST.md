# Evaluación INVEST — DBUN-Salud

## HU-001 — Admisión al servicio médico (8 SP)

| Criterio | Evaluación |
|---|---|
| Independiente | Alta: solo depende del modelo de paciente universitario. |
| Negociable | Los datos de contacto y la vinculación con historia clínica pueden añadirse después. |
| Valiosa | Habilita el acceso ordenado de la comunidad universitaria al servicio médico. |
| Estimable | Reglas claras de validación, 5 escenarios y alcance acotado. |
| Small | Cabe en un sprint con tareas de dominio, servicio, BDD y revisión. |
| Testeable | Criterios Gherkin verificables mediante Cucumber. |

## HU-002 — Derivación a especialistas (5 SP)

| Criterio | Evaluación |
|---|---|
| Independiente | Depende de una admisión activa, expuesta por HU-001; puede probarse con el antecedente BDD. |
| Negociable | Las reglas de aceptación de la derivación por el especialista destino quedan para otra historia. |
| Valiosa | Asegura continuidad y oportunidad en la atención especializada. |
| Estimable | Reglas y enumeraciones definidas; 5 escenarios. |
| Small | Menor complejidad que HU-003; estimada en 5 SP. |
| Testeable | Escenarios de derivación válida y rechazos cubiertos en `derivacion.feature`. |

## HU-003 — Kardex con señales de vencimiento (8 SP)

| Criterio | Evaluación |
|---|---|
| Independiente | Puede desarrollarse sin acoplarse a admisión ni derivación. |
| Negociable | Los umbrales de alerta y días de consulta son parámetros configurables. |
| Valiosa | Reduce pérdidas por vencimiento y desabastecimiento en farmacia. |
| Estimable | Reglas FEFO, niveles y sugerencias están delimitadas en 5 escenarios. |
| Small | Es la historia de mayor esfuerzo del sprint, pero cabe con seguimiento diario. |
| Testeable | Señales, niveles, stock mínimo y FEFO se verifican con Cucumber. |

## Resultado

Las tres historias cumplen INVEST, tienen prioridad alta y suman 21 Story Points entregados en dos sprints.
