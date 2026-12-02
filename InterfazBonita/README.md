# InterfazBonita

Proyecto Java Swing independiente con el login "Gamers Paradise" de la
Tarea 2 de UT1. Copiado desde `Javaswing` e incluye las imágenes y la librería
`AbsoluteLayout` del proyecto original.

## Versiones de la interfaz

- `InterfazBonitaJFrame.java` / `InterfazBonitaJFrame.form`: **versión
  principal**, creada desde el editor de formularios de NetBeans (JFrame Form),
  por lo que la estructura y los layout managers se pueden modificar desde la
  vista Design. Es la clase configurada en el `pom.xml`.
- `InterfazBonitaLayouts.java`: versión alternativa escrita a mano con varios
  layout managers. Se conserva como referencia del mismo diseño sin utilizar
  el editor de formularios.
- `InterfazBonito.java` / `InterfazBonito.form`: versión original realizada
  con `AbsoluteLayout` (se conserva como referencia).

### Layout managers utilizados

| Layout | Uso en la interfaz |
|---|---|
| `BorderLayout` | Estructura general (formulario a la izquierda, imagen a la derecha), zona izquierda y superposición del texto sobre la imagen. |
| `GridBagLayout` | Colocación del logo, título, campos y botón del formulario. |
| `BoxLayout` | Agrupación vertical del logo/título y de cada etiqueta con su campo. |
| `GridLayout` | Texto "Gamers Paradise" superpuesto sobre la imagen. |
| `FlowLayout` | Barra superior con el control de cierre y fila del botón de login. |

### Funcionalidad implementada

- Ventana de 800×500, negra, no redimensionable y sin decoración.
- Se puede mover arrastrando las zonas no interactivas.
- Control de cierre y botón de login con cambio de color y cursor de mano al
  pasar por encima.
- Placeholders grises que desaparecen al enfocar el campo; texto introducido
  en negro. El placeholder de la contraseña no se trata como contraseña real.
- Botón "Iniciar sesión" deshabilitado hasta que ambos campos tienen contenido.
- Ventana emergente con el usuario y la contraseña introducidos.
- Fuente Roboto, color rosa `RGB(255,51,102)` y fondo negro.

## Ejecutar

Con Maven (por ejemplo, el Maven incluido en NetBeans):

```bash
mvn compile exec:java
```

También se puede abrir la carpeta como proyecto Maven en NetBeans, abrir
`InterfazBonitaJFrame.form` en la vista Design y ejecutar la clase
`InterfazBonita.InterfazBonitaJFrame`.
