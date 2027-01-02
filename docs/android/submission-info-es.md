# Google Play Console Submission — Confirmation Saints (Android) — Español

Estas notas son solo para el lanzamiento de Android/Google Play. Las notas de iOS/App Store se gestionan por separado en `docs/appstore/submission-info-es.md` porque las correcciones específicas de cada plataforma pueden ser diferentes. La versión en inglés de estas notas está en `docs/android/submission-info.md`.

## Novedades en Android versión 1.2.0 (lista para subir — pendiente de confirmar el restablecimiento de la clave de subida)

Metadatos de versión: `versionName` 1.2.0 / `versionCode` 7. Apunta a Android 16 (API 36), cumpliendo el requisito de nivel de API objetivo de Google Play.

## Novedades en la versión 1.2.0

- Nueva pestaña de **Calendario**: recorre el año mes a mes y descubre qué santos celebran su fiesta en cualquier fecha.
- Los días con la fiesta de un santo se marcan con un pequeño punto; toca una fecha para ver esos santos justo debajo del calendario compacto.
- Las fechas en español ahora muestran el día de la semana y el mes con mayúscula inicial (por ejemplo, "Miércoles, 8 de Julio de 2026").
- 32 nuevos perfiles bilingües de santos, ampliando la biblioteca a 150 — entre ellos san Nicolás, san Francisco Javier, santa Bernardita, san Vicente de Paúl, san Jerónimo, san Francisco de Sales, san Damián de Molokai, san Junípero Serra, san Juan María Vianney, santa Rita de Casia, santa Marta, san Valentín, santo Toribio Romo, santo Toribio de Mogrovejo, el beato Ceferino Namuncurá y el beato Fulton Sheen.
- Nueva región **Oceanía** en Explorar, y los santos de Norteamérica y Sudamérica ahora aparecen en **Américas**.

### Notas de la versión de Google Play (Español)

```
• Nueva pestaña de Calendario: encuentra santos por su día de fiesta.
• 32 nuevos santos — ahora 150 en total, entre ellos san Nicolás, santa Bernardita, san Juan María Vianney, santa Rita y el beato Fulton Sheen.
```

## Pasos de lanzamiento para la versión 1.2.0

1. **Confirma que el restablecimiento de la clave de subida esté completo.** Play Console → Confirmation Saints → Probar y publicar → Integridad de la app → Firma de apps. El certificado de la clave de subida debe coincidir con `~/Documents/confirmation-saints-keys/upload_certificate.pem` y no debe haber ninguna solicitud pendiente. Los paquetes firmados con la clave nueva se rechazan hasta que el cambio entre en vigor.
2. **Revisa la configuración de firma local.** `android/keystore.properties` (ignorado por git) debe apuntar a `upload-keystore.jks` con el alias `upload`; PKCS12 usa la misma contraseña para `storePassword` y `keyPassword`.
3. **Genera el paquete firmado desde la etiqueta de lanzamiento:**
   ```bash
   git checkout v1.2.0
   cd android
   JAVA_HOME=$(/usr/libexec/java_home -v 17) ./gradlew --no-configuration-cache clean :app:bundleRelease
   keytool -printcert -jarfile app/build/outputs/bundle/release/app-release.aab | grep -E 'SHA1|Owner'
   git checkout develop
   ```
   Resultado: `android/app/build/outputs/bundle/release/app-release.aab`. El SHA-1 debe coincidir con el nuevo certificado de subida.
4. **Crea el lanzamiento.** Probar y publicar → Producción (o primero Pruebas internas) → Crear lanzamiento → sube el `.aab` → confirma que Play muestre **1.2.0 (7)** → nombre del lanzamiento `1.2.0 (7)` → pega las notas de la versión (inglés y español) → Siguiente → Guardar → Enviar a revisión. Opcionalmente usa un lanzamiento escalonado.
5. **Actualiza la ficha de Play Store** (Hacer crecer → Presencia en Play Store → Ficha principal) con las descripciones de "Ficha de Play Store" y reemplaza las capturas de teléfono con `docs/android/es/phone-screenshot-1..7-*.png` (español) y `docs/android/phone-screenshot-1..7-*.png` (inglés). Todas miden 1080×2160, sin canal alfa, y muestran la pestaña de Calendario.
6. **Después de la aprobación:** actualiza la tabla de metadatos para indicar que la 1.2.0 / 7 está publicada en producción.

---

## Novedades en la versión 1.1.1 (versión anterior — publicada, versionCode 6)

- Se agregó la acción **Calificar y Reseñar** en Configuración (entre "Información de la app" e "Introducción"), usando la API de reseñas en la app de Google Play con un enlace de respaldo a Play Store, para calificar la app sin salir de ella.
- Se corrigió el perfil de santa María Troncatti: la atribución de su retrato ahora acredita correctamente el logo oficial de canonización de las FMA (Hermanas Salesianas) y su uso autorizado, corrigiendo un error de etiquetado de la versión anterior.
- Mejoras generales de estabilidad, precisión de traducción y calidad de contenido, incluyendo verificaciones automáticas reforzadas que mantienen sincronizados los datos de santos en inglés y español.

