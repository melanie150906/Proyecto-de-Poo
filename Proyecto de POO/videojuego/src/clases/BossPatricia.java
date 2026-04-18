package clases;

import javafx.scene.shape.Rectangle;

public class BossPatricia extends Enemigo {

    public BossPatricia(int x, int y) {
        super(x, y, "patricia", 1, 5);
        this.rangoDeteccion = 240;
    }

    @Override
    public void inicializarAnimaciones() {
        Rectangle[] frames = {
                new Rectangle(0, 0, 42, 52),
                new Rectangle(42, 0, 42, 52),
                new Rectangle(84, 0, 42, 52)
        };

        Animacion caminar = new Animacion(0.20, frames);
        animaciones.put("caminar", caminar);
    }
}