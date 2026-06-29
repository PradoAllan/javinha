# Some important notes about Javinha

## Atribuição de valores usando for each:
Quando temos um Array de tipo primitivo, podemos percorre-lo de algumas formas.
Podemos usar um loop for normal:
> for (int i = 0; i < array.length; i++) {  
>       array[i];  
>       ...  
>}

OU

> for (TipoDeDado value: array) {  
>       value;  
> }

Do primeiro jeito, estamos acessando diretamente o elemento 'i' do array.
Dessa forma, podemos manipular aquele elemento do array.

Do segundo jeito, estamos manipulando o valor das posições.
Isto é, podemos fazer o que quisermos, mas não podemos alterar nada
naquele elemento do array. ISSO ACONTECE APENAS COM TIPOS PRIMITIVOS!

Porém em caso de estarmos manipulando, com a segunda forma, um array
de Objetos, podemos manipular o elemento do array.

---

## Construtores de Classe
Quando declaramos uma nova classe em Java, essa nova classe, por herdar da
superClass Object, possui um construtor padrão com o nome da classe.

Caso nós criemos um novo construtor personalizado com as nossas necessidades,
é considerado boas práticas criarmos um construtor vazio padrão também.

> public class Carro {  
> String modelo;  
>   
> public Carro(String modelo) {  
> this.modelo = modelo;  
> }  
>   
> public Carro() {}

---
## Modificadores de Acesso

| Modificador | Própria Classe | Mesmo Pacote | Subclasse (Outro Pacote) | Qualquer Lugar (Outro Pacote) |
|------------|---------------|--------------|--------------------------|-------------------------------|
| `public` | ✅ | ✅ | ✅ | ✅ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| *(default)* | ✅ | ✅ | ❌ | ❌ |
| `private` | ✅ | ❌ | ❌ | ❌ |

> **default** (também chamado de *package-private*) é o modificador aplicado quando nenhum modificador de acesso é informado.

### Resumo rápido

- `public`: acessível de qualquer lugar.
- `protected`: acessível dentro do pacote e por subclasses.
- `default` (*package-private*): acessível apenas dentro do mesmo pacote.
- `private`: acessível apenas dentro da própria classe.

---

## Conceito de encapsulamento
É a prática de esconder os detalhes internos de um componente e expor apenas
o que é necessário para utiliza-lo. Dessa forma, a maneira como esses detalhes
(atributos) são manipulados é através de métodos.

Dessa forma, nós desenvolvedores, sempre definimos como esses atributos serão
manipulados!

Encapsulamento ==> Cápsula.

---

## Sobrecarga de métodos/construtores (OVERLOAD)
É um recurso da Programação Orientada a Objetos que permite criar múltiplos
métodos com o mesmo nome, mas com parâmetros diferentes dentro da mesma classe.

- Os métodos com overload precisam ter o mesmo nome.
- Os métodos com overload precisam ter Parâmetros diferentes.

---

## Modificador Static (métodos e atributos)
O modificador Static indica que um método ou atributo pertence à propria
classe, e não a instâncias dessa classe.

Isso significa que podemos acessa-los diretamente pela classe. Sem precisar
criar um objeto (usando o new).

### Atributos static
Quando uma variável é declarada como _static_, existe apenas uma cópia
dela na memória, independentemente de quantos objetos forem criados.

- **Compartilhamento:** Se um objeto alterar o valor de uma variável
static, o valor mudará para todos os outros objetos dessa classe.
- **Uso comum:** Ideal para contadores de instâncias ou constantes globais.
(geralmente combinadas com o _final_)

### Métodos static
Métodos static são frequentemente chamados de _métodos de utilidade_.
Eles executam a ação independente dos dados de um objeto específico.

- **Acesso sem instância:** Não exigem criação de um objeto para
serem executados.
- **Limitações:** Um método static **NÃO PODE** acessar variáveis ou
chamar métodos não static da mesma classe. Pois ele não possui a referencia
ao _this_.

---

## Relacionamento entre classes
Definem como diferentes classes e seus objetos interagem e colaboram entre si
para formar um sistema.

---

## **QUANDO FAZER UMA SUPERCLASSE PARA ABSTRAIR INFORMAÇÕES EM COMUM?**
Provavelmente existem algumas regras básicas pra que isso seja feito.
Acredito ser algo importante. Preciso estudar isso melhor!

---

## Palavra reservada _super_.
É a palavra usada para referenciar a classe mãe imediata. Ela serve
essencialmente para reaproveitar código, permitindo que a classe 
invoque construtores, métodos sobrescritos ou acessa atributos da
superclasse que foram ocultados.

---

## Modificadores de acesso em Herança
- _Default:_ É visível para todas as subclasses que estão no mesmo pacote.
- _Public:_ É visível para todos. Independente de onde estejam.
- _Private:_ É visível apenas dentro do escopo da própria classe.
- _Protected:_ É visível para todas as subclasses. Independente de onde estejam.

---

## Conceito de _**Polimorfismo**_.
Dentro da POO, é o conceito responsável por indicar que algo pode ter
mais de um estado.

```
POLI => muitos/múltiplos
MORFO => formas/estados

POLIMORFISTMO => Muitas formas
```

Geralmente ele é relacionado a comportamentos. Isto é, está relacionado
aos métodos de uma classe.

Então, um mesmo método pode ter mais de um comportamento.

#### _Override_:
```
Override → Polimorfismo dinâmico (Dynamic Dispatch / Late Binding)

O compilador não sabe qual método chamar — só descobre em tempo 
de execução, dependendo do tipo real do objeto.
```

#### _Overload_:
```
Overload → Polimorfismo estático (Static Dispatch / Early Binding)

O compilador já sabe qual versão do método chamar, pois resolve
pelo tipo e quantidade de parâmetros em tempo de compilação.
```
_Em suma:  
O compilador sempre usa a assinatura — mas o que ele faz com ela muda:_
- No overload → a assinatura resolve qual método chamar, ali mesmo em 
compile time.
- No override → a assinatura valida se a sobrescrita está correta,
mas a decisão de qual implementação rodar é delegada para a JVM em
runtime via _invokevirtual_.

### OBSERVAÇÃO:
Para termos um _**OVERRIDE**_ o método da subclasse a assinatura do método
precisa ser a mesma da superclasse!
Caso seja diferente, por ex: tenha parâmetros diferentes, temos apenas um
_overload_.

---

## Java Annotations.
É uma forma de adicionar _metadados_ no código. Ou seja, informações adicionais
para o compilador, a JVM ou Frameworks, sem alterar a lógica do código em si.

Sempre aparecem com o _**'@'**_ na frente.
```
@Override
@Deprecated
@Autowired
...
```

Então, as Annotations são como Post-its no código. O código funciona sem eles,
mas eles carregam instruções extras para quem for processar aquele trecho.

Em Spring elas são muito usadas para configuração e injeção de dependências.

---

## Classe Asbtrata _**"abstract"**_.
Uma classe abstrata é uma classe que não pode ser instanciada diretamente -
ela existe para ser herdada. Serve como um modelo base para outras classes.

#### Regras fundamentais:
- Não pode ser instanciada diretamente.
- Quem herda (extends) precisa implementar os métodos abstratos.

### Método abstrato VS. Método concreto:
- Abstrato: Não possui implementação. Portanto, o filho é obrigado
a implementá-lo.
- Concreto: Possui implementação. O filho pode fazer o _@Override_ do método.

#### Declaração métodos abstratos:
```
public abstract class Animal { // Para ser abstrata precisa do 'abstract'
    private String nome;
    
    public abstract void falar(); // Só precisa do protótipo
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return (this.nome);
    }
}   
```

### Qual o propósito?
_Ele força um **contrato** nas subclasses (filhos). Isto é, garante que todos
os filhos terão aquele comportamento, mas deixa cada um implementar do seu
jeito.  
|  
|→ POLIMORFISMO na prática!

---

## Quando liberar os recursos VS. Quando deixar para o GarbageCollector?
Como eu venho do C, não existe a opção de deixar para o GC. Todos os recursos
que eu uso, eu preciso lidar com a liberação do mesmo.

Mas mudando de stack, preciso entender as diferenças entre
as linguagens. No caso, de C para Java.


### Resumo mental

- **Memória** → o GC faz o `free` por você. Esqueça.
- **Recursos do SO** (arquivos, sockets, conexões) 
→ continua sua responsabilidade, como em C.
- Use **try-with-resources** para garantir o `close` sem 
precisar lembrar dele em todos os caminhos de saída.

---

## Palavra-chave Final.
É uma palavra-chave que, de forma breve, significa que
_**"Isso não pode mudar"**_. Possui 3 aplicações:
- **Final em variáveis (CONSTANTES):** a variável não pode ser
reatribuída após inicializada.
> public final double VALOR_PI = 3.1415;  
> A convenção é sempre tudo maiúscula separada com _
- **Final em métodos:** ele não pode ser sobrescrito (override).
Isto é, um método final não pode ser sobrescrito por uma classe
filha.
- **Final em classes:** uma classe final não pode ser herdada. 
É o oposto de uma classe abstrata. (Classe String, por ex.)

#### Ponto importante!
Quando a variável `final` é um **objeto**, o que não pode mudar é
a referência, não o conteúdo do objeto.

```
final List<String> lista = new ArrayList<>();

lista.add("João");   // OK! o objeto interno pode mudar
lista.add("Maria");  // OK!

lista = new ArrayList<>(); // ERRO! não pode reatribuir a referência
```

---

## Classes Abstratas e Interfaces
#### Classes Abstratas:
    Elas são classes que não podem ser instanciadas diretamente - só
    através de uma subclasse que as estenda `extends`.
    
    Elas servem como modelo base e podem conter tanto métodos abstratos
    (apenas o protótipo, que as filhas são obrigadas a implementar)
    quanto métodos concretos já implementados.
    
    Além disso, podem ter estado (atributos de instância) e 
    construtores, que rodam via super() durante a criação do objeto
    filho.
    
    Cada classe só pode estender uma classe abstrata, e a 
    relação que elas modelam é de "é um" (um Aluno é uma Pessoa).

#### Interfaces:
    Definem um contrato de capacidade (comportamento). Isto é, o que
    uma classe sabe fazer.
    
    Também não podem ser instanciadas diretamente, e seus métodos são
    abstratos por padrão. "Desde o java 8, as interfaces podem trazer 
    métodos implementados através do `default` e `static`".
    
    Diferente das classes abstratas, interfaces não guardam estado
    (apenas constantes public static final) e não têm construtor. 
    Isto é, não possuem atributos de instâncias.
    
    A grande vantagem é que uma classe pode implementar N interfaces
    (implements), resolvendo a limitação da herança simples. 
    
    A relação que modelam é de "consegue fazer" 
    (um Cachorro consegue Nadar).

### Definir constantes usando interface
Não é considerado uma boa prática pois o propósito de uma interface
é definir comportamentos. Dessa forma, se declararmos uma interface
para definirmos constantes, esse propósito se esvai.

O jeito mais correto de declarar constantes é usando uma 
`public final class` com seu construtor `private`. Dessa forma
deixamos explícito que ela não pode ser instanciada.

```
public final class Constantes {
    private Constantes() {} // impede instanciação

    public static final double PI = 3.1415;
    public static final int MAX_ALUNOS = 50;
}

// Acesso explícito

double area = Constantes.PI * r * r; // acesso explícito e claro
```

---

## Casting (Upcasting e Downcasting)
    A classe String herda da superclasse Object do Java. 
    Conseguimos fazer o casting de uma String para Object sem 
    problema (upcasting), de forma automática, pois toda String 
    é um Object. 
    
    Já o caminho inverso, de Object para String (downcasting), 
    exige um cast explícito e só funciona se o objeto, na verdade, 
    já for uma String por baixo — porque o tipo real do objeto 
    nunca muda, o casting apenas altera a lente pela qual a 
    referência o enxerga. 
    
    Se o objeto não for realmente uma String, o código compila, 
    mas lança uma ClassCastException em tempo de execução.

| Tipo | Direção | Cast explícito? | Quando falha |
|---|---|---|---|
| **Upcast** | filho → pai | Não (automático) | Nunca |
| **Downcast** | pai → filho | Sim, obrigatório | Em runtime, se o objeto real não for do tipo alvo |

> O tipo real do objeto nunca muda — o casting só altera a lente pela qual a referência o enxerga.
> O downcast só funciona se o objeto tiver sido criado como o tipo alvo; caso contrário, lança `ClassCastException`.

### Instanceof()
Para garantir que estamos trabalhando/manipulando o Objeto correto
podemos fazer o uso do método instanceof(), que indica qual é o
tipo exato do objeto.

---

## Herança e Interfaces
#### Pergunta:
_Existe herança múltipla em Java. Isto é, uma classe pode herdear
`extends` mais de uma classe?_

> A resposta simples é: não. Em Java uma classe não pode extender
> mais de uma classe ao mesmo tempo.

> A resposta completa é: não. Em Java uma classe não pode extender
> mais de uma classe ao mesmo tempo. Porém, uma classe pode 
> implementar `implements` mais de uma interface ao mesmo tempo.

> Uma interface `extends` outra interface. E uma interface pode
> herdar quantas interfaces for necessário.

![Interface VS. Abstract Class](/InterfaceVSabstractClass.png)

---

## Exceptions em JAVA
É a forma de sinalizar que algo excepcional/anormal aconteceu 
durante a execução. Em vez de retornar um código de erro como no C,
o Java interrompe o fluxo e "lança" (`throw`) um objeto que descreve
o problema.

Esse objeto sobe na pilha de chamada até alguém tratá-lo.

```
Throwable
├── Error                → problemas graves da JVM (não tratamos)  
└── Exception            → situações que o programa pode tratar
    ├── RuntimeException → erros de lógica/programação (unchecked)
    └── (demais)         → erros previsíveis (checked)
```

#### Tratamentos de exceção em Java

- Não tratar erros fazem a execução do programa terminar.
- **Tratar erros:** permitem que o programa execute uma determinada
lógica caso o erro ocorra.
- **Tratar erros:** permitem que o programa continue a execução.

### Syntaxe base
```
int[] array = new int[4];
try {
    System.out.println("Antes da exceção...");

    array[4] = 1; // Código que, ao executado, pode throw alguma exception

    System.out.println("Não será executado...");
} catch (Exception e) {
    System.out.println("Não pode acessar este índice..."); // só executa se o escopo do try throw alguma exception
} finally {
    for (int i = 1; i < array.length; i++) { // Código que SEMPRE executa. Independente do que aconteca
        array[i] = 42;
    }
}
```

#### Tratamento de várias exceptions em Java
```
try {
    // Bloco que é monitorado para erros
} catch {
    // Tratamento do erro 1
} catch {
    // Tratamento do erro 2
} catch {
    // Tratamento do erro 3
} ... {
    // ...
} finally {
    // Código que roda sempre, independente das exceptions
    // Só não roda caso o programa encerre dentro de algum catch
    // ex: System.exit(status);
}
```

#### Diretivas do Try, Catch e Finally.

- TRY: é onde o código que queremos executar vai estar.
- CATCH: é onde definimos quais serão as exceptions tratadas.
Ou seja, é responsável por capturar e lidar com os erros encontrados
- FINALLY: é o código que sempre vai rodar, independente do que
aconteça. Muito usado em casos onde lidamos com arquivos. Fechamos
esse recurso dentro do finally.

![Tipos de Exceptions](/Exceptions.png)

---

## Constantes VS. ENUM
Em termos básicos, um `enum` representa um grupo de constantes
nomeadas e fixas - coisas que sabemos de antemão que não vão
mudar: dias da semana, naipes de uma carta, status de um pedido.

Fazer esses objetos que não mudam com constantes `public static final`
gera problemas de type-safety. Algo que não ocorre com o `enum`.

O `enum` em Java é praticamente uma Classe. Um ENUM pode ter atributos
construtores e métodos. E cada constante é um objeto.

```
enum Planeta {
    TERRA(5.976e24, 6.37814e6),   // cada constante chama o construtor
    MARTE(6.421e23, 3.3972e6);

    private final double massa;
    private final double raio;

    // construtor (sempre privado — você não instancia enum com 'new')
    Planeta(double massa, double raio) {
        this.massa = massa;
        this.raio = raio;
    }

    public double gravidade() {
        return 6.67300E-11 * massa / (raio * raio);
    }
}
```

#### Quando usar?
Sempre que tivermos um conjunto fixo e conhecido de opções:
status `(ATIVO, INATIVO, PENDENTE)`, tipos, categorias, níveis...

Basicamente, se os valores são limitados e não mudam em RUNTIME,
`enum` é quase sempre melhor que `String` ou `int` soltos.

![Características do ENUM.](/Enum.png)

### Métodos Values() e ValueOf() do ENUM.

- Values(): Retorna um array com todos as constantes ENUM 
declaradas em um Enum na ordem que foram declaradas. Cada 
chamada de `.values()` cria um novo array na memória.
- ValueOf(): Retorna o Enum que tenha o nome exato como passado
por parâmetro. Caso o nome não bata com os valores, lança uma
exception. Importante usar o try/catch ao usar esse método.
ELE NÃO RETORNA NULL...

---

## Wrapper Classes
As classes Wrappers são a ponte entre o mundo dos tipos primitivos
e o mundo dos Objetos em Java. Então, temos a representação em objeto
de todos os tipos primitivos a partir das classes Wrappers.

- int -> Integer
- double -> Double
- boolean -> Boolean
- char -> Character
- ...

Elas são importantes principalmente quando usamos as Java Collections.
Pois essas classes das Collections, que são as DSA em Java, não usam
tipos primitivos e sim Classes. Dessa forma, precisamos usar as Wrappers.

### Autoboxing e Unboxing
É o processo de equivalência entre o tipo primitivo e a classe Wrapper.

```
Integer age = 42;
int myAge = age;

// Funciona graças ao Autoboxing/Unboxing

Integer obj = 10;   // autoboxing: int → Integer (automático)
int valor = obj;    // unboxing:   Integer → int (automático)
```

### Objetos podem ser NULL
Uma variável de tipo primitivo NUNCA pode ser null. Já um Objeto
sim.

```
Integer obj = null;
int valor = obj;   // NullPointerException! (tenta fazer unboxing de null)
```

Isso gera uma "armadilha" do Unboxing.

### Comparação com `==` ou `.equals()`
Pelo fato das Wrappers gerarem um Objeto, ao compararmos dois Objetos
usando o `==`, estamos comparando suas referências, não seus valores.

Então, precisamos comparar usando sempre o método `.equals()`

```
Integer a = 1000;
Integer b = 1000;
System.out.println(a == b);        // false! (objetos diferentes)
System.out.println(a.equals(b));   // true  (compara o valor)
```

### Quando usar cada um
- Primitivo → o padrão para variáveis locais, loops, cálculos. 
- Mais leve e direto.
Wrapper → quando precisa de objeto: coleções, generics, ou 
quando o valor pode legitimamente ser null 
(ex: um campo de banco que pode não ter valor).

![Classes Wrappers](/WrapperClasses.png)

---

## Passagem por valor e por referência.
Em java, diferente de C, não temos ponteiros. Mesmo assim o
funcionamento de referência são iguais. Isto é, quando passamos
uma variável de tipo primitivo, é por valor. Então o escopo da 
função recebe uma cópia do valor original. A variável original
não sofre alteração caso a variável do escopo da função seja
alterada.

Já quando trabalhamos com Classes, Enums, Arrays e etc... Nós
passamos por referência. Dessa forma temos uma nova variável que
possui a referência do objeto original. Então precisamos tomar
cuidado, pois se alterarmos o objeto dentro dessa nova função,
alteramos o objeto em si.

## Classes Internas, Externas, Locais e Anônimas em Java

| Tipo | Onde é declarada | Tem nome? | Caso de uso típico |
|---|---|---|---|
| **Externa** (top-level) | No arquivo, top-level | Sim | Classe comum do dia a dia |
| **Nested estática** | Dentro da classe, com `static` | Sim | Agrupar classe associada, sem precisar da instância |
| **Inner** (não-estática) | Dentro da classe, sem `static` | Sim | Colaborar de perto com o estado da externa |
| **Local** | Dentro de um método | Sim | Auxiliar usada só naquele método |
| **Anônima** | Inline, na criação | Não | Implementar interface/classe pontualmente |

### Pontos-chave

- **Nested estática x Inner:** a nested estática **não** precisa de uma instância da externa e **não** acessa seus atributos de instância (`new Externa.Nested()`). A inner **precisa** de uma instância e **acessa** os atributos da externa, inclusive privados (`externa.new Inner()`).
- **Local:** só existe dentro do método onde foi declarada; pode acessar variáveis locais *effectively final*.
- **Anônima:** classe sem nome, declarada e instanciada de uma vez, para implementar uma interface ou estender uma classe na hora. É o mesmo mecanismo das constantes de enum com corpo `{ }`.
- **Lambda:** versão encurtada de uma classe anônima quando a interface tem só um método (interface funcional).
