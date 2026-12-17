"""CCC ONE API client — reverse-engineered from APK v26.15 and UWP Touch/Lobby apps.

Covers six endpoint families:
  - RF Mobile (ONEWeb)       — workfiles, tasks, attachments, scans, workers, calendar
  - Cloud Services           — vehicle, payroll, HR, quick-chat, configuration
  - EaaS (Estimating)        — sessions, jumpstart, buildsheet
  - ONETouch (Estimating)    — 47 function codes via compressed JSON protocol
  - Diagnostic Scan (Apigee) — scan reports
  - Motor/VIL                — VIN lookup, labor/refinish guides

Four environments: prod, qa, ct (client-test), int (integration).
Auth: Okta OAuth2 PKCE (see auth.py).
"""

import json
from pathlib import Path
from typing import Optional
from urllib.parse import urljoin

import requests

CONFIG_DIR = Path.home() / ".ccc-one"
CONFIG_FILE = CONFIG_DIR / "config.json"
TOKEN_FILE = CONFIG_DIR / "token.json"

ENVIRONMENTS = {
    "prod": {
        "web": "https://services.mycccportal.com/CCCOne/RF/ONEWeb/",
        "cloud": "https://services.cccone.com",
        "eaas": "https://estimate.cccone.com",
        "onecore": "https://services.mycccportal.com/cccone/rf/onecore/",
        "onetouch": "https://services.mycccportal.com/cccone/rf/ONETouch",
        "parts": "https://truepartsws.cccis.com/",
        "diag": "https://api.platform.cccis.com",
        "motor": "https://vil.motor.com/connector",
        "okta_issuer": "https://auth.cccis.com/oauth2/aus9btgruxpYc6pgK4x7",
        "okta_client_id": "0oabvb4q06SF5B9QP4x7",
    },
    "qa": {
        "web": "https://servicesqa.mycccportal.com/CCCOne/RF/ONEWeb/",
        "cloud": "https://qa.services.cccone.com",
        "eaas": "https://qa.estimate.cccone.com",
        "onecore": "https://servicesqa.mycccportal.com/cccone/rf/onecore/",
        "onetouch": "https://servicesqa.mycccportal.com/cccone/rf/ONETouch",
        "parts": "https://truepartswsqa.cccis.com/",
        "diag": "https://api.palestra.cccis.com",
        "motor": "https://alpha-vil.motor.com/connector",
        "okta_issuer": "https://qacccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8",
        "okta_client_id": "0oa1b0tnhpnfoYj5i0h8",
    },
    "ct": {
        "web": "https://servicesct.mycccportal.com/CCCOne/RF/ONEWeb/",
        "cloud": "https://ct.services.cccone.com",
        "eaas": "https://ct.estimate.cccone.com",
        "onecore": "https://servicesct.mycccportal.com/cccone/rf/onecore/",
        "onetouch": "https://servicesct.mycccportal.com/cccone/rf/ONETouch",
        "parts": "https://truepartswsct.cccis.com/",
        "diag": "https://api.palestra.cccis.com",
        "motor": "https://alpha-vil.motor.com/connector",
        "okta_issuer": "https://ctauth.cccis.com/oauth2/aus1buoi7fcDnHxAP0h8",
        "okta_client_id": "0oa1buoi7fcDnHxAP0h8",
    },
    "int": {
        "web": "https://servicesint.mycccportal.com/CCCOne/RF/ONEWeb/",
        "cloud": "https://in.services.cccone.com",
        "eaas": "https://in.estimate.cccone.com",
        "onecore": "https://servicesint.mycccportal.com/cccone/rf/onecore/",
        "onetouch": "https://servicesint.mycccportal.com/CCCOne/rf/ONETouch",
        "parts": "https://truepartswsint.cccis.com/",
        "diag": "https://api.palestra.cccis.com",
        "motor": "https://alpha-vil.motor.com/connector",
        "okta_issuer": "https://intcccis.oktapreview.com/oauth2/aus1b0tnhpnfoYj5i0h8",
        "okta_client_id": "0oa1b0tnhpnfoYj5i0h8",
    },
}

