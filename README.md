# Arnold Scheduler

## Descripción del Proyecto

Arnold Scheduler es una aplicación Spring Boot que implementa tareas programadas (cron jobs) para ejecutar procesos automáticos en intervalos regulares. El proyecto utiliza la anotación `@Scheduled` de Spring para gestionar la ejecución de tareas de forma sencilla y eficiente.

### Características

- ✅ Tareas programadas con expresiones cron
- ✅ Integración con Spring Boot
- ✅ Logs formateados con timestamps legibles
- ✅ Fácil de extender con nuevas tareas

## Requisitos Previos

- **Java 21** o superior
- **Maven 3.6+**
- **Spring Boot 3.3.8**

## Instalación y Ejecución

### 1. Clonar o descargar el proyecto

```bash
cd arnoldsheduller
```

### 2. Ejecutar la aplicación

Usa Maven para compilar y ejecutar:

```bash
./mvnw spring-boot:run
```

La aplicación iniciará y ejecutará las tareas programadas automáticamente.

### 3. Ver los logs

Una vez que la aplicación esté corriendo, verás en la consola mensajes como:

```
[CRON JOB] Tarea ejecutada - 2026-02-02 19:16:12
[CRON JOB] Tarea ejecutada - 2026-02-02 19:16:15
[CRON JOB] Tarea ejecutada - 2026-02-02 19:16:18
```

## Estructura del Proyecto

```
src/main/java/com/enterprise/project/arnoldsheduller/
├── ArnoldshedullerApplication.java    # Clase principal de la aplicación
└── MyCronJob.java                     # Definición de las tareas programadas
```

## Tareas Programadas

### MyCronJob

- **Frecuencia**: Cada 3 segundos (expresión cron: `*/3 * * * * *`)
- **Función**: Ejecuta una tarea que imprime un mensaje con timestamp formateado

## Detener la Aplicación

Presiona `Ctrl + C` en la terminal para detener la aplicación.

## Próximos Pasos

Para agregar nuevas tareas programadas:

1. Crea un nuevo método en `MyCronJob.java` o en una nueva clase
2. Añade la anotación `@Scheduled(cron = "expresión_cron")`
3. Implementa la lógica de la tarea
