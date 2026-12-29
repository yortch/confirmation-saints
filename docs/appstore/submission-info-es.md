# App Store Connect Submission — Confirmation Saints (iOS) — Español

Estas notas son solo para el lanzamiento de iOS/App Store. Las notas de Android/Google Play se gestionan por separado en `docs/android/submission-info.md` porque las correcciones específicas de cada plataforma pueden ser diferentes.

## Novedades en iOS versión 1.2.0

- Nueva pestaña **Calendario**: recorre el año mes a mes y descubre qué santos celebran su fiesta en cualquier fecha.
- Los días con la fiesta de un santo se marcan con un pequeño punto; toca una fecha para ver esos santos justo debajo del calendario compacto.
- Las fechas en español ahora muestran el día de la semana y el mes con mayúscula inicial (por ejemplo, "Miércoles, 8 de Julio de 2026").
- 32 nuevos perfiles bilingües de santos, ampliando la biblioteca a 150 — entre ellos san Nicolás, san Francisco Javier, santa Bernardita, san Vicente de Paúl, san Jerónimo, san Francisco de Sales, san Damián de Molokai, san Junípero Serra, san Juan María Vianney, santa Rita de Casia, santa Marta, san Valentín, santo Toribio Romo, santo Toribio de Mogrovejo, el beato Ceferino Namuncurá y el beato Fulton Sheen.
- Nueva región **Oceanía** en Explorar, y los santos de Norteamérica y Sudamérica ahora aparecen en **Américas**.

### Notas de la versión para App Store Connect (español)

```
• Nueva pestaña Calendario: encuentra santos por su día de fiesta.
• Un punto marca las fechas con la fiesta de un santo; toca una fecha para ver a quién se celebra.
• Mejor formato de fechas en español.
• 32 nuevos santos — ahora 150 en total, entre ellos san Nicolás, santa Bernardita, san Juan María Vianney, santa Rita y el beato Fulton Sheen.
• Nueva región Oceanía en Explorar.
```

---

## Novedades en iOS versión 1.1.1 (versión anterior — build 16)

- Se agregó una acción de **Calificar y Reseñar** en Configuración (entre "Información de la app" y "Introducción") que abre directamente la página de reseñas de la App Store, para que puedas calificar la app sin salir de Configuración.
- Se corrigió el perfil de santa María Troncatti: la atribución de su retrato ahora acredita correctamente el logotipo oficial de canonización de las FMA (Hijas de María Auxiliadora) y su uso autorizado, corrigiendo un error de etiquetado de la versión anterior.
- Mejoras generales de estabilidad y calidad de contenido, incluidas comprobaciones automatizadas reforzadas que mantienen sincronizados los datos de santos en inglés y español.

### Notas de la versión para App Store Connect (español)

```
• Se agregó la opción Calificar y Reseñar en Configuración para dejar una reseña rápidamente.
• Se corrigió un problema de atribución/etiquetado en la imagen del perfil de santa María Troncatti.
• Mejoras generales de estabilidad y calidad de contenido.
```

---

## Historial: iOS versión 1.1.0 (preparada, nunca enviada a la App Store)

La versión 1.1.0 (build 14) se preparó por completo en un ciclo anterior: agregaba 12 nuevos perfiles bilingües de santos y beatos, cada uno con biografía completa en inglés y español y patronazgo, además de mejoras de calidad y plataforma para las versiones más recientes de iOS. Diez de los doce perfiles nuevos incluían una imagen con licencia; dos perfiles canonizados recientemente se publicaron intencionalmente sin imagen porque no se pudo verificar un retrato con licencia libre/CC.

Esta versión **nunca se subió ni se envió a App Store Connect** — no existe una etiqueta de lanzamiento ni un registro de envío para ella, y fue reemplazada por la 1.1.1 antes de ser enviada. Se conserva aquí por precisión histórica; no debe presentarse como una versión publicada.

En ese momento, el campo `image.attribution` en español de santa María Troncatti se dejó accidentalmente como una copia exacta y sin traducir del texto en inglés; ese es el problema de etiquetado corregido en la versión 1.1.1 mencionada arriba.

---

## Novedades en iOS versión 1.0.4 (versión anterior)

Esta versión agrega tres nuevos perfiles de santos para que los candidatos a la Confirmación exploren: santa Margarita María Alacoque, san Benito de Nursia y san Pedro de San José de Betancur.

También se actualizó la información de los santos para reflejar el estado de canonización de san Carlo Acutis y san Pier Giorgio Frassati.

El texto de introducción se limpió al quitar la mención de una función de días de fiesta que aún no está implementada, para que la bienvenida coincida con lo que la app ofrece actualmente.

---

