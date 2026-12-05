# Deploy do LocarFilmes — Railway + Render + Brevo

## Arquitetura
- GitHub: repositório do código.
- Render: executa a imagem Docker (Java 17 + Tomcat 10.1) e publica o WAR como ROOT.
- Railway: hospeda o MySQL; a aplicação usa o endereço TCP público do Railway.
- Brevo: envia recuperação de senha pela API HTTPS.

## 1. Banco no Railway
1. Crie um projeto no Railway e adicione o serviço MySQL.
2. Abra o serviço MySQL e localize as informações de conexão pública / TCP Proxy.
3. Copie host, porta, usuário e senha do endpoint público. Não use `localhost` nem a porta interna do container no Render.
4. Crie/seleciona o banco `railway` (ou outro nome e use o mesmo na URL JDBC).
5. Selecione o schema `railway` no HeidiSQL e importe `sql/railway_schema.sql`. O arquivo não cria nem remove o banco de dados; ele recria as tabelas e inclui os dados iniciais do projeto. **Atenção:** ele contém `DROP TABLE` e apagará tabelas homônimas existentes. Faça backup antes de executar. Revise também os registros de exemplo antes de publicar.
6. Se importar para o banco `railway`, a tabela `token_recuperacao` possui FK para `usuario`; importe o dump completo, que cria as tabelas relacionadas.

## 2. Deploy no Render
1. Envie esta pasta para um repositório GitHub.
2. No Render, crie um **New Web Service** conectado ao repositório.
3. Escolha **Docker** como Runtime. O Render detectará o `Dockerfile`.
4. Configure as variáveis de ambiente abaixo em Environment. Não coloque credenciais no código nem no GitHub.

Obrigatórias:
- `DB_URL` = `jdbc:mysql://HOST_PUBLICO:PORTA_PUBLICA/railway?serverTimezone=UTC`
- `DB_USER` = usuário MySQL fornecido pelo Railway
- `DB_PASSWORD` = senha MySQL fornecida pelo Railway
- `APP_BASE_URL` = URL pública do serviço Render, por exemplo `https://seu-servico.onrender.com` (sem barra final)
- `BREVO_API_KEY` = chave de API transacional do Brevo
- `MAIL_FROM` = endereço de remetente verificado no Brevo

A aplicação lê a variável `PORT` automaticamente pelo `start.sh`; não defina uma porta fixa no Render. O Dockerfile compila com Java 17 e inicia Tomcat 10.1.

## 3. Brevo
1. Entre no Brevo e conclua a ativação/validação do envio transacional da conta.
2. Em Senders & IP / Senders, cadastre e valide o endereço que será usado como remetente.
3. Em SMTP & API / API Keys, crie uma API key com permissão para envio transacional de e-mails (Transactional Email / `smtp` conforme a tela atual do Brevo).
4. Copie a chave uma única vez e salve-a somente como `BREVO_API_KEY` no Render.
5. Configure `MAIL_FROM` exatamente com o remetente verificado. Não use um endereço que não foi validado na conta.
6. Faça novo deploy/restart após salvar as variáveis e teste a recuperação de senha.

Se receber HTTP 403 com `api key is not authorized for resource "transactional.email"`, a chave usada não tem autorização para envio transacional ou a conta ainda não está habilitada para esse recurso. Gere/ative uma chave com a permissão correta e confirme a ativação de Transactional Email. Não resolva isso colando a chave no código.

## 4. Desenvolvimento local
Sem variáveis de ambiente, o projeto usa (para desenvolvimento local, crie também um schema chamado `railway` ou defina `DB_URL` para seu schema local):
- `DB_URL`: `jdbc:mysql://localhost:3306/railway?useSSL=false&serverTimezone=UTC`
- `DB_USER`: `root`
- `DB_PASSWORD`: `1234`

Para testar e-mail localmente, configure `BREVO_API_KEY` e `MAIL_FROM`. Se `BREVO_API_KEY` não estiver definida, o código tenta SMTP quando `MAIL_USER` e `MAIL_PASS` estiverem definidos.

## 5. Observações
- A aplicação é WAR tradicional, não Spring Boot. Não use `java -jar`; o container Tomcat publica `LocarFilmes.war` como `ROOT.war`.
- O arquivo `WEB-INF/glassfish-web.xml` é específico do GlassFish e não é usado pelo Tomcat; pode permanecer no projeto, mas não participa do deploy Docker.
- O build no Dockerfile usa `-DskipTests`, como o projeto de referência. Execute testes localmente antes de publicar.
- Faça backup do banco antes de importar novamente qualquer dump SQL.
