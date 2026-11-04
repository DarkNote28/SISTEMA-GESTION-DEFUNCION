import java.util.*;
public class Main {
    private static ArrayList<Usuario> listUsuarios = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static PantallaMedico menuMedico = new PantallaMedico();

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
                    iniciarSesion();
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
                System.out.println(" Error: Solo se debe ingresar números enteros. ");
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
        String texto;

        do 
        {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) 
            {
                System.out.println("Error: El campo no puede estar vacío.");
            } 
            else if (texto.contains(" ")) 
            {
                System.out.println("Error: No se permiten espacios.");
            }
        } while (texto.isEmpty() || texto.contains(" "));
        return texto;
    }
    
    public static void registrarUsuario(){
        try 
        {
            String correoElect;
            boolean correoValido;

            do 
            {
                correoElect = verificarString("Ingrese su correo electronico: ");
                //endsWith. Comprueba si el texto termina exactamente con @gmail.com.
                //!correoElect.equals. Comprueba que el correo no sea exactamente @gmail.com
                //indexOf("@") Busca la primera posición donde aparece el carácter @.
                //lastIndexOf("@")Busca la última posición donde aparece el carácter @.
                correoValido = correoElect.endsWith("@gmail.com")&& !correoElect.equals("@gmail.com")&& correoElect.indexOf("@") == correoElect.lastIndexOf("@");
                
                if (!correoValido) 
                {
                    System.out.println("Ingrese un correo electronico valido.");
                } 
                else 
                {
                    for (Usuario u : listUsuarios) 
                    {
                        if (u.getCorreoElectronico().equalsIgnoreCase(correoElect)) 
                        {
                            correoValido = false;
                            System.out.println("El correo electronico ya se encuentra registrado.");
                            break;
                        }
                    }
                }
            } while (!correoValido);
            
            String password = verificarString("Ingrese una contraseña: ");
            
            Usuario user = new Usuario(correoElect, password);

            listUsuarios.add(user);
            System.out.println("\nSe registro correctamente.");
        } 
        catch (Exception e) 
        {
            System.out.println("Error: " + e.getMessage());
            
        }
    }
    public static void iniciarSesion(){ 
        if(listUsuarios.isEmpty()){ 
            System.out.println("No hay usuarios registrados."); 
            return; 
        } 
    
        try{ 
            boolean iniciarSesionCorrecta = false; 
        
            do{ 
                String correoElectronico = verificarString("Ingrese su correo electronico: "); 
                String password = verificarString("Ingrese su contraseña: "); 
            
                Usuario usuarioEncontrado = null;
            
                for(Usuario u : listUsuarios) { 
                    if(u.getCorreoElectronico().equalsIgnoreCase(correoElectronico)){
                        usuarioEncontrado = u;
                        break; 
                    }
                }
                if (usuarioEncontrado == null) {
                    System.out.println("El correo electrónico no se encuentra registrado.");
                } else if (!usuarioEncontrado.getPassword().equals(password)) { 
                    System.out.println("Contraseña incorrecta.");
                } else {
                    iniciarSesionCorrecta = true;
                }
            } while(!iniciarSesionCorrecta); 
        } catch (Exception e) { 
            System.out.println("Error: " + e.getMessage()); 
        } 
    }
}
