<h1>Projeto de treinamento Spring boot com java 17</h1>

<hr>
<h3>🚀 Arquitetura e Tecnologias</h3>
<h5> O projeto é uma API REST desenvolvida com o ecossistema Spring Boot, seguindo as versões: </h5>
<ul>
	<li>Spring Boot: 4.0.6</li>
	<li>Java: 17</li>
	<li>Maven: 3.9.9</li>
	<li>Banco de Dados: PostgreSQL 18 (conforme configurado no application.properties)</li>
	<li>Lombok: Utilizado para reduzir código boilerplate (Getters/Setters)</li>
	<li>JPA/Hibernate: Para persistência de dados</li>
</ul>

<hr>
<h3>📂 Estrutura do Projeto</h3>
<h5> A aplicação segue o padrão de camadas (MVC), organizada da seguinte forma: </h5>
<ul>
	<li><b> Model (Entidades) </b>: Representam as tabelas no banco de dados. Ex: Cliente e Produto</li>
	<li><b> Controller </b>: Responsáveis por expor os endpoints da API. Ex: ClienteController e ProdutoController</li>
	<li><b> Service </b>: Camada de regras de negócio. Ex: ClienteService e ProdutoService</li>
	<li><b> Repository </b>: Interface de comunicação com o banco de dados (Spring Data JPA). Ex: ClienteRepository e ProdutoRepository (Ambos herdam de JpaRepository)</li>
</ul>
<hr>

<h3>⚙️ Configurações Adicionais</h3>
<ul>
	<li><b>Context Path</b>: A API responde sob o prefixo /api/v1/demo.</li>
	<li><b>Porta padrão</b>: 8080 (ou a configurada no ambiente).</li>
	<li><b>Banco de Dados</b>: Configurado para rodar localmente na porta 5432, banco postgres, com a estratégia update do Hibernate para as tabelas.</li>
</ul>
Obs: Ao executar o projeto lembre-se de criar o banco de dados local e instanciar a url correta no arquivo "application.properties"

