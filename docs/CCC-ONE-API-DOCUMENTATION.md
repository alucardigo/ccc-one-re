# CCC ONE Repair Facility — API Documentation

> Reverse-engineered from APK v26.15, UWP apps (Touch + Lobby), Windows installers, and environment config.
> Date: 2026-12-17

---

## 1. Architecture Overview

CCC ONE Repair Facility is a collision repair management platform by CCC Intelligent Solutions.
The mobile app (Android/iOS) and Windows tablet apps communicate with a multi-service backend
via REST APIs over HTTPS, authenticated with Okta OAuth2 (OIDC).

```
┌─────────────────────────────────────────────────────────────┐
│                     CCC ONE Platform                         │
│                                                              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐   │
│  │  RF Mobile   │  │  EaaS        │  │  Cloud Services  │   │
│  │  API (legacy)│  │  Estimating  │  │  (new APIs)      │   │
│  └──────┬───────┘  └──────┬───────┘  └────────┬─────────┘   │
│         │                 │                    │              │
│  ┌──────┴─────────────────┴────────────────────┴──────────┐  │
│  │              services.mycccportal.com                    │  │
│  │              services.cccone.com                         │  │
│  │              estimate.cccone.com                         │  │
│  └───────────────────────┬─────────────────────────────────┘  │
│                          │                                    │
│  ┌───────────────────────┴─────────────────────────────────┐  │
│  │          Okta OAuth2 (auth.cccis.com)                    │  │
│  └──────────────────────────────────────────────────────────┘  │
│                                                              │
│  ┌────────────┐  ┌──────────────┐  ┌──────────────────────┐  │
│  │  TrueParts │  │  Motor/VIL   │  │  Palestra (Diag)     │  │
│  │  Parts API │  │  Repair Meth │  │  Diagnostic Scan     │  │
│  └────────────┘  └──────────────┘  └──────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## 2. Environments

| Name | Web App URL | Cloud Services | Okta Issuer |
|------|------------|----------------|-------------|
| **DEV** | `http://CR-FLOAT1-L9W10.win.cccis.com/CCCOneTablet/` | `https://qa.services.cccone.com` | `https://qacccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` |
| **QA** | `https://servicesqa.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://qa.services.cccone.com` | `https://qacccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` |
| **CT** | `https://servicesct.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://ct.services.cccone.com` | `https://ctauth.cccis.com/oauth2/aus1buoi7fcDnHxAP0h8` |
| **Int** | `https://servicesint.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://in.services.cccone.com` | `https://intcccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` |
| **PX** | `https://servicespx.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://px.services.cccone.com` | `https://pxauth.cccis.com/oauth2/aus1bup8w8ccKtqpk0h8` |
| **Prod** | `https://services.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://services.cccone.com` | `https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7` |

### Service URLs (Production)

| Service | Base URL |
|---------|----------|
| Main Web App | `https://services.mycccportal.com/CCCOne/RF/ONEWeb/` |
| Attachment Downloads | `https://services.mycccportal.com/CCCOne/RF/ONEWeb` |
| Diagnostic Scan (Palestra) | `https://api.platform.cccis.com` |
| Estimate as a Service (EaaS) | `https://estimate.cccone.com` |
| Repair Methods (Motor/VIL) | `https://vil.motor.com/connector` |
| Cloud Services | `https://services.cccone.com` |
| OneCore | `https://services.mycccportal.com/cccone/rf/onecore/` |
| Parts Service (TrueParts) | `https://truepartsws.cccis.com/` |
| Time Management | `https://services.cccone.com/api/timemgmt/v1` |

## 3. Authentication

### OAuth2 / OIDC via Okta

```
Client ID (Prod): 0oabvb4q06SF5B9QP4x7
Issuer (Prod):    https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7
Scopes:           openid email profile offline_access
Redirect URI:     com.cccone.rfapp.mobile:/login
Logout URI:       com.cccone.rfapp.mobile:/logout
```

