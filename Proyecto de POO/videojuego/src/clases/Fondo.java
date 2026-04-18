package clases;

import Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;

public class Fondo extends ObjetoJuego {
    private String nombreImagen2;
    private int y2;

    public Fondo(int x, int y, String nombreImagen, String nombreImagen2, int velocidad) {
        super(x, y, nombreImagen, velocidad);
        this.nombreImagen2 = nombreImagen2;
        this.ancho = (int) Juego.imagenes.get(nombreImagen).getWidth();
        this.alto = (int) Juego.imagenes.get(nombreImagen).getHeight();
        this.y2 = y - alto;
    }

    public int getY2() {
        return y2;
    }

    public void setY2(int y2) {
        this.y2 = y2;
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y);
        graficos.drawImage(Juego.imagenes.get(nombreImagen2), x, y2);
    }

    @Override
    public void mover() {
        if (Juego.mapaTerminado) {
            return;
        }

        if (Juego.arriba) {
            y += velocidad;
            y2 += velocidad;
        }

        if (y >= alto) {
            y = y2 - alto;
        }

        if (y2 >= alto) {
            y2 = y - alto;
        }
    }
}
