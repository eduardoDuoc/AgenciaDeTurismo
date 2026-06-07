package app;

import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;

public class Main {

    public static void main(String[] args) {

        Direccion direccionCliente1 = new Direccion("Chile", "Santiago", "Las brisas", "Metropolitana");
        Direccion direccionCliente2 = new Direccion("Chile", "Viña del mar", "Avenida Libertad", "Valparaiso");
        Direccion direccionCliente3 = new Direccion("Chile", "Concepcion", "O'higgins", "BioBio");
        Direccion direccionGuia1 = new Direccion("Chile", "Santiago", "Providencia", "Metropolitana");
        Direccion direccionGuia2 = new Direccion("Chile", "Santiago", "San Alfonso", "Metropolitana");
        Direccion direccionGuia3 = new Direccion("Chile", "Puerto Varas", "Del Salvador", "Los Lagos");

        Cliente cliente1 = new Cliente("Eduardo", "954125412", direccionCliente1, "Eduardo_1@gmail.com", "Tour gastronómico");
        Cliente cliente2 = new Cliente("Sebastian", "959995412", direccionCliente2, "Sebastian_1@gmail.com", "Tour cultural");
        Cliente cliente3 = new Cliente("Mauricio", "912325412", direccionCliente3, "Mauricio_1@gmail.com", "Tour lacustre");

        GuiaTuristico guiaTuristico1 = new GuiaTuristico("Catalina", "948896541", direccionGuia1, "Catalina2@gmail.com", "Tour gastronómico");
        GuiaTuristico guiaTuristico2 = new GuiaTuristico("Juan", "911116541", direccionGuia2, "Juan2@gmail.com", "Tour cultural");
        GuiaTuristico guiaTuristico3 = new GuiaTuristico("Valentina", "932145678", direccionGuia3, "Valentina3@gmail.com", "Tour lacustre");

        System.out.println(cliente1);
        System.out.println(guiaTuristico1);

        System.out.println("\n------------------------------\n");

        System.out.println(cliente2);
        System.out.println(guiaTuristico2);

        System.out.println("\n------------------------------\n");

        System.out.println(cliente3);
        System.out.println(guiaTuristico3);



    }
}