**Flow:**
1. Initiate PKCE authorization code flow to Okta
2. User authenticates at Okta login page
3. Receive authorization code at redirect URI
4. Exchange code for access token + refresh token
5. Use access token as Bearer token in API requests
6. Refresh with offline_access scope for persistent sessions

### Legacy Authentication

```
POST api/rfmobile/login       — Legacy login (username/password)
POST api/rfmobile/secure/login — Secure login variant
POST api/rfmobile/logout       — Logout
```

### IDM Error Codes

| Code | Description |
|------|-------------|
| IDM-001 | User Not Found in Database |
| IDM-002 | Enrichment Service returned an exception |
| IDM-003 | Max User Limit Reached |
| IDM-004 | Security role requires access to CCC ONE Mobile |
| IDM-005 | Invalid Password Length |
| IDM-006 | Attempt to administer users for a different company |
| IDM-007 | Invitation Key and Code combination is not valid |
| IDM-008 | Invitation key has expired |
| IDM-009 | User already exists (portal user in same company) |
| IDM-010 | Password requirements (7-20 chars, upper+lower+number) |
| IDM-011 | New password should differ from previous |
| IDM-012 | Old password does not match |
| IDM-013 | User unavailable (username in use by another company) |
| IDM-014 | dl_cust_id or xref id mapping error |
| IDM-015 | User has been deactivated |
| IDM-016 | Max user count for company is zero |
| IDM-017 | User account marked inactive |
| IDM-018 | Click-On agreement not completed |
| IDM-099 | Fatal System Error |

## 4. API Endpoints — RF Mobile (Legacy)

Base: `{environment_url}` (e.g., `https://services.mycccportal.com/CCCOne/RF/ONEWeb/`)

### 4.1 Workfiles

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/workfile` | Create new workfile |
| GET | `api/rfmobile/workfile/{workFileId}` | Get workfile by ID |
| GET | `api/rfmobile/workfile/{workFileId}/estimate` | Get estimate for workfile |
| GET | `api/rfmobile/workfile/{workFileId}/partstatus` | Get parts status |
| GET | `api/rfmobile/workfile/{workFileId}/workorders` | List work orders |
| GET | `api/rfmobile/workfile/{workFileId}/workorder/{laborAssignmentId}` | Get specific work order |
| POST | `api/rfmobile/workfile/phase` | Update workfile phase |
| POST | `api/rfmobile/workfile/updateSopItem` | Update SOP item |
| POST | `api/rfmobile/workfile/update2` | Update workfile (v2) |
| POST | `api/rfmobile/workfile/updateWithLock` | Update workfile with lock |
| GET | `api/rfmobile/workfiles/{repairFacilityId}` | List workfiles for facility |
| GET | `api/rfmobile/workfiles/{repairFacilityId}/assigned` | List assigned workfiles |

### 4.2 Tasks

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/workfiles/{workfileId}/tasks` | Create task |
| GET | `api/rfmobile/tasks` | List all tasks |
| GET | `api/rfmobile/tasks/{taskId}` | Get task by ID |
| PUT | `api/rfmobile/workfiles/{workfileId}/tasks/{taskId}` | Update task (with workfile) |
| PUT | `api/rfmobile/tasks/{taskId}` | Update task |

### 4.3 Attachments

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/attachment/batchAddHeaders` | Batch add attachment headers |
| POST | `api/rfmobile/attachment/deletePhoto` | Delete a photo |
| GET | `api/rfmobile/attachment/image/{guid}` | Download image by GUID |
| GET | `api/rfmobile/attachment/thumbnail/{guid}` | Download thumbnail |
| GET | `api/rfmobile/attachment/document/{guid}` | Download document |
| POST | `api/rfmobile/attachment/retakePhoto` | Retake photo |

### 4.4 Attachment Upload (MVC)

| Method | Path | Description |
|--------|------|-------------|
| POST | `RFMobileMVCAttachment/importPhoto/` | Import photo |
| POST | `RFMobileMVCAttachment/addPhoto2/` | Add photo (v2) |
| POST | `RFMobileMvcAttachment/upload` | Upload attachment |

### 4.5 Calendar

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/rfmobile/calendar/{repairFacilityId}` | Get calendar for facility |

