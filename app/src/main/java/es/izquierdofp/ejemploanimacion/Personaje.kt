package es.izquierdofp.ejemploanimacion

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.RectF

/**
 * Clase de personaje que anda a izquierda y derecha
 */
class Personaje(context: Context) {
    // Estados posibles
    enum class Estado {
        ANDANDO_IZQ, ANDANDO_DER, PARADO
    }
    var rect: RectF     // Rectángulo del personaje
    val pasosDerecha: List<Bitmap>   // Lista de bitmaps para andar hacia la derecha
    val pasosIzquierda: List<Bitmap> // Lista de bitmaps para andar hacia la izquierda
    val bitmapParado: Bitmap         // Bitmap de personaje parado
    var estado: Estado  // Estado actual
    var paso: Int       // Paso actual (nº de bitmap a mostrar)
    val dx = 20f        // Distancia recorrida en un paso
    init {
        rect = RectF(0f,0f,96f,128f) // Todos los bitmaps tienen tamaño 96x128
        // Cargamos los bitmaps del personaje andando hacia la derecha
        pasosDerecha = listOf(
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk0),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk1),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk2),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk3),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk4),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk5),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk6),
            BitmapFactory.decodeResource(context.resources, R.drawable.character_walk7),
        )
        // Los bitmaps andando a la izquierda los obtenemos haciendo flip de los anteriores
        val flipH = Matrix().apply {
            setScale(-1f, 1f)
        }
        pasosIzquierda = pasosDerecha.map { bmp ->
            Bitmap.createBitmap(bmp, 0, 0, bmp.width, bmp.height,
                flipH, false)
        }
        // Carga bitmap parado
        bitmapParado = BitmapFactory.decodeResource(context.resources,
            R.drawable.character_idle)
        estado = Estado.PARADO  // Estado inicial parado
        paso = 0
    }

    // Función para cambiar el estado, reinicia el paso actual a 0
    fun cambiarEstado(estado: Estado) {
        this.estado = estado
        paso = 0
    }

    // Según el estado, obtiene el siguiente paso y desplaza el personaje
    fun update(width: Int) {
        when (estado) {
            Estado.ANDANDO_DER -> {
                paso = (paso + 1) % pasosDerecha.size // Siguiente paso (entre 0 y 7)
                rect.offset(dx, 0f)  // Desplaza el personaje a la derecha
                if (rect.right > width) {  // Si se pasa del borde, corrige posición
                    rect.offsetTo(width.toFloat() - rect.width(), rect.top)
                }
            }
            Estado.ANDANDO_IZQ -> { // Lo mismo hacia la izquierda
                paso = (paso + 1) % pasosIzquierda.size
                rect.offset(-dx, 0f) // Pero en negativo
                if (rect.left < 0) {
                    rect.offsetTo(0f, rect.top)
                }
            }
            Estado.PARADO -> {
                // Si el personaje está parado, no cambia nada
            }
        }
    }

    // Dibuja el bitmap correspondiente
    fun draw(canvas: Canvas) {
        // Obtiene el bitmap según el estado y el paso
        val bmp = when (estado) {
            Estado.ANDANDO_DER -> pasosDerecha[paso]
            Estado.ANDANDO_IZQ -> pasosIzquierda[paso]
            Estado.PARADO -> bitmapParado
        }
        // Dibuja el bitmap en la posición del personaje
        // (el primer Rect es null para que dibuje todo el bitmap)
        canvas.drawBitmap(bmp, null, rect, null)
    }
}
