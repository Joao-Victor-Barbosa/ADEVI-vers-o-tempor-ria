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

  const ehMaster = Boolean(usuario?.master);

  const persistirUsuario = useCallback((valor) => {
    setUsuario(valor);
    if (valor) {
      localStorage.setItem(CHAVE_USUARIO, JSON.stringify(valor));
    } else {
      localStorage.removeItem(CHAVE_USUARIO);
    }
  }, []);

  const carregarUsuarios = useCallback(async () => {
    if (!usuario?.master || !usuario?.id) {
      setUsuarios([]);
      return;
    }
    try {
      const lista = await api.listarUsuarios(usuario.id);
      setUsuarios(lista || []);
    } catch (erroApi) {
      setUsuarios([]);
      setErro(erroApi.message);
    }
  }, [usuario]);

  const carregarOportunidades = useCallback(async () => {
    setCarregandoLista(true);
    setErro("");
    try {
      if (visao === "empregos") {
        const lista = await api.listarVagas({
          busca,
          apenasEsg: apenasEsg ? "true" : "",
          usuarioId: usuario?.id || ""
        });
        setVagas(lista || []);
      } else {
        const lista = await api.listarCursos({
          busca,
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
    if (pagina === "oportunidades") {
      carregarOportunidades();
    }
  }, [carregarOportunidades, pagina]);

  const podeGerir = Boolean(usuario);
  const listaAtual = useMemo(() => (visao === "empregos" ? vagas : cursos), [visao, vagas, cursos]);

  function abrirCriacao() {
    if (!usuario) {
      setErro("Entre na sua conta para criar oportunidades.");
      setPagina("conta");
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
      const corpo = { ...form, criadorId: usuario.id };
      if (visao === "empregos") {
        if (itemEdicao) {
          await api.atualizarVaga(itemEdicao.id, corpo);
        } else {
          await api.criarVaga(corpo);
        }
      } else if (itemEdicao) {
        await api.atualizarCurso(itemEdicao.id, corpo);
      } else {
        await api.criarCurso(corpo);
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

  function renderAlerta() {
    if (!erro && !aviso) {
      return null;
    }
    return (
      <div className={`alerta ${erro ? "alerta-erro" : "alerta-ok"}`} role="status">
        <span>{erro || aviso}</span>
        <button type="button" className="link-fantasma" onClick={() => { setErro(""); setAviso(""); }}>
          Fechar
        </button>
      </div>
    );
  }

  return (
    <div className="app-shell">
      <Navbar
        pagina={pagina}
        onNavigate={setPagina}
        visao={visao}
        onVisao={setVisao}
        usuario={usuario}
        onSair={() => {
          persistirUsuario(null);
          setUsuarios([]);
          setPagina("inicio");
        }}
      />

      <main>
        {pagina === "inicio" && (
          <section className="hero-home">
            <div className="container">
              <SecaoImpactoODS variante="resumo" />
            </div>
          </section>
        )}

        {pagina === "sobre" && <SecaoImpactoODS variante="completa" />}

        {pagina === "assedio" && (
          <div className="container py-4">
            <SecaoAssedioMPT />
          </div>
        )}

        {pagina === "conta" && (
          <div className="container py-4">
            {renderAlerta()}
            <PerfilUsuario
              usuario={usuario}
              usuarios={usuarios}
              ehMaster={ehMaster}
              onLogin={(valor) => {
                persistirUsuario(valor);
                setAviso(`Olá, ${valor.nome}.`);
              }}
              onAtualizar={(valor) => {
                persistirUsuario(valor);
                setAviso("Perfil atualizado.");
              }}
              onExcluir={() => {
                persistirUsuario(null);
                setUsuarios([]);
                setAviso("Conta excluída.");
              }}
              onErro={setErro}
            />
          </div>
        )}

        {pagina === "oportunidades" && (
          <div className="container py-4">
            {renderAlerta()}

            {visao === "cursos" && <AdBanner />}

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
                      podeGerir={podeGerir && (!item.criadorId || item.criadorId === usuario?.id || ehMaster)}
                      onEditar={abrirEdicao}
                      onExcluir={excluirOportunidade}
                    />
                  ))}
                </div>
              )}
            </section>
          </div>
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
