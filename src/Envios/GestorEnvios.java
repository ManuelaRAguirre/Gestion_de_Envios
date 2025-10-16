package Envios;

import java.util.ArrayList;
import java.util.List;

public class GestorEnvios {

    private List<Envio> listaEnvios;

    public GestorEnvios() {
        listaEnvios = new ArrayList<>();
    }

    public void agregarEnvio(Envio envio) {
        listaEnvios.add(envio);
    }

    public boolean eliminarEnvio(String id) {
        for (Envio e : listaEnvios) {
            if (e.getId().equalsIgnoreCase(id)) {
                listaEnvios.remove(e);
                return true;
            }
        }
        
        return false;
    }

    public List<Envio> getListaEnvios() {
        return listaEnvios;
    }

    

}
