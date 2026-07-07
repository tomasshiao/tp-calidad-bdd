# language: es

Característica: Validar gastos de los grupos

  Regla: El total de un grupo no puede ser negativo.

    Escenario: Un grupo agregar un gasto con un monto positivo.
      Dado que existe un grupo con total '$ 100,00' (cien pesos)
      Cuando se agrega un gasto de '$ 25,00' (veinticinco pesos)
      Entonces el total del grupo debe quedar en '$ 125,00' (ciento veinticinco pesos)

    Escenario: Un grupo puede agregar un gasto por un monto negativo menor al total previo.
      Dado que existe un grupo con total '$ 100,00' (cien pesos)
      Cuando se intenta agregar un gasto de '$ -73,51' (menos setenta y tres pesos con cincuenta y un centavos)
      Entonces el total del grupo debe quedar en '$ 26,49' (veintiseis pesos con cuarenta y nueve centavos)

    Escenario: No se puede dejar el total del grupo en negativo
      Dado que existe un grupo con total '$ 100,00' (cien pesos)
      Cuando se intenta agregar un gasto de '$ -150,00' (menos ciento cincuenta pesos)
      Entonces el sistema debe rechazar la operación
