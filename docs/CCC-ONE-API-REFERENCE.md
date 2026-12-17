# CCC ONE Repair Facility — Complete API Reference

Reverse-engineered from APK v26.15 (com.cccis.cccone).

## Architecture

- **Transport**: Retrofit2 + OkHttp3, JSON via Gson
- **Auth**: Okta OAuth2/OIDC (SSO) + legacy session key
- **Interceptors** (applied in order):
  1. `DynamicEndpointInterceptor` — rewrites base URL at runtime from selected environment
  2. `NetworkOfflineInterceptor` — blocks calls when device is offline
  3. `ApiHeadersInterceptor` — injects `userId` (long) and `sessionKey` (string) headers
  4. `ApiResultInterceptor` — wraps raw responses into `ApiResult<T>`
- **SSO path**: separate OkHttpClient + Retrofit instance (`@Named("RetrofitForSSO")`) with `SSOApiHeadersInterceptor`
- **Serialization**: Gson with custom `DateSerializer`, `ZonedDateTimeSerializer`, `EnumTypeAdapterFactory`

## Environments

| Env | Base URL | Okta Issuer |
|-----|----------|-------------|
| Prod | `https://services.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7` |
| PX | `https://servicespx.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://pxauth.cccis.com/oauth2/aus1bup8w8ccKtqpk0h8` |
| CT | `https://servicesct.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://ctauth.cccis.com/oauth2/aus1buoi7fcDnHxAP0h8` |
| QA | `https://servicesqa.mycccportal.com/CCCOne/RF/ONEWeb/` | `https://qacccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8` |
| Int | internal | internal |
| DEV | `http://{FloaterPC}:60631/` | internal |

### Additional Service Hosts (Prod)
- **Diagnostic Scan (Palestra)**: `https://api.platform.cccis.com`
- **Estimate as a Service (EaaS)**: `https://estimate.cccone.com`
- **Repair Methods (Motor/VIL)**: `https://vil.motor.com/connector`
- **Cloud Services**: `https://services.cccone.com`
- **OneCore**: `https://services.mycccportal.com/cccone/rf/onecore/`
- **TrueParts**: `https://truepartsws.cccis.com/`
- **Time Management**: `https://services.cccone.com/api/timemgmt/v1`

---

## 1. Authentication

**Base**: main service URL

| Method | Path | Body/Params | Response |
|--------|------|-------------|----------|
| `POST` | `api/rfmobile/login` | `AuthenticationRequest` | `ApiResult<AuthenticationResponse>` |
| `POST` | `api/rfmobile/secure/login` | `ClientInfo` (SSO token exchange) | `ApiResult<AuthenticationResponse>` |
| `POST` | `api/rfmobile/logout` | `LogoutRequest` | `ApiResult<LogoutResponse>` |

**Okta OAuth2 flow** (Prod):
- Authorize: `https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7/v1/authorize`
- Token: `https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7/v1/token`
- Scopes: `openid email profile offline_access`
- Redirect: `com.cccone.rfapp.mobile:/login`

---

## 2. Work Files (Repair Orders)

**Base**: main service URL

| Method | Path | Body/Params | Response |
|--------|------|-------------|----------|
| `POST` | `api/rfmobile/workfile` | `OpportunityCreateRequest` | `ApiResult<WorkFile>` |
| `GET` | `api/rfmobile/workfile/{workFileId}` | — | `ApiResult<WorkFile>` |
| `GET` | `api/rfmobile/workfile/{workFileId}/estimate` | — | `ApiResult<Estimate>` |
| `GET` | `api/rfmobile/workfile/{workFileId}/partstatus` | — | `ApiResult<Parts>` |
| `GET` | `api/rfmobile/workfile/{workFileId}/workorders` | — | `ApiResult<List<WorkOrder>>` |
| `GET` | `api/rfmobile/workfile/{workFileId}/workorder/{laborAssignmentId}` | — | `ApiResult<WorkOrderDetails>` |
| `POST` | `api/rfmobile/workfile/phase` | `RepairPhaseUpdateRequest` | `ApiResult<WorkFile>` |
| `POST` | `api/rfmobile/workfile/updateSopItem` | `WorkFileSopItemUpdateRequest` | `ApiResult<WorkFileSopItem>` |
| `POST` | `api/rfmobile/workfile/update2` | `WorkFile` (full object) | `ApiResult<WorkFile>` |
| `POST` | `api/rfmobile/workfile/updateWithLock` | `WorkfileUpdateRequest` | `ApiResult<WorkfileWithLockResponse>` |

