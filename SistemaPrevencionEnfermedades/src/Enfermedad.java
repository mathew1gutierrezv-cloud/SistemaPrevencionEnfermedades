public class Enfermedad {

    private String nombre;
    private String sintomas;
    private String transmision;
    private String prevencion;

    public Enfermedad(String nombre, String sintomas, String transmision, String prevencion) {
        this.nombre = nombre;
        this.sintomas = sintomas;
        this.transmision = transmision;
        this.prevencion = prevencion;
    }

    public String getNombre() {
        return nombre;
    }

    public String toString() {
        return "Nombre: " + nombre +
                "\nSíntomas: " + sintomas +
                "\nTransmisión: " + transmision +
                "\nPrevención: " + prevencion +
                "\n----------------------\n";
    }
}