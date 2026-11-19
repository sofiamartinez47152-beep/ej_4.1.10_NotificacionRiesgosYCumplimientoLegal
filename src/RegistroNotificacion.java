import java.util.List;

//Clase inmutable que guarda el resultado de una notificación para auditoría
public final class RegistroNotificacion {
    private final String idCliente;
    private final String cambioRiesgo;
    private final List<String> exitosos;
    private final List<String> fallidos;

    public RegistroNotificacion(String idCliente, String cambioRiesgo, List<String> exitosos, List<String> fallidos){
        this.idCliente = idCliente;
        this.cambioRiesgo = cambioRiesgo;
        //List.copyOf crea copias que no se pueden modificar desde afuera
        this.exitosos = List.copyOf(exitosos);
        this.fallidos = List.copyOf(fallidos);
    }
    public String getIdCliente(){
        return idCliente;
    }
    public String getCambioRiesgo(){
        return cambioRiesgo;
    }
    public List<String> getExitosos(){
        return exitosos;
    }
    public List<String> getFallidos(){
        return fallidos;
    }
}