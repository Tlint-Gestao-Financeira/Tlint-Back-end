# Tlint - Gestão Financeira

## 1. Visão Geral

O Tlint é um aplicativo de gestão financeira pessoal criado para ajudar usuários a organizarem seus ganhos, gastos e planejamentos financeiros de forma simples e prática.

O foco principal do aplicativo é atender jovens que estão recebendo seus primeiros salários e precisam desenvolver o hábito de acompanhar o próprio dinheiro desde o início da vida financeira.

Apesar desse foco inicial, o aplicativo também poderá ser utilizado por qualquer pessoa que queira ter mais controle sobre suas finanças pessoais.

---

## 2. Objetivo do Aplicativo

O objetivo do Tlint é permitir que o usuário registre suas entradas e saídas de dinheiro, visualize sua situação financeira e crie planejamentos para usar melhor sua renda.

O aplicativo deve ajudar o usuário a responder perguntas como:

- Quanto eu ganhei este mês?
- Quanto eu gastei?
- Para onde meu dinheiro está indo?
- Quanto ainda posso gastar?
- Estou conseguindo seguir meu planejamento?
- Estou me aproximando dos meus objetivos financeiros?

---

## 3. Público-Alvo

O público-alvo principal do Tlint são jovens em início de vida financeira, especialmente aqueles que estão recebendo seus primeiros salários, bolsas, estágios, freelances ou outras fontes de renda.

Esse público geralmente precisa de uma solução simples, clara e educativa, sem excesso de termos técnicos ou telas complexas.

O aplicativo também poderá atender outros perfis de usuários que desejam organizar melhor seus ganhos, gastos e metas financeiras.

---

## 4. Problema que o Aplicativo Resolve

Muitas pessoas recebem dinheiro todos os meses, mas não conseguem acompanhar com clareza como esse dinheiro está sendo usado.

Entre os principais problemas estão:

- falta de controle sobre gastos do dia a dia;
- dificuldade para saber quanto ainda pode gastar;
- ausência de planejamento mensal;
- dificuldade para guardar dinheiro;
- falta de visão sobre categorias que mais consomem renda;
- uso desorganizado de Pix, cartão, dinheiro físico e contas digitais.

O Tlint busca resolver esse problema oferecendo uma forma simples de registrar, visualizar e planejar a vida financeira.

---

## 5. Solução Proposta

O Tlint propõe uma forma simples e visual para o usuário acompanhar sua vida financeira.

A solução será baseada no registro de receitas e despesas, organização por categorias, acompanhamento mensal e criação de planejamentos financeiros.

O aplicativo não deve ser apenas um local para anotar gastos, mas uma ferramenta para ajudar o usuário a entender seus hábitos financeiros e tomar decisões melhores com o próprio dinheiro.

A proposta é que o usuário consiga, de maneira rápida:

- registrar ganhos;
- registrar gastos;
- visualizar o saldo do mês;
- identificar onde mais gasta;
- criar planejamentos;
- acompanhar metas financeiras;
- receber orientações simples sobre sua situação financeira.

---

## 6. Estrutura Recomendada da Documentação

A documentação do projeto será organizada inicialmente nesta ordem:

1. Visão Geral
2. Objetivo do Aplicativo
3. Público-Alvo
4. Problema que o Aplicativo Resolve
5. Solução Proposta
6. Funcionalidades Principais
7. Funcionalidades Futuras
8. Regras de Negócio
9. Telas do Aplicativo
10. Tecnologias Utilizadas

Neste primeiro momento, o foco da documentação será definir claramente o que o aplicativo faz, qual problema resolve e quais funcionalidades devem existir antes de entrar em detalhes técnicos como banco de dados, arquitetura e código.

---

## 7. Tecnologias Utilizadas

O Tlint será desenvolvido inicialmente com uma arquitetura dividida entre aplicativo mobile, backend, banco de dados e integrações futuras.

### 7.1 Aplicativo Mobile

O aplicativo mobile será desenvolvido utilizando React Native, permitindo a criação de uma aplicação para dispositivos móveis com uma base de código em TypeScript.

Tecnologias previstas para o aplicativo:

- React Native;
- TypeScript;
- React Navigation;
- Axios para comunicação com o backend;
- armazenamento seguro para tokens de autenticação;
- biblioteca de gráficos para exibição de dados financeiros.

### 7.2 Backend

O backend será desenvolvido em Java utilizando Spring Boot. Ele será responsável por concentrar as regras de negócio, autenticação, persistência dos dados e comunicação com serviços externos.

Tecnologias previstas para o backend:

- Java;
- Spring Boot;
- Spring Web;
- Spring Security;
- JWT para autenticação;
- Spring Data JPA;
- Hibernate;
- Maven.

### 7.3 Banco de Dados

O banco de dados será responsável por armazenar os dados dos usuários, categorias, containers, compromissos financeiros, transações, planejamentos e metas financeiras.

Banco sugerido:

- PostgreSQL.

O PostgreSQL é uma boa escolha por ser robusto, relacional e adequado para sistemas que precisam manter dados financeiros organizados e consistentes.

### 7.4 Integrações Futuras

Em versões futuras, o Tlint poderá ser integrado com serviços externos, principalmente para permitir o uso do sistema por WhatsApp e com recursos de inteligência artificial.

Possíveis integrações futuras:

- WhatsApp Business API;
- serviço de inteligência artificial para interpretar mensagens do usuário;
- serviço de envio de notificações;
- integração com e-mail;
- integração com serviços de pagamento, caso o aplicativo tenha planos pagos no futuro.

---

## 8. Arquitetura Inicial do Sistema

A arquitetura inicial do Tlint será organizada em três partes principais:

1. Aplicativo mobile;
2. API backend;
3. Banco de dados.

Fluxo básico da aplicação:

```txt
Usuário
↓
Aplicativo React Native
↓
API Java com Spring Boot
↓
Banco de Dados PostgreSQL
```

O aplicativo mobile será responsável pela interface com o usuário. A API será responsável por processar as regras de negócio e proteger os dados. O banco de dados armazenará as informações de forma persistente.

### 8.1 Comunicação entre App e Backend

A comunicação entre o aplicativo e o backend será feita por meio de uma API REST.

Desde o início, a API utilizará versionamento na URL para facilitar evoluções futuras sem quebrar versões anteriores do aplicativo.

Padrão inicial de versionamento:

```txt
/api/v1/
```

Exemplos:

```txt
POST /api/v1/auth/login
GET /api/v1/transactions
GET /api/v1/dashboard/monthly
```

Exemplo de fluxo:

