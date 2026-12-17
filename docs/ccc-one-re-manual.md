# CCC ONE Repair Facility — Reverse Engineering & Automation Manual

## 1. Visão Geral

CCC ONE Repair Facility é a plataforma de gestão de reparação automotiva (colisão) da CCC Intelligent Solutions. Possui aplicativos móveis (Android/iOS), tablets Windows (UWP) e um portal web.

Este projeto de engenharia reversa extraiu, documentou e empacotou toda a API da plataforma em três ferramentas prontas para uso:

- **CLI** (`ccc-one`) — linha de comando para todas as operações
- **Servidor MCP** (`ccc-one-mcp`) — 69 ferramentas para agentes de IA como Claude
- **Documentação completa** — endpoints, modelos de domínio, function codes

### O que foi decompilado

| Fonte | Versão | Ferramenta | O que se obteve |
|-------|--------|------------|-----------------|
| APK Android | v26.15 | jadx | 26 interfaces Retrofit, modelos de domínio, configuração de ambientes, códigos de erro |
| UWP Touch (Windows) | v1.2311.12801.0 | ilspycmd | 47 function codes, protocolo HTTP comprimido, SOAP/WS-Security, registry de endpoints |
| UWP Lobby (Windows) | v1.2205.13101.0 | (config) | URLs compartilhadas do backend ONETouch, mapeamento de ambientes |
| Okta OIDC Discovery | — | HTTP | Configuração OAuth2, chaves JWKS públicas |

### Repositório

Código-fonte, decompilações e documentação completa:

```
https://github.com/alucardigo/ccc-one-re
```

## 2. Instalação

### Pré-requisitos

- Python 3.10 ou superior
- pip ou uv (gerenciador de pacotes)
- Navegador web (para o fluxo de autenticação OAuth2)

### Instalação padrão

```bash
git clone https://github.com/alucardigo/ccc-one-re.git
cd ccc-one-re
pip install -e .
```

Ou com `uv` (mais rápido):

```bash
uv pip install -e .
```

Dependências instaladas automaticamente: `requests`, `click`, `mcp`.

### Verificar instalação

```bash
ccc-one --help
ccc-one env list
ccc-one touch functions
```

## 3. Autenticação

A CCC ONE usa **Okta OAuth2 com PKCE** (authorization_code flow). Não suporta password grant nem device_code — o login interativo pelo navegador é o único caminho.

### Configuração Okta por ambiente

| Ambiente | Issuer | Client ID |
|----------|--------|-----------|
| Produção | `auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7` | `0oabvb4q06SF5B9QP4x7` |
| QA | `qacccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` | (mesmo client) |
| CT | `ctauth.cccis.com/oauth2/aus1buoi7fcDnHxAP0h8` | (mesmo client) |
| Int | `intcccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` | (mesmo client) |

### Fluxo de login

1. O CLI/MCP gera um par PKCE (verifier + challenge S256)
2. Abre o navegador na URL de autorização do Okta
3. Usuário autentica na página do Okta
4. O Okta redireciona para `http://localhost:8765/callback` com o authorization code
5. O CLI troca o code por access_token + refresh_token
6. Tokens ficam armazenados em `~/.ccc-one/token.json`

### Login pela CLI

```bash
ccc-one login
```

Abre o navegador automaticamente. Após autenticar, o terminal mostra "Login successful".

### Refresh de token

```bash
ccc-one refresh
```

### Verificar status

```bash
ccc-one status
```

### Proteções de rede

- **Cloudflare WAF** protege `services.mycccportal.com` (HTTP 403 sem token válido)
- **Apigee gateway** no `api.platform.cccis.com` (diagnóstico)
- **Azure Front Door** no `services.cccone.com` (serviços cloud)
- Todos os endpoints exigem Bearer token válido do Okta

## 4. Ambientes

A plataforma possui 6 ambientes. O padrão é Produção.

| Env | Base Web | Cloud Services | Uso |
|-----|----------|----------------|-----|
| prod | `services.mycccportal.com` | `services.cccone.com` | Produção |
| qa | `servicesqa.mycccportal.com` | `qa.services.cccone.com` | Testes QA |
| ct | `servicesct.mycccportal.com` | `ct.services.cccone.com` | Client Test |
| int | `servicesint.mycccportal.com` | `in.services.cccone.com` | Integração |
| px | `servicespx.mycccportal.com` | `px.services.cccone.com` | Pre-prod |
| dev | `CR-FLOAT1-L9W10.win.cccis.com` | `qa.services.cccone.com` | Desenvolvimento |

