import java.util.ArrayList;
import java.util.List;

public class Producto{
    //Datos encapsulados: nadie afuera puede modificar el stock directamente
    private final String nombre;
    private int stockActual;
    private final int umbralMinimo;
    private final List<ObservadorStock> suscriptores;

    public Producto(String nombre, int stockInicial, int umbralMinimo){
        this.nombre = nombre;
        this.stockActual = stockInicial;
        this.umbralMinimo = umbralMinimo;
        this.suscriptores = new ArrayList<>();
    }
    //Agrega un departamento a la lista de alertas
    public void suscribir(ObservadorStock suscriptor){
        if(suscriptor != null && !suscriptores.contains(suscriptor)){
            suscriptores.add(suscriptor);
        }
    }
    //Saca un departamento de la lista de alertas
    public void desuscribir(ObservadorStock suscriptor){
        suscriptores.remove(suscriptor);
    }
    //Avisa a todos los departamentos suscriptos pasando el contexto actual
    private void notificarSuscriptores(){
        for(ObservadorStock suscriptor : new ArrayList<>(suscriptores)){
            suscriptor.actualizar(nombre, stockActual, umbralMinimo);
        }
    }
    //Lógica de negocio controlada: simula una venta y evalúa el umbral crítico
    public void vender(int cantidad){
        //Protegemos el inventario contra valores inválidos o ventas sin stock suficiente
        if(cantidad <= 0){
            System.out.println("\n[Producto: " +nombre+ "] Error: la cantidad a vender debe ser mayor a 0.");
            return;
        }
        if(cantidad > stockActual){
            System.out.println("\n[Producto: " +nombre+ "] Error: stock insuficiente (disponible: " +stockActual+ ").");
            return;
        }
        //Descontamos el stock
        this.stockActual -= cantidad;
        System.out.println("\n[Venta] Se vendieron " +cantidad+ " unidades de '" +nombre+ "'. Stock restante: " +stockActual);
        //Regla condicional: SOLO notificamos si el stock descendió por debajo del umbral mínimo
        if (this.stockActual < this.umbralMinimo){
            notificarSuscriptores();
        }
    }
    //Getters de solo lectura (sin setters públicos para proteger el estado)
    public String getNombre(){
        return nombre;
    }
    public int getStockActual(){
        return stockActual;
    }
    public int getUmbralMinimo(){
        return umbralMinimo;
    }
}