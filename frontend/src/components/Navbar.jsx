export default function Navbar({ pagina, onNavigate, visao, onVisao, usuario, onSair }) {
  function irParaOportunidades(novaVisao) {
    onVisao(novaVisao);
    onNavigate("oportunidades");
  }

  return (
    <header className="adevi-nav">
      <div className="container nav-linha">
        <button type="button" className="marca" onClick={() => onNavigate("inicio")}>
          <img src="/logo-adevi.png" alt="ADEVI" />
        </button>
        <nav className="nav-links" aria-label="Seções">
          <button type="button" className={pagina === "inicio" ? "ativo" : ""} onClick={() => onNavigate("inicio")}>
            Início
          </button>
          <button type="button" className={pagina === "sobre" ? "ativo" : ""} onClick={() => onNavigate("sobre")}>
            Sobre / Impacto
          </button>
          <button type="button" className={pagina === "assedio" ? "ativo" : ""} onClick={() => onNavigate("assedio")}>
            Assédio
          </button>
          <button type="button" className={pagina === "conta" ? "ativo" : ""} onClick={() => onNavigate("conta")}>
            Conta
          </button>
        </nav>
        <div className="alternador" role="group" aria-label="Alternar entre empregos e cursos">
          <button
            type="button"
            className={pagina === "oportunidades" && visao === "empregos" ? "ativo" : ""}
            onClick={() => irParaOportunidades("empregos")}
          >
            Empregos
          </button>
          <button
            type="button"
            className={pagina === "oportunidades" && visao === "cursos" ? "ativo" : ""}
            onClick={() => irParaOportunidades("cursos")}
          >
            Cursos
          </button>
        </div>
        <div className="nav-sessao">
          {usuario ? (
            <>
              <span>
                {usuario.nome}
                {usuario.master ? " · master" : ""}
              </span>
              <button type="button" className="btn btn-sm btn-outline-gold" onClick={onSair}>
                Sair
              </button>
            </>
          ) : (
            <button type="button" className="btn btn-sm btn-outline-gold" onClick={() => onNavigate("conta")}>
              Entrar
            </button>
          )}
        </div>
      </div>
    </header>
  );
}
