import { useCallback, useEffect, useMemo, useState } from "react";
import { api } from "./api/client";
import AdBanner from "./components/AdBanner";
import CardOportunidade from "./components/CardOportunidade";
import DestaquesVagas from "./components/DestaquesVagas";
import Footer from "./components/Footer";
import ModalFormOportunidade from "./components/ModalFormOportunidade";
import Navbar from "./components/Navbar";
import PerfilUsuario from "./components/PerfilUsuario";
import SecaoAssedioMPT from "./components/SecaoAssedioMPT";
import SecaoImpactoODS from "./components/SecaoImpactoODS";

const CHAVE_USUARIO = "adevi.usuario";

function lerUsuarioSalvo() {
  try {
    const bruto = localStorage.getItem(CHAVE_USUARIO);
    return bruto ? JSON.parse(bruto) : null;
  } catch {
    return null;
  }
}

export default function App() {
  const [pagina, setPagina] = useState("inicio");
  const [visao, setVisao] = useState("empregos");
  const [usuario, setUsuario] = useState(lerUsuarioSalvo);
  const [usuarios, setUsuarios] = useState([]);
  const [vagas, setVagas] = useState([]);
  const [cursos, setCursos] = useState([]);
  const [busca, setBusca] = useState("");
  const [apenasEsg, setApenasEsg] = useState(false);
  const [erro, setErro] = useState("");
  const [aviso, setAviso] = useState("");
  const [carregandoLista, setCarregandoLista] = useState(false);
  const [modalAberto, setModalAberto] = useState(false);
  const [itemEdicao, setItemEdicao] = useState(null);
  const [salvando, setSalvando] = useState(false);

  const persistirUsuario = useCallback((valor) => {
    setUsuario(valor);
    if (valor) {
      localStorage.setItem(CHAVE_USUARIO, JSON.stringify(valor));
    } else {
      localStorage.removeItem(CHAVE_USUARIO);
    }
  }, []);

  const carregarUsuarios = useCallback(async () => {
    try {
      const lista = await api.listarUsuarios();
      setUsuarios(lista || []);
    } catch (erroApi) {
      setErro(erroApi.message);
    }
  }, []);

  const carregarOportunidades = useCallback(async () => {
    setCarregandoLista(true);
    setErro("");
    try {
      if (visao === "empregos") {
        const lista = await api.listarVagas({
          q: busca,
          apenasEsg: apenasEsg ? "true" : "",
          usuarioId: usuario?.id || ""
        });
        setVagas(lista || []);
      } else {
        const lista = await api.listarCursos({
          q: busca,
          usuarioId: usuario?.id || ""
        });
        setCursos(lista || []);
      }
    } catch (erroApi) {
      setErro(erroApi.message);
    } finally {
      setCarregandoLista(false);
    }
  }, [visao, busca, apenasEsg, usuario]);

  useEffect(() => {
    carregarUsuarios();
  }, [carregarUsuarios]);

  useEffect(() => {
    carregarOportunidades();
  }, [carregarOportunidades]);

  const podeGerir = Boolean(usuario);

  const listaAtual = useMemo(() => (visao === "empregos" ? vagas : cursos), [visao, vagas, cursos]);

  function abrirCriacao() {
    if (!usuario) {
      setErro("Entre na sua conta para criar oportunidades.");
      return;
    }
    setItemEdicao(null);
    setModalAberto(true);
  }

  function abrirEdicao(item) {
    setItemEdicao(item);
    setModalAberto(true);
  }

  async function salvarOportunidade(form) {
    if (!usuario) {
      setErro("Faça login para salvar.");
      return;
    }
    setSalvando(true);
    setErro("");
    try {
      if (visao === "empregos") {
        const corpo = { ...form, criadorId: usuario.id };
        if (itemEdicao) {
          await api.atualizarVaga(itemEdicao.id, corpo);
        } else {
          await api.criarVaga(corpo);
        }
      } else {
        const corpo = { ...form, criadorId: usuario.id };
        if (itemEdicao) {
          await api.atualizarCurso(itemEdicao.id, corpo);
        } else {
          await api.criarCurso(corpo);
        }
      }
      setModalAberto(false);
      setItemEdicao(null);
      setAviso(itemEdicao ? "Registro atualizado." : "Registro criado.");
      await carregarOportunidades();
    } catch (erroApi) {
      setErro(erroApi.message);
    } finally {
      setSalvando(false);
    }
  }

  async function excluirOportunidade(item) {
    if (!usuario) {
      return;
    }
    if (!window.confirm(`Excluir "${item.titulo}"?`)) {
      return;
    }
    try {
      if (visao === "empregos") {
        await api.excluirVaga(item.id);
      } else {
        await api.excluirCurso(item.id);
      }
      setAviso("Registro removido.");
      await carregarOportunidades();
    } catch (erroApi) {
      setErro(erroApi.message);
    }
  }

  async function executarScraper() {
    setErro("");
    try {
      const resultado = await api.executarScraper();
      setAviso(`Scraper: ${resultado?.mensagem || "execução concluída"}${resultado?.novos != null ? ` (${resultado.novos} novos)` : ""}.`);
      if (visao === "cursos") {
        await carregarOportunidades();
      }
    } catch (erroApi) {
      setErro(erroApi.message);
    }
  }

  return (
    <div className="app-shell">
      <Navbar
        pagina={pagina}
        onNavigate={setPagina}
        visao={visao}
        onVisao={setVisao}
        usuario={usuario}
        onSair={() => persistirUsuario(null)}
      />

      <main>
        {pagina === "sobre" ? (
          <SecaoImpactoODS variante="completa" />
        ) : pagina === "assedio" ? (
          <div className="container py-4">
            <SecaoAssedioMPT />
          </div>
        ) : (
          <>
            <section className="hero-home">
              <div className="container">
                <SecaoImpactoODS variante="resumo" />
              </div>
            </section>

            <div className="container py-4">
              {(erro || aviso) && (
                <div className={`alerta ${erro ? "alerta-erro" : "alerta-ok"}`} role="status">
                  <span>{erro || aviso}</span>
                  <button type="button" className="link-fantasma" onClick={() => { setErro(""); setAviso(""); }}>
                    Fechar
                  </button>
                </div>
              )}

              <PerfilUsuario
                usuario={usuario}
                usuarios={usuarios}
                onLogin={(valor) => {
                  persistirUsuario(valor);
                  setAviso(`Olá, ${valor.nome}. Suas habilidades entram no cálculo de aptidão e nas recomendações.`);
                  carregarUsuarios();
                }}
                onAtualizar={(valor) => {
                  persistirUsuario(valor);
                  setAviso("Perfil atualizado.");
                  carregarUsuarios();
                }}
                onExcluir={() => {
                  persistirUsuario(null);
                  setAviso("Conta excluída.");
                  carregarUsuarios();
                }}
                onErro={setErro}
              />

              <AdBanner />

              <section className="painel mb-4">
                <div className="d-flex flex-wrap justify-content-between align-items-center gap-3 mb-3">
                  <div>
                    <p className="kicker mb-1">{visao === "empregos" ? "Empregos" : "Cursos"}</p>
                    <h2 className="h4 mb-0">
                      {visao === "empregos" ? "Vagas com aptidão e Selo ESG" : "Cursos recomendados para o que ainda falta"}
                    </h2>
                  </div>
                  <div className="d-flex flex-wrap gap-2">
                    <button type="button" className="btn btn-gold" onClick={abrirCriacao}>
                      {visao === "empregos" ? "Nova vaga" : "Novo curso"}
                    </button>
                    {visao === "cursos" && (
                      <button type="button" className="btn btn-outline-secondary" onClick={executarScraper}>
                        Rodar scraper
                      </button>
                    )}
                  </div>
                </div>

                <div className="row g-3 align-items-end">
                  <div className="col-md-7">
                    <label className="form-label" htmlFor="busca">Busca</label>
                    <input
                      id="busca"
                      className="form-control"
                      value={busca}
                      onChange={(evento) => setBusca(evento.target.value)}
                      placeholder={visao === "empregos" ? "Cargo, empresa ou habilidade" : "Curso, instituição ou habilidade"}
                    />
                  </div>
                  {visao === "empregos" && (
                    <div className="col-md-5">
                      <div className="form-check mt-4">
                        <input
                          id="apenasEsg"
                          type="checkbox"
                          className="form-check-input"
                          checked={apenasEsg}
                          onChange={(evento) => setApenasEsg(evento.target.checked)}
                        />
                        <label className="form-check-label" htmlFor="apenasEsg">
                          🌿 Apenas empresas com Selo ESG Verificado
                        </label>
                      </div>
                    </div>
                  )}
                </div>
              </section>

              {visao === "empregos" && (
                <DestaquesVagas
                  vagas={vagas}
                  podeGerir={podeGerir}
                  onEditar={abrirEdicao}
                  onExcluir={excluirOportunidade}
                />
              )}

              <section className="mb-4" aria-live="polite">
                <div className="d-flex justify-content-between align-items-center mb-3">
                  <h2 className="h5 mb-0">
                    {carregandoLista ? "Carregando..." : `${listaAtual.length} resultado(s)`}
                  </h2>
                </div>
                {listaAtual.length === 0 && !carregandoLista ? (
                  <div className="painel">
                    <p className="mb-0">Nenhum resultado com os filtros atuais.</p>
                  </div>
                ) : (
                  <div className="grade-oportunidades">
                    {listaAtual.map((item) => (
                      <CardOportunidade
                        key={`${visao}-${item.id}`}
                        tipo={visao === "empregos" ? "vaga" : "curso"}
                        item={item}
                        podeGerir={podeGerir && (!item.criadorId || item.criadorId === usuario?.id)}
                        onEditar={abrirEdicao}
                        onExcluir={excluirOportunidade}
                      />
                    ))}
                  </div>
                )}
              </section>

              {visao === "empregos" && <SecaoAssedioMPT />}
            </div>
          </>
        )}
      </main>

      <Footer onNavigate={setPagina} />

      <ModalFormOportunidade
        aberto={modalAberto}
        tipo={visao === "empregos" ? "vaga" : "curso"}
        item={itemEdicao}
        onFechar={() => {
          setModalAberto(false);
          setItemEdicao(null);
        }}
        onSalvar={salvarOportunidade}
        carregando={salvando}
      />
    </div>
  );
}