### Trocar ambiente

```bash
ccc-one env list       # Lista ambientes
ccc-one env set qa     # Troca para QA
ccc-one env show       # Mostra ambiente atual
```

## 5. CLI — Referência de Comandos

### Gestão de Workfiles (ordens de serviço)

```bash
ccc-one workfile list <facility-id>        # Listar workfiles
ccc-one workfile assigned                   # Workfiles atribuídos a você
ccc-one workfile get <workfile-id>          # Detalhes de um workfile
ccc-one workfile estimate <workfile-id>     # Obter estimativa
ccc-one workfile parts <workfile-id>        # Status de peças
ccc-one workfile work-orders <workfile-id>  # Ordens de trabalho
ccc-one workfile create '{"data":...}'      # Criar workfile
ccc-one workfile update <id> '{"data":...}' # Atualizar workfile
```

### Tasks (tarefas)

```bash
ccc-one task list                           # Listar tarefas
ccc-one task get <task-id>                  # Detalhes
ccc-one task create '{"data":...}'          # Criar tarefa
```

### Veículos e VIN

```bash
ccc-one vehicle decode-vin <VIN>            # Decodificar VIN
ccc-one vehicle get <vehicle-id>            # Obter veículo
```

### Escaneamento Diagnóstico

```bash
ccc-one scan list                           # Listar scans
ccc-one scan get <report-id>                # Relatório
```

### Trabalhadores e Calendário

```bash
ccc-one worker list <facility-id>           # Listar trabalhadores
ccc-one calendar <facility-id>              # Calendário de horas
```

### ONETouch Estimating (47 funções)

O ONETouch usa protocolo JSON comprimido (JSON → GZip → `application/octet-stream`).

```bash
ccc-one touch connection                    # Testar conexão
ccc-one touch functions                     # Listar 47 function codes
ccc-one touch call F0300 '{"key":"val"}'    # Chamar função (POST)
ccc-one touch call-put F0326 '{"k":"v"}'    # Chamar função (PUT)
```

### EaaS — Estimating as a Service

```bash
ccc-one estimate create '{"data":...}'      # Criar sessão
ccc-one estimate save <session-id>          # Salvar
ccc-one estimate options <session-id>       # Opções do veículo
ccc-one estimate delete <session-id>        # Fechar sessão
```

### Folha de Pagamento

```bash
ccc-one payroll my-pay <user> <worker>      # Meus pagamentos
ccc-one payroll timecard <user> <session>   # Ponto/timecard
```

## 6. Servidor MCP — Conexão com Claude

O servidor MCP (Model Context Protocol) expõe **69 ferramentas** e **5 recursos** para agentes de IA como Claude, Claude Code ou qualquer cliente MCP.

### O que é MCP

MCP é o protocolo aberto da Anthropic que permite a modelos de IA (como o Claude) chamar ferramentas externas. Ao conectar o servidor CCC ONE ao Claude, o modelo pode:

- Consultar e criar workfiles
- Decodificar VINs
- Buscar estimativas
- Gerenciar tarefas e trabalhadores
- Operar todas as 47 funções do ONETouch
- Acessar dados de folha de pagamento

### Executar o servidor

```bash
python -m ccc_one.mcp_server
# ou
ccc-one-mcp
```

### Conectar ao Claude Desktop

Editar o arquivo `claude_desktop_config.json`:

- **Windows**: `%APPDATA%\Claude\claude_desktop_config.json`
- **macOS**: `~/Library/Application Support/Claude/claude_desktop_config.json`

Adicionar a configuração do servidor:

```json
{
  "mcpServers": {
    "ccc-one": {
      "command": "python",
      "args": ["-m", "ccc_one.mcp_server"],
      "cwd": "C:/caminho/para/ccc-one-re"
    }
  }
}
```

Com `uv` (recomendado):

```json
{
  "mcpServers": {
    "ccc-one": {
      "command": "uv",
      "args": ["run", "--directory", "C:/caminho/para/ccc-one-re",
               "ccc-one-mcp"]
    }
  }
}
```

Reiniciar o Claude Desktop após salvar.

### Conectar ao Claude Code (CLI)

Adicionar ao `.claude/settings.json` do projeto ou global:

