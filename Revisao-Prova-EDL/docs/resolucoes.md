# Gabarito de estudo — Árvores e Heap

## Questões práticas de árvores (AVA)

### 1. Escolha de uma versão compatível

Leia a quantidade de operações e processe PUBLICAR, RETIRAR e INSTALAR. A instalação escolhe a maior versão ativa menor ou igual ao limite; se não existir, imprime INCOMPATIVEL. Não remove a versão. Duplicata e retirada ausente não modificam o catálogo.

- Estrutura: ArvoreBinaria, método procuraVersao (piso).
- Aplicação: VersionadorAPP.
- Exemplo: limite 18 com 12 e 20 retorna 12. Acrescentando 16, retorna 16. Retirando 16, retorna 12. Limite 5 retorna INCOMPATIVEL.
- Custo por operação: O(h+1), h é a altura.

### 2. Ajuste de uma peça de reposição

Leia MODELO m, DESCONTINUAR m e AJUSTAR x até FIM. Para cada ajuste, escolha a menor distância absoluta; no empate, a menor medida. Se vazio, SEM_MODELO. A consulta não retira nada.

- Estrutura: ArvoreBinaria, métodos procuraVersao, teto e maisProximo.
- Aplicação: OficinaAPP.
- Modelos 10 e 20, ajuste 15: empate, retorna 10. Com 14 adicionado, ajuste 15 retorna 14. Retirando 14, ajuste 19 retorna 20.
- Custo por operação: O(h+1). Use long para as diferenças de inteiros.

## Questões práticas de Heap (AVA)

### 1. Impressora de trabalhos rápidos

Leia N trabalhos, cada um com id e páginas; imprima os ids em ordem de menor quantidade de páginas, desempate pelo menor id. N=0 imprime VAZIA.

- Estrutura: Heap; modelo: Trabalho; aplicação: ImpressoraAPP.
- Comparador: páginas crescentes, id crescente; offer em todos e poll até esvaziar.
- Exemplo: (40,12), (10,4), (30,4), (20,8) saem 10, 30, 20, 40.
- Custo O(N log N), espaço O(N).

### 2. Seleção de bolsas de monitoria

Leia N K e os N pares id/nota. Imprima os K ids com maiores notas; em empate, menor id.

- Estrutura: Heap; modelo: Candidato; aplicação: MonitoriaAPP.
- Comparador: nota decrescente, id crescente; offer em todos e exatamente K poll.
- Exemplo: N=5, K=3, candidatos (20,90), (10,90), (30,85), (40,95), (50,80): 40, 10, 20.
- Custo O(N log N + K log N), espaço O(N).

As entradas e saídas completas estão em [exemplos](../exemplos/).

## 10 exercícios de fixação — Livro de árvores binárias

1. **Folhas e nós internos da árvore de raiz 40:** folhas 10, 30, 50, 70; internos 40, 20, 60.
2. **Inserir 25:** 25 < 40, esquerda; 25 > 20, direita; 25 < 30, esquerda. Crie filho esquerdo de 30.
3. **Buscar 55:** 40 → 60 → 50 → null; não encontrado.
4. **Percursos da ABB inserindo 8, 3, 10, 1, 6:** PRE 8 3 1 6 10; EM 1 3 6 8 10; POS 1 6 3 10 8; largura 8 3 10 1 6.
5. **Remover 1, depois 3, depois 8:** retire folha 1; promova 6 (filho de 3); substitua raiz 8 pelo sucessor 10, com 6 à esquerda.
6. **Alturas da vazia e unitária:** -1 e 0 (contagem por arestas).
7. **Inserir 1 a 5 tem custo total logarítmico?** Não; cadeia de altura 4, inserção de n chaves crescentes custa O(n²).
8. **Raiz 40, esquerda 20, direita de 20 igual a 45:** 45 viola a restrição do ancestral 40.
9. **Fila após cada visita em largura:** inicial [8]; 8: [3,10]; 3: [10,1,6]; 10: [1,6]; 1: [6]; 6: [].
10. **Por que pós-ordem para soma?** Os filhos retornam suas somas antes do pai; soma = valor + esquerda + direita.

O exercício de inserção/percursos dos slides usa a mesma sequência da questão 4. Execute ArvoreRevisaoAPP para verificar percursos, altura e remoções.

## 11 exercícios de fixação — Livro de filas de prioridade

1. **Urgência maior e depois chegada: A(2), B(5), C(5):** B, C, A.
2. **[2,5,4,9,7] é min-heap?** Sim: cada pai é menor ou igual aos filhos.
3. **Inserir 1:** [2,5,4,9,7,1] → [2,5,1,9,7,4] → [1,5,2,9,7,4].
4. **Remover raiz de [1,3,2,7,5,4]:** retorna 1, move 4 para o topo, troca com filho direito 2; [2,3,4,7,5].
5. **Por que peek e poll podem retornar o mesmo?** peek consulta sem retirar; poll retira.
6. **Pai e filhos do índice 3:** pai 1, esquerda 7, direita 8 (se existirem).
7. **Duas maiores marcas de 6, 10, 3, 8:** 10 e 8. Min-heap de tamanho 2 descarta 3 e troca 6 por 8.
8. **Mudar prioridade dentro do heap:** pode violar a ordem entre pai e filhos sem reorganizar. Atualize fora da estrutura ou use versões.
9. **Raiz vs. id arbitrário:** O(1) contra O(n), sem índice auxiliar.
10. **Menor instante, menor id:** `Comparator.comparingLong(Evento::getInstante).thenComparingInt(Evento::getId)`, supondo acessores long e int.
11. **8,3,6 em mínimo/máximo:** mínimo 3,6,8; máximo 8,6,3. Muda somente o comparador, não offer.

## 3 exercícios dos slides de fila de prioridade

1. **Inserir 2 em [3,7,5,9]:** [3,7,5,9,2] → [3,2,5,9,7] → [2,3,5,9,7].
2. **poll em [2,4,3,8,6]:** retorna 2; [6,4,3,8] → [3,4,6,8].
3. **Vestibular, maior nota e menor id:** mesmo comparador de MonitoriaAPP (nota decrescente e id crescente).

## Exemplos adicionais da apostila

- EquipamentosAPP: insere registros de código/descrição, busca e lista em ordem; estrutura ArvoreEquipamentos.
- CaminhoAPP: verifica a existência de caminho da raiz até uma folha cuja soma é a meta; estrutura ArvoreCaminhos.
- HeapRevisaoAPP: consulta e retirada de mínimo/máximo, seleção das duas maiores marcas.
- UniaoAPP: retira os dois menores arquivos e reinsere a soma; 2+3=5, 4+5=9, 6+9=15, custo total 29.

## Consulta rápida

- ABB: esquerda menor, direita maior para toda a subárvore. Busca, inserção e remoção O(h+1); pior caso O(n). Percurso, contagem e altura O(n). Retorno da remoção deve atualizar a referência.
- Heap: árvore completa, raiz prioritária; pai (i-1)/2 (i>0), esq 2i+1, dir 2i+2. offer sobe, poll desce, peek não remove. offer/poll O(log n), peek O(1). Comparator negativo significa que a vem antes de b. O heap não é completamente ordenado.