### Work File Search

| Method | Path | Response |
|--------|------|----------|
| `GET` | `api/rfmobile/workfiles/{repairFacilityId}/assigned` | `ApiResult<WorkfileSearchResults>` |
| `GET` | `api/rfmobile/workfiles/{repairFacilityId}` | `ApiResult<WorkfileSearchResults>` |

---

## 3. Tasks

| Method | Path | Body/Params | Response |
|--------|------|-------------|----------|
| `POST` | `api/rfmobile/workfiles/{workfileId}/tasks` | `CreateTaskRequest` | `ApiResult<WorkerTask>` |
| `GET` | `api/rfmobile/tasks` | — | `ApiResult<List<WorkerTask>>` |
| `GET` | `api/rfmobile/tasks/{taskId}` | — | `ApiResult<WorkerTask>` |
| `PUT` | `api/rfmobile/workfiles/{workfileId}/tasks/{taskId}` | `UpdateTaskRequest` | `ApiResult<WorkerTask>` |
| `PUT` | `api/rfmobile/tasks/{taskId}` | `UpdateTaskRequest` | `ApiResult<WorkerTask>` |

---

## 4. Notes

| Method | Path | Body | Response |
|--------|------|------|----------|
| `POST` | `api/rfmobile/workfile/addnote` | `Note` | `ApiResult<Note>` |

---

## 5. Estimating (EaaS)

**Base**: `https://estimate.cccone.com` (prod), versioned `v{n}` (default 1)

| Method | Path | Body/Params | Response |
|--------|------|-------------|----------|
| `POST` | `/estimating/v{v}/sessions` | `CreateSessionRequest`, `?idempotencyToken` | `CreateSessionResponse` |
| `DELETE` | `/estimating/v{v}/{sessionId}/sessions` | — | `Response<Unit>` |
| `GET` | `/estimating/v{v}/{sessionId}/vehicles/inspected/options` | `?idempotencyToken` | `Response<VehicleOptions>` |
| `PUT` | `/estimating/v{v}/{sessionId}/vehicles/inspected/options` | `SaveVehicleOptionsRequest`, `?idempotencyToken` | `Response<Unit>` |
| `PUT` | `/estimating/v{v}/{sessionId}/vehicles/inspected` | `UpdateSelectedVehicle`, `?idempotencyToken` | `Response<Unit>` |
| `PUT` | `/estimating/v{v}/{sessionId}/vehicles/inspected/information` | `UpdateVehicleInformation`, `?idempotencyToken` | `Response<Unit>` |
| `POST` | `/estimating/v{v}/{sessionId}/save` | `?idempotencyToken`, `?overrideLock` | `SaveWorkfileResponse` |
| `GET` | `/estimating/v{v}/{sessionId}/attachments` | `?idempotencyToken` | `Response<List<EstimatingWorkFileAttachment>>` |
| `GET` | `/estimating/v{v}/{sessionId}/events` | — | `Response<List<WorkfileEvent>>` |
| `POST` | `/estimating/v{v}/{sessionId}/vehicles/inspected/apply-buildsheet` | `?idempotencyToken` | `TryApplyBuildSheetResult` |

---

## 6. JumpStart (Auto-Estimation)

**Base**: EaaS host, versioned

| Method | Path | Body | Response |
|--------|------|------|----------|
| `GET` | `/estimating/v{v}/{sessionId}/jumpstart-stp/1-begin` | — | `JumpStartBeginResponse` |
| `PUT` | `/estimating/v{v}/{sessionId}/jumpstart-stp/2-continue` | `DisambiguationRequest` | `DisambiguationResponse` |
| `PUT` | `/estimating/v{v}/{sessionId}/jumpstart-stp/3-process` | `BuildEstimateRequest` | `BuildEstimateResponse` |
| `PUT` | `/estimating/v{v}/{sessionId}/jumpstart-stp/4-central-review` | `CentralReviewRequest`, `?idempotencyToken` | `Response<Unit>` |

---

## 7. Attachments

### Download/Delete (main service URL)

| Method | Path | Headers | Response |
|--------|------|---------|----------|
| `GET` | `api/rfmobile/attachment/image/{guid}` | `Content-Type: image/jpeg` | `ResponseBody` |
| `GET` | `api/rfmobile/attachment/thumbnail/{guid}` | `Content-Type: image/jpeg` | `ResponseBody` |
| `GET` | `api/rfmobile/attachment/document/{guid}` | `Content-Type: application/pdf` | `ResponseBody` |
| `POST` | `api/rfmobile/attachment/batchAddHeaders` | — | `ApiResult<AttachmentBatchAddHeadersResponse>` |
| `POST` | `api/rfmobile/attachment/deletePhoto` | `AttachmentDeleteRequest` | `ApiResult<?>` |
| `POST` | `api/rfmobile/attachment/retakePhoto` | `AttachmentRetakeRequest` | `ApiResult<?>` |

