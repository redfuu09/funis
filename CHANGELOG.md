# Changelog — Funis

Todas as versões com jar preservado (1.0.0 → 1.0.1). Entradas reconstruídas
em 2026-12-19 a partir dos registros do projeto e da comparação arquivo a
arquivo entre os jars históricos. Hashes e tamanhos de cada jar em
[`inventario.csv`](inventario.csv).

## [1.0.1] — 2026-12-07
### Corrigido
- Os funis não mantinham a propriedade do funil vanilla de conectar/apontar
  para blocos. Passaram a usar os modelos oficiais do funil vanilla (bico
  para baixo/norte/sul/leste/oeste) com apenas as texturas de cada tier
  trocadas — novos modelos `*_hopper_side.json` e blockstates atualizados.
  Resultado elogiado pelo Davi.

## [1.0.0] — 2026-12-07
### Adicionado
- Primeira versão, no tema Celeste dos outros mods do Davi: ferro continua
  o funil vanilla; tiers novos Ouro, Diamante, Netherite e Celeste.
- Velocidades: Ouro 2 itens/4 ticks, Diamante 4/2, Netherite 8/1 e
  Celeste 64/1 (pack inteiro por tick).
- Crafts encadeados e caros: 7 blocos de ouro ao redor do funil de ferro;
  7 blocos de diamante ao redor do de Ouro; lingotes de netherite + beacon
  ao redor do de Diamante; 5 estrelas do Nether + élitro + blocos de
  netherite ao redor do de Netherite.
- Aba própria "Funis" no criativo, GUI de 5 slots, conquistas por tier,
  modelo 3D no criativo, drop ao quebrar e texturas nas cores das
  referências enviadas pelo Davi.
