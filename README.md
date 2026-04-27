# Sistema Restaurante - Revisão OOP

Este projeto demonstra conceitos fundamentais de Orientação a Objetos (OOP) em Java através de um sistema de restaurante.

## 📚 CONCEITOS ABORDADOS

### 1. **Abstração (Produto)**
- Porque é abstrata? Não podemos comer um "Produto" genérico, apenas pratos específicos.
- Classe base com métodos abstratos que subclasses devem implementar.

### 2. **Encapsulamento**
- Os preços e nomes são private. Se precisarmos aplicar um desconto global, alteramos apenas o `getPreco()` na classe base.
- Uso de getters/setters para controlar acesso aos atributos.

### 3. **Composição (Pedido -> ItemPedido)**
- Se o pedido for cancelado e o objeto deletado, os itens deixam de existir.
- Já o Produto (Agregação) continua no menu.

### 4. **Polimorfismo (Pagamento)**
- Vejamos como a Lambda e a Classe Anônima preenchem o mesmo "buraco" no método `fecharPedido`.
- Interface `MetodoPagamento` com implementações diferentes.

### 5. **Threads**
- Essencial para mostrar que o sistema não trava enquanto a comida é preparada. O Main termina, mas a Thread da cozinha continua rodando.

## 🚀 COMO EXECUTAR

### Pré-requisitos
- Java 8 ou superior
- JDK instalado

### Compilação
```bash
cd src/restauranterevisaooo
javac *.java
```

### Execução
```bash
java RestauranteMain
```

## 📁 ESTRUTURA DO PROJETO

```
src/restauranterevisaooo/
├── 🎓 CONCEITOS FUNDAMENTAIS
│   ├── Cliente.java                 [Classes, Construtores, Encapsulamento]
│   ├── Produto.java                 [Classe Abstrata, Métodos Abstratos]
│   ├── StatusPedido.java            [Enum - Conjunto de Constantes]
│   └── RestauranteException.java    [Exceção Customizada]
├── 🍽️ HIERARQUIA DE PRODUTOS (HERANÇA)
│   ├── Bebida.java                  [extends Produto]
│   ├── PratoPrincipal.java          [extends Produto]
│   └── Sobremesa.java               [extends Produto]
├── 🛒 SISTEMA DE PEDIDOS
│   ├── ItemPedido.java              [Composição: ItemPedido contém Produto]
│   ├── Pedido.java                  [Agregação: contém List<ItemPedido>]
│   └── Delivery.java                [extends Pedido - Herança]
├── 💳 SISTEMA DE PAGAMENTO (POLIMORFISMO)
│   ├── MetodoPagamento.java         [Interface - Contrato]
│   ├── PagamentoCartao.java         [implements MetodoPagamento]
│   └── PagamentoPix.java            [implements MetodoPagamento]
├── 🏪 GERENCIADOR CENTRAL
│   └── Restaurante.java             [Agregação: contém Pedidos e Produtos]
├── 🎮 INTERFACE DO USUÁRIO
│   ├── RestauranteMain.java         [Novo Main - Sequência Didática]
│   └── RestauranteApp.java          [Legado - Descontinuado]
├── 📚 DOCUMENTAÇÃO
│   ├── README.md                    [Guia Completo de Uso e Conceitos]
│   ├── ESTRUTURA.md                 [Este arquivo]
│   ├── DiagramaClasses.puml         [UML - Diagrama de Classes]
│   └── DiagramaSequencia.puml       [UML - Fluxo de Pedido]
└── 📝 REFERÊNCIA
    └── InformacaoAula.java          [Arquivo legado de informações]
```

## 🎯 MAPEAMENTO DE CONCEITOS POR ARQUIVO

| Conceito | Arquivo | Linha/Método |
|----------|---------|------|
| Classe Abstrata | Produto.java | class definition |
| Herança | Bebida.java | `extends Produto` |
| Polimorfismo | Bebida.java | `@Override exibirDetalhes()` |
| Interface | MetodoPagamento.java | `@FunctionalInterface` |
| Implementação | PagamentoCartao.java | `implements MetodoPagamento` |
| Encapsulamento | Cliente.java | `private` + getters/setters |
| Construtor | Cliente.java | `public Cliente(...)` |
| Composição | ItemPedido.java | `private Produto produto` |
| Agregação | Pedido.java | `protected List<ItemPedido> itens` |
| Enum | StatusPedido.java | `public enum StatusPedido` |
| Exceção | RestauranteException.java | `extends Exception` |
| Anotação | Qualquer override | `@Override` |
| Stream API | Pedido.java | `itens.stream().mapToDouble(...).sum()` |
| Thread | Pedido.java | `new Thread(() -> {...}).start()` |

## 🔄 FLUXO DE EXECUÇÃO PRINCIPAL