```json
{
  "mcpServers": {
    "ccc-one": {
      "command": "python",
      "args": ["-m", "ccc_one.mcp_server"],
      "cwd": "C:/caminho/para/ccc-one-re"
    }
  }
}
```

### Verificar conexão

No Claude Desktop ou Code, pergunte:

> "Liste os ambientes do CCC ONE"

O Claude deve usar a ferramenta `list_environments` e retornar os 4 ambientes.

### Lista completa de ferramentas MCP

#### Configuração (5 ferramentas)

| Ferramenta | Descrição |
|------------|-----------|
| `list_environments` | Lista ambientes (prod/qa/ct/int) |
| `set_environment` | Troca ambiente |
| `get_current_config` | Mostra config e status de auth |
| `set_token` | Armazena token OAuth2 |
| `list_function_codes` | Lista 47 function codes do ONETouch |

#### Autenticação (3)

| Ferramenta | Descrição |
|------------|-----------|
| `auth_login` | Login interativo Okta PKCE |
| `auth_refresh` | Renovar access token |
| `auth_login_legacy` | Login legado (usuário/senha) |

#### Workfiles (13)

| Ferramenta | Descrição |
|------------|-----------|
| `workfile_list` | Listar workfiles da facility |
| `workfile_list_assigned` | Listar workfiles atribuídos |
| `workfile_get` | Detalhes do workfile |
| `workfile_create` | Criar workfile |
| `workfile_update` | Atualizar workfile |
| `workfile_update_with_lock` | Atualizar com lock otimista |
| `workfile_update_phase` | Atualizar fase de reparo |
| `workfile_update_sop_item` | Atualizar item SOP |
| `workfile_estimate` | Obter estimativa |
| `workfile_parts_status` | Status de peças |
| `workfile_work_orders` | Ordens de trabalho |
| `workfile_work_order_detail` | Detalhe de ordem específica |
| `workfile_add_note` | Adicionar nota |

#### Tasks (4)

| Ferramenta | Descrição |
|------------|-----------|
| `task_list` | Listar tarefas |
| `task_get` | Detalhes da tarefa |
| `task_create` | Criar tarefa |
| `task_update` | Atualizar tarefa |

#### Veículos/VIN (3)

| Ferramenta | Descrição |
|------------|-----------|
| `vin_decode` | Decodificar VIN |
| `vehicle_get` | Obter veículo por ID |
| `vehicle_option_groups` | Grupos de opções |

#### Attachments (5)

| Ferramenta | Descrição |
|------------|-----------|
| `attachment_get_image` | Baixar imagem |
| `attachment_get_thumbnail` | Baixar thumbnail |
| `attachment_get_document` | Baixar documento (PDF) |
| `attachment_batch_add` | Adicionar em lote |
| `attachment_delete` | Excluir attachment |

#### Scans e Diagnóstico (2)

| Ferramenta | Descrição |
|------------|-----------|
| `scan_list` | Listar relatórios de scan |
| `scan_get` | Obter relatório |

#### Workers e Calendar (3)

| Ferramenta | Descrição |
|------------|-----------|
| `worker_list` | Listar trabalhadores |
| `worker_update` | Atualizar trabalhador |
| `calendar_get` | Calendário de horas |

#### EaaS Estimating (8)

| Ferramenta | Descrição |
|------------|-----------|
| `estimate_session_create` | Criar sessão de estimativa |
| `estimate_session_delete` | Fechar sessão |
| `estimate_vehicle_options` | Opções do veículo |
| `estimate_attachments` | Attachments da sessão |
| `estimate_events` | Eventos da sessão |
| `estimate_save` | Salvar sessão |
| `estimate_update_vehicle` | Atualizar veículo |
| `estimate_apply_buildsheet` | Aplicar buildsheet OEM |

#### Jumpstart — Estimativa Guiada (4)

| Ferramenta | Descrição |
|------------|-----------|
| `jumpstart_begin` | Iniciar estimativa guiada |
| `jumpstart_continue` | Passo 2 |
| `jumpstart_process` | Passo 3 |
| `jumpstart_review` | Passo 4 — revisão central |

#### Folha de Pagamento e RH (6)

| Ferramenta | Descrição |
|------------|-----------|
| `payroll_my_pay` | Meus pagamentos |
| `payroll_labor_history` | Histórico de pagamento |
| `payroll_pay_sheet` | Folha de pagamento |
| `payroll_time_card` | Ponto/timecard |
| `hr_contractor_statement` | Extrato de terceiros |
| `hr_employee_exceptions` | Exceções de funcionário |

