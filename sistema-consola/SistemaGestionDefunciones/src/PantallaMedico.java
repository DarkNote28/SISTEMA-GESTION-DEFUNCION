public class PantallaMedico {

    // Pantalla que aparece cuando el médico inicia sesión correctamente.
    public static void mostrar(Medico medico) {
        int opcion;
        do {
            System.out.println("\n===========================================");
            System.out.println("\tINICIO - GESTIÓN DE DEFUNCIONES");
            System.out.println("===========================================");
            System.out.println("Médico: " + medico.getNombres() + " " + medico.getApellidos());
            System.out.println("Especialidad: " + medico.getEspecialidad());
            System.out.println("-------------------------------------------");
            System.out.println("1. Emitir certificado de defunción");
            System.out.println("2. Listar mis certificados");
            System.out.println("3. Buscar certificado por DNI del fallecido");
            System.out.println("4. Ver mis datos");
            System.out.println("0. Cerrar sesión");
            System.out.println("===========================================");
            opcion = Main.verificarInt("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    pendiente("Emitir certificado");
                    break;
                case 2:
                    pendiente("Listar certificados");
                    break;
                case 3:
                    pendiente("Buscar certificado");
                    break;
                case 4:
                    System.out.println();
                    break;
                case 0:
                    System.out.println("\nSesión cerrada.\n");
                    break;
                default:
                    System.out.println("\nOpcion invalida.");
            }
        } while (opcion != 0);
    }

    // Mientras no existan CertificadoMedico y su repositorio, estas opciones solo avisan.
    private static void pendiente(String nombre) {
        System.out.println("\n[" + nombre + "] aún no está implementado.");
    }
}