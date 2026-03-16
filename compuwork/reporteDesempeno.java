package compuwork;


import java.time.format.DateTimeFormatter;
import java. time.LocalDateTime;
class ReporteDesempeno{
private int id;
private Empleado empleado;
private int calificacion;
private String comentarios;
private LocalDateTime fechaReporte;

public ReporteDesempeno(int id, Empleado empleado, int calificacion, String comentarios){
   this.id = id;
   this.empleado = empleado;
   this.calificacion = calificacion;
   //validacion: si es menor a 0 ponemos 0. si es mayor a 10 ,ponemos 10
    if (calificacion<0 ){
      this . calificacion = 0;
    } else if (calificacion > 10){
      this.calificacion = 10;
    }  else {
      this.calificacion = calificacion;
    }
   this.comentarios = comentarios;
   this.fechaReporte = LocalDateTime.now();


 public void mostrarReporte() {
   DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH :mm :ss");
   System.out.println("Reporte  de desempeno   " );
   System.out.println ( " empleado: " + empleado.getNombre() + " "+ empleado.getApellido());
   System.out.println("calificacion:" + calificacion +"/10");
   System.out.println("comentarios:" + comentarios);
   System.out.println("Fecha :" + fechaReporte.format(formatter));
   System.out.println("                      ");

 }

}
}


        
   
    

