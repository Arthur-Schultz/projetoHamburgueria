# Hamburgueria Patterns

Projeto desenvolvido em Java para demonstrar a aplicação de padrões de projeto em um sistema de hamburgueria.

## Objetivo

O projeto implementa 23 padrões de projeto, cada um separado em seu próprio pacote, com testes unitários correspondentes. Além disso, o pacote `hamburgueria.sistema` integra alguns dos principais padrões em um fluxo real de funcionamento de uma hamburgueria.

## Padrões implementados

- Singleton
- Abstract Factory
- Factory Method
- Builder
- Prototype
- Adapter
- Bridge
- Composite
- Decorator
- Facade
- Flyweight
- Proxy
- Chain of Responsibility
- Command
- Interpreter
- Iterator
- Mediator
- Memento
- Observer
- State
- Strategy
- Template Method
- Visitor

## Estrutura do projeto

```text
src/hamburgueria
├── abstractfactory
├── adapter
├── bridge
├── builder
├── chain
├── command
├── composite
├── decorator
├── facade
├── factorymethod
├── flyweight
├── interpreter
├── iterator
├── mediator
├── memento
├── model
├── observer
├── prototype
├── proxy
├── singleton
├── sistema
├── state
├── strategy
├── templatemethod
├── tests
└── visitor
```

## Pacote sistema

O pacote `hamburgueria.sistema` foi criado para demonstrar uma integração real entre alguns padrões dentro do fluxo da hamburgueria.

Nesse fluxo, o sistema utiliza:

- Singleton
- Builder
- Factory Method
- Abstract Factory
- Decorator
- Strategy
- Observer
- Facade
- Command
- State

### Fluxo principal

```text
Sistema da hamburgueria
→ criação do pedido
→ escolha do hambúrguer
→ montagem do combo
→ adição de extras
→ aplicação de desconto
→ atualização de status
→ notificação do cliente
→ controle de abertura/fechamento da loja
```

## Testes

O projeto possui testes unitários para os padrões implementados utilizando JUnit 5.

Todos os testes foram criados de forma simples, seguindo a proposta da disciplina, com foco na validação direta do comportamento esperado de cada padrão.

### Resultado

```text
55 testes executados com sucesso
Todos os testes aprovados
```

## Organização

Cada padrão foi implementado em um pacote específico, permitindo seu estudo e utilização de forma independente.

Os testes foram organizados dentro do pacote `hamburgueria.tests`, mantendo a mesma separação utilizada pelos padrões implementados.

Além da implementação individual dos padrões, foi criado o pacote `hamburgueria.sistema`, responsável por demonstrar uma aplicação prática dos padrões em um cenário real de funcionamento da hamburgueria.

## Tecnologias Utilizadas

- Java
- JUnit 5
- IntelliJ IDEA
- PlantUML
