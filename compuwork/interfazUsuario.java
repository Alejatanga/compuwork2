package compuwork;


import java.util.Scanner;

public class interfazUsuario {
    public static Scanner sc = new Scanner(System.in);
public static void main(String[] args) {
    
    
}
    public static void capturarDatosEmpleado(){
        System.out.println("Ingrese el nombre del empleado:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese el id del empleado:");
        int id = sc.nextInt();
        sc.nextLine();//limpiar el buffer

        System.out.println("Datos guardados para: "+ nombre);
    }
    public static void mostrasMenu(){
        System.out.println("1 agregar empleado");
        System.out.println("2 listar empleado");
        System.out.println( "generar reporte de desempeño");
        System.out.println("3 salir");
    }

    public static void mostrarReporte(reporteDesempeno reporte){
        System.out.println("   Reporte de desempeno:   ");
        System.out.println("Nombre: "+ reporte.getNombreEmpleado());
        System.out.println("ID" + reporte.getIdEmpleado());
        System.out.println("evaluacion:" + reporte.getEvaluacion());
        System.out.println("Comentarios:" + reporte.getComentarios());
        System.out.println("                       ");
    }
}
