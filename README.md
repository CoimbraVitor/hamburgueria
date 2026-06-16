# Tonin Burguer

Tonin Burguer é um projeto Java que simula operações de uma hamburgueria usando padrões de projeto GoF. O sistema é exercitado por testes automatizados e não possui classe `main`; os testes representam os principais fluxos de cardápio, pedido, atendimento, promoção, pagamento, cozinha e entrega.

## Execução

```bash
mvn test
```

## Organização

- `cardapio`: itens vendidos, ingredientes, combos, adicionais, criação de produtos e auditoria.
- `loja`: cardápio central da hamburgueria e acesso ao cardápio digital.
- `pedido`: pedido do cliente, edição, estados, histórico e repetição de pedidos favoritos.
- `atendimento`: fechamento do pedido, notificações e emissão de comprovantes.
- `pagamento`: integração com maquininha de cartão legada.
- `promocao`: descontos encadeados e campanhas promocionais interpretáveis.
- `cozinha`: preparo padrão, tela da cozinha e coordenação de estações.
- `entrega`: cálculo de retirada ou entrega por bairro.

O diagrama UML está em `docs/diagrama-classes.puml`.

## Casos de Teste

Os testes funcionam como a principal forma de demonstrar o sistema. Cada classe de teste representa uma área da hamburgueria e mostra os padrões sendo usados dentro de fluxos de negócio.

### CardapioDaHamburgueriaTest

Padrões presentes: **Singleton**, **Abstract Factory**, **Composite**, **Iterator**, **Builder**, **Flyweight**, **Decorator**, **Factory Method**, **Proxy** e **Visitor**.

Esta classe mostra como o cardápio é criado, consultado e auditado.

No teste `cadastrarCardapioDaToninBurguerComCombosClassicoEGourmet`, a loja é obtida por `ToninBurguer.getInstance()`, demonstrando o uso de **Singleton** para manter um cardápio central da hamburgueria. Em seguida, `ClassicComboFactory` e `GourmetComboFactory` criam combos completos com burger, acompanhamento e bebida, demonstrando **Abstract Factory**. Cada combo é tratado como um único `MenuItem`, mesmo contendo outros itens internamente, demonstrando **Composite**. O teste também percorre a loja e o combo com `for-each`, demonstrando **Iterator**.

No teste `montarBurgerPersonalizadoComAdicionais`, o burger é montado passo a passo com `BurgerBuilder`, demonstrando **Builder** para criar um produto com ingredientes variáveis. Os ingredientes vêm de `IngredientCatalog`, que centraliza ingredientes compartilhados. Depois, `ExtraCheese` e `CrispyBacon` envolvem o burger original, demonstrando **Decorator** para acrescentar adicionais sem alterar a classe do burger.

No teste `atendimentoDoBalcaoMontaItensAvulsosEAbreCardapioDigital`, `ClassicBurgerCreator` e `SideCreator` usam **Factory Method** para criar itens avulsos vendidos no balcão. O cardápio é acessado por `DigitalMenuProxy`, demonstrando **Proxy**: quando a loja está fechada, o proxy não expõe os itens; quando a loja abre, ele delega a consulta ao cardápio real da `ToninBurguer`.

No teste `catalogoCompartilhaIngredientesEAuditoriaPercorreCardapio`, duas chamadas para `IngredientCatalog.bread()` retornam o mesmo ingrediente, demonstrando **Flyweight** para reaproveitar objetos imutáveis e recorrentes. O teste também usa `MenuAuditVisitor` para percorrer combo, burger e adicionais, demonstrando **Visitor** para executar uma auditoria sem colocar essa lógica dentro das classes de cardápio.

### FluxoDePedidoTest

Padrões presentes: **Observer**, **Command**, **Abstract Factory**, **Composite**, **Chain of Responsibility**, **Facade**, **Adapter**, **Bridge**, **Prototype** e **Interpreter**.

Esta classe mostra o atendimento de um cliente desde a montagem do pedido até pagamento, comprovante, promoções e repetição de pedidos.

No teste `vitorRealizaPedidoComCupomEPagamentoNaMaquininha`, o pedido recebe um `CustomerNotifier` como observador. Quando um item é adicionado, o pedido notifica o cliente, demonstrando **Observer**. A inclusão do item acontece por `AddItemCommand` executado pelo `OrderEditor`, demonstrando **Command** para encapsular ações de edição do pedido. O item adicionado é um combo criado por `ClassicComboFactory`, demonstrando novamente **Abstract Factory** e **Composite** no fluxo de compra.