#### ONETouch (7)

| Ferramenta | Descrição |
|------------|-----------|
| `touch_connection` | Testar conexão do servidor |
| `touch_login` | Login no ONETouch |
| `touch_function_call` | Chamar função (POST) |
| `touch_function_put` | Chamar função (PUT) |
| `touch_file_download` | Baixar arquivo |
| `touch_image_download` | Baixar imagem |
| `touch_thumbnail_download` | Baixar thumbnail |

#### Outros (6)

| Ferramenta | Descrição |
|------------|-----------|
| `quick_chat` | Mensagens rápidas CXP |
| `labor_accounts` | Contas de mão de obra |
| `repairer_settings` | Configurações do reparador |
| `reference_data` | Dados de referência |
| `submit_feedback` | Enviar feedback |
| `total_loss_predict` | Prever perda total |

### Recursos MCP

| URI | Descrição |
|-----|-----------|
| `cccone://environments` | Todos os ambientes com URLs |
| `cccone://function-codes` | 47 function codes do ONETouch |
| `cccone://endpoint-names` | 13 endpoint names do ONETouch |
| `cccone://idm-namespaces` | Namespaces SOAP de Identity Management |
| `cccone://okta-config` | Configuração Okta por ambiente |

## 7. Arquitetura da API

A plataforma é composta por múltiplos serviços:

| Serviço | Base URL (Produção) | Função |
|---------|---------------------|--------|
| RF Mobile (ONEWeb) | `services.mycccportal.com/CCCOne/RF/ONEWeb/` | Workfiles, tasks, attachments, scans, workers, calendar |
| Cloud Services | `services.cccone.com` | Vehicle, payroll, HR, config, chat |
| ONETouch | `services.mycccportal.com/cccone/rf/ONETouch` | 47 funções de estimativa (protocolo GZip+JSON) |
| OneCore | `services.mycccportal.com/cccone/rf/onecore/` | Autenticação de core services |
| EaaS | `estimate.cccone.com` | Estimating as a Service — sessões de estimativa |
| Diagnostic (Palestra) | `api.platform.cccis.com` | Escaneamento diagnóstico via Apigee |
| Parts (TrueParts) | `truepartsws.cccis.com/` | Peças de reposição |
| Motor/VIL | `vil.motor.com/connector` | Decodificação VIN e métodos de reparo |
| Time Management | `services.cccone.com/api/timemgmt/v1` | Ponto e horas trabalhadas |

### Protocolo ONETouch

O serviço ONETouch usa um protocolo proprietário de JSON comprimido:

1. O payload JSON é serializado como string
2. A string é comprimida com GZip
3. Enviada como `application/octet-stream`
4. A resposta também chega comprimida em GZip
5. Descomprime para obter o JSON de resposta

Autenticação SOAP/WS-Security com UsernameToken para o Identity Management (IdM).

## 8. ONETouch — 47 Function Codes

Descobertos pela decompilação do UWP Touch (`FunctionDefinitionType.cs`).

