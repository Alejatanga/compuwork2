package compuwork;


import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private int id;
    private String nombre;
    private List<Empleado>listaEmpleados;

    public Departamento(int id, String nombre) {
        this.id =id;
        this.nombre = nombre;
        this.listaEmpleados = new ArrayList<>();

    }

    public void agregarEmpleado(Empleado empleado){
        listaEmpleados.add(empleado);
    }
    
    public void eliminarEmpleado(Empleado empleado){
        listaEmpleados.remove(empleado);
    }

    public List<Empleado>listarEmpleados(){
        return listaEmpleados;
    }

    
}