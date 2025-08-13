# Desafio API de Empréstimos da Backend Brasil

Projeto de API RESTful desenvolvido como desafio backend, aplicando conceitos de **Clean Architecture**.

Link do desafio : [Clique aqui](https://github.com/backend-br/desafios/blob/master/loans/PROBLEM.md)

## Descrição

A API recebe informações do cliente e retorna os tipos de empréstimos que podem ser liberados para ele:

- Empréstimo Pessoal
- Empréstimo Consignado
- Empréstimo com Garantia

## Tecnologias

- Java 17
- Spring Boot
- Maven
- DTOs e Mapper para entrada e saída de dados

## Endpoints

### `POST /customer-loans`

Recebe os dados do cliente e retorna os empréstimos disponíveis.

**Request Body Exemplo:**

```json
{
  "idade": 21,
  "cpf": "00000000000",
  "nome": "João Pedro",
  "renda": 3500,
  "localizacao": "SP"
}
```

**Response Body Exemplo:**
```json
{
	"cliente": "João Pedro",
	"emprestimos": [
		{
			"tipo": "GARANTIA",
			"taxa": 3
		},
		{
			"tipo": "PESSOAL",
			"taxa": 4
		}
	]
}
```

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## Agradecimentos

- Gustavo Freze, pelo desafio inspirador de backend.
- Comunidade Spring Boot e materiais de Clean Architecture que ajudaram na implementação.
