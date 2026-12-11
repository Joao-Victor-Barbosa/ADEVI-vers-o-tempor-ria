export default function Navbar({ pagina, onNavigate, visao, onVisao, usuario, onSair }) {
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
        </nav>
        <div className="alternador" role="group" aria-label="Alternar entre empregos e cursos">
          <button type="button" className={visao === "empregos" ? "ativo" : ""} onClick={() => onVisao("empregos")}>
            Empregos
          </button>
          <button type="button" className={visao === "cursos" ? "ativo" : ""} onClick={() => onVisao("cursos")}>
            Cursos
          </button>
        </div>
        <div className="nav-sessao">
          {usuario ? (
            <>
              <span>{usuario.nome}</span>
              <button type="button" className="btn btn-sm btn-outline-gold" onClick={onSair}>
                Sair
              </button>
            </>
          ) : (
            <span>Visitante</span>
          )}
        </div>
      </div>
    </header>
  );
}
