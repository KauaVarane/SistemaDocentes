# Sistema de Docentes — FATEC ZL

## Como importar no Eclipse

1. Abra o Eclipse
2. File > New > Java Project > Nome: **SistemaDocentes**
3. Desmarque "Use default location" e aponte para esta pasta
4. Clique em Finish
5. Botão direito no projeto > Properties > Java Build Path
   - Verifique que a pasta `src` está como Source

## Estrutura do projeto (3 camadas)

```
src/
├── model/         # Entidades (Disciplina, Curso, Professor, Inscricao)
├── dao/           # Acesso a dados CSV (CsvUtil + DAOs)
├── service/       # Regras de negócio (Services)
├── util/          # Estruturas de dados (Lista, Fila, Hash, MergeSort)
└── view/          # Telas Swing (TelaLogin, TelaMenu, CRUDs...)
```

## Login padrão
- Usuário: `funcionario`
- Senha: `1234`

## Ponto de entrada
`view.TelaLogin` — botão direito > Run As > Java Application

## Estruturas de dados implementadas
- **ListaEncadeada<T>**: usada em inserção, atualização, remoção e cascata
- **FilaEncadeada<T>**: usada nas consultas de disciplinas, cursos e professores
- **TabelaHash**: disciplinas com processos abertos (hash = chave do processo)
- **MergeSort**: ordena professores inscritos por pontuação (decrescente)
