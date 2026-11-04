import java.time.*;

public class CertificadoMedico {
    private String idCerificado;
    private LocalDate fechaEmision;
    private String causaMuerte;
    private Medico medico;
    private Fallecido fallecido;

    public CertificadoMedico(String idCerificado, LocalDate fechaEmision, String causaMuerte, Medico medico, Fallecido fallecido) {
        this.idCerificado = idCerificado;
        this.fechaEmision = fechaEmision;
        this.causaMuerte = causaMuerte;
        this.medico = medico;
        this.fallecido = fallecido;
    }

    public String getCausaMuerte() {
        return causaMuerte;
    }

    public void setCausaMuerte(String causaMuerte) {
        this.causaMuerte = causaMuerte;
    }

    public Fallecido getFallecido() {
        return fallecido;
    }

    public void setFallecido(Fallecido fallecido) {
        this.fallecido = fallecido;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getIdCerificado() {
        return idCerificado;
    }

    public void setIdCerificado(String idCerificado) {
        this.idCerificado = idCerificado;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    
    
}
