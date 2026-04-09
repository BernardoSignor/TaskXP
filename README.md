# TaskXP
Alunos: Bernardo Signor , Vinicius Mezzomo
TaskXP é um aplicativo Android de produtividade gamificada, desenvolvido com o objetivo de auxiliar na organização de tarefas e no acompanhamento da evolução do usuário por meio de um sistema de XP e níveis.

Funcionalidades

- Login simples para acesso ao sistema
- Cadastro de tarefas
- Edição de tarefas
- Exclusão de tarefas
- Marcar tarefas como concluídas ou pendentes
- Listagem de tarefas com visual personalizado
- Sistema de XP baseado nas tarefas concluídas
- Cálculo de nível do usuário
- Tela de perfil com resumo de produtividade
- Uso de Fragments na tela principal

Tecnologias utilizadas

- Kotlin
- Android Studio
- Room Database (persistência local)
- Fragments
- Activities
- ListView com Adapter customizado

Estrutura do projeto

- `ui.login` → Tela de login
- `ui.main` → Tela principal
- `ui.main.fragments` → Fragments (Início e Sobre)
- `ui.task` → Tarefas (lista, formulário, adapter)
- `ui.profile` → Perfil do usuário
- `data.model` → Entidade Task
- `data.database` → Room (DAO e Database)

Sistema de pontuação

O sistema de XP funciona com base nas tarefas concluídas:

- Tarefas fáceis → 10 XP
- Tarefas médias → 20 XP
- Tarefas difíceis → 30 XP

Níveis:

- Nível 1 → até 49 XP
- Nível 2 → 50 XP
- Nível 3 → 100 XP
- Nível 4 → 200 XP

Login usual para testes:

Usuário: 123@upf.br
Senha: 123@upf.br
