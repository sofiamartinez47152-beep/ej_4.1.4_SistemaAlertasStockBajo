public class Main {
    public static void main(String[] args){
        //Creamos un producto con stock inicial de 10 y umbral mínimo de 5
        Producto auriculares = new Producto("Auriculares Bluetooth", 10, 5);
        //Creamos los departamentos interesados (suscriptores)
        ObservadorStock compras = new DepartamentoCompras();
        ObservadorStock marketing = new SistemaMarketing();
        //Suscribimos ambos departamentos al producto
        auriculares.suscribir(compras);
        auriculares.suscribir(marketing);
        //Primera venta: quedan 6 unidades.
        //Como 6 no es menor que 5 entonces no va a notificar
        auriculares.vender(4);
        //Segunda venta: quedan 3 unidades
        //Como 3 es menor que 5 enotnces si notifica a Compras y Marketing
        auriculares.vender(3);
        //Tercera venta: quedan 0 unidades
        auriculares.vender(3);
    }
}