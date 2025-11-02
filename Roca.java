public class Roca extends Elemento implements Destruible {

    public Roca(Escenario e, Posicion p) {
        super(e, p);
    }

    @Override
    public String destruir() {
        return "Roca destruida";
    }
}
