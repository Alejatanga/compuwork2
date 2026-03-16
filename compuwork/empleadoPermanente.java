package compuwork;

public class empleadoPermanente extends Empleado {
    private double salarioBase;
    private String beneficios;
    

    public empleadoPermanente(int id, String nombre, String apellido, double salarioBase, String beneficios){
        super(id,nombre,apellido,"Permanente",salarioBase);
        this.salarioBase = salarioBase;
        this.beneficios = beneficios;
    }

    public double calcularSalario(){
        return salarioBase;
    }
    
}