```txt
Usuário cadastra uma despesa no app
↓
O app envia os dados para a API
↓
A API valida os dados
↓
A API salva a despesa no banco
↓
A API retorna a resposta para o app
↓
O app atualiza a tela do usuário
```

### 8.2 Estrutura Recomendada do Backend

O backend poderá ser organizado em camadas para manter o código limpo e fácil de manter.

Estrutura sugerida:

```txt
Controller
Service
Repository
DTO
Entity
Security
Config
```

Responsabilidade de cada camada:

- Controller: recebe as requisições HTTP e retorna respostas para o app;
- Service: concentra as regras de negócio;
- Repository: acessa o banco de dados;
- DTO: define os dados que entram e saem da API;
- Entity: representa as tabelas do banco de dados;
- Security: controla autenticação e autorização;
- Config: concentra configurações do projeto.

### 8.3 Estrutura Recomendada do Aplicativo Mobile

O aplicativo mobile também deverá ter uma organização clara de pastas para evitar bagunça conforme o projeto crescer.

Estrutura sugerida:

```txt
src/
  screens/
  components/
  services/
  navigation/
  contexts/
  hooks/
  types/
  utils/
```

Responsabilidade de cada pasta:

- screens: telas principais do aplicativo;
- components: componentes reutilizáveis;
- services: comunicação com a API;
- navigation: configuração das rotas do app;
- contexts: estados globais, como autenticação;
- hooks: funções reutilizáveis com lógica de tela;
- types: tipagens do TypeScript;
- utils: funções auxiliares.

---

## 9. Arquitetura do Sistema

A arquitetura do Tlint será baseada em uma separação clara de responsabilidades entre aplicativo mobile, backend, banco de dados e integrações externas.

O objetivo dessa arquitetura é manter o sistema organizado, seguro, fácil de evoluir e preparado para futuras integrações, como inteligência artificial e WhatsApp.

### 9.1 Visão Geral da Arquitetura

```txt
Usuário
↓
Aplicativo Mobile - React Native
↓
API REST - Java com Spring Boot
↓
Camada de Serviços
↓
Camada de Repositórios
↓
Banco de Dados PostgreSQL
```

Em versões futuras, a arquitetura poderá incluir novos serviços externos:

```txt
WhatsApp Business API
↓
Webhook no Backend
↓
Serviço de Inteligência Artificial
↓
API do Tlint
↓
Banco de Dados PostgreSQL
```

### 9.2 Responsabilidade do Aplicativo Mobile

O aplicativo mobile será responsável por toda a interação direta com o usuário.

Principais responsabilidades:

- exibir as telas do sistema;
- permitir cadastro e login;
- permitir registro de receitas e despesas;
- exibir dashboard financeiro;
- exibir planejamentos e metas;
- enviar dados para o backend;
- receber dados da API;
- armazenar tokens de autenticação de forma segura;
- armazenar preferências locais simples.

O aplicativo não deve concentrar regras de negócio críticas. Cálculos e validações importantes devem ficar no backend para garantir segurança e consistência.

### 9.3 Responsabilidade do Backend

O backend será o centro da lógica do sistema.

Principais responsabilidades:

- autenticar usuários;
- autorizar acesso aos dados;
- validar informações recebidas do aplicativo;
- executar regras de negócio;
- salvar e consultar dados no banco;
- calcular resumos financeiros;
- controlar planejamentos e metas;
- expor endpoints para o aplicativo mobile;
- preparar a base para integrações futuras.

O backend deve garantir que um usuário só consiga acessar os próprios dados financeiros.

### 9.4 Responsabilidade do Banco de Dados

O banco de dados será responsável por armazenar os dados persistentes do sistema.

Principais dados armazenados:

- usuários;
- categorias;
- containers;
- transações;
- compromissos financeiros;
- planejamentos mensais;
- metas financeiras;
- dados de autenticação necessários;
- registros de auditoria, se necessário no futuro.

O banco principal do sistema será o PostgreSQL.

### 9.4.1 Estratégia de Soft Delete

Para dados financeiros importantes, como usuários, categorias, containers, transações e compromissos financeiros, o sistema deverá utilizar soft delete.

Soft delete significa que o registro não será removido fisicamente do banco de dados no momento da exclusão. Em vez disso, ele será marcado como excluído.

Campos sugeridos para esse controle:

```txt
deletedAt
```

Essa estratégia permite manter histórico, evitar perda acidental de dados e preservar consistência em relatórios antigos.

Aplicação inicial do soft delete:

- transações;
- categorias;
- containers;
- compromissos financeiros;
- usuários, quando houver exclusão de conta.

Observações:

- registros marcados como excluídos não devem aparecer nas listagens comuns;
- o backend deve filtrar automaticamente registros com `deletedAt` preenchido;
- categorias excluídas que já foram usadas em transações antigas podem continuar existindo para preservar o histórico financeiro.

### 9.5 Camadas do Backend

O backend será organizado em camadas.

Fluxo interno recomendado:

```txt
Controller
↓
Service
↓
Repository
↓
Database
```

#### Controller

Responsável por receber requisições HTTP e devolver respostas.

Exemplo:

```txt
POST /transactions
GET /transactions
GET /dashboard/monthly
```

O Controller não deve conter regra de negócio complexa. Ele apenas recebe a requisição, chama o Service e retorna a resposta.

#### Service

Responsável pelas regras de negócio.

Exemplos:

- validar se o valor de uma transação é maior que zero;
- calcular saldo mensal;
- verificar se uma categoria pertence ao usuário;
- calcular progresso de uma meta;
- verificar se o usuário ultrapassou o planejamento de uma categoria.

#### Repository

Responsável por acessar o banco de dados.

Exemplos:

- buscar transações de um usuário;
- salvar uma nova transação;
- buscar categorias;
- consultar metas financeiras.

#### Entity

Representa as tabelas do banco de dados dentro do código Java.

Exemplos:

- User;
- Transaction;
- Category;
- Container;
- FinancialCommitment.

#### DTO

Define os dados que entram e saem da API.

Os DTOs evitam que as entidades do banco sejam expostas diretamente para o aplicativo.

Exemplos:

- CreateTransactionRequest;
- TransactionResponse;
- LoginRequest;
- AuthResponse;
- MonthlyDashboardResponse.

### 9.6 Fluxo de Autenticação

O fluxo de autenticação inicial será baseado em e-mail, senha e JWT.

Fluxo de login:

```txt
Usuário informa e-mail e senha
↓
Aplicativo envia os dados para a API
↓
Backend valida as credenciais
↓
Backend gera um token JWT
↓
Aplicativo armazena o token de forma segura
↓
Aplicativo usa o token nas próximas requisições
```

