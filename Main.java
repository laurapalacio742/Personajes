import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el nombre del personaje: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa el nivel del personaje: ");
        int nivel = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Ingresa el secreto del personaje: ");
        String secreto = sc.nextLine();

        System.out.println("Elige el tipo:");
        System.out.println("1. Mago");
        System.out.println("2. Guerrero");
        int opcion = sc.nextInt();

        if (opcion == 1) {
            Mago mago = new Mago(nombre, nivel, secreto);
            mago.mostrarInformacion();
            mago.actuar();
            mago.mostrarSecreto();
        } else if (opcion == 2) {
            Guerrero guerrero = new Guerrero(nombre, nivel, secreto);
            guerrero.mostrarInformacion();
            guerrero.actuar();
            guerrero.mostrarSecreto();
        } else {
            System.out.println("Opción no válida.");
        }

        sc.close();
    }
}
