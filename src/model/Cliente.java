package model;

public class Cliente extends Persona {

    private String tipoTour;

    public Cliente(String nombre, String telefono, Direccion direccion, String email, String tipoTour) {
        super(nombre, telefono, direccion, email);
        this.tipoTour = tipoTour;
    }

    public String getTipoTour() {
        return tipoTour;
    }

    public void setTipoTour(String tipoTour) {
        this.tipoTour = tipoTour;
    }

    @Override
    public String toString() {
        return "\nCLIENTE" +
                "\nNombre: " + getNombre() +
                "\nTeléfono: " + getTelefono() +
                "\nEmail: " + getEmail() +
                "\nTipo de tour: " + tipoTour +
                "\n" + getDireccion();
    }
}
