import { useState } from "react";
import { api } from "../api/client";
import { STATUS_OPCOES, rotuloStatus } from "../utils/rotulos";

const FORM_VAZIO = {
  nome: "",
  email: "",
  senha: "",
  habilidades: "",
  statusCarreira: "BUSCANDO_RECOLOCACAO"
};

export default function PerfilUsuario({ usuario, usuarios, onLogin, onAtualizar, onExcluir, onErro, ehMaster = false }) {
  const [modo, setModo] = useState("login");
  const [form, setForm] = useState(FORM_VAZIO);
  const [editando, setEditando] = useState(null);
  const [carregando, setCarregando] = useState(false);

  function alterarCampo(evento) {
    const { name, value } = evento.target;
    setForm((atual) => ({ ...atual, [name]: value }));
  }

  async function enviarAuth(evento) {
    evento.preventDefault();
    setCarregando(true);
    try {
      if (modo === "login") {
        const logado = await api.login({ email: form.email, senha: form.senha });
        onLogin(logado);
      } else {
        const criado = await api.criarUsuario(form);
        onLogin(criado);
        setModo("login");
      }
      setForm(FORM_VAZIO);
    } catch (erro) {
      onErro(erro.message);
    } finally {
      setCarregando(false);
    }
  }

  function iniciarEdicao() {
    if (!usuario) {
      return;
    }
    setEditando({
      nome: usuario.nome || "",
      email: usuario.email || "",
      senha: "",
      habilidades: usuario.habilidades || "",
      statusCarreira: usuario.statusCarreira || "BUSCANDO_RECOLOCACAO"
    });
  }

  async function salvarEdicao(evento) {
    evento.preventDefault();
    if (!usuario || !editando) {
      return;
    }
    setCarregando(true);
    try {
      const corpo = {
        nome: editando.nome,
        email: editando.email,
        habilidades: editando.habilidades,
        statusCarreira: editando.statusCarreira
      };
      if (editando.senha.trim()) {
        corpo.senha = editando.senha;
      }
      const atualizado = await api.atualizarUsuario(usuario.id, corpo);
      onAtualizar(atualizado);
      setEditando(null);
    } catch (erro) {
      onErro(erro.message);
    } finally {
      setCarregando(false);
    }
  }

  async function excluirConta() {
    if (!usuario) {
      return;
    }
    if (!window.confirm("Excluir sua conta e desvincular o conteúdo criado?")) {
      return;
    }
    setCarregando(true);
    try {
      await api.excluirUsuario(usuario.id);
      onExcluir();
    } catch (erro) {
      onErro(erro.message);
    } finally {
      setCarregando(false);
    }
  }

  return (
    <section className="painel mb-4" aria-labelledby="titulo-perfil">
      <div className="d-flex align-items-center gap-3 mb-3">
        <img className="emblema" src="/icone-adevi.png" alt="" />
        <div>
          <p className="kicker mb-1">Conta</p>
          <h2 id="titulo-perfil" className="h4 mb-0">Perfil do usuário</h2>
        </div>
      </div>

      {!usuario ? (
        <>
          <div className="d-flex gap-2 mb-3">
            <button type="button" className={`btn btn-sm ${modo === "login" ? "btn-gold" : "btn-outline-secondary"}`} onClick={() => setModo("login")}>
              Entrar
            </button>
            <button type="button" className={`btn btn-sm ${modo === "criar" ? "btn-gold" : "btn-outline-secondary"}`} onClick={() => setModo("criar")}>
              Criar conta
            </button>
          </div>
          <form className="row g-3" onSubmit={enviarAuth}>
            {modo === "criar" && (
              <div className="col-md-6">
                <label className="form-label" htmlFor="nome">Nome</label>
                <input id="nome" name="nome" className="form-control" value={form.nome} onChange={alterarCampo} required />
              </div>
            )}
            <div className="col-md-6">
              <label className="form-label" htmlFor="email">{modo === "login" ? "Login ou e-mail" : "E-mail"}</label>
              <input
                id="email"
                name="email"
                type={modo === "login" ? "text" : "email"}
                className="form-control"
                value={form.email}
                onChange={alterarCampo}
                required
                placeholder={modo === "login" ? "Barbosa ou ana@adevi.local" : "seu@email.com"}
              />
            </div>
            <div className="col-md-6">
              <label className="form-label" htmlFor="senha">Senha</label>
              <input id="senha" name="senha" type="password" className="form-control" value={form.senha} onChange={alterarCampo} required minLength={6} />
            </div>
            {modo === "criar" && (
              <>
                <div className="col-md-6">
                  <label className="form-label" htmlFor="statusCarreira">Status de carreira</label>
                  <select id="statusCarreira" name="statusCarreira" className="form-select" value={form.statusCarreira} onChange={alterarCampo}>
                    {STATUS_OPCOES.map((opcao) => (
                      <option key={opcao.valor} value={opcao.valor}>{opcao.rotulo}</option>
                    ))}
                  </select>
                </div>
                <div className="col-12">
                  <label className="form-label" htmlFor="habilidades">Habilidades (separadas por vírgula)</label>
                  <input id="habilidades" name="habilidades" className="form-control" value={form.habilidades} onChange={alterarCampo} placeholder="Java, SQL, Comunicação" />
                </div>
              </>
            )}
            <div className="col-12">
              <button type="submit" className="btn btn-gold" disabled={carregando}>
                {carregando ? "Aguarde..." : modo === "login" ? "Entrar" : "Criar conta"}
              </button>
            </div>
          </form>
          <p className="small text-secondary mt-3 mb-0">
            Master: Barbosa / 123456789 · Demo: ana@adevi.local / 123456
          </p>
        </>
      ) : editando ? (
        <form className="row g-3" onSubmit={salvarEdicao}>
          <div className="col-md-6">
            <label className="form-label" htmlFor="edit-nome">Nome</label>
            <input id="edit-nome" className="form-control" value={editando.nome} onChange={(e) => setEditando({ ...editando, nome: e.target.value })} required />
          </div>
          <div className="col-md-6">
            <label className="form-label" htmlFor="edit-email">E-mail</label>
            <input id="edit-email" type="email" className="form-control" value={editando.email} onChange={(e) => setEditando({ ...editando, email: e.target.value })} required />
          </div>
          <div className="col-md-6">
            <label className="form-label" htmlFor="edit-senha">Nova senha (opcional)</label>
            <input id="edit-senha" type="password" className="form-control" value={editando.senha} onChange={(e) => setEditando({ ...editando, senha: e.target.value })} />
          </div>
          <div className="col-md-6">
            <label className="form-label" htmlFor="edit-status">Status de carreira</label>
            <select id="edit-status" className="form-select" value={editando.statusCarreira} onChange={(e) => setEditando({ ...editando, statusCarreira: e.target.value })}>
              {STATUS_OPCOES.map((opcao) => (
                <option key={opcao.valor} value={opcao.valor}>{opcao.rotulo}</option>
              ))}
            </select>
          </div>
          <div className="col-12">
            <label className="form-label" htmlFor="edit-habilidades">Habilidades</label>
            <textarea id="edit-habilidades" className="form-control" rows={2} value={editando.habilidades} onChange={(e) => setEditando({ ...editando, habilidades: e.target.value })} />
          </div>
          <div className="col-12 d-flex flex-wrap gap-2">
            <button type="submit" className="btn btn-gold" disabled={carregando}>Salvar perfil</button>
            <button type="button" className="btn btn-outline-secondary" onClick={() => setEditando(null)}>Cancelar</button>
          </div>
        </form>
      ) : (
        <div className="row g-3 align-items-start">
          <div className="col-lg-8">
            <p className="mb-1"><strong>{usuario.nome}</strong> · {usuario.email}</p>
            <p className="mb-1">{rotuloStatus(usuario.statusCarreira)}</p>
            <p className="mb-0 text-secondary">Habilidades: {usuario.habilidades || "ainda não informadas"}</p>
          </div>
          <div className="col-lg-4 d-flex flex-wrap gap-2 justify-content-lg-end">
            <button type="button" className="btn btn-sm btn-gold" onClick={iniciarEdicao}>Editar</button>
            <button type="button" className="btn btn-sm btn-outline-danger" onClick={excluirConta} disabled={carregando}>Excluir conta</button>
          </div>
        </div>
      )}

      {ehMaster && usuarios?.length > 0 && (
        <div className="mt-4">
          <h3 className="h6">Contas cadastradas (somente master)</h3>
          <ul className="lista-usuarios mb-0">
            {usuarios.map((item) => (
              <li key={item.id}>
                <strong>{item.nome}</strong> · {item.email} · {rotuloStatus(item.statusCarreira)}
                {item.master ? " · master" : ""}
              </li>
            ))}
          </ul>
        </div>
      )}
    </section>
  );
}
