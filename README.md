# 🧲 HopperFilter

Plugin para servidores **Paper** (atualmente Minecraft 1.21.8) que permite criar **funis com filtro de itens** usando apenas o **nome do funil**.  
Simples, leve e sem precisar de inventário dentro do funil para filtrar!

---

## ✨ Funcionalidade

Renomeando um funil com um ou mais filtros, ele **aceitará ou recusará automaticamente** a passagem de itens com base no nome (translation key) do item.

### 📌 Regras de filtragem

O nome do funil (custom name) define os filtros. O plugin aceita:

| Sintaxe no nome do funil | Significado                              | Exemplo                        |
|--------------------------|-------------------------------------------|--------------------------------|
| `*`                      | Aceita **todos os itens**                 | `*`                            |
| `*texto`                 | Aceita itens cujo nome **termina com** `texto` | `*log` aceita `oak_log`, `birch_log` |
| `texto*`                 | Aceita itens cujo nome **começa com** `texto` | `honey*` aceita `honey_bottle`       |
| `texto`                  | Aceita **exatamente** o nome do item      | `saddle` aceita apenas `saddle` |

### 🧩 Filtros múltiplos

Você pode usar **vários filtros separados por vírgula**, por exemplo:

oak*,honey*,saddle


Esse nome de funil aceitaria:
- `oak_log`
- `honey_bottle`
- `saddle`
- e qualquer outro item cujo nome comece com `oak` ou `honey`, ou seja exatamente `saddle`.

---

## 🧪 Exemplo prático

1. Usando uma bigorna, renomeio o funil com: `*log,*planks`
2. Coloque no mundo ou em baixo da linha de funis que deseja filtrar.
3. Agora ele **só aceitará a entrada de itens cujo nome termine com `log` ou `planks`**, como:
- `oak_log`
- `spruce_log`
- `birch_planks`

Qualquer outro item será **bloqueado automaticamente** e **não entrará no funil**.

---

## ⚙️ Como funciona

O plugin escuta dois eventos principais do Bukkit:

- `InventoryMoveItemEvent` – quando um item tenta ser movido para dentro do funil por outro container.
- `InventoryPickupItemEvent` – quando o funil tenta sugar um item do chão.

Em ambos os casos, ele:

1. Lê o nome customizado do funil.
2. Quebra esse nome em filtros separados por vírgula.
3. Compara com o nome interno (`translationKey`) do item.
4. Permite ou cancela a passagem com base nas regras de cima.

---

## 📦 Instalação

1. Compile o projeto com `./gradlew build`.
2. Pegue o `.jar` gerado em `build/libs/`.
3. Coloque o `.jar` na pasta `plugins` do seu servidor Paper.
4. Reinicie ou recarregue o servidor.

---

## 🧠 Observações técnicas

- O plugin usa a `translationKey()` dos itens (ex.: `item.minecraft.saddle` ou `block.minecraft.oak_log`) e extrai apenas a última parte (`saddle`, `oak_log`, etc.).
- É **case-insensitive** (não diferencia maiúsculas de minúsculas).
- Não depende de inventário interno do funil.
- Ideal para servidores que querem filtros fáceis sem necessidade de redstone avançado.

---

## 🧑‍💻 Autor

Plugin criado como projeto pessoal de aprendizado em Java e desenvolvimento de plugins para Minecraft Paper.

