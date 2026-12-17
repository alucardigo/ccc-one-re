#!/usr/bin/env python3
"""CCC ONE Repair Facility CLI — operate the entire platform via command line.

Usage:
    ccc-one login                             # Okta PKCE login
    ccc-one env set qa                        # Switch environment
    ccc-one workfile list <facility-id>       # List workfiles
    ccc-one workfile get <workfile-id>        # Get workfile details
    ccc-one task list                         # List tasks
    ccc-one scan list                         # List diagnostic scans
    ccc-one vehicle decode-vin <VIN>          # Decode VIN
    ccc-one touch functions                   # List 47 ONETouch function codes
    ccc-one touch call F0300 '{"key":"val"}'  # Call ONETouch function
"""

import json
import sys

import click

from .client import (
    CccOneClient, ENVIRONMENTS, FUNCTION_CODES,
    load_config, save_config, load_token,
)
from .auth import login_interactive, refresh_token, get_access_token


def _client() -> CccOneClient:
    cfg = load_config()
    env = cfg.get("environment", "prod")
    token = get_access_token()
    return CccOneClient(env=env, token=token)


def _out(data):
    click.echo(json.dumps(data, indent=2, default=str))


@click.group()
def cli():
    """CCC ONE Repair Facility — reverse-engineered API CLI."""
    pass


# ── Auth ──────────────────────────────────────────────────────────


@cli.command()
@click.option("--env", default="prod", help="Environment: prod, qa, ct, int")
def login(env):
    """Interactive Okta PKCE login (opens browser)."""
    result = login_interactive(env)
    _out({"status": "authenticated", "scope": result.get("scope")})


@cli.command()
@click.option("--env", default="prod")
def refresh(env):
    """Refresh access token using stored refresh token."""
    result = refresh_token(env)
    _out({"status": "refreshed", "scope": result.get("scope")})


@cli.command()
def status():
    """Show current config and auth status."""
    cfg = load_config()
    token_data = load_token()
    _out({
        "environment": cfg.get("environment", "prod"),
        "authenticated": bool(token_data and token_data.get("access_token")),
        "token_scope": token_data.get("scope") if token_data else None,
    })


# ── Environment ───────────────────────────────────────────────────


@cli.group()
def env():
    """Manage environments."""
    pass


@env.command("list")
def env_list():
    """List available environments."""
    _out(list(ENVIRONMENTS.keys()))


@env.command("set")
@click.argument("name")
def env_set(name):
    """Set active environment."""
    if name not in ENVIRONMENTS:
        click.echo(f"Unknown: {name}. Valid: {list(ENVIRONMENTS)}", err=True)
        sys.exit(1)
    cfg = load_config()
    cfg["environment"] = name
    save_config(cfg)
    _out({"environment": name})


@env.command("show")
def env_show():
    """Show current environment details."""
    cfg = load_config()
    name = cfg.get("environment", "prod")
    _out({"name": name, **ENVIRONMENTS[name]})


# ── Workfiles ─────────────────────────────────────────────────────


@cli.group()
def workfile():
    """Workfile operations."""
    pass


@workfile.command("list")
@click.argument("facility_id")
def workfile_list(facility_id):
    """List workfiles for a facility."""
    _out(_client().workfiles_list(facility_id))


@workfile.command("assigned")
@click.argument("facility_id")
def workfile_assigned(facility_id):
    """List assigned workfiles."""
    _out(_client().workfiles_assigned(facility_id))


@workfile.command("get")
@click.argument("workfile_id")
def workfile_get(workfile_id):
    """Get workfile details."""
    _out(_client().workfile_get(workfile_id))


@workfile.command("estimate")
@click.argument("workfile_id")
def workfile_estimate(workfile_id):
    """Get estimate for a workfile."""
    _out(_client().workfile_estimate(workfile_id))


@workfile.command("parts")
@click.argument("workfile_id")
def workfile_parts(workfile_id):
    """Get parts status."""
    _out(_client().workfile_parts_status(workfile_id))


@workfile.command("work-orders")
@click.argument("workfile_id")
def workfile_work_orders(workfile_id):
    """Get work orders."""
    _out(_client().workfile_work_orders(workfile_id))


@workfile.command("create")
@click.argument("data")
def workfile_create(data):
    """Create a workfile. DATA is JSON string."""
    _out(_client().workfile_create(json.loads(data)))


@workfile.command("update")
@click.argument("data")
def workfile_update(data):
    """Update a workfile. DATA is JSON string."""
    _out(_client().workfile_update(json.loads(data)))


