public class Mascota {
    String nombre;
    String tipo;
    String edad;

    public Mascota(String nombre, String tipo, String edad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.edad = edad;
    }

    public Mascota() {
    }

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo de animal: " + tipo);
        System.out.println("Edad: " + edad);
    }
}
