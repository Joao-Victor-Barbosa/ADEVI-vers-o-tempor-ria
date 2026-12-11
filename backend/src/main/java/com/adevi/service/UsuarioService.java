package com.adevi.service;

import com.adevi.dto.UsuarioDtos;
import com.adevi.model.StatusCarreira;
import com.adevi.model.Usuario;
import com.adevi.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioDtos.Resposta criar(UsuarioDtos.Criar requisicao) {
        String nome = textoObrigatorio(requisicao.nome(), "Informe o nome.");
        String email = emailValido(requisicao.email());
        String senha = senhaObrigatoria(requisicao.senha());
        if (usuarioRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma conta com este e-mail.");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(SenhaUtil.hash(senha));
        usuario.setHabilidades(limparHabilidades(requisicao.habilidades()));
        usuario.setStatusCarreira(statusObrigatorio(requisicao.statusCarreira()));
        return paraResposta(usuarioRepository.save(usuario));
    }

    @Transactional(readOnly = true)
    public UsuarioDtos.Resposta login(UsuarioDtos.Login requisicao) {
        String email = emailValido(requisicao.email());
        if (requisicao.senha() == null || requisicao.senha().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe a senha.");
        }
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos."));
        if (!SenhaUtil.confere(requisicao.senha(), usuario.getSenha())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos.");
        }
        return paraResposta(usuario);
    }

    @Transactional(readOnly = true)
    public List<UsuarioDtos.Resposta> listar() {
        return usuarioRepository.findAll().stream().map(this::paraResposta).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioDtos.Resposta buscar(Long id) {
        return paraResposta(carregar(id));
    }

    public UsuarioDtos.Resposta atualizar(Long id, UsuarioDtos.Atualizar requisicao) {
        Usuario usuario = carregar(id);
        if (requisicao.nome() != null && !requisicao.nome().isBlank()) {
            usuario.setNome(requisicao.nome().trim());
        }
        if (requisicao.email() != null && !requisicao.email().isBlank()) {
            String email = emailValido(requisicao.email());
            usuarioRepository.findByEmail(email)
                    .filter(outro -> !outro.getId().equals(id))
                    .ifPresent(outro -> {
                        throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe uma conta com este e-mail.");
                    });
            usuario.setEmail(email);
        }
        if (requisicao.senha() != null && !requisicao.senha().isBlank()) {
            if (requisicao.senha().trim().length() < 6) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A senha precisa ter ao menos 6 caracteres.");
            }
            usuario.setSenha(SenhaUtil.hash(requisicao.senha().trim()));
        }
        if (requisicao.habilidades() != null) {
            usuario.setHabilidades(limparHabilidades(requisicao.habilidades()));
        }
        if (requisicao.statusCarreira() != null) {
            usuario.setStatusCarreira(requisicao.statusCarreira());
        }
        return paraResposta(usuarioRepository.save(usuario));
    }

    public void excluir(Long id) {
        Usuario usuario = carregar(id);
        usuarioRepository.delete(usuario);
    }

    public Usuario carregar(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado."));
    }

    private UsuarioDtos.Resposta paraResposta(Usuario usuario) {
        return new UsuarioDtos.Resposta(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getHabilidades(),
                usuario.getStatusCarreira()
        );
    }

    private String textoObrigatorio(String valor, String mensagem) {
        if (valor == null || valor.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, mensagem);
        }
        return valor.trim();
    }

    private String emailValido(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe um e-mail válido.");
        }
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private String senhaObrigatoria(String senha) {
        if (senha == null || senha.trim().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A senha precisa ter ao menos 6 caracteres.");
        }
        return senha.trim();
    }

    private StatusCarreira statusObrigatorio(StatusCarreira status) {
        if (status == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o status de carreira.");
        }
        return status;
    }

    private String limparHabilidades(String habilidades) {
        if (habilidades == null) {
            return "";
        }
        return habilidades.trim();
    }
}
