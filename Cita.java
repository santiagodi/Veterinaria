public class Cita {
    String fecha;
    String hora;
    String motivo;

    public Cita(String fecha, String hora, String motivo){
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public void mostrarDatosCita() {
         System.out.println(fecha + " - " + hora + " - Por el motivo: " + motivo);
    }
}