Exemplo de uso do token:

```txt
GET /transactions
Authorization: Bearer token_do_usuario
```

O backend deverá validar o token antes de permitir acesso a rotas protegidas.

### 9.7 Fluxo de Cadastro de Transação

Exemplo de cadastro de uma despesa:

```txt
Usuário preenche os dados da despesa
↓
Aplicativo envia a requisição para a API
↓
Controller recebe a requisição
↓
Service valida os dados e aplica as regras de negócio
↓
Repository salva a transação no banco
↓
Backend retorna a transação criada
↓
Aplicativo atualiza a interface
```

Dados mínimos para uma transação:

- descrição;
- valor;
- tipo: receita ou despesa;
- categoria;
- data.

### 9.8 Fonte Principal dos Dados

O backend e o banco PostgreSQL serão a fonte principal dos dados do Tlint.

O aplicativo mobile poderá armazenar dados locais apenas para melhorar a experiência do usuário, como:

- tokens de autenticação;
- preferências de interface;
- status de onboarding;
- cache temporário de informações.

Dados financeiros importantes devem ser salvos no backend, evitando perda de informações caso o usuário troque de celular, desinstale o aplicativo ou limpe os dados locais.

### 9.9 Preparação para Integração com WhatsApp e IA

A arquitetura deve permitir que, no futuro, o usuário interaja com o Tlint por WhatsApp.

Exemplo de fluxo futuro:

```txt
Usuário envia mensagem no WhatsApp
↓
WhatsApp envia a mensagem para um webhook no backend
↓
Backend envia a mensagem para um serviço de IA
↓
IA identifica a intenção do usuário
↓
Backend executa a ação no sistema
↓
Resposta é enviada de volta para o WhatsApp
```

Exemplo:

```txt
Mensagem: Gastei 35 reais no almoço hoje
↓
Intenção identificada: criar despesa
↓
Categoria sugerida: Alimentação
↓
Valor: R$ 35,00
↓
Transação salva no banco
```

Essa integração não fará parte da primeira versão, mas a arquitetura será pensada para permitir essa evolução.

---

## 10. Funcionalidades da Primeira Versão

Como o Tlint também será utilizado como projeto de estudo, a primeira versão funcional terá como objetivo construir a base principal do sistema sem tentar implementar todos os recursos de uma vez.

Essa etapa funcionará como uma versão inicial do produto, permitindo validar a estrutura do backend, do aplicativo mobile, do banco de dados e da comunicação entre as partes.

Funcionalidades da primeira versão:

- cadastro de usuário;
- login de usuário;
- autenticação com JWT;
- cadastro de categorias financeiras;
- cadastro de receitas;
- cadastro de despesas;
- listagem de transações;
- edição de transações;
- exclusão de transações;
- visualização de resumo financeiro mensal;
- armazenamento dos dados no backend;
- comunicação entre React Native e API Java.

Funcionalidades que não entram na primeira versão:

- integração com WhatsApp;
- inteligência artificial;
- notificações avançadas;
- relatórios complexos;
- sincronização offline;
- integração bancária;

---

## 11. Funcionalidades Futuras

Após a primeira versão funcional, o Tlint poderá evoluir com novos recursos.

Funcionalidades futuras previstas:

- compromissos financeiros recorrentes;

- contas a pagar e a receber;

- planejamento mensal por categoria;

- metas financeiras;

- gráficos de evolução financeira;

- relatórios por período;

- notificações de limite de gastos;

- alertas de vencimento de contas;

- registro recorrente de receitas e despesas;

- uso offline com sincronização posterior;

- integração com WhatsApp;

- uso de inteligência artificial para interpretar comandos do usuário;

- sugestões financeiras personalizadas;

- versão web administrativa, se necessário.

### 11.1 Integração Futura com IA

A inteligência artificial poderá ser utilizada para interpretar mensagens em linguagem natural e transformar essas mensagens em ações dentro do sistema.

Exemplo:

```txt
Mensagem do usuário: Gastei 50 reais no mercado hoje
↓
IA identifica: despesa
↓
Valor: R$ 50,00
↓
Categoria sugerida: Alimentação
↓
Backend registra a transação
```

### 11.2 Integração Futura com WhatsApp

A integração com WhatsApp permitirá que o usuário registre transações e consulte informações sem abrir o aplicativo.

Exemplos de comandos futuros:

```txt
Gastei 25 reais com lanche
Quanto eu gastei esse mês?
Quanto ainda posso gastar com lazer?
Cadastrar salário de 1800 reais
```

---

## 12. Modelagem das Entidades

A modelagem inicial do sistema será baseada nas principais informações que o Tlint precisa armazenar.

O modelo atualizado considera os diagramas do diretório `planner`, especialmente o arquivo `DB_model.jpg`.

Nesse modelo, o banco é organizado em torno de usuários, categorias, containers, compromissos financeiros e transações. A ideia de compromisso financeiro continua existindo, mas a primeira versão do banco não possui uma tabela separada de ocorrências. A transação pode se vincular diretamente a um compromisso financeiro quando representar a efetivação desse compromisso.

Entidades principais:

- User;
- Category;
- Container;
- FinancialCommitment;
- Transaction.

Entidades planejadas para evolução:

- Budget;
- Goal, quando não for representada por `Container`.

### 12.1 User

Representa o usuário do aplicativo.

Campos sugeridos:

```txt
id
name
email
password
createdAt
updatedAt
deletedAt
```

Observações:

- o e-mail deve ser único;
- a senha deve ser armazenada criptografada;
- cada usuário deve acessar apenas os próprios dados.

### 12.2 Category

Representa uma categoria financeira usada para classificar receitas e despesas.

Campos sugeridos:

```txt
id
userId
name
type
isDefault
deletedAt
createdAt
updatedAt
```

Exemplos de categorias:

```txt
Alimentação
Transporte
Lazer
Salário
Educação
Saúde
Moradia
Assinaturas
Outros
```

Observações:

- uma categoria pode ser do tipo receita ou despesa;
- categorias podem ser criadas pelo sistema ou pelo próprio usuário;
- uma categoria pertence a um usuário, caso seja personalizada;
- categorias padrão do sistema serão identificadas pelo campo `isDefault = true`;
- categorias personalizadas serão identificadas pelo campo `isDefault = false` e terão vínculo com um usuário específico;
- categorias padrão podem ter `userId` vazio ou nulo, pois pertencem ao sistema;
- categorias personalizadas devem possuir `userId`, pois pertencem a um usuário;
- categorias excluídas deverão usar soft delete para preservar histórico.

### 12.3 Container

Representa um local, reserva, conta ou cofre financeiro do usuário.

