package es.izquierdofp.ejemploanimacion

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.Log
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.SurfaceView

class JuegoAndar(context: Context): SurfaceView(context), SurfaceHolder.Callback, Runnable {
    var thread: Thread? = null
    @Volatile
    var jugando: Boolean = false
    var suelo: RectF = RectF(0f, 0f, 0f, 0f)
    lateinit var personaje: Personaje
    val pincelSuelo = Paint().apply { color = Color.GREEN }
    val colorFondo = Color.CYAN
    val fps = 30
    val tiempoFrame = 1000L / fps

    override fun run() {
        while (jugando) {
            val start = System.currentTimeMillis()
            update()
            draw()
            val time = System.currentTimeMillis() - start
            if (time < tiempoFrame) {
                Thread.sleep(tiempoFrame - time)
            }
        }
    }

    fun iniciarJuego() {
        if (!jugando) {
            personaje = Personaje(context)
            // El suelo ocupa la mitad inferior de la pantalla (menos medio personaje)
            suelo = RectF(0f, (height + personaje.rect.height()) / 2,
                width.toFloat(), height.toFloat())
            // Colocamos el personaje centrado horizontalmente y encima del suelo
            personaje.rect.offsetTo(
                (width - personaje.rect.width()) / 2,
                suelo.top - personaje.rect.height()
            )
            thread = Thread(this)
            jugando = true
            thread?.start()
        }
    }
    fun pararJuego() {
        if (jugando) {
            jugando = false
            thread?.join()
        }
    }
    fun update() {
        personaje.update(width)
    }

    fun draw() {
        if (holder.surface.isValid) {
            val canvas = holder.lockHardwareCanvas()
            canvas.drawColor(colorFondo)
            canvas.drawRect(suelo, pincelSuelo)
            personaje.draw(canvas)
            holder.unlockCanvasAndPost(canvas)
        }
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (event?.action == MotionEvent.ACTION_DOWN) {
            if (event.x < width / 2) {
                // Al pulsar en la mitad izquierda de la pantalla, anda hacia la izquierda
                personaje.cambiarEstado(Personaje.Estado.ANDANDO_IZQ)
            }
            else {
                // Al pulsar en la mitad derecha, anda hacia la derecha
                personaje.cambiarEstado(Personaje.Estado.ANDANDO_DER)
            }
            return true
        }
        if (event?.action == MotionEvent.ACTION_UP) {
            // Al levantar el dedo, se para
            personaje.cambiarEstado(Personaje.Estado.PARADO)
            return true
        }
        return false
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        iniciarJuego()
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        pararJuego()
    }


}