"""Okta OAuth2 PKCE authentication for CCC ONE.

Flow: browser-based authorization_code + PKCE (S256).
Scopes: openid email profile offline_access.
Supports token refresh via stored refresh_token.
"""

import base64
import hashlib
import http.server
import secrets
import threading
import webbrowser
from typing import Optional
from urllib.parse import urlencode, urlparse, parse_qs

import requests

from .client import get_env, save_token, load_token

REDIRECT_PORT = 8765
REDIRECT_URI = f"http://localhost:{REDIRECT_PORT}/callback"
SCOPES = "openid email profile offline_access"


def _pkce_pair():
    verifier = secrets.token_urlsafe(64)[:128]
    digest = hashlib.sha256(verifier.encode("ascii")).digest()
    challenge = base64.urlsafe_b64encode(digest).rstrip(b"=").decode("ascii")
    return verifier, challenge


class _CallbackHandler(http.server.BaseHTTPRequestHandler):
    code: Optional[str] = None

    def do_GET(self):
        qs = parse_qs(urlparse(self.path).query)
        _CallbackHandler.code = qs.get("code", [None])[0]
        self.send_response(200)
        self.send_header("Content-Type", "text/html")
        self.end_headers()
        self.wfile.write(b"<h2>Login successful. You can close this tab.</h2>")

    def log_message(self, *_):
        pass


def login_interactive(env_name: str = "prod") -> dict:
    """Open browser for Okta PKCE login, capture code, exchange for tokens."""
    env = get_env(env_name)
    issuer = env["okta_issuer"]
    client_id = env["okta_client_id"]
    verifier, challenge = _pkce_pair()
    state = secrets.token_urlsafe(32)

    auth_url = f"{issuer}/v1/authorize?" + urlencode({
        "response_type": "code",
        "client_id": client_id,
        "redirect_uri": REDIRECT_URI,
        "scope": SCOPES,
        "state": state,
        "code_challenge": challenge,
        "code_challenge_method": "S256",
    })

    server = http.server.HTTPServer(("127.0.0.1", REDIRECT_PORT), _CallbackHandler)
    thread = threading.Thread(target=server.handle_request, daemon=True)
    thread.start()

    webbrowser.open(auth_url)
    thread.join(timeout=120)
    server.server_close()

    code = _CallbackHandler.code
    if not code:
        raise TimeoutError("No authorization code received within 120s")

    token_resp = requests.post(f"{issuer}/v1/token", data={
        "grant_type": "authorization_code",
        "client_id": client_id,
        "code": code,
        "redirect_uri": REDIRECT_URI,
        "code_verifier": verifier,
    })
    token_resp.raise_for_status()
    token_data = token_resp.json()

    save_token({
        "access_token": token_data["access_token"],
        "refresh_token": token_data.get("refresh_token"),
        "id_token": token_data.get("id_token"),
        "token_type": token_data.get("token_type", "Bearer"),
        "expires_in": token_data.get("expires_in"),
        "scope": token_data.get("scope"),
        "environment": env_name,
    })
    return token_data


def refresh_token(env_name: str = "prod") -> dict:
    """Refresh access token using stored refresh token."""
    stored = load_token()
    if not stored or not stored.get("refresh_token"):
        raise ValueError("No refresh token stored. Run login first.")

    env = get_env(env_name)
    issuer = env["okta_issuer"]
    client_id = env["okta_client_id"]

    resp = requests.post(f"{issuer}/v1/token", data={
        "grant_type": "refresh_token",
        "client_id": client_id,
        "refresh_token": stored["refresh_token"],
        "scope": SCOPES,
    })
    resp.raise_for_status()
    token_data = resp.json()

    save_token({
        "access_token": token_data["access_token"],
        "refresh_token": token_data.get("refresh_token", stored["refresh_token"]),
        "id_token": token_data.get("id_token"),
        "token_type": token_data.get("token_type", "Bearer"),
        "expires_in": token_data.get("expires_in"),
        "scope": token_data.get("scope"),
        "environment": env_name,
    })
    return token_data


def get_access_token() -> Optional[str]:
    """Get stored access token, or None."""
    stored = load_token()
    return stored["access_token"] if stored else None
