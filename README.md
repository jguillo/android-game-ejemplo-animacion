# Ejemplo de animación de personaje en juegos 2D Android

Pequeño juego 2D de Android que ilustra la animación de personajes.

* Personaje.kt: Clase de personaje que carga los sprites, define los estados del personaje y tiene la lógica de actualización y dibujo del personaje en cada frame
* JuegoAndar.kt: SurfaceView que implementa el juego, con un game loop corriendo en un thread dedicado. Carga el personaje y dibuja un fondo (cielo y suelo).
* MainActivity.kt: Clase de actividad, carga JuegoAndar como vista principal y fuerza la orientación landscape

## Créditos:
Recursos gráficos: Toon Characters de Kenney https://kenney.nl/assets/toon-characters
