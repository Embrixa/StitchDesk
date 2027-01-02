# StitchDesk storage.to CORS Worker

This Worker relays the small JSON API requests from StitchDesk to storage.to.
It does not relay file bytes. Single and multipart file data still upload directly
to the presigned storage URLs returned by storage.to.

## Deploy

1. Sign in to Cloudflare.
2. Open Workers & Pages, then Create Worker.
3. Paste the contents of `storage-to-proxy.js` into the Worker editor.
4. Deploy the Worker and copy its `workers.dev` URL.
5. Keep the Worker URL private until it is added to the StitchDesk client.

The Worker only accepts requests whose Origin is exactly
`https://embrova.github.io`. It allows only the upload-init, parts,
complete-multipart, confirm, expiry and password API endpoints.

## Important

This is the proxy service source, not a completed live integration. The
StitchDesk client must be configured with the deployed Worker URL before it
uses the proxy. Do not guess or hard-code a placeholder URL.

Presigned storage PUT requests still go directly from the browser to the
storage endpoint. If those requests also fail due to storage CORS, that needs
a separate supported upload relay or vendor-side CORS fix. The Worker cannot
prove or fix that path by itself.
