import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scaner = new Scanner(System.in);
        int opcion = 0;

        do { 
            System.out.println("");
            System.out.println("");
            System.out.println("   Veterinaria");
            System.out.println("______________________");
            System.out.println(">1-Registrar mascota<");
            System.out.println(">2-Agendar cita<");
            System.out.println(">3-Salir<");
            System.out.print("Selecciona una de las opciones: ");

            opcion = scaner.nextInt();
            scaner.nextLine();


            switch (opcion) {
                case 1 -> {
                    System.out.print("Escribe el nombre de tu mascota: ");
                    String nombre = scaner.nextLine();
                    System.out.print("Escribe el tipo de mascota: ");
                    String tipo = scaner.nextLine();
                    System.out.print("Escribe la edad de su mascota: ");
                    String edad = scaner.nextLine();
                    System.out.println("");
                    System.out.println("Datos registrados correctamente");
                    System.out.println("");
                    Mascota mascota = new Mascota(nombre, tipo, edad);
                    mascota.mostrarDatos();
                }
                case 2 -> {
                    System.out.print("Escribe la fecha deseada (DD/MM/YYYY): ");
                    String fecha = scaner.nextLine();
                    System.out.print("Escribe la hora deseada: ");
                    String hora = scaner.nextLine();
                    System.out.print("Escribe el motivo por el que se esta agendando la cita: ");
                    String motivo = scaner.nextLine();
                    System.out.println("");
                    System.out.println("Datos registrados correctamente");
                    System.out.println("");
                    Cita cita = new Cita(fecha, hora, motivo);
                    cita.mostrarDatosCita();
                }
                case 3 -> {
                    System.out.println("Cerrando consola...  Hata luego vuelva pronto");
                    System.out.println("");
                }
                default -> System.out.println("Esta opcion no esta disponible");
            }

        } while (opcion != 3);

        scaner.close();
    }
}
