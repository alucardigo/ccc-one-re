"""CCC ONE MCP Server — expose the full reverse-engineered API as MCP tools.

Run:  python -m ccc_one.mcp_server
Or:   uv run ccc-one-mcp

Requires a valid Okta token (run `ccc-one login` or use set_token tool).
"""

import json
import logging
from typing import Optional

from mcp.server.fastmcp import FastMCP

from .client import (
    CccOneClient, ENVIRONMENTS, FUNCTION_CODES,
    load_config, save_config, load_token, save_token, get_env,
)

log = logging.getLogger(__name__)

mcp = FastMCP(
    "CCC ONE Repair Facility",
    instructions=(
        "CCC ONE Repair Facility API — reverse-engineered from APK v26.15 and "
        "UWP Touch/Lobby apps. Covers workfiles, estimating, tasks, attachments, "
        "vehicle/VIN, diagnostic scans, workers, payroll, HR, and 47 ONETouch "
        "estimating functions. Requires Okta OAuth2 PKCE authentication. "
        "Use set_environment to switch between prod/qa/ct/int. "
        "Use set_token to provide an access token."
    ),
)


def _client() -> CccOneClient:
    cfg = load_config()
    env = cfg.get("environment", "prod")
    token_data = load_token()
    token = token_data["access_token"] if token_data else None
    return CccOneClient(env=env, token=token)


def _safe_call(fn, *args, **kwargs) -> str:
    try:
        result = fn(*args, **kwargs)
        if isinstance(result, bytes):
            return f"[binary data, {len(result)} bytes]"
        return json.dumps(result, indent=2, default=str)
    except Exception as e:
        return json.dumps({"error": str(e)}, indent=2)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Configuration
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def list_environments() -> str:
    """List all CCC ONE environments with their URLs and Okta config."""
    return json.dumps(ENVIRONMENTS, indent=2)


@mcp.tool()
def set_environment(env: str) -> str:
    """Switch environment. Valid: prod, qa, ct, int."""
    if env not in ENVIRONMENTS:
        return json.dumps({"error": f"Unknown: {env}. Valid: {list(ENVIRONMENTS)}"})
    cfg = load_config()
    cfg["environment"] = env
    save_config(cfg)
    return json.dumps({"environment": env, "urls": ENVIRONMENTS[env]}, indent=2)


@mcp.tool()
def get_current_config() -> str:
    """Show current environment, auth status, and config path."""
    cfg = load_config()
    token_data = load_token()
    return json.dumps({
        "environment": cfg.get("environment", "prod"),
        "authenticated": bool(token_data and token_data.get("access_token")),
        "token_scope": token_data.get("scope") if token_data else None,
        "config_dir": str(load_config.__module__),
    }, indent=2)


@mcp.tool()
def set_token(access_token: str, refresh_token: Optional[str] = None) -> str:
    """Store an OAuth2 access token (and optional refresh token)."""
    data = {"access_token": access_token}
    if refresh_token:
        data["refresh_token"] = refresh_token
    save_token(data)
    return json.dumps({"stored": True, "has_refresh": bool(refresh_token)})


@mcp.tool()
def list_function_codes() -> str:
    """List all 47 ONETouch estimating function codes (from UWP decompilation)."""
    return json.dumps(FUNCTION_CODES, indent=2)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Auth
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def auth_login(env: str = "prod") -> str:
    """Interactive Okta PKCE login — opens browser, captures code, exchanges for tokens."""
    from .auth import login_interactive
    return _safe_call(login_interactive, env)


@mcp.tool()
def auth_refresh(env: str = "prod") -> str:
    """Refresh access token using stored refresh token."""
    from .auth import refresh_token as _refresh
    return _safe_call(_refresh, env)


@mcp.tool()
def auth_login_legacy(username: str, password: str) -> str:
    """Legacy RF Mobile login (username/password, may not work on all environments)."""
    return _safe_call(_client().login, username, password)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Workfiles
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def workfile_list(facility_id: str) -> str:
    """List all workfiles for a repair facility."""
    return _safe_call(_client().workfiles_list, facility_id)


