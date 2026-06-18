# GestaoPessoasBD

API REST em Spring Boot para cadastro, consulta, atualizacao e remocao de pessoas com persistencia em MySQL.

## Banco de dados

No MySQL Workbench, execute o arquivo `banco.sql` ou rode:

```sql
CREATE DATABASE IF NOT EXISTS BD_REST
DEFAULT CHARACTER SET utf8mb4
DEFAULT COLLATE utf8mb4_unicode_ci;

USE BD_REST;
```

A tabela `tb_pessoa` sera criada automaticamente pelo Hibernate por causa da configuracao:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Se quiser criar e popular a tabela manualmente, o arquivo `banco.sql` tambem traz o `CREATE TABLE` e dois registros iniciais.

## Configuracao

Confira `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/BD_REST?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=admin123
```

Altere `spring.datasource.password` se sua senha do MySQL for diferente.

## Endpoints

- `GET /pessoas`: lista pessoas
- `GET /pessoas/{id}`: busca pessoa por ID
- `POST /pessoas`: cria pessoa
- `PUT /pessoas`: atualiza pessoa
- `DELETE /pessoas/{id}`: remove pessoa e retorna `204 No Content`

JSON para criar:

```json
{
  "nome": "Marcos",
  "sobrenome": "Reis",
  "endereco": "Rua Central, 123",
  "genero": "Masculino"
}
```

JSON para atualizar:

```json
{
  "id": 1,
  "nome": "Ana",
  "sobrenome": "Silva Atualizada",
  "endereco": "Rua A, 101",
  "genero": "Feminino"
}
```
