package sistemagestordefuncion.modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class Fallecido extends Persona {

    private LocalDate fechaNacimiento;
    private LocalDate fechaFallecimiento;
    private LocalTime horaDeceso;

    private String sexo = "No especificado";
    private String nacionalidad = "No especificada";
    private String departamento = "No especificado";
    private String provincia = "No especificada";
    private String distrito = "No especificado";
    private String sitioOcurrencia = "No especificado";
    private String direccion = "";

    public Fallecido(String dni, String nombres, String apellidos, LocalDate fechaNacimiento, LocalDate fechaFallecimiento, LocalTime horaDeceso) {
        super(dni, nombres, apellidos);
        setFechaNacimiento(fechaNacimiento);
        setFechaFallecimiento(fechaFallecimiento);
        setHoraDeceso(horaDeceso);
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null || fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ingrese una fecha de nacimiento válida (no futura).");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(LocalDate fechaFallecimiento) {
        if (fechaFallecimiento == null || fechaFallecimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ingrese una fecha de fallecimiento válida (no futura).");
        }
        if (fechaNacimiento != null && fechaFallecimiento.isBefore(fechaNacimiento)) {
            throw new IllegalArgumentException("La fecha de fallecimiento no puede ser anterior al nacimiento.");
        }
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public LocalTime getHoraDeceso() {
        return horaDeceso;
    }

    public void setHoraDeceso(LocalTime horaDeceso) {
        if (horaDeceso == null) {
            throw new IllegalArgumentException("Ingrese la hora del deceso.");
        }
        this.horaDeceso = horaDeceso;
    }

    public int getEdadFallecimiento() {
        return Period.between(fechaNacimiento, fechaFallecimiento).getYears();
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = validarTexto(sexo, "sexo");
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = validarTexto(nacionalidad, "nacionalidad");
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = validarTexto(departamento, "departamento");
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = validarTexto(provincia, "provincia");
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = validarTexto(distrito, "distrito");
    }

    public String getSitioOcurrencia() {
        return sitioOcurrencia;
    }

    public void setSitioOcurrencia(String sitioOcurrencia) {
        this.sitioOcurrencia = validarTexto(sitioOcurrencia, "sitio de ocurrencia");
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion == null ? "" : direccion.trim();
    }

    private String validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty() || valor.equals("Seleccione")) {
            throw new IllegalArgumentException("Complete el campo: " + campo + ".");
        }
        return valor.trim();
    }
}