### 4.6 Workers

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/rfmobile/worker/{repairFacilityID}` | List workers for facility |
| PUT | `api/rfmobile/worker` | Update worker |
| POST | `api/rfmobile/worker/updatePhoto` | Update worker photo |

### 4.7 Diagnostic Scans

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/rfmobile/scans` | List all scans |
| GET | `api/rfmobile/scans/{reportId}` | Get scan report |

### 4.8 Vehicle / VIN

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/workfile/decodeVin` | Decode VIN number |

### 4.9 Reference Data

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/referenceData` | Fetch reference data |

### 4.10 Feedback & Error Reporting

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/feedback` | Submit user feedback |
| POST | `api/rfmobile/error` | Report application error |

### 4.11 Notes

| Method | Path | Description |
|--------|------|-------------|
| POST | `api/rfmobile/workfile/addnote` | Add note to workfile |

### 4.12 Total Loss Prediction

| Method | Path | Description |
|--------|------|-------------|
| PUT | `api/rfmobile/prediction/totalloss` | Update total loss prediction |

## 5. API Endpoints — Cloud Services (New)

Base: `https://services.cccone.com` (or env-specific)

### 5.1 Estimating (EaaS)

Base: `https://estimate.cccone.com`

| Method | Path | Description |
|--------|------|-------------|
| POST | `/estimating/v{ver}/sessions` | Create new estimating session |
| DELETE | `/estimating/v{ver}/{sessionId}/sessions` | Delete session |
| GET | `/estimating/v{ver}/{sessionId}/vehicles/inspected/options` | Get vehicle options |
| GET | `/estimating/v{ver}/{sessionId}/attachments` | List session attachments |
| GET | `/estimating/v{ver}/{sessionId}/events` | Get session events |
| PUT | `/estimating/v{ver}/{sessionId}/vehicles/inspected/options` | Update vehicle options |
| POST | `/estimating/v{ver}/{sessionId}/save` | Save estimate |
| PUT | `/estimating/v{ver}/{sessionId}/vehicles/inspected` | Update inspected vehicle |
| PUT | `/estimating/v{ver}/{sessionId}/vehicles/inspected/information` | Update vehicle info |
| POST | `/estimating/v{ver}/{sessionId}/vehicles/inspected/apply-buildsheet` | Apply build sheet |

### 5.2 Jumpstart (Guided Estimation)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/estimating/v{ver}/{sessionId}/jumpstart-stp/1-begin` | Begin jumpstart flow |
| PUT | `/estimating/v{ver}/{sessionId}/jumpstart-stp/2-continue` | Continue jumpstart |
| PUT | `/estimating/v{ver}/{sessionId}/jumpstart-stp/3-process` | Process jumpstart |
| PUT | `/estimating/v{ver}/{sessionId}/jumpstart-stp/4-central-review` | Central review |

### 5.3 Vehicle Service

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/vehicle/v{ver}/standardvehicles` | List standard vehicles |
| GET | `/api/vehicle/v{ver}/standardvehicles/{standardVehicleId}` | Get standard vehicle |
| GET | `/api/vehicle/v{ver}/vehicleoptiongroups` | Get vehicle option groups |

### 5.4 Configuration / Accounts

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/configuration/v{ver}/{userId}/accounts/labor` | Get labor accounts |

### 5.5 Repairer Settings

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/repairer-setting/v{ver}/{userId}/repairer/{repairerId}` | Get repairer settings |

### 5.6 HR / Payroll Management (Core)

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/hr-payroll/v{ver}/{userId}/pay-sheets/{workerId}/my-pay` | Get my pay info |
| GET | `api/hr-payroll/v{ver}/{userId}/labor-pay-requests/{workerId}/histories` | Labor pay request history |
| GET | `api/hr-payroll/v{ver}/{userId}/other-pay-requests/{workerId}/histories` | Other pay request history |
| GET | `api/hr-payroll/v{ver}/{userId}/pay-requests/{paysheetId}` | Get pay request |
| GET | `api/hr-payroll/v{ver}/{userId}/pay-sheets/{paysheetId}` | Get pay sheet |
| GET | `api/hr-payroll/v{ver}/{userId}/pay-sheets/{paysheetId}/ro-pay-history` | RO pay history |
| GET | `api/hr-payroll/v{ver}/{userId}/time-cards/{timeCardSessionId}` | Get time card |
| POST | `api/hr-payroll/v{ver}/{userId}/labor-pay-requests` | Create labor pay request |
| POST | `api/hr-payroll/v{ver}/{userId}/other-pay-requests` | Create other pay request |