Ainda no mesmo teste, os descontos são organizados com `StudentDiscount`, `CouponDiscount` e `LoyaltyDiscount`, ligados em sequência por `linkWith`, demonstrando **Chain of Responsibility**. O fechamento é feito por `CheckoutFacade`, que concentra cálculo de desconto, cobrança e criação do recibo, demonstrando **Facade**. O pagamento usa `LegacyCardPaymentProcessor` para adaptar a interface do sistema à maquininha `LegacyCardMachine`, demonstrando **Adapter**. Depois, `SimpleReceiptPrinter` usa `WhatsappReceiptChannel` para emitir o comprovante, demonstrando **Bridge** ao separar a formatação do comprovante do canal de envio.

No teste `marcoAntonioRemoveItemAntesDeFecharPedido`, o `OrderEditor` executa um comando para adicionar item e depois desfaz a última ação. Esse fluxo reforça **Command**, pois a operação possui `execute` e `undo`, permitindo corrigir o pedido antes do fechamento.

No teste `clienteRepetePedidoFavoritoEmNovoAtendimento`, um pedido existente é transformado em `FavoriteOrderPrototype`. A partir dele, um novo pedido é criado para outro cliente com a mesma composição, demonstrando **Prototype** para repetir pedidos favoritos sem reconstruir manualmente todos os itens.

No teste `campanhaPromocionalInterpretaClienteEValorMinimoDoPedido`, a campanha usa `CustomerExpression`, `MinimumTotalExpression` e `AndExpression` para representar a regra "cliente específico e valor mínimo". Essas expressões são avaliadas por `ExpressionDiscount`, demonstrando **Interpreter** para regras promocionais declarativas e **Chain of Responsibility** porque essa regra também é uma política de desconto encadeável.

### OperacaoDaHamburgueriaTest

Padrões presentes: **State**, **Observer**, **Template Method**, **Strategy**, **Memento** e **Mediator**.

Esta classe mostra o funcionamento operacional da cozinha, entrega e histórico do pedido.

No teste `cozinhaPreparaPedidoEAtualizaTelaAteEntrega`, o pedido passa pelos estados `criado`, `preparando`, `pronto` e `entregue`, demonstrando **State**. A `KitchenScreen` é anexada ao pedido como observadora e recebe cada mudança de estado, demonstrando **Observer** no acompanhamento da cozinha.

No teste `cozinhaSeguePreparoPadraoEClienteEscolheEntrega`, `ClassicMealPreparation` executa a sequência definida em `MealPreparation`: aquecer chapa, montar burger, preparar acompanhamento e embalar. Isso demonstra **Template Method**, pois a ordem geral é fixa e as etapas são especializadas pela subclasse. O mesmo teste usa `DeliveryCalculator` com `PickupMode` e depois troca para `NeighborhoodDeliveryMode`, demonstrando **Strategy** para alternar o cálculo de taxa entre retirada e entrega por bairro.

No teste `atendimentoRestauraRascunhoDoPedido`, o pedido salva seu estado com `OrderSnapshot` e o armazena em `OrderDraftHistory`. Depois, o pedido é restaurado para o rascunho anterior, demonstrando **Memento** para recuperar uma versão anterior do pedido durante o atendimento.

No teste `coordenadorDaCozinhaOrganizaEstacoesDoPedido`, `KitchenCoordinator` organiza a execução de `GrillStation`, `FryerStation` e `BeverageStation`. As estações avisam o coordenador quando concluem sua parte, demonstrando **Mediator** para centralizar a comunicação entre setores da cozinha. O pedido também muda de `criado` para `preparando` e depois para `pronto`, reforçando **State** dentro do fluxo operacional.

## Padrões Criacionais

### Abstract Factory

Utilizado em `ComboFactory`, `ClassicComboFactory` e `GourmetComboFactory`.

A hamburgueria trabalha com famílias de produtos que formam combos completos. A fábrica abstrata cria burger, acompanhamento e bebida compatíveis sem espalhar a montagem pelo atendimento.

### Builder

Utilizado em `BurgerBuilder`.

Burgers personalizados possuem nome, preço base e uma lista variável de ingredientes. O Builder mantém essa montagem legível e evita construtores extensos.

### Factory Method

Utilizado em `CounterItemCreator`, `ClassicBurgerCreator` e `SideCreator`.

O balcão pode preparar itens avulsos sem conhecer a classe concreta criada. Cada criador define o item preparado, enquanto o fluxo de preparo permanece uniforme.

### Prototype

Utilizado em `FavoriteOrderPrototype`.

Pedidos favoritos podem ser repetidos em um novo atendimento. O protótipo preserva a composição do pedido base e gera uma nova instância de `Order` para outro cliente.

### Singleton

Utilizado em `ToninBurguer`.

A loja representa uma única hamburgueria com um cardápio central em memória. O Singleton garante uma fonte única para cadastro e consulta dos itens.

## Padrões Estruturais

### Adapter

Utilizado em `LegacyCardPaymentProcessor`.

O checkout usa a interface `PaymentProcessor`, enquanto a maquininha antiga cobra em centavos. O Adapter converte a chamada do sistema para o formato exigido pelo equipamento legado.

### Bridge

