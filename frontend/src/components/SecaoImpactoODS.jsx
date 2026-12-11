const ODS = [
  {
    numero: "4",
    titulo: "Educação de Qualidade",
    texto: "O motor de recomendação aponta cursos que ensinam exatamente as habilidades que ainda faltam para as vagas em aberto."
  },
  {
    numero: "5",
    titulo: "Igualdade de Gênero",
    texto: "A mesma leitura de aptidão vale para recolocação e promoção, e o canal do MPT fica visível para enfrentar assédio moral e sexual no trabalho."
  },
  {
    numero: "8",
    titulo: "Trabalho Decente e Crescimento Econômico",
    texto: "A compatibilidade com a vaga é explícita, e o filtro de Selo ESG prioriza empregadores com ABNT PR 2030 ou Sistema B."
  },
  {
    numero: "10",
    titulo: "Redução das Desigualdades",
    texto: "O critério de match é a habilidade, não o contato. Cursos da FGV, Fundação Bradesco e Udemy abrem um caminho concreto de transição."
  }
];

export default function SecaoImpactoODS({ variante = "resumo" }) {
  const completa = variante === "completa";

  return (
    <section className={completa ? "impacto-completa" : "impacto-resumo"} id="impacto">
      <div className="container">
        <div className="d-flex align-items-center gap-3 mb-3">
          <img className="emblema" src="/icone-adevi.png" alt="" />
          <div>
            <p className="kicker mb-1">Sobre / Impacto</p>
            <h1 className="h2 mb-0">{completa ? "O que a ADEVI resolve" : "Recolocação com critério, curso e trabalho digno"}</h1>
          </div>
        </div>

        <div className="row g-3 mb-4">
          <div className="col-md-4">
            <h2 className="h6 text-uppercase">Problema</h2>
            <p className={completa ? "" : "mb-0"}>
              Quem busca recolocação, transição de carreira ou promoção encontra vagas sem saber o quanto está apto, quais habilidades faltam e se a empresa tem compromisso verificável. O assédio no trabalho segue pouco encaminhado a um canal oficial.
            </p>
          </div>
          <div className="col-md-4">
            <h2 className="h6 text-uppercase">Público</h2>
            <p className={completa ? "" : "mb-0"}>
              Pessoas em recolocação, em mudança de área ou já empregadas e em busca de promoção. Empresas e instituições parceiras publicam vagas e cursos vinculadas à conta de quem criou.
            </p>
          </div>
          <div className="col-md-4">
            <h2 className="h6 text-uppercase">Impacto</h2>
            <p className={completa ? "" : "mb-0"}>
              Percentual de aptidão visível, cursos indicados para a lacuna, filtro de Selo ESG Verificado e acesso direto ao Ministério Público do Trabalho.
            </p>
          </div>
        </div>

        {completa ? (
          <div className="row g-3">
            {ODS.map((item) => (
              <div className="col-md-6" key={item.numero}>
                <article className="ods-card">
                  <span className="ods-numero">ODS {item.numero}</span>
                  <h2 className="h5">{item.titulo}</h2>
                  <p className="mb-0">{item.texto}</p>
                </article>
              </div>
            ))}
          </div>
        ) : (
          <div className="ods-grade">
            {ODS.map((item) => (
              <article className="ods-pill" key={item.numero}>
                <span className="ods-numero">ODS {item.numero}</span>
                <h2 className="h6 mb-0">{item.titulo}</h2>
              </article>
            ))}
          </div>
        )}
      </div>
    </section>
  );
}
