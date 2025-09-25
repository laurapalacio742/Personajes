public class Guerrero extends Personaje {
    public Guerrero(String nombre, int nivel, String secreto) {
        super(nombre, nivel, secreto);
    }

    @Override
    public void actuar() {
        System.out.println("El guerrero ataca.");
    }
}