FUNCTION_CODES = {
    "F0000": "InternalServerMessage",
    "F0030": "SubmitFeedback",
    "F0100": "GetReferenceData",
    "F0101": "GetCacheableData",
    "F0300": "WorkfileSearch",
    "F0325": "WorkfileGetSingle",
    "F0326": "WorkfileUpsert",
    "F0330": "WorkfileCreate",
    "F0344": "WorkfileRelease",
    "F0352": "NewOpportunity",
    "F0380": "ConvertToRepairOrder",
    "F0390": "WorkerTaskUpsert",
    "F0460": "GetDuplicateClaim",
    "F0465": "UpsertUserClientFeature",
    "F0496": "UpdateSopItem",
    "F0497": "UpdateSopStaticData",
    "F0600": "UploadAttachment",
    "F0610": "UploadAttachmentThumbnail",
    "F0620": "UploadCustomerVisitAttachment",
    "F0700": "VehicleOptionGroupGetSingle",
    "F1121": "GetRepairFacilityById",
    "F1160": "GetAllProfileUpdateTimes",
    "F1310": "CreateElectronicPurchaseOrder",
    "F2140": "SearchExistingCustomers",
    "F2481": "GetWorkfileWithRepairPlans",
    "F2490": "UpsertCustomerVisitRepairPlan",
    "F2499": "GetProductionSchedule",
    "F2600": "GetWorkHoursCalendar",
    "F4000": "SearchPartsDashboard",
    "F4100": "VinDecode",
    "F4101": "MotorChapterSearch",
    "F4110": "GetUserMessages",
    "F4140": "DeleteUserMessage",
    "F4400": "SearchLaborDashboard",
    "F5412": "CreateVendorQuote",
    "F5420": "GetVendorQuotesByWorkfile",
    "F5620": "GetDealerManagementRepairOrderLink",
    "F7597": "GetRepairFacilityIsvAppData",
    "F7598": "ExportWorkfile",
    "F9210": "GetWorker",
    "F9220": "UpdateWorker",
    "F9500": "SearchVendor",
    "F9505": "GetVendors",
    "F9506": "GetVendorsByRepairFacility",
    "F10000": "GetNotificationContactsByWorkfileId",
    "F11000": "AllocatePromotionCode",
    "F11001": "CheckPromotionAllocation",
}


def load_config() -> dict:
    if CONFIG_FILE.exists():
        return json.loads(CONFIG_FILE.read_text())
    return {}


def save_config(cfg: dict):
    CONFIG_DIR.mkdir(parents=True, exist_ok=True)
    CONFIG_FILE.write_text(json.dumps(cfg, indent=2))


def get_env(env_name: Optional[str] = None) -> dict:
    name = env_name or load_config().get("environment", "prod")
    if name not in ENVIRONMENTS:
        raise ValueError(f"Unknown environment: {name}. Valid: {list(ENVIRONMENTS)}")
    return ENVIRONMENTS[name]


def load_token() -> Optional[dict]:
    if TOKEN_FILE.exists():
        return json.loads(TOKEN_FILE.read_text())
    return None


def save_token(token_data: dict):
    CONFIG_DIR.mkdir(parents=True, exist_ok=True)
    TOKEN_FILE.write_text(json.dumps(token_data, indent=2))


