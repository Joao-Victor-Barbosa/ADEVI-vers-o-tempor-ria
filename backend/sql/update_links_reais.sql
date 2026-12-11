-- Atualiza seed local com links diretos (páginas do curso/vaga, não catálogo).

UPDATE cursos SET
  titulo='Excel para Ciência de Dados – Básico',
  instituicao='FGV',
  descricao='Planilhas, fórmulas, gráficos e tabelas dinâmicas. Página direta do curso gratuito FGV.',
  habilidades_ensinadas='Excel, Organização',
  link_afiliado='https://cursosgratuitos.fgv.br/curso/excel-para-ciencia-de-dados-basico',
  carga_horaria=15
WHERE id=1;

UPDATE cursos SET
  titulo='Storytelling e Técnicas de Apresentação',
  instituicao='FGV',
  descricao='Comunicação, assertividade e apresentações. Página direta do curso gratuito FGV.',
  habilidades_ensinadas='Comunicação, Liderança',
  link_afiliado='https://cursosgratuitos.fgv.br/curso/storytelling-e-tecnicas-de-apresentacao-conceitos-gerais-de-comunicacao',
  carga_horaria=16
WHERE id=2;

UPDATE cursos SET
  titulo='Excel na Prática',
  instituicao='Fundação Bradesco',
  descricao='Curso gratuito da Escola Virtual: planilhas, funções e gráficos. Link direto da ficha do curso.',
  habilidades_ensinadas='Excel, Informática',
  link_afiliado='https://www.ev.org.br/cursos/excel-na-pratica',
  carga_horaria=16
WHERE id=3;

UPDATE cursos SET
  titulo='Introdução ao Power BI',
  instituicao='Microsoft Learn',
  descricao='Trilha oficial Microsoft para relatórios e painéis — abre direto na formação.',
  habilidades_ensinadas='Power BI, Excel',
  link_afiliado='https://learn.microsoft.com/pt-br/training/paths/get-started-power-bi/',
  carga_horaria=4
WHERE id=4;

UPDATE cursos SET
  titulo='Spring Boot Expert: JPA, REST e AWS',
  instituicao='Udemy',
  descricao='API REST com Java e Spring Boot. Página direta do curso na Udemy.',
  habilidades_ensinadas='Java, Spring, SQL',
  link_afiliado='https://www.udemy.com/course/spring-boot-expert/',
  carga_horaria=58
WHERE id=5;

UPDATE cursos SET
  titulo='Liderança e Gestão de Pessoas',
  instituicao='Udemy',
  descricao='Liderança e comunicação para promoção. Página direta do curso na Udemy.',
  habilidades_ensinadas='Liderança, Comunicação',
  link_afiliado='https://www.udemy.com/course/lideranca-gestao-de-pessoas-completo-mba/',
  carga_horaria=11
WHERE id=6;

INSERT INTO cursos (titulo, instituicao, descricao, habilidades_ensinadas, link_afiliado, carga_horaria, origem, criador_id)
SELECT
  'Comunicação Escrita: Ortografia, Gramática e Texto',
  'Fundação Bradesco',
  'Escrita profissional clara para e-mails e documentos. Link direto da ficha do curso na Escola Virtual.',
  'Comunicação, Organização',
  'https://www.ev.org.br/cursos/comunicacao_escrita',
  20,
  'manual',
  3
WHERE NOT EXISTS (
  SELECT 1 FROM cursos WHERE link_afiliado = 'https://www.ev.org.br/cursos/comunicacao_escrita'
);

UPDATE vagas SET
  titulo='Analista de Suporte - Atendimento ao Cliente',
  empresa='Gupy',
  descricao='Atendimento remoto B2B/B2C na plataforma Gupy: resolução na primeira interação, triagem e base de conhecimento.',
  requisitos='Comunicação, Excel, Atendimento ao cliente',
  localidade='Remoto',
  link_candidatura='https://vempra.gupy.io/jobs/12589128',
  data_abertura=CURDATE()-INTERVAL 1 DAY,
  data_encerramento=CURDATE()+INTERVAL 20 DAY,
  selo_esg_verificado=0,
  tipo_certificacao=NULL,
  link_comprovante=NULL,
  ativa=1