### 5.7 HR Management (Company-level)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/api/hrmgmt/v{ver}/contractors/{workerId}/pay-statements/{contractorPaymentId}` | Get contractor pay statement |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/onboard` | Onboard employee |
| GET | `/api/hrmgmt/v{ver}/dashboards/{repairerId}/employee-exceptions` | Dashboard: employee exceptions |
| GET | `/api/hrmgmt/v{ver}/companies/{repairerId}/payrolls/{workerId}/my-pay` | Get employee pay |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/paystubs` | Create paystub |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/payment` | Process payment |
| GET | `/api/hrmgmt/v{ver}/contractors/{workerId}/pay-statements` | List contractor statements |
| GET | `/api/hrmgmt/v{ver}/companies/{repairerId}/payrolls/{payPeriod}/employees/{workerId}/paystub` | Get employee paystub |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/ssn` | Submit SSN |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/tax-documents` | Submit tax documents |
| POST | `/api/hrmgmt/v{ver}/companies/{repairerId}/employee-components/{workerId}/withholdings` | Update withholdings |

### 5.8 Time Management

| Method | Path | Description |
|--------|------|-------------|
| — | `api/timemgmt/v1/*` | Time management endpoints (via config) |

### 5.9 CXP Quick Chat

| Method | Path | Description |
|--------|------|-------------|
| GET | `api/qc/v{ver}/chat/{carrierCode}/{claimNumber}` | Get quick chat by carrier/claim |

### 5.10 Beamer (Notifications)

| Method | Path | Description |
|--------|------|-------------|
| GET | `/v{ver}/unread/count` | Get unread notification count |

## 6. External Services

### 6.1 TrueParts (Parts Ordering)
- **Prod**: `https://truepartsws.cccis.com/`
- **QA**: `https://truepartswsqa.cccis.com/`

### 6.2 Motor / VIL (Repair Methods)
- **Prod**: `https://vil.motor.com/connector`
- **QA**: `https://alpha-vil.motor.com/connector`
- **Hash Key**: `cornucopias`

### 6.3 Palestra (Diagnostic Scan Service)
- **Prod**: `https://api.platform.cccis.com`
- **QA**: `https://api.palestra.cccis.com`
- **Dev**: `https://api.dev.palestra.cccis.com`

### 6.4 Pendo (Analytics)
- SDK: JWT-based keys embedded per environment

## 7. STOMP / WebSocket

The app uses a STOMP client (`com.cccis.framework.stompClient`) for real-time messaging,
likely for push notifications and live updates on workfile status changes.

## 8. Data Models (Key)

### Workfile
Core entity representing a repair job. Contains vehicle info, estimate, photos,
tasks, notes, work orders, and phase tracking.

### Estimate
Contains line items, totals, supplement numbers, and estimating platform info.
Structure from `estimate-frontend.json`:
- `id` — Estimate identifier
- `estimatingPlatform` — Platform used
- `estimateLineItems[]` — Array of line items (parts, labor, materials)
- `totals` — Summary totals
- `latestSupplementNumber` — Current supplement

### Diagnostic Scan Report
Vehicle diagnostic data:
- `vin`, `vehicleMake`, `vehicleModel`, `vehicleYear`
- `modules[]` — OBD modules with DTCs
- `scanType`, `phase`, `requestedBy`
- `deviceId`, `deviceName`, `deviceVersion`, `deviceFirmware`

