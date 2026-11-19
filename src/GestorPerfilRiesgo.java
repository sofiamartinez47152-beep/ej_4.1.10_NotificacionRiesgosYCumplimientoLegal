import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorPerfilRiesgo{
    //Uso CopyOnWriteArrayList para que sea segura si varios hilos suscriben o notifican al mismo tiempo
    private final List<ObservadorRiesgo> observadores;

    public GestorPerfilRiesgo(){
        this.observadores = new CopyOnWriteArrayList<>();
    }
    public void suscribir(ObservadorRiesgo observador){
        if(observador != null && !observadores.contains(observador)){
            observadores.add(observador);
        }
    }
    public void desuscribir(ObservadorRiesgo observador){
        observadores.remove(observador);
    }
    //Cambia el perfil de riesgo, notifica en orden y devuelve el registro inmutable del proceso
    public RegistroNotificacion cambiarPerfilRiesgo(String idCliente, String riesgoAnterior, String riesgoNuevo){
        System.out.println("\n[Banco] Cliente " +idCliente+ " cambió de riesgo " +riesgoAnterior+ " a " +riesgoNuevo);

        List<String> exitosos = new ArrayList<>();
        List<String> fallidos = new ArrayList<>();
        //Recorro los observadores de forma secuencial aislando cualquier error individual
        for(ObservadorRiesgo observador : observadores){
            try{
                observador.actualizar(idCliente, riesgoAnterior, riesgoNuevo);
                exitosos.add(observador.getNombre());
            }catch(Exception e){
                //Si un sistema falla, guardo la incidencia y el ciclo sigue con el próximo
                fallidos.add(observador.getNombre()+ " (Error: " +e.getMessage()+ ")");
            }
        }
        //Devuelvo el registro ya cerrado e inmutable
        return new RegistroNotificacion(idCliente, riesgoAnterior+ " -- " + riesgoNuevo, exitosos, fallidos);
    }
}