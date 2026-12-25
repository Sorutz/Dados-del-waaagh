# Dados del Waaagh

App Android para tirar dados en partidas de mesa, con animación 3D: los dados vuelan, giran y rebotan sobre una bandeja tribal de madera y fieltro verde hasta asentarse con el resultado a la vista.

- Tipos de dado: **D4, D6, D8, D10 y D12**, cada uno con su forma 3D (tetraedro, cubo, octaedro, trapezoedro y dodecaedro).
- La cara del **1 es una calavera tribal** con pintura de guerra roja; el valor máximo va en dorado.
- Cantidad de 1 a 30 dados, botón «¡Tirar!» o toque en la bandeja.
- Resumen de cada tirada: suma, máximos en dorado y calaveras en rojo, lista de resultados e historial de las últimas 5 tiradas.
- Sonido de dados sintetizado, con botón de silencio.

La interfaz vive en un HTML autocontenido (`app/src/main/assets/dados.html`, sin recursos externos ni librerías) mostrado en un WebView a pantalla completa. El APK se compila automáticamente con GitHub Actions en cada subida a `main`.

## Descargar el APK

1. Entra en la pestaña **Actions** del repositorio.
2. Abre la ejecución más reciente de **Compilar APK** que esté en verde.
3. En **Artifacts**, descarga `dados-del-waaagh-apk`, descomprime el ZIP e instala `app-debug.apk` en el móvil (Android pedirá permitir instalar desde esa fuente).

## Compilar en local

Con Android Studio: abre la carpeta del proyecto y pulsa Run. Sin Android Studio, con Gradle 8.7 y el SDK de Android 34 instalados:

```bash
gradle :app:assembleDebug
```

El APK queda en `app/build/outputs/apk/debug/app-debug.apk`.
