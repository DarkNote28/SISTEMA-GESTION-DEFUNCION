import java.util.*;
public class Main {
    private static ArrayList<Usuario> listUsuarios = new ArrayList<>();
    private static Random random = new Random();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
       
        int opcion;

        do {
            menuPrincipal();
            opcion = verificarInt("Seleccione una opción: " );

            switch (opcion) {
                case 1:
                    registrarUsuario();
                    break;
                case 2:
                    break;
                case 3:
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
        System.out.println("\t\tMENÚ PRINCIPAL");
        System.out.println("===========================================");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Iniciar sesión");
        System.out.println("3. Mostrar usuarios registrados");
        System.out.println("0. Salir");
        System.out.println("===========================================");
    }
    
    public static int verificarInt(String mensaje)
    {
        int entero = 0;
        boolean validar = false;
        
        while(!validar){
            try{
                System.out.print(mensaje);
                entero = scanner.nextInt();
                validar = true;
            }
            catch(InputMismatchException e){
                System.out.print(" Error: Solo se debe ingresar números enteros. ");
            }
            finally
            {
                scanner.nextLine();
            }
        }
        return entero;
    }
    
    public static String verificarString(String mensaje)
    {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
    
    public static void registrarUsuario(){
        try{
            int numAleatorio = random.nextInt(100);
            String id = "MC00" + String.format("%03d", numAleatorio);
        
            String correoElect = verificarString("Ingrese su correo electronico: ");
        
            String userName = verificarString("Ingrese nombre de usuario: ");
        
            String password = verificarString("Ingrese contraseña: ");
        
            Usuario user = new Usuario(id, correoElect, userName, password);
            
            listUsuarios.add(user);
            
            System.out.println("\nSe registro correctamente.");
          } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
