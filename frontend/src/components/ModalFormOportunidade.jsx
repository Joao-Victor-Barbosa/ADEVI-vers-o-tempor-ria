import { useEffect, useState } from "react";

function hojeIso() {
  return new Date().toISOString().slice(0, 10);
}

function diasAfrente(dias) {
  const data = new Date();
  data.setDate(data.getDate() + dias);
  return data.toISOString().slice(0, 10);
}

const VAGA_VAZIA = {
  titulo: "",
  empresa: "",
  descricao: "",
  requisitos: "",
  localidade: "",
  linkCandidatura: "",
  dataAbertura: hojeIso(),
  dataEncerramento: diasAfrente(30),
  seloEsgVerificado: false,
  tipoCertificacao: "",
  linkComprovante: "",
  ativa: true
};

const CURSO_VAZIO = {
  titulo: "",
  instituicao: "",
  descricao: "",
  habilidadesEnsinadas: "",
  linkAfiliado: "",
  cargaHoraria: 20
};

export default function ModalFormOportunidade({ aberto, tipo, item, onFechar, onSalvar, carregando }) {
  const vaga = tipo === "vaga";
  const [form, setForm] = useState(vaga ? VAGA_VAZIA : CURSO_VAZIO);

  useEffect(() => {
    if (!aberto) {
      return;
    }
    if (item) {
      if (vaga) {
        setForm({
          titulo: item.titulo || "",
          empresa: item.empresa || "",
          descricao: item.descricao || "",
          requisitos: item.requisitos || "",
          localidade: item.localidade || "",
          linkCandidatura: item.linkCandidatura || "",
          dataAbertura: item.dataAbertura || hojeIso(),
          dataEncerramento: item.dataEncerramento || diasAfrente(30),
          seloEsgVerificado: Boolean(item.seloEsgVerificado),
          tipoCertificacao: item.tipoCertificacao || "",
          linkComprovante: item.linkComprovante || "",
          ativa: item.ativa !== false
        });
      } else {
        setForm({
          titulo: item.titulo || "",
          instituicao: item.instituicao || "",
          descricao: item.descricao || "",
          habilidadesEnsinadas: item.habilidadesEnsinadas || "",
          linkAfiliado: item.linkAfiliado || "",
          cargaHoraria: item.cargaHoraria || 20
        });
      }
    } else {
      setForm(vaga ? { ...VAGA_VAZIA, dataAbertura: hojeIso(), dataEncerramento: diasAfrente(30) } : { ...CURSO_VAZIO });
    }
  }, [aberto, item, vaga]);

  if (!aberto) {
    return null;
  }

  function alterar(evento) {
    const { name, value, type, checked } = evento.target;
    setForm((atual) => ({
      ...atual,
      [name]: type === "checkbox" ? checked : type === "number" ? Number(value) : value
    }));
  }

  function enviar(evento) {
    evento.preventDefault();
    onSalvar(form);
  }

  return (
    <div className="modal-adevi" role="dialog" aria-modal="true" aria-labelledby="titulo-modal-oportunidade">
      <div className="modal-adevi-dialog painel">
        <div className="d-flex justify-content-between align-items-start gap-3 mb-3">
          <div>
            <p className="kicker mb-1">{vaga ? "Vaga" : "Curso"}</p>
            <h2 id="titulo-modal-oportunidade" className="h4 mb-0">
              {item ? "Editar" : "Criar"} {vaga ? "vaga" : "curso"}
            </h2>
          </div>
          <button type="button" className="btn btn-sm btn-outline-secondary" onClick={onFechar}>Fechar</button>
        </div>

        <form className="row g-3" onSubmit={enviar}>
          <div className="col-md-6">
            <label className="form-label" htmlFor="titulo">Título</label>
            <input id="titulo" name="titulo" className="form-control" value={form.titulo} onChange={alterar} required />
          </div>
          <div className="col-md-6">
            <label className="form-label" htmlFor={vaga ? "empresa" : "instituicao"}>
              {vaga ? "Empresa" : "Instituição"}
            </label>
            <input
              id={vaga ? "empresa" : "instituicao"}
              name={vaga ? "empresa" : "instituicao"}
              className="form-control"
              value={vaga ? form.empresa : form.instituicao}
              onChange={alterar}
              required
            />
          </div>
          <div className="col-12">
            <label className="form-label" htmlFor="descricao">Descrição</label>
            <textarea id="descricao" name="descricao" className="form-control" rows={3} value={form.descricao} onChange={alterar} required />
          </div>
          <div className="col-12">
            <label className="form-label" htmlFor={vaga ? "requisitos" : "habilidadesEnsinadas"}>
              {vaga ? "Requisitos / habilidades" : "Habilidades ensinadas"}
            </label>
            <input
              id={vaga ? "requisitos" : "habilidadesEnsinadas"}
              name={vaga ? "requisitos" : "habilidadesEnsinadas"}
              className="form-control"
              value={vaga ? form.requisitos : form.habilidadesEnsinadas}
              onChange={alterar}
              placeholder="Java, SQL, Comunicação"
              required
            />
          </div>

          {vaga ? (
            <>
              <div className="col-md-4">
                <label className="form-label" htmlFor="localidade">Localidade</label>
                <input id="localidade" name="localidade" className="form-control" value={form.localidade} onChange={alterar} />
              </div>
              <div className="col-md-8">
                <label className="form-label" htmlFor="linkCandidatura">Link de candidatura</label>
                <input id="linkCandidatura" name="linkCandidatura" className="form-control" value={form.linkCandidatura} onChange={alterar} />
              </div>
              <div className="col-md-6">
                <label className="form-label" htmlFor="dataAbertura">Data de abertura</label>
                <input id="dataAbertura" name="dataAbertura" type="date" className="form-control" value={form.dataAbertura} onChange={alterar} required />
              </div>
              <div className="col-md-6">
                <label className="form-label" htmlFor="dataEncerramento">Data de encerramento</label>
                <input id="dataEncerramento" name="dataEncerramento" type="date" className="form-control" value={form.dataEncerramento} onChange={alterar} required />
              </div>
              <div className="col-12 form-check ms-1">
                <input id="seloEsgVerificado" name="seloEsgVerificado" type="checkbox" className="form-check-input" checked={form.seloEsgVerificado} onChange={alterar} />
                <label className="form-check-label" htmlFor="seloEsgVerificado">Selo ESG Verificado</label>
              </div>
              {form.seloEsgVerificado && (
                <>
                  <div className="col-md-6">
                    <label className="form-label" htmlFor="tipoCertificacao">Tipo de certificação</label>
                    <select id="tipoCertificacao" name="tipoCertificacao" className="form-select" value={form.tipoCertificacao} onChange={alterar} required>
                      <option value="">Selecione</option>
                      <option value="ABNT PR 2030">ABNT PR 2030</option>
                      <option value="Sistema B">Sistema B</option>
                    </select>
                  </div>
                  <div className="col-md-6">
                    <label className="form-label" htmlFor="linkComprovante">Link do comprovante</label>
                    <input id="linkComprovante" name="linkComprovante" className="form-control" value={form.linkComprovante} onChange={alterar} required />
                  </div>
                </>
              )}
              <div className="col-12 form-check ms-1">
                <input id="ativa" name="ativa" type="checkbox" className="form-check-input" checked={form.ativa} onChange={alterar} />
                <label className="form-check-label" htmlFor="ativa">Vaga ativa</label>
              </div>
            </>
          ) : (
            <>
              <div className="col-md-8">
                <label className="form-label" htmlFor="linkAfiliado">Link de afiliado</label>
                <input id="linkAfiliado" name="linkAfiliado" className="form-control" value={form.linkAfiliado} onChange={alterar} required />
              </div>
              <div className="col-md-4">
                <label className="form-label" htmlFor="cargaHoraria">Carga horária (h)</label>
                <input id="cargaHoraria" name="cargaHoraria" type="number" min={1} className="form-control" value={form.cargaHoraria} onChange={alterar} required />
              </div>
            </>
          )}

          <div className="col-12 d-flex flex-wrap gap-2">
            <button type="submit" className="btn btn-gold" disabled={carregando}>
              {carregando ? "Salvando..." : "Salvar"}
            </button>
            <button type="button" className="btn btn-outline-secondary" onClick={onFechar}>Cancelar</button>
          </div>
        </form>
      </div>
    </div>
  );
}
