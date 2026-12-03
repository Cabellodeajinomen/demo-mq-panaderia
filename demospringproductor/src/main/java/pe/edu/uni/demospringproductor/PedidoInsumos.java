package pe.edu.uni.demospringproductor;

import java.util.List;

// Mensaje: Pedido de insumos de panadería
// 2 datos generales (panaderia, fecha) + lista de ítems con 3 campos (insumo, cantidad, unidad)
public record PedidoInsumos(String panaderia, String fecha, List<ItemInsumo> items) {

    public record ItemInsumo(String insumo, int cantidad, String unidad) {}
}
