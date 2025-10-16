package Envios;
public class Env_Maritimo extends Envio {

    public Env_Maritimo(String remitente, String id, double peso, double distancia) {
        super(remitente, id, peso, distancia);
    }

    @Override
    public double calcularcosto() {
        double costoEnvioM = (getDistancia() * 800) + (getPeso() * 1000);
        return costoEnvioM;
    }
}