### Upload (attachment download host — slightly different base)

| Method | Path | Multipart Parts | Response |
|--------|------|-----------------|----------|
| `POST` | `RFMobileMVCAttachment/addPhoto2/` | photo, photoThumbnail, attachmentID, workFileID, classification, label, captureSource, imageTagType, parts | `ApiResult<WorkFile>` |
| `POST` | `RFMobileMVCAttachment/importPhoto/` | Authorization header, photo, photoThumbnail, attachmentID, workFileID, captureSource, parts | `ApiResult<WorkFile>` |
| `POST` | `RFMobileMvcAttachment/upload` | photo, photoThumbnail, attachmentGuid, extension, attachmentType, captureSource, parts | `ApiResult<?>` |

---

## 8. Diagnostic Scans

**Base**: `https://api.platform.cccis.com` (Palestra)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `api/rfmobile/scans/{reportId}` | — | `ApiResult<DiagnosticsScanReport>` |
| `GET` | `api/rfmobile/scans` | `?repairFacilityID`, `?phaseFlags`, `?typeFlags`, `?assignedToUser`, `?searchTerms` | `ApiResult<DiagnosticsScanRecentResponse>` |

---

## 9. Vehicle / VIN

**Base**: cloud services host, versioned (default v3)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `/api/vehicle/v{v}/standardvehicles/{id}` | — | `StandardVehicle` |
| `GET` | `/api/vehicle/v{v}/standardvehicles` | `?vin`, `?buildSheetsEnabled`, `?carrierCode` (default `C1RF`), `?claimId` (default `1`), `?bsRequestApp` (default `CCCONE_RF_MOB`) | `StandardVehicleResponse` |
| `GET` | `/api/vehicle/v{v}/vehicleoptiongroups` | `?SetCode`, `?OptionGroupCode` | `List<VehicleOptionGroup>` |
| `POST` | `api/rfmobile/workfile/decodeVin` | `VinDecodeRequest` | `ApiResult<VinDecodeResponse>` |

---

## 10. Payroll — Core

**Base**: cloud services host, versioned (default v1)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `api/hr-payroll/v{v}/{userId}/pay-sheets/{workerId}/my-pay` | — | `GetMyPayResponse` |
| `GET` | `api/hr-payroll/v{v}/{userId}/pay-sheets/{paysheetId}` | — | `GetPaysheetByIdResponse` |
| `GET` | `api/hr-payroll/v{v}/{userId}/time-cards/{timeCardSessionId}` | — | `GetTimecardSessionByIdResponse` |
| `GET` | `api/hr-payroll/v{v}/{userId}/pay-sheets/{paysheetId}/ro-pay-history` | `?workerId`, `?repairOrderId`, `?laborAccountId` | `List<PayHistoryByROResult>` |
| `GET` | `api/hr-payroll/v{v}/{userId}/pay-requests/{paysheetId}` | — | `GetPayRequestsResponse` |
| `GET` | `api/hr-payroll/v{v}/{userId}/other-pay-requests/{workerId}/histories` | `?paysheetId`, `?payRequestType`, `?otherPayRequestId` | `GetOtherPayRequestHistoryResponse` |
| `GET` | `api/hr-payroll/v{v}/{userId}/labor-pay-requests/{workerId}/histories` | `?repairOrderId`, `?laborAccountId` | `GetLaborPayRequestHistoryResponse` |
| `POST` | `api/hr-payroll/v{v}/{userId}/labor-pay-requests` | `CreateLaborPayRequest` | `CreateLaborPayResponse` |
| `POST` | `api/hr-payroll/v{v}/{userId}/other-pay-requests` | `CreateOtherPayRequest` | `CreateOtherPayResponse` |

---

## 11. Payroll — HR Management

