package com.sige.app.controller;

import com.sige.app.model.Evento;
import com.sige.app.model.Ingresso;
import com.sige.app.model.Participante;
import com.sige.app.model.Usuario;
import com.sige.app.service.SigeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SigeController {
    private final SigeService sigeService;

    public SigeController(SigeService sigeService) {
        this.sigeService = sigeService;
    }

    @GetMapping("/health")
    public String health() {
        return "SIGE Spring Boot está ativo";
    }

    @GetMapping("/usuarios")
    public List<Usuario> listarUsuarios() {
        return sigeService.listarUsuarios();
    }

    @GetMapping("/eventos")
    public List<Evento> listarEventos() {
        return sigeService.listarEventos();
    }

    @GetMapping("/participantes")
    public List<Participante> listarParticipantes() {
        return sigeService.listarParticipantes();
    }

    @GetMapping("/ingressos")
    public List<Ingresso> listarIngressos() {
        return sigeService.listarIngressos();
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestParam String login, @RequestParam String senha) {
        return sigeService.autenticar(login, senha)
                .map(usuario -> ResponseEntity.ok((Object) usuario))
                .orElseGet(() -> ResponseEntity.status(401).body("Credenciais inválidas"));
    }

    @PostMapping("/participantes")
    public Participante cadastrarParticipante(@RequestBody Participante participante) {
        return sigeService.cadastrarParticipante(participante);
    }

    @GetMapping("/eventos/{id}")
    public ResponseEntity<Evento> buscarEventoPorId(@PathVariable Long id) {
        return sigeService.buscarEventoPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/eventos")
    public ResponseEntity<Evento> criarEvento(@RequestBody Evento evento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sigeService.criarEvento(evento));
    }

    @PutMapping("/eventos/{id}")
    public ResponseEntity<Evento> atualizarEvento(@PathVariable Long id, @RequestBody Evento evento) {
        return ResponseEntity.ok(sigeService.atualizarEvento(id, evento));
    }

    @DeleteMapping("/eventos/{id}")
    public ResponseEntity<Void> excluirEvento(@PathVariable Long id) {
        sigeService.excluirEvento(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/participantes/{id}")
    public ResponseEntity<Participante> buscarParticipantePorId(@PathVariable Long id) {
        return sigeService.buscarParticipantePorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/participantes/{id}")
    public ResponseEntity<Participante> atualizarParticipante(@PathVariable Long id, @RequestBody Participante participante) {
        return ResponseEntity.ok(sigeService.atualizarParticipante(id, participante));
    }

    @PostMapping("/ingressos")
    public Ingresso emitirIngresso(@RequestParam Long eventoId, @RequestParam Long participanteId) {
        return sigeService.emitirIngresso(eventoId, participanteId);
    }

    @GetMapping("/ingressos/{codigo}")
    public ResponseEntity<?> buscarIngresso(@PathVariable String codigo) {
        return sigeService.buscarIngresso(codigo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/ingressos/validar")
    public Ingresso validarIngresso(@RequestParam String codigo) {
        return sigeService.validarIngresso(codigo);
    }
}
