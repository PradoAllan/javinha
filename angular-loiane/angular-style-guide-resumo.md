# Angular Style Guide — Resumo de Referência

> Baseado em: https://angular.dev/style-guide
> Convenções recomendadas pela equipe do Angular — não são obrigatórias para o código funcionar, mas mantêm consistência entre projetos.

---

## 1. Nomenclatura de arquivos

- Nomes de arquivo em **kebab-case** (hífen), nunca `camelCase`.
  - Componente `UserProfile` → arquivo `user-profile.ts`
- Testes seguem o mesmo nome + `.spec.ts`:
  - `user-profile.spec.ts`
- O nome do arquivo deve refletir a classe que ele contém.
  - Evite arquivos genéricos como `helpers.ts` ou `utils.ts`.
- TS, HTML e CSS do mesmo componente compartilham o nome base:
  - `user-profile.ts`, `user-profile.html`, `user-profile.css`

---

## 2. Estrutura de projeto

- Tudo relacionado à UI fica dentro de `src/`.
- O bootstrap da aplicação sempre em `main.ts`.
- **Organize por feature, não por tipo técnico.**
  - Evite pastas genéricas como `components/`, `services/`, `directives/`.
  - Prefira agrupar por domínio/funcionalidade:

```
src/
├─ movie-reel/
│  ├─ show-times/
│  │  ├─ film-calendar/
│  │  ├─ film-details/
│  ├─ reserve-tickets/
```

> 💡 Diferente da organização por camada comum em projetos Spring (`controller/`, `service/`, `repository/`). No Angular moderno, a recomendação é o oposto: organizar por domínio.

---

## 3. Injeção de dependência

Preferir a função `inject()` em vez de injeção via construtor.

```typescript
// ✅ Preferido (mais moderno)
export class UserProfile {
  private http = inject(HttpClient);
}

// ❌ Evitar
export class UserProfile {
  constructor(private http: HttpClient) {}
}
```

> 💡 Quem vem do Spring estranha isso no começo — lá, injeção via construtor é o padrão recomendado. No Angular moderno é o oposto: `inject()` ganha por ter melhor inferência de tipo e ficar mais legível com muitas dependências.

---

## 4. Convenções em componentes

| Prática | Motivo |
|---|---|
| Use `protected` em membros usados só no template | Não fazem parte da API pública do componente |
| Use `readonly` em `input()`, `model()`, `output()` | O Angular seta o valor; não deve ser sobrescrito |
| Prefira `[class]` / `[style]` a `NgClass` / `NgStyle` | Sintaxe mais simples e melhor performance |
| Nomeie handlers pelo que fazem, não pelo evento | Mais legível e menos genérico |
| Mantenha lifecycle hooks simples | Delegue lógica a métodos bem nomeados |
| Sempre implemente a interface do hook (`implements OnInit`) | Garante erro de compilação se o nome do método estiver errado |

**Exemplo — nomeando handlers:**

```html
<!-- ✅ Prefira -->
<button (click)="saveUserData()">Salvar</button>

<!-- ❌ Evite -->
<button (click)="handleClick()">Salvar</button>
```

---

## 5. Espírito geral do guia

- Templates simples: lógica complexa vai para o TS (geralmente via `computed()`).
- Componentes focados em apresentação.
- Em caso de conflito de estilo, priorize consistência dentro do mesmo arquivo.

---

## Notas pessoais / dúvidas

*(espaço para anotar exemplos próprios, dúvidas e comparações com Java/Spring conforme for estudando)*

-
-
-