# ── Tasks ─────────────────────────────────────────────────────────


@cli.group()
def task():
    """Task operations."""
    pass


@task.command("list")
def task_list():
    """List all tasks."""
    _out(_client().tasks_list())


@task.command("get")
@click.argument("task_id")
def task_get(task_id):
    """Get task details."""
    _out(_client().task_get(task_id))


@task.command("create")
@click.argument("workfile_id")
@click.argument("data")
def task_create(workfile_id, data):
    """Create a task on a workfile. DATA is JSON string."""
    _out(_client().task_create(workfile_id, json.loads(data)))


# ── Vehicle / VIN ─────────────────────────────────────────────────


@cli.group()
def vehicle():
    """Vehicle and VIN operations."""
    pass


@vehicle.command("decode-vin")
@click.argument("vin")
def vehicle_decode_vin(vin):
    """Decode a VIN."""
    _out(_client().decode_vin(vin))


@vehicle.command("get")
@click.argument("vehicle_id")
def vehicle_get(vehicle_id):
    """Get vehicle by ID."""
    _out(_client().vehicle_get(3, vehicle_id))


# ── Scans ─────────────────────────────────────────────────────────


@cli.group()
def scan():
    """Diagnostic scan operations."""
    pass


@scan.command("list")
def scan_list():
    """List diagnostic scan reports."""
    _out(_client().scans_list())


@scan.command("get")
@click.argument("report_id")
def scan_get(report_id):
    """Get a scan report."""
    _out(_client().scan_report(report_id))


# ── Workers ───────────────────────────────────────────────────────


@cli.group()
def worker():
    """Worker operations."""
    pass


@worker.command("list")
@click.argument("facility_id")
def worker_list(facility_id):
    """List workers at a facility."""
    _out(_client().workers_list(facility_id))


# ── Calendar ──────────────────────────────────────────────────────


@cli.command()
@click.argument("facility_id")
def calendar(facility_id):
    """Get work-hours calendar for a facility."""
    _out(_client().calendar_get(facility_id))


# ── ONETouch ──────────────────────────────────────────────────────


@cli.group()
def touch():
    """ONETouch estimating server operations (47 functions)."""
    pass


@touch.command("connection")
def touch_connection():
    """Test ONETouch server connection."""
    _out(_client().touch_connection())


@touch.command("functions")
def touch_functions():
    """List all 47 ONETouch function codes."""
    for code, name in sorted(FUNCTION_CODES.items()):
        click.echo(f"  {code}: {name}")


@touch.command("call")
@click.argument("function_code")
@click.argument("data")
def touch_call(function_code, data):
    """Call an ONETouch function. FUNCTION_CODE e.g. F0300, DATA is JSON string."""
    _out(_client().touch_function(function_code, json.loads(data)))


@touch.command("call-put")
@click.argument("function_code")
@click.argument("data")
def touch_call_put(function_code, data):
    """Call an ONETouch function via PUT. FUNCTION_CODE e.g. F0326."""
    _out(_client().touch_function_put(function_code, json.loads(data)))


# ── Payroll ───────────────────────────────────────────────────────


@cli.group()
def payroll():
    """Payroll operations."""
    pass


@payroll.command("my-pay")
@click.argument("user_id")
@click.argument("worker_id")
def payroll_my_pay(user_id, worker_id):
    """Get pay info for a worker."""
    _out(_client().payroll_my_pay(1, user_id, worker_id))


@payroll.command("timecard")
@click.argument("user_id")
@click.argument("session_id")
def payroll_timecard(user_id, session_id):
    """Get a time card session."""
    _out(_client().payroll_time_card(1, user_id, session_id))


# ── Estimating (EaaS) ────────────────────────────────────────────


@cli.group()
def estimate():
    """EaaS estimating session operations."""
    pass


@estimate.command("create")
@click.argument("data")
def estimate_create(data):
    """Create an estimating session. DATA is JSON string."""
    _out(_client().estimate_session_create(1, json.loads(data)))


@estimate.command("delete")
@click.argument("session_id")
def estimate_delete(session_id):
    """Close an estimating session."""
    _out(_client().estimate_session_delete(1, session_id))


@estimate.command("save")
@click.argument("session_id")
def estimate_save(session_id):
    """Save an estimating session."""
    _out(_client().estimate_save(1, session_id))


@estimate.command("options")
@click.argument("session_id")
def estimate_options(session_id):
    """Get vehicle options for a session."""
    _out(_client().estimate_vehicle_options(1, session_id))


def main():
    cli()


if __name__ == "__main__":
    main()
