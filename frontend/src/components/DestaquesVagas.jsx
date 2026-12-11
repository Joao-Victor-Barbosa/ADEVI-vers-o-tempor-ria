import CardOportunidade from "./CardOportunidade";

export default function DestaquesVagas({ vagas, onEditar, onExcluir, podeGerir }) {
  const encerram = vagas.filter((vaga) => vaga.encerraLogo);
  const abriram = vagas.filter((vaga) => vaga.abriuAgora);

  return (
    <section className="mb-4" aria-label="Destaques de vagas">
      <div className="row g-3">
        <div className="col-lg-6">
          <div className="painel h-100">
            <h2 className="h5 bloco-titulo">⏳ Encerram Logo</h2>
            <p className="small text-secondary">Vagas com encerramento nos próximos 7 dias.</p>
            {encerram.length === 0 ? (
              <p className="mb-0">Nenhuma vaga perto de encerrar com os filtros atuais.</p>
            ) : (
              <div className="d-grid gap-3">
                {encerram.map((vaga) => (
                  <CardOportunidade
                    key={`encerra-${vaga.id}`}
                    tipo="vaga"
                    item={vaga}
                    compacto
                    podeGerir={podeGerir}
                    onEditar={onEditar}
                    onExcluir={onExcluir}
                  />
                ))}
              </div>
            )}
          </div>
        </div>
        <div className="col-lg-6">
          <div className="painel h-100">
            <h2 className="h5 bloco-titulo">🆕 Abriram Agora</h2>
            <p className="small text-secondary">Vagas abertas nos últimos 7 dias.</p>
            {abriram.length === 0 ? (
              <p className="mb-0">Nenhuma vaga recém-aberta com os filtros atuais.</p>
            ) : (
              <div className="d-grid gap-3">
                {abriram.map((vaga) => (
                  <CardOportunidade
                    key={`abriu-${vaga.id}`}
                    tipo="vaga"
                    item={vaga}
                    compacto
                    podeGerir={podeGerir}
                    onEditar={onEditar}
                    onExcluir={onExcluir}
                  />
                ))}
              </div>
            )}
          </div>
        </div>
      </div>
    </section>
  );
}
