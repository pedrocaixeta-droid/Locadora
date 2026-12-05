<style>
  
    :root {
        --preto: #0d0d0d;
        --preto-claro: #1a1a1a;
        --painel: #1e1e1e;
        --borda: #2c2c2c;
        --vermelho: #e50914;
        --vermelho-escuro: #a3070f;
        --dourado: #f5c518;
        --texto: #f2f2f2;
        --texto-suave: #b3b3b3;
    }

    * {
        box-sizing: border-box;
    }

    body {
        margin: 0;
        padding: 0;
        font-family: Arial, Helvetica, sans-serif;
        color: var(--texto);
        background-color: var(--preto);
        background-image:
            radial-gradient(circle at 20% 20%, rgba(229, 9, 20, 0.08), transparent 40%),
            radial-gradient(circle at 80% 0%, rgba(245, 197, 24, 0.06), transparent 35%);
        background-attachment: fixed;
    }

  
    nav {
        background: linear-gradient(180deg, var(--preto-claro) 0%, #101010 100%);
        border-bottom: 4px solid var(--vermelho);
        box-shadow: 0 4px 15px rgba(0, 0, 0, 0.6);
    }

    nav ul {
        list-style-type: none;
        display: flex;
        flex-wrap: wrap;
        align-items: center;
        padding: 14px 28px;
        margin: 0;
    }

    nav ul::before {
        content: "\1F3AC LOCARFILMES";
        font-size: 20px;
        font-weight: bold;
        letter-spacing: 2px;
        color: var(--dourado);
        margin-right: 35px;
    }

    nav ul li {
        display: inline-block;
        margin-right: 22px;
    }

    nav ul li a {
        color: var(--texto);
        text-decoration: none;
        font-weight: bold;
        font-size: 13px;
        letter-spacing: 0.5px;
        text-transform: uppercase;
        padding: 8px 4px;
        border-bottom: 2px solid transparent;
        transition: color 0.25s ease, border-color 0.25s ease;
    }

    nav ul li a:hover {
        color: var(--vermelho);
        border-color: var(--vermelho);
    }

  
    h1 {
        font-size: 34px;
        letter-spacing: 2px;
        text-align: center;
        text-transform: uppercase;
        color: var(--texto);
        margin: 35px auto 10px;
    }

    h2 {
        text-align: center;
        font-size: 15px;
        font-weight: normal;
        color: var(--dourado);
        background-color: rgba(245, 197, 24, 0.08);
        display: table;
        margin: 10px auto 25px;
        padding: 6px 18px;
        border-radius: 20px;
        border: 1px solid rgba(245, 197, 24, 0.3);
    }

   
    form {
        background-color: var(--painel);
        max-width: 620px;
        margin: 20px auto;
        padding: 28px 32px;
        border-radius: 12px;
        border: 1px solid var(--borda);
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.55);
    }

    form p {
        display: flex;
        align-items: center;
        margin: 14px 0;
    }

    label {
        width: 160px;
        min-width: 160px;
        color: var(--dourado);
        font-weight: bold;
        font-size: 14px;
    }

    input[type="text"],
    input[type="number"],
    input[type="date"],
    select {
        flex: 1;
        background-color: #262626;
        border: 1px solid var(--borda);
        border-radius: 6px;
        color: var(--texto);
        padding: 10px 12px;
        font-size: 14px;
        font-family: inherit;
        transition: border-color 0.2s ease, box-shadow 0.2s ease;
    }

    input[type="text"]:focus,
    input[type="number"]:focus,
    input[type="date"]:focus,
    select:focus {
        outline: none;
        border-color: var(--vermelho);
        box-shadow: 0 0 0 3px rgba(229, 9, 20, 0.2);
    }

    select {
        cursor: pointer;
    }

   
    input[type="submit"],
    button {
        background: linear-gradient(180deg, var(--vermelho) 0%, var(--vermelho-escuro) 100%);
        color: #ffffff;
        border: none;
        border-radius: 6px;
        padding: 11px 22px;
        font-weight: bold;
        font-size: 13px;
        letter-spacing: 0.5px;
        text-transform: uppercase;
        cursor: pointer;
        box-shadow: 0 4px 10px rgba(229, 9, 20, 0.35);
        transition: transform 0.15s ease, box-shadow 0.15s ease;
    }

    input[type="submit"]:hover,
    button:hover {
        transform: translateY(-2px);
        box-shadow: 0 6px 16px rgba(229, 9, 20, 0.5);
    }

    input[type="submit"]:active,
    button:active {
        transform: translateY(0);
    }

   
    table {
        width: 92%;
        margin: 30px auto 50px;
        border-collapse: collapse;
        background-color: var(--painel);
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 8px 24px rgba(0, 0, 0, 0.55);
    }

    th {
        background: linear-gradient(180deg, var(--vermelho) 0%, var(--vermelho-escuro) 100%);
        color: #ffffff;
        text-transform: uppercase;
        font-size: 12px;
        letter-spacing: 0.5px;
        padding: 14px 10px;
        border: none;
    }

    td {
        padding: 12px 10px;
        text-align: center;
        color: var(--texto-suave);
        font-size: 14px;
        border-bottom: 1px solid var(--borda);
    }

    tr:last-child td {
        border-bottom: none;
    }

    tr:nth-child(even) td {
        background-color: #232323;
    }

    tr:hover td {
        background-color: rgba(229, 9, 20, 0.08);
        color: var(--texto);
    }

    table button {
        padding: 6px 14px;
        font-size: 11px;
        box-shadow: none;
    }

   
    ::-webkit-scrollbar {
        width: 10px;
    }

    ::-webkit-scrollbar-track {
        background: var(--preto);
    }

    ::-webkit-scrollbar-thumb {
        background: var(--vermelho-escuro);
        border-radius: 5px;
    }

   
    @media (max-width: 700px) {
        label {
            width: 120px;
            min-width: 120px;
            font-size: 12px;
        }

        h1 {
            font-size: 26px;
        }

        table {
            width: 98%;
            font-size: 12px;
        }
    }
</style>
<nav>
    <ul>
        <li><a href="${pageContext.request.contextPath}/index.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CatalogoControlador?opcao=cancelar">CATÁLOGO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClassificacaoControlador?opcao=cancelar">CLASSIFICAÇÃO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FormaPagamentoControlador?opcao=cancelar">FORMA DE PAGAMENTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONÁRIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/GeneroFilmeControlador?opcao=cancelar">GÊNERO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/MultaControlador?opcao=cancelar">MULTA</a></li>
	<li><a href="${pageContext.request.contextPath}${URL_BASE}/FilmeControlador?opcao=cancelar">FILME</a></li>
	 <li><a href="${pageContext.request.contextPath}${URL_BASE}/LocacaoControlador?opcao=cancelar">LOCAÇÃO</a></li>
    </ul>
</nav>
