public class Terricola extends Elemento implements Destruible {

    public Terricola(Escenario e, Posicion p) {
        super(e, p);
    }

    @Override
    public String destruir() {
        return "Terricola destruido";
    }
}
