package clases;

import java.util.ArrayList;
import java.util.HashMap;

import Implementacion.Juego;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.shape.Rectangle;

public class JugadorAnimado extends ObjetoJuego {
    protected int vidas;
    private int puntaje;

    private HashMap<String, Animacion> animaciones;
    private int xImagen;
    private int yImagen;
    private int anchoImagen;
    private int altoImagen;
    private String animacionActual;

    public JugadorAnimado(int x, int y, String nombreImagen, int velocidad, int vidas, String animacionActual,
            int puntaje) {
        super(x, y, nombreImagen, velocidad);

        this.vidas = vidas;
        this.puntaje = puntaje;
        this.animacionActual = animacionActual;

        this.ancho = 42;
        this.alto = 52;

        this.animaciones = new HashMap<>();
        inicializarAnimaciones();

        Rectangle frameInicial = animaciones.get(animacionActual).getCoordenadas()[0];
        this.xImagen = (int) frameInicial.getX();
        this.yImagen = (int) frameInicial.getY();
        this.anchoImagen = (int) frameInicial.getWidth();
        this.altoImagen = (int) frameInicial.getHeight();
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public String getAnimacionActual() {
        return animacionActual;
    }

    public void setAnimacionActual(String animacionActual) {
        if (animaciones.containsKey(animacionActual)) {
            this.animacionActual = animacionActual;
        }
    }

    public int getVidas() {
        return vidas;
    }

    public void setVidas(int vidas) {
        this.vidas = vidas;
    }

    public void inicializarAnimaciones() {
        Rectangle[] coordenadasCaminar = {
                new Rectangle(0, 52, 42, 52),
                new Rectangle(168, 52, 42, 52),
                new Rectangle(42, 52, 42, 52),
                new Rectangle(210, 52, 42, 52),
                new Rectangle(84, 52, 42, 52),
                new Rectangle(252, 52, 42, 52),
                new Rectangle(126, 52, 42, 52),
                new Rectangle(294, 52, 42, 52),
        };
        Animacion animacionCaminar = new Animacion(0.50, coordenadasCaminar);
        animaciones.put("caminar", animacionCaminar);

        Rectangle[] coordenadasCorrer = {
                new Rectangle(0, 52, 42, 52),
                new Rectangle(168, 52, 42, 52),
                new Rectangle(42, 52, 42, 52),
                new Rectangle(210, 52, 42, 52),
                new Rectangle(84, 52, 42, 52),
                new Rectangle(252, 52, 42, 52),
                new Rectangle(126, 52, 42, 52),
                new Rectangle(294, 52, 42, 52),
        };
        Animacion animacionCorrer = new Animacion(0.20, coordenadasCorrer);
        animaciones.put("correr", animacionCorrer);

        Rectangle[] coordenadasDescanso = {
                new Rectangle(0, 0, 42, 52),
        };
        Animacion animacionDescanso = new Animacion(0.50, coordenadasDescanso);
        animaciones.put("descanso", animacionDescanso);

        Rectangle[] coordenadasDiagonalDerechaArriba = {
                new Rectangle(0, 208, 42, 52),
                new Rectangle(42, 208, 42, 52),
                new Rectangle(84, 208, 42, 52)
        };
        Animacion animacionDiagonalDerechaArriba = new Animacion(0.50, coordenadasDiagonalDerechaArriba);
        animaciones.put("diagonalDerechaArriba", animacionDiagonalDerechaArriba);

        Rectangle[] coordenadasDiagonalDerechaAbajo = {
                new Rectangle(0, 312, 42, 52),
                new Rectangle(42, 312, 42, 52),
                new Rectangle(84, 312, 42, 52)
        };
        Animacion animacionDiagonalDerechaAbajo = new Animacion(0.50, coordenadasDiagonalDerechaAbajo);
        animaciones.put("diagonalDerechaAbajo", animacionDiagonalDerechaAbajo);

        Rectangle[] coordenadasDiagonalIzquierdaArriba = {
                new Rectangle(0, 156, 42, 52),
                new Rectangle(42, 156, 42, 52),
                new Rectangle(84, 156, 42, 52)
        };
        Animacion animacionDiagonalIzquierdaArriba = new Animacion(0.50, coordenadasDiagonalIzquierdaArriba);
        animaciones.put("diagonalIzquierdaArriba", animacionDiagonalIzquierdaArriba);

        Rectangle[] coordenadasDiagonalIzquierdaAbajo = {
                new Rectangle(0, 260, 42, 52),
                new Rectangle(42, 260, 42, 52),
                new Rectangle(84, 260, 42, 52)
        };
        Animacion animacionDiagonalIzquierdaAbajo = new Animacion(0.50, coordenadasDiagonalIzquierdaAbajo);
        animaciones.put("diagonalIzquierdaAbajo", animacionDiagonalIzquierdaAbajo);

        Rectangle[] coordenadasCaminarAbajo = {
                new Rectangle(0, 104, 42, 52),
                new Rectangle(168, 104, 42, 52),
                new Rectangle(42, 104, 42, 52),
                new Rectangle(210, 104, 42, 52),
                new Rectangle(84, 104, 42, 52),
                new Rectangle(252, 104, 42, 52),
                new Rectangle(126, 104, 42, 52),
                new Rectangle(294, 104, 42, 52),
        };
        Animacion animacionCaminarAbajo = new Animacion(0.50, coordenadasCaminarAbajo);
        animaciones.put("caminarabajo", animacionCaminarAbajo);
    }

    public void calcularFrame(double t) {
        Rectangle coordenadas = animaciones.get(animacionActual).calcularFrame(t);
        this.xImagen = (int) coordenadas.getX();
        this.yImagen = (int) coordenadas.getY();
        this.anchoImagen = (int) coordenadas.getWidth();
        this.altoImagen = (int) coordenadas.getHeight();
    }

    public Rectangle obtenerRectangulo() {
        return new Rectangle(x + 8, y + 10, 26, 34);
    }

    @Override
    public void pintar(GraphicsContext graficos) {
        graficos.drawImage(
                Juego.imagenes.get(nombreImagen),
                xImagen, yImagen,
                anchoImagen, altoImagen,
                x, y,
                ancho, alto);
    }

    @Override
    public void mover() {
        if (Juego.izquierda) {
            x -= velocidad;
        }

        if (Juego.derecha) {
            x += velocidad;
        }

        if (Juego.abajo) {
            y += velocidad;
        }

        // CAMBIO: quitar la condición de mapaTerminado
        if (Juego.arriba) {
            y -= velocidad;
        }

        // Límites horizontales
        if (x < 0)
            x = 0;
        if (x > 500 - ancho)
            x = 500 - ancho;

        // Límites verticales
        if (y < 140)
            y = 140;
        if (y > 280)
            y = 280;
    }

    public void verificarColisiones(Item item) {
        if (!item.isCapturado()
                && this.obtenerRectangulo().getBoundsInLocal()
                        .intersects(item.obtenerRectangulo().getBoundsInLocal())) {

            if (item.getTipo().equals("vida")) {
                this.vidas += item.getValor();
            } else if (item.getTipo().equals("estrella")) {
                this.puntaje += item.getValor() + 15;
            }

            item.setCapturado(true);
        }
    }

    public boolean colisionConTile(ArrayList<Tile> tiles) {
        for (Tile tile : tiles) {
            if (tile.esTileObstaculo()) {
                if (this.obtenerRectangulo().getBoundsInLocal()
                        .intersects(tile.obtenerRectangulo().getBoundsInLocal())) {
                    return true;
                }
            }
        }
        return false;
    }
}