package Model;

import Service.Asegurable;
import Service.Vacunable;

import java.util.ArrayList;
import java.util.List;

public class Perro extends Animal implements Vacunable, Asegurable {

    private String raza;
    private List<String> vacunas = new ArrayList<>();

    public Perro(String nombre, int edad, String duenio, String raza) {
        super(nombre, edad, duenio);
        this.raza = raza;
    }

    @Override
    public double calcularCostoConsulta() {
        return 45000 + (edad * 3000);
    }

    @Override
    public void registrarVacuna(String nombre) {
        vacunas.add(nombre);
    }

    @Override
    public int getVacunasAplicadas() {
        return vacunas.size();
    }

    @Override
    public double calcularPrimaSeguro() {
        return edad * 80000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-PERRO-" + nombre.toUpperCase();
    }
}
