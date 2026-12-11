# Memoria técnica - Librería de componentes Compose Multiplatform

Autor: Ivan Ribés Moliner - 2º DAM - Desarrollo de Interfaces

## 1. Objetivo
Biblioteca reutilizable de componentes Compose Multiplatform con Material 3, tema claro y oscuro en tonos rosados y granates, y accesibilidad: `StudentCard`, `CourseCard`, `CustomButton`, `ConfirmDialog` y `DashboardScreen`.

## 2. Estructura del proyecto
| Módulo | Contenido |
| --- | --- |
| `shared` | La librería: tema, componentes, pantalla y app de demostración (`commonMain`). Targets Android, JVM, JS y Wasm. |
| `androidApp` | Actividad que lanza `App()`. |
| `desktopApp` | Ventana de escritorio con `App()`. |
| `webApp` | Versión web con `ComposeViewport`. |

Paquetes de `shared`: `tema` (colores, tipografía, formas, `LibreriaTheme`), `componentes`, `pantallas`, `modelo` (clases de datos de la UI) y `demo`.

## 3. Diseño
Diseño previo en Figma: https://www.figma.com/design/4MDgf1m3lYLOmEanE3uHw5 (colección de variables `Color` con modos Claro y Oscuro, los cinco componentes y dos marcos de muestra).

### Paleta de colores
El granate transmite identidad y sobriedad, y el rosa aporta suavidad y legibilidad sobre fondos oscuros. En el tema claro el granate es el color de acción; en el oscuro se invierte y el rosa pasa a ser el color de acción, porque un granate oscuro sobre fondo oscuro no tendría contraste.

![Paleta del tema claro](capturas/paleta-claro.png)

![Paleta del tema oscuro](capturas/paleta-oscuro.png)

Las superficies (`surfaceContainer*`) también llevan tinte rosado en ambos temas, de modo que ningún gris puro rompe la paleta.

### Decisiones de diseño
- **Esquemas completos de Material 3:** se definen todos los roles, incluidos los `surfaceContainer*`, para que los componentes de Material no recurran a colores por defecto.
- **Tipografía:** escala reducida de ocho estilos (de 11 a 22 sp). Los títulos van en negrita o seminegrita para marcar la jerarquía sin recurrir al color.
- **Formas:** radios de 8, 12, 16, 20 y 28 dp. Las tarjetas usan 16 dp, el diálogo 28 dp y los botones son de forma completa (píldora).
- **Jerarquía de botones:** cuatro estilos con una sola acción principal por pantalla: `Filled` para la acción principal, `Tonal` para la secundaria, `Outlined` para cancelar y `Text` para acciones ligeras.
- **Tarjetas:** borde fino en lugar de sombra, que se ve bien en ambos temas. `CourseCard` lleva un banner de color con el código del curso y una barra de progreso, para reconocer cada curso de un vistazo.
- **Estado:** el estado deshabilitado combina color atenuado y atributo `enabled`, y no depende solo del color.
- **Navegación de la demo:** botones `Panel` y `Galería` más un interruptor de tema, sin barra de navegación, porque la demo solo necesita dos vistas.

## 4. Tema Material 3
`LibreriaTheme(darkTheme)` aplica `lightColorScheme` o `darkColorScheme` junto con la tipografía y las formas anteriores. Todos los componentes leen sus colores de `MaterialTheme.colorScheme`, sin colores fijos, así que cambian solos con el tema. Por defecto sigue el tema del sistema; la demo permite cambiarlo con un botón.

## 5. Componentes
| Componente | Función | Parámetros principales |
| --- | --- | --- |
| `StudentCard` | Ficha de alumno con avatar de iniciales y chip | `name`, `subtitle`, `badge`, `initials`, `onClick?` |
| `CourseCard` | Curso con banner, descripción y barra de progreso | `code`, `title`, `description`, `progress`, `caption`, `onClick?` |
| `CustomButton` | Botón con estilos `Filled`, `Tonal`, `Outlined` y `Text` | `text`, `onClick`, `style`, `enabled`, `leadingIcon` |
| `ConfirmDialog` | Diálogo de confirmación | `visible`, `title`, `message`, `confirmText`, `dismissText`, `onConfirm`, `onDismiss` |
| `DashboardScreen` | Pantalla con estadísticas, cursos y alumnos | `title`, `subtitle`, `stats`, `courses`, `students`, `onAddStudent` |

## 6. Reutilización
- Cada componente recibe `modifier` como primer parámetro opcional y no fija su ancho.
- Estado elevado: los componentes no guardan estado; reciben datos y devuelven eventos (`onClick`, `onConfirm`, `onDismiss`).
- Piezas internas compartidas (`AvatarIniciales`, `EtiquetaChip`, `BarraProgreso`); `DashboardScreen` compone `CourseCard`, `StudentCard` y `CustomButton`.
- `ConfirmDialog` es genérico: el texto y la acción cambian según el contexto. La demo lo usa para confirmar "Añadir alumno" en el panel y "Eliminar curso" en la galería.
- Cada componente y la app completa incluyen previews en claro y oscuro (la app también en formato ancho).

## 7. Diseño adaptable
`DashboardScreen` y la galería de `App` leen el ancho disponible con `BoxWithConstraints`. Por debajo de 600 dp usan una columna, entre 600 y 960 dp dos y a partir de 960 dp tres, con el contenido centrado y limitado a 1200 dp. Los márgenes pasan de 16 a 24 dp. Las tarjetas de una misma fila igualan su altura. La ventana de escritorio abre a 1100x760 dp con un mínimo de 360x520 dp, y la versión web ocupa todo el navegador.

## 8. Accesibilidad
- Objetivo táctil mínimo de 48 dp en los botones.
- Contraste medido en ambos temas: texto sobre primario 8,9:1 (claro) y 7,7:1 (oscuro); texto secundario sobre superficie 9,4:1 y 10,0:1; bordes de control sobre fondo 4,2:1 y 5,8:1.
- Las tarjetas combinan sus textos en un solo elemento (`mergeDescendants`); si son pulsables, exponen el rol de botón.
- El avatar y el banner del curso son decorativos y no se anuncian.
- `CourseCard` publica el avance con `progressBarRangeInfo`; los títulos de sección y de diálogo se marcan como `heading`.
- El estado deshabilitado se comunica con el atributo `enabled` además del color.
