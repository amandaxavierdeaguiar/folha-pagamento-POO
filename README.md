# Atividade: Modelo de Gestão de Empregados (Java)

Este repositório contém a resolução de uma atividade prática desenvolvida no curso **CET de Programação**. O foco principal é a aplicação de conceitos de Programação Orientada a Objetos (POO) utilizando a linguagem Java.

## 📋 Enunciado da Atividade

A atividade consiste na criação e evolução de um modelo de dados para empregados, dividida em quatro etapas:

1.  **Modelo Base:** Implementação da classe `Empregado` com os atributos `nome`, `departamento`, `horasTrabalhadasNoMes` e `salarioPorHora`. Inclui os métodos `mostraDados()` e `calculaSalarioMensal()`.
2.  **Gestão de Horas Extras:** Modificação da classe para suportar a distinção entre horas normais e horas extras, cada uma com o seu respetivo valor por hora.
3.  **Lógica de Bónus:** Adição do método `calculaSalarioMensalBonus()`, que concede um bónus de 10% sobre o salário total para empregados do departamento de **"Direção"**.
4.  **Interface de Dados:** Implementação de um método completo para exibir todos os dados do empregado de forma organizada.

---

### 1. Métodos de Acesso (Getters e Setters)
Seguindo o padrão de encapsulamento, cada atributo possui métodos para leitura e modificação:
* `getNome()` / `setNome(String)`
* `getDepartamento()` / `setDepartamento(String)`
* `getHorasTrabalhadas()` / `setHorasTrabalhadas(double)`
* `getHorasExtras()` / `setHorasExtras(double)`
* `getValorHora()` / `setValorHora(double)`
* `getValorHoraExtra()` / `setValorHoraExtra(double)`

---

### 2. Método `inserirDados`
Permite definir todos os atributos principais do funcionário de uma só vez.
* **Assinatura:** `public void inserirDados(String nome, String departamento, double horasT, double horasE, double vHora, double vHoraE)`

---

### 3. Método `mostrarDados`
Exibe no console as informações básicas de cadastro, sem realizar cálculos. É útil para uma verificação rápida dos atributos do objeto.

---

### 4. Métodos de Cálculo Financeiro
Estes métodos realizam o processamento dos valores monetários:

* **`salarioBase()`**: 
    Calcula o montante referente às horas normais.
    * *Lógica:* `horasTrabalhadas * valorHora`
* **`salarioExtras()`**: 
    Calcula o montante referente às horas suplementares.
    * *Lógica:* `horasExtras * valorHoraExtra`
* **`calculaSalarioMensalBonus(String departamento)`**: 
    Recebe um departamento e verifica se o colaborador tem direito a bónus.
    * Se o departamento for **"Direção"**, define o atributo `bonus` como `true` e retorna 10% do salário base.
    * Caso contrário, informa que não há direito a bónus.

---

### 5. Método `folhaPagamento`
Este é o método principal de saída. Ele consolida todos os cálculos e apresenta o relatório final.

**Fluxo de Execução:**
1. Imprime os dados de identificação e valores unitários.
2. Exibe o subtotal do salário base e o valor das horas extras.
3. **Lógica de Decisão:**
    * **Com Bónus:** Se o atributo `bonus` for verdadeiro, calcula a soma total incluindo o valor do método `calculaSalarioMensalBonus` e exibe a mensagem de bónus aplicado.
    * **Sem Bónus:** Exibe apenas a soma do salário base com as horas extras.

---
*Este projeto foi realizado para fins académicos no âmbito do curso CET de Programação.*