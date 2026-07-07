# Trabajo Práctico BDD

## Regla agregada

**El total de un grupo no puede ser negativo**.

La regla se expresa en la feature [src/fastAcceptanceTest/resources/features/gastos/validar_gastos.feature](src/fastAcceptanceTest/resources/features/gastos/validar_gastos.feature) mediante tres escenarios:

- Se permite agregar un gasto positivo que mantiene el total de un grupo por encima de cero;
- Se permite agregar un gasto negativo que deja el total positivo, se entiende como un gasto pago;
- No se permite agregar un gasto negativo que llevaría el total a valores negativos; es rechazado por el sistema.

## Forma de prueba

### Prueba automatizada

La validación automática se ejecuta con la suite `fastAcceptanceTest`:

```sh
./gradlew fastAcceptanceTest
```

### Verificación completa con `check`

El comando de entrega solicitado es:

```sh
./gradlew check
```

A partir de la implementación de la nueva regla, `check` sigue fallando en `uiTest` por un problema de entorno del navegador:

- los escenarios de UI no pueden crear la sesión de Selenium y fallan con `SessionNotCreatedException`.

La nueva funcionalidad queda validada únicamente por `fastAcceptanceTest`, que pasa correctamente.

### Prueba manual

Se prueba manualmente siguiendo los pasos:

1. Se levanta el ambiente local:

    ```sh
    ./gradlew bootRun
    ```

2. Se crea un grupo:

    ```sh
    ID=$(curl -s -X POST http://localhost:8080/api/grupos \
    -H 'Content-Type: application/json' \
    -d '{
        "nombre": "Grupo Prueba",
        "miembros": ["Espíritu", "Fantasma"]
    }' | jq -r '.id')

    echo "$ID"
    ```

3. Se verifica el ID

    ```sh
    curl -s http://localhost:8080/api/grupos/$ID
    ```

4. Se agrega un monto positivo para el grupo creado

    ```sh
     curl -i -X POST http://localhost:8080/api/grupos/$ID/gastos \
        -H 'Content-Type: application/json' \
        -d '{
            "monto": 31415265.35
        }'   
    ```

5. Se agrega un gasto negativo que no deja el total en negativo:

    ```sh
    curl -i -X POST http://localhost:8080/api/grupos/$ID/gastos \
        -H 'Content-Type: application/json' \
        -d '{
            "monto": -73.51
        }'
    ```

6. Se agrega otro monto positivo

    ```sh
    curl -i -X POST http://localhost:8080/api/grupos/$ID/gastos \
        -H 'Content-Type: application/json' \
        -d '{
            "monto": 100.00
        }'
    ````

7. Se intenta agregar un gasto que sí volvería negativo el total:

    ```sh
    curl -i -X POST http://localhost:8080/api/grupos/$ID/gastos \
        -H 'Content-Type: application/json' \
        -d '{
            "monto": -999999999.99
        }'
    ```

El último pedido debe responder un estado `400`.
