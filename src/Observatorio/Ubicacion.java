package Observatorio;

public class Ubicacion {
    private double latitud;
    private String hemisferioLatitudinal;
    private double longitud;
    private String hemisferioLongitudinal;

    public Ubicacion (double latitud, String hemisferioLatitudinal, double longitud, String hemisferioLongitudinal) {
        this.latitud = latitud;
        this.hemisferioLatitudinal = hemisferioLatitudinal;
        this.longitud = longitud;
        this.hemisferioLongitudinal = hemisferioLongitudinal;
    }

    public double getLatitud() {
        return latitud;
    }

    public String getHemisferioLatitudinal() {
        return hemisferioLatitudinal;
    }

    public double getLongitud() {
        return longitud;
    }

    public String getHemisferioLongitudinal() {
        return hemisferioLongitudinal;
    }

    @Override
    public String toString() {
        return "Observatorio.Ubicacion:\n" +
                "  Latitud: " + latitud + "° " + hemisferioLatitudinal + "\n" +
                "  Longitud: " + longitud + "° " + hemisferioLongitudinal + "\n";
    }
}