@mcp.tool()
def workfile_list_assigned(facility_id: str) -> str:
    """List workfiles assigned to current user at a facility."""
    return _safe_call(_client().workfiles_assigned, facility_id)


@mcp.tool()
def workfile_get(workfile_id: str) -> str:
    """Get full workfile details by ID."""
    return _safe_call(_client().workfile_get, workfile_id)


@mcp.tool()
def workfile_create(data: str) -> str:
    """Create a new workfile. Pass JSON data as string."""
    return _safe_call(_client().workfile_create, json.loads(data))


@mcp.tool()
def workfile_update(data: str) -> str:
    """Update a workfile. Pass JSON data as string."""
    return _safe_call(_client().workfile_update, json.loads(data))


@mcp.tool()
def workfile_update_with_lock(data: str) -> str:
    """Update a workfile with optimistic lock. Pass JSON data as string."""
    return _safe_call(_client().workfile_update_with_lock, json.loads(data))


@mcp.tool()
def workfile_update_phase(data: str) -> str:
    """Update workfile repair phase. Pass JSON data as string."""
    return _safe_call(_client().workfile_update_phase, json.loads(data))


@mcp.tool()
def workfile_update_sop_item(data: str) -> str:
    """Update SOP (Standard Operating Procedure) item. Pass JSON data as string."""
    return _safe_call(_client().workfile_update_sop_item, json.loads(data))


@mcp.tool()
def workfile_estimate(workfile_id: str) -> str:
    """Get the estimate for a workfile."""
    return _safe_call(_client().workfile_estimate, workfile_id)


@mcp.tool()
def workfile_parts_status(workfile_id: str) -> str:
    """Get parts order status for a workfile."""
    return _safe_call(_client().workfile_parts_status, workfile_id)


@mcp.tool()
def workfile_work_orders(workfile_id: str) -> str:
    """Get all work orders (labor assignments) for a workfile."""
    return _safe_call(_client().workfile_work_orders, workfile_id)


@mcp.tool()
def workfile_work_order_detail(workfile_id: str, labor_assignment_id: str) -> str:
    """Get a specific work order detail."""
    return _safe_call(_client().workfile_work_order, workfile_id, labor_assignment_id)


