# Conversor de Monedas

## Descripción del Proyecto

Este proyecto es una aplicación de consola desarrollada en Java que permite convertir entre diferentes monedas utilizando tasas de cambio en tiempo real. La aplicación consume la API de ExchangeRate-API para obtener las tasas de conversión actualizadas y mantiene un historial de todas las conversiones realizadas durante la sesión.

## Características Principales

- **Conversión de monedas en tiempo real**: Utiliza la API de ExchangeRate-API para obtener tasas de cambio actualizadas
- **Interfaz de consola interactiva**: Menú simple y fácil de usar
- **Historial de conversiones**: Guarda todas las conversiones realizadas con fecha y hora
- **Validación de entrada**: Manejo de errores para entradas inválidas
- **Soporte para múltiples monedas**: Acepta cualquier código de moneda válido (USD, EUR, MXN, etc.)

## Tecnologías Utilizadas

- **Java 17**: Lenguaje de programación principal
- **Spring Boot 3.5.4**: Framework para la estructura del proyecto
- **Maven**: Gestor de dependencias y construcción del proyecto
- **Gson 2.13.1**: Biblioteca para el manejo de JSON
- **ExchangeRate-API**: API externa para obtener tasas de cambio

## Estructura del Proyecto

```
src/main/java/com/Challenge_02/
├── Application.java      # Clase principal de Spring Boot
├── ConversorApp.java     # Punto de entrada y manejo de API
├── Conversor.java        # Lógica del menú y interacción con usuario
└── Conversion.java       # Modelo para representar una conversión
```

## Funcionalidades

### 1. Realizar Conversión
- Solicita al usuario la moneda base (ejemplo: USD)
- Solicita la moneda de destino (ejemplo: EUR)
- Pide el monto a convertir
- Realiza la conversión usando la API
- Muestra el resultado y lo guarda en el historial

### 2. Ver Historial
- Muestra todas las conversiones realizadas en la sesión actual
- Incluye fecha, hora, monedas y valores de cada conversión
- Formato: `[fecha] valor_original moneda_base = valor_convertido moneda_destino`

### 3. Salir
- Termina la aplicación de forma segura

## Cómo Ejecutar el Proyecto

### Prerrequisitos
- Java 17 o superior instalado
- Maven instalado
- Conexión a internet (para acceder a la API)

### Pasos para ejecutar

1. **Clonar o descargar el proyecto**
   ```bash
   git clone [url-del-repositorio]
   cd [nombre-del-proyecto]
   ```

2. **Compilar el proyecto**
   ```bash
   mvn clean compile
   ```

3. **Ejecutar la aplicación**
   ```bash
   mvn spring-boot:run
   ```

   O alternativamente:
   ```bash
   mvn clean package
   java -jar target/demo-0.0.1-SNAPSHOT.jar
   ```

## Ejemplo de Uso

```
*************************************************
Bienvenido/a al Conversor de Monedas 

Elija una de las siguientes opciones:
1) Realizar una conversión
2) Ver historial
3) Salir

*************************************************
1
Ingrese la moneda base (ejemplo: USD):
USD
Ingrese la moneda de destino (ejemplo: EUR):
EUR
Ingrese el valor que desea convertir:
100
El valor de 100.00 USD corresponde al valor final de 85.50 EUR.
```

## Manejo de Errores

La aplicación incluye validación para:
- Entradas no numéricas en el menú
- Valores inválidos para conversión
- Errores de conexión a la API
- Códigos de moneda no válidos
- Respuestas malformadas de la API

## API Utilizada

El proyecto utiliza ExchangeRate-API (https://exchangerate-api.com/) que proporciona:
- Tasas de cambio actualizadas diariamente
- Soporte para más de 160 monedas
- Respuestas en formato JSON
- Límite gratuito de 1,500 solicitudes por mes

## Consideraciones Técnicas

- La clave de API está incluida en el código para fines educativos
- El historial se mantiene solo durante la ejecución de la aplicación
- Las tasas de cambio se obtienen en tiempo real con cada conversión
- La aplicación maneja errores de red y API de forma robusta

## Posibles Mejoras Futuras

- Persistencia del historial en base de datos
- Interfaz gráfica de usuario
- Configuración externa de la clave de API
- Caché de tasas de cambio para reducir llamadas a la API
- Soporte para conversiones históricas por fecha
- Exportación del historial a archivos

## Autor

Proyecto desarrollado como parte del Challenge 02 para demostrar el uso de APIs REST, manejo de JSON y programación orientada a objetos en Java.
