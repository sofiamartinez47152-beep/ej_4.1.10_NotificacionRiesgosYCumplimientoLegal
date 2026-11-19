public class SistemaReportesRegulatorios implements ObservadorRiesgo{
    @Override
    public String getNombre(){
        return "Reportes Regulatorios";
    }
    @Override
    public void actualizar(String idCliente, String riesgoAnterior, String riesgoNuevo) {
        System.out.println("Reportes Regulatorios: Generando informe obligatorio por cambio a riesgo " +riesgoNuevo);
    }
}