O container permite que o sistema saiba de onde o dinheiro saiu ou para onde o dinheiro entrou. Ele também pode representar uma reserva com objetivo, como uma meta financeira simples.

Exemplos de containers:

```txt
Carteira
Conta corrente
Conta digital
Cofrinho
Reserva de emergência
Meta: Comprar notebook
Cartão de crédito
```

Campos sugeridos:

```txt
id
userId
name
type
currentAmount
targetAmount
deadline
deletedAt
createdAt
updatedAt
```

Tipos possíveis:

```txt
WALLET
BANK_ACCOUNT
DIGITAL_ACCOUNT
CASH
SAFE
GOAL
CREDIT_CARD
OTHER
```

Observações:

- todo container pertence a um usuário;
- o campo `currentAmount` representa o valor atual armazenado ou controlado naquele container;
- o campo `targetAmount` é opcional e pode ser usado quando o container representar uma meta ou reserva;
- o campo `deadline` é opcional e pode ser usado para metas com prazo;
- containers podem ser usados como origem ou destino de transações;
- containers excluídos deverão usar soft delete para preservar histórico financeiro;
- metas financeiras simples podem ser representadas como containers do tipo `GOAL`.

### 12.4 Transaction

Representa uma movimentação financeira do usuário.

Em vez de criar entidades separadas para receita e despesa, o sistema usará uma entidade única chamada Transaction.

A transação representa aquilo que realmente aconteceu no dinheiro do usuário. Ou seja, uma receita recebida ou uma despesa paga.

Quando uma transação vier de um compromisso financeiro, ela poderá ser vinculada diretamente a esse compromisso. Dessa forma, o sistema separa o que estava previsto do que foi efetivamente pago ou recebido.

Campos sugeridos:

```txt
id
userId
categoryId
financialCommitmentId
title
description
type
amount
date
fromContainerId
toContainerId
deletedAt
createdAt
updatedAt
```

Tipos possíveis:

```txt
INCOME
EXPENSE
```

Observações:

- toda transação pertence a um usuário;
- toda transação pode estar associada a uma categoria;
- uma transação pode estar associada a um compromisso financeiro;
- uma transação sem vínculo com compromisso financeiro será considerada uma movimentação avulsa;
- uma transação pode possuir container de origem, container de destino ou ambos;
- receitas normalmente entram em um `toContainerId`;
- despesas normalmente saem de um `fromContainerId`;
- transferências podem usar `fromContainerId` e `toContainerId` ao mesmo tempo;
- o valor deve ser maior que zero;
- o tipo define se a transação entra como ganho ou gasto;
- forma de pagamento e observações podem ser adicionadas em uma evolução futura, mas não fazem parte do modelo atual do banco no planner;
- transações deverão usar soft delete, evitando exclusão física imediata do banco.

### 12.5 FinancialCommitment

Representa um compromisso financeiro previsto pelo usuário.

Um compromisso financeiro é uma obrigação ou previsão de pagamento ou recebimento. Ele não representa a movimentação real do dinheiro, mas sim aquilo que o usuário espera pagar ou receber.

Exemplos de compromissos financeiros:

```txt
Aluguel
Conta de energia
Internet
Assinatura de streaming
Parcela de uma compra
Salário mensal
Freelance a receber
Mensalidade de curso
```

Campos sugeridos:

```txt
id
userId
title
description
amount
startDate
endDate
type
recurrenceType
dueDay
categoryId
fromContainerId
toContainerId
isActive
deletedAt
createdAt
updatedAt
```

Tipos possíveis:

```txt
INCOME
EXPENSE
```

Frequências possíveis:

```txt
NONE
DAILY
WEEKLY
MONTHLY
YEARLY
CUSTOM
```

Status possíveis:

```txt
isActive = true
isActive = false
```

Observações:

- todo compromisso financeiro pertence a um usuário;
- um compromisso pode representar uma entrada prevista ou uma saída prevista;
- o campo `amount` representa o valor esperado, mas o valor real pode ser diferente na transação;
- o campo `recurrenceType` define se o compromisso é único, diário, semanal, mensal, anual ou personalizado;
- o campo `dueDay` pode ser usado para compromissos mensais, como vencimento todo dia 10;
- o campo `fromContainerId` indica de onde o dinheiro deve sair, quando fizer sentido;
- o campo `toContainerId` indica para onde o dinheiro deve entrar, quando fizer sentido;
- compromissos inativos não devem gerar novas transações previstas;
- o vínculo entre `FinancialCommitment` e `Transaction` permite saber quais pagamentos ou recebimentos efetivaram aquele compromisso.

Exemplos:

```txt
Aluguel todo dia 10:
recurrenceType = MONTHLY
dueDay = 10
fromContainerId = Conta corrente

Salário mensal:
recurrenceType = MONTHLY
dueDay = 5
toContainerId = Conta corrente

Pagamento semanal:
recurrenceType = WEEKLY
```

### 12.6 Observação sobre Ocorrências de Compromissos

O modelo atual do banco no diretório `planner` não possui uma tabela própria para ocorrências de compromissos financeiros.

Na primeira versão, uma transação poderá se vincular diretamente a um compromisso financeiro por meio de `financialCommitmentId`.

Em versões futuras, se o sistema precisar controlar cada vencimento individualmente, poderá ser criada uma entidade intermediária, como `FinancialCommitmentOccurrence`, para representar cada parcela, vencimento ou recebimento previsto.

### 12.7 Budget

Representa o planejamento financeiro mensal do usuário.

Campos sugeridos:

```txt
id
userId
categoryId
month
year
plannedAmount
createdAt
updatedAt
```

Exemplo:

```txt
Categoria: Alimentação
Mês: 06
Ano: 2026
Valor planejado: R$ 400,00
```

Observações:

- o planejamento será feito por mês e ano;
- o usuário poderá definir limite por categoria;
- o sistema poderá comparar o valor planejado com o valor gasto.

### 12.8 Goal

Representa uma meta financeira do usuário.

No modelo atualizado do banco, metas simples também podem ser representadas por `Container` com `type = GOAL`, usando `currentAmount`, `targetAmount` e `deadline`.

O campo `currentAmount` poderá ser atualizado manualmente pelo usuário na primeira versão do sistema. Isso simplifica o desenvolvimento inicial e permite que o usuário informe quanto já guardou para determinada meta.

Em versões futuras, o valor atual da meta poderá ser calculado automaticamente com base em transações vinculadas à meta.

Campos sugeridos:

```txt
id
userId
name
targetAmount
currentAmount
deadline
priority
status
createdAt
updatedAt
```

Status possíveis:

```txt
ACTIVE
COMPLETED
CANCELED
```

