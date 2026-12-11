export default function Footer({ onNavigate }) {
  return (
    <footer className="adevi-footer">
      <div className="container d-flex flex-wrap align-items-center gap-3 justify-content-between">
        <img src="/logo-adevi.png" alt="ADEVI" />
        <p className="mb-0">
          Empregos, cursos e trabalho digno. ODS 4, 5, 8 e 10.
        </p>
        <div className="d-flex gap-3">
          <button type="button" onClick={() => onNavigate("inicio")}>Início</button>
          <button type="button" onClick={() => onNavigate("sobre")}>Sobre / Impacto</button>
          <a href="https://mpt.mp.br" target="_blank" rel="noreferrer">MPT</a>
        </div>
      </div>
    </footer>
  );
}
