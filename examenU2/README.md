# Examen Unidad II - EcoTransporte (POO)
Diego Osuna Alapizco - 25050382 - Programación Orientada a Objetos (POO)

## Estructura
- `UML_EcoTransporte.png`: diagrama de clases.
- `src/main/java/`: interfaces `ImpuestoAnual` e `Imprimible`, clases `Vehiculo`, `Automovil`, `Camion`, `Conductor` y `Main`.

## Cómo correrlo
1. File > Open Project > carpeta `examenU2`.
2. Clean and Build.
3. Run File sobre `Main.java`.

## Resultados esperados (Main)
- Automóvil: pago base $10,500.00, impuesto anual $1,050.00 (10%, antigüedad 1 año).
- Camión: pago por tonelada $6,000.00 (12 × 500, antigüedad 3 años), impuesto anual $6,000.00.
- Conductor tipo 2: sueldo anual $300,000.00, ISR $48,000.00.

## Commits sugeridos (uno por clase y main)
1. Agrega interfaz ImpuestoAnual con TASA_BASE y pagarImpuestoAnual
2. Agrega interfaz Imprimible
3. Agrega clase Vehiculo
4. Agrega clase Automovil
5. Agrega clase Conductor
6. Agrega clase Camion con calcularSueldo y calcularISR
7. Agrega método main con los objetos del examen
8. Agrega diagrama de clases UML
