// ============================================================
// Configuración
// ============================================================

// (backend en otro puerto):
const API = 'http://localhost:8010/api/v1';
let csrfToken = null;

// ============================================================
// Helpers
// ============================================================

function getCsrfTokenFromCookie() {
    const match = document.cookie.match(/XSRF-TOKEN=([^;]+)/);
    return match ? decodeURIComponent(match[1]) : null;
}

async function apiGet(path) {
    const res = await fetch(`${API}${path}`, {
        method: 'GET',
        credentials: 'include'
    });
    if (res.status === 401 || res.status === 403) {
        showLogin();
        throw new Error('Sesión expirada');
    }
    if (!res.ok) throw new Error(`${path}: HTTP ${res.status}`);
    return res.json();
}

async function apiPost(path, body) {
    const token = getCsrfTokenFromCookie();
    if (!token) throw new Error('No hay cookie CSRF; recarga la página');

    const res = await fetch(`${API}${path}`, {
        method: 'POST',
        credentials: 'include',
        headers: {
            'Content-Type': 'application/json',
            'X-XSRF-TOKEN': token       // ← mismo valor que la cookie
        },
        body: body ? JSON.stringify(body) : undefined
    });
    return res;
}

// ============================================================
// Vistas
// ============================================================

const $ = (sel) => document.querySelector(sel);

function showLogin() {
  $('#login-view').classList.remove('hidden');
  $('#dashboard-view').classList.add('hidden');
}

function showDashboard() {
  $('#login-view').classList.add('hidden');
  $('#dashboard-view').classList.remove('hidden');
}

// ============================================================
// Login / Logout
// ============================================================

$('#login-form').addEventListener('submit', async (e) => {
  e.preventDefault();
  $('#login-error').textContent = '';

  const username = $('#username').value.trim();
  const password = $('#password').value;

  try {
    const res = await apiPost('/auth/login', { username, password });
    if (!res.ok) {
      $('#login-error').textContent =
        res.status === 401 ? 'Credenciales inválidas' :
        res.status === 403 ? 'CSRF rechazado, recarga la página' :
        `Error HTTP ${res.status}`;
      return;
    }
    showDashboard();
    await loadDashboard();
  } catch (err) {
    $('#login-error').textContent = err.message;
  }
});

$('#logout-btn').addEventListener('click', async () => {
  try {
    await apiPost('/auth/logout');
  } catch (_) { /* no importa */ }
  showLogin();
});

// ============================================================
// Carga del dashboard
// ============================================================

let selectedProductId = null;

async function loadDashboard() {
  $('#dashboard-error').textContent = '';

  try {
    // 1) Perfil
    const me = await apiGet('/customers/me');
    $('#current-user').textContent = me.fullName || me.username || '';
    $('#profile').textContent = JSON.stringify(me, null, 2);

    // 2) Productos
    const products = await apiGet('/products');
    renderProducts(products);
  } catch (err) {
    $('#dashboard-error').textContent = err.message;
  }
}

function renderProducts(products) {
  const list = $('#products');
  list.innerHTML = '';

  if (!products.length) {
    list.innerHTML = '<li>No tienes productos.</li>';
    return;
  }

  products.forEach((p) => {
    const li = document.createElement('li');
    li.innerHTML = `
      <strong>${p.productNumber}</strong> — ${p.productType}<br/>
      Estado: ${p.status} · Saldo: ${formatMoney(p.balance)}
    `;
    li.addEventListener('click', () => selectProduct(p.id));
    list.appendChild(li);
  });
}

async function selectProduct(id) {
  selectedProductId = id;
  $('#product-detail').textContent = 'Cargando...';

  try {
    const detail = await apiGet(`/products/${id}`);
    $('#product-detail').textContent = JSON.stringify(detail, null, 2);

    const movements = await apiGet(`/products/${id}/movements`);
    renderMovements(movements);
  } catch (err) {
    $('#product-detail').textContent = err.message;
  }
}

function renderMovements(movements) {
  const tbody = $('#movements tbody');
  tbody.innerHTML = '';

  if (!movements.length) {
    tbody.innerHTML = '<tr><td colspan="6">Sin movimientos.</td></tr>';
    return;
  }

  movements.forEach((m) => {
    const tr = document.createElement('tr');
    tr.innerHTML = `
      <td>${m.id}</td>
      <td>${m.movementDate ?? ''}</td>
      <td>${m.description ?? ''}</td>
      <td>${m.movementType ?? ''}</td>
      <td>${formatMoney(m.amount)}</td>
      <td>${formatMoney(m.balanceAfter)}</td>
    `;
    tbody.appendChild(tr);
  });
}

function formatMoney(n) {
  if (n == null) return '';
  return new Intl.NumberFormat('es-CO', {
    style: 'currency',
    currency: 'COP'
  }).format(n);
}

// ============================================================
// Arranque: si hay sesión activa, salta directo al dashboard
// ============================================================

(async function boot() {
    try {
        // 1. Asegura que exista la cookie XSRF-TOKEN
        await fetch(`${API}/auth/csrf`, { credentials: 'include' });

        // 2. ¿Ya hay sesión?
        await apiGet('/customers/me');
        showDashboard();
        await loadDashboard();
    } catch (_) {
        showLogin();
    }
})();