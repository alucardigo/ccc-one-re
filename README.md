# CCC ONE Repair Facility — Reverse-Engineered API

Reverse-engineered API client, CLI tool and MCP server for the
[CCC ONE Repair Facility](https://www.cccis.com/solutions/collision-repairers/)
platform by CCC Intelligent Solutions.

Built from decompilation of:
- **Android APK** v26.15 (10 DEX files, Kotlin/Retrofit/OkHttp)
- **UWP Touch** app v1.2311.12801.0 (.NET, decompiled with ilspycmd — 1,655 C# files)
- **UWP Lobby** app v1.2205.13101.0 (.NET Native/AOT — config extracted, binary not decompilable)

## What's Here

```
ccc_one/
├── client.py        # HTTP client wrapping all discovered API endpoints
├── auth.py          # Okta OAuth2 PKCE authentication
├── mcp_server.py    # MCP server (50+ tools for Claude/AI agents)
├── cli.py           # CLI tool (Click-based)
└── __main__.py      # python -m ccc_one
docs/
├── CCC-ONE-API-DOCUMENTATION.md   # Full API documentation (600+ lines)
├── CCC-ONE-API-REFERENCE.md       # Detailed endpoint reference
├── api-interfaces.json            # 26 Retrofit API interfaces (from APK)
├── domain-models.json             # Domain models (267 KB)
├── environment_config.json        # All 6 environments from APK
└── *.json                         # Diagnostic, estimate, parts reference data
```

## Install

```bash
pip install -e .
# or
uv pip install -e .
```

Dependencies: `requests`, `click`, `mcp`.

## Authentication

CCC ONE uses **Okta OAuth2 with PKCE** (authorization_code flow).
No password-grant or device-code flow is supported by the client ID.

```bash
# Interactive login (opens browser)
ccc-one login

# Or with the MCP server
# Use the auth_login tool
```

Tokens are stored at `~/.ccc-one/token.json`.

### Okta Configuration (Production)

| Field | Value |
|-------|-------|
| Issuer | `https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7` |
| Client ID | `0oabvb4q06SF5B9QP4x7` |
| Scopes | `openid email profile offline_access` |
| Grant Types | `authorization_code`, `implicit`, `refresh_token` |
| PKCE | S256 |

## CLI Usage

```bash
# Environment management
ccc-one env list                          # List environments
ccc-one env set qa                        # Switch to QA
ccc-one env show                          # Show current environment
ccc-one status                            # Auth status

# Workfiles
ccc-one workfile list <facility-id>       # List workfiles
ccc-one workfile get <workfile-id>        # Get details
ccc-one workfile estimate <workfile-id>   # Get estimate
ccc-one workfile parts <workfile-id>      # Parts status
ccc-one workfile work-orders <wf-id>      # Work orders

# Tasks
ccc-one task list                         # List tasks
ccc-one task get <task-id>                # Get task

# Vehicle / VIN
ccc-one vehicle decode-vin <VIN>          # Decode VIN

# Diagnostic Scans
ccc-one scan list                         # List scans
ccc-one scan get <report-id>              # Get report

# Workers
ccc-one worker list <facility-id>         # List workers

# Calendar
ccc-one calendar <facility-id>            # Work-hours calendar

# ONETouch Estimating (47 functions)
ccc-one touch connection                  # Test connection
ccc-one touch functions                   # List all function codes
ccc-one touch call F0300 '{"key":"val"}'  # Call function (POST)
ccc-one touch call-put F0326 '{"k":"v"}'  # Call function (PUT)

# EaaS Estimating
ccc-one estimate create '{"data":...}'    # Create session
ccc-one estimate save <session-id>        # Save session
ccc-one estimate options <session-id>     # Vehicle options
ccc-one estimate delete <session-id>      # Close session

# Payroll
ccc-one payroll my-pay <user> <worker>    # Pay info
ccc-one payroll timecard <user> <session> # Time card
```

## MCP Server

The MCP server exposes **50+ tools** and **5 resources** for use with Claude,
Claude Code, or any MCP-compatible AI agent.

### Run Standalone

```bash
python -m ccc_one.mcp_server
# or
ccc-one-mcp
```

### Configure in Claude Desktop

Add to `claude_desktop_config.json`:

```json
{
  "mcpServers": {
    "ccc-one": {
      "command": "python",
      "args": ["-m", "ccc_one.mcp_server"],
      "cwd": "/path/to/ccc-one-re"
    }
  }
}
```

Or with `uv`:

```json
{
  "mcpServers": {
    "ccc-one": {
      "command": "uv",
      "args": ["run", "--directory", "/path/to/ccc-one-re", "ccc-one-mcp"]
    }
  }
}
```

### MCP Tools (50+)

#### Configuration
| Tool | Description |
|------|-------------|
| `list_environments` | List all environments (prod/qa/ct/int) |
| `set_environment` | Switch environment |
| `get_current_config` | Show config and auth status |
| `set_token` | Store an OAuth2 access token |
| `list_function_codes` | List all 47 ONETouch function codes |

#### Authentication
| Tool | Description |
|------|-------------|
| `auth_login` | Interactive Okta PKCE login |
| `auth_refresh` | Refresh access token |
| `auth_login_legacy` | Legacy username/password login |

#### Workfiles
| Tool | Description |
|------|-------------|
| `workfile_list` | List workfiles for a facility |
| `workfile_list_assigned` | List assigned workfiles |
| `workfile_get` | Get workfile details |
| `workfile_create` | Create a workfile |
| `workfile_update` | Update a workfile |
| `workfile_update_with_lock` | Update with optimistic lock |
| `workfile_update_phase` | Update repair phase |
| `workfile_update_sop_item` | Update SOP item |
| `workfile_estimate` | Get estimate |
| `workfile_parts_status` | Get parts status |
| `workfile_work_orders` | Get work orders |
| `workfile_work_order_detail` | Get specific work order |
| `workfile_add_note` | Add a note |

#### Tasks
| Tool | Description |
|------|-------------|
| `task_list` | List all tasks |
| `task_get` | Get task details |
| `task_create` | Create a task |
| `task_update` | Update a task |

#### Vehicle / VIN
| Tool | Description |
|------|-------------|
| `vin_decode` | Decode a VIN |
| `vehicle_get` | Get vehicle by ID |
| `vehicle_option_groups` | List option groups |

#### Attachments
| Tool | Description |
|------|-------------|
| `attachment_get_image` | Download image |
| `attachment_get_thumbnail` | Download thumbnail |
| `attachment_get_document` | Download document (PDF) |
| `attachment_batch_add` | Batch add headers |
| `attachment_delete` | Delete attachment |

#### Diagnostic Scans
| Tool | Description |
|------|-------------|
| `scan_list` | List scan reports |
| `scan_get` | Get scan report |

#### Workers & Calendar
| Tool | Description |
|------|-------------|
| `worker_list` | List workers |
| `worker_update` | Update worker |
| `calendar_get` | Get work-hours calendar |

#### Estimating (EaaS)
| Tool | Description |
|------|-------------|
| `estimate_session_create` | Create estimating session |
| `estimate_session_delete` | Close session |
| `estimate_vehicle_options` | Get vehicle options |
| `estimate_attachments` | Get attachments |
| `estimate_events` | Get events |
| `estimate_save` | Save session |
| `estimate_update_vehicle` | Update vehicle |
| `estimate_apply_buildsheet` | Apply OEM buildsheet |

#### Jumpstart (Guided Estimating)
| Tool | Description |
|------|-------------|
| `jumpstart_begin` | Begin guided estimating |
| `jumpstart_continue` | Step 2 |
| `jumpstart_process` | Step 3 |
| `jumpstart_review` | Step 4 (central review) |

#### Payroll & HR
| Tool | Description |
|------|-------------|
| `payroll_my_pay` | Get pay info |
| `payroll_labor_history` | Labor pay history |
| `payroll_pay_sheet` | Get pay sheet |
| `payroll_time_card` | Get time card |
| `hr_contractor_statement` | Contractor pay statement |
| `hr_employee_exceptions` | Employee exceptions |

#### ONETouch Estimating (47 Functions)
| Tool | Description |
|------|-------------|
| `touch_connection` | Test server connection |
| `touch_login` | Login to ONETouch |
| `touch_function_call` | Call any function (POST) |
| `touch_function_put` | Call any function (PUT) |
| `touch_file_download` | Download file |
| `touch_image_download` | Download image |
| `touch_thumbnail_download` | Download thumbnail |

#### Other
| Tool | Description |
|------|-------------|
| `quick_chat` | CXP quick-chat messages |
| `labor_accounts` | Labor accounts config |
| `repairer_settings` | Repairer settings |
| `reference_data` | Fetch reference data |
| `submit_feedback` | Submit feedback |
| `total_loss_predict` | Predict total loss |

### MCP Resources

| URI | Description |
|-----|-------------|
| `cccone://environments` | All environments with URLs |
| `cccone://function-codes` | 47 ONETouch function codes |
| `cccone://endpoint-names` | 13 ONETouch endpoint names |
| `cccone://idm-namespaces` | Identity Management SOAP namespaces |
| `cccone://okta-config` | Okta OAuth2 config per environment |

## Environments

| Env | Web Base | Okta Issuer |
|-----|----------|-------------|
| **prod** | `services.mycccportal.com` | `auth.cccis.com` |
| **qa** | `servicesqa.mycccportal.com` | `qacccis.oktapreview.com` |
| **ct** | `servicesct.mycccportal.com` | `ctauth.cccis.com` |
| **int** | `servicesint.mycccportal.com` | `intcccis.oktapreview.com` |

## API Architecture

```
                    ┌─────────────────────┐
                    │   Okta OAuth2 PKCE  │
                    │   (auth.cccis.com)  │
                    └────────┬────────────┘
                             │ Bearer token
            ┌────────────────┼────────────────┐
            │                │                │
    ┌───────▼───────┐ ┌──────▼──────┐ ┌───────▼───────┐
    │  RF Mobile    │ │  Cloud Svc  │ │  ONETouch     │
    │  (ONEWeb)     │ │  (cccone)   │ │  Estimating   │
    │               │ │             │ │               │
    │  /workfiles   │ │  /vehicle   │ │  /api/function│
    │  /tasks       │ │  /payroll   │ │  47 codes     │
    │  /attachment  │ │  /hr-mgmt   │ │  GZip+JSON    │
    │  /scans       │ │  /config    │ │               │
    │  /worker      │ │  /chat      │ │  SOAP/WS-Sec  │
    │  /calendar    │ │             │ │  (IdM auth)   │
    └───────────────┘ └─────────────┘ └───────────────┘
            │                │                │
    ┌───────▼───────┐ ┌──────▼──────┐ ┌───────▼───────┐
    │  EaaS         │ │  Diagnostic │ │  Motor/VIL    │
    │  (Estimating) │ │  (Apigee)   │ │  (VIN lookup) │
    │               │ │             │ │               │
    │  /sessions    │ │  /scans     │ │  /connector   │
    │  /jumpstart   │ │             │ │  hashkey:     │
    │  /buildsheet  │ │             │ │  "cornucopias"│
    └───────────────┘ └─────────────┘ └───────────────┘
```

## ONETouch Function Codes (47)

Discovered from UWP Touch decompilation (`FunctionDefinitionType.cs`).
The ONETouch server uses a compressed JSON protocol:
`JSON → GZip → application/octet-stream` (both request and response).

| Code | Name | Description |
|------|------|-------------|
| F0000 | InternalServerMessage | Server-to-client message |
| F0030 | SubmitFeedback | Submit user feedback |
| F0100 | GetReferenceData | Fetch reference/lookup data |
| F0101 | GetCacheableData | Fetch cacheable data |
| F0300 | WorkfileSearch | Search workfiles |
| F0325 | WorkfileGetSingle | Get single workfile |
| F0326 | WorkfileUpsert | Create or update workfile |
| F0330 | WorkfileCreate | Create new workfile |
| F0344 | WorkfileRelease | Release workfile |
| F0352 | NewOpportunity | Create new opportunity |
| F0380 | ConvertToRepairOrder | Convert estimate to RO |
| F0390 | WorkerTaskUpsert | Create/update worker task |
| F0460 | GetDuplicateClaim | Check for duplicate claims |
| F0465 | UpsertUserClientFeature | Update user/client features |
| F0496 | UpdateSopItem | Update SOP item |
| F0497 | UpdateSopStaticData | Update SOP static data |
| F0600 | UploadAttachment | Upload attachment |
| F0610 | UploadAttachmentThumbnail | Upload thumbnail |
| F0620 | UploadCustomerVisitAttachment | Upload customer visit attachment |
| F0700 | VehicleOptionGroupGetSingle | Get vehicle option group |
| F1121 | GetRepairFacilityById | Get facility details |
| F1160 | GetAllProfileUpdateTimes | Profile update timestamps |
| F1310 | CreateElectronicPurchaseOrder | Create electronic PO |
| F2140 | SearchExistingCustomers | Search customers |
| F2481 | GetWorkfileWithRepairPlans | Workfile + repair plans |
| F2490 | UpsertCustomerVisitRepairPlan | Update repair plan |
| F2499 | GetProductionSchedule | Production schedule |
| F2600 | GetWorkHoursCalendar | Work hours calendar |
| F4000 | SearchPartsDashboard | Parts dashboard search |
| F4100 | VinDecode | VIN decode |
| F4101 | MotorChapterSearch | MOTOR chapter search |
| F4110 | GetUserMessages | Get user messages |
| F4140 | DeleteUserMessage | Delete user message |
| F4400 | SearchLaborDashboard | Labor dashboard search |
| F5412 | CreateVendorQuote | Create vendor quote |
| F5420 | GetVendorQuotesByWorkfile | Vendor quotes for workfile |
| F5620 | GetDealerManagementRepairOrderLink | DMS RO link |
| F7597 | GetRepairFacilityIsvAppData | ISV app data |
| F7598 | ExportWorkfile | Export workfile |
| F9210 | GetWorker | Get worker details |
| F9220 | UpdateWorker | Update worker |
| F9500 | SearchVendor | Search vendors |
| F9505 | GetVendors | Get vendors |
| F9506 | GetVendorsByRepairFacility | Vendors by facility |
| F10000 | GetNotificationContactsByWorkfileId | Notification contacts |
| F11000 | AllocatePromotionCode | Allocate promo code |
| F11001 | CheckPromotionAllocation | Check promo allocation |

## Connectivity Notes

- **Cloudflare WAF** protects `services.mycccportal.com` (403 without valid auth)
- **Apigee gateway** on `api.platform.cccis.com` (diagnostic scans)
- **Azure Front Door** on `services.cccone.com` (cloud services)
- All endpoints require a valid Okta Bearer token
- The Okta client ID only supports `authorization_code`, `implicit`, `refresh_token` — no `password` or `device_code` grant

## Sources

| Source | What was extracted |
|--------|--------------------|
| APK v26.15 (jadx) | 26 Retrofit interfaces, domain models, environment config, error codes |
| UWP Touch (ilspycmd) | 47 function codes, HTTP protocol, SOAP/IdM auth, endpoint registry, mock data |
| UWP Lobby (config.json) | Shared ONETouch backend URLs, environment mapping |
| Okta OIDC discovery | OAuth2 configuration, JWKS public keys |

## License

MIT
