package Envios;
public class Env_Terrestre extends Envio {

    public Env_Terrestre(String remitente, String id, double peso, double distancia) {
        super(remitente, id, peso, distancia);
    }

    @Override
    public double calcularcosto() {
        double costoEnvioT = (getDistancia() * 1500) + (getPeso() * 2000);
        return costoEnvioT;
    }
}
