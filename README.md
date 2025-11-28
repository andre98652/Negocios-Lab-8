# PermisosApp 📱 (Jetpack Compose + Room)

Aplicación Android para la gestión estructurada de permisos del
personal.

## ✨ Características

-   Registro y mantenimiento de **Trabajadores**, **Tipos de Permiso** y
    **Dependencias**
-   Selección desde listas (solo registros activos) para evitar errores
    de código
-   Autocompletado de dependencia al seleccionar trabajador
-   Arquitectura por capas: `data (Room)`, `repository`, `viewmodel`,
    `ui (Compose)`
-   Diseño inspirado en mockups HTML

## 🛠️ Tecnologías

-   Kotlin
-   Jetpack Compose (Material 3)
-   Room Database + DAOs + `Flow` + `StateFlow`
-   Navigation Compose
-   ViewModel compose integration
-   Kapt (room compiler)

## 👥 Integrantes

-   Chara Condori **Jean Carlo**
-   Delgado Allpan **Andree David**
-   Hancco Soncco **Vladimir Jaward**
-   Valera Yana **Jeanpier Michaelson**

## 📁 Estructura Base del Proyecto

    com.example.permisosapp
    │
    ├─ data
    │   ├─ dao
    │   └─ entity
    │
    ├─ repository
    │
    ├─ ui
    │   ├─ components
    │   ├─ menu
    │   ├─ dependencia
    │   ├─ trabajador
    │   ├─ tippermiso
    │   └─ navigation
    │
    └─ MainActivity.kt

## 🚀 Instalación Rápida

1.  Clonar el repositorio.

2.  Abrir en Android Studio **Arctic Fox o superior**.

3.  Ejecutar:

        Build → Make Project
        Run the app en un emulador o dispositivo físico (Android 8+ recomendado)

## 📌 Notas

-   Los selectores de trabajador y tipo de permiso usan listas filtradas
    por estado `"A"` (activo)
-   La base de datos almacena **solo los códigos**, y los nombres se
    resuelven en la UI



