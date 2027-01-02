/**
 * StitchDesk storage.to API CORS relay.
 *
 * Deploy as a Cloudflare Worker. This Worker relays JSON API calls only.
 * Presigned object-storage PUT uploads remain direct from the browser.
 */
const ALLOWED_ORIGIN = "https://embrova.github.io";
const UPSTREAM = "https://storage.to";
const ALLOWED_PATHS = new Set([
  "/api/upload/init",
  "/api/upload/parts",
  "/api/upload/complete-multipart",
  "/api/upload/confirm"
]);
const FILE_ACTION = /^\/api\/file\/[A-Za-z0-9_-]+\/(expiry|password)$/;

function cors(origin) {
  return {
    "Access-Control-Allow-Origin": origin,
    "Access-Control-Allow-Methods": "POST, OPTIONS",
    "Access-Control-Allow-Headers": "Content-Type, X-Visitor-Token, X-Owner-Token",
    "Access-Control-Max-Age": "86400",
    "Vary": "Origin"
  };
}

function json(data, status, origin) {
  return new Response(JSON.stringify(data), {
    status,
    headers: { "Content-Type": "application/json; charset=utf-8", ...cors(origin) }
  });
}

export default {
  async fetch(request) {
    const origin = request.headers.get("Origin") || "";
    if (origin !== ALLOWED_ORIGIN) {
      return new Response("Forbidden origin", { status: 403 });
    }

    const url = new URL(request.url);
    const path = url.pathname.replace(/\/+$/, "") || "/";

    if (request.method === "OPTIONS") {
      return new Response(null, { status: 204, headers: cors(origin) });
    }
    if (request.method !== "POST") {
      return json({ success: false, error: "Method not allowed." }, 405, origin);
    }
    if (!ALLOWED_PATHS.has(path) && !FILE_ACTION.test(path)) {
      return json({ success: false, error: "Endpoint not allowed." }, 404, origin);
    }

    const length = Number(request.headers.get("Content-Length") || 0);
    if (length > 1024 * 1024) {
      return json({ success: false, error: "Request too large." }, 413, origin);
    }

    const headers = new Headers({ "Content-Type": "application/json" });
    for (const name of ["X-Visitor-Token", "X-Owner-Token"]) {
      const value = request.headers.get(name);
      if (value) headers.set(name, value);
    }

    try {
      const upstreamPath = path.startsWith("/upload/") || path.startsWith("/file/") ? "/api" + path : path;
      const upstream = await fetch(UPSTREAM + upstreamPath + url.search, {
        method: "POST",
        headers,
        body: await request.arrayBuffer(),
        redirect: "manual"
      });
      const responseHeaders = {
        "Content-Type": upstream.headers.get("Content-Type") || "application/json; charset=utf-8",
        ...cors(origin)
      };
      return new Response(upstream.body, {
        status: upstream.status,
        headers: responseHeaders
      });
    } catch {
      return json({ success: false, error: "Could not reach storage.to. Retry shortly." }, 502, origin);
    }
  }
};
