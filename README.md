# Registro de Empleados

Aplicación Android desarrollada como Examen Final de la materia *232 - Introducción
a la Programación para Dispositivos Móviles* (Prof. Diego Bonnin). Permite dar de
alta empleados de una empresa y gestionarlos en una lista.

## Estructura del proyecto

```
app/src/main/java/com/sasaki/registro_empresa/
├── MainActivity.kt                  Activity principal. Configura el tema y
│                                    registra en Logcat el ciclo de vida
│                                    (onStart, onStop, onDestroy).
├── model/
│   └── Empleado.kt                  Data class con los datos del empleado
│                                    (nombre, cargo, departamento, salario,
│                                    fecha de contratación).
├── ui/
│   ├── EmpleadosScreen.kt           Pantalla principal: un único LazyColumn
│   │                                que contiene el formulario como primer
│   │                                ítem y, debajo, la lista de empleados.
│   ├── components/
│   │   ├── EmpleadoFormulario.kt    Formulario de alta con validación de
│   │   │                            campos y selector de fecha (DatePicker).
│   │   └── EmpleadoItem.kt          Ítem de la lista: nombre destacado,
│   │                                un LazyRow con el resto de los datos y
│   │                                el botón "Eliminar".
│   └── theme/
│       ├── Color.kt                 Paleta de colores (light/dark) generada
│       │                            con Material Theme Builder a partir de
│       │                            un color semilla azul corporativo.
│       ├── Theme.kt                 ColorScheme personalizado de Material 3
│       │                            con soporte de tema claro y oscuro.
│       └── Type.kt                  Tipografía de la app.
```

## Funcionalidad

- **Alta de empleados**: formulario con nombre completo, cargo, departamento,
  salario y fecha de contratación (seleccionada con un `DatePicker`). Valida
  que los campos no estén vacíos y que el salario sea numérico.
- **Listado**: los empleados se muestran en un `LazyColumn` debajo del
  formulario. Cada ítem muestra el nombre arriba y un `LazyRow` horizontal con
  cargo, departamento, salario y fecha de contratación.
- **Eliminación**: cada ítem tiene un botón "Eliminar" que quita al empleado
  de la lista.
- **Tema claro/oscuro**: el tema sigue automáticamente la configuración del
  sistema operativo (modo claro u oscuro).
- **Ciclo de vida**: `MainActivity` sobrescribe `onStart()`, `onStop()` y
  `onDestroy()`, registrando `Log.i(TAG, "nombreDelMetodo")` en cada uno
  (visible filtrando por el tag `MainActivity` en Logcat).

## Cómo ejecutar la aplicación

1. Abrir la carpeta del proyecto con Android Studio.
2. Esperar a que Gradle sincronice las dependencias.
3. Elegir un emulador o conectar un dispositivo físico con depuración USB.
4. Ejecutar con el botón ▶ (Run 'app') o `Shift+F10`.

También se puede compilar desde la línea de comandos:

```
./gradlew assembleDebug
```

El APK resultante queda en `app/build/outputs/apk/debug/app-debug.apk`.

## Notas técnicas

- Kotlin + Jetpack Compose, Material 3.
- Sin base de datos: la lista de empleados vive en memoria durante la sesión
  de la app (se pierde al cerrarla). No era un requisito del enunciado, pero
  quedaría como próximo paso natural agregar persistencia (Room) o un
  `ViewModel` si se quisiera extender el proyecto.
