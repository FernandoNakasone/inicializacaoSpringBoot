package br.fiap.InicializacaoSprintBoot.controller0;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/msg")
    public Map<String,String> msg(@RequestParam String nome){
        return Map.of("mensagem", "Hello world!! , hello " + nome);
    }

    @GetMapping("/soma")
    public Map<String,Integer> somar (@RequestParam int a,@RequestParam int b){
        return Map.of("Resultado:",a+b);
    }
}
