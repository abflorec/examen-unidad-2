# language: es
# Fecha de referencia de las pruebas: 2026-06-15
Característica: Kardex con señales de vencimiento de lotes para reabastecimiento
  Como farmacia
  Quiero que el kardex indique señales de vencimiento de los lotes de medicamentos
  Para reabastecer oportunamente y evitar pérdidas por vencimiento o desabastecimiento.

  Antecedentes:
    Dado que existe el medicamento "MED-001" con nombre "Ibuprofeno 400 mg"
    Y que el stock mínimo de "MED-001" es 20 unidades

  Escenario: Generar señal crítica para un lote próximo a vencer y sugerir reabastecimiento
    Dado que se registró una entrada de 50 unidades del medicamento "MED-001" en el lote "L-001" con vencimiento "2026-06-25"
    Cuando consulto las señales de vencimiento para los próximos 30 días
    Entonces las señales de vencimiento incluyen el lote "L-001" con 10 días para vencer y nivel "CRITICO"
    Y el kardex sugiere reabastecer el medicamento "MED-001" por el motivo "Lote próximo a vencer"

  Escenario: Clasificar señales de vencimiento por nivel según los días restantes
    Dado que se registró una entrada de 20 unidades del medicamento "MED-001" en el lote "L-002" con vencimiento "2026-06-20"
    Y que se registró una entrada de 20 unidades del medicamento "MED-001" en el lote "L-003" con vencimiento "2026-07-10"
    Y que se registró una entrada de 20 unidades del medicamento "MED-001" en el lote "L-004" con vencimiento "2026-08-01"
    Cuando consulto las señales de vencimiento para los próximos 60 días
    Entonces las señales de vencimiento incluyen el lote "L-002" con 5 días para vencer y nivel "CRITICO"
    Y las señales de vencimiento incluyen el lote "L-003" con 25 días para vencer y nivel "ALTO"
    Y las señales de vencimiento incluyen el lote "L-004" con 47 días para vencer y nivel "MEDIO"

  Escenario: No generar señal para lotes con vencimiento lejano
    Dado que se registró una entrada de 50 unidades del medicamento "MED-001" en el lote "L-005" con vencimiento "2027-06-15"
    Cuando consulto las señales de vencimiento para los próximos 30 días
    Entonces las señales de vencimiento no incluyen el lote "L-005"

  Escenario: Sugerir reabastecimiento cuando el stock cae por debajo del mínimo
    Dado que se registró una entrada de 25 unidades del medicamento "MED-001" en el lote "L-006" con vencimiento "2027-01-01"
    Cuando registro una salida de 10 unidades del medicamento "MED-001" por el motivo "Venta"
    Entonces el stock total de "MED-001" debe ser 15
    Y el kardex sugiere reabastecer el medicamento "MED-001" por el motivo "Stock por debajo del mínimo"

  Escenario: La salida descuenta primero el lote más próximo a vencer (FEFO)
    Dado que se registró una entrada de 50 unidades del medicamento "MED-001" en el lote "L-007" con vencimiento "2027-12-31"
    Y que se registró una entrada de 40 unidades del medicamento "MED-001" en el lote "L-008" con vencimiento "2026-09-30"
    Cuando registro una salida de 30 unidades del medicamento "MED-001" por el motivo "Dispensación"
    Entonces el stock total de "MED-001" debe ser 60
    Y el lote "L-008" del medicamento "MED-001" debe tener 10 unidades
    Y el lote "L-007" del medicamento "MED-001" debe tener 50 unidades
