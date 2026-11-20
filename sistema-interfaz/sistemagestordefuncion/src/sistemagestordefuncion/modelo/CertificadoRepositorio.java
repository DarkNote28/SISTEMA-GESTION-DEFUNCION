package sistemagestordefuncion.modelo;

import java.util.ArrayList;

public class CertificadoRepositorio {

    private ArrayList<CertificadoMedico> certificados = new ArrayList<>();
    private int siguienteId = 1;

    public int getSiguienteId() {
        return siguienteId;
    }

    public int generarId() {
        return siguienteId++;
    }

    public void agregar(CertificadoMedico c) {
        certificados.add(c);
        if (c.getIdCertificado() >= siguienteId) {
            siguienteId = c.getIdCertificado() + 1;
        }
    }

    public boolean existePorDni(String dni) {
        return buscarPorDni(dni) != null;
    }

    public ArrayList<CertificadoMedico> listarPorMedico(Medico medico) {
        ArrayList<CertificadoMedico> delMedico = new ArrayList<>();

        for (CertificadoMedico c : certificados) {
            if (c.getMedico().getColegiatura().equals(medico.getColegiatura())) {
                delMedico.add(c);
            }
        }
        return delMedico;
    }

    public CertificadoMedico buscarPorDni(String dni) {
        for (CertificadoMedico c : certificados) {
            if (c.getFallecido().getDni().equals(dni)) {
                return c;
            }
        }
        return null;
    }
}
