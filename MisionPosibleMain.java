import java.util.Scanner;

public class MisionPosibleMain {
    public static void main(String[] args) {

        Escenario escenario = new Escenario("Campo de Guerra");

        // Cargar elementos desde archivo config.txt
        escenario.cargarDesdeArchivo("config.txt");

        System.out.println("Estado inicial del escenario:");
        System.out.println(escenario);

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa posición (fila columna) de la bomba a detonar: ");
        int fila = sc.nextInt();
        int columna = sc.nextInt();
        sc.nextLine(); 

        Posicion pos = new Posicion(fila, columna);

        Bomba bombaEncontrada = null;
        for (Elemento e : escenario.getElementos()) {
            if (e instanceof Bomba && 
                e.getPosicion().getRenglon() == fila && 
                e.getPosicion().getColumna() == columna) {
                bombaEncontrada = (Bomba) e;
                break;
            }
        }

        if (bombaEncontrada == null) {
            System.out.println("No hay bomba en esa posición.");
        } else {
            System.out.println("Explotando bomba!!");
            escenario.destruirElementos(pos, bombaEncontrada.getRadio());
        }

        System.out.println("\nEstado del escenario después de la explosión:");
        System.out.println(escenario);

        // Guardar resultado final
        escenario.guardarEnArchivo("resultado_escenario.txt");
        System.out.println("Estado final guardado en resultado_escenario.txt");

        sc.close();
    }
}
