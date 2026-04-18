package Implementacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import clases.BossPatricia;
import clases.Disparo;
import clases.Enemigo;
import clases.Fondo;
import clases.Item;
import clases.JugadorAnimado;
import clases.Perro;
import clases.Policia;
import clases.Tile;
import clases.TopPuntuacionesArchivo;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class Juego extends Application {
    private GraphicsContext graficos;
    private Group root;
    private Scene escena;
    private Canvas lienzo;
    private Stage ventanaPrincipal;

    private JugadorAnimado jugadorAnimado;
    private Fondo fondo;

    private ArrayList<Tile> tiles;
    private ArrayList<Item> items;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<Disparo> disparos;

    public static boolean arriba, abajo, izquierda, derecha;
    public static boolean mapaTerminado = false;
    public static HashMap<String, Image> imagenes;

    public boolean enInicio = true;
    public boolean enInstrucciones = false;
    public boolean gameOver = false;
    public boolean gano = false;

    private int tileMap[][] = {
            { 51, 51, 51, 26, 26, 51, 51, 51 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 25, 7, 0, 0, 0, 0, 7, 27 },
            { 51, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 0, 0, 0, 0, 7, 27 },
            { 41, 7, 7, 0, 0, 7, 7, 27 },
            { 25, 25, 25, 0, 0, 27, 27, 27 },

            { 22, 22, 23, 0, 0, 7, 7, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 37, 46, 0, 0, 0, 0, 0, 7 },
            { 37, 46, 0, 0, 0, 0, 0, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 37, 37, 0, 0, 0, 0, 0, 7 },
            { 38, 38, 38, 38, 38, 37, 0, 7 },

            { 38, 0, 0, 0, 0, 0, 0, 0 },
            { 38, 0, 38, 38, 38, 38, 38, 0 },
            { 38, 0, 38, 0, 0, 0, 38, 0 },
            { 38, 0, 38, 0, 38, 0, 38, 0 },
            { 38, 0, 0, 0, 38, 0, 0, 0 },
            { 0, 0, 38, 38, 38, 38, 38, 38 },

            { 0, 0, 38, 38, 38, 38, 7, 46 },
            { 22, 0, 0, 0, 40, 47, 7, 27 },
            { 22, 0, 0, 0, 0, 48, 7, 40 },
            { 22, 40, 0, 0, 0, 0, 7, 43 },
            { 22, 40, 0, 0, 0, 0, 7, 33 },
            { 22, 22, 0, 0, 0, 38, 7, 51 },
            { 22, 22, 0, 0, 0, 0, 7, 51 },
            { 22, 22, 0, 0, 0, 0, 7, 27 },

            { 42, 22, 22, 22, 46, 7, 7, 7 },
            { 25, 21, 0, 0, 0, 0, 7, 55 },
            { 25, 21, 58, 58, 58, 58, 7, 63 },
            { 25, 21, 53, 0, 0, 0, 7, 27 },
            { 26, 22, 61, 0, 0, 0, 7, 7 },
            { 26, 48, 37, 0, 0, 0, 56, 7 },

            { 22, 37, 37, 48, 0, 0, 64, 7 },
            { 29, 30, 29, 30, 29, 0, 0, 7 },
            { 0, 0, 0, 0, 53, 0, 0, 0 },
            { 28, 44, 44, 42, 61, 0, 40, 7 },
            { 25, 7, 7, 7, 23, 0, 38, 7 },
            { 22, 7, 51, 51, 52, 0, 46, 7 },

            { 22, 7, 51, 52, 49, 0, 0, 0 },
            { 34, 7, 0, 0, 0, 0, 30, 27 },
            { 22, 7, 0, 0, 0, 0, 7, 48 },
            { 35, 7, 0, 0, 0, 0, 7, 48 },
            { 27, 7, 0, 0, 0, 0, 7, 33 },
            { 28, 7, 0, 0, 0, 0, 7, 51 }
    };

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage ventana) {
        this.ventanaPrincipal = ventana;
        inicializarComponentes();
        pintar();
        gestionEventos();

        ventana.setScene(escena);
        ventana.setTitle("Ecomoda Rush");
        ventana.show();

        lienzo.requestFocus();

        cicloJuego();
    }

    public void cicloJuego() {
        long tiempoInicial = System.nanoTime();

        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long tiempoActual) {
                double t = (tiempoActual - tiempoInicial) / 1_000_000_000.0;
                actualizarEstado(t);
                pintar();
            }
        };

        animationTimer.start();
    }

    public void actualizarEstado(double t) {
        if (enInicio || enInstrucciones || gameOver || gano) {
            return;
        }

        int xAnteriorJugador = jugadorAnimado.getX();
        int yAnteriorJugador = jugadorAnimado.getY();

        int yAnteriorFondo = fondo.getY();
        int y2AnteriorFondo = fondo.getY2();

        ArrayList<Integer> posicionesAnterioresYTiles = new ArrayList<>();
        for (Tile tile : tiles) {
            posicionesAnterioresYTiles.add(tile.getY());
        }

        ArrayList<Integer> posicionesAnterioresYItems = new ArrayList<>();
        for (Item item : items) {
            posicionesAnterioresYItems.add(item.getY());
        }

        ArrayList<Integer> posicionesAnterioresXEnemigos = new ArrayList<>();
        ArrayList<Integer> posicionesAnterioresYEnemigos = new ArrayList<>();
        for (Enemigo enemigo : enemigos) {
            posicionesAnterioresXEnemigos.add(enemigo.getX());
            posicionesAnterioresYEnemigos.add(enemigo.getY());
        }

        seleccionarAnimacionJugador();

        jugadorAnimado.calcularFrame(t);

        fondo.mover();

        for (Tile tile : tiles) {
            tile.mover();
        }

        for (Item item : items) {
            item.mover();
        }

        verificarFinMapa();

        if (mapaTerminado) {
            if (!gano) {
                TopPuntuacionesArchivo.registrarTopPuntuaciones(jugadorAnimado.getPuntaje());
                gano = true;
            }
            return;
        }

        for (Enemigo enemigo : enemigos) {
            enemigo.mover();
            enemigo.detectarJugador(jugadorAnimado);
            enemigo.seguirJugador(jugadorAnimado, tiles);
            enemigo.calcularFrame(t);
        }

        for (Disparo disparo : disparos) {
            disparo.mover();
        }

        for (Disparo disparo : disparos) {
            for (Enemigo enemigo : enemigos) {
                if (disparo.isActivo() && enemigo.isActivo() && disparo.colisionaCon(enemigo)) {
                    disparo.desactivar();
                    enemigo.recibirDaño(1);

                    if (!enemigo.isActivo()) {
                        if (enemigo instanceof Perro) {
                            jugadorAnimado.setPuntaje(jugadorAnimado.getPuntaje() + 20);
                        } else if (enemigo instanceof Policia) {
                            jugadorAnimado.setPuntaje(jugadorAnimado.getPuntaje() + 30);
                        } else if (enemigo instanceof BossPatricia) {
                            jugadorAnimado.setPuntaje(jugadorAnimado.getPuntaje() + 50);
                        }
                    }
                }
            }
        }

        for (Enemigo enemigo : enemigos) {
            if (enemigo.isActivo() && enemigo.colisionConJugador(jugadorAnimado)) {
                if (!gameOver) {
                    TopPuntuacionesArchivo.registrarTopPuntuaciones(jugadorAnimado.getPuntaje());
                    gameOver = true;
                }
            }
        }

        disparos.removeIf(disparo -> !disparo.isActivo());
        enemigos.removeIf(enemigo -> !enemigo.isActivo());

        jugadorAnimado.mover();

        for (Item item : items) {
            jugadorAnimado.verificarColisiones(item);
        }

        for (Tile tile : tiles) {
            if (tile.getTipoTile() == 38 &&
                    jugadorAnimado.obtenerRectangulo().getBoundsInLocal()
                            .intersects(tile.obtenerRectangulo().getBoundsInLocal())) {
                if (!gameOver) {
                    TopPuntuacionesArchivo.registrarTopPuntuaciones(jugadorAnimado.getPuntaje());
                    gameOver = true;
                }
                return;
            }
        }

        if (jugadorAnimado.colisionConTile(tiles)) {
            jugadorAnimado.setX(xAnteriorJugador);
            jugadorAnimado.setY(yAnteriorJugador);

            fondo.setY(yAnteriorFondo);
            fondo.setY2(y2AnteriorFondo);

            for (int i = 0; i < tiles.size(); i++) {
                tiles.get(i).setY(posicionesAnterioresYTiles.get(i));
            }

            for (int i = 0; i < items.size(); i++) {
                items.get(i).setY(posicionesAnterioresYItems.get(i));
            }

            for (int i = 0; i < enemigos.size(); i++) {
                enemigos.get(i).setX(posicionesAnterioresXEnemigos.get(i));
                enemigos.get(i).setY(posicionesAnterioresYEnemigos.get(i));
            }
        }

        if (gameOver) {
            return;
        }

    }

    public void seleccionarAnimacionJugador() {
        if (izquierda && arriba) {
            jugadorAnimado.setAnimacionActual("diagonalIzquierdaArriba");

        } else if (derecha && arriba) {
            jugadorAnimado.setAnimacionActual("diagonalDerechaArriba");

        } else if (izquierda && abajo) {
            jugadorAnimado.setAnimacionActual("diagonalIzquierdaAbajo");

        } else if (derecha && abajo) {
            jugadorAnimado.setAnimacionActual("diagonalDerechaAbajo");

        } else if (abajo) {
            jugadorAnimado.setAnimacionActual("caminarabajo");

        } else if (izquierda || derecha || arriba) {
            if (jugadorAnimado.getVelocidad() > 2) {
                jugadorAnimado.setAnimacionActual("correr");
            } else {
                jugadorAnimado.setAnimacionActual("caminar");
            }

        } else {
            jugadorAnimado.setAnimacionActual("descanso");
        }
    }

    public void verificarFinMapa() {
        if (mapaTerminado || tiles.isEmpty()) {
            return;
        }

        int yMinTile = Integer.MAX_VALUE;

        for (Tile tile : tiles) {
            if (tile.getY() < yMinTile) {
                yMinTile = tile.getY();
            }
        }

        if (yMinTile >= 0) {
            mapaTerminado = true;
        }
    }

    public void inicializarComponentes() {
        root = new Group();
        escena = new Scene(root, 500, 384);
        lienzo = new Canvas(500, 384);
        root.getChildren().add(lienzo);
        graficos = lienzo.getGraphicsContext2D();

        imagenes = new HashMap<>();
        cargarImagenes();

        jugadorAnimado = new JugadorAnimado(229, 260, "bettysprites", 2, 3, "descanso", 0);
        fondo = new Fondo(0, 0, "fondo", "fondo2", 8);

        disparos = new ArrayList<>();
        gameOver = false;

        inicializarTiles();
        inicializarItems();
        inicializarEnemigos();
    }

    public void inicializarTiles() {
        tiles = new ArrayList<>();

        int alturaMapa = tileMap.length * 64;
        int alturaVentana = 384;
        int desplazamientoY = alturaMapa - alturaVentana;

        for (int fila = 0; fila < tileMap.length; fila++) {
            for (int columna = 0; columna < tileMap[fila].length; columna++) {
                if (tileMap[fila][columna] != 0) {
                    tiles.add(new Tile(
                            tileMap[fila][columna],
                            columna * 64,
                            (fila * 64) - desplazamientoY,
                            "tilemap",
                            8,
                            64,
                            64));
                }
            }
        }
    }

    private int getDesplazamientoYInicial() {
        return (tileMap.length * 64) - 384;
    }

    public int xEnCasillaCentro(int columna, int anchoSprite) {
        return columna * 64 + (64 - anchoSprite) / 2;
    }

    public int yEnCasillaCentro(int fila, int altoSprite) {
        return (fila * 64) - getDesplazamientoYInicial() + (64 - altoSprite) / 2;
    }

    public void inicializarItems() {
        items = new ArrayList<>();
        int[] tilesNoBloqueantes = { 0, 21, 46, 53 };
        int numFilas = tileMap.length;
        int numSecciones = 50;
        int filasPorSeccion = numFilas / numSecciones;

        ArrayList<int[]> posicionesElegidas = new ArrayList<>();

        for (int s = 0; s < numSecciones; s++) {
            int filaInicio = s * filasPorSeccion;
            int filaFin = (s == numSecciones - 1) ? numFilas : filaInicio + filasPorSeccion;

            ArrayList<int[]> candidatos = new ArrayList<>();
            for (int f = filaInicio; f < filaFin; f++) {
                for (int c = 0; c < tileMap[f].length; c++) {
                    boolean esPasable = false;
                    for (int tp : tilesNoBloqueantes) {
                        if (tileMap[f][c] == tp) {
                            esPasable = true;
                            break;
                        }
                    }
                    if (esPasable) {
                        candidatos.add(new int[] { f, c });
                    }
                }
            }

            if (!candidatos.isEmpty()) {
                Collections.shuffle(candidatos);
                posicionesElegidas.add(candidatos.get(0));
            }
        }

        Collections.shuffle(posicionesElegidas);
        int numCorazones = 10;
        for (int i = 0; i < posicionesElegidas.size(); i++) {
            int fila = posicionesElegidas.get(i)[0];
            int col = posicionesElegidas.get(i)[1];
            if (i < numCorazones) {
                items.add(new Item(xEnCasillaCentro(col, 16), yEnCasillaCentro(fila, 16), "vida", 8, "vida", 1));
            } else {
                items.add(
                        new Item(xEnCasillaCentro(col, 16), yEnCasillaCentro(fila, 16), "estrella", 8, "estrella", 10));
            }
        }
    }

    public void inicializarEnemigos() {
        enemigos = new ArrayList<>();

        enemigos.add(new Perro(xEnCasillaCentro(4, 42), yEnCasillaCentro(30, 52)));
        enemigos.add(new Policia(xEnCasillaCentro(4, 42), yEnCasillaCentro(13, 52)));
        enemigos.add(new BossPatricia(xEnCasillaCentro(4, 42), yEnCasillaCentro(4, 52)));
    }

    public void cargarImagenes() {
        imagenes = new HashMap<>();

        imagenes.put("fondo", new Image("fondo.jpg"));
        imagenes.put("fondo2", new Image("fondo2.jpg"));
        imagenes.put("tilemap", new Image("tilemap.png"));
        imagenes.put("vida", new Image("heart.png"));
        imagenes.put("estrella", new Image("estrella.png"));
        imagenes.put("bettysprites", new Image("bettysprites.png"));
        imagenes.put("perro", new Image("perro.png"));
        imagenes.put("policia", new Image("policia.png"));
        imagenes.put("patricia", new Image("patricia.png"));
        imagenes.put("disparo", new Image("disparo.png"));
        imagenes.put("inicio", new Image("inicio.png"));
        imagenes.put("instrucciones", new Image("instrucciones.png"));
        imagenes.put("gameover", new Image("gameover.png"));
        imagenes.put("ganaste", new Image("ganaste.png"));
    }

    public void pintar() {
        graficos.clearRect(0, 0, 500, 384);

        if (enInicio) {
            graficos.drawImage(imagenes.get("inicio"), 0, 0, 500, 384);
            return;
        }

        if (enInstrucciones) {
            graficos.drawImage(imagenes.get("instrucciones"), 0, 0, 500, 384);
            return;
        }

        if (gano) {
            graficos.drawImage(imagenes.get("ganaste"), 0, 0, 500, 384);

            graficos.setFill(javafx.scene.paint.Color.rgb(0, 0, 0, 0.65));
            graficos.fillRoundRect(95, 20, 310, 70, 20, 20);

            graficos.setFill(javafx.scene.paint.Color.WHITE);
            graficos.setFont(new javafx.scene.text.Font("Arial", 20));
            graficos.fillText("Puntaje obtenido: " + jugadorAnimado.getPuntaje(), 120, 48);
            graficos.fillText("Vidas obtenidas: " + jugadorAnimado.getVidas(), 130, 75);

            return;
        }

        if (gameOver) {
            graficos.drawImage(imagenes.get("gameover"), 0, 0, 500, 384);
            return;
        }

        fondo.pintar(graficos);

        for (Tile tile : tiles) {
            tile.pintar(graficos);
        }

        for (Item item : items) {
            item.pintar(graficos);
        }

        for (Enemigo enemigo : enemigos) {
            enemigo.pintar(graficos);
        }

        for (Disparo disparo : disparos) {
            disparo.pintar(graficos);
        }

        jugadorAnimado.pintar(graficos);

        graficos.setFill(javafx.scene.paint.Color.rgb(0, 0, 0, 0.65));
        graficos.fillRoundRect(10, 10, 180, 55, 12, 12);

        graficos.setFill(javafx.scene.paint.Color.WHITE);
        graficos.setFont(new javafx.scene.text.Font("Arial", 18));
        graficos.fillText("Vidas: " + jugadorAnimado.getVidas(), 20, 32);
        graficos.fillText("Puntaje: " + jugadorAnimado.getPuntaje(), 20, 55);

    }

    public void crearDisparo() {
        int xDisparo = jugadorAnimado.getX() + (jugadorAnimado.getAncho() / 2) - (25 / 2);
        int yDisparo = jugadorAnimado.getY() - 45;

        disparos.add(new Disparo(xDisparo, yDisparo));
    }

    public void gestionEventos() {
        escena.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent evento) {
                if (enInicio) {
                    if (evento.getCode().toString().equals("ENTER")) {
                        enInicio = false;
                        enInstrucciones = true;
                    }
                    return;
                }
                if (enInstrucciones) {
                    if (evento.getCode().toString().equals("ENTER")) {
                        enInstrucciones = false;
                    }
                    return;
                }
                if (gano) {
                    switch (evento.getCode().toString()) {
                        case "A":
                            volverAlInicio();
                            break;
                        case "B":
                            System.exit(0);
                            break;
                        case "C":
                            mostrarPuntajes();
                            break;
                    }
                    return;
                }
                if (gameOver) {
                    switch (evento.getCode().toString()) {
                        case "A":
                            reiniciarJuego();
                            break;
                        case "B":
                            System.exit(0);
                            break;
                        case "C":
                            mostrarPuntajes();
                            break;
                    }
                    return;
                }
                switch (evento.getCode().toString()) {
                    case "RIGHT":
                        derecha = true;
                        break;
                    case "LEFT":
                        izquierda = true;
                        break;
                    case "UP":
                        arriba = true;
                        break;
                    case "DOWN":
                        abajo = true;
                        break;
                    case "SPACE":
                        jugadorAnimado.setVelocidad(4);
                        break;
                    case "Z":
                        crearDisparo();
                        break;
                }
            }
        });

        escena.setOnKeyReleased(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent evento) {
                switch (evento.getCode().toString()) {
                    case "RIGHT":
                        derecha = false;
                        break;
                    case "LEFT":
                        izquierda = false;
                        break;
                    case "UP":
                        arriba = false;
                        break;
                    case "DOWN":
                        abajo = false;
                        break;
                    case "SPACE":
                        jugadorAnimado.setVelocidad(2);
                        break;
                }
            }
        });
    }

    public void reiniciarJuego() {
        enInicio = false;
        enInstrucciones = false;
        gameOver = false;
        gano = false;
        mapaTerminado = false;

        arriba = false;
        abajo = false;
        izquierda = false;
        derecha = false;

        inicializarComponentes();
        ventanaPrincipal.setScene(escena);
        gestionEventos();

        jugadorAnimado.setPuntaje(0);
        jugadorAnimado.setVidas(3);
        jugadorAnimado.setX(229);
        jugadorAnimado.setY(300);

        fondo.setY(0);
        fondo.setY2(-384);

        lienzo.requestFocus();
    }

    public void volverAlInicio() {
        enInicio = true;
        enInstrucciones = false;
        gameOver = false;
        gano = false;
        mapaTerminado = false;

        arriba = false;
        abajo = false;
        izquierda = false;
        derecha = false;

        inicializarComponentes();
        ventanaPrincipal.setScene(escena);
        gestionEventos();

        jugadorAnimado.setPuntaje(0);
        jugadorAnimado.setVidas(3);
        jugadorAnimado.setX(229);
        jugadorAnimado.setY(300);

        fondo.setY(0);
        fondo.setY2(-384);

        lienzo.requestFocus();
    }

    public void mostrarPuntajes() {
        javafx.scene.control.Alert alerta = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
        alerta.setTitle("Puntajes");
        alerta.setHeaderText("Mejores puntajes");
        alerta.setContentText(TopPuntuacionesArchivo.obtenerTextoTopPuntuaciones());
        alerta.showAndWait();

        lienzo.requestFocus();
    }
}