| Código | Nome | Descrição |
|--------|------|-----------|
| F0000 | InternalServerMessage | Mensagem servidor→cliente |
| F0030 | SubmitFeedback | Enviar feedback |
| F0100 | GetReferenceData | Dados de referência |
| F0101 | GetCacheableData | Dados cacheáveis |
| F0300 | WorkfileSearch | Buscar workfiles |
| F0325 | WorkfileGetSingle | Obter workfile único |
| F0326 | WorkfileUpsert | Criar/atualizar workfile |
| F0330 | WorkfileCreate | Criar workfile |
| F0344 | WorkfileRelease | Liberar workfile |
| F0352 | NewOpportunity | Criar oportunidade |
| F0380 | ConvertToRepairOrder | Converter em ordem de reparo |
| F0390 | WorkerTaskUpsert | Criar/atualizar tarefa |
| F0460 | GetDuplicateClaim | Verificar sinistro duplicado |
| F0465 | UpsertUserClientFeature | Atualizar features do usuário |
| F0496 | UpdateSopItem | Atualizar item SOP |
| F0497 | UpdateSopStaticData | Atualizar dados estáticos SOP |
| F0600 | UploadAttachment | Upload de anexo |
| F0610 | UploadAttachmentThumbnail | Upload de thumbnail |
| F0620 | UploadCustomerVisitAttachment | Upload de visita do cliente |
| F0700 | VehicleOptionGroupGetSingle | Grupo de opções do veículo |
| F1121 | GetRepairFacilityById | Detalhes da facility |
| F1160 | GetAllProfileUpdateTimes | Timestamps de perfil |
| F1310 | CreateElectronicPurchaseOrder | Criar PO eletrônico |
| F2140 | SearchExistingCustomers | Buscar clientes |
| F2481 | GetWorkfileWithRepairPlans | Workfile + planos de reparo |
| F2490 | UpsertCustomerVisitRepairPlan | Atualizar plano de reparo |
| F2499 | GetProductionSchedule | Programação de produção |
| F2600 | GetWorkHoursCalendar | Calendário de horas |
| F4000 | SearchPartsDashboard | Dashboard de peças |
| F4100 | VinDecode | Decodificar VIN |
| F4101 | MotorChapterSearch | Busca de capítulos Motor |
| F4110 | GetUserMessages | Mensagens do usuário |
| F4140 | DeleteUserMessage | Excluir mensagem |
| F4400 | SearchLaborDashboard | Dashboard de mão de obra |
| F5412 | CreateVendorQuote | Criar cotação |
| F5420 | GetVendorQuotesByWorkfile | Cotações por workfile |
| F5620 | GetDealerManagementRepairOrderLink | Link DMS/RO |
| F7597 | GetRepairFacilityIsvAppData | Dados ISV da facility |
| F7598 | ExportWorkfile | Exportar workfile |
| F9210 | GetWorker | Obter trabalhador |
| F9220 | UpdateWorker | Atualizar trabalhador |
| F9500 | SearchVendor | Buscar fornecedor |
| F9505 | GetVendors | Listar fornecedores |
| F9506 | GetVendorsByRepairFacility | Fornecedores por facility |
| F10000 | GetNotificationContactsByWorkfileId | Contatos de notificação |
| F11000 | AllocatePromotionCode | Alocar código promo |
| F11001 | CheckPromotionAllocation | Verificar alocação promo |

## 9. Automação de Processos e RPA

### Cenários de automação com a CLI

A CLI `ccc-one` pode ser integrada a qualquer ferramenta de automação: scripts PowerShell, Python, Power Automate Desktop, UiPath ou Bash.

#### Exemplo 1: Exportar workfiles diariamente

```python
import subprocess, json

result = subprocess.run(
    ["ccc-one", "workfile", "list", "FACILITY-123", "--json"],
    capture_output=True, text=True
)
workfiles = json.loads(result.stdout)
# Processar, salvar em banco, enviar por e-mail...
```

#### Exemplo 2: Decodificar VINs em lote

```python
import subprocess, json

vins = ["1HGCM82633A004352", "WBAPH5C55BA271111"]
for vin in vins:
    result = subprocess.run(
        ["ccc-one", "vehicle", "decode-vin", vin, "--json"],
        capture_output=True, text=True
    )
    data = json.loads(result.stdout)
    print(f"{vin}: {data.get('year')} {data.get('make')} {data.get('model')}")
```

#### Exemplo 3: Monitorar status de peças

```bash
#!/bin/bash
while true; do
    ccc-one workfile parts "$WORKFILE_ID" --json | \
        jq '.parts[] | select(.status == "backordered")'
    sleep 3600  # A cada hora
done
```

### Automação com Claude (MCP)

Ao conectar o servidor MCP ao Claude, você desbloqueia automação por linguagem natural:

#### Exemplo: Consulta por linguagem natural

> "Liste todos os workfiles da facility 12345 que estão na fase de estimativa"

O Claude usa `workfile_list` com o facility-id e filtra os resultados.

#### Exemplo: Fluxo completo de estimativa

> "Crie um workfile para o VIN 1HGCM82633A004352, decode o VIN para preencher os dados do veículo, e inicie uma sessão de estimativa"

O Claude encadeia: `vin_decode` → `workfile_create` → `estimate_session_create`.

#### Exemplo: Relatório de produtividade

> "Busque o timecard do trabalhador X da semana passada e compare com o calendário da facility"

O Claude usa `payroll_time_card` + `calendar_get` e gera a análise.

### Integração com Power Automate Desktop

1. Instalar a CLI no ambiente onde o PAD roda
2. Usar a ação "Run PowerShell script" do PAD
3. Parsear o JSON de saída com ações de manipulação de dados

```powershell
# No Power Automate Desktop
$result = ccc-one workfile list "FACILITY-ID" --json | ConvertFrom-Json
foreach ($wf in $result) {
    # Criar item no SharePoint, enviar Teams, etc.
}
```

