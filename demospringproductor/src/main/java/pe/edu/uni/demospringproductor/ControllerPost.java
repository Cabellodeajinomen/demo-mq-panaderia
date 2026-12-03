package pe.edu.uni.demospringproductor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

@RestController
public class ControllerPost {

    @Autowired
    JmsTemplate jmsTemplate;

    // PRODUCTOR: recibe el pedido por POST y lo envía a la cola
    @PostMapping("/insumos/enviar")
    public PedidoInsumos enviarPedido(@RequestBody PedidoInsumos pedido) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(pedido);
        jmsTemplate.convertAndSend("cola.panaderia", json);
        System.out.println(">>> Mensaje enviado correctamente a MQ: " + json);
        return pedido;
    }
}
