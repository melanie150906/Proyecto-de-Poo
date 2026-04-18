package clases;

import Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Item extends ObjetoJuego {
    private String tipo;
    private int valor;
    private boolean capturado;

    public Item(int x, int y, String nombreImagen, int velocidad, String tipo, int valor) {
        super(x, y, nombreImagen, velocidad);
        this.tipo = tipo;
        this.valor = valor;
        this.capturado = false;
        this.ancho = 16;
        this.alto = 16;
    }

    public String getTipo() {
        return tipo;
    }

    public int getValor() {
        return valor;
    }

    public boolean isCapturado() {
        return capturado;
    }

    public void setCapturado(boolean capturado) {
        this.capturado = capturado;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        if (!capturado) {
            graficos.drawImage(Juego.imagenes.get(nombreImagen), x, y, ancho, alto);
        }
    }

    @Override
    public void mover() {
        if (!Juego.mapaTerminado && Juego.arriba) {
            y += velocidad;
        }
    }
}