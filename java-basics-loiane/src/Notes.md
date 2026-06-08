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

