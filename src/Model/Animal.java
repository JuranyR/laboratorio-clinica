package Model;

public abstract class Animal {

    protected String nombre;
    protected int edad;
    protected String duenio;

    public Animal(String nombre, int edad, String duenio) {
        this.nombre = nombre;
        this.edad = edad;
        this.duenio = duenio;
    }

    public abstract double calcularCostoConsulta();

    public void imprimirFicha() {
        System.out.println("🐾 Ficha del Animal");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Dueño: " + duenio);
        System.out.println("Costo próxima consulta: $" + calcularCostoConsulta());
        System.out.println("-----------------------------------");
    }
}