//Interfaz común para todos los subsistemas regulatorios del banco
public interface ObservadorRiesgo{
    String getNombre();
    void actualizar(String idCliente, String riesgoAnterior, String riesgoNuevo);
}