### Integração com Python (uso direto do client)

Para automações mais sofisticadas, usar o client diretamente:

```python
from ccc_one.client import CccOneClient
from ccc_one.auth import get_access_token

client = CccOneClient(environment="prod")
token = get_access_token()

# Listar workfiles
workfiles = client.workfiles_list("FACILITY-ID")

# Criar tarefa
task = client.task_create({
    "description": "Revisar estimativa",
    "assignedTo": "worker-123"
})

# Chamar função ONETouch diretamente
result = client.touch_function("F0300", {"searchCriteria": "..."})
```

### Webhook e Monitoramento

Combinando o client com um loop de polling:

```python
import time
from ccc_one.client import CccOneClient

client = CccOneClient()
known = set()

while True:
    tasks = client.tasks_list()
    for task in tasks:
        if task["id"] not in known:
            known.add(task["id"])
            # Nova tarefa! Notificar Teams, Slack, etc.
            notify(task)
    time.sleep(300)  # 5 minutos
```

### Uso como biblioteca em outros projetos

```python
# No requirements.txt ou pyproject.toml do seu projeto:
# ccc-one-re @ git+https://github.com/alucardigo/ccc-one-re.git

from ccc_one.client import CccOneClient, ENVIRONMENTS, FUNCTION_CODES
from ccc_one.auth import login_interactive, refresh_token
```

## 10. Arquivos do Repositório

```
ccc-one-re/
├── ccc_one/                     # Pacote Python
│   ├── __init__.py
│   ├── __main__.py              # python -m ccc_one
│   ├── auth.py                  # OAuth2 PKCE com Okta
│   ├── cli.py                   # CLI Click
│   ├── client.py                # HTTP client (todos os endpoints)
│   └── mcp_server.py            # Servidor MCP (69 tools)
├── docs/                        # Documentação
│   ├── CCC-ONE-API-DOCUMENTATION.md
│   ├── CCC-ONE-API-REFERENCE.md
│   └── data/                    # Dados de referência (JSON)
│       ├── api-interfaces.json        # 26 interfaces Retrofit
│       ├── domain-models.json         # Modelos de domínio (267 KB)
│       ├── environment_config.json    # Config de ambientes
│       └── *.json                     # Diagnóstico, estimativa, peças
├── apk-out/                     # Decompilação APK (jadx)
│   └── sources/                 # ~40k arquivos Java
│       ├── com/cccis/           # Código CCC ONE (7.751 itens)
│       ├── android/             # Stubs Android
│       ├── androidx/            # AndroidX
│       ├── kotlin/              # Kotlin stdlib
│       └── ...                  # Outras bibliotecas
├── touch-uwp-out/               # Decompilação UWP Touch (1.655 C#)
├── lobby-uwp-out/               # Decompilação UWP Lobby
├── touch-out/                   # Decompilação installer Touch
├── lobby-out/                   # Decompilação installer Lobby
├── cli-anything/                # Scaffolding CLI-Anything (referência)
├── pyproject.toml               # Config do pacote Python
├── README.md                    # README principal
└── .gitignore
```

## 11. Notas Técnicas

### Limitações conhecidas

- **Autenticação obrigatória**: zero dados acessíveis sem token Okta válido
- **Sem password grant**: o client ID só suporta `authorization_code` — login interativo é obrigatório
- **Cloudflare WAF**: todas as requisições a `services.mycccportal.com` passam por WAF
- **UWP Lobby não decompilável**: compilado com .NET Native/AOT — só se obteve a config
- **Rate limits**: não documentados pela CCC; usar com moderação

### Protocolo comprimido do ONETouch

O client `ccc_one/client.py` lida automaticamente com a compressão GZip. Ao usar curl diretamente:

```bash
# Comprimir o payload
echo '{"data":"..."}' | gzip > payload.gz

# Enviar
curl -X POST \
  -H "Content-Type: application/octet-stream" \
  -H "Authorization: Bearer $TOKEN" \
  --data-binary @payload.gz \
  "https://services.mycccportal.com/cccone/rf/ONETouch/api/function/F0300"

# A resposta também vem em GZip — descomprimir
```

### SOAP/WS-Security do IdM

O ONETouch Touch usa SOAP com WS-Security UsernameToken para Identity Management. Os namespaces estão no recurso MCP `cccone://idm-namespaces`.
