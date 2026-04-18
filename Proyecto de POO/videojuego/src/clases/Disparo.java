package clases;

import javafx.scene.canvas.GraphicsContext;

public class Disparo extends ObjetoJuego {

    private boolean activo = true;

    public Disparo(int x, int y) {
        super(x, y, "disparo", 8);

        this.ancho = 25;
        this.alto = 45;
    }

    public void mover() {
        y -= velocidad;
        if (y + alto < 0) {
            activo = false;
        }
    }

    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
                Implementacion.Juego.imagenes.get(nombreImagen),
                x,
                y,
                ancho,
                alto);
    }

    public boolean isActivo() {
        return activo;
    }

    public void desactivar() {
        activo = false;
    }

    public boolean colisionaCon(Enemigo enemigo) {
        return x < enemigo.getX() + enemigo.getAncho() &&
                x + ancho > enemigo.getX() &&
                y < enemigo.getY() + enemigo.getAlto() &&
                y + alto > enemigo.getY();
    }
}