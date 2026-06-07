package model;

public class Direccion {

    private String pais;
    private String ciudad;
    private String calle;
    private String region;

    public Direccion(String pais, String ciudad, String calle, String region) {

        this.pais = pais;
        this.ciudad = ciudad;
        this.calle = calle;
        this.region = region;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    @Override
    public String toString() {
        return "\nDirección:" +
                "\nPaís: " + pais +
                "\nCiudad: " + ciudad +
                "\nCalle: " + calle +
                "\nRegión: " + region;
    }
}
