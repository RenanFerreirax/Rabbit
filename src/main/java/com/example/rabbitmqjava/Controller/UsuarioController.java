package com.example.rabbitmqjava.Controller;

import com.example.rabbitmqjava.dto.UsuarioDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/usuario")
public class UsuarioController {
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @PostMapping
    public  void enviarMensagemFila(){
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        usuarioDTO.setNome("CojoDisplo");
        usuarioDTO.setSobrenome("BRiggs");
        usuarioDTO.setCpf("13223344455");
        rabbitTemplate.convertAndSend("fila-ecommerce", usuarioDTO);
    }
}