## 1. Capturas de pantalla (se recomiendan 1284 × 2778 px para iPhone)

Deberás capturarlas desde el simulador. Estas son las pantallas recomendadas:

| # | Pantalla | Qué mostrar |
|---|----------|-------------|
| 1 | Bienvenida | La pantalla inicial/de introducción |
| 2 | Lista de santos | Pestaña principal de santos con varios santos visibles |
| 3 | Detalle del santo | Un santo popular (por ejemplo, San Francisco de Asís) mostrando biografía, cita y día de fiesta |
| 4 | Explorar/Filtros | Navegación por categorías con chips de filtro activos |
| 5 | Acerca de | La sección “¿Qué es la Confirmación?” |
| 6 | Configuración (español) | Mostrar la capacidad bilingüe: configuración en español |

**Para capturar desde el simulador:**
```bash
xcrun simctl io booted screenshot screenshot1.png
```
O usa Cmd+S en la app Simulator.

---

## 2. Texto promocional (máximo 170 caracteres)

¡Encuentra tu santo de Confirmación católica! Explora más de 100 santos, filtra por interés, edad, región y más. Bilingüe en inglés y español. 100% offline y privada.

---

## 3. Descripción (máximo 4000 caracteres)

¿Te estás preparando para la Confirmación católica? Confirmation Saints te ayuda a encontrar y elegir el santo patrono perfecto para tu camino de Confirmación.

Explora más de 100 santos católicos con biografías detalladas, citas inspiradoras, días de fiesta e imágenes hermosas, todo tomado de recursos católicos confiables, incluidos Loyola Press, FOCUS, Lifeteen, Ascension Press, Hallow y la Catholic Encyclopedia.

ENCUENTRA TU SANTO
• Busca por nombre, patronazgo o país de origen
• Filtra por interés: deportes, música, ciencia, educación, medicina y más
• Descubre santos jóvenes, santos casados, religiosos y mártires
• Explora por región: Europa, Américas, África, Asia y Medio Oriente
• Navega por época histórica, desde la Iglesia primitiva hasta santos contemporáneos

APRENDE SOBRE LA CONFIRMACIÓN
• Comprende qué es el Sacramento de la Confirmación
• Conoce la tradición de elegir un nombre de Confirmación
• Recibe consejos para encontrar el santo con el que más te identificas

PERFILES DE SANTOS COMPLETOS
• Biografías detalladas para cada santo
• Citas inspiradoras atribuidas a cada santo
• Información sobre el día de fiesta
• Patronazgos y por qué son excelentes para la Confirmación
• Citas de fuentes para que puedas seguir explorando

BILINGÜE
• Contenido completo en inglés y español
• Cambia de idioma al instante desde la configuración
• Todos los detalles de santos, categorías e interfaz se actualizan en tiempo real

PRIVADA Y SIN CONEXIÓN
• No requiere cuenta
• Sin seguimiento, analíticas ni anuncios
• Todo funciona completamente sin conexión
• Tus datos permanecen en tu dispositivo

Diseñada para adolescentes que se preparan para la Confirmación y adultos que reciben el sacramento más adelante en la vida. Ya seas candidato, padrino, catequista o padre de familia, Confirmation Saints hace que el camino de elegir un santo patrono sea significativo y personal.

Optimizada para iPhone y iPad con diseño nativo en SwiftUI, accesibilidad VoiceOver, compatibilidad con Dynamic Type y modo oscuro.

---

## 4. Palabras clave (máximo 100 caracteres, separadas por comas)

```
confirmación,santo,católico,patrono,sacramento,espíritu,santos,iglesia,padrino,nombre,fe
```
(88 caracteres)

---

## 5. URL de soporte

```
https://yortch.github.io/confirmation-saints/support.html
```

---

## 6. URL de marketing

```
https://yortch.github.io/confirmation-saints/
```

---

## 7. Copyright

```
© 2026 Jorge Balderas
```

---

## 8. Archivo de cobertura para app de rutas

**No aplica.** Esto es solo para apps de rutas/navegación (como mapas o apps de transporte). Omite este campo; déjalo vacío.

---

## Campos adicionales de App Store Connect

### Categoría de la app
- **Principal:** Reference
- **Secundaria:** Education

### Clasificación por edad
- **4+** (sin contenido objetable)

### Precio
- **Gratis**

### URL de la política de privacidad
```
https://yortch.github.io/confirmation-saints/privacy-policy.html
```

### Privacidad de la app (recopilación de datos)
- **Data Not Collected** — La app no recopila datos del usuario

### Versión
```
1.2.0
```

### Build
```
17
```

### Bundle ID
```
com.jorgebalderas.ConfirmationSaints
```