Prioridades possíveis:

```txt
LOW
MEDIUM
HIGH
```

Exemplo:

```txt
Meta: Comprar notebook
Valor desejado: R$ 3.500,00
Valor atual: R$ 800,00
Prazo: 12/2026
Status: ACTIVE
```

---

## 13. Regras de Negócio

As regras de negócio definem como o sistema deve se comportar em situações importantes.

### 13.1 Regras de Usuário

- o usuário deve possuir nome, e-mail e senha;
- o e-mail deve ser único no sistema;
- a senha deve ser criptografada antes de ser salva;
- um usuário autenticado só pode acessar seus próprios dados;
- dados financeiros de um usuário não podem ser retornados para outro usuário.

### 13.2 Regras de Categoria

- uma categoria deve possuir nome e tipo;
- o tipo da categoria deve ser receita ou despesa;
- o usuário pode criar categorias personalizadas;
- o usuário só pode editar ou excluir categorias próprias;
- uma categoria em uso por transações não deve ser removida sem tratamento adequado.

### 13.3 Regras de Transação

- toda transação deve pertencer a um usuário;
- toda transação deve possuir descrição, valor, tipo e data;
- o valor da transação deve ser maior que zero;
- o tipo da transação deve ser receita ou despesa;
- a transação pode ter uma categoria associada;
- a transação pode estar vinculada a um compromisso financeiro;
- ao pagar ou receber um compromisso financeiro, o sistema deve criar uma transação real vinculada a esse compromisso;
- o valor real da transação pode ser diferente do valor previsto no compromisso financeiro;
- transações de receita devem informar o container de destino quando houver controle de containers;
- transações de despesa devem informar o container de origem quando houver controle de containers;
- transações de transferência devem informar container de origem e container de destino;
- uma transação não deve movimentar containers de outro usuário;
- o usuário só pode editar ou excluir suas próprias transações;
- receitas aumentam o saldo do período;
- despesas reduzem o saldo do período.

### 13.4 Regras de Containers

- todo container deve pertencer a um usuário;
- um container deve possuir nome, tipo e valor atual;
- o valor atual do container deve ser atualizado quando houver transações vinculadas a ele;
- receitas aumentam o valor do container de destino;
- despesas reduzem o valor do container de origem;
- transferências reduzem o valor do container de origem e aumentam o valor do container de destino;
- o usuário só pode visualizar, editar ou excluir os próprios containers;
- containers excluídos devem usar soft delete para preservar histórico;
- um container usado em transações antigas não deve ser removido fisicamente do banco;
- containers do tipo `GOAL` podem utilizar `targetAmount` e `deadline` para representar metas financeiras simples.

### 13.5 Regras de Compromissos Financeiros

- todo compromisso financeiro deve pertencer a um usuário;
- um compromisso financeiro deve possuir descrição, tipo, valor esperado e data inicial;
- o tipo do compromisso deve ser receita ou despesa;
- o valor esperado deve ser maior que zero;
- compromissos financeiros podem ser únicos ou recorrentes;
- compromissos recorrentes devem possuir tipo de recorrência definido;
- compromissos mensais podem usar um dia fixo de vencimento, como todo dia 5 ou todo dia 10;
- compromissos personalizados poderão usar regras como a cada 5 dias, a cada 2 semanas ou a cada 3 meses em versões futuras;
- o usuário só pode visualizar, editar, pausar, cancelar ou concluir os próprios compromissos;
- compromissos inativos não devem gerar novas previsões;
- um compromisso pode indicar container de origem ou destino;
- pagamentos ou recebimentos de compromissos devem gerar transações vinculadas por `financialCommitmentId`.

### 13.6 Regras de Dashboard

- o total de receitas do mês será calculado pela soma das transações do tipo INCOME;
- o total de despesas do mês será calculado pela soma das transações do tipo EXPENSE;
- o saldo mensal será calculado por receitas menos despesas;
- os gastos por categoria serão calculados com base nas despesas do período;
- previsões financeiras poderão considerar compromissos financeiros ativos no período;
- saldos por container deverão considerar as transações de entrada, saída e transferência vinculadas a cada container;
- o dashboard deve considerar apenas dados do usuário autenticado.

### 13.7 Regras de Planejamento

- o planejamento será separado por mês e ano;
- o usuário poderá definir um valor planejado para cada categoria;
- o sistema deverá comparar o valor planejado com o valor realizado;
- se o gasto ultrapassar o planejado, o sistema poderá exibir alerta;
- planejamentos pertencem exclusivamente ao usuário que os criou.

### 13.8 Regras de Metas

- uma meta deve possuir nome e valor desejado;
- o valor desejado deve ser maior que zero;
- o valor atual não pode ser negativo;
- o progresso da meta será calculado por valor atual dividido pelo valor desejado;
- no modelo atualizado, metas simples podem ser representadas por containers do tipo `GOAL`;
- na primeira versão, o valor atual da meta será atualizado manualmente pelo usuário;
- em versões futuras, o valor atual poderá ser calculado automaticamente a partir de transações vinculadas à meta;
- uma meta pode estar ativa, concluída ou cancelada;
- quando o valor atual atingir o valor desejado, a meta poderá ser marcada como concluída.

---

## 14. Endpoints da API

A API será organizada em recursos, seguindo o padrão REST.

Todos os endpoints deverão utilizar versionamento desde o início.

Prefixo padrão da API:

```txt
/api/v1
```

Endpoints de listagem deverão considerar paginação para evitar retorno excessivo de dados.

Parâmetros padrão de paginação:

```txt
page
size
sort
```

Exemplo:

```txt
GET /api/v1/transactions?page=0&size=20&sort=date,desc
```

### 14.1 Autenticação

```txt
POST /api/v1/auth/register
POST /api/v1/auth/login
POST /api/v1/auth/logout
GET /api/v1/auth/me
```

Responsabilidades:

- cadastrar usuário;
- autenticar usuário;
- encerrar sessão;
- retornar dados do usuário autenticado.

### 14.2 Usuários

```txt
GET /api/v1/users/me
PATCH /api/v1/users/me
DELETE /api/v1/users/me
```

Responsabilidades:

- buscar perfil do usuário autenticado;
- atualizar dados do perfil;
- excluir conta do usuário.

### 14.3 Categorias

```txt
GET /api/v1/categories?page=0&size=20
POST /api/v1/categories
GET /api/v1/categories/{id}
PATCH /api/v1/categories/{id}
DELETE /api/v1/categories/{id}
```

Responsabilidades:

- listar categorias do usuário;
- criar categoria;
- buscar categoria específica;
- atualizar categoria;
- excluir categoria.

