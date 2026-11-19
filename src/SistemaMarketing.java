//Suscriptor concreto: decide qué campaña activar según si aún quedan unidades o se agotó
public class SistemaMarketing implements ObservadorStock{
    @Override
    public void actualizar(String nombreProducto, int stockActual, int umbralMinimo){
        if(stockActual == 0){
            System.out.println(" -> [MARKETING] '" +nombreProducto+ "' agotado. Pausando anuncios activos.");
        }else{
            System.out.println(" -> [MARKETING] Quedan solo " +stockActual+ " unidades de '" +nombreProducto+ "'. Activando campaña de liquidación '¡Últimas unidades!'.");
        }
    }
}