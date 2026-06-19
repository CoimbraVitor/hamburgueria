# Tonin Burguer

Tonin Burguer é um projeto Java acadêmico que demonstra os 23 padrões GoF em um sistema temático de hamburgueria.

O projeto não possui classe `main`. A validação é feita por testes unitários com JUnit, sem simular um atendimento completo da hamburgueria.

## Objetivo

Demonstrar padrões de projeto em contextos coerentes para cardápio, montagem de combos, adicionais, pedidos, pagamento, cupons, preparo, entrega, notificações e fechamento da compra.

## Execução dos testes

```bash
mvn test
```

## Diagrama UML

O diagrama está em `docs/diagrama-classes.puml`.

Ele usa PlantUML e está organizado por padrão de projeto. Os agrupamentos deixam explícitos os papéis de cada padrão, como `Strategy`, `Adapter`, `Chain of Responsibility`, `Bridge`, `Visitor`, `State` e os demais padrões GoF.

## Padrões utilizados

### Abstract Factory

Onde: `ComboFactory`, `ClassicComboFactory` e `GourmetComboFactory`.

Problema: a hamburgueria vende famílias coerentes de produtos, como combo clássico e combo gourmet, cada uma com hambúrguer, acompanhamento e bebida próprios.

Por que faz sentido: o atendimento pede um combo completo sem conhecer cada produto concreto; a fábrica garante que os itens pertençam à mesma família.

### Builder

Onde: `BurgerBuilder`.

Problema: um hambúrguer personalizado tem nome, preço base e ingredientes variáveis.

Por que faz sentido: o Builder deixa a montagem incremental clara e evita construtores extensos para combinações de ingredientes.

### Factory Method

Onde: `CounterItemCreator`, `ClassicBurgerCreator` e `SideCreator`.

Problema: o balcão prepara itens avulsos, mas o fluxo de preparo não precisa saber qual item concreto será criado.

Por que faz sentido: cada criador decide o produto, mantendo o processo de preparo do balcão uniforme.

### Prototype

Onde: `FavoriteOrderPrototype`.

Problema: clientes podem repetir pedidos favoritos em outro atendimento.

Por que faz sentido: o protótipo copia os dados principais dos itens do pedido base para uma nova instância de `Order`, sem reconstruir item por item.

### Singleton

Onde: `ToninBurguer`.

Problema: o projeto precisa de uma loja didática com um cardápio central em memória.

Por que faz sentido: como demonstração acadêmica, o Singleton oferece uma fonte única para cadastro e consulta do cardápio. Em um sistema real, essa responsabilidade provavelmente ficaria em um repositório ou serviço com ciclo de vida controlado por framework.

### Adapter

Onde: `LegacyCardPaymentProcessor` e `LegacyCardMachine`.

Problema: o sistema usa `PaymentProcessor`, mas a maquininha legada expõe `chargeInCents`, recebendo valores em centavos.

Por que faz sentido: `LegacyCardPaymentProcessor` traduz a chamada moderna para a API antiga. Ele também é uma estratégia concreta de pagamento por cartão, então participa simultaneamente de Strategy e Adapter.

### Bridge

Onde: `ReceiptPrinter`, `SimpleReceiptPrinter`, `ReceiptChannel`, `CounterReceiptChannel` e `WhatsappReceiptChannel`.

Problema: o comprovante tem uma forma de montagem e diferentes canais de envio.

Por que faz sentido: a abstração `ReceiptPrinter` formata o comprovante, enquanto `ReceiptChannel` decide onde enviar. Assim, balcão e WhatsApp variam sem alterar a abstração.

### Composite

Onde: `Combo`.

Problema: o pedido pode receber tanto itens simples quanto combos compostos por hambúrguer, acompanhamento e bebida.

Por que faz sentido: `Combo` implementa `MenuItem`, então um combo e um item avulso podem ser tratados pelo mesmo contrato.

### Decorator

Onde: `MenuItemExtra`, `ExtraCheese` e `CrispyBacon`.

Problema: adicionais mudam nome e preço de um item sem criar uma classe para cada combinação possível.

Por que faz sentido: queijo extra e bacon crocante envolvem o item base, mantendo o cardápio extensível para novos adicionais.

### Facade

Onde: `CheckoutFacade`.

Problema: fechar uma compra envolve totalizar pedido, aplicar uma política de desconto, processar pagamento e gerar dados de recibo.

Por que faz sentido: a fachada simplifica esse ponto de entrada para o atendimento. Os testes continuam unitários: usam colaboradores controlados e verificam responsabilidades objetivas, não um fluxo funcional completo.

### Flyweight

Onde: `IngredientCatalog`.

Problema: ingredientes como pão, carne, queijo, bacon e salada são imutáveis e aparecem em vários hambúrgueres.

Por que faz sentido: o catálogo compartilha instâncias recorrentes de ingredientes, deixando claro o reaproveitamento de objetos comuns no cardápio.

### Proxy

Onde: `DigitalMenuProxy`.

Problema: o cardápio digital não deve expor os itens quando a loja está fechada.

Por que faz sentido: o proxy controla o acesso ao `MenuCatalog` real e só delega a consulta quando a loja está aberta.

