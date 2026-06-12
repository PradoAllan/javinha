# Gerenciamento de Memória e Recursos em Java

## Memória x Recursos do SO

Em Java, é importante separar dois tipos de "liberação". O Garbage Collector resolve apenas um deles.

| O que vaza | Quem cuida em Java | Equivalente em C |
|---|---|---|
| **Memória** (o objeto Java em si) | Garbage Collector — automático | `malloc` / `free` |
| **Recurso do SO** (file descriptor, socket, lock, conexão) | **Você** — precisa fechar explicitamente | `open` / `close` |

> O GC libera a memória do objeto Java, mas **não garante quando** vai liberar o recurso do sistema operacional por trás dele (ex: o file descriptor). Esse recurso é finito e precisa ser devolvido na mão.

---

## Destrutores

| Conceito | Situação em Java |
|---|---|
| Destrutor estilo C++ (`~Classe()`) | **Não existe** |
| `finalize()` | Descontinuado (deprecated desde o Java 9) — **não usar** |
| Limpeza de memória | Feita automaticamente pelo **Garbage Collector** |
| Limpeza de recursos externos | Feita com **try-with-resources** + `AutoCloseable` |

---

## Como liberar recursos externos

| Abordagem | Garante o fechamento? | Observação |
|---|---|---|
| `close()` manual | Não | Se ocorrer exceção antes, o recurso vaza |
| `try / finally` | Sim | Jeito antigo, verboso |
| **try-with-resources** | Sim | Jeito moderno e recomendado |

### Exemplo (try-with-resources)

```java
try (FileInputStream fis = new FileInputStream("arquivo.txt")) {
    // ... usa o fis ...
} // close() chamado automaticamente, com ou sem exceção
```

Qualquer objeto que implemente `AutoCloseable` tem seu `close()` chamado ao sair do bloco.

---

## Comparação com Python

| Python | Java | Propósito |
|---|---|---|
| `__del__` | `finalize()` (obsoleto) | Limpeza no GC — evitado em ambos |
| `with` / context manager | `try-with-resources` | Liberação garantida de recursos |
| `__enter__` / `__exit__` | `AutoCloseable.close()` | Define o que fechar |

---

## Resumo mental

- **Memória** → o GC faz o `free` por você. Esqueça.
- **Recursos do SO** (arquivos, sockets, conexões) → continua sua responsabilidade, como em C.
- Use **try-with-resources** para garantir o `close` sem precisar lembrar dele em todos os caminhos de saída.
