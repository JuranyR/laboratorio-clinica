package Model;

public class Ave extends Animal {

    private double pesoGramos;

    public Ave(String nombre, int edad, String duenio, double pesoGramos) {
        super(nombre, edad, duenio);
        this.pesoGramos = pesoGramos;
    }

    @Override
    public double calcularCostoConsulta() {
        return 28000 + (pesoGramos * 500);
    }
}