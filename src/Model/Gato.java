package Model;

import Service.Asegurable;
import Service.Vacunable;

import java.util.ArrayList;
import java.util.List;

public class Gato extends Animal implements Vacunable, Asegurable {

    private boolean esEsterilizado;
    private List<String> vacunas = new ArrayList<>();

    public Gato(String nombre, int edad, String duenio, boolean esEsterilizado) {
        super(nombre, edad, duenio);
        this.esEsterilizado = esEsterilizado;
    }

    @Override
    public double calcularCostoConsulta() {
        return 38000;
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
        return esEsterilizado ? 120000 : 200000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-GATO-" + nombre.toUpperCase();
    }
}