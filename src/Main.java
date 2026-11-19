public class Main {
    public static void main(String[] args) {
        GestorPerfilRiesgo gestor = new GestorPerfilRiesgo();
        //Instancio los tres subsistemas obligatorios
        ObservadorRiesgo legal = new SistemaCumplimientoLegal();
        ObservadorRiesgo lavado = new SistemaPrevencionLavado();
        ObservadorRiesgo reportes = new SistemaReportesRegulatorios();
        //Los suscribo al gestor de riesgos
        gestor.suscribir(legal);
        gestor.suscribir(lavado);
        gestor.suscribir(reportes);
        //Caso 1: Todos los subsistemas funcionan bien
        RegistroNotificacion registro1 = gestor.cambiarPerfilRiesgo("CLI-001", "BAJO", "MEDIO");
        mostrarRegistro(registro1);
        //Caso 2: Falla Prevención de Lavado, pero Reportes Regulatorios se ejecuta igual
        RegistroNotificacion registro2 = gestor.cambiarPerfilRiesgo("CLI-002", "MEDIO", "ALTO");
        mostrarRegistro(registro2);
    }
    //Metodo auxiliar para imprimir el resumen del registro inmutable
    private static void mostrarRegistro(RegistroNotificacion registro){
        System.out.println("- Registro de Auditoría (" +registro.getIdCliente()+ " | " +registro.getCambioRiesgo()+ "):");
        System.out.println("Notificados con éxito: " +registro.getExitosos());
        System.out.println("Con incidencias: " +registro.getFallidos());
    }
}