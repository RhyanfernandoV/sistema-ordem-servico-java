Sistema de Ordem de Serviço (Assistência Técnica)

Projeto em Java que simula o controle de ordens de serviço de uma assistência técnica de celulares e notebooks. Desenvolvido como projeto individual da disciplina de Programação Orientada a Objetos (Engenharia de Software, Unileste).

 O que o sistema faz
 

- Registra ordens de serviço de conserto de celular e de notebook
- Calcula o custo de cada serviço (peça + mão de obra)
- Emite um diagnóstico para cada tipo de aparelho
- Rejeita entradas inválidas

 Conceitos de POO aplicados

- **Classe abstrata:** `OrdemServico` reúne o que é comum a todo serviço
- **Herança:** `ConsertoCelular` e `ConsertoNotebook` estendem `OrdemServico`
- **Interface:** `Diagnosticavel` define o contrato do diagnóstico
- **Polimorfismo:** cada tipo de conserto calcula o custo à sua maneira (`@Override`)

 Tecnologias

- Java
- NetBeans

 Como executar

Abra o projeto no NetBeans e execute a classe `Main`.
