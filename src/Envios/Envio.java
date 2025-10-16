package Envios;
public abstract class Envio {
    private String remitente, id;
    private double peso, distancia;

    public Envio(String remitente, String id, double peso, double distancia) {
        this.remitente = remitente;
        this.id = id;
        this.peso = peso;
        this.distancia = distancia;
    }

    public String getRemitente() {
        return remitente;
    }

    public String getId() {
        return id;
    }

    public double getPeso() {
        return peso;
    }

    public double getDistancia() {
        return distancia;
    }

    public abstract double calcularcosto();
}