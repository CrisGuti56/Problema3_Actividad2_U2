package Observatorio;

public class Observacion {
    private String periodo;
    private double distancia;
    private String unidadDistancia;
    private Ubicacion ubicacion;

    public Observacion(String periodo, double distancia, String unidadDistancia, Ubicacion ubicacion) {
        this.periodo = periodo;
        this.distancia = distancia;
        this.unidadDistancia = unidadDistancia;
        this.ubicacion = ubicacion;
    }

    public String getPeriodo() {
        return periodo;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getUnidadDistancia() {
        return unidadDistancia;
    }

    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public Desplazamiento obtenerDesplazamiento(Observacion observacionComparada) {

        if (observacionComparada == null) {
            throw new IllegalArgumentException("La observación comparada no puede ser null");
        }

        // Por regla matematica, solo vamos a convertir las latitudes en valor real con signo
        double lat1 = this.ubicacion.getHemisferioLatitudinal().equalsIgnoreCase("S")
                ? -this.ubicacion.getLatitud()
                : this.ubicacion.getLatitud();

        double lat2 = observacionComparada.getUbicacion().getHemisferioLatitudinal().equalsIgnoreCase("S")
                ? -observacionComparada.getUbicacion().getLatitud()
                : observacionComparada.getUbicacion().getLatitud();

        // Aqui tambien por regla matematica, pasamos la longitud a un valor real con signo
        double lon1 = this.ubicacion.getHemisferioLongitudinal().equalsIgnoreCase("O")
                ? -this.ubicacion.getLongitud()
                : this.ubicacion.getLongitud();

        double lon2 = observacionComparada.getUbicacion().getHemisferioLongitudinal().equalsIgnoreCase("O")
                ? -observacionComparada.getUbicacion().getLongitud()
                : observacionComparada.getUbicacion().getLongitud();

        // Calculamos las distancias
        double deltaLatitud = lat1 - lat2;
        double deltaLongitud = lon1 - lon2;
        double deltaDistancia = this.distancia - observacionComparada.getDistancia();

        // Devolvemos el nuevo desplazamiento
        return new Desplazamiento(deltaLatitud, deltaLongitud, deltaDistancia);

    }

    @Override
    public String toString() {
        return "Observatorio.Observacion:\n" +
                "  Periodo: " + periodo + "\n" +
                "  Distancia: " + distancia + " " + unidadDistancia + "\n" +
                ubicacion;
    }

}
