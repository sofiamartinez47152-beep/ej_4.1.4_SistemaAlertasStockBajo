//Suscriptor concreto: calcula cuántas unidades pedir según el stock restante
public class DepartamentoCompras implements ObservadorStock{
    @Override
    public void actualizar(String nombreProducto, int stockActual, int umbralMinimo){
        //Decide la cantidad a reponer para volver al doble del umbral mínimo
        int cantidadAReponer = (umbralMinimo * 2) - stockActual;
        if(stockActual == 0){
            System.out.println(" -> [COMPRAS - URGENTE] '" +nombreProducto+ "' sin stock. Generando orden prioritaria por " +cantidadAReponer+ " unidades.");
        }else{
            System.out.println(" -> [COMPRAS] Stock bajo en '" +nombreProducto+ "' (" +stockActual+ " u.). Generando orden de reabastecimiento por " +cantidadAReponer+ " unidades.");
        }
    }
}