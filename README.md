# Sistema de Chamados de Suporte Tecnico

Projeto de estudo/portfolio: um sistema de chamados de suporte tecnico construido para demonstrar
Orientacao a Objetos, SOLID, Design Patterns e abstracao de dados na pratica, alem de um fluxo
completo com Java/Spring Boot, MongoDB, React, testes unitarios e Docker.

## Stack

- **Backend**: Java 17, Spring Boot 3, Spring Security (JWT), Spring Data MongoDB
- **Frontend**: React 19 + TypeScript + Vite + React Router
- **Banco**: MongoDB
- **Testes**: JUnit 5 + Mockito (backend)
- **Infra**: Docker Compose (mongo + backend + frontend)

## Como rodar

### Com Docker Compose (recomendado)

```bash
cp .env.example .env
docker compose up --build
```

- Frontend: http://localhost:3000
- Backend/API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

### Localmente, sem Docker

Backend:

```bash
cd backend
mvn spring-boot:run
```

Requer um MongoDB rodando em `localhost:27017` (ajuste `SPRING_DATA_MONGODB_URI` em
`backend/src/main/resources/application.yml` se necessario).

Frontend:

```bash
cd frontend
npm install
npm run dev
```

### Rodando os testes do backend

```bash
cd backend
mvn test
```

## Arquitetura

O backend segue uma arquitetura em camadas (estilo hexagonal), com a regra de dependencia
sempre apontando para dentro:

```
infrastructure (web/controllers, persistence/Mongo, security/JWT)
      -> application (services, casos de uso, eventos)
            -> domain (entidades, value objects, portas de repositorio, regras de negocio)
```

O pacote `domain` nao depende de Spring nem de Mongo - por isso as regras de negocio sao
testadas com JUnit + Mockito puro, sem subir contexto Spring nem banco.

## Design patterns aplicados

| Pattern | Onde | Motivacao |
|---|---|---|
| **State** | `domain/ticket/state/*` | Transicoes de status do chamado (aberto -> em andamento -> resolvido -> fechado) tem regras de quem pode fazer o que. `Ticket.start/resolve/reopen/close` delegam para o estado atual em vez de um `if/switch` crescente. |
| **Strategy** | `domain/sla/SlaPolicy` + `infrastructure/sla/PriorityBasedSlaPolicy` | O prazo de SLA varia por prioridade e podia variar por outros criterios no futuro - isolado da logica do service. |
| **Factory** | `domain/notification/NotificationFactory` | Centraliza como a mensagem de cada tipo de notificacao e montada, evitando duplicar formatacao de texto pelos listeners. |
| **Observer** | `application/event/*` (`TicketEventPublisher` + listeners) | Mudanca de status ou novo comentario dispara eventos de dominio; listeners desacoplados criam notificacoes e registram o historico, sem que `TicketServiceImpl` precise saber que eles existem. |
| **Repository / Ports & Adapters** | `domain/*/*Repository.java` (porta) + `infrastructure/persistence/mongo/adapter/*` (adapter) | Abstracao de dados: o dominio nunca conhece Mongo. `TicketServiceImplTest` mocka a interface pura, sem subir banco. |
| **DTO / Mapper** | `infrastructure/web/dto/*` + mappers manuais | Separa a API do dominio - os controllers nunca expoe entidades de dominio diretamente. |

Patterns descartados conscientemente (para nao forcar over-engineering): Decorator (so existe
um canal de notificacao, in-app), Command (sem necessidade de undo/fila), Visitor (sem
hierarquia que exija), Singleton manual (o proprio Spring container ja gerencia o escopo).

## Funcionalidades do MVP

- **Chamados**: abrir, listar, ver detalhe, mudar status, atribuir tecnico
- **Usuarios e autenticacao**: cadastro/login com JWT, papeis `CLIENT`, `TECHNICIAN`, `ADMIN`
- **Comentarios/historico**: timeline unificada de mensagens e eventos de sistema (SYSTEM_EVENT)
- **Notificacoes in-app**: criadas automaticamente via eventos de dominio, sem dependencia de e-mail

## Estrutura do repositorio

```
sistema-chamados/
├── backend/    # Spring Boot API
├── frontend/   # React + Vite
└── docker-compose.yml
```

## Proximos passos (fora do escopo do MVP)

- Paginacao e ordenacao avancada na listagem de chamados
- Upload de anexos nos chamados
- Notificacoes por e-mail (canal adicional via novo listener - Observer ja preparado para isso)
- Testes de integracao com Testcontainers para a camada de persistencia
- Pipeline de CI (GitHub Actions)
- Deploy em nuvem (AWS)
