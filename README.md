# Simulação de Conta Bancária por Linha de Comando

Este projeto em Java simula a criação de uma conta bancária por meio do terminal/console.  
O sistema solicita ao usuário as seguintes informações:

- **Número da conta** (`int`)
- **Nome da agência** (`String`)
- **Nome do cliente** (`String`)
- **Saldo inicial** (`BigDecimal`)

Após inserir todos os dados, o programa exibe a mensagem final formatada:

`Olá, [Nome Cliente]! Obrigado por criar uma conta em nosso banco. Sua agência é [Agencia], conta [Numero] seu saldo [Saldo] já está disponível para saque.`

A implementação utiliza a classe `Scanner` para entrada de dados e `BigDecimal` para manipulação precisa de valores monetários.
