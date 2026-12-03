package pe.edu.uni.demospringproductor;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    // CONSUMIDOR: escucha la cola y procesa cada mensaje que llega
    @JmsListener(destination = "cola.panaderia")
    public void recibirMensaje(String mensaje) {
        System.out.println("<<< Mensaje recibido: " + mensaje);
        ObjectMapper om = new ObjectMapper();
        PedidoInsumos pedido = om.readValue(mensaje, PedidoInsumos.class);
        System.out.println("Panadería: " + pedido.panaderia());
        System.out.println("Fecha: " + pedido.fecha());
        for (PedidoInsumos.ItemInsumo item : pedido.items()) {
            System.out.println(" - " + item.insumo() + " | " + item.cantidad() + " " + item.unidad());
        }
    }
}
