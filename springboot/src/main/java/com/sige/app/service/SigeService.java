package com.sige.app.service;

import com.sige.app.model.Evento;
import com.sige.app.model.Ingresso;
import com.sige.app.model.Participante;
import com.sige.app.model.TipoEvento;
import com.sige.app.model.Usuario;
import com.sige.app.repository.EventoRepository;
import com.sige.app.repository.IngressoRepository;
import com.sige.app.repository.ParticipanteRepository;
import com.sige.app.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SigeService {
    private final UsuarioRepository usuarioRepository;
    private final EventoRepository eventoRepository;
    private final ParticipanteRepository participanteRepository;
    private final IngressoRepository ingressoRepository;

    public SigeService(UsuarioRepository usuarioRepository,
                      EventoRepository eventoRepository,
                      ParticipanteRepository participanteRepository,
                      IngressoRepository ingressoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.eventoRepository = eventoRepository;
        this.participanteRepository = participanteRepository;
        this.ingressoRepository = ingressoRepository;
    }

    public void seedData() {
        if (usuarioRepository.count() == 0) {
            usuarioRepository.save(new Usuario("Admin Sistema", "admin", "admin123", "ADMIN"));
            usuarioRepository.save(new Usuario("João Organizador", "joao", "joao123", "ORGANIZADOR"));
        }

        if (eventoRepository.count() == 0) {
            eventoRepository.save(new Evento("Workshop Java Avançado", "Técnicas avançadas de Java", LocalDateTime.now().plusDays(10), 5, TipoEvento.WORKSHOP, "Sala Tecnologia"));
            eventoRepository.save(new Evento("Palestra Inteligência Artificial", "Tendências em IA", LocalDateTime.now().plusDays(20), 50, TipoEvento.PALESTRA, "Auditório Central"));
            eventoRepository.save(new Evento("Feira de Tecnologia 2026", "Mostra de inovações", LocalDateTime.now().plusDays(5), 200, TipoEvento.FEIRA, "Pavilhão Expo"));
        }
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public List<Evento> listarEventos() {
        return eventoRepository.findAll();
    }

    public List<Participante> listarParticipantes() {
        return participanteRepository.findAll();
    }

    public List<Ingresso> listarIngressos() {
        return ingressoRepository.findAll();
    }

    public Optional<Usuario> autenticar(String login, String senha) {
        return usuarioRepository.findByLogin(login)
                .filter(usuario -> usuario.getSenha().equals(senha));
    }

    public Participante cadastrarParticipante(Participante participante) {
        if (participanteRepository.findByCpf(participante.getCpf()).isPresent()) {
            throw new IllegalArgumentException("CPF já cadastrado.");
        }
        return participanteRepository.save(participante);
    }

    public Optional<Evento> buscarEventoPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public Evento criarEvento(Evento evento) {
        return eventoRepository.save(evento);
    }

    public Evento atualizarEvento(Long id, Evento eventoAtualizado) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado"));
        evento.setTitulo(eventoAtualizado.getTitulo());
        evento.setDescricao(eventoAtualizado.getDescricao());
        evento.setDataHora(eventoAtualizado.getDataHora());
        evento.setCapacidade(eventoAtualizado.getCapacidade());
        evento.setTipo(eventoAtualizado.getTipo());
        evento.setLocal(eventoAtualizado.getLocal());
        return eventoRepository.save(evento);
    }

    public void excluirEvento(Long id) {
        if (!eventoRepository.existsById(id)) {
            throw new IllegalArgumentException("Evento não encontrado");
        }
        eventoRepository.deleteById(id);
    }

    public Optional<Participante> buscarParticipantePorId(Long id) {
        return participanteRepository.findById(id);
    }

    public Participante atualizarParticipante(Long id, Participante participanteAtualizado) {
        Participante participante = participanteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Participante não encontrado"));
        participante.setNome(participanteAtualizado.getNome());
        participante.setCpf(participanteAtualizado.getCpf());
        participante.setEmail(participanteAtualizado.getEmail());
        return participanteRepository.save(participante);
    }

    public Ingresso emitirIngresso(Long eventoId, Long participanteId) {
        Evento evento = eventoRepository.findById(eventoId).orElseThrow(() -> new IllegalArgumentException("Evento não encontrado"));
        Participante participante = participanteRepository.findById(participanteId).orElseThrow(() -> new IllegalArgumentException("Participante não encontrado"));

        Ingresso ingresso = new Ingresso(UUID.randomUUID().toString().substring(0, 8).toUpperCase(), evento, participante);
        return ingressoRepository.save(ingresso);
    }

    public Optional<Ingresso> buscarIngresso(String codigo) {
        return ingressoRepository.findByCodigo(codigo);
    }

    public Ingresso validarIngresso(String codigo) {
        Ingresso ingresso = ingressoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Ingresso não encontrado"));
        ingresso.setUtilizado(true);
        return ingressoRepository.save(ingresso);
    }
}
