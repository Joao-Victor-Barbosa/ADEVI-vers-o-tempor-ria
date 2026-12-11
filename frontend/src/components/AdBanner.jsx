export default function AdBanner() {
  return (
    <aside className="ad-banner my-3" aria-label="Espaço de anúncio">
      <img className="ad-selo" src="/icone-adevi.png" alt="" />
      <div>
        <strong>Espaço parceiro</strong>
        <p className="mb-0 text-secondary">
          Anúncios e links de afiliado de instituições de ensino ajudam a manter a ADEVI gratuita para quem está em recolocação, transição ou promoção.
        </p>
      </div>
      <span className="badge badge-gold">Publicidade</span>
    </aside>
  );
}
