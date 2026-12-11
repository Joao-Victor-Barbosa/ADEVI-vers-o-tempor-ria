const BASE = "http://localhost:8080/api";

async function request(path, options = {}) {
  let response;
  try {
    response = await fetch(`${BASE}${path}`, {
      ...options,
      headers: {
        "Content-Type": "application/json",
        ...(options.headers || {})
      }
    });
  } catch {
    throw new Error("Não foi possível conectar à API em http://localhost:8080. Suba o backend e confira usuário e senha do MySQL.");
  }

  if (response.status === 204) {
    return null;
  }

  const texto = await response.text();
  let dados = null;
  if (texto) {
    try {
      dados = JSON.parse(texto);
    } catch {
      dados = { mensagem: texto };
    }
  }

  if (!response.ok) {
    throw new Error(dados?.mensagem || `Erro ${response.status} na API.`);
  }
  return dados;
}

function consulta(params) {
  const busca = new URLSearchParams();
  Object.entries(params || {}).forEach(([chave, valor]) => {
    if (valor !== undefined && valor !== null && String(valor).length > 0) {
      busca.set(chave, String(valor));
    }
  });
  const query = busca.toString();
  return query ? `?${query}` : "";
}

export const api = {
  listarUsuarios: (solicitanteId) => request(`/usuarios${consulta({ solicitanteId })}`),
  criarUsuario: (corpo) => request("/usuarios", { method: "POST", body: JSON.stringify(corpo) }),
  login: (corpo) => request("/usuarios/login", { method: "POST", body: JSON.stringify(corpo) }),
  atualizarUsuario: (id, corpo) => request(`/usuarios/${id}`, { method: "PUT", body: JSON.stringify(corpo) }),
  excluirUsuario: (id) => request(`/usuarios/${id}`, { method: "DELETE" }),
  listarVagas: (params) => request(`/vagas${consulta(params)}`),
  criarVaga: (corpo) => request("/vagas", { method: "POST", body: JSON.stringify(corpo) }),
  atualizarVaga: (id, corpo) => request(`/vagas/${id}`, { method: "PUT", body: JSON.stringify(corpo) }),
  excluirVaga: (id) => request(`/vagas/${id}`, { method: "DELETE" }),
  listarCursos: (params) => request(`/cursos${consulta(params)}`),
  criarCurso: (corpo) => request("/cursos", { method: "POST", body: JSON.stringify(corpo) }),
  atualizarCurso: (id, corpo) => request(`/cursos/${id}`, { method: "PUT", body: JSON.stringify(corpo) }),
  excluirCurso: (id) => request(`/cursos/${id}`, { method: "DELETE" }),
  executarScraper: () => request("/scraper/executar", { method: "POST" })
};
