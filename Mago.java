public class Mago extends Personaje {
    public Mago(String nombre, int nivel, String secreto) {
        super(nombre, nivel, secreto);
    }

    @Override
    public void actuar() {
        System.out.println("El mago lanza un hechizo.");
    }
}
