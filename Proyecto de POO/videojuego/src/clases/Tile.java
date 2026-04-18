package clases;

import Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class Tile extends ObjetoJuego {
    private int xDentroImagen;
    private int yDentroImagen;
    private int tipoTile;

    public Tile(int tipoTile, int x, int y, String nombreImagen, int velocidad, int ancho, int alto) {
        super(x, y, nombreImagen, velocidad);
        this.tipoTile = tipoTile;
        this.ancho = ancho;
        this.alto = alto;

        int indice = tipoTile - 1;
        this.xDentroImagen = (indice % 8) * 64;
        this.yDentroImagen = (indice / 8) * 64;
    }

    public int getTipoTile() {
        return tipoTile;
    }

    public boolean esTileObstaculo() {
        return tipoTile != 21 && tipoTile != 46 && tipoTile != 53;
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x, y, ancho, alto);
    }

    public int getxDentroImagen() {
        return xDentroImagen;
    }

    public int getyDentroImagen() {
        return yDentroImagen;
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
                Juego.imagenes.get(nombreImagen),
                xDentroImagen,
                yDentroImagen,
                ancho,
                alto,
                x,
                y,
                ancho,
                alto);
    }

    @Override
    public void mover() {
        if (!Juego.mapaTerminado && Juego.arriba) {
            y += velocidad;
        }
    }
}