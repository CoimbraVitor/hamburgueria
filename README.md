# Tonin Burguer

Projeto Java para a disciplina de Arquitetura e Projeto de Software. O sistema simula uma hamburgueria chamada Tonin Burguer usando testes automatizados, sem classe `main`.

## Objetivo

O projeto foi pensado para ser apresentado pelo diagrama UML e pelos casos de teste. A estrutura do código segue áreas reais de uma hamburgueria, e os padrões aparecem como consequência das necessidades do sistema.

A versão atual usa a maior parte dos padrões que fizeram sentido no domínio. Alguns padrões foram deixados de fora para evitar cenários artificiais e reduzir o tamanho do diagrama.

## Como executar

```bash
mvn test
```

## Organização

- `cardapio`: produtos, combos, ingredientes, montagem e adicionais.
- `loja`: cardápio central da Tonin Burguer.
- `pedido`: pedido, edição, estados e rascunhos.
- `atendimento`: fechamento do pedido e notificações.
- `pagamento`: integração com maquininha antiga.
- `promocao`: regras de desconto.
- `cozinha`: preparo do lanche.
- `entrega`: retirada ou entrega no bairro.

O diagrama UML está em `docs/diagrama-classes.puml`.

## Casos de teste

- `CardapioDaHamburgueriaTest`: cadastra combos da Tonin Burguer e monta um burger personalizado com adicionais.
- `FluxoDePedidoTest`: Vitor faz um pedido com cupom e pagamento; Marco Antonio remove um item antes de fechar.
- `OperacaoDaHamburgueriaTest`: cozinha atualiza o status, segue preparo padrão, calcula entrega e restaura rascunho do pedido.

## Padrões criacionais

### Abstract Factory

Utilizado em `ComboFactory`, `ClassicComboFactory` e `GourmetComboFactory`.

Justificativa: a hamburgueria vende famílias de produtos que precisam combinar entre si: burger, acompanhamento e bebida. A fábrica abstrata cria combos completos sem espalhar a montagem pelo código de pedido ou pelos testes.

### Builder

Utilizado em `BurgerBuilder`.

Justificativa: burgers podem ter nome, preço base e ingredientes variáveis. O Builder deixa a montagem de um burger personalizado legível e evita construtores grandes.

### Factory Method

Não utilizado na versão final.

Justificativa: o Abstract Factory já supriu a necessidade de criação de hambúrgueres, bebidas, acompanhamentos e combos. Manter Factory Method junto deixava o cardápio com duas formas de criação para o mesmo problema.

### Prototype

Não utilizado na versão final.

Justificativa: repetir uma receita favorita por cópia até fazia sentido, mas esse fluxo não era central para explicar a hamburgueria. O padrão aumentava o diagrama sem melhorar os testes principais.

### Singleton

Utilizado em `ToninBurguer`.

Justificativa: a loja representa uma única hamburgueria com um cardápio central. O Singleton garante uma instância única desse cardápio nos testes.

## Padrões estruturais

### Adapter

Utilizado em `LegacyCardPaymentProcessor`.

Justificativa: o sistema usa a interface `PaymentProcessor`, mas a maquininha antiga trabalha com cobrança em centavos. O Adapter permite usar a maquininha legada sem alterar o fluxo de fechamento do pedido.

### Bridge

Não utilizado na versão final.

Justificativa: a ideia de imprimir comanda em canais diferentes era válida, mas criou classes extras para uma parte pequena do sistema. Para uma apresentação mais simples, o fluxo de impressão foi removido.

### Composite

Utilizado em `Combo`.

Justificativa: combo, burger, bebida e acompanhamento podem ser tratados como `MenuItem`. Assim, um pedido pode receber um combo inteiro como se fosse um item único.

### Decorator

Utilizado em `ExtraCheese` e `CrispyBacon`.

Justificativa: adicionais modificam nome e preço do burger sem alterar a receita original. Isso representa bem extras comuns em hamburguerias.

### Facade

Utilizado em `CheckoutFacade`.