**Base**: cloud services host, versioned (default v1)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `/api/hrmgmt/v{v}/companies/{repairerId}/payrolls/{workerId}/my-pay` | — | `HREmployeePayrollResponse` |
| `GET` | `/api/hrmgmt/v{v}/dashboards/{repairerId}/employee-exceptions` | — | `EmployeeExceptionResponse` |
| `GET` | `/api/hrmgmt/v{v}/companies/{repairerId}/payrolls/{payPeriod}/employees/{workerId}/paystub` | — | `GetPayStubResponse` |
| `GET` | `/api/hrmgmt/v{v}/contractors/{workerId}/pay-statements` | `?currentPage` | `PayStatementsResponse` |
| `GET` | `/api/hrmgmt/v{v}/contractors/{workerId}/pay-statements/{contractorPaymentId}` | — | `GetPayStubResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/paystubs` | — | `GetClearComponentURLResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/tax-documents` | — | `GetClearComponentURLResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/ssn` | — | `GetClearComponentURLResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/withholdings` | — | `GetClearComponentURLResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/payment` | — | `GetClearComponentURLResponse` |
| `POST` | `/api/hrmgmt/v{v}/companies/{repairerId}/employee-components/{workerId}/onboard` | — | `GetClearComponentURLResponse` |

---

## 12. Workers

| Method | Path | Body | Response |
|--------|------|------|----------|
| `GET` | `api/rfmobile/worker/{repairFacilityID}` | — | `ApiResult<Worker>` |
| `PUT` | `api/rfmobile/worker` | `Worker` | `ApiResult<Object>` |
| `POST` | `api/rfmobile/worker/updatePhoto` | `ServiceWriterPhotoUpsertRequest` (JSON) | `ApiResult<Object>` |

---

## 13. Calendar

| Method | Path | Response |
|--------|------|----------|
| `GET` | `api/rfmobile/calendar/{repairFacilityId}` | `ApiResult<List<CalendarEvent>>` |

---

## 14. Reference Data

| Method | Path | Body | Response |
|--------|------|------|----------|
| `POST` | `api/rfmobile/referenceData` | `ReferenceDataRequest` | `ApiResult<ReferenceData>` |

---

## 15. Total Loss Prediction

| Method | Path | Body | Response |
|--------|------|------|----------|
| `PUT` | `api/rfmobile/prediction/totalloss` | `RFAppTotalLossPredictionRequest` | `Response<Unit>` |

---

## 16. Feedback

| Method | Path | Body | Response |
|--------|------|------|----------|
| `POST` | `api/rfmobile/feedback` | `SubmitFeedbackRequest` | `ApiResult<Object>` |

---

## 17. Quick Chat (CXP)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `api/qc/v{v}/chat/{carrierCode}/{claimNumber}` | `?user`, `?session`, `?app_id` (default 5), `?sn`, `?name` | `CxpQuickChatResponse` |

---

## 18. Notifications (Beamer)

| Method | Path | Params | Response |
|--------|------|--------|----------|
| `GET` | `/v{v}/unread/count` | `?userId`, `?filter` | `BeamerFeedResponse` |

---

## 19. Repairer Settings

| Method | Path | Response |
|--------|------|----------|
| `GET` | `api/repairer-setting/v{v}/{userId}/repairer/{repairerId}` | `GetRepairerSettingResponse` |

---

## 20. Labor Accounts

| Method | Path | Response |
|--------|------|----------|
| `GET` | `api/configuration/v{v}/{userId}/accounts/labor` | `GetLaborAccountsResponse` |

---

## IDM Error Codes

| Code | Meaning |
|------|---------|
| IDM-001 | User Not Found in Database |
| IDM-002 | Enrichment Service exception |
| IDM-003 | Max User Limit Reached |
| IDM-004 | Security role requires CCC ONE Mobile access |
| IDM-005 | Invalid Password Length |
| IDM-006 | Cross-company admin rejected |
| IDM-007 | Invalid Invitation Key/Code |
| IDM-008 | Invitation key expired |
| IDM-009 | User already exists (same company) |
| IDM-010 | Password: 7-20 chars, upper+lower+number |
| IDM-011 | New password = previous |
| IDM-012 | Old password mismatch |
| IDM-013 | Username in use by another company |
| IDM-014 | dl_cust_id/xref mapping error |
| IDM-015 | User deactivated |
| IDM-016 | Max user count is zero |
| IDM-017 | Account inactive on server |
| IDM-018 | Click-On agreement not completed |
| IDM-099 | Fatal System Error |

## OAM Error Codes

| Code | Meaning |
|------|---------|
| OAM-001 | Invalid username or password |
| OAM-002 | Account locked |
| OAM-003 | Exceeded login attempts |
| OAM-004 | Account disabled |
| OAM-005 | Account expired |
| OAM-006 | Password expired |
| OAM-007 | Inactive |
