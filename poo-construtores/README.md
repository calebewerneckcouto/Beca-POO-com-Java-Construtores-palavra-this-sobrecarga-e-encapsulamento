# POO com Java — Construtores, palavra `this`, sobrecarga e encapsulamento

Projeto IntelliJ com os exemplos do capítulo **"Construtores, palavra this, sobrecarga, encapsulamento"**
(curso *Programação Orientada a Objetos com Java* — Prof. Dr. Nelio Alves, educandoweb.com.br)
e a resolução do exercício de fixação.

## Como abrir no IntelliJ

1. Descompacte o `.zip`.
2. No IntelliJ: **File → Open…** e selecione a pasta `poo-construtores`.
3. O projeto está configurado para um SDK chamado **`17`**. Se o seu JDK tiver outro nome
   (ou outra versão, 11+ funciona), vá em **File → Project Structure → Project** e escolha o seu SDK.
4. Escolha uma das *Run Configurations* prontas no topo da janela (ex.: `01 - Problema exemplo`)
   e clique em ▶ Run. Também dá para abrir qualquer `Program.java` e clicar no ▶ ao lado do `main`.

## Estrutura

```
src/
├── ex01_problema/          Problema exemplo: atributos públicos, construtor padrão
├── ex02_construtor/        Construtor obrigando nome, preço e quantidade
├── ex03_sobrecarga/        Três construtores (sobrecarga)
├── ex04_encapsulamento/    Atributos private + getters/setters
├── ex05_this/              this para passar o próprio objeto (ChessMatch / King)
├── ex06_modificadores/     private, (nada), protected, public entre pacotes
└── exercicio_conta/        Exercício de fixação: conta bancária
```

Cada exemplo segue a organização do curso: um pacote `application` (com o `Program`/`main`)
e um pacote `entities` (com as classes de domínio).

---

## 1. Construtores

Construtor é uma operação especial da classe que executa no momento da instanciação do objeto. Usos comuns:

- iniciar valores dos atributos;
- permitir ou **obrigar** que o objeto receba dados/dependências ao ser criado (injeção de dependência).

Se nenhum construtor for declarado, o Java oferece o **construtor padrão** (`new Product()`).
Ao declarar um construtor customizado, o padrão deixa de existir — a menos que você o declare também.

| Exemplo | O que mostra |
|---|---|
| `ex01_problema` | `new Product()` cria um produto com `name = null`, `price = 0.0`, `quantity = 0` — faz sentido um produto sem nome e sem preço? |
| `ex02_construtor` | `Product(String name, double price, int quantity)` torna obrigatório informar os dados na criação. |

Entrada/saída esperada (exemplos 1, 2 e 4):

```
Enter product data:
Name: TV
Price: 900.00
Quantity in stock: 10

Product data: TV, $ 900.00, 10 units, Total: $ 9000.00

Enter the number of products to be added in stock: 5

Updated data: TV, $ 900.00, 15 units, Total: $ 13500.00

Enter the number of products to be removed from stock: 3

Updated data: TV, $ 900.00, 12 units, Total: $ 10800.00
```

## 2. Palavra `this`

`this` é uma referência para o próprio objeto. Usos comuns:

1. **Diferenciar atributos de variáveis locais** — `this.name = name;` (atributo ← parâmetro).
2. **Passar o próprio objeto como argumento** — em `ex05_this`, a partida de xadrez cria as peças
   passando a si mesma: `new King(board, Color.WHITE, this)`. O programa confirma que cada rei aponta
   para o mesmo objeto `ChessMatch`.

## 3. Sobrecarga

Recurso de oferecer mais de uma operação com o **mesmo nome**, porém com **listas de parâmetros diferentes**.
Em `ex03_sobrecarga` a classe `Product` tem três construtores:

```java
public Product() { }
public Product(String name, double price, int quantity) { ... }
public Product(String name, double price) { ... } // quantity começa em 0
```

## 4. Encapsulamento

Princípio de esconder os detalhes de implementação de uma classe, expondo apenas operações seguras que
mantenham o objeto em um **estado consistente**. Regra de ouro: *a própria classe deve garantir isso.*

Regra geral básica:

- o objeto **não** expõe atributos (`private`);
- os atributos são acessados por métodos **get** e **set** (padrão JavaBeans);
- só existe setter quando faz sentido. Em `ex04_encapsulamento` **não há `setQuantity`**: o estoque
  só muda por `addProducts`/`removeProducts`.

### Gerando construtores, getters e setters no IntelliJ

No Eclipse (como no curso) é *botão direito → Source → Generate…*. No IntelliJ:

- **Alt + Insert** (Windows/Linux) ou **⌘ + N** (macOS) dentro da classe →
  **Constructor** / **Getter** / **Setter** / **Getter and Setter** / **toString()**.
- Ou: botão direito → **Generate…**.

## 5. Modificadores de acesso

| Modificador | Própria classe | Mesmo pacote | Subclasse em outro pacote | Qualquer classe |
|---|:-:|:-:|:-:|:-:|
| `private`   | ✔ | ✘ | ✘ | ✘ |
| *(nada)*    | ✔ | ✔ | ✘ | ✘ |
| `protected` | ✔ | ✔ | ✔ | ✘ |
| `public`    | ✔ | ✔ | ✔ | ✔ * |

\* a menos que a classe esteja em um módulo que não exporte o pacote.

Em `ex06_modificadores`, `ClasseA` (pacote1) tem um atributo de cada nível. `ClasseB` (mesmo pacote),
`ClasseC` (subclasse em pacote2) e `ClasseD` (pacote2, não subclasse) mostram o que cada uma enxerga.
As linhas comentadas com `ERRO` não compilam — descomente para ver o compilador reclamar.

Referência: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>

---

## Exercício de fixação — Conta bancária

Regras:

- para abrir a conta informa-se **número**, **titular** e, **opcionalmente**, um depósito inicial
  (sem depósito, o saldo começa em zero) → dois construtores (sobrecarga);
- o **número da conta nunca pode ser alterado** → `final`, só getter;
- o **titular pode ser alterado** → getter e setter;
- o **saldo não pode ser alterado livremente** → só getter; aumenta com `deposit` e diminui com `withdraw`;
- cada saque cobra **taxa de $ 5.00**; o saldo pode ficar negativo.

Exemplo 1:

```
Enter account number: 8532
Enter account holder: Alex Green
Is there an initial deposit (y/n)? y
Enter initial deposit value: 500.00

Account data:
Account 8532, Holder: Alex Green, Balance: $ 500.00

Enter a deposit value: 200.00
Updated account data:
Account 8532, Holder: Alex Green, Balance: $ 700.00

Enter a withdraw value: 300.00
Updated account data:
Account 8532, Holder: Alex Green, Balance: $ 395.00
```

Exemplo 2:

```
Enter account number: 7801
Enter account holder: Maria Brown
Is there an initial deposit (y/n)? n

Account data:
Account 7801, Holder: Maria Brown, Balance: $ 0.00

Enter a deposit value: 200.00
Updated account data:
Account 7801, Holder: Maria Brown, Balance: $ 200.00

Enter a withdraw value: 198.00
Updated account data:
Account 7801, Holder: Maria Brown, Balance: $ -3.00
```

Correção oficial do curso: <https://github.com/acenelio/encapsulation1-java>

## Compilar pela linha de comando (opcional)

```bash
javac -d out $(find src -name "*.java")
java -cp out exercicio_conta.application.Program
```