Justificativa: fechar um pedido envolve calcular desconto, cobrar pagamento e gerar recibo. A fachada concentra esse processo para o atendimento usar uma operação simples.

### Flyweight

Não utilizado na versão final.

Justificativa: compartilhar instâncias de ingredientes iguais seria uma otimização prematura para este projeto. Como o volume de dados é pequeno, o padrão deixava o cardápio mais complexo sem ganho relevante.

### Proxy

Não utilizado na versão final.

Justificativa: um cache de cardápio foi testado inicialmente, mas o sistema não possui acesso externo ou operação lenta que justificasse um Proxy. A versão simplificada mantém o cardápio em memória.

## Padrões comportamentais

### Chain of Responsibility

Utilizado em `StudentDiscount`, `CouponDiscount` e `LoyaltyDiscount`.

Justificativa: descontos podem ser aplicados em sequência. Cada regra decide se altera o valor e repassa para a próxima, o que combina com cupom, desconto de estudante e fidelidade.

### Command

Utilizado em `AddItemCommand`, `RemoveItemCommand` e `OrderEditor`.

Justificativa: antes de fechar o pedido, o cliente pode adicionar ou remover itens. Command permite executar e desfazer ações de edição.

### Interpreter

Não utilizado na versão final.

Justificativa: regras promocionais mais complexas poderiam usar Interpreter, mas as regras atuais são descontos diretos. Usar Interpreter aqui deixava a promoção mais abstrata do que necessário.

### Iterator

Utilizado em `Burger`, `Combo`, `Order`, `ToninBurguer`, `CustomerNotifier` e `KitchenScreen`.

Justificativa: essas classes possuem listas internas, como ingredientes, itens de combo, itens do pedido, cardápio e eventos. Implementar `Iterable` permite percorrer esses dados com `for-each` sem expor a estrutura interna como foco principal do código.

### Mediator

Não utilizado na versão final.

Justificativa: a coordenação entre chapa, fritadeira e bebidas foi removida porque aumentava muito o diagrama. Para o escopo atual, o State do pedido já mostra bem a passagem pela cozinha.

### Memento

Utilizado em `OrderSnapshot` e `OrderDraftHistory`.

Justificativa: o atendimento pode salvar um rascunho do pedido e restaurar caso o cliente mude de ideia antes de fechar.

### Observer

Utilizado em `CustomerNotifier` e `KitchenScreen`.

Justificativa: cliente e cozinha precisam ser avisados quando o pedido recebe itens ou muda de estado. Observer evita acoplar o pedido diretamente às telas e notificações.

### State

Utilizado em `CreatedState`, `PreparingState`, `ReadyState` e `DeliveredState`.

Justificativa: o pedido muda de comportamento conforme o status. Um pedido criado pode ir para preparo, mas não pode ser entregue diretamente.

### Strategy

Utilizado em `PickupMode`, `NeighborhoodDeliveryMode` e `DeliveryCalculator`.

Justificativa: Strategy é útil quando existe uma escolha de algoritmo. No projeto, a escolha ficou na forma de recebimento do pedido: retirada sem taxa ou entrega no bairro com cálculo próprio. Também faria sentido usar Strategy para forma de pagamento em uma evolução futura.

### Template Method

Utilizado em `MealPreparation` e `ClassicMealPreparation`.

Justificativa: a cozinha segue uma ordem geral de preparo: aquecer chapa, montar burger, preparar acompanhamento e embalar. O Template Method fixa essa ordem e permite especializar as etapas.

### Visitor

Não utilizado na versão final.

Justificativa: o recibo poderia percorrer os itens do cardápio com Visitor, mas isso aumentava a hierarquia para um resultado simples. O cálculo de preço já está bem resolvido em `MenuItem`.

## Resumo

A versão final usa 15 padrões: Abstract Factory, Builder, Singleton, Adapter, Composite, Decorator, Facade, Chain of Responsibility, Command, Iterator, Memento, Observer, State, Strategy e Template Method.

Os padrões não utilizados foram documentados porque, nesta modelagem, eles deixariam o projeto maior ou duplicariam soluções já atendidas por outro padrão.
