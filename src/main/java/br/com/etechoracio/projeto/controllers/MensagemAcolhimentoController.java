package br.com.etechoracio.projeto.controllers;

import br.com.etechoracio.projeto.entity.MensagemAcolhimento;
import br.com.etechoracio.projeto.repository.MensagemAcolhimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensagem")
public class MensagemAcolhimentoController {
    @Autowired
    private MensagemAcolhimentoRepository mensagemAcolhimentoRepository;

    @GetMapping
    public ResponseEntity<List<MensagemAcolhimento>> listar(){
        var l = mensagemAcolhimentoRepository.findAll();

        return ResponseEntity.ok(l);
    }

    @GetMapping("{id}")
    private ResponseEntity<MensagemAcolhimento> BuscarPorID(@PathVariable Long id){
        var l = mensagemAcolhimentoRepository.findById(id);
        if(l.isPresent()){
            return ResponseEntity.ok(l.get());
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<MensagemAcolhimento> SalvarMensagem(@RequestBody MensagemAcolhimento msg){
        var mensagem = mensagemAcolhimentoRepository.save(msg);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensagem);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> DeletarMensagem(@PathVariable Long id){
        var l = mensagemAcolhimentoRepository.findById(id);
        if(l.isPresent()){
            mensagemAcolhimentoRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }
}
