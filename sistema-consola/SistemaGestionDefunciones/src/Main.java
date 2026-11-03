import java.util.*;
public class Main {
    private static ArrayList<Usuario> listUsuarios = new ArrayList<>();
    private static Random random = new Random();
    private static Scanner scanner = new Scanner(System.in);
    private static int contadorID = 1;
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
                case 3:
                    mostrarUsuarios();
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
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
    
    public static void registrarUsuario(){
        
        try 
        {
            String id;
            boolean existeID;

            do 
            {
                id = "MC" + String.format("%05d", contadorID);
                contadorID++;

                existeID = false;

                for (Usuario u : listUsuarios) 
                {
                    if (u.getId().equalsIgnoreCase(id)) 
                    {
                        existeID = true;
                        break;
                    }
                }

            } while (existeID);

            String correoElect;
            boolean correoValido;

            do 
            {
                correoElect = verificarString("Ingrese su correo electronico: ");

                correoElect = correoElect.replace("@gmail.com", "") + "@gmail.com";

                correoValido = correoElect.endsWith("@gmail.com");


                if (!correoValido) 
                {
                    System.out.println("Ingrese un correo electronico valido.");
                } 
                else 
                {
                    for (Usuario u : listUsuarios) 
                    {
                        if (u.getCorreoElectronico().equalsIgnoreCase(correoElect)) {
                            correoValido = false;
                            System.out.println("El correo electronico ya se encuentra registrado.");
                            break;
                        }
                    }
                }

            } while (!correoValido);

            String userName;
            String password;
            boolean datosValidos;

            do 
            {
                userName = verificarString("Ingrese nombre de usuario: ");

                password = verificarString("Ingrese contraseña: ");

                datosValidos = true;

                for (Usuario u : listUsuarios) 
                {
                    if (u.getUserName().equalsIgnoreCase(userName)|| u.getPassword().equals(password)) 
                    {
                        datosValidos = false;
                        break;
                    }
                }

            } while (!datosValidos);

            Usuario user = new Usuario(id, correoElect, userName, password);

            listUsuarios.add(user);

            System.out.println("\nSe registro correctamente.");
            System.out.println("ID asignado: " + id);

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
                System.out.println("¡Inicio de sesión exitoso! Bienvenido " + usuarioEncontrado.getUserName());
                iniciarSesionCorrecta = true;
            }
            
        } while(!iniciarSesionCorrecta); 
        
    } catch (Exception e) { 
        System.out.println("Error: " + e.getMessage()); 
    } 
}

    public static void mostrarUsuarios()
    {
        if(listUsuarios.isEmpty()){
            System.out.println("No hay usuarios registrados.");
            return;
        }
        System.out.println("\tUSUARIOS REGISTRADOS");
         System.out.println("===========================================");
        System.out.printf("%-20s %-15s %n", "ID", "NOMBRE USUARIO");
        for(Usuario u: listUsuarios){
            System.out.printf("%-20s %-15s %n",u.getId(), u.getUserName());
        }
         System.out.println("===========================================");
    }
}
