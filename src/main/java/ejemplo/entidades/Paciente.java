package ejemplo.entidades;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Getter
@Setter

public class Paciente extends Persona implements Serializable {
    private final HistoriaClinica historiaClinica;
    private final String telefono;
    private final String direccion;
    private Hospital hospital;
    private final List<Cita> citas = new ArrayList<>();

    public Paciente (String nombre, String apellido, String dni, LocalDate fechaNacimiento, TipoSangre tipoSangre, String telefono, String direccion){
        super (nombre, apellido, dni, fechaNacimiento, tipoSangre);
        this.telefono = validarString (telefono, "El nombre no puede ser nulo ni vacio");
        this.direccion =validarString (direccion, "El apellido no puede ser nulo ni vacio");
        this.historiaClinica = new HistoriaClinica (this);
    }

    public void setHospital(Hospital hospital) {
        if (this.hospital != hospital) { // si el hospital es distinto al nuevo, actualiza la relacion
            if (this.hospital != null) { //si antes estaba en otro hospital, lo elimina de su lista interna
                this.hospital.getInternalPacientes().remove(this);
            }
            this.hospital = hospital;//si ahora pertenece a uno nuevo, se agrega automaticamente a la lista interna de ese hospital
            if (hospital != null) {
                hospital.getInternalPacientes().add(this);
            }
        }
    }
    public void addCita (Cita cita) {
        this.citas.add (cita);
    }
    public List <Cita> getCitas (){
        return Collections.unmodifiableList (new ArrayList<>(citas));
    }

    public String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }

    @Override
    public String toString() {
        return "Paciente{ nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", dni='" + dni + '\'' +
                ", telefono='" + telefono + '\'' +
                ", tipoSangre=" + tipoSangre.getDescripcion() +
                '}';
    }
}