class CccOneClient:
    """HTTP client wrapping all CCC ONE API endpoints."""

    def __init__(self, env: str = "prod", token: Optional[str] = None):
        self.env_name = env
        self.env_config = get_env(env)
        self.token = token
        self.session = requests.Session()
        if token:
            self.session.headers["Authorization"] = f"Bearer {token}"
        self.session.headers["Content-Type"] = "application/json"
        self.session.headers["Accept"] = "application/json"

    def _web(self, path: str, **kw) -> requests.Response:
        return self.session.request(url=urljoin(self.env_config["web"], path), **kw)

    def _cloud(self, path: str, **kw) -> requests.Response:
        return self.session.request(url=urljoin(self.env_config["cloud"], path), **kw)

    def _eaas(self, path: str, **kw) -> requests.Response:
        return self.session.request(url=urljoin(self.env_config["eaas"], path), **kw)

    def _touch(self, path: str, **kw) -> requests.Response:
        return self.session.request(url=self.env_config["onetouch"] + path, **kw)

    # ── Auth ──────────────────────────────────────────────────────

    def login(self, username: str, password: str) -> dict:
        r = self._web("api/rfmobile/login", method="POST",
                       json={"username": username, "password": password})
        r.raise_for_status()
        return r.json()

    def secure_login(self, username: str, password: str) -> dict:
        r = self._web("api/rfmobile/secure/login", method="POST",
                       json={"username": username, "password": password})
        r.raise_for_status()
        return r.json()

    def logout(self) -> dict:
        r = self._web("api/rfmobile/logout", method="POST")
        r.raise_for_status()
        return r.json()

    # ── Workfiles ─────────────────────────────────────────────────

    def workfile_create(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def workfile_get(self, workfile_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfile/{workfile_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def workfile_estimate(self, workfile_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfile/{workfile_id}/estimate", method="GET")
        r.raise_for_status()
        return r.json()

    def workfile_parts_status(self, workfile_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfile/{workfile_id}/partstatus", method="GET")
        r.raise_for_status()
        return r.json()

    def workfile_work_orders(self, workfile_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfile/{workfile_id}/workorders", method="GET")
        r.raise_for_status()
        return r.json()

    def workfile_work_order(self, workfile_id: str, labor_assignment_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfile/{workfile_id}/workorder/{labor_assignment_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def workfile_update_phase(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile/phase", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def workfile_update_sop_item(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile/updateSopItem", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def workfile_update(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile/update2", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def workfile_update_with_lock(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile/updateWithLock", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def workfiles_list(self, facility_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfiles/{facility_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def workfiles_assigned(self, facility_id: str) -> dict:
        r = self._web(f"api/rfmobile/workfiles/{facility_id}/assigned", method="GET")
        r.raise_for_status()
        return r.json()

    # ── Tasks ─────────────────────────────────────────────────────

    def task_create(self, workfile_id: str, data: dict) -> dict:
        r = self._web(f"api/rfmobile/workfiles/{workfile_id}/tasks", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def tasks_list(self) -> dict:
        r = self._web("api/rfmobile/tasks", method="GET")
        r.raise_for_status()
        return r.json()

    def task_get(self, task_id: str) -> dict:
        r = self._web(f"api/rfmobile/tasks/{task_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def task_update(self, workfile_id: str, task_id: str, data: dict) -> dict:
        r = self._web(f"api/rfmobile/workfiles/{workfile_id}/tasks/{task_id}", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    # ── Attachments ───────────────────────────────────────────────

    def attachment_batch_add(self, data: dict) -> dict:
        r = self._web("api/rfmobile/attachment/batchAddHeaders", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def attachment_delete_photo(self, data: dict) -> dict:
        r = self._web("api/rfmobile/attachment/deletePhoto", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def attachment_image(self, guid: str) -> bytes:
        r = self._web(f"api/rfmobile/attachment/image/{guid}", method="GET")
        r.raise_for_status()
        return r.content

    def attachment_thumbnail(self, guid: str) -> bytes:
        r = self._web(f"api/rfmobile/attachment/thumbnail/{guid}", method="GET")
        r.raise_for_status()
        return r.content

    def attachment_document(self, guid: str) -> bytes:
        r = self._web(f"api/rfmobile/attachment/document/{guid}", method="GET")
        r.raise_for_status()
        return r.content

    # ── Calendar ──────────────────────────────────────────────────

    def calendar_get(self, facility_id: str) -> dict:
        r = self._web(f"api/rfmobile/calendar/{facility_id}", method="GET")
        r.raise_for_status()
        return r.json()

    # ── Workers ───────────────────────────────────────────────────

    def workers_list(self, facility_id: str) -> dict:
        r = self._web(f"api/rfmobile/worker/{facility_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def worker_update(self, data: dict) -> dict:
        r = self._web("api/rfmobile/worker", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    # ── Diagnostic Scans ──────────────────────────────────────────

    def scans_list(self) -> dict:
        r = self._web("api/rfmobile/scans", method="GET")
        r.raise_for_status()
        return r.json()

    def scan_report(self, report_id: str) -> dict:
        r = self._web(f"api/rfmobile/scans/{report_id}", method="GET")
        r.raise_for_status()
        return r.json()

    # ── Notes ─────────────────────────────────────────────────────

    def add_note(self, data: dict) -> dict:
        r = self._web("api/rfmobile/workfile/addnote", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    # ── VIN ───────────────────────────────────────────────────────

    def decode_vin(self, vin: str) -> dict:
        r = self._web("api/rfmobile/workfile/decodeVin", method="POST", json={"vin": vin})
        r.raise_for_status()
        return r.json()

    # ── Reference Data ────────────────────────────────────────────

    def reference_data(self, data: dict) -> dict:
        r = self._web("api/rfmobile/referenceData", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    # ── Feedback / Error ──────────────────────────────────────────

    def submit_feedback(self, data: dict) -> dict:
        r = self._web("api/rfmobile/feedback", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def report_error(self, data: dict) -> dict:
        r = self._web("api/rfmobile/error", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    # ── Total Loss ────────────────────────────────────────────────

    def total_loss_predict(self, data: dict) -> dict:
        r = self._web("api/rfmobile/prediction/totalloss", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    # ── Estimating (EaaS) ─────────────────────────────────────────

    def estimate_session_create(self, ver: int, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/sessions", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def estimate_session_delete(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/sessions", method="DELETE")
        r.raise_for_status()
        return r.json()

    def estimate_vehicle_options(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/vehicles/inspected/options", method="GET")
        r.raise_for_status()
        return r.json()

    def estimate_attachments(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/attachments", method="GET")
        r.raise_for_status()
        return r.json()

    def estimate_events(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/events", method="GET")
        r.raise_for_status()
        return r.json()

    def estimate_save(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/save", method="POST")
        r.raise_for_status()
        return r.json()

    def estimate_update_vehicle(self, ver: int, session_id: str, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/vehicles/inspected", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    def estimate_apply_buildsheet(self, ver: int, session_id: str, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/vehicles/inspected/apply-buildsheet", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    # ── Jumpstart ─────────────────────────────────────────────────

    def jumpstart_begin(self, ver: int, session_id: str) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/jumpstart-stp/1-begin", method="GET")
        r.raise_for_status()
        return r.json()

    def jumpstart_continue(self, ver: int, session_id: str, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/jumpstart-stp/2-continue", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    def jumpstart_process(self, ver: int, session_id: str, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/jumpstart-stp/3-process", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    def jumpstart_review(self, ver: int, session_id: str, data: dict) -> dict:
        r = self._eaas(f"/estimating/v{ver}/{session_id}/jumpstart-stp/4-central-review", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    # ── Vehicle Service ───────────────────────────────────────────

    def vehicles_list(self, ver: int) -> dict:
        r = self._cloud(f"/api/vehicle/v{ver}/standardvehicles", method="GET")
        r.raise_for_status()
        return r.json()

    def vehicle_get(self, ver: int, vehicle_id: str) -> dict:
        r = self._cloud(f"/api/vehicle/v{ver}/standardvehicles/{vehicle_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def vehicle_option_groups(self, ver: int) -> dict:
        r = self._cloud(f"/api/vehicle/v{ver}/vehicleoptiongroups", method="GET")
        r.raise_for_status()
        return r.json()

    # ── Configuration ─────────────────────────────────────────────

    def labor_accounts(self, ver: int, user_id: str) -> dict:
        r = self._cloud(f"api/configuration/v{ver}/{user_id}/accounts/labor", method="GET")
        r.raise_for_status()
        return r.json()

    def repairer_settings(self, ver: int, user_id: str, repairer_id: str) -> dict:
        r = self._cloud(f"api/repairer-setting/v{ver}/{user_id}/repairer/{repairer_id}", method="GET")
        r.raise_for_status()
        return r.json()

    # ── Payroll ───────────────────────────────────────────────────

    def payroll_my_pay(self, ver: int, user_id: str, worker_id: str) -> dict:
        r = self._cloud(f"api/hr-payroll/v{ver}/{user_id}/pay-sheets/{worker_id}/my-pay", method="GET")
        r.raise_for_status()
        return r.json()

    def payroll_labor_history(self, ver: int, user_id: str, worker_id: str) -> dict:
        r = self._cloud(f"api/hr-payroll/v{ver}/{user_id}/labor-pay-requests/{worker_id}/histories", method="GET")
        r.raise_for_status()
        return r.json()

    def payroll_pay_sheet(self, ver: int, user_id: str, paysheet_id: str) -> dict:
        r = self._cloud(f"api/hr-payroll/v{ver}/{user_id}/pay-sheets/{paysheet_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def payroll_time_card(self, ver: int, user_id: str, time_card_session_id: str) -> dict:
        r = self._cloud(f"api/hr-payroll/v{ver}/{user_id}/time-cards/{time_card_session_id}", method="GET")
        r.raise_for_status()
        return r.json()

    # ── HR Management ─────────────────────────────────────────────

    def hr_contractor_statement(self, ver: int, worker_id: str, payment_id: str) -> dict:
        r = self._cloud(f"/api/hrmgmt/v{ver}/contractors/{worker_id}/pay-statements/{payment_id}", method="GET")
        r.raise_for_status()
        return r.json()

    def hr_employee_exceptions(self, ver: int, repairer_id: str) -> dict:
        r = self._cloud(f"/api/hrmgmt/v{ver}/dashboards/{repairer_id}/employee-exceptions", method="GET")
        r.raise_for_status()
        return r.json()

    # ── CXP Quick Chat ────────────────────────────────────────────

    def quick_chat(self, ver: int, carrier_code: str, claim_number: str) -> dict:
        r = self._cloud(f"api/qc/v{ver}/chat/{carrier_code}/{claim_number}", method="GET")
        r.raise_for_status()
        return r.json()

    # ── ONETouch Estimating (from UWP decompilation) ──────────────

    def touch_connection(self) -> dict:
        r = self._touch("/api/connection", method="GET")
        r.raise_for_status()
        return {"status": r.status_code, "connected": True}

    def touch_login(self, data: dict) -> dict:
        r = self._touch("/api/login", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def touch_error_report(self, data: dict) -> dict:
        r = self._touch("/api/errorreport", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def touch_function(self, function_code: str, data: dict) -> dict:
        if function_code not in FUNCTION_CODES:
            raise ValueError(f"Unknown function: {function_code}. Valid: {list(FUNCTION_CODES)}")
        r = self._touch(f"/api/function/{function_code}", method="POST", json=data)
        r.raise_for_status()
        return r.json()

    def touch_function_put(self, function_code: str, data: dict) -> dict:
        if function_code not in FUNCTION_CODES:
            raise ValueError(f"Unknown function: {function_code}. Valid: {list(FUNCTION_CODES)}")
        r = self._touch(f"/api/function/{function_code}", method="PUT", json=data)
        r.raise_for_status()
        return r.json()

    def touch_file_download(self, guid: str) -> bytes:
        r = self._touch(f"/api/file?attachmentguid={guid}", method="GET")
        r.raise_for_status()
        return r.content

    def touch_image_download(self, guid: str) -> bytes:
        r = self._touch(f"/api/image?attachmentguid={guid}", method="GET")
        r.raise_for_status()
        return r.content

    def touch_thumbnail_download(self, guid: str) -> bytes:
        r = self._touch(f"/api/thumbnail?attachmentguid={guid}", method="GET")
        r.raise_for_status()
        return r.content
