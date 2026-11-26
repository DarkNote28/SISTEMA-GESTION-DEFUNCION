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
        if (fechaNacimiento == null|| fechaNacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException( "Ingrese una fecha de nacimiento válida.");
        }

        if (fechaFallecimiento != null
                && fechaNacimiento.isAfter(fechaFallecimiento)) {
            throw new IllegalArgumentException("El nacimiento no puede ser posterior al fallecimiento.");
        }
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaFallecimiento() {
        return fechaFallecimiento;
    }

    public void setFechaFallecimiento(LocalDate fechaFallecimiento) {
        if (fechaFallecimiento == null|| fechaFallecimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Ingrese una fecha de fallecimiento válida.");
        }
        if (fechaNacimiento != null && fechaFallecimiento.isBefore(fechaNacimiento)) {
            throw new IllegalArgumentException("El fallecimiento no puede ser anterior al nacimiento.");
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
        if (fechaFallecimiento != null
                && fechaFallecimiento.equals(LocalDate.now())
                && horaDeceso.isAfter(LocalTime.now())) {
            throw new IllegalArgumentException("La hora del deceso no puede ser futura.");
        }
        this.horaDeceso = horaDeceso;
    }

    public int getEdadFallecimiento() {
        return Period.between(
                fechaNacimiento, fechaFallecimiento).getYears();
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {

        if (sexo == null || (!sexo.equals("Masculino")&& !sexo.equals("Femenino"))) {
            throw new IllegalArgumentException("Seleccione un sexo válido.");
        }
        this.sexo = sexo;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {

        if (nacionalidad == null || (!nacionalidad.equals("Peruana")
                && !nacionalidad.equals("Extranjera"))) {
            throw new IllegalArgumentException("Seleccione una nacionalidad válida.");
        }
        this.nacionalidad = nacionalidad;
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

        if (sitioOcurrencia == null
                || (!sitioOcurrencia.equals("Hospital")
                && !sitioOcurrencia.equals("Centro de salud")
                && !sitioOcurrencia.equals("Domicilio")
                && !sitioOcurrencia.equals("Vía pública")
                && !sitioOcurrencia.equals("Otro"))) {
            throw new IllegalArgumentException("Seleccione un sitio de ocurrencia válido.");
        }
        this.sitioOcurrencia = sitioOcurrencia;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {

        if (direccion == null) {
            this.direccion = "";
        } else {
            this.direccion = direccion.trim();
        }
    }

    private String validarTexto(String valor, String campo) {

        if (valor == null || valor.trim().isEmpty()
                || valor.trim().equalsIgnoreCase("Seleccione")) {
            throw new IllegalArgumentException(
                    "Complete el campo: " + campo + ".");
        }
        if (!valor.trim().matches(
                "[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+")) {
            throw new IllegalArgumentException(
                    "El campo " + campo + " solo permite letras.");
        }
        return valor.trim();
    }
}