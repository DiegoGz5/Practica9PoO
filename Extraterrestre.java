public class Extraterrestre extends Elemento implements Destruible {

    public Extraterrestre(Escenario e, Posicion p) {
        super(e, p);
    }

    @Override
    public String destruir() {
        return "Alien destruido";
    }
}
