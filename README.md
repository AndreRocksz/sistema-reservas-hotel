# Sistema de Controle de Reservas de Hotel

Sistema de gerenciamento de reservas hoteleiras desenvolvido em Java,
com interface interativa via console.

O projeto foi desenvolvido durante o curso de Java Back-end da EBAC,
com o objetivo de consolidar conhecimentos de programação orientada
a objetos, estruturas de dados, algoritmos, validação de entradas
e organização de código.

## Funcionalidades

- Cadastro de novas reservas.
- Confirmação ou cancelamento antes do armazenamento.
- Listagem de todas as reservas cadastradas.
- Busca por nome completo ou parcial do hóspede.
- Busca sem distinção entre maiúsculas e minúsculas.
- Ordenação decrescente por número de dias de estadia.
- Cálculo automático do valor total da hospedagem.
- Controle da capacidade máxima de reservas.
- Validação de entradas e regras de negócio.
- Menu interativo via console.

## Regras de negócio

- O sistema comporta até 10 reservas.
- O nome do hóspede não pode estar vazio.
- Os quartos disponíveis são Standard, Luxo e Presidencial.
- A estadia deve possuir pelo menos um dia.
- O valor da diária deve ser maior que zero.
- Somente reservas confirmadas são armazenadas.
- O valor total é calculado multiplicando a quantidade
  de dias pelo valor da diária.

## Tecnologias utilizadas

- Java
- JDK 25
- IntelliJ IDEA
- Git
- GitHub

## Conceitos aplicados

- Programação orientada a objetos (POO).
- Classes, objetos, atributos e métodos.
- Encapsulamento.
- Construtores, getters e setters.
- Palavra-chave `this`.
- Sobrescrita do método `toString()`.
- Vetores de objetos.
- Estruturas condicionais.
- Laços de repetição.
- Estrutura switch-case.
- Algoritmo de ordenação Bubble Sort.
- Busca parcial em Strings.
- Validação de dados e lançamento de exceções.
- Separação de responsabilidades.
- Organização de classes em pacotes.

## Estrutura do projeto

```text
sistema-reservas-hotel/
├── src/
│   ├── application/
│   │   └── SistemaHotel.java
│   ├── model/
│   │   └── Reserva.java
│   └── service/
│       └── GerenciadorReservas.java
├── .gitignore
└── README.md
```

### Reserva

Classe de domínio responsável por representar uma reserva,
encapsular seus atributos, validar seus dados e calcular
o valor total da hospedagem.

### GerenciadorReservas

Classe responsável pelo armazenamento e gerenciamento
das reservas, incluindo cadastro, listagem, busca e ordenação.

### SistemaHotel

Classe responsável pela execução do programa, interação
com o usuário, apresentação do menu e leitura de dados.

## Como executar o projeto

### Pré-requisitos

- Java Development Kit (JDK) instalado.
- Git instalado, caso deseje clonar o repositório.
- IntelliJ IDEA ou outro ambiente compatível com Java.

O projeto utiliza apenas recursos da biblioteca padrão do Java,
sem dependências externas.

### Executando pelo IntelliJ IDEA

1. Clone ou baixe o repositório.
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Configure o JDK nas configurações do projeto.
4. Marque a pasta `src` como Sources Root, caso necessário.
5. Abra a classe `SistemaHotel.java`.
6. Execute o método `main`.
7. Interaja com o sistema pelo console.

### Executando pelo terminal

Na raiz do projeto, compile os arquivos:

```bash
javac -encoding UTF-8 -d out src/model/Reserva.java src/service/GerenciadorReservas.java src/application/SistemaHotel.java
```

Execute a aplicação:

```bash
java -cp out application.SistemaHotel
```

## Menu principal

```text
1 - Nova reserva
2 - Listar reservas
3 - Buscar reserva por nome do hóspede
4 - Ordenar reservas por número de dias
5 - Sair
```

## Exemplo de reserva

```text
Hóspede: Carlos Almeida
Tipo de quarto: Luxo
Dias de estadia: 5
Valor da diária: R$ 300,00
Valor total: R$ 1500,00
```

## Armazenamento dos dados

Nesta versão, as reservas são armazenadas em um vetor
fixo de objetos com capacidade para 10 registros.

Os dados permanecem disponíveis durante a execução do
programa e não são persistidos após seu encerramento.

## Possíveis melhorias futuras

- Persistência de dados em banco de dados.
- Desenvolvimento de uma API REST com Spring Boot.
- Utilização de coleções dinâmicas.
- Cadastro e gerenciamento de quartos individuais.
- Controle de disponibilidade por período.
- Cadastro de datas de check-in e check-out.
- Edição e cancelamento de reservas cadastradas.
- Autenticação e autorização de usuários.
- Utilização de BigDecimal para valores monetários.
- Implementação de testes automatizados com JUnit.
- Desenvolvimento de uma interface web.

## Autor

André Franco da Rocha

Projeto desenvolvido como parte do curso de Java Back-end da EBAC.