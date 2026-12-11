package cl.ufro.isoft.rickmorty.exception;

public class LocationNotFoundException extends RuntimeException {
    public LocationNotFoundException(Integer id) {
        super("Ubicación '" + id + "' no encontrada");
    }
}