### 14.4 Transações

```txt
GET /api/v1/transactions?page=0&size=20
POST /api/v1/transactions
GET /api/v1/transactions/{id}
PATCH /api/v1/transactions/{id}
DELETE /api/v1/transactions/{id}
POST /api/v1/financial-commitments/{id}/pay
```

Filtros possíveis na listagem:

```txt
GET /api/v1/transactions?month=6&year=2026&page=0&size=20
GET /api/v1/transactions?type=EXPENSE&page=0&size=20
GET /api/v1/transactions?categoryId=1&page=0&size=20
GET /api/v1/transactions?containerId=1&page=0&size=20
GET /api/v1/transactions?financialCommitmentId=1&page=0&size=20
```

Responsabilidades:

- listar transações;
- criar receita ou despesa;
- buscar uma transação;
- atualizar transação;
- excluir transação;
- criar uma transação a partir do pagamento ou recebimento de um compromisso financeiro.

### 14.5 Containers

```txt
GET /api/v1/containers?page=0&size=20
POST /api/v1/containers
GET /api/v1/containers/{id}
PATCH /api/v1/containers/{id}
DELETE /api/v1/containers/{id}
GET /api/v1/containers/{id}/transactions?page=0&size=20
```

Responsabilidades:

- listar containers do usuário;
- criar container;
- buscar container específico;
- atualizar container;
- excluir container com soft delete;
- listar transações relacionadas a um container;
- impedir acesso a containers de outros usuários.

### 14.6 Compromissos Financeiros

```txt
GET /api/v1/financial-commitments?page=0&size=20
POST /api/v1/financial-commitments
GET /api/v1/financial-commitments/{id}
PATCH /api/v1/financial-commitments/{id}
DELETE /api/v1/financial-commitments/{id}
PATCH /api/v1/financial-commitments/{id}/activate
PATCH /api/v1/financial-commitments/{id}/deactivate
POST /api/v1/financial-commitments/{id}/pay
```

Responsabilidades:

- listar compromissos financeiros do usuário;
- criar compromisso financeiro único ou recorrente;
- buscar compromisso financeiro específico;
- atualizar dados do compromisso;
- ativar ou desativar compromisso;
- registrar pagamento ou recebimento do compromisso criando uma transação vinculada;
- impedir acesso a compromissos de outros usuários.

### 14.7 Dashboard

```txt
GET /api/v1/dashboard/monthly?month=6&year=2026
GET /api/v1/dashboard/categories?month=6&year=2026
GET /api/v1/dashboard/forecast?month=6&year=2026
```

Responsabilidades:

- retornar resumo mensal;
- retornar total de receitas;
- retornar total de despesas;
- retornar saldo;
- retornar gastos por categoria.
- retornar previsão do mês considerando compromissos pendentes.

### 14.8 Planejamentos

```txt
GET /api/v1/budgets?month=6&year=2026&page=0&size=20
POST /api/v1/budgets
GET /api/v1/budgets/{id}
PATCH /api/v1/budgets/{id}
DELETE /api/v1/budgets/{id}
```

Responsabilidades:

- listar planejamentos do mês;
- criar planejamento por categoria;
- atualizar valor planejado;
- excluir planejamento.

### 14.9 Metas

```txt
GET /api/v1/goals?page=0&size=20
POST /api/v1/goals
GET /api/v1/goals/{id}
PATCH /api/v1/goals/{id}
DELETE /api/v1/goals/{id}
PATCH /api/v1/goals/{id}/progress
```

Responsabilidades:

- listar metas;
- criar meta;
- atualizar meta;
- excluir meta;
- atualizar progresso da meta.

---

## 15. Telas do Aplicativo

As telas do aplicativo serão organizadas para permitir uma navegação simples e direta.

### 15.1 Telas de Acesso

- Splash Screen;
- Onboarding;
- Login;
- Cadastro;
- Recuperação de senha, futuramente.

### 15.2 Telas Principais

- Home/Dashboard;
- Transações;
- Nova transação;
- Detalhes da transação;
- Categorias;
- Containers;
- Compromissos financeiros;
- Contas a pagar e a receber;
- Planejamento mensal;
- Metas;
- Perfil;
- Configurações.

### 15.3 Home/Dashboard

A tela inicial deve apresentar um resumo financeiro do mês.

Informações principais:

- total de receitas;
- total de despesas;
- saldo mensal;
- principais categorias de gasto;
- transações recentes;
- progresso de metas, futuramente.

### 15.4 Tela de Transações

A tela de transações deve permitir que o usuário visualize suas movimentações financeiras.

Funcionalidades:

- listar receitas e despesas;
- filtrar por mês;
- filtrar por tipo;
- filtrar por categoria;
- filtrar por container;
- filtrar por compromisso financeiro;
- abrir detalhes da transação;
- editar transação;
- excluir transação.

### 15.5 Tela de Nova Transação

Tela usada para cadastrar receita ou despesa.

Campos principais:

- tipo;
- descrição;
- valor;
- categoria;
- data;
- container de origem;
- container de destino;
- compromisso financeiro vinculado, quando existir;

### 15.6 Tela de Containers

Tela usada para cadastrar e acompanhar contas, carteiras, cofres, reservas e metas simples.

Funcionalidades:

- listar containers do usuário;
- cadastrar conta, carteira, cofre ou meta;
- visualizar saldo atual por container;
- visualizar transações relacionadas ao container;
- definir valor desejado e prazo quando o container for uma meta;
- editar ou excluir container com soft delete.

### 15.7 Tela de Compromissos Financeiros

Tela usada para cadastrar e acompanhar contas, receitas previstas e despesas recorrentes.

Funcionalidades:

- listar compromissos ativos;
- cadastrar compromisso único ou recorrente;
- definir valor esperado;
- definir data de vencimento;
- definir frequência, como mensal, semanal ou a cada quantidade específica de dias;
- definir container de origem ou destino;
- ativar ou desativar compromisso;
- registrar pagamento ou recebimento do compromisso.

### 15.8 Tela de Contas a Pagar e Receber

Tela usada para acompanhar compromissos financeiros ativos que representam valores previstos.

Informações principais:

- descrição;
- valor esperado;
- data de vencimento;
- status;
- categoria;
- container de origem ou destino;
- opção de marcar como pago ou recebido.

### 15.9 Tela de Planejamento

Tela usada para definir limites mensais por categoria.

Informações principais:

- mês e ano;
- categoria;
- valor planejado;
- valor realizado;
- diferença entre planejado e realizado.

### 15.10 Tela de Metas

Tela usada para acompanhar objetivos financeiros.

Informações principais:

