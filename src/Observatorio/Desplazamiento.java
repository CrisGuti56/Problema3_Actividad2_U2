package Observatorio;

public class Desplazamiento {
    private double latitudDelta;
    private double longitudDelta;
    private double distanciaDelta;

    public Desplazamiento(double latitudDelta, double longitudDelta, double distanciaDelta) {
        this.latitudDelta = latitudDelta;
        this.longitudDelta = longitudDelta;
        this.distanciaDelta = distanciaDelta;
    }

    public double getLatitudDelta() {
        return latitudDelta;
    }

    public double getLongitudDelta() {
        return longitudDelta;
    }

    public double getDistanciaDelta() {
        return distanciaDelta;
    }

    @Override
    public String toString() {
        return "Observatorio.Desplazamiento:\n" +
                "  -Latitud Delta: " + latitudDelta + "\n" +
                "  -Longitud Delta: " + longitudDelta + "\n" +
                "  -Distancia Delta: " + distanciaDelta + "\n";
    }
}
