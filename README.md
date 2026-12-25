# Dados del Waaagh

App Android sencilla para tirar dados en partidas de mesa: elige cuántos dados de 6 caras tiras (1 a 30), pulsa «¡Tirar!» y la app muestra cada resultado, la suma y cuántos seises y unos han salido.

Es una app de prueba creada para comprobar el flujo completo: código en GitHub y compilación automática del APK con GitHub Actions.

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
