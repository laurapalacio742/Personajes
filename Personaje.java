public class Personaje {
    private String nombre;
    private int nivel;
    private String secreto; 

    public Personaje(String nombre, int nivel, String secreto) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.secreto = secreto;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nivel: " + nivel);
    }

    public void mostrarSecreto() {
        System.out.println("Secreto: " + secreto);
    }

    public void actuar() {
        System.out.println(nombre + " actúa.");
    }
}
