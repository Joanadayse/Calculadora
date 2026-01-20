## 🧮 Calculadora em Java
Este projeto é uma calculadora de linha de comando desenvolvida em Java.
Ela permite ao usuário escolher diferentes operações matemáticas e aplicar sobre uma lista de números informados.

🚀 Funcionalidades
- Soma (SUM)
- Subtração (SUBTRACTION)
- Multiplicação (MULTIPLICATION)
- Divisão (DIVISION) – com tratamento de divisão por zero
- Média (AVERAGE)
- Potência (POWER) – calcula base ^ expoente

📂 Estrutura do Projeto

Calculadora/
````
├── src/
│   ├── Main.java          # Classe principal (interação com usuário)
│   └── br/com/dio/calc/
│       ├── Operation.java # Enum com as operações matemáticas
│       └── Calc.java      # Interface funcional para execução das operações
````

🖥️ Como Executar
- Clone o repositório ou baixe os arquivos.
- Compile os arquivos Java:
javac -d out src/br/com/dio/calc/*.java src/Main.java
- Execute o programa:
java -cp out Main



Exemplo de Uso -> 
Escolha a operação:
1 = Soma
2 = Subtração
3 = Multiplicação
4 = Divisão
5 = Média
6 = Potência


-Usuário escolhe 3 (Multiplicação).
-Digita os números: 2,3,4.
Saída:
-O resultado da operação Multiplicação é 24



# Tratamento de Erros
- Divisão por zero → lança ArithmeticException com mensagem clara.
- Potência → exige dois números (base e expoente).
- Entrada inválida → vírgulas extras ou valores não numéricos são ignorados ou geram erro amigável.

🛠️ Tecnologias Utilizadas
- Java 21
- Paradigma funcional com Streams e Lambda Expressions
- Enum para organizar operações matemáticas
