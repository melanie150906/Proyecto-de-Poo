package clases;

public class TopPuntuaciones {
    private String nombre;
    private int puntos;

    public TopPuntuaciones(String nombre, int puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }
}