Utilizado em `ReceiptPrinter`, `SimpleReceiptPrinter`, `ReceiptChannel`, `CounterReceiptChannel` e `WhatsappReceiptChannel`.

A formatação do comprovante fica separada do canal de envio. Assim, o mesmo comprovante pode ser emitido no balcão ou enviado por WhatsApp sem alterar o fechamento do pedido.

### Composite

Utilizado em `Combo`.

Um combo agrupa burger, acompanhamento e bebida, mas continua sendo tratado como `MenuItem`. O pedido pode receber um combo inteiro ou um item avulso usando o mesmo contrato.

### Decorator

Utilizado em `MenuItemExtra`, `ExtraCheese` e `CrispyBacon`.

Adicionais alteram nome e preço de um item sem modificar a receita original. Isso representa extras comuns da hamburgueria, como queijo extra e bacon crocante.

### Facade

Utilizado em `CheckoutFacade`.

Fechar um pedido envolve totalização, aplicação de descontos, pagamento e geração de recibo. A fachada reúne essas etapas em uma operação simples para o atendimento.

### Flyweight

Utilizado em `IngredientCatalog`.

Ingredientes imutáveis e recorrentes, como pão, carne e queijo, são compartilhados pelo catálogo. Isso evita recriar objetos idênticos a cada montagem de burger.

### Proxy

Utilizado em `DigitalMenuProxy`.

O cardápio digital controla o acesso ao catálogo real da loja. Quando a loja está fechada, a consulta não expõe itens; quando aberta, a chamada é delegada ao cardápio central.

## Padrões Comportamentais

### Chain of Responsibility

Utilizado em `DiscountPolicy`, `StudentDiscount`, `CouponDiscount`, `LoyaltyDiscount` e `ExpressionDiscount`.

Descontos são avaliados em sequência. Cada regra decide se altera o valor e repassa o resultado para a próxima regra da cadeia.

### Command

Utilizado em `OrderCommand`, `AddItemCommand`, `RemoveItemCommand` e `OrderEditor`.

Edições do pedido são encapsuladas como comandos. O atendimento pode executar ações e desfazer a última alteração antes do fechamento.

### Interpreter

Utilizado em `PromotionExpression`, `CustomerExpression`, `MinimumTotalExpression` e `AndExpression`.

Campanhas promocionais podem ser representadas por expressões simples, como cliente específico e valor mínimo de pedido. As expressões são interpretadas contra o pedido para decidir se a promoção se aplica.

### Iterator

Utilizado em `Burger`, `Combo`, `Order`, `ToninBurguer`, `CustomerNotifier` e `KitchenScreen`.

Listas internas de ingredientes, itens, cardápio e eventos podem ser percorridas com `for-each` sem expor a estrutura mutável interna.

### Mediator

Utilizado em `KitchenMediator`, `KitchenCoordinator`, `KitchenStation`, `GrillStation`, `FryerStation` e `BeverageStation`.

A cozinha possui estações que precisam trabalhar em ordem para concluir um pedido. O mediador centraliza a coordenação entre chapa, fritadeira e bebidas.

### Memento

Utilizado em `OrderSnapshot` e `OrderDraftHistory`.

O atendimento pode salvar o rascunho de um pedido e restaurá-lo caso o cliente altere a decisão antes de fechar a compra.

### Observer

Utilizado em `OrderObserver`, `CustomerNotifier` e `KitchenScreen`.

Cliente e cozinha recebem eventos quando o pedido muda, como inclusão de item ou alteração de estado. O pedido notifica observadores sem depender das classes concretas.

### State

Utilizado em `OrderState`, `CreatedState`, `PreparingState`, `ReadyState` e `DeliveredState`.

O pedido muda de comportamento conforme o status. Transições inválidas, como entregar um pedido ainda criado, são bloqueadas pelo estado atual.

### Strategy

Utilizado em `DeliveryMode`, `PickupMode`, `NeighborhoodDeliveryMode` e `DeliveryCalculator`.

A taxa de recebimento varia conforme a modalidade escolhida. Retirada e entrega por bairro são algoritmos intercambiáveis.

### Template Method

Utilizado em `MealPreparation` e `ClassicMealPreparation`.

A cozinha segue uma sequência fixa de preparo: aquecer chapa, montar burger, preparar acompanhamento e embalar. Subclasses especializam as etapas sem alterar a ordem geral.

### Visitor

Utilizado em `MenuItemVisitor` e `MenuAuditVisitor`.

A auditoria percorre itens do cardápio, combos e adicionais para consolidar quantidades e valores. A operação fica separada das classes dos itens vendidos.

## Resumo dos Padrões

O projeto utiliza os 23 padrões GoF: Abstract Factory, Builder, Factory Method, Prototype, Singleton, Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy, Chain of Responsibility, Command, Interpreter, Iterator, Mediator, Memento, Observer, State, Strategy, Template Method e Visitor.
