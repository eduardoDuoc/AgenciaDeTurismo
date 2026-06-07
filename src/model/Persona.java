package model;

public class Persona {

    private String nombre;
    private String telefono;
    private String email;
    private Direccion direccion;


    public Persona(String nombre, String telefono, Direccion direccion, String email) {

        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.direccion = direccion;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Persona -> Nombre: " + nombre +
                ", Teléfono: " + telefono +
                ", Email: " + email +
                ", " + direccion;
    }
}
