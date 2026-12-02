package br.com.etechoracio.projeto.controllers;

import br.com.etechoracio.projeto.entity.MensagemAcolhimento;
import br.com.etechoracio.projeto.enums.GrauUrgenciaEnum;
import br.com.etechoracio.projeto.repository.MensagemAcolhimentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/acolhimento")
public class MensagemAcolhimentoController {
    @Autowired
    private MensagemAcolhimentoRepository mensagemAcolhimentoRepository;

    @GetMapping
    public ResponseEntity<List<MensagemAcolhimento>> listar(){
        var l = mensagemAcolhimentoRepository.findAll();
        if(l.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        else {
            return ResponseEntity.ok(l);
        }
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
        msg.setDataEnvio(LocalDateTime.now());
        msg.setRespondida(false);
        var texto = msg.getConteudo().toLowerCase();

        if (texto.contains("urgente") || texto.contains("socorro") || texto.contains("crise")){
            msg.setGrauUrgencia(GrauUrgenciaEnum.ALTA);
        } else if (texto.contains("ansiedade") || texto.contains("triste") || texto.contains("conflito")) {
            msg.setGrauUrgencia(GrauUrgenciaEnum.MEDIA);
        }
        else{
            msg.setGrauUrgencia(GrauUrgenciaEnum.BAIXA);
        }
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

    @PostMapping("{id}/atender")
    public ResponseEntity<MensagemAcolhimento> MensagemRespondida(@PathVariable Long id){
        var l = mensagemAcolhimentoRepository.findById(id);
        if(l.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        var msgEncontrada = l.get();
        msgEncontrada.setRespondida(true);

        var msgSalva = mensagemAcolhimentoRepository.save(msgEncontrada);
        return ResponseEntity.status(HttpStatus.OK).body(msgSalva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MensagemAcolhimento> ModificarUrgencia(@RequestBody MensagemAcolhimento msg, @PathVariable Long id){
        var l = mensagemAcolhimentoRepository.findById(id);
        if(l.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        var mensagem = mensagemAcolhimentoRepository.save(msg);
        return ResponseEntity.status(HttpStatus.CREATED).body(mensagem);
    }
}
