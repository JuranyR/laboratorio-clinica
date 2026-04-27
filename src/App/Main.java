package App;

import Model.*;
import Org.Clinica;
import Service.Asegurable;
import Service.Vacunable;

public class Main {

    public static void main(String[] args) {

        Animal perro = new Perro("Max", 4, "Laura", "Labrador");
        Animal gato = new Gato("Michi", 2, "Carlos", true);
        Animal ave = new Ave("Piolin", 1, "Sofia", 30);

        perro.imprimirFicha();
        gato.imprimirFicha();
        ave.imprimirFicha();

        if (perro instanceof Vacunable) {
            Vacunable v = (Vacunable) perro;
            v.registrarVacuna("Rabia");
            v.registrarVacuna("Moquillo");
            System.out.println("Vacunas perro: " + v.getVacunasAplicadas());
        }

        if (gato instanceof Vacunable) {
            Vacunable v = (Vacunable) gato;
            v.registrarVacuna("Triple felina");
            v.registrarVacuna("Leucemia");
            System.out.println("Vacunas gato: " + v.getVacunasAplicadas());
        }

        Clinica clinica = new Clinica("VetCare", "Calle 123");

        Asegurable[] asegurables = {
                (Asegurable) perro,
                (Asegurable) gato,
                clinica
        };

        for (Asegurable a : asegurables) {
            System.out.println(a.obtenerNumeroPoliza() +
                    " - Prima: $" + a.calcularPrimaSeguro());
        }

        Animal conejo = new Conejo("Bunny", 3, "Ana");
        conejo.imprimirFicha();
    }
}