@mcp.tool()
def workfile_add_note(data: str) -> str:
    """Add a note to a workfile. Pass JSON data as string."""
    return _safe_call(_client().add_note, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Tasks
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def task_list() -> str:
    """List all tasks for the current user."""
    return _safe_call(_client().tasks_list)


@mcp.tool()
def task_get(task_id: str) -> str:
    """Get task details by ID."""
    return _safe_call(_client().task_get, task_id)


@mcp.tool()
def task_create(workfile_id: str, data: str) -> str:
    """Create a task on a workfile. Pass JSON data as string."""
    return _safe_call(_client().task_create, workfile_id, json.loads(data))


@mcp.tool()
def task_update(workfile_id: str, task_id: str, data: str) -> str:
    """Update a task. Pass JSON data as string."""
    return _safe_call(_client().task_update, workfile_id, task_id, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Vehicle / VIN
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def vin_decode(vin: str) -> str:
    """Decode a Vehicle Identification Number (VIN)."""
    return _safe_call(_client().decode_vin, vin)


@mcp.tool()
def vehicle_get(vehicle_id: str, api_version: int = 3) -> str:
    """Get vehicle details by ID from the Cloud Vehicle Service."""
    return _safe_call(_client().vehicle_get, api_version, vehicle_id)


@mcp.tool()
def vehicle_option_groups(api_version: int = 1) -> str:
    """List vehicle option groups."""
    return _safe_call(_client().vehicle_option_groups, api_version)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Attachments
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def attachment_get_image(guid: str) -> str:
    """Download an attachment image by GUID. Returns size info (binary)."""
    return _safe_call(_client().attachment_image, guid)


@mcp.tool()
def attachment_get_thumbnail(guid: str) -> str:
    """Download an attachment thumbnail by GUID. Returns size info (binary)."""
    return _safe_call(_client().attachment_thumbnail, guid)


@mcp.tool()
def attachment_get_document(guid: str) -> str:
    """Download an attachment document (PDF) by GUID. Returns size info (binary)."""
    return _safe_call(_client().attachment_document, guid)


@mcp.tool()
def attachment_batch_add(data: str) -> str:
    """Batch add attachment headers. Pass JSON data as string."""
    return _safe_call(_client().attachment_batch_add, json.loads(data))


@mcp.tool()
def attachment_delete(data: str) -> str:
    """Delete an attachment photo. Pass JSON data as string."""
    return _safe_call(_client().attachment_delete_photo, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Diagnostic Scans
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def scan_list() -> str:
    """List all diagnostic scan reports."""
    return _safe_call(_client().scans_list)


@mcp.tool()
def scan_get(report_id: str) -> str:
    """Get a diagnostic scan report by ID."""
    return _safe_call(_client().scan_report, report_id)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Workers
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def worker_list(facility_id: str) -> str:
    """List all workers at a repair facility."""
    return _safe_call(_client().workers_list, facility_id)


@mcp.tool()
def worker_update(data: str) -> str:
    """Update worker data. Pass JSON data as string."""
    return _safe_call(_client().worker_update, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Calendar
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def calendar_get(facility_id: str) -> str:
    """Get the work-hours calendar for a repair facility."""
    return _safe_call(_client().calendar_get, facility_id)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Estimating (EaaS)
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def estimate_session_create(data: str, api_version: int = 1) -> str:
    """Create an estimating session (EaaS). Pass JSON data as string."""
    return _safe_call(_client().estimate_session_create, api_version, json.loads(data))


@mcp.tool()
def estimate_session_delete(session_id: str, api_version: int = 1) -> str:
    """Close/delete an estimating session."""
    return _safe_call(_client().estimate_session_delete, api_version, session_id)


@mcp.tool()
def estimate_vehicle_options(session_id: str, api_version: int = 1) -> str:
    """Get vehicle options for an estimating session."""
    return _safe_call(_client().estimate_vehicle_options, api_version, session_id)


@mcp.tool()
def estimate_attachments(session_id: str, api_version: int = 1) -> str:
    """Get attachments for an estimating session."""
    return _safe_call(_client().estimate_attachments, api_version, session_id)


@mcp.tool()
def estimate_events(session_id: str, api_version: int = 1) -> str:
    """Get events for an estimating session."""
    return _safe_call(_client().estimate_events, api_version, session_id)


@mcp.tool()
def estimate_save(session_id: str, api_version: int = 1) -> str:
    """Save an estimating session."""
    return _safe_call(_client().estimate_save, api_version, session_id)


@mcp.tool()
def estimate_update_vehicle(session_id: str, data: str, api_version: int = 1) -> str:
    """Update inspected vehicle in an estimating session. Pass JSON data as string."""
    return _safe_call(_client().estimate_update_vehicle, api_version, session_id, json.loads(data))


@mcp.tool()
def estimate_apply_buildsheet(session_id: str, data: str, api_version: int = 1) -> str:
    """Apply OEM buildsheet to an estimating session. Pass JSON data as string."""
    return _safe_call(_client().estimate_apply_buildsheet, api_version, session_id, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Jumpstart (Guided Estimating)
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def jumpstart_begin(session_id: str, api_version: int = 1) -> str:
    """Begin a Jumpstart guided estimating session."""
    return _safe_call(_client().jumpstart_begin, api_version, session_id)


@mcp.tool()
def jumpstart_continue(session_id: str, data: str, api_version: int = 1) -> str:
    """Continue Jumpstart step 2. Pass JSON data as string."""
    return _safe_call(_client().jumpstart_continue, api_version, session_id, json.loads(data))


@mcp.tool()
def jumpstart_process(session_id: str, data: str, api_version: int = 1) -> str:
    """Process Jumpstart step 3. Pass JSON data as string."""
    return _safe_call(_client().jumpstart_process, api_version, session_id, json.loads(data))


@mcp.tool()
def jumpstart_review(session_id: str, data: str, api_version: int = 1) -> str:
    """Review Jumpstart step 4 (central review). Pass JSON data as string."""
    return _safe_call(_client().jumpstart_review, api_version, session_id, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Payroll
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def payroll_my_pay(user_id: str, worker_id: str, api_version: int = 1) -> str:
    """Get pay information for a worker."""
    return _safe_call(_client().payroll_my_pay, api_version, user_id, worker_id)


@mcp.tool()
def payroll_labor_history(user_id: str, worker_id: str, api_version: int = 1) -> str:
    """Get labor pay request history for a worker."""
    return _safe_call(_client().payroll_labor_history, api_version, user_id, worker_id)


@mcp.tool()
def payroll_pay_sheet(user_id: str, paysheet_id: str, api_version: int = 1) -> str:
    """Get a pay sheet by ID."""
    return _safe_call(_client().payroll_pay_sheet, api_version, user_id, paysheet_id)


@mcp.tool()
def payroll_time_card(user_id: str, time_card_session_id: str, api_version: int = 1) -> str:
    """Get a time card session."""
    return _safe_call(_client().payroll_time_card, api_version, user_id, time_card_session_id)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  HR Management
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def hr_contractor_statement(worker_id: str, payment_id: str, api_version: int = 1) -> str:
    """Get a contractor pay statement."""
    return _safe_call(_client().hr_contractor_statement, api_version, worker_id, payment_id)


@mcp.tool()
def hr_employee_exceptions(repairer_id: str, api_version: int = 1) -> str:
    """Get employee exception dashboard for a repairer."""
    return _safe_call(_client().hr_employee_exceptions, api_version, repairer_id)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Quick Chat (CXP)
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def quick_chat(carrier_code: str, claim_number: str, api_version: int = 1) -> str:
    """Get quick-chat messages for a claim."""
    return _safe_call(_client().quick_chat, api_version, carrier_code, claim_number)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Configuration / Settings
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def labor_accounts(user_id: str, api_version: int = 1) -> str:
    """Get labor accounts configuration for a user."""
    return _safe_call(_client().labor_accounts, api_version, user_id)


@mcp.tool()
def repairer_settings(user_id: str, repairer_id: str, api_version: int = 1) -> str:
    """Get repairer settings."""
    return _safe_call(_client().repairer_settings, api_version, user_id, repairer_id)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Reference Data / Feedback
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def reference_data(data: str) -> str:
    """Fetch reference data. Pass JSON data as string."""
    return _safe_call(_client().reference_data, json.loads(data))


@mcp.tool()
def submit_feedback(data: str) -> str:
    """Submit feedback. Pass JSON data as string."""
    return _safe_call(_client().submit_feedback, json.loads(data))


@mcp.tool()
def total_loss_predict(data: str) -> str:
    """Predict total loss. Pass JSON data as string."""
    return _safe_call(_client().total_loss_predict, json.loads(data))


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  ONETouch Estimating (47 function codes — from UWP decompilation)
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.tool()
def touch_connection() -> str:
    """Test ONETouch server connection."""
    return _safe_call(_client().touch_connection)


@mcp.tool()
def touch_login(data: str) -> str:
    """Login to ONETouch estimating server. Pass JSON data as string."""
    return _safe_call(_client().touch_login, json.loads(data))


@mcp.tool()
def touch_function_call(function_code: str, data: str) -> str:
    """Call any ONETouch estimating function by code (POST).

    47 functions available — use list_function_codes to see all.
    Examples: F0300 (WorkfileSearch), F4100 (VinDecode),
    F0325 (WorkfileGetSingle), F2499 (GetProductionSchedule).
    Pass JSON request body as string.

    Protocol: the real app sends JSON -> GZip -> application/octet-stream,
    but this tool sends plain JSON for simplicity.
    """
    return _safe_call(_client().touch_function, function_code, json.loads(data))


@mcp.tool()
def touch_function_put(function_code: str, data: str) -> str:
    """Call any ONETouch estimating function by code (PUT).

    Same as touch_function_call but uses HTTP PUT.
    Used for update operations like F0326 (WorkfileUpsert).
    """
    return _safe_call(_client().touch_function_put, function_code, json.loads(data))


@mcp.tool()
def touch_file_download(guid: str) -> str:
    """Download a file from ONETouch by attachment GUID."""
    return _safe_call(_client().touch_file_download, guid)


@mcp.tool()
def touch_image_download(guid: str) -> str:
    """Download an image from ONETouch by attachment GUID."""
    return _safe_call(_client().touch_image_download, guid)


@mcp.tool()
def touch_thumbnail_download(guid: str) -> str:
    """Download a thumbnail from ONETouch by attachment GUID."""
    return _safe_call(_client().touch_thumbnail_download, guid)


# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
#  Resources (read-only reference data exposed as MCP resources)
# ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━


@mcp.resource("cccone://environments")
def resource_environments() -> str:
    """All CCC ONE environments with URLs and Okta configuration."""
    return json.dumps(ENVIRONMENTS, indent=2)


@mcp.resource("cccone://function-codes")
def resource_function_codes() -> str:
    """All 47 ONETouch estimating function codes."""
    return json.dumps(FUNCTION_CODES, indent=2)


@mcp.resource("cccone://endpoint-names")
def resource_endpoint_names() -> str:
    """ONETouch endpoint service names (from EndpointNames.cs)."""
    return json.dumps({
        "Touch": "Main estimating server",
        "DataBundle": "Data bundle download",
        "InternalUserPassword": "Internal user auth",
        "VIS": "Vehicle Identification Service",
        "VehicleOptionsReport": "Vehicle options report",
        "Profiles": "User/company profiles",
        "ProxyServerTest": "Proxy connectivity test",
        "Advisor": "CCC Advisor integration",
        "Logon": "Logon service",
        "RpsData": "RPS data feed",
        "Events": "Event tracking",
        "StatusChange": "Status change notifications",
        "OecParts": "OEC parts catalog",
    }, indent=2)


@mcp.resource("cccone://idm-namespaces")
def resource_idm_namespaces() -> str:
    """Identity Management SOAP/XML namespace URIs (from IdmXmlNamespaces.cs)."""
    return json.dumps({
        "logon": "http://services.mycccportal.com/IdM/logon",
        "user": "http://services.mycccportal.com/IdM/user",
        "company": "http://services.mycccportal.com/IdM/company",
        "entitlement": "http://services.mycccportal.com/IdM/entitlement",
        "location": "http://services.mycccportal.com/IdM/location",
        "common_types": "http://services.mycccportal.com/SOA/commontypes",
        "normalized_message": "http://services.mycccportal.com/SOA/normalizedmessage/v1",
        "infrastructure_message": "http://services.mycccportal.com/SOA/infrastructuremessage/v1",
        "fault": "http://services.mycccportal.com/SOA/fault/v1",
    }, indent=2)


@mcp.resource("cccone://okta-config")
def resource_okta_config() -> str:
    """Okta OAuth2 configuration for each environment."""
    return json.dumps({
        env: {
            "issuer": cfg["okta_issuer"],
            "client_id": cfg["okta_client_id"],
            "scopes": "openid email profile offline_access",
            "grant_types": ["authorization_code", "implicit", "refresh_token"],
            "pkce_method": "S256",
            "redirect_port": 8765,
        }
        for env, cfg in ENVIRONMENTS.items()
    }, indent=2)


if __name__ == "__main__":
    mcp.run()
