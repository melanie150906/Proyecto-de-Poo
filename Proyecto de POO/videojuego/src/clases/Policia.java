package clases;

import javafx.scene.shape.Rectangle;

public class Policia extends Enemigo {

    public Policia(int x, int y) {
        super(x, y, "policia", 1, 3);
        this.rangoDeteccion = 250;
    }

    @Override
    public void inicializarAnimaciones() {
        Rectangle[] frames = {
                new Rectangle(0, 0, 42, 52),
                new Rectangle(42, 0, 42, 52),
                new Rectangle(84, 0, 42, 52),
                new Rectangle(126, 0, 42, 52)
        };

        Animacion caminar = new Animacion(0.22, frames);
        animaciones.put("caminar", caminar);
    }
}