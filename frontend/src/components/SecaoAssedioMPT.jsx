export default function SecaoAssedioMPT() {
  return (
    <section className="mt-4" aria-labelledby="titulo-assedio">
      <article className="assedio-card">
        <img className="emblema" src="/icone-adevi.png" alt="" />
        <div>
          <h2 id="titulo-assedio" className="h5 mb-1">Combate ao assédio moral e sexual</h2>
          <p>
            Trabalho decente também é ambiente seguro. Se você vive ou testemunha assédio no emprego, o Ministério Público do Trabalho recebe denúncias e orienta o próximo passo.
          </p>
        </div>
        <a className="btn btn-gold" href="https://mpt.mp.br" target="_blank" rel="noreferrer">
          Acessar o MPT
        </a>
      </article>
    </section>
  );
}
