import java.util.*;
        
public class Main {
private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
       
        int opcion;

        do {
            menuPrincipal();
            opcion = verificarInt();

            switch (opcion) {
                case 1:
                    break;
                case 2:
                    break;
                case 0:
                    System.out.println("\nGracias por usar el sistema.");
                    break;
                default:
                    System.out.println("\nOpcion invalida.");
            }

        } while (opcion != 0);

    }
    public static void menuPrincipal(){
        System.out.println("===========================================");
        System.out.println("\tSISTEMAS DE DEFUNCIONES");
        System.out.println("===========================================");
        System.out.println("1. Agregar Usuario");
        System.out.println("2. Iniciar Sesión");
        System.out.println("0. Salir");
    }
    public static int verificarInt()
    {
         int valor = -1;

        try {
            valor = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Debe ingresar un numero.");
        } finally {
            scanner.nextLine(); // limpia el buffer
        }

        return valor;
    }
}
