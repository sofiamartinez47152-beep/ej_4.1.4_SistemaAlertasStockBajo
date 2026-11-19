//Contrato común: envía los datos clave del producto para que cada departamento decida qué acción tomar según el nivel de stock recibido.
public interface ObservadorStock{
    void actualizar(String nombreProducto, int stockActual, int umbralMinimo);
}