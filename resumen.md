# **Resumen Ejecutivo del Proyecto: Aplicación de Recetas Aleatorias**

## **Explicación y Objetivo del Proyecto**

El objetivo principal de este proyecto fue crear una **aplicación móvil para Android** capaz de responder a la pregunta fundamental: **"¿Qué podría comer hoy?"** de manera inmediata y variada.

La aplicación fue desarrollada utilizando **Java** y sigue una arquitectura modular y escalable para garantizar la facilidad de mantenimiento y futuras expansiones.

**Funcionalidades Clave Implementadas:**

1. **Recomendación Aleatoria:** Consulta a una API externa para obtener recetas de comida al azar.  
2. **Visualización Completa:** Muestra la imagen, el nombre, la categoría, el país de origen y las instrucciones detalladas de la receta.  
3. **Interacción Continua:** Ofrece un mecanismo simple para solicitar nuevas recomendaciones si el usuario no está satisfecho con la sugerencia actual.  
4. **Historial Persistente:** Incluye un módulo de historial que guarda el título de cada recomendación junto con la fecha y hora de la consulta.

## **Herramientas y Tecnologías Utilizadas**

Para el desarrollo de la aplicación móvil se emplearon herramientas estándar en el ecosistema Android, asegurando un producto robusto y con diseño moderno:

| Categoría | Herramienta/Tecnología | Propósito |
| :---- | :---- | :---- |
| **Lenguaje y Entorno** | Java | Lenguaje de programación principal para la lógica de la aplicación. |
| **Plataforma IDE** | Android Studio | Entorno de desarrollo integrado para Android. |
| **API Externa** | TheMealDB | Fuente de datos para la obtención de recetas aleatorias. |
| **Acceso a API** | Retrofit | Librería para la comunicación eficiente y tipada con la API REST. |
| **Gestión de Imágenes** | Glide | Carga y manejo asíncrono de imágenes desde URLs de manera optimizada. |
| **Diseño UI** | Material Design | Componentes visuales y directrices de diseño para una interfaz intuitiva. |
| **Persistencia de Datos** | SharedPreferences | Almacenamiento local del historial de recomendaciones. |
| **Arquitectura** | Patrón Repository | Estructura en capas para escalabilidad (UI, Lógica, Datos). |

## **Roles y Colaboradores del Equipo**

El proyecto se ejecutó mediante un proceso colaborativo y ágil con un agente de IA como el desarrollador principal y tres roles de equipo humano para la gestión, el diseño funcional y la documentación.

| Rol | Responsabilidad Principal |
| :---- | :---- |
| **Generador de Prompts y Revisión** | Encargado de formular los requisitos y solicitudes (prompts) al agente, y de **revisar el funcionamiento correcto** de la aplicación tras cada cambio o corrección. |
| **Definición de Ideas y Mejora Continua** | Proporcionó las **ideas para mejorar** las funcionalidades (ej. el historial con fecha) y ayudó a refinar los requisitos, asegurando la usabilidad y el alcance del producto. |
| **Documentador** | Creación y mantenimiento de la **documentación de desarrollo** en base a los prompts enviados y las respuestas del agente, registrando el historial y las decisiones del proyecto. |

