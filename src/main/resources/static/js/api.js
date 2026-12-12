const API = '';
function getAuth() { return JSON.parse(sessionStorage.getItem('auth') || 'null'); }
function setAuth(a) { sessionStorage.setItem('auth', JSON.stringify(a)); }
function clearAuth() { sessionStorage.removeItem('auth'); }
function authHeader() {
  const a = getAuth();
  if (!a) return {};
  return { 'Authorization': 'Basic ' + btoa(a.email + ':' + a.password) };
}
async function api(path, options = {}) {
  const headers = { 'Content-Type': 'application/json', ...(options.headers || {}), ...authHeader() };
  const res = await fetch(API + path, { ...options, headers });
  const text = await res.text();
  let data; try { data = text ? JSON.parse(text) : null; } catch { data = text; }
  if (!res.ok) {
    const msg = (data && (data.error || Object.values(data).join(', '))) || ('Request failed: ' + res.status);
    throw new Error(msg);
  }
  return data;
}
function requireRole(role) {
  const a = getAuth();
  if (!a || (role && a.role !== role)) { window.location.href = '/index.html'; return null; }
  return a;
}
function logout() { clearAuth(); window.location.href = '/index.html'; }
function showMsg(id, text, ok=false) { const el=document.getElementById(id); if(!el) return; el.className='msg ' + (ok?'ok':'err'); el.textContent=text; }
