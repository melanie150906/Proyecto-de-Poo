package clases;

import Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.HashMap;

public abstract class Enemigo extends ObjetoJuego {

    protected int vidas;
    protected boolean activo;
    protected boolean detectado;
    protected int rangoDeteccion;

    protected HashMap<String, Animacion> animaciones;
    protected String animacionActual;
    protected Rectangle coordenadasActuales;

    public Enemigo(int x, int y, String nombreImagen, int velocidad, int vidas) {
        super(x, y, nombreImagen, velocidad);
        this.vidas = vidas;
        this.activo = true;
        this.detectado = false;
        this.rangoDeteccion = 180;

        this.ancho = 42;
        this.alto = 52;

        animaciones = new HashMap<>();
        inicializarAnimaciones();

        animacionActual = "caminar";
        coordenadasActuales = animaciones.get(animacionActual).getCoordenadas()[0];
    }

    public abstract void inicializarAnimaciones();

    public void calcularFrame(double t) {
        coordenadasActuales = animaciones.get(animacionActual).calcularFrame(t);
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x + 8, y + 10, 26, 34);
    }

    public boolean colisionConJugador(JugadorAnimado jugador) {
        return activo && obtenerRectangulo().intersects(jugador.obtenerRectangulo().getBoundsInLocal());
    }

    public boolean estaEnPantalla() {
        return y + alto >= 0 && y <= 384 && x + ancho >= 0 && x <= 500;
    }

    public void detectarJugador(JugadorAnimado jugador) {
        if (!activo || detectado) {
            return;
        }

        double centroXEnemigo = x + ancho / 2.0;
        double centroYEnemigo = y + alto / 2.0;

        double centroXJugador = jugador.getX() + 42 / 2.0;
        double centroYJugador = jugador.getY() + 52 / 2.0;

        double dx = centroXJugador - centroXEnemigo;
        double dy = centroYJugador - centroYEnemigo;
        double distancia = Math.sqrt(dx * dx + dy * dy);

        if (distancia <= rangoDeteccion && estaEnPantalla()) {
            detectado = true;
        }
    }

    public boolean colisionConTile(ArrayList<Tile> tiles) {
        for (Tile tile : tiles) {
            if (tile.esTileObstaculo()) {
                if (obtenerRectangulo().intersects(tile.obtenerRectangulo().getBoundsInLocal())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void seguirJugador(JugadorAnimado jugador, ArrayList<Tile> tiles) {
        if (!activo || !detectado) {
            return;
        }

        int xAnterior = x;
        int yAnterior = y;

        int centroXEnemigo = x + ancho / 2;
        int centroYEnemigo = y + alto / 2;

        int centroXJugador = jugador.getX() + 21;
        int centroYJugador = jugador.getY() + 26;

        int dx = centroXJugador - centroXEnemigo;
        int dy = centroYJugador - centroYEnemigo;

        if (Math.abs(dx) > Math.abs(dy)) {
            if (dx < 0) {
                x -= velocidad;
            } else if (dx > 0) {
                x += velocidad;
            }

            if (colisionConTile(tiles)) {
                x = xAnterior;
            } else {
                return;
            }

            if (dy < 0) {
                y -= velocidad;
            } else if (dy > 0) {
                y += velocidad;
            }

            if (colisionConTile(tiles)) {
                y = yAnterior;
            }
        } else {
            if (dy < 0) {
                y -= velocidad;
            } else if (dy > 0) {
                y += velocidad;
            }

            if (colisionConTile(tiles)) {
                y = yAnterior;
            } else {
                return;
            }

            if (dx < 0) {
                x -= velocidad;
            } else if (dx > 0) {
                x += velocidad;
            }

            if (colisionConTile(tiles)) {
                x = xAnterior;
            }
        }
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        if (!activo) {
            return;
        }

        graficos.drawImage(
                Juego.imagenes.get(nombreImagen),
                coordenadasActuales.getX(),
                coordenadasActuales.getY(),
                coordenadasActuales.getWidth(),
                coordenadasActuales.getHeight(),
                x,
                y,
                ancho,
                alto);
    }

    @Override
    public void mover() {
        if (!activo) {
            return;
        }

        if (!Juego.mapaTerminado && Juego.arriba) {
            y += 8;
        }
    }

    public boolean isActivo() {
        return activo;
    }

    public void recibirDaño(int daño) {
        vidas -= daño;

        if (vidas <= 0) {
            activo = false;
        }
    }
}