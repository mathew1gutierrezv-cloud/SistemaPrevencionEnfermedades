import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorEnfermedades {

    private ArrayList<Enfermedad> lista = new ArrayList<>();

    public void agregarEnfermedad(Enfermedad e) {
        lista.add(e);
        guardarEnArchivo(e);
    }

    public String listarEnfermedades() {
        StringBuilder sb = new StringBuilder();
        for (Enfermedad e : lista) {
            sb.append(e.toString());
        }
        return sb.toString();
    }

    private void guardarEnArchivo(Enfermedad e) {
        try {
            FileWriter writer = new FileWriter("enfermedades.txt", true);
            writer.write(e.toString());
            writer.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}