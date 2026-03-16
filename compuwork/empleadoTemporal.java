package compuwork;

public class empleadoTemporal extends Empleado {
    private int duracionContrato;
    private int horasTrabajadas;
    private double tarifaPorHoras;


    public empleadoTemporal(int id, String nombre, String apellido, int duracionContrato, int horasTrabajadas, double tarifaPorHora){
        super(id, nombre, apellido,"temporal",0.0);
        this.duracionContrato = duracionContrato;
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHoras = tarifaPorHora;
    }

      @Override
    public double calcularSalario(){
        return horasTrabajadas*tarifaPorHoras;
    }


}
 
    

