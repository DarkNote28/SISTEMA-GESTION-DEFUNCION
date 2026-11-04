import java.util.*;
import java.time.*;
import java.time.format.DateTimeParseException;
public class Main {
    private static ArrayList<Usuario> listUsuarios = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static CertificadoRepositorio certificadoRepo = new CertificadoRepositorio();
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
    
    // Igual que verificarString pero permite espacios (nombres, apellidos, causa...)
    public static String verificarTexto(String mensaje)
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
        } while (texto.isEmpty());
        return texto;
    }

    // Pide un texto de exactamente "cantidad" dígitos (DNI = 8, colegiatura = 6)
    public static String verificarDigitos(String mensaje, int cantidad)
    {
        String texto;

        do 
        {
            texto = verificarString(mensaje);

            if (!texto.matches("\\d{" + cantidad + "}")) 
            {
                System.out.println("Error: Debe tener exactamente " + cantidad + " dígitos numéricos.");
            }
        } while (!texto.matches("\\d{" + cantidad + "}"));
        return texto;
    }
    
    public static LocalDate verificarLocalDate(String mensaje) {
        LocalDate fecha = null;
        while (fecha == null) {
            System.out.print(mensaje + " (aaaa-mm-dd): ");
            try {
                fecha = LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Error: fecha inválida. Use el formato aaaa-mm-dd.");
            }
        }
        return fecha;
    }

    public static LocalTime verificarLocalTime(String mensaje) {
        LocalTime hora = null;
        while (hora == null) {
            System.out.print(mensaje + " (hh:mm): ");
            try {
                hora = LocalTime.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Error: hora inválida. Use el formato hh:mm.");
            }
        }
        return hora;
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
            
            String dni = verificarDigitos("Ingrese su DNI (8 dígitos): ", 8);
            
            String nombre = verificarTexto("Ingrese su nombre: ");
            
            String apellidos = verificarTexto("Ingrese sus apellidos: ");
            
            String colegiatura = verificarDigitos("Ingrese su colegiatura (6 dígitos): ", 6);
            
            String especialidad = verificarTexto("Ingrese su especialidad: ");
            
            Medico medico = new Medico(dni, nombre, apellidos, colegiatura, especialidad);
            
            Usuario user = new Usuario(correoElect, password, medico);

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
            Usuario usuarioEncontrado = null;
            
            do{ 
                usuarioEncontrado = null;
                String correoElectronico = verificarString("Ingrese su correo electronico: "); 
                String password = verificarString("Ingrese su contraseña: "); 
            
            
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
            
            PantallaMedico.mostrar(usuarioEncontrado.getMedico(), certificadoRepo);
            
        } catch (Exception e) { 
            System.out.println("Error: " + e.getMessage()); 
        } 
    }
}