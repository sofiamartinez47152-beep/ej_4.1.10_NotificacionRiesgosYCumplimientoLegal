public class SistemaCumplimientoLegal implements ObservadorRiesgo{
    @Override
    public String getNombre(){
        return "Cumplimiento Legal";
    }
    @Override
    public void actualizar(String idCliente, String riesgoAnterior, String riesgoNuevo){
        System.out.println("Cumplimiento Legal: Revisando normativa vigente para cliente " +idCliente);
    }
}