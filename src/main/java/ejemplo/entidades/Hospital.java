package ejemplo.entidades;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable; //permite que los objetos de la clase se puedan serializar (guardar/ transmitir en bytes)
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Setter
@Getter

public class Hospital implements Serializable {

    private final String nombre;
    private final String direccion;
    private final String telefono;
    private final List<Departamento> departamentos = new ArrayList<>(); //inicializazda vacia
    private final List <Paciente> pacientes = new ArrayList<>();

    public Hospital (String nombre, String direccion, String telefono) {
        this.nombre= validarString (nombre, "El nombre del hospital no puede ser nulo ni vacio");
        this.direccion = validarString (direccion, "La direccion del hospital no puede ser vacia o nula");
        this.telefono = validarString (telefono, "El numero de telefono no puede ser nulo ni vacio");
    } // si alguno es null o vaci, lanza excepcion

    public void agregarDepartamento (Departamento departamento) {
        if (departamento != null && !departamentos.contains (departamento)){
            //si no es nulo y no esta repetido, se agrega
            departamentos.add(departamento);
            departamento.setHospital (this);
        }
    }
    public void agregarPaciente (Paciente paciente) {
        if (paciente != null && !pacientes.contains (paciente)){
            //si no es nulo y no esta repetido, se agrega
            pacientes.add(paciente);
            paciente.setHospital (this);
        }
    }
    public List<Departamento> getDepartamentos() {
        return Collections.unmodifiableList(departamentos);
    } //devuelve listas inmutables- no se pueden mofidicar desde fuera de la clase

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }


    List <Departamento>getInternalDepartamentos (){
        return departamentos;
    }//metodo de acceso interno, devuelven las listas originales y modificables.Se usa dentro del mismo package para operaciones
    List <Paciente> getInternalPacientes (){
        return pacientes;
    }
    @Override
    public String toString (){
        return "Hospital { nombre= " + nombre+ '\'' + ", direccion= "  + direccion + '\'' + ", telefono= " + telefono+ '\'' + " }";
    }

    private String validarString (String valor, String mensajeError){
        Objects.requireNonNull(valor, mensajeError); //verifica que el valor no sea null
        //si es null lanza un NullPointerException y muestra el mensajeError
        if (valor.trim().isEmpty()) { //valor: el que uso, trim: metodo que elimina los espacios en blanco iniciales y finales de la cadena, isEmpty: devuelve true si la cadena esta vacia,
                                        //"" --> longitud =0
            throw new IllegalArgumentException (mensajeError);
        }return valor;
    }

}