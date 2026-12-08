# Relatorio de testes de unidade

# Cobertura Antes
![Cobertura antes](cobertura-1.png)

# Cobertura Depois
![Cobertura depois](cobertura-2.png)

No passo 3 do Exercício 5, ao comentar temporariamente os `assertEquals` e rodar `.\cobertura.ps1`, a cobertura de `Biblioteca` não mudou. Isso acontece porque a cobertura mede quais linhas e desvios do código foram executados, e não se os resultados foram verificados por asserções.
