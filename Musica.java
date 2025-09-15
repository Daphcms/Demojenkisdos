import java.util.Scanner;

public class Musica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa un genero de musica que te guste: ");
        String genero = sc.nextLine();

        System.out.print("Menciona una cancion que te guste: ");
        String cancion = sc.nextLine();

        String mensaje = "A " + nombre + " le gusta el genero musical de " + genero +
                         " y una cancion que le gusta es \"" + cancion + "\".";

        System.out.println("\n--- Resultado ---");
        System.out.println(mensaje);

        sc.close();
    }
}
