# Conversor de Monedas 🪙

Aplicación de línea de comandos (CLI) desarrollada en **Java** que permite realizar conversiones entre distintas monedas utilizando la API de [ExchangeRate](https://www.exchangerate-api.com/).

---

## 🚀 Funcionalidades

El programa presenta un menú interactivo con las siguientes opciones:
```bash
    ****************** 👋 Bienvenido/a al Conversor de Monedas 🪙 ******************
    
    1) Dólar Estadounidense ==> Peso Argentino
    
    2) Peso Argentino ==> Dólar Estadounidense
    
    3) Dólar Estadounidense ==> Real Brasileño
    
    4) Real Brasileño ==> Dólar Estadounidense
    
    5) Won Coreano ==> Dólar Estadounidense
    
    6) Dólar Estadounidense ==> Won Coreano
    
    7) Salir
    
    Elija una opción válida:
```

Cada opción:
- Consulta la API de ExchangeRate para obtener la tasa de conversión actual.
- Solicita al usuario ingresar el monto a convertir.
- Muestra:
    - La fecha de la última actualización (convertida desde **Unix timestamp** a hora local).
    - La cotización actual.
    - El resultado de la conversión con **2 decimales**.
---

## 🛠️ Tecnologías utilizadas

- **Java 21**
- **HttpClient** (para realizar las solicitudes HTTP)
- **Gson** (para parsear el JSON de la API)
- **Optional** (para manejar respuestas opcionales de la API)
- **Scanner** (para capturar datos desde la entrada estándar)
- **java.time** (`Instant`, `LocalDateTime`, `ZoneId`) para manejar fechas y zonas horarias

---

📄 Ejemplo de uso
```bash
    ****************** 👋 Bienvenido/a al Conversor de Monedas 🪙 ******************
    
    1) Dólar Estadounidense ==> Peso Argentino
    
    2) Peso Argentino ==> Dólar Estadounidense
    
    3) Dólar Estadounidense ==> Real Brasileño
    
    4) Real Brasileño ==> Dólar Estadounidense
    
    5) Won Coreano ==> Dólar Estadounidense
    
    6) Dólar Estadounidense ==> Won Coreano
    
    7) Salir
    
    Elija una opción válida:
    1
    Ingrese el monto a convertir:
    100
    Última actualización: 2026-02-16T20:07
    Cotización: $ 123.45
    Conversión: $ 12345.00
```