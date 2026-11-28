# Prompt: cartão emprestado e notificações do Santander

Quero implementar no DT Money um controle de compras feitas para outras pessoas com meu cartão de crédito Santander. Meu cartão vence no dia 10.

Abaixo está uma notificação real de compra aprovada no crédito, que pode ter dados sensíveis ocultados:

```text
COLE A NOTIFICAÇÃO AQUI
```

Analise o formato real da notificação e o funcionamento atual do aplicativo antes de implementar. Quando houver evidência suficiente, capture os dados disponíveis, como valor, estabelecimento e data, e permita que eu indique se a compra foi feita para outra pessoa e escolha quem é essa pessoa e a fatura. Não presuma que a notificação identifica a pessoa. Mantenha uma alternativa manual quando os dados forem insuficientes ou a captura não estiver disponível.

O controle deve permitir acompanhar quanto cada pessoa deve por fatura, registrar pagamentos integrais ou parciais e mostrar o saldo pendente. Ao receber um Pix, sugira associá-lo a uma dívida em aberto usando as informações disponíveis, como pessoa, valor e proximidade do vencimento; peça confirmação, pois esses sinais não provam a finalidade da transferência. Mantenha separadas as transferências comuns e os empréstimos em dinheiro.

Considere compras parceladas, estornos, notificações repetidas e pagamentos que cubram mais de uma compra. Evite duplicar lançamentos e contabilizar a fatura e suas compras individuais como despesas duas vezes. Preserve o funcionamento offline e a sincronização existente. Verifique com testes apropriados e explique eventuais limitações.
