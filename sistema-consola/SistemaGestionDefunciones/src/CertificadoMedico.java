import java.time.*;

public class CertificadoMedico {
    private int idCertificado;
    private LocalDate fechaEmision;
    private String causaMuerte;
    private Medico medico;
    private Fallecido fallecido;

    public CertificadoMedico(int idCertificado, LocalDate fechaEmision, String causaMuerte, Medico medico, Fallecido fallecido) {
        setIdCertificado(idCertificado);
        setFechaEmision(fechaEmision);
        setCausaMuerte(causaMuerte);
        setMedico(medico);
        setFallecido(fallecido);
    }

    public String getCausaMuerte() {
        return causaMuerte;
    }

    public void setCausaMuerte(String causaMuerte) {
        if (causaMuerte == null || causaMuerte.trim().isEmpty())
        {
            throw new IllegalArgumentException("La causa de muerte no puede ser nula ni vacia.");
        }
        this.causaMuerte = causaMuerte.trim();
    }

    public Fallecido getFallecido() {
        return fallecido;
    }

    public void setFallecido(Fallecido fallecido) {
        if (fallecido == null)
        {
            throw new IllegalArgumentException("El fallecido no puede ser nulo.");
        }
        this.fallecido = fallecido;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        if (fechaEmision == null)
        {
            throw new IllegalArgumentException("La fecha de emision no puede ser nula.");
        }
        this.fechaEmision = fechaEmision;
    }

    public int getIdCertificado() {
        return idCertificado;
    }

    public void setIdCertificado(int idCertificado) {
        if (idCertificado <= 0)
        {
            throw new IllegalArgumentException("El id del certificado debe ser mayor que cero.");
        }
        this.idCertificado = idCertificado;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        if (medico == null)
        {
            throw new IllegalArgumentException("El medico no puede ser nulo.");
        }
        this.medico = medico;
    }

    public void mostrarInformacion()
    {
        System.out.println("Certificado N° " + idCertificado);
        System.out.println("Fecha de emisión: " + fechaEmision);
        System.out.println("Causa de muerte: " + causaMuerte);
        System.out.println("Emitido por: " + medico.getNombres() + " " + medico.getApellidos()
                + " (CMP " + medico.getColegiatura() + ")");
        System.out.println("--- Fallecido ---");
        fallecido.mostrarInformacion();
    }
}