### Chain of Responsibility

Onde: `CouponValidationHandler`, `CouponExistsValidator`, `CouponActiveValidator`, `CouponExpirationValidator` e `CouponMinimumTotalValidator`.

Problema: um cupom precisa passar por validações independentes antes de gerar desconto.

Por que faz sentido: cada handler valida uma regra, como existência, atividade, validade e valor mínimo. A cadeia valida um único cupom aplicado ao pedido; ela não acumula múltiplos cupons nem empilha descontos.

### Command

Onde: `OrderCommand`, `AddItemCommand`, `RemoveItemCommand` e `OrderEditor`.

Problema: alterações no pedido precisam ser executáveis e reversíveis durante o atendimento.

Por que faz sentido: adicionar e remover item são comandos com `execute` e `undo`, permitindo desfazer a última edição sem acoplar o editor às operações concretas.

### Interpreter

Onde: `PromotionExpression`, `CustomerExpression`, `MinimumTotalExpression` e `AndExpression`.

Problema: algumas campanhas promocionais são regras simples, como cliente específico combinado com valor mínimo.

Por que faz sentido: as expressões permitem compor regras promocionais pequenas e avaliá-las contra um pedido sem colocar essa lógica dentro de `Order`.

### Iterator

Onde: `Burger`, `Combo`, `Order`, `ToninBurguer`, `CustomerNotifier` e `KitchenScreen`.

Problema: algumas classes mantêm coleções internas: ingredientes, itens do combo, itens do pedido, itens do cardápio e eventos registrados.

Por que faz sentido: implementar `Iterable` permite percorrer essas coleções sem expor estruturas mutáveis. O uso é mais natural em `Burger`, `Combo`, `Order` e `ToninBurguer`; em notificadores e tela da cozinha, ele é didático para inspecionar eventos gerados.

### Mediator

Onde: `KitchenMediator`, `KitchenCoordinator`, `KitchenStation`, `GrillStation`, `FryerStation` e `BeverageStation`.

Problema: as estações da cozinha precisam reportar progresso sem conhecer umas às outras.

Por que faz sentido: `KitchenCoordinator` centraliza a coordenação entre chapa, fritadeira e bebidas, reduzindo acoplamento entre as estações.

### Memento

Onde: `OrderSnapshot` e `OrderDraftHistory`.

Problema: durante o atendimento, um pedido pode precisar voltar para um rascunho anterior.

Por que faz sentido: `OrderSnapshot` captura os dados necessários do pedido e `OrderDraftHistory` guarda esses snapshots sem expor a estrutura interna de `Order`.

### Observer

Onde: `OrderObserver`, `CustomerNotifier` e `KitchenScreen`.

Problema: cliente e cozinha precisam ser avisados quando o pedido muda.

Por que faz sentido: `Order` notifica observadores sobre eventos como mudança de estado ou cupom aplicado sem depender das classes concretas de notificação.

### State

Onde: `OrderState`, `CreatedState`, `PreparingState`, `ReadyState` e `DeliveredState`.

Problema: o pedido possui transições permitidas e proibidas conforme seu status.

Por que faz sentido: cada estado controla o que pode acontecer a seguir, bloqueando transições inválidas como entregar um pedido ainda criado.

### Strategy

Onde: `PaymentProcessor`, `PixPaymentProcessor`, `CashPaymentProcessor`, `LegacyCardPaymentProcessor`, `DeliveryMode`, `PickupMode`, `NeighborhoodDeliveryMode`, `DeliveryCalculator` e políticas de desconto.

Problema: pagamento, entrega e descontos variam por algoritmo: Pix, dinheiro, cartão, retirada, entrega por bairro e regras promocionais.

Por que faz sentido: o checkout e a calculadora de entrega dependem de contratos, não de implementações concretas. No cartão, `LegacyCardPaymentProcessor` é a Strategy concreta de pagamento e também atua como Adapter para `LegacyCardMachine`.

### Template Method

Onde: `MealPreparation` e `ClassicMealPreparation`.

Problema: o preparo segue uma ordem fixa, mas as etapas podem variar por tipo de refeição.

Por que faz sentido: `MealPreparation` define a sequência geral, enquanto `ClassicMealPreparation` especializa etapas como aquecer chapa, montar hambúrguer e fritar batata.

### Visitor

Onde: `MenuItemVisitor` e `MenuAuditVisitor`, com elementos visitáveis como `Burger`, `Drink`, `Side`, `Combo` e `MenuItemExtra`.

Problema: a auditoria precisa percorrer itens diferentes do cardápio para contar tipos e somar valores sem espalhar lógica de auditoria nas classes de produto.

Por que faz sentido: cada item expõe `accept(visitor)`, e `MenuAuditVisitor` implementa os métodos `visit` para consolidar a auditoria fora das classes do cardápio.

## Testes

Os testes em `src/test/java` são unitários e organizados por padrão ou responsabilidade. Cada método de teste possui um único `assert`, não usa prints/logs e evita `if`, `for`, `while`, streams ou lógica complexa.

Eles não simulam um atendimento completo da hamburgueria.
