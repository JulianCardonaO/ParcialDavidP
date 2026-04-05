import java.util.ArrayList;

public class SistemaEnvios {

    private ArrayList<Envio> lista = new ArrayList<>();

    public void agregarEnvio(Envio e) {
        lista.add(e);
    }

    public void retirarEnvio(String codigo) {
        lista.removeIf(e -> e.getCodigo().equals(codigo));
    }

    public String listarEnvios() {
        String resultado = "";
        for (Envio e : lista) {
            resultado += e.toString() + "\n";
        }
        return resultado;
    }
}