```
RestauranteMain.main()
│
├─► exibirIntroducao()
│
└─► menuPrincipal()
│
├─ Opção 1: restaurante.exibirCardapio()
│           └─► Exibe todos os Produtos
│
├─ Opção 2: criarNovoPedido()
│           ├─► Cria Cliente
│           ├─► Cria Pedido (ou Delivery)
│           ├─► adicionarItensAoPedido()
│           │   └─► Busca Produtos
│           │   └─► Cria ItemPedido
│           ├─► Escolhe MetodoPagamento
│           └─► pedido.finalizarPedido()
│               └─► Chama metodo.processarPagamento()
│               └─► Inicia Thread de preparo
│
├─ Opção 3: restaurante.exibirPedidos()
│           └─► Lista todos os Pedidos criados
│
└─ Opção 4: demonstracaoConceitos()
├─► demonstracao1_ClassesObjetos()
├─► demonstracao2_Encapsulamento()
├─► demonstracao3_Heranca()
├─► demonstracao4_Polimorfismo()
├─► demonstracao5_Interface()
├─► demonstracao6_Enum()
├─► demonstracao7_Associacao()
├─► demonstracao8_Agregacao()
└─► demonstracao9_Composicao()
```

## 🧪 COMO TESTAR

### Teste 1: Criar Pedido Local
```
Opção 1: Ver cardápio
Opção 2: Criar pedido
- Nome: João Silva
- Telefone: 11999999999
- Tipo: 1 (Local)
- Endereço: Rua A, 123
- Produto: Risoto de Java (quantidade: 1)
- Método de pagamento: 1 (Cartão/Visa)
```

### Teste 2: Criar Delivery
```
Opção 2: Criar pedido
- Nome: Maria Santos
- Telefone: 11988888888
- Tipo: 2 (Delivery)
- Endereço de entrega: Rua B, 456
- Produto: Suco de Melancia (quantidade: 2)
- Método de pagamento: 2 (Pix)
```

### Teste 3: Demonstração
```
Opção 4: Demonstração de Conceitos
- Executar e acompanhar cada conceito
```

## 🎓 ATIVIDADES PROPOSTAS

### Atividade 1: Executar e Entender
- Compilar o projeto
- Executar `RestauranteMain`
- Criar um pedido
- Visualizar os pedidos criados

### Atividade 2: Analisar Código
- Ler `Produto.java` e identificar classe abstrata
- Ler `Bebida.java` e identificar herança
- Ler `MetodoPagamento.java` e identificar interface
- Ler `RestauranteMain.java` e entender o fluxo

### Atividade 3: Modificar
- Adicionar novo atributo em `Cliente`
- Criar nova classe `Entrada extends Produto`
- Adicionar novo método de pagamento
- Adicionar novo status no enum

### Atividade 4: Desenhar
- Desenhar diagrama de classes
- Desenhar diagrama de sequência
- Identificar todos os relacionamentos

### Atividade 5: Expandir
- Adicionar persistência (arquivo/banco)
- Criar classe `Funcionario`
- Implementar sistema de avaliações
- Adicionar histórico de pedidos

## 📊 RELACIONAMENTOS UML

### Herança (is-a)
```
Produto
▲
│ extends
├── Bebida
├── PratoPrincipal
└── Sobremesa

Pedido
▲
│ extends
└── Delivery
```

### Implementação (implements)
```
MetodoPagamento (interface)
▲
│ implements
├── PagamentoCartao
└── PagamentoPix
```

### Associação (knows-a)
```
Cliente ─────── Pedido
1             *
(um cliente pode ter múltiplos pedidos)
```

### Agregação (has-a - fraco)
```
Pedido ────○─── ItemPedido
1          *
(um pedido contém múltiplos itens)
(itens podem existir sem pedido)
```

### Composição (has-a - forte)
```
ItemPedido ──●─── Produto
1            1
(um item é composto por um produto)
(produto não faz sentido sem item)
```

## 💡 DICAS SOBRE STREAM API

No método `calcularTotal()` da classe `Pedido`:

```java
/**
 * [CONCEITO: STREAM API E METHOD REFERENCE]
 * Esta linha substitui um loop 'for' manual para calcular o total do pedido.
 * * 1. itens.stream():
 * - Transforma a lista de itens em um "fluxo" de dados (Pipeline).
 * - Permite processar os elementos de forma sequencial ou paralela.
 * * 2. .mapToDouble(ItemPedido::getSubtotal):
 * - [MAPEAMENTO]: Transforma cada objeto 'ItemPedido' em um valor 'double'.
 * - [METHOD REFERENCE]: 'ItemPedido::getSubtotal' é um atalho para (item -> item.getSubtotal()).
 * - O resultado aqui é um fluxo apenas de números decimais.
 * * 3. .sum():
 * - [OPERAÇÃO TERMINAL]: Percorre todo o fluxo, soma os valores e encerra a Stream.
 * * POR QUE USAR?
 * Melhora a legibilidade (Código Declarativo: você diz O QUE quer, não COMO fazer)
 * e facilita a manutenção do sistema.
 */
return itens.stream().mapToDouble(ItemPedido::getSubtotal).sum();
```

## 🚀 PRÓXIMOS PASSOS

1. ****Entender****: Leia todos os arquivos `.java` e `README.md`
2. ****Executar****: Compile e rode o programa
3. ****Modificar****: Faça pequenas alterações no código
4. ****Expandir****: Adicione novas funcionalidades
5. ****Ensinar****: Use como material didático
