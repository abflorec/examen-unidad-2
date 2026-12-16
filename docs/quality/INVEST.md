# Aplicación de los criterios INVEST a las Historias de Usuario

El acrónimo **INVEST** (Bill Wake) define seis características de una buena historia de usuario: **I**ndependiente, **N**egociable, **V**aliosa, **E**stimable, **S**mall (pequeña) y **T**esteable. A continuación se evalúan las tres historias seleccionadas.

## 1. Resumen comparativo

| Criterio | HU-001 Kardex | HU-002 Dispensación | HU-003 Historia clínica |
|---|---|---|---|
| **I - Independiente** | Cumple | Cumple | Cumple |
| **N - Negociable** | Cumple | Cumple | Cumple |
| **V - Valiosa** | Cumple | Cumple | Cumple |
| **E - Estimable** | Cumple (8 SP) | Cumple (5 SP) | Cumple (5 SP) |
| **S - Small** | Cumple (Sprint 1) | Cumple (Sprint 2) | Cumple (Sprint 2) |
| **T - Testeable** | Cumple (6 escenarios) | Cumple (2 escenarios) | Cumple (3 escenarios) |

## 2. HU-001 - Kardex por lote con alertas

| Criterio | Evaluación | Evidencia / justificación |
|---|---|---|
| **Independiente** | Cumple | El módulo de kardex es autónomo: puede registrarse, consultarse y probarse sin depender de recetas ni de historia clínica. |
| **Negociable** | Cumple | La ventana de alerta (días), el stock mínimo por medicamento y los motivos de movimiento son parámetros acordados con el PO, no una especificación rígida. |
| **Valiosa** | Cumple | Ataca el problema central del negocio: pérdida de medicamentos vencidos y desconocimiento del stock real por lote. |
| **Estimable** | Cumple | El equipo estimó 8 SP usando Planning Poker; las reglas FEFO y de saldo son claras. |
| **Small** | Cumple | Se completó en el Sprint 1 junto con las tareas de estructura del repositorio y CI, dentro de la capacidad de 60 horas. |
| **Testeable** | Cumple | Seis escenarios Gherkin verifican entrada, FEFO, distribución entre lotes, rechazo por stock insuficiente y alertas. Los asserts comparan saldos y movimientos exactos. |

## 3. HU-002 - Dispensación de recetas FEFO

| Criterio | Evaluación | Evidencia / justificación |
|---|---|---|
| **Independiente** | Cumple | Consume el contrato público de `KardexService`, pero su comportamiento (estado de receta, validación previa, atomicidad) puede probarse por separado con un kardex en memoria. |
| **Negociable** | Cumple | Los estados de la receta, el texto del mensaje de error y la regla "todo o nada" fueron acordados con el PO. |
| **Valiosa** | Cumple | Garantiza que no se entreguen medicamentos sin stock, que no se descuente inventario en vano y que toda dispensación quede trazada en el kardex. |
| **Estimable** | Cumple | Se estimó en 5 SP porque reutiliza la lógica FEFO de HU-001 y solo agrega reglas de receta y validación previa. |
| **Small** | Cumple | Se completó en el Sprint 2 junto con HU-003 y tareas de documentación/CI. |
| **Testeable** | Cumple | Dos escenarios Gherkin: dispensación exitosa (estado, stocks, salida) y rechazo sin descuento parcial (estado, stocks, sin salidas). |

## 4. HU-003 - Registro de historia clínica

| Criterio | Evaluación | Evidencia / justificación |
|---|---|---|
| **Independiente** | Cumple | `HistoriaClinicaService` no depende de otros servicios; puede probarse de forma aislada. |
| **Negociable** | Cumple | Los rangos de signos vitales y los campos obligatorios son reglas de negocio ajustables sin cambiar la interfaz principal. |
| **Valiosa** | Cumple | Asegura que la historia clínica contenga datos clínicos válidos y que las atenciones inválidas no contaminen el historial. |
| **Estimable** | Cumple | El equipo asignó 5 SP; las validaciones son explícitas y acotadas. |
| **Small** | Cumple | Se completó dentro del Sprint 2 con una carga estimada de 33 horas para el equipo. |
| **Testeable** | Cumple | Tres escenarios Gherkin verifican registro exitoso, rechazo por temperatura fuera de rango y rechazo por diagnóstico vacío, incluyendo que no se persistan atenciones inválidas. |

## 5. Conclusión

Las tres historias cumplen los seis criterios INVEST. La aplicación de INVEST permitió mantener un alcance acotado por Sprint, reducir la ambigüedad de las reglas de negocio y asegurar que cada historia tenga criterios de aceptación verificables que luego se convirtieron en escenarios Gherkin automatizados.