- nome da meta;
- valor desejado;
- valor atual;
- percentual concluído;
- prazo;
- status.

Observação:

- metas simples podem ser exibidas a partir de containers do tipo `GOAL`.

---

## 16. Fluxos do Usuário

Os fluxos descrevem os caminhos principais que o usuário seguirá dentro do aplicativo.

### 16.1 Fluxo de Primeiro Acesso

```txt
Usuário abre o app
↓
Visualiza a tela de apresentação
↓
Cria uma conta
↓
Faz login
↓
Acessa a Home/Dashboard
```

### 16.2 Fluxo de Login

```txt
Usuário informa e-mail e senha
↓
App envia os dados para a API
↓
Backend valida as credenciais
↓
Backend retorna token de autenticação
↓
App armazena o token com segurança
↓
Usuário acessa as telas protegidas
```

### 16.3 Fluxo de Cadastro de Despesa

```txt
Usuário acessa Nova Transação
↓
Seleciona o tipo Despesa
↓
Informa descrição, valor, categoria e data
↓
Confirma o cadastro
↓
App envia os dados para a API
↓
Backend salva a transação
↓
App atualiza o dashboard e a lista de transações
```

### 16.4 Fluxo de Cadastro de Receita

```txt
Usuário acessa Nova Transação
↓
Seleciona o tipo Receita
↓
Informa descrição, valor, categoria e data
↓
Confirma o cadastro
↓
App envia os dados para a API
↓
Backend salva a transação
↓
App atualiza o dashboard e a lista de transações
```

### 16.5 Fluxo de Planejamento Mensal

```txt
Usuário acessa Planejamento
↓
Seleciona mês e ano
↓
Define limite por categoria
↓
App envia o planejamento para a API
↓
Backend salva os dados
↓
Sistema compara planejado com realizado
```

### 16.6 Fluxo de Criação de Meta

```txt
Usuário acessa Metas
↓
Cria uma nova meta
↓
Informa nome, valor desejado e prazo
↓
Backend salva a meta
↓
App exibe o progresso da meta
```

---

## 17. Critérios de Segurança

Como o Tlint lidará com dados financeiros pessoais, a segurança deve ser considerada desde o início.

### 17.1 Autenticação

- utilizar autenticação baseada em JWT;
- proteger rotas privadas;
- validar o token em todas as requisições protegidas;
- não permitir acesso a dados sem autenticação;
- aplicar rate limiting nos endpoints de autenticação para reduzir risco de ataques de força bruta.

Endpoints que devem receber atenção especial:

```txt
POST /api/v1/auth/login
POST /api/v1/auth/register
```

O rate limiting deverá limitar a quantidade de tentativas em determinado intervalo de tempo, principalmente no login.

### 17.2 Senhas

- nunca armazenar senhas em texto puro;
- utilizar algoritmo seguro para hash de senha, como BCrypt;
- validar tamanho mínimo da senha;
- evitar mensagens de erro que revelem se o e-mail existe ou não.

### 17.3 Autorização

- garantir que cada usuário acesse apenas os próprios dados;
- validar o usuário autenticado antes de buscar, editar ou excluir dados;
- nunca confiar apenas no id enviado pelo aplicativo;
- obter o usuário pela autenticação, não pelo corpo da requisição.

### 17.4 Dados Sensíveis no Aplicativo

- armazenar tokens em local seguro;
- evitar salvar dados sensíveis em armazenamento comum;
- usar AsyncStorage apenas para preferências simples;
- considerar SecureStore ou Keychain para tokens.

### 17.5 Validação de Dados

- validar entradas no backend;
- impedir valores negativos em transações;
- validar e-mail;
- validar campos obrigatórios;
- tratar erros de forma padronizada.

### 17.6 Comunicação

- utilizar HTTPS em ambiente de produção;
- não expor segredos no aplicativo mobile;
- manter variáveis sensíveis em ambiente seguro no backend;
- configurar CORS de forma adequada.

### 17.7 Paginação e Controle de Retorno

- endpoints de listagem devem utilizar paginação;
- evitar retorno de grandes volumes de dados em uma única requisição;
- permitir filtros por mês, ano, tipo e categoria quando fizer sentido;
- definir tamanho padrão de página para listagens.

Exemplo de paginação:

```txt
GET /api/v1/transactions?page=0&size=20
```

---

## 18. Roadmap de Desenvolvimento

O desenvolvimento será dividido em etapas para facilitar o aprendizado e a evolução do sistema.

A prioridade será desenvolver primeiro o backend e o banco de dados. Somente depois que a API estiver estruturada, testada e com os principais endpoints funcionando, o aplicativo mobile será desenvolvido em React Native.

Essa ordem evita que o front seja criado sem uma base sólida de dados e regras de negócio.

### Etapa 1 — Preparação do Backend e Banco de Dados

Objetivo: criar a estrutura inicial do backend e preparar o ambiente de persistência.

Tarefas:

- criar repositório do projeto;
- criar projeto backend com Spring Boot;
- configurar Maven;
- configurar PostgreSQL;
- configurar conexão com o banco de dados;
- configurar variáveis de ambiente;
- organizar estrutura de pastas do backend;
- definir padrão de commits;
- configurar tratamento global de erros;
- configurar validações iniciais.

### Etapa 2 — Modelagem e Migrations do Banco

Objetivo: definir e criar as tabelas principais do sistema.

Tarefas:

- criar entidade User;
- criar entidade Category;
- criar entidade Container;
- criar entidade FinancialCommitment;
- criar entidade Transaction;
- configurar relacionamentos entre entidades;
- criar migrations do banco de dados;
- validar criação das tabelas no PostgreSQL;
- testar persistência inicial com Spring Data JPA.

### Etapa 3 — Autenticação e Usuário no Backend

Objetivo: permitir cadastro, login e identificação segura do usuário.

Tarefas:

- criar cadastro de usuário;
- criptografar senha com BCrypt;
- criar login;
- gerar JWT;
- proteger rotas privadas;
- criar endpoint de usuário autenticado;
- criar atualização de perfil;
- garantir que cada usuário acesse apenas os próprios dados.

### Etapa 4 — Categorias no Backend

Objetivo: permitir organização das transações por categoria.

Tarefas:

- criar CRUD de categorias;
- criar categorias padrão;
- vincular categorias ao usuário;
- validar se a categoria pertence ao usuário autenticado;
- impedir acesso indevido a categorias de outros usuários;
- testar endpoints de categorias.

### Etapa 5 — Transações no Backend

Objetivo: permitir cadastro e gestão de receitas e despesas.

Tarefas:

