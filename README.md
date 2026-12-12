# Editor de Textos en Consola

![Java](https://img.shields.io/badge/Java-21-orange)
![Tipo](https://img.shields.io/badge/app-consola-lightgrey)

Editor de textos que se usa desde la consola y guarda el **historial de cambios de cada texto con pilas**. Con los comandos `-b` y `-u` puedes ir al cambio anterior (deshacer) o al siguiente (rehacer), como en cualquier editor, pero implementado desde cero con estructuras de datos propias: sin `java.util.Stack` ni `ArrayList`.

## Demo

```text
============================
======GONZALO'S EDITOR======
============================

Opciones del programa:
1. Crear nuevo texto
2. Cargar texto
3. Eliminar texto
4. Duplicar texto
5. Cerrar

Opcion a elegir: 2

Textos guardados:

1. Nombre: Apuntes

Escoge el numero del texto a cargar (0 para cancelar): 1
Redacta:

Hola mundo
-b                              # deshacer
Redacta:

Hola
-b                              # deshacer otra vez
Redacta:

                                # texto vacío (versión inicial)
-b
No se puede retroceder.         # ya no hay más versiones atrás
-u                              # rehacer
Redacta:

Hola
```

## Características

- Crear, cargar, eliminar y duplicar textos desde un menú numerado.
- Historial de versiones por texto, con **deshacer (`-b`) y rehacer (`-u`)** ilimitados.
- Lista de textos **ordenada alfabéticamente** por nombre.
- Cada texto guarda su fecha de creación.
- Al duplicar un texto, la copia conserva todo el historial del original y se llama `nombre(1)`.

## Comandos

### Menú principal

| Opción | Acción |
|:------:|--------|
| `1` | Crear un texto nuevo (pide el nombre y luego el contenido) |
| `2` | Cargar un texto existente para seguir escribiendo o navegar su historial |
| `3` | Eliminar un texto |
| `4` | Duplicar un texto (con todo su historial) |
| `5` | Cerrar el programa |

### Dentro de la redacción

| Entrada | Efecto |
|---------|--------|
| *cualquier texto* | Se **agrega al final** del texto actual (sin salto de línea) y se guarda como una versión nueva |
| `-b` | Vuelve a la versión anterior. Si no hay, muestra `No se puede retroceder.` |
| `-u` | Avanza a la versión siguiente. Si no hay, muestra `No se puede recuperar mas.` |
| *Enter vacío* | Termina la edición y vuelve al menú |

Se pueden encadenar varios `-b` y `-u` seguidos antes de escribir texto nuevo o salir.

## Cómo funciona

Cada texto guarda su historial en una **pila de `String`** (`guardado`): cada elemento es una versión completa del texto y la cima es la versión actual. Para el rehacer se usa una segunda pila temporal (`pila2`) mientras dura la edición.

| Acción | `guardado` (cima a la derecha) | `pila2` (rehacer) |
|--------|--------------------------------|-------------------|
| Estado inicial | `""`, `"Hola"`, `"Hola mundo"` | vacía |
| `-b` | `""`, `"Hola"` | `"Hola mundo"` |
| `-b` | `""` | `"Hola mundo"`, `"Hola"` |
| `-u` | `""`, `"Hola"` | `"Hola mundo"` |

- **`-b`** desapila de `guardado` y apila en `pila2`.
- **`-u`** desapila de `pila2` y apila en `guardado`.
- **Escribir texto nuevo** apila la nueva versión en `guardado`.

Todas las operaciones de la pila (`apilar`, `desapilar`, `estaVacia`) son **O(1)**, porque la pila se implementa con nodos enlazados y solo toca la cima.

Los textos se guardan en una **lista doblemente enlazada ordenada**. Al buscar un texto por posición, se recorre desde la cabeza o desde el último nodo, según cuál quede más cerca.

## Requisitos

- **JDK 21** o superior (el proyecto de NetBeans está configurado con `javac.source=21`).

## Instalación y ejecución

```bash
git clone https://github.com/gonzalo-28/EditorDeTextoEnConsola.git
cd EditorDeTextoEnConsola
```

### Desde la terminal

Linux / macOS:

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out test.Testeo
```

Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp out test.Testeo
```

### Desde VS Code

1. Instala la extensión **Extension Pack for Java**.
2. Abre la carpeta del proyecto y ubica `src/test/Testeo.java`.
3. Pulsa **Run Java** sobre el `main`.

### Desde NetBeans

Abre la carpeta como proyecto (incluye `build.xml` y `nbproject/`) y ejecuta `Testeo` como clase principal.

> El punto de entrada del programa es `test.Testeo` (`src/test/Testeo.java`).

## Estructura del proyecto

```text
src/
├── test/
│   └── Testeo.java            # main: bucle del menú principal
├── programa/
│   ├── Menu.java              # imprime el menú
│   ├── LlamadaOpciones.java   # redirige la opción elegida
│   ├── Redaccion.java         # edición de texto y comandos -b / -u
│   └── opciones/
│       ├── Crear.java
│       ├── Cargar.java
│       ├── Eliminar.java
│       ├── Duplicar.java
│       └── Mostrar.java       # lista los textos y pide cuál elegir
└── tda/                       # estructuras de datos propias
    ├── Pila.java              # pila genérica con nodos enlazados
    ├── metodosPila.java       # utilidades: cima, copiar, only
    ├── Nodo.java
    ├── NodoDoble.java
    ├── ListaDobleEnlazada.java
    └── texto/
        └── Texto.java         # nombre, fechas e historial (pila)
```

## Limitaciones y mejoras futuras

- [ ] **Guardar en disco:** hoy los textos viven solo en memoria y se pierden al cerrar el programa.
- [ ] **Saltos de línea:** cada entrada se concatena al final sin salto de línea.
- [ ] **Enter sin texto:** al cargar un texto y pulsar Enter sin escribir nada se guarda una versión idéntica a la actual, por lo que el siguiente `-b` parece no hacer nada.
- [ ] **Fecha de modificación:** actualizarla en cada cambio (hoy solo se fija al crear).
- [ ] **Historial más liviano:** guardar solo las diferencias entre versiones en lugar del texto completo.
- [ ] **Pruebas automatizadas:** agregar pruebas unitarias para `Pila` y `ListaDobleEnlazada`.

## Autor

**Gonzalo**: [@gonzalo-28](https://github.com/gonzalo-28)
