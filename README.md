<html lang="pt-BR">
<body>
  <h1>Tech Challenge - Sistema de Autoatendimento Fast Food</h1>

<h2>📌 Sobre o Projeto</h2>
  <p>
    Este projeto foi desenvolvido como parte do <strong>Tech Challenge - Fase 1</strong>, integrando os conhecimentos adquiridos nas disciplinas do curso. 
    O objetivo é criar um sistema de autoatendimento para uma lanchonete em expansão, solucionando problemas relacionados ao controle de pedidos e atendimento ao cliente.
  </p>

<h2>🎯 Objetivo</h2>
  <p>
    Desenvolver um sistema backend monolítico que permita aos clientes realizarem pedidos personalizados, com controle de fluxo do pedido até a entrega, além de oferecer funcionalidades administrativas para gestão de produtos, categorias, clientes e acompanhamento dos pedidos.
  </p>

<h2>🧱 Arquitetura</h2>
  <p>
    O backend foi desenvolvido com <strong>arquitetura hexagonal</strong>, promovendo separação de responsabilidades, testabilidade e flexibilidade na evolução do sistema.
  </p>

<h2>🧪 APIs Disponíveis</h2>
  <ul>
    <li>Cadastro e identificação de cliente</li>
    <li>CRUD de produtos</li>
    <li>Buscar produtos por categoria</li>
    <li>Manipulação de imagens do produto</li>
    <li>Fake checkout (envio do pedido para fila)</li>
    <li>Listagem de pedidos</li>
  </ul>

<h2>🔧 Tecnologias Utilizadas</h2>
  <ul>
    <li>Linguagem: Java </li>
    <li>Banco de Dados: MySQL</li>
    <li>Docker e Docker Compose</li>
    <li>Swagger para documentação das APIs</li>
    <li>Cloud: AWS</li>
  </ul>

<h2>📦 Como Rodar o Projeto</h2>

<ul>
    <li>Clone o repositório:</li>
    <pre><code>git clone https://github.com/CarlosH-Gomes/tc-fast-food</code></pre>

  </ul>

  <ul>
    <li>Acesse o diretório:</li>
    <pre><code>cd tc-fast-food</code></pre>
  </ul>

  <ul>
    <li>Inicie o projeto com Docker Compose:</li>
    <pre><code>docker-compose up --build</code></pre>
  </ul>

  <ul>
    <li>Acesse o Swagger para testar as APIs:</li>
    <pre><code>http://localhost:8080/swagger-ui/index.html</code></pre>
  </ul>

<h2>📹 Demonstração</h2>
  <p>Link do vídeo com a explicação e execução da aplicação: <a href="https://drive.google.com/file/d/14MGdyuceD1EqvZo8yFIfxdkXI5YsQf8v/view" target="_blank">Clique aqui para assistir</a></p>

<h2>📁 Documentação</h2>
  <p>
    A documentação DDD com Event Storming está disponível no seguinte link: 
    <a href="https://miro.com/welcomeonboard/NklpaUxYQVNzd3l1VjR4Q1c0anVzbGxHZ1RnSGJSNWxXclBETnVTTVB3N0xlRFdoc0Y0VTU1NDhSSVNIek0zY0hxWDk0V3MvWTM1dDl2WkJUbDRrbTdmRFk1YVVuV2dZcWw5TEVZaXY5M3h6S0JyMzdFSnduNnNlMU9mY3BEcjZBS2NFMDFkcUNFSnM0d3FEN050ekl3PT0hdjE=?share_link_id=725964347171" target="_blank">Miro</a>.
  </p>

<h2>👥 Autores</h2>
  <ul>
    <li>Carlos Henrique Gomes dos Santos  - Carlos Gomes - RM361362  (Discord)</li>
    <li>Camila Yumi Mandai - Camila Mandai - RM362670  (Discord)</li>
    <li>Luiz Fernando de Melo Gonçalves - lf.melo - RM361777  (Discord)</li>
    <li>José Alves de Oliveira Junior  - José Alves Junior - RM361750 (Discord)</li>
  </ul>

</body>
</html>
