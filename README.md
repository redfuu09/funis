<div align="center">

# 🌀 Funis

### Funis em tiers — do ouro ao Celeste, cada vez mais rápidos

Mod para **Minecraft 26.3 (Fabric)** · Java 25

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62B47A?style=for-the-badge)
![Fabric](https://img.shields.io/badge/Fabric_Loader-%E2%89%A5_0.20.1-DBD0B4?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge)

**Criação e direção: Davi** · **Desenvolvimento com Muse (IA da Meta)**

</div>

---

## O que é

O funil de ferro continua sendo o vanilla. Acima dele, quatro tiers novos —
**Ouro, Diamante, Netherite e Celeste** — cada um muito mais rápido que o
anterior, com craft encadeado e caro para justificar: o funil de um tier é
o ingrediente central do próximo. No topo, o **Funil Celeste** move um pack
inteiro (64 itens) por tick.

Todos se comportam como funil de verdade: apontam e conectam para baixo e
para os lados igual ao vanilla, têm GUI própria de 5 slots, aba própria no
criativo ("Funis"), conquistas por tier e dropam ao quebrar.

## ⚡ Velocidades

| Tier | Itens por transferência | Intervalo | Comparado ao vanilla* |
| --- | ---: | ---: | ---: |
| Ferro (vanilla) | 1 | 8 ticks | 1× |
| 🥇 Ouro | 2 | 4 ticks | 4× |
| 💎 Diamante | 4 | 2 ticks | 16× |
| 🔥 Netherite | 8 | 1 tick | 64× |
| ✨ Celeste | 64 (pack inteiro) | 1 tick | 512× |

\* Itens por tick relativos ao funil vanilla (1 item / 8 ticks).

## 🔨 Crafts (encadeados)

- **Ouro** — 7 blocos de ouro ao redor do funil de ferro (vanilla).
- **Diamante** — 7 blocos de diamante ao redor do Funil de Ouro.
- **Netherite** — 6 lingotes de netherite + beacon ao redor do Funil de
  Diamante.
- **Celeste** — 5 estrelas do Nether + élitro + 2 blocos de netherite ao
  redor do Funil de Netherite.

## 📦 Instalação (jogador)

| Dependência | Versão |
| --- | --- |
| Minecraft | **26.3** |
| Fabric Loader | **≥ 0.20.1** |
| Fabric API | **≥ 0.168.0+26.3** |
| Java | **≥ 25** |

Baixe o jar da versão mais recente em *Releases* e coloque na pasta `mods`.
Faça backup do mundo antes de atualizar de versão.

## 🛠️ Desenvolvimento

- Código-fonte em `src/` (Java + recursos JSON), versão atual **1.0.1**.
- Histórico de versões em [`CHANGELOG.md`](CHANGELOG.md) e inventário de
  arquivos/jars em [`inventario.csv`](inventario.csv).
- **Pendências conhecidas:** as texturas PNG ainda não estão neste
  repositório (o envio atual só aceita texto — elas estão inventariadas no
  CSV para upload manual) e ainda não há Gradle Wrapper/`build.gradle`
  versionado, então compilar do zero a partir de um clone limpo ainda não é
  possível.

## 📜 Licença

O `fabric.mod.json` declara **MIT**, mas o arquivo `LICENSE` ainda não foi
adicionado — pendência registrada, sem inventar licença nova.

---

*Projeto do Davi, desenvolvido com Muse (IA da Meta). Direção, ideias e
aprovações: Davi. Código e documentação: Muse, sob direção dele.*