### Universal Keys
Part identification system with ~100+ entries:
- `groupId` / `groupName` — Part group (FRONT BUMPER & GRILLE, etc.)
- `universalKey` — Numeric part identifier
- `description` — Part description
- `location` — L/R/C position

### Jumpstart Questions
Guided estimation workflow with questions about parts:
- `type` — PartDescription, etc.
- `questionText` — The question
- `relatedUniversalKey` — Links to universal key
- `answers[]` — Available answers with UUIDs

## 9. Touch UWP App — Local Estimating API

The CCC ONE Touch UWP app (v1.2311.12801.0) includes a local estimating engine
that communicates with the ONETouch server backend. Decompiled from .NET DLLs.

### 9.1 ONETouch Server Endpoints

Base: varies by environment (via `config.json`):

| Environment | URL |
|---|---|
| DEV | `http://localhost/CCC.Touch.Server.Service` |
| INT | `https://servicesint.mycccportal.com/CCCOne/rf/ONETouch` |
| QA | `https://servicesqa.mycccportal.com/cccone/rf/ONETouch` |
| CT | `https://servicesct.mycccportal.com/cccone/rf/ONETouch` |
| PROD | `https://services.mycccportal.com/cccone/rf/ONETouch` |

### 9.2 HTTP Endpoints (REST)

| Method | Path | Description |
|---|---|---|
| GET | `/api/connection` | Connectivity check / ping |
| POST | `/api/login` | Login to estimating service |
| POST | `/api/errorreport` | Submit error report |
| POST | `/api/function/{FunctionCode}` | Execute estimating function (POST body = compressed JSON) |
| PUT | `/api/function/{FunctionCode}` | Execute estimating function (PUT variant) |
| GET | `/api/file?attachmentguid={guid}` | Download file attachment |
| GET | `/api/image?attachmentguid={guid}` | Download image |
| GET | `/api/thumbnail?attachmentguid={guid}` | Download thumbnail |
| POST | `/api/image` | Upload image |
| POST | `/api/thumbnail` | Upload thumbnail |
| POST | `/api/file` | Upload file |

**Protocol**: Request body is JSON → GZip compressed → sent as `application/octet-stream`.
Response is `application/octet-stream` → GZip decompressed → JSON parsed.
Responses are wrapped in `ResponseWrapper<T>` with a `Payload` field.

### 9.3 Estimating Function Codes

Called via `POST /api/function/{code}` where `{code}` is the ShortName below:

| Code | Function | Description |
|---|---|---|
| F0000 | InternalServerMessage | Internal server message |
| F0030 | SubmitFeedback | Submit user feedback |
| F0100 | GetReferenceData | Fetch reference/lookup data |
| F0101 | GetCacheableData | Fetch cacheable reference data |
| F0300 | WorkfileSearch | Search workfiles |
| F0325 | WorkfileGetSingle | Get single workfile |
| F0326 | WorkfileUpsert | Create/update workfile |
| F0330 | WorkfileCreate | Create new workfile |
| F0344 | WorkfileRelease | Release workfile |
| F0352 | NewOpportunity | Create new opportunity |
| F0380 | ConvertToRepairOrder | Convert estimate to repair order |
| F0390 | WorkerTaskUpsert | Create/update worker task |
| F0460 | GetDuplicateClaim | Check for duplicate claims |
| F0465 | UpsertUserClientFeature | Update user client features |
| F0496 | UpdateSopItem | Update SOP item |
| F0497 | UpdateSopStaticData | Update SOP static data |
| F0600 | UploadAttachment | Upload file attachment |
| F0610 | UploadAttachmentThumbnail | Upload attachment thumbnail |
| F0620 | UploadCustomerVisitAttachment | Upload customer visit attachment |
| F0700 | VehicleOptionGroupGetSingle | Get vehicle option group |
| F1121 | GetRepairFacilityById | Get repair facility details |
| F1160 | GetAllProfileUpdateTimes | Get profile update timestamps |
| F1310 | CreateElectronicPurchaseOrder | Create electronic PO |
| F2140 | SearchExistingCustomers | Search existing customers |
| F2481 | GetWorkfileWithRepairPlans | Get workfile with repair plans |
| F2490 | UpsertCustomerVisitRepairPlan | Create/update customer visit repair plan |
| F2499 | GetProductionSchedule | Get production schedule |
| F2600 | GetWorkHoursCalendar | Get work hours calendar |
| F4000 | SearchPartsDashboard | Search parts dashboard |
| F4100 | VinDecode | Decode VIN number |
| F4101 | MotorChapterSearch | Search Motor repair chapters |
| F4110 | GetUserMessages | Get user messages |
| F4140 | DeleteUserMessage | Delete user message |
| F4400 | SearchLaborDashboard | Search labor dashboard |
| F5412 | CreateVendorQuote | Create vendor quote |
| F5420 | GetVendorQuotesByWorkfile | Get vendor quotes for workfile |
| F5620 | GetDealerManagementRepairOrderLink | Get DMS repair order link |
| F7597 | GetRepairFacilityIsvAppData | Get ISV app data for facility |
| F7598 | ExportWorkfile | Export workfile |
| F9210 | GetWorker | Get worker details |
| F9220 | UpdateWorker | Update worker |
| F9500 | SearchVendor | Search vendors |
| F9505 | GetVendors | List vendors |
| F9506 | GetVendorsByRepairFacility | List vendors by facility |
| F10000 | GetNotificationContactsByWorkfileId | Get notification contacts |
| F11000 | AllocatePromotionCode | Allocate promotion code |
| F11001 | CheckPromotionAllocation | Check promotion allocation |

