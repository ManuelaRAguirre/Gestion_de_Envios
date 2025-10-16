package Envios;
public class Env_Aereo extends Envio {

    public Env_Aereo(String remitente, String id, double peso, double distancia) {
        super(remitente, id, peso, distancia);
    }

    @Override
    public double calcularcosto() {
        double costoEnvioA = (getPeso() * 4000) + (getDistancia() * 5000);
        return costoEnvioA;
    }
}
