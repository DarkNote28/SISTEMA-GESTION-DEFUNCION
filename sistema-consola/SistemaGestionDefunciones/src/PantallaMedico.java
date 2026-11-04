import java.time.*;
import java.util.ArrayList;

public class PantallaMedico {

    // Pantalla que aparece cuando el médico inicia sesión correctamente.
    public static void mostrar(Medico medico, CertificadoRepositorio repo) {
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
                    emitirCertificado(medico, repo);
                    break;
                case 2:
                    listarCertificados(medico, repo);
                    break;
                case 3:
                    buscarCertificado(repo);
                    break;
                case 4:
                    System.out.println();
                    medico.mostrarInformacion();
                    break;
                case 0:
                    System.out.println("\nSesión cerrada.\n");
                    break;
                default:
                    System.out.println("\nOpcion invalida.");
            }
        } while (opcion != 0);
    }

    private static void emitirCertificado(Medico medico, CertificadoRepositorio repo)
    {
        System.out.println("\n--- EMITIR CERTIFICADO DE DEFUNCIÓN ---");

        String dni = Main.verificarDigitos("DNI del fallecido (8 dígitos): ", 8);
        if (repo.existePorDni(dni))
        {
            System.out.println("Ya existe un certificado para ese DNI.");
            return;
        }

        String nombres = Main.verificarTexto("Nombres del fallecido: ");
        String apellidos = Main.verificarTexto("Apellidos del fallecido: ");
        LocalDate fechaNacimiento = Main.verificarLocalDate("Fecha de nacimiento");
        LocalDate fechaFallecimiento = Main.verificarLocalDate("Fecha de fallecimiento");
        LocalTime horaDeceso = Main.verificarLocalTime("Hora del deceso");
        String causaMuerte = Main.verificarTexto("Causa de muerte: ");

        try
        {
            Fallecido fallecido = new Fallecido(dni, nombres, apellidos, fechaNacimiento, fechaFallecimiento, horaDeceso);
            CertificadoMedico certificado = new CertificadoMedico(repo.generarId(), LocalDate.now(), causaMuerte, medico, fallecido);
            repo.agregar(certificado);
            System.out.println("\nCertificado emitido correctamente. N° " + certificado.getIdCertificado());
        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Error: " + e.getMessage());
            System.out.println("No se emitió el certificado.");
        }
    }

    private static void listarCertificados(Medico medico, CertificadoRepositorio repo)
    {
        ArrayList<CertificadoMedico> lista = repo.listarPorMedico(medico);

        if (lista.isEmpty())
        {
            System.out.println("\nNo has emitido certificados.");
            return;
        }

        System.out.println("\n\tMIS CERTIFICADOS");
        for (CertificadoMedico c : lista)
        {
            System.out.println("-------------------------------------------");
            c.mostrarInformacion();
        }
        System.out.println("-------------------------------------------");
    }

    private static void buscarCertificado(CertificadoRepositorio repo)
    {
        String dni = Main.verificarDigitos("DNI del fallecido (8 dígitos): ", 8);
        CertificadoMedico c = repo.buscarPorDni(dni);

        if (c == null)
        {
            System.out.println("\nNo existe un certificado para ese DNI.");
        }
        else
        {
            System.out.println();
            c.mostrarInformacion();
        }
    }
}