### 9.4 SOAP / WS-Security (IdM)

The Touch app also communicates via SOAP with WS-Security UsernameToken for Identity Management:

**XML Namespaces:**

| Namespace | Purpose |
|---|---|
| `http://services.mycccportal.com/IdM/logon` | Logon service |
| `http://services.mycccportal.com/IdM/user` | User management |
| `http://services.mycccportal.com/IdM/company` | Company management |
| `http://services.mycccportal.com/IdM/entitlement` | Entitlement/licensing |
| `http://services.mycccportal.com/IdM/location` | Location management |
| `http://services.mycccportal.com/SOA/commontypes` | Common SOA types |
| `http://services.mycccportal.com/SOA/normalizedmessage/v1` | SOA normalized messages |
| `http://services.mycccportal.com/SOA/infrastructuremessage/v1` | Infrastructure messages |
| `http://services.mycccportal.com/SOA/fault/v1` | SOA fault handling |

**SOA Domain Types** (XML-serializable):
`LogonRequestType`, `AddressType`, `AppraiserType`, `AssignmentType`,
`ClaimDescriptorType`, `ClaimOfficeType`, `CompanyInfoType`, `DocumentDescriptorType`,
`EntitlementType`, `EstimateDescriptorType`, `InsuranceCompanyType`,
`Communications`, `IDInfo`, `ExtensionData`

### 9.5 Service Endpoint Registry

The Touch app resolves URLs via `EndpointService` using these endpoint names:

| Endpoint Name | Purpose |
|---|---|
| Touch | Main estimating service (ONETouch) |
| DataBundle | Motor data bundle downloads |
| InternalUserPassword | Internal password management |
| VIS | Vehicle Identification Service |
| Vehicle Options Report | Vehicle options report service |
| Profiles | Profile management |
| ProxyServerTest | Proxy server testing |
| Advisor | CCC Advisor service |
| Logon | Logon/authentication service |
| RpsData | RPS data service |
| Events | Event service |
| StatusChange | Status change service |
| OecParts | OEC parts service |

### 9.6 Key Service Interfaces (from DLL decompilation)

| Interface | Purpose |
|---|---|
| IHttpService | HTTP communication layer |
| IIdentityService | User identity and credentials |
| IEndpointService | Endpoint URL resolution |
| IEnvironmentService | Environment management |
| INetworkConnectivityService | Network state monitoring |
| IWorkfileEstimatingService | Core estimating operations |
| IWorkfileEstimateComputationService | Estimate computation engine |
| IWorkfileMotorChapterService | Motor chapter management |
| IWorkfileOptionsService | Vehicle options |
| IWorkfileInsuranceService | Insurance info |
| IReferenceDataService | Reference/lookup data |
| IRepairFacilityDataService | Repair facility data |
| IProfileDataService | User profile management |
| IDataBundleService | Motor data bundles |
| IAlternatePartSettingService | Alternate part settings |
| IFeatureRegulatorService | Feature flags |
| IGlobalSettingsService | Global configuration |
| IAnalyticsService | Usage analytics |
| IDependencyChainService | Dependency chain tracking |

### 9.7 UWP App Capabilities

**CCC ONE Touch** (v1.2311.12801.0, .NET/UWP):
- Internet + private network access
- Removable storage (USB)
- Webcam (photo capture)
- Location services
- File association: `.xml` (Pathways XML)
- Allowed web content: `https://*.motor.com`
- Video decoder (native DLL)
- Built with VS 2015 Enterprise

**CCC ONE Lobby** (v1.2205.13101.0, .NET Native/AOT):
- Internet + private network access
- Lock screen integration (kiosk mode)
- Google Analytics tracking
- Win2D graphics (Microsoft.Graphics.Canvas)
- Same ONETouch backend as Touch
- English + Spanish
- Built with VS 2019 Enterprise

## 10. Windows Installers (Touch / Lobby)

Both `.exe` files are **Microsoft Store Installer wrappers** (StoreInstaller framework,
.NET 4.7.2). They are NOT CCC ONE code — they bootstrap the Microsoft Store to download
and install the actual UWP/MSIX CCC ONE app packages.

Key details:
- Framework: `StoreInstaller` namespace
- Uses `displaycatalog.mp.microsoft.com` and `storeedge.microsoft.com` APIs
- Uses Windows Package Manager (`Microsoft.DesktopAppInstaller_8wekyb3d8bbwe`)
- Telemetry: Microsoft Common Schema (Asimov) logging

## 11. Connectivity Test Results (2026-12-17)

Tested all endpoints without authentication. Results:

| Service | URL | Status | Notes |
|---|---|---|---|
| Okta OIDC Discovery | auth.cccis.com/.well-known | **200 OK** | Public by design — full OIDC config |
| Okta JWKS | auth.cccis.com/.../keys | **200 OK** | Public RSA keys for JWT validation |
| QA Okta | qacccis.oktapreview.com | **200 OK** | Same discovery, same grant types |
| services.mycccportal.com | All paths | **403** | Cloudflare WAF blocks all requests |
| services.cccone.com | / | **302** → /home | Azure Front Door, then 404 |
| estimate.cccone.com | / | **404** | Server up, needs specific paths + auth |
| api.platform.cccis.com | / | **404** | Apigee gateway (host: hsp-secure/hsp-platform) |
| truepartsws.cccis.com | / | **404** | Server up, needs auth |
| vil.motor.com | /connector | **401** | Requires authentication |
| servicesint.mycccportal.com | * | **DNS fail** | Internal only (not public) |

**Auth requirements**: Client ID `0oabvb4q06SF5B9QP4x7` only supports `authorization_code`,
`implicit`, and `refresh_token` grant types. No `password` or `device_code` flow — authentication
requires browser-based PKCE login through Okta.

**Conclusion**: Zero data accessible without authentication. All APIs require Okta OAuth2 bearer
tokens. The Cloudflare WAF on `mycccportal.com` additionally blocks requests that don't match
expected app traffic patterns.

## 12. Android App Technical Stack

- **Language**: Kotlin + Java
- **Architecture**: MVVM with Dagger DI
- **Networking**: Retrofit 2 + OkHttp 3
- **Real-time**: STOMP WebSocket client
- **Auth**: Okta OIDC SDK
- **UI**: Jetpack Compose + Epoxy (Airbnb)
- **Image Loading**: Glide
- **Analytics**: Pendo SDK + Firebase Analytics
- **ML**: Firebase ML Vision (barcode scanning)
- **Camera**: Custom camera framework with barcode scanner
- **Build**: 10 DEX files, ~98 MB bytecode
