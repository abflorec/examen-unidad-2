# Actores del sistema

## 1. Actores identificados

| Actor | Tipo | Descripción | Necesidad principal |
|---|---|---|---|
| **Paciente** | Persona | Persona que acude a la farmacia para recibir atención y medicamentos. | Recibir sus medicamentos correctos, en la cantidad indicada y con fecha de vencimiento vigente; que su atención quede registrada. |
| **Médico** | Persona | Profesional que atiende al paciente y emite la receta médica. | Registrar una historia clínica confiable con signos vitales, diagnóstico y tratamiento. |
| **Químico Farmacéutico** | Persona | Responsable de la dispensación y del control del inventario. | Mantener el kardex actualizado por lote, dispensar recetas con stock disponible y recibir alertas de vencimiento y stock mínimo. |
| **Administrador / Regente de farmacia** | Persona | Gestor del establecimiento. | Consultar reportes de inventario, kardex, atenciones y usuarios del sistema. |
| **Sistema de alertas** | Sistema | Proceso interno que evalúa vencimientos y stock mínimo. | Notificar oportunamente al químico farmacéutico para evitar pérdidas y quiebres de stock. |

## 2. Casos de uso por actor

### Paciente
- Recibir atención médica y que su diagnóstico quede registrado en su historia clínica.
- Recibir medicamentos dispensados según receta.

### Médico
- Registrar atención clínica (signos vitales, diagnóstico y tratamiento) - **HU-003**.
- Consultar el historial de atenciones de un paciente.

### Químico Farmacéutico
- Registrar entradas y salidas de medicamentos por lote - **HU-001**.
- Consultar stock por medicamento y por lote.
- Recibir alertas de vencimiento próximo y de stock mínimo - **HU-001**.
- Dispensar recetas médicas descontando stock FEFO - **HU-002**.

### Administrador / Regente
- Consultar el kardex y los movimientos del inventario.
- Gestionar usuarios, roles y reportes (fuera del alcance de esta entrega).

### Sistema de alertas
- Evaluar lotes próximos a vencer dentro de una ventana de días configurada.
- Evaluar medicamentos cuyo stock cae por debajo del mínimo configurado.

## 3. Matriz de permisos (alcance de la entrega)

| Funcionalidad | Paciente | Médico | Químico Farmacéutico | Administrador |
|---|---|---|---|---|
| Registrar atención clínica (HU-003) | No | Sí | No | Sí |
| Consultar historia clínica | Solo propia | Sí | No | Sí |
| Registrar entrada/salida de kardex (HU-001) | No | No | Sí | Sí |
| Consultar stock y alertas (HU-001) | No | No | Sí | Sí |
| Dispensar receta (HU-002) | No | No | Sí | No |
