# 🔁 Padrão Comportamental Iterator – Relatórios Financeiros

O **Iterator** é um padrão comportamental utilizado para **percorrer os elementos de uma coleção sequencialmente**, sem expor sua estrutura interna.  
Sua função é **encapsular a lógica de navegação**, permitindo que o cliente itere os itens de forma uniforme e independente da implementação da coleção.

---

## 📘 Visão Geral do Padrão Iterator

O Iterator separa:

- **A lógica de percorrer** a coleção  
- **A lógica de armazenar** os elementos  

Dessa forma, o cliente não precisa saber se os dados estão em uma lista, array, árvore ou outro tipo de estrutura.  
Ele apenas utiliza o iterador de maneira padronizada.

✔ Evita exposição da estrutura interna  
✔ Unifica a iteração de diferentes coleções  
✔ Facilita a criação de coleções customizadas  
✔ Diminui acoplamento entre cliente e armazenamento  

---

## 🧱 Como foi aplicado no projeto de Relatório Financeiro

Implementamos uma coleção chamada **RelatoriosFinanceiros**, que mantém vários objetos `RelatorioFinanceiro`.  
Para percorrer esses relatórios sem revelar internamente como são armazenados, o projeto utiliza um **Iterator** dedicado: `IteratorRelatoriosLista`.

---

## ⭐ Benefícios do Iterator no Projeto

Encapsulamento total da coleção interna
- O cliente não sabe, e não precisa saber, que os relatórios estão em uma List.

Fácil reutilização
- Qualquer parte do sistema pode iterar sem duplicar lógica.

- Flexibilidade futura
Podemos trocar ArrayList por:
- LinkedList
- HashSet
- Arquivos
- Banco de dados
- Estruturas personalizadas

…sem alterar o código cliente.

- Coesão e SRP
A coleção apenas armazena relatórios.
O iterador apenas percorre relatórios.

---

## 🧠 Quando usar o Iterator

Use o Iterator quando:
- Quer percorrer uma coleção sem expor sua estrutura interna
- Deseja múltiplas formas de navegar na mesma coleção
- Precisa padronizar a iteração entre diferentes coleções
- Quer separar responsabilidades (SRP)

Aplicações comuns:
- Listas, árvores, conjuntos
- Sistemas com múltiplas coleções de registros
- Processamento sequencial de dados
