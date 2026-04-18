package clases;

import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class TopPuntuacionesArchivo {

    private static final String ARCHIVO = "top_puntuaciones.csv";

    public static ArrayList<TopPuntuaciones> leerTopPuntuaciones() {
        ArrayList<TopPuntuaciones> lista = new ArrayList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(ARCHIVO));
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");

                if (partes.length == 2) {
                    String nombre = partes[0];
                    int puntos = Integer.parseInt(partes[1]);
                    lista.add(new TopPuntuaciones(nombre, puntos));
                }
            }

            br.close();
        } catch (Exception e) {
        }

        ordenarTopPuntuaciones(lista);
        return lista;
    }

    public static void guardarTopPuntuaciones(ArrayList<TopPuntuaciones> lista) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO));

            for (TopPuntuaciones p : lista) {
                bw.write(p.getNombre() + "," + p.getPuntos());
                bw.newLine();
            }

            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void registrarTopPuntuaciones(int puntosJugador) {
        ArrayList<TopPuntuaciones> lista = leerTopPuntuaciones();

        if (entraAlTop10(lista, puntosJugador)) {
            String nombre = JOptionPane.showInputDialog("¡Nuevo récord! Ingresa tu nombre:");

            if (nombre == null || nombre.trim().equals("")) {
                nombre = "Jugador";
            }

            lista.add(new TopPuntuaciones(nombre, puntosJugador));

            ordenarTopPuntuaciones(lista);

            if (lista.size() > 10) {
                lista = new ArrayList<>(lista.subList(0, 10));
            }

            guardarTopPuntuaciones(lista);
        }
    }

    public static String obtenerTextoTopPuntuaciones() {
        ArrayList<TopPuntuaciones> lista = leerTopPuntuaciones();

        if (lista.isEmpty()) {
            return "Todavía no hay puntuaciones guardadas.";
        }

        String texto = "";
        int i = 1;

        for (TopPuntuaciones p : lista) {
            texto += i + ". " + p.getNombre() + " - " + p.getPuntos() + "\n";
            i++;
        }

        return texto;
    }

    public static boolean entraAlTop10(ArrayList<TopPuntuaciones> lista, int puntosJugador) {
        if (lista.size() < 10) {
            return true;
        }

        ordenarTopPuntuaciones(lista);
        return puntosJugador > lista.get(lista.size() - 1).getPuntos();
    }

    public static void ordenarTopPuntuaciones(ArrayList<TopPuntuaciones> lista) {
        Collections.sort(lista, new Comparator<TopPuntuaciones>() {
            @Override
            public int compare(TopPuntuaciones a, TopPuntuaciones b) {
                return b.getPuntos() - a.getPuntos();
            }
        });
    }
}