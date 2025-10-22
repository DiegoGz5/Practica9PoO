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

    public void destruirElementos(Posicion p, int radio) {
        for (Elemento e : new ArrayList<>(campoDeBatalla)) {
            int dr = Math.abs(e.getPosicion().getRenglon() - p.getRenglon());
            int dc = Math.abs(e.getPosicion().getColumna() - p.getColumna());
            if (dr <= radio && dc <= radio && e instanceof Destruible) {
                System.out.println(((Destruible) e).destruir());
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
}
