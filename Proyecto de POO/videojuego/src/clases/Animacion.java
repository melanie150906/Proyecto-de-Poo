package clases;

import javafx.scene.shape.Rectangle;

public class Animacion {
    private double duracion;
    private Rectangle[] coordenadas;

    public Animacion(double duracion, Rectangle[] coordenadas) {
        this.duracion = duracion;
        this.coordenadas = coordenadas;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) {
        this.duracion = duracion;
    }

    public Rectangle[] getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(Rectangle[] coordenadas) {
        this.coordenadas = coordenadas;
    }

    public Rectangle calcularFrame(double t) {
        int cantidadFrames = coordenadas.length;
        int frameActual = (int) ((t / duracion) % cantidadFrames);
        return coordenadas[frameActual];
    }
}