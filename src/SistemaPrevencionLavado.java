public class SistemaPrevencionLavado implements ObservadorRiesgo{
    @Override
    public String getNombre(){
        return "Prevención de Lavado (AML)";
    }
    @Override
    public void actualizar(String idCliente, String riesgoAnterior, String riesgoNuevo){
        //Simulo un fallo si el cliente pasa a riesgo ALTO para probar el aislamiento de errores
        if(riesgoNuevo.equalsIgnoreCase("ALTO")){
            throw new RuntimeException("Timeout al consultar listas internacionales");
        }
        System.out.println("Prevención de Lavado: Análisis completado sin alertas para cliente " +idCliente);
    }
}