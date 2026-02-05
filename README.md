# Projeto Campo Minado
![Java 13](https://img.shields.io/badge/Java-13-brightgreen.svg?logo=oracle&logoColor=white&style=flat-square)

# 🎯Objetivo
Este projeto busca usar padrão observer para sinalizar as movimentações dos campos:
- Abrir
- Marcar
- Desmarcar
- Explodir

Para esta operação foi implementado a tabela do famoso jogo campo minado, onde 'marcar quantidade de minas ao redor' ou 'expandir se estiver livre' também são implementados

# ⚙️Logica do sistema
Para que o jogo possa ser finalizado com sucesso foi implementado:
- Criação de campo até a quantidade determinada na interface grafica Swing
- Observar se campos vizinhos estão seguros
- Marcar para evitar que campo seja aberto caso o jogador desconfie
- abrir quando seguro

Quando todos os campos seguros estiverem aberto o usuario recebe a mensagem de jogo bem sucedido, mas caso o contrario ao escolhar um campo minado ele perde automaticamente e tem a opção de reiniciar o jogo

# 🛠️Tecnologias:
- JavaSE 13
- JUnit-5 para teste do sistema

 # 📌Foco do Projeto
-  Desenvolver projeto com linguagem Java
-  Implementar padrão observer
-  Implementar interface grafica com Swing

# Projeto feito em aula ( COD3R)
O projeto foi desenvolvido atravéz da aula de Java completo pela Cod3r, com foco principal da aprendizagem pratica da linguagem e seus padrões e testes unitarios
link o gitHub do curso: https://github.com/cod3rcursos

