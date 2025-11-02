import java.util.ArrayList;

public class Escenario {
    private String nombre;
    private ArrayList<Elemento> campoDeBatalla = new ArrayList<>();

    public Escenario(String nombre) {
        this.nombre = nombre;
    }

    public void addElemento(Elemento e) {
        campoDeBatalla.add(e);
    }

    public ArrayList<Elemento> getElementos() {
        return campoDeBatalla;
    }

public void destruirElementos(Posicion p, int radio) {
    ArrayList<Elemento> copia = new ArrayList<>(campoDeBatalla);

    for (Elemento e : copia) {
        int dr = Math.abs(e.getPosicion().getRenglon() - p.getRenglon());
        int dc = Math.abs(e.getPosicion().getColumna() - p.getColumna());

        if (dr <= radio && dc <= radio && e instanceof Destruible) {
            System.out.println(((Destruible) e).destruir());
            campoDeBatalla.remove(e); // ← AQUÍ SE ELIMINA DEL ESCENARIO
        }
    }
}

    @Override
    public String toString() {
        char[][] matriz = new char[10][10];
        for (char[] fila : matriz) java.util.Arrays.fill(fila, '0');

        for (Elemento e : campoDeBatalla) {
            int r = e.getPosicion().getRenglon();
            int c = e.getPosicion().getColumna();
            char simbolo = '0';

            if (e instanceof Terricola) simbolo = 'T';
            else if (e instanceof Extraterrestre) simbolo = 'E';
            else if (e instanceof Roca) simbolo = 'R';
            else if (e instanceof Bomba) simbolo = 'B';

            matriz[r][c] = simbolo;
        }

        StringBuilder sb = new StringBuilder();
        for (char[] fila : matriz) {
            for (char ch : fila) sb.append(ch).append(' ');
            sb.append('\n');
        }
        return sb.toString();
    }

    public void guardarEnArchivo(String nombreArchivo) {
    try (java.io.PrintWriter pw = new java.io.PrintWriter(nombreArchivo)) {
        pw.println(this.toString());
    } catch (Exception e) {
        System.out.println("Error al guardar archivo: " + e.getMessage());
    }
}
public void cargarDesdeArchivo(String nombreArchivo) {
    try (java.util.Scanner sc = new java.util.Scanner(new java.io.File(nombreArchivo))) {
        while (sc.hasNext()) {
            String tipo = sc.next();
            int fila = sc.nextInt();
            int col = sc.nextInt();

            switch (tipo) {
                case "T":
                    addElemento(new Terricola(this, new Posicion(fila, col)));
                    break;
                case "E":
                    addElemento(new Extraterrestre(this, new Posicion(fila, col)));
                    break;
                case "R":
                    addElemento(new Roca(this, new Posicion(fila, col)));
                    break;
                case "B":
                    int radio = sc.nextInt();
                    addElemento(new Bomba(this, new Posicion(fila, col), radio));
                    break;
            }
        }
    } catch (Exception e) {
        System.out.println("Error al cargar escenario: " + e.getMessage());
    }
}


}
