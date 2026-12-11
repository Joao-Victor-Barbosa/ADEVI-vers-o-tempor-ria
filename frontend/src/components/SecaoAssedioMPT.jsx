const TIPOS = [
  {
    id: "moral-descendente",
    titulo: "Assédio moral vertical descendente",
    resumo: "De cima para baixo",
    texto:
      "Praticado por superior hierárquico contra subordinado(a). Pode aparecer como cobranças humilhantes, exclusão, sobrecarga proposital, tarefas impossíveis ou uso abusivo do poder de mando."
  },
  {
    id: "moral-ascendente",
    titulo: "Assédio moral vertical ascendente",
    resumo: "De baixo para cima",
    texto:
      "Praticado por subordinado(a) ou grupo contra a liderança. Exemplos: boicote, sabotagem, desrespeito sistemático ou isolamento de uma chefia recém-nomeada."
  },
  {
    id: "moral-horizontal",
    titulo: "Assédio moral horizontal",
    resumo: "Entre colegas",
    texto:
      "Ocorre no mesmo nível hierárquico. Envolve fofocas reiteradas, ironias, exclusão social, rivalidade agressiva ou isolamento de quem está em recolocação, promoção ou retorno ao time."
  },
  {
    id: "moral-misto",
    titulo: "Assédio moral misto",
    resumo: "Vários níveis ao mesmo tempo",
    texto:
      "Combina condutas de superiores, pares e/ou subordinados. A vítima fica cercada por hostilidade em mais de uma direção, o que agrava o dano e dificulta denunciar."
  },
  {
    id: "moral-organizacional",
    titulo: "Assédio moral organizacional / institucional",
    resumo: "Na própria gestão",
    texto:
      "Práticas abusivas entram na forma de organizar o trabalho: metas impossíveis, exposição pública de resultados, premiações negativas, gestão por medo ou omissão da empresa diante de hostilidades. O alvo costuma ser coletivo, não só pessoal."
  },
  {
    id: "sexual-chantagem",
    titulo: "Assédio sexual por chantagem",
    resumo: "Condiciona emprego ou benefício",
    texto:
      "Exigência de natureza sexual feita por quem tem poder hierárquico ou ascendência, sob ameaça de prejuízo no emprego, promoção, horário ou outro benefício. Pode tipificar o art. 216-A do Código Penal."
  },
  {
    id: "sexual-intimidacao",
    titulo: "Assédio sexual por intimidação (ambiental)",
    resumo: "Ambiente hostil",
    texto:
      "Insinuações, comentários, mensagens, toques ou insistências de conotação sexual que criam clima ofensivo, intimidador ou abusivo. Pode ocorrer entre colegas (também chamado de horizontal) e não precisa se repetir para ser grave."
  },
  {
    id: "discriminacao",
    titulo: "Discriminação no trabalho",
    resumo: "Tratamento desigual ilegal",
    texto:
      "Tratamento pejorativo ou exclusão por gênero, raça, origem, deficiência, idade, orientação sexual, estado civil ou outros motivos protegidos. Pode acompanhar o assédio moral ou sexual e também deve ser denunciado."
  }
];

export default function SecaoAssedioMPT() {
  return (
    <section className="mt-4 guia-assedio" aria-labelledby="titulo-assedio">
      <article className="assedio-card">
        <img className="emblema" src="/icone-adevi.png" alt="" />
        <div>
          <h2 id="titulo-assedio" className="h5 mb-1">Combate ao assédio no trabalho</h2>
          <p>
            Trabalho decente também é ambiente seguro. Use o guia abaixo para reconhecer as formas mais comuns de assédio e, se precisar, acione o Ministério Público do Trabalho.
          </p>
        </div>
        <a className="btn btn-gold" href="https://mpt.mp.br" target="_blank" rel="noreferrer">
          Acessar o MPT
        </a>
      </article>

      <div className="painel mt-3">
        <div className="d-flex align-items-center gap-3 mb-3">
          <img className="emblema" src="/icone-adevi.png" alt="" />
          <div>
            <p className="kicker mb-1">Guia rápido</p>
            <h3 className="h4 mb-0">Tipos de assédio — o que é cada um</h3>
          </div>
        </div>
        <p className="text-secondary mb-3">
          Resumo educativo com base em orientações do MPT, CNJ e cartilhas institucionais. Não substitui atendimento jurídico; em caso concreto, registre a denúncia pelos canais oficiais.
        </p>
        <div className="grade-assedio">
          {TIPOS.map((tipo) => (
            <article key={tipo.id} className="tipo-assedio">
              <span className="tipo-assedio-selo">{tipo.resumo}</span>
              <h4 className="h6">{tipo.titulo}</h4>
              <p className="mb-0">{tipo.texto}</p>
            </article>
          ))}
        </div>
        <div className="d-flex flex-wrap gap-2 mt-3">
          <a className="btn btn-sm btn-gold" href="https://mpt.mp.br" target="_blank" rel="noreferrer">
            Denunciar ou orientar-se no MPT
          </a>
          <a
            className="btn btn-sm btn-outline-secondary"
            href="https://mpt.mp.br/pgt/publicacoes/manuais/manual-sobre-a-prevencao-e-o-enfrentamento-ao-assedio-moral-e-sexual-e-a-discriminacao"
            target="_blank"
            rel="noreferrer"
          >
            Manual MPT (prevenção e enfrentamento)
          </a>
        </div>
      </div>
    </section>
  );
}
