<div align="center">

# ☕ Estudos Java

**De eletricista de caminhões a desenvolvedor back-end Java.**
Diário de bordo da minha trilha de 24 semanas, um commit por dia. 🚛⚡

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/status-em_andamento-2ea44f?style=for-the-badge)

</div>

---

## 🎯 Sobre este repositório

Aqui ficam todos os exercícios da minha trilha de estudos em Java.
Os exemplos usam situações reais de **oficina de caminhões** (km, troca de óleo, consumo, serviços),
porque é o mundo que eu conheço por dentro.

## 🗺️ Progresso da trilha

| Semana | Tema | Status |
|:-:|---|:-:|
| 1 | Variáveis, tipos, operadores, Scanner, if/else, switch | ✅ |
| 2 | Laços (for, while), arrays e métodos | ✅ |
| 3 | POO: classes, objetos, construtores, `private`, getters e setters | ✅ |
| 4 | Herança, polimorfismo, interfaces + projeto cadastro de veículos | 🔜 |

## 📂 Como estudar por este repositório

Cada arquivo começa com um resumo da aula: o que é, pra que serve e como se escreve.
Depois vem o código comentado. Um bom jeito de revisar:

1. Leia o resumo no começo do arquivo.
2. Tente adivinhar o que vai aparecer na tela.
3. Rode e compare.
4. Mude um valor e rode de novo.

| Ordem | Arquivo | Tema | O que aprender |
|:-:|---|---|---|
| 1 | [`Main.java`](src/Main.java) | Variáveis e tipos | Guardar texto, número e sim/não, e mostrar na tela |
| 2 | [`Idade.java`](src/Idade.java) | Scanner | Ler o que a pessoa digita |
| 3 | [`Operadores.java`](src/Operadores.java) | Operadores | Fazer contas e comparações |
| 4 | [`Revisao.java`](src/Revisao.java) | if/else | Tomar decisões: a troca de óleo está atrasada? |
| 5 | [`Servicos.java`](src/Servicos.java) | switch | Montar um menu de opções |
| 6 | [`Laco.java`](src/Laco.java) | for e while | Repetir sem copiar linhas |
| 7 | [`Arrays.java`](src/Arrays.java) | Arrays | Guardar vários valores e somar todos |
| 8 | [`Metodos.java`](src/Metodos.java) | Métodos | Criar um serviço com nome e chamar quando precisar |
| 9 | [`Caminhao.java`](src/Caminhao.java) | Classe e objeto | Criar um molde e fabricar caminhões com ele |
| 10 | [`Veiculo.java`](src/Veiculo.java) | Construtor e `this` | Criar o objeto já preenchido, numa linha só |
| 11 | [`Frota.java`](src/Frota.java) | `private` | Trancar um campo e entender o erro de acesso |
| 12 | [`Garagem.java`](src/Garagem.java) | Getters e setters | Ler e mudar um campo trancado, com conferência |

### 📖 Resumo rápido

| Palavra | Pra que serve | Na oficina |
|---|---|---|
| variável | Guardar um valor com nome | Etiqueta na peça |
| `if` / `else` | Fazer uma coisa ou outra | Passou de 10 mil km? Troca o óleo |
| `switch` | Escolher entre opções fixas | Menu de serviços |
| `for` | Repetir um número certo de vezes | Revisar 3 caminhões |
| `while` | Repetir enquanto for verdade | Enquanto tiver combustível |
| array | Guardar vários valores em fila, a partir do 0 | Vagas do pátio |
| método | Dar nome a um serviço e reutilizar | Calcular o consumo |
| `return` | Entregar o resultado do método | O laudo que volta para o cliente |
| `void` | Método que só faz, não devolve nada | Dar um aviso |
| classe | Molde com os campos | Ficha de cadastro em branco |
| objeto (`new`) | Um exemplar feito do molde | Ficha preenchida |
| construtor | Criar o objeto já preenchido | Preencher a ficha na entrada |
| `this` | O campo deste objeto | A km **deste** caminhão |
| `private` | Só a própria classe acessa | Painel trancado |
| getter | Ler um campo trancado | Perguntar a km |
| setter | Mudar um campo, conferindo antes | Anotar a km nova, sem deixar voltar |

## ▶️ Como rodar

Requisito: **JDK 21**.

```bash
git clone https://github.com/LuanSantos26/estudos-java.git
cd estudos-java
java src/Revisao.java
```

Ou abra a pasta no **IntelliJ IDEA** e clique no ▶️ ao lado do `main`.

No `Caminhao.java`, no `Frota.java` e no `Garagem.java` há duas classes no mesmo arquivo.
Neles, use o ▶️ do IntelliJ na classe que tem o `main` (`Patio`, `Frota` e `Garagem`),
ou compile antes:

```bash
javac -encoding UTF-8 -d out src/Garagem.java
java -cp out Garagem
```

## 🧭 Próximos passos

- [x] Semana 3: Programação Orientada a Objetos
- [ ] Semana 4: herança, polimorfismo e interfaces
- [ ] Projeto 1: cadastro de veículos no console
- [ ] Projeto 2: ordens de serviço com testes (JUnit)
- [ ] API REST de ordens de serviço com Spring Boot

---

<div align="center">

Feito com ☕ e graxa por **[Luan Feitosa Santos](https://github.com/LuanSantos26)**

</div>
