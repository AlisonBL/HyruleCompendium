# Hyrule Compendium

Aplicación para Android que permite explorar las criaturas, equipamiento, materiales, monstruos y tesoros del universo de The Legend of Zelda mediante el consumo de la API REST de Hyrule Compendium.

![Versión](https://img.shields.io/badge/version-1.0-D8B15C.svg)
![Plataforma](https://img.shields.io/badge/Android-API%2024%2B-34536F.svg)
![Lenguaje](https://img.shields.io/badge/Kotlin-XML-7F52FF.svg)

## Tabla de contenidos

- [Descripción](#descripción)
- [Funcionalidades](#funcionalidades)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Ejecución](#ejecución)
- [Créditos](#créditos)
- [Contacto](#contacto)

## Descripción

**Hyrule Compendium** es mi Ejercicio 2 - Android, desarrollado en **Kotlin** con vistas en **XML** y View Binding. La aplicación consume la [API REST de Hyrule Compendium](https://hyrule-compendium.com/) para consultar información de The Legend of Zelda: Breath of the Wild.

Desde una pantalla de inicio de sesión se accede a un menú principal con cinco categorías. Los elementos se presentan mediante un RecyclerView y, al seleccionar alguno, se muestra su información detallada.

La aplicación cuenta con una interfaz en **inglés**, inspirada en los menús de videojuegos clásicos, con elementos pixel art, colores azul y dorado, paneles estilo pergamino e ícono personalizado.

## Funcionalidades

- **Inicio de sesión:** validación de campos vacíos, formato del correo electrónico y credenciales de acceso.
- **Menú principal:** acceso a las cinco categorías de la API: Creatures, Equipment, Materials, Monsters y Treasure.
- **Listado dinámico:** visualización del nombre e imagen de cada elemento mediante RecyclerView en una cuadrícula de dos columnas.
- **Detalles:** consulta de la categoría, imagen, nombre, descripción y ubicaciones comunes del elemento seleccionado.
- **Manejo de errores de conexión:** mensajes de error y opción **Try again** para volver a realizar la petición.
- **Personalización visual:** sprites pixel art, Ripple personalizado, indicador de carga animado e ícono de aplicación.

La navegación se realiza mediante **Fragments**, utilizando FragmentManager, Bundle para el paso de parámetros y `addToBackStack()` para regresar a la pantalla anterior, siguiendo los fundamentos vistos en los talleres.

## Tecnologías utilizadas

- **Kotlin y XML:** desarrollo de la aplicación e interfaces gráficas.
- **View Binding:** acceso a los componentes de las vistas.
- **RecyclerView, Adapter y ViewHolder:** presentación de los listados dinámicos.
- **Retrofit y Gson:** consumo de la API REST y deserialización de respuestas JSON mediante DTO.
- **Corrutinas:** ejecución asíncrona de las peticiones.
- **Glide y RoundedImageView:** carga y presentación de imágenes.
- **Drawable XML:** personalización de fondos, botones, iconos y animaciones.

## Ejecución

1. Abrir el proyecto en **Android Studio**.
2. Esperar a que finalice la sincronización de **Gradle**.
3. Seleccionar un emulador o dispositivo con Android 7.0 (API 24) o superior.
4. Ejecutar la aplicación desde Android Studio.
5. Iniciar sesión con las siguientes credenciales de demostración:

   - **Correo electrónico:** `tallercmovil@gmail.com`
   - **Contraseña:** `t4ll3rcm0v1l?`

6. Seleccionar una categoría y presionar cualquier elemento para consultar sus detalles. Utilizar **Back** para regresar a la pantalla anterior.

**Nota:** Se requiere conexión a Internet para consultar la API y cargar las imágenes. En caso de error de conectividad, presionar **Try again** una vez restablecida la conexión.

## Créditos

- Datos e imágenes de los elementos: [Hyrule Compendium API](https://hyrule-compendium.com/).
- The Legend of Zelda pertenece a Nintendo. Este proyecto tiene fines académicos y no es una aplicación oficial.

## Contacto

- **Nombre:** Alison Becerra Lara
- **Correo:** alisonblara@gmail.com
- **GitHub:** [https://github.com/AlisonBL](https://github.com/AlisonBL/HyruleCompendium)
