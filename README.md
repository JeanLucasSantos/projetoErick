# projetoerick — Controle de Estoque

Sistema web simples para cadastrar, listar, editar, excluir e pesquisar produtos pelo nome. Cada produto tem ID, nome, quantidade em estoque e preço unitário.

## Requisitos

- JDK 17 (LTS).
- Apache Maven 3.6.3 ou superior.
- Internet no primeiro uso, para o Maven baixar as dependências.
- Navegador web.

## Como executar

1. Extraia o ZIP em uma pasta nova. Se veio do GitHub, baixe ou clone o repositório.
2. Abra o PowerShell ou terminal na pasta `projetoErick`, onde está o `pom.xml`.
3. Confira a instalação:

   ```sh
   java -version
   mvn -version
   ```

4. Inicie a aplicação:

   ```sh
   mvn spring-boot:run
   ```

5. Quando a aplicação terminar de iniciar, abra http://localhost:8080 no navegador.
6. Para parar a aplicação, pressione Ctrl+C no terminal.

Também é possível abrir o `pom.xml` em uma IDE com suporte ao Maven e executar a classe `EstoqueApplication`.

## Configuração do banco de dados

O sistema usa H2, um banco relacional em arquivo. Não é necessário instalar MySQL ou criar a tabela manualmente. A dependência do H2 está no `pom.xml`.

O arquivo `src/main/resources/application.properties` já está configurado:

```properties
spring.datasource.url=jdbc:h2:file:./data/estoque
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```

Na primeira execução, o Hibernate cria a tabela `produto` e o H2 grava o arquivo `data/estoque.mv.db`. O usuário local é `sa` e a senha é vazia. Em uma instalação sem a pasta `data`, a aplicação começa sem produtos. Os dados permanecem após fechar o sistema. Execute sempre na mesma pasta para acessar o mesmo banco; Para manter seus registros desta versão, preserve a pasta `data` com a aplicação desligada.

Para começar com um banco vazio, pare a aplicação e remova a pasta `data` (isso apaga os registros). A aplicação escuta apenas no computador local, na porta 8080, e não foi preparada para uso público na internet.

## Como usar

- **Cadastrar:** clique em Novo produto, preencha os campos e salve.
- **Listar:** os produtos aparecem na tela inicial.
- **Pesquisar:** digite parte do nome e clique em Buscar. Limpar mostra todos novamente.
- **Editar:** clique em Editar no produto, altere os dados e salve.
- **Excluir:** clique em Excluir e confirme.

O preço informado é por unidade. O sistema não permite nome vazio, preço negativo ou quantidade negativa. A quantidade pode ser zero.

## Teste manual

| Ação | Resultado esperado |
| --- | --- |
| Cadastrar Mouse (10 unidades, R$ 49,90) e Teclado (5, R$ 89,90) | Dois produtos na lista |
| Buscar `MOU` | Apenas Mouse |
| Buscar `xyz` | Nenhum produto encontrado |
| Limpar a busca | Dois produtos novamente |
| Editar Mouse para 12 unidades | Quantidade atualizada sem duplicação |
| Excluir Teclado e confirmar | Teclado removido |
| Parar e iniciar novamente | Mouse continua com 12 unidades |
| Tentar salvar campo vazio ou preço negativo | Cadastro bloqueado |
| Excluir o último produto e reiniciar | Lista permanece vazia |

## Estrutura do projeto

- `src/main/java/com/estoque/`: classe principal, Produto, ProdutoRepository e ProdutoController.
- `src/main/resources/templates/`: páginas HTML da lista e do formulário.
- `src/main/resources/static/style.css`: aparência das páginas.
- `src/main/resources/application.properties`: banco de dados e servidor local.
- `pom.xml`: bibliotecas e configuração Maven.
- `.gitignore`: evita enviar arquivos gerados e o banco local ao GitHub.

## Tecnologias

Java, Spring Boot, Spring Data JPA (com Hibernate), Thymeleaf, HTML, CSS, H2 e Maven. O JavaScript é usado apenas para confirmar a exclusão.

## Problemas comuns

- `mvn` não reconhecido: instale o Maven e configure o PATH; abra um novo terminal.
- `java` não reconhecido: instale o JDK e configure o PATH (e JAVA_HOME se necessário).
- Porta 8080 ocupada: encerre a outra aplicação ou altere `server.port` em `application.properties` e use a nova porta no navegador.
- Erro ao abrir o banco: verifique se outra instância está em execução e pare-a.
- Se o Maven não baixar as bibliotecas, confira a conexão com a internet.
