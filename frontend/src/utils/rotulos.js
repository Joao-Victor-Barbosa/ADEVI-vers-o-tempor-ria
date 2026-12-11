export const STATUS_OPCOES = [
  { valor: "BUSCANDO_RECOLOCACAO", rotulo: "Buscando recolocação" },
  { valor: "EMPREGADO_BUSCANDO_PROMOCAO", rotulo: "Empregado / Buscando promoção" }
];

export function rotuloStatus(valor) {
  return STATUS_OPCOES.find((opcao) => opcao.valor === valor)?.rotulo || "Não informado";
}

export function formatarData(iso) {
  if (!iso) {
    return "—";
  }
  const [ano, mes, dia] = String(iso).split("-");
  if (!dia || !mes || !ano) {
    return iso;
  }
  return `${dia}/${mes}/${ano}`;
}