- criar cadastro de receita;
- criar cadastro de despesa;
- listar transações;
- buscar transação por id;
- editar transações;
- excluir transações;
- criar filtros por mês, ano, tipo, categoria, container e compromisso financeiro;
- vincular transações a containers de origem e destino;
- vincular transações a compromissos financeiros, quando existirem;
- validar valor maior que zero;
- garantir que o usuário só acesse suas próprias transações;
- testar endpoints de transações.

### Etapa 6 — Containers no Backend

Objetivo: permitir que o usuário organize onde o dinheiro está, para onde ele vai e quais reservas ou metas simples possui.

Tarefas:

- criar CRUD de containers;
- permitir tipos como carteira, conta, cofre, meta e cartão;
- vincular containers ao usuário autenticado;
- atualizar saldos de containers a partir de transações;
- permitir consulta de transações por container;
- garantir que o usuário só acesse seus próprios containers;
- testar endpoints de containers.

### Etapa 7 — Compromissos Financeiros no Backend

Objetivo: permitir que o usuário cadastre contas, despesas recorrentes e receitas previstas.

Tarefas:

- criar CRUD de compromissos financeiros;
- permitir compromisso único e recorrente;
- permitir frequências mensal, semanal e por intervalo de dias;
- vincular compromisso a categoria;
- vincular compromisso a container de origem ou destino;
- ativar e desativar compromissos;
- criar transação vinculada ao pagar ou receber um compromisso;
- garantir que o usuário só acesse seus próprios compromissos;
- testar endpoints de compromissos financeiros.

### Etapa 8 — Dashboard no Backend

Objetivo: criar os cálculos financeiros principais da aplicação.

Tarefas:

- calcular receitas do mês;
- calcular despesas do mês;
- calcular saldo mensal;
- calcular gastos por categoria;
- calcular previsão mensal com base em compromissos financeiros pendentes;
- calcular saldos por container;
- criar endpoint de dashboard mensal;
- criar endpoint de resumo por categoria;
- criar endpoint de previsão mensal;
- testar os cálculos com dados cadastrados no banco.

### Etapa 9 — Planejamento Mensal no Backend

Objetivo: permitir que o usuário defina limites mensais por categoria.

Tarefas:

- criar CRUD de planejamentos;
- salvar planejamento por mês e ano;
- vincular planejamento a uma categoria;
- comparar valor planejado com valor realizado;
- retornar status do planejamento por categoria;
- testar regras de planejamento.

### Etapa 10 — Metas Financeiras no Backend

Objetivo: permitir criação e acompanhamento de metas financeiras.

Tarefas:

- criar CRUD de metas;
- calcular progresso da meta;
- atualizar valor atual;
- marcar meta como concluída;
- validar status da meta;
- testar endpoints de metas.

### Etapa 11 — Testes e Revisão da API

Objetivo: garantir que o backend esteja funcional antes de iniciar o aplicativo mobile.

Tarefas:

- testar endpoints no Postman, Insomnia ou ferramenta similar;
- criar testes automatizados para services;
- criar testes automatizados para controllers principais;
- testar regras de negócio com JUnit;
- testar endpoints críticos com MockMvc ou ferramenta equivalente;
- revisar regras de negócio;
- revisar validações;
- revisar respostas de erro;
- documentar exemplos de requisição e resposta;
- ajustar endpoints antes da integração com o front.

### Etapa 12 — Preparação do Aplicativo Mobile

Objetivo: criar a base do aplicativo em React Native após a API estar funcional.

Tarefas:

- criar projeto mobile com React Native;
- configurar TypeScript;
- configurar React Navigation;
- configurar Axios;
- configurar armazenamento seguro de token;
- organizar estrutura de pastas do app;
- criar tema visual inicial.

### Etapa 13 — Integração do App com Autenticação

Objetivo: conectar o aplicativo mobile ao sistema de autenticação do backend.

Tarefas:

- criar tela de cadastro;
- criar tela de login;
- integrar login com a API;
- armazenar token com segurança;
- criar contexto de autenticação;
- proteger rotas internas do app;
- criar fluxo de logout.

### Etapa 14 — Integração do App com Gestão Financeira

Objetivo: conectar o aplicativo às principais funcionalidades financeiras da API.

Tarefas:

- criar tela de categorias;
- integrar categorias com a API;
- criar tela de nova transação;
- integrar cadastro de receitas e despesas;
- criar tela de listagem de transações;
- criar edição e exclusão de transações;
- criar filtros por mês, tipo, categoria e container.

### Etapa 15 — Dashboard e Experiência Mobile

Objetivo: exibir os dados financeiros de forma clara no aplicativo.

Tarefas:

- criar tela Home/Dashboard;
- integrar resumo mensal com a API;
- exibir receitas, despesas e saldo;
- exibir gastos por categoria;
- exibir saldos por container;
- adicionar loading e tratamento de erro;
- melhorar mensagens de feedback;
- melhorar design das telas.

### Etapa 16 — Containers no Mobile

Objetivo: permitir que o usuário acompanhe contas, carteiras, cofres e metas simples pelo aplicativo.

Tarefas:

- criar tela de containers;
- integrar containers com a API;
- exibir saldo atual por container;
- exibir transações por container;
- permitir criação de containers de meta;
- permitir edição e exclusão de containers.

### Etapa 17 — Compromissos Financeiros no Mobile

Objetivo: permitir que o usuário acompanhe contas a pagar, contas a receber e compromissos recorrentes pelo aplicativo.

Tarefas:

- criar tela de compromissos financeiros;
- criar tela de contas a pagar e receber;
- integrar compromissos financeiros com a API;
- permitir marcar compromisso como pago ou recebido;
- permitir ativar e desativar compromisso;
- exibir compromissos ativos e inativos.

### Etapa 18 — Planejamento e Metas no Mobile

Objetivo: integrar as funcionalidades de planejamento e metas ao aplicativo.

Tarefas:

- criar tela de planejamento mensal;
- integrar planejamentos com a API;
- criar tela de metas;
- integrar metas com a API;
- exibir progresso das metas;
- exibir comparação entre planejado e realizado.

### Etapa 19 — Funcionalidades Futuras

Objetivo: preparar o sistema para recursos avançados.

Tarefas:

- estudar notificações;
- estudar uso offline;
- estudar integração com WhatsApp;
- estudar integração com IA;
- planejar webhooks;
- planejar processamento de mensagens em linguagem natural.

---

## 19. Observação Final

A documentação do Tlint deve evoluir junto com o desenvolvimento do projeto.

Novas decisões técnicas, mudanças de regra de negócio, ajustes de telas e alterações na arquitetura devem ser registradas neste documento para manter o projeto organizado.