WHERE id=1;

UPDATE vagas SET
  titulo='Desenvolvedor Java Jr / Trainee (Microserviços)',
  empresa='Autbank',
  descricao='Desenvolver microserviços em Java com Spring Boot, APIs REST, Maven, Git e SQL Server. Vaga real no Gupy.',
  requisitos='Java, SQL, Spring',
  localidade='São Paulo — SP (híbrido)',
  link_candidatura='https://autbank.gupy.io/jobs/12928737?jobBoardSource=gupy_public_page',
  data_abertura=CURDATE(),
  data_encerramento=CURDATE()+INTERVAL 25 DAY,
  selo_esg_verificado=1,
  tipo_certificacao='ABNT PR 2030',
  link_comprovante='https://www.abnt.org.br/',
  ativa=1
WHERE id=2;

UPDATE vagas SET
  titulo='Assistente Administrativo de Serviços de TI (PcD)',
  empresa='Softplan',
  descricao='Rotinas administrativas remotas em TI: planilhas, relatórios, suporte à gestão e organização de demandas.',
  requisitos='Excel, Organização, Comunicação',
  localidade='Remoto',
  link_candidatura='https://softplan.gupy.io/jobs/12972064',
  data_abertura=CURDATE()-INTERVAL 3 DAY,
  data_encerramento=CURDATE()+INTERVAL 18 DAY,
  selo_esg_verificado=0,
  tipo_certificacao=NULL,
  link_comprovante=NULL,
  ativa=1
WHERE id=3;

UPDATE vagas SET
  titulo='Analista de Dados PL',
  empresa='Hitss',
  descricao='Dashboards financeiros e operacionais com Power BI, DAX, Power Query e SQL. Vaga real no Gupy.',
  requisitos='SQL, Excel, Power BI',
  localidade='Remoto',
  link_candidatura='https://globalhitss.gupy.io/jobs/12879707',
  data_abertura=CURDATE()-INTERVAL 1 DAY,
  data_encerramento=CURDATE()+INTERVAL 30 DAY,
  selo_esg_verificado=1,
  tipo_certificacao='Sistema B',
  link_comprovante='https://www.sistemab.org/',
  ativa=1
WHERE id=4;

UPDATE vagas SET
  titulo='Analista de Gente e Gestão',
  empresa='Gomes de Matos Consultoria',
  descricao='RH generalista: recrutamento, treinamento, clima organizacional e indicadores de gente.',
  requisitos='Liderança, Comunicação, Excel',
  localidade='Fortaleza — CE',
  link_candidatura='https://gomesdematos.gupy.io/jobs/12968507',
  data_abertura=CURDATE()-INTERVAL 2 DAY,
  data_encerramento=CURDATE()+INTERVAL 15 DAY,
  selo_esg_verificado=1,
  tipo_certificacao='ABNT PR 2030',
  link_comprovante='https://www.abnt.org.br/',
  ativa=1
WHERE id=5;

UPDATE vagas SET
  titulo='Engenharia de Software Backend Java/Kotlin Jr',
  empresa='Itaú Unibanco',
  descricao='Microserviços Java/Kotlin, APIs, AWS e CI/CD no time Shared Experience IBBA. Candidatura direta no Gupy.',
  requisitos='Java, Spring, SQL, Comunicação',
  localidade='São Paulo — SP (híbrido)',
  link_candidatura='https://vemproitau.gupy.io/jobs/12863024?jobBoardSource=gupy_public_page',
  data_abertura=CURDATE(),
  data_encerramento=CURDATE()+INTERVAL 40 DAY,
  selo_esg_verificado=1,
  tipo_certificacao='Sistema B',
  link_comprovante='https://www.sistemab.org/',
  ativa=1
WHERE id=6;
