package model;

public class GuiaTuristico extends Persona {

    private String especialidad;

    public GuiaTuristico(String nombre, String telefono, Direccion direccion, String email, String especialidad) {
        super(nombre, telefono, direccion, email);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "\nGUÍA TURÍSTICO" +
                "\nNombre: " + getNombre() +
                "\nTeléfono: " + getTelefono() +
                "\nEmail: " + getEmail() +
                "\nEspecialidad: " + especialidad +
                "\n" + getDireccion();
    }
}
