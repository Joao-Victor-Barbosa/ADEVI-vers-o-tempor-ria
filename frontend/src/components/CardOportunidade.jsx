import { formatarData } from "../utils/rotulos";

function Habilidades({ texto }) {
  const itens = String(texto || "")
    .split(",")
    .map((item) => item.trim())
    .filter(Boolean);
  if (itens.length === 0) {
    return null;
  }
  return (
    <div className="habilidades">
      {itens.map((item) => (
        <span key={item}>{item}</span>
      ))}
    </div>
  );
}

export default function CardOportunidade({ tipo, item, onEditar, onExcluir, podeGerir, compacto = false }) {
  const vaga = tipo === "vaga";
  return (
    <article className={`card-oportunidade ${!vaga && item.recomendado ? "recomendada" : ""}`}>
      <div className="d-flex justify-content-between gap-2 align-items-start">
        <div>
          <h3 className="h5 mb-1">
            {vaga && item.linkCandidatura ? (
              <a className="link-curso" href={item.linkCandidatura} target="_blank" rel="noreferrer">
                {item.titulo}
              </a>
            ) : !vaga && item.linkAfiliado ? (
              <a className="link-curso" href={item.linkAfiliado} target="_blank" rel="noreferrer sponsored">
                {item.titulo}
              </a>
            ) : (
              item.titulo
            )}
          </h3>
          <p className="mb-0 text-secondary">{vaga ? item.empresa : item.instituicao}</p>
        </div>
        {vaga && item.seloEsgVerificado && (
          <span className="badge badge-esg">Selo ESG Verificado</span>
        )}
        {!vaga && item.recomendado && (
          <span className="badge badge-esg">Recomendado</span>
        )}
      </div>

      {vaga && typeof item.percentualAptidao === "number" && (
        <div>
          <div className="d-flex justify-content-between small mb-1">
            <span>Aptidão com o seu perfil</span>
            <strong>{item.percentualAptidao}%</strong>
          </div>
          <div className="progress aptidao" role="progressbar" aria-valuenow={item.percentualAptidao} aria-valuemin={0} aria-valuemax={100}>
            <div className="progress-bar" style={{ width: `${item.percentualAptidao}%` }}>
              {item.percentualAptidao}%
            </div>
          </div>
        </div>
      )}

      {vaga && item.percentualAptidao == null && (
        <p className="small text-secondary mb-0">Entre na sua conta para ver o percentual de aptidão.</p>
      )}

      {!compacto && item.descricao && <p className="mb-0">{item.descricao}</p>}

      <Habilidades texto={vaga ? item.requisitos : item.habilidadesEnsinadas} />

      {vaga ? (
        <p className="small text-secondary mb-0">
          {item.localidade || "Local a combinar"} · abre {formatarData(item.dataAbertura)} · encerra {formatarData(item.dataEncerramento)}
          {!item.ativa ? " · inativa" : ""}
        </p>
      ) : (
        <p className="small text-secondary mb-0">
          {item.cargaHoraria ? `${item.cargaHoraria}h` : "Carga horária livre"}
          {item.origem === "scraper" ? " · coletado automaticamente" : ""}
        </p>
      )}

      {vaga && item.seloEsgVerificado && (
        <p className="small mb-0">
          Certificação: <strong>{item.tipoCertificacao}</strong>
          {item.linkComprovante && (
            <>
              {" · "}
              <a href={item.linkComprovante} target="_blank" rel="noreferrer">comprovante</a>
            </>
          )}
        </p>
      )}

      {!vaga && item.recomendado && item.habilidadesCobertas?.length > 0 && (
        <p className="small mb-0">
          Cobre o que ainda falta nas vagas: <strong>{item.habilidadesCobertas.join(", ")}</strong>
        </p>
      )}

      <p className="small text-secondary mb-0 mt-auto">Publicado por {item.criadorNome}</p>

      <div className="d-flex flex-wrap gap-2 pt-1">
        {vaga && item.linkCandidatura && (
          <a className="btn btn-sm btn-gold" href={item.linkCandidatura} target="_blank" rel="noreferrer">
            Candidatar-se no site
          </a>
        )}
        {!vaga && item.linkAfiliado && (
          <a className="btn btn-sm btn-gold" href={item.linkAfiliado} target="_blank" rel="noreferrer sponsored">
            Ir para o curso
          </a>
        )}
        {podeGerir && (
          <>
            <button type="button" className="btn btn-sm btn-outline-secondary" onClick={() => onEditar(item)}>
              Editar
            </button>
            <button type="button" className="btn btn-sm btn-outline-danger" onClick={() => onExcluir(item)}>
              Excluir
            </button>
          </>
        )}
      </div>
    </article>
  );
}
