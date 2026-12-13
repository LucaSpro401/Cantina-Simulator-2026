# Cantina Simulator 2026

## Descripción

**Cantina Simulator 2026** es un videojuego 2D de gestión y simulación ambientado en la cantina de una escuela técnica. El jugador debe administrar sus recursos, atender a los clientes, preparar productos y tomar decisiones para mantener el funcionamiento de la cantina.

El juego combina elementos de los géneros *cozy game*, *tycoon* y simulación económica, ofreciendo una experiencia en la que es necesario equilibrar el dinero disponible, el stock de productos y las necesidades del personaje.

## Integrante

- Luca Sprovieri

## Tecnologías Utilizadas

- **Lenguaje:** Java 21 LTS
- **Framework:** libGDX 1.14.2
- **Herramienta de construcción:** Gradle 9.6.1
- **IDE utilizado:** IntelliJ IDEA
- **Plataforma objetivo:** Desktop (LWJGL3)

## Cómo Ejecutar el Proyecto

### Requisitos previos

- JDK 21 instalado.
- Git.
- IntelliJ IDEA (recomendado).

### Clonación del repositorio

1. Ingresar al repositorio en GitHub.
2. Hacer clic en el botón **Code**.
3. Copiar la URL del repositorio.
4. Abrir una terminal o Git Bash.
5. Ejecutar el siguiente comando:

```bash
git clone https://github.com/LucaSpro401/Cantina-Simulator-2026.git
```

6. Ingresar a la carpeta del proyecto:

```bash
cd Cantina-Simulator-2026
```

### Importar y ejecutar el proyecto

1. Abrir IntelliJ IDEA.
2. Seleccionar la opción para abrir un proyecto existente.
3. Elegir la carpeta del proyecto clonado.
4. Esperar a que Gradle descargue las dependencias necesarias.
5. Ejecutar la clase `Lwjgl3Launcher`, ubicada en el módulo `lwjgl3`.

También es posible ejecutar el proyecto desde una terminal:

**Windows:**

```bash
gradlew.bat lwjgl3:run
```

**Linux / macOS:**

```bash
./gradlew lwjgl3:run
```

## Características Implementadas

- Menú principal con opciones para iniciar una partida, acceder a los ajustes y salir del juego.
- Sistema de atención de clientes con diálogos y diferentes opciones de conversación.
- Dos clientes implementados: Steven y Eshak.
- Sistema de pedidos de productos.
- Preparación de panchos mediante una mecánica de cocina.
- Posibilidad de entregar productos a los clientes y completar sus pedidos.
- Sistema de dinero y administración de stock.
- Computadora interactiva para consultar el dinero disponible y comprar stock de panchos.
- Sistema de hambre que disminuye durante la partida.
- Posibilidad de consumir un pancho del stock para recuperar hambre.
- Condición de derrota al llegar a cero de hambre, mostrando una pantalla específica.
- Pantalla de introducción de día y pantalla de finalización.
- Menú de pausa con posibilidad de continuar o volver al menú principal.
- Pantalla de cocina con elementos interactivos.
- Animación de fuego mediante spritesheet.
- HUD con información relevante, como dinero, hambre, infracciones y stock.
- Sistema de movimiento entre los distintos sectores de la cantina mediante las flechas del teclado.
- Música de fondo y efectos de sonido.
- Menú de ajustes para modificar el volumen de la música y poner pantalla completa.

## Controles

- **Flechas del teclado:** movimiento e interacción con los distintos sectores del juego.
- **ESPACIO:** avanzar en los diálogos y confirmar acciones según la pantalla.
- **ESC:** abrir el menú de pausa.
- **Mouse:** seleccionar opciones e interactuar con los elementos de las interfaces.
- **ESPACIO en la pantalla de derrota:** volver al menú principal.

## Estado Actual del Proyecto

El proyecto se encuentra en una etapa de prototipo jugable. Actualmente, se permite iniciar una partida, atender clientes, recibir pedidos, preparar y entregar productos, administrar el dinero y el stock disponible, y controlar el nivel de hambre del personaje. Además, se implementaron diferentes pantallas, como el menú principal, la cocina, la computadora, los ajustes, la pausa y la pantalla de derrota. También se incorporaron elementos interactivos, animaciones, música y efectos de sonido.

## Enlace a la Wiki del Proyecto

https://github.com/LucaSpro401/Cantina-Simulator-2026/wiki/INFORMACION

## Enlace al video de la segunda preentrega

https://www.youtube.com/watch?v=UL-WYDgwjmE
