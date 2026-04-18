package clases;

import javafx.scene.shape.Rectangle;

public class Perro extends Enemigo {

    public Perro(int x, int y) {
        super(x, y, "perro", 1, 1);
        this.rangoDeteccion = 220;
    }

    @Override
    public void inicializarAnimaciones() {
        Rectangle[] frames = {
                new Rectangle(0, 0, 42, 52),
                new Rectangle(42, 0, 42, 52),
                new Rectangle(84, 0, 42, 52)
        };

        Animacion caminar = new Animacion(0.18, frames);
        animaciones.put("caminar", caminar);
    }
}