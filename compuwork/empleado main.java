package compuwork;


abstract class Empleado{
    
    private int id;
    private String nombre;
    private String apellido;
    private String tipoEmpleado;
    private Departamento departamento;
    private double salario;
    
    public Empleado(int id, String nombre, String apellido, String tipoEmpleado,double salario){
        this.id = id;
        this.nombre = nombre;
        this . apellido = apellido;
        this. tipoEmpleado = tipoEmpleado;
        this. salario = salario;
    }

    public void asignarDepartamento(Departamento departamento){
        this.departamento = departamento;
        departamento.agregarEmpleado(this);
    }

    public abstract double calcularSalario();
}


    