### Notas de la versión de Google Play (Español)

```
• Se agregó la opción Calificar y Reseñar en Configuración para dejar una reseña rápidamente.
• Se corrigió un problema de atribución/etiquetado en la imagen del perfil de santa María Troncatti.
• Mejoras generales de estabilidad y calidad de contenido.
```

### Nota sobre el código de versión

La versión en producción actual en Google Play es `versionName` 1.0.2 / `versionCode` 3. Un intento anterior (`versionCode` 4 / `versionName` 1.0.3) se revirtió porque la versión publicada en Google Play era 1.0.2 (versionCode 3); como Google Play retira permanentemente cualquier `versionCode` una vez subido a cualquier canal —incluso un borrador descartado—, no se puede asumir con seguridad que el 4 esté libre. `versionCode` 5 / `versionName` 1.1.0 se preparó localmente en un ciclo anterior (12 nuevos perfiles bilingües de santos, objetivo Android 16/API 36) pero **nunca se subió a Google Play**; esa versión fue reemplazada antes de su publicación. Esta versión usa `versionCode` 6 / `versionName` 1.1.1, que incorpora el contenido de la 1.1.0 más la acción Calificar y Reseñar y la corrección de atribución de Troncatti. **Antes de publicar, confirme en Play Console → Explorador de paquetes si el 4 o el 5 llegaron a consumirse**; si nunca se subieron, podría reutilizarse un código de versión menor y este archivo se ajustaría en consecuencia.

### Historial: versión 1.1.0 (preparada localmente, nunca publicada)

`versionCode` 5 / `versionName` 1.1.0 se preparó por completo en un ciclo anterior, pero **no se subió a Google Play** antes de que este ciclo 1.1.1 la reemplazara. Se conserva aquí como registro:

> Confirmation Saints ahora incluye 12 nuevos perfiles bilingües de santos y beatos —entre ellos san Estanislao Rother, san Felipe Neri, san Juan Nepomuceno, san Norberto de Xanten, san Pascual Bailón, san Ignacio Maloyan, san José Gregorio Hernández, santa Vincenza Maria Poloni, la beata María del Carmen Rendiles, el beato Bartolo Longo, santa María Troncatti y el beato Pedro To Rot— ampliando la biblioteca a 118 santos, todos disponibles sin conexión en inglés y español. Se agregaron once nuevas imágenes de retrato/logo con licencia. El perfil de santa María Troncatti usa el logo oficial de canonización de las FMA (Hermanas Salesianas), utilizado sin alteraciones bajo la autorización de uso de las FMA. Un perfil (el beato Pedro To Rot, canonizado recientemente) se publica intencionalmente sin imagen porque no se pudo verificar un retrato con licencia libre/CC. Esta versión también migró la app para apuntar a Android 16 (API nivel 36), sin cambios visibles para el usuario.
>
> En ese momento, la atribución en español de la imagen de santa María Troncatti quedó, por error, como una copia exacta sin traducir del texto en inglés — este es el problema de etiquetado corregido en la versión 1.1.1 mencionada arriba.

---

## Ficha de Play Store

### Descripción breve

```
Encuentra tu santo de Confirmación: 150 santos, calendario de fiestas, bilingüe.
```
(80 caracteres, el límite de Play)

### Descripción completa

¿Te estás preparando para la Confirmación católica? Confirmation Saints te ayuda a encontrar y elegir el santo patrono perfecto para tu camino de Confirmación.

Explora 150 santos católicos con biografías, citas inspiradoras, días de fiesta, patronazgos e imágenes hermosas. Busca por nombre o interés, explora categorías por región (incluida Oceanía), época y más, y usa el nuevo calendario de fiestas para ver qué santos se celebran en cualquier fecha. Descubre por qué elegir un nombre de Confirmación es una tradición católica significativa.

Diseñada de forma nativa para Android con Material Design, accesibilidad TalkBack y tema oscuro. Disponible en inglés y español, y funciona completamente sin conexión. Sin cuentas, anuncios, analíticas ni seguimiento.

---

## Metadatos de la versión de Android

| Campo | Valor |
|---|---|
| Nombre de versión (pendiente) | `1.2.0` |
| Código de versión (pendiente) | `7` |
| Nombre de versión (producción actual) | `1.1.1` |
| Código de versión (producción actual) | `6` |
| Paquete | `com.yortch.confirmationsaints` |
| SDK mínimo | API 26 |
| SDK objetivo | API 36 (Android 16) |
| Privacidad | No se recopilan datos |
| Estado de lanzamiento | Producción — 1.1.1 activa en Google Play; la 1.2.0 está etiquetada (`v1.2.0`) y lista para subir cuando se confirme el restablecimiento de la clave de subida |
