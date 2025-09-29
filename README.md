
# 🐾 Sistema de Gestão de Clínica Veterinária

Projeto acadêmico da disciplina **Arquitetura de Software** (Prof. Valdemir S. Silva).

Aplicação orientada a objetos em  **Java 11** , seguindo os princípios **SOLID** e utilizando **UML** para modelagem.

---

## 📌 Objetivo

Desenvolver um sistema que permita o gerenciamento de uma clínica veterinária, incluindo:

* Cadastro de clientes e animais
* Agendamento de consultas e exames
* Registro de atendimentos e prescrições
* Controle de vacinas e histórico médico
* Emissão de relatórios financeiros e operacionais

---

## 🧩 Princípios SOLID

Cada grupo aplicou um dos princípios SOLID.

➡️ Nosso grupo ficou responsável pelo  **S – Single Responsibility Principle (SRP)** .

✔ Cada classe possui  **apenas uma responsabilidade** .

Exemplo:

* `Cliente` → apenas dados do cliente
* `Animal` → apenas dados do animal
* `Relatorio` → apenas geração de relatórios
* `AuthService` → apenas autenticação

---

## 📂 Estrutura do Projeto

<pre class="overflow-visible!" data-start="1192" data-end="1689"><div class="contain-inline-size rounded-2xl relative bg-token-sidebar-surface-primary"><div class="sticky top-9"><div class="absolute end-0 bottom-0 flex h-9 items-center pe-2"><div class="bg-token-bg-elevated-secondary text-token-text-secondary flex items-center gap-4 rounded-sm px-2 font-sans text-xs"></div></div></div><div class="overflow-y-auto p-4" dir="ltr"><code class="whitespace-pre!"><span><span>src</span><span>/
 ├── </span><span>Main</span><span>.java</span><span>
 ├── models/
 │    Cliente</span><span>.java</span><span>
 │    Endereco</span><span>.java</span><span>
 │    Animal</span><span>.java</span><span>
 │    Veterinario</span><span>.java</span><span>
 │    Usuario</span><span>.java</span><span>
 │    Consulta</span><span>.java</span><span>
 │    Atendimento</span><span>.java</span><span>
 │    Prescricao</span><span>.java</span><span>
 │    Vacina</span><span>.java</span><span>
 │    Relatorio</span><span>.java</span><span>
 │    Servico</span><span>.java</span><span>
 │    Venda</span><span>.java</span><span>
 │    Pagamento</span><span>.java</span><span>
 │    MeioDePagamento</span><span>.java</span><span>
 │    Estoque</span><span>.java</span><span>
 │    Notificacao</span><span>.java</span><span>
 ├── services/
 │    AuthService</span><span>.java</span><span>
 │    NotificacaoService</span><span>.java</span><span>
 │    EstoqueService</span><span>.java</span><span>
 └── ports/
      NfeEmitter</span><span>.java</span><span>
</span></span></code></div></div></pre>

---

## 🚀 Tecnologias

* **Java 11 (OpenJDK)**
* **VS Code** (pode ser usado no NetBeans 14 também)
* **UML** (modelagem de domínio, casos de uso e classes)

---

## ▶️ Como executar

1. Certifique-se de ter o **Java 11** instalado:
   <pre class="overflow-visible!" data-start="1932" data-end="1963"><div class="contain-inline-size rounded-2xl relative bg-token-sidebar-surface-primary"><div class="sticky top-9"><div class="absolute end-0 bottom-0 flex h-9 items-center pe-2"><div class="bg-token-bg-elevated-secondary text-token-text-secondary flex items-center gap-4 rounded-sm px-2 font-sans text-xs"></div></div></div><div class="overflow-y-auto p-4" dir="ltr"><code class="whitespace-pre! language-bash"><span><span>java -version
   </span></span></code></div></div></pre>
2. Abra o projeto no **VS Code** ou  **NetBeans** .
3. Compile e execute `Main.java`.

Saída esperada (exemplo simplificado):

<pre class="overflow-visible!" data-start="2092" data-end="2380"><div class="contain-inline-size rounded-2xl relative bg-token-sidebar-surface-primary"><div class="sticky top-9"><div class="absolute end-0 bottom-0 flex h-9 items-center pe-2"><div class="bg-token-bg-elevated-secondary text-token-text-secondary flex items-center gap-4 rounded-sm px-2 font-sans text-xs"></div></div></div><div class="overflow-y-auto p-4" dir="ltr"><code class="whitespace-pre!"><span><span>Autenticação: true</span><span>
</span><span>Cliente: Elias</span><span>
</span><span>Animal: Rex</span><span>
</span><span>Veterinário: Dr. João</span><span>
</span><span>Prescrição: Vermífugo 1x ao mês</span><span>
Vacina aplicada: Raiva
</span><span>Relatório: Receita mensal R$ 5.000</span><span>
</span><span>Venda: Consulta clínica - Elias</span><span>
</span><span>Pagamento: 150.00 via PIX</span><span>
Estoque restante de vacinas: 9
Notificação enviada via: WHATSAPP
</span></span></code></div></div></pre>

---

## 📊 Diagramas UML

* **Modelo de Domínio** : entidades `Cliente`, `Animal`, `Consulta`, `Veterinário`, etc.
* **Diagrama de Caso de Uso** : atores `Cliente`, `Recepcionista`, `Veterinário` e funcionalidades (agendar, consultar, vacinar).
* **Diagrama de Classes** : estrutura do código com atributos, métodos e relacionamentos.

*(Inserir imagens dos diagramas aqui se forem exportadas do draw.io ou plantUML)*

---

## 👥 Integrantes

* Italo Gustavo Matias dos Santos
* Eduardo Borges de Carvalho
* José Guilherme Ferreira dos Santos
* Kaua Alves Guerreiro
* Elias Silva Garcia Junior
* Enzo Rocha Oliveira
