// ── Config ─────────────────────────────────────────────────────────────────
const API_BASE = 'http://localhost:8080/api/v1';
const TOKEN_KEY = 'grocery_admin_token';

// ── Helpers ────────────────────────────────────────────────────────────────
const $ = id => document.getElementById(id);
const token = () => localStorage.getItem(TOKEN_KEY) || '';

async function apiFetch(path, options = {}) {
    const res = await fetch(`${API_BASE}${path}`, {
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token()}`
        },
        ...options
    });
    if (!res.ok) throw new Error(`HTTP ${res.status}`);
    return res.json();
}

// ── API Status ─────────────────────────────────────────────────────────────
async function checkApiStatus() {
    try {
        await fetch(`${API_BASE}/products?page=0&size=1`);
        const badge = $('api-status');
        if (badge) {
            badge.textContent = '● API Online';
            badge.classList.add('online');
        }
    } catch (_) { /* stays offline */ }
}

// ── Dashboard KPIs (mock if API not available) ─────────────────────────────
async function loadDashboard() {
    try {
        const orders = await apiFetch('/orders');
        $('kpi-orders').textContent  = orders.length;
        $('kpi-pending').textContent = orders.filter(o => o.status === 'PENDING').length;
        const revenue = orders
            .filter(o => o.paymentStatus === 'PAID')
            .reduce((s, o) => s + o.totalAmount, 0);
        $('kpi-revenue').textContent = `₹${revenue.toFixed(0)}`;
        renderOrdersTable(orders.slice(0, 8));
    } catch (_) {
        // Fallback mock data
        $('kpi-orders').textContent  = '1,284';
        $('kpi-revenue').textContent = '₹48,320';
        $('kpi-users').textContent   = '392';
        $('kpi-pending').textContent = '17';
        renderMockOrders();
    }
}

// ── Orders Table ────────────────────────────────────────────────────────────
function statusBadge(status) {
    const map = {
        PENDING:          'badge-pending',
        CONFIRMED:        'badge-confirmed',
        PREPARING:        'badge-preparing',
        OUT_FOR_DELIVERY: 'badge-out',
        DELIVERED:        'badge-delivered',
        CANCELLED:        'badge-cancelled'
    };
    return `<span class="badge ${map[status] || ''}">${status.replace('_', ' ')}</span>`;
}

function renderOrdersTable(orders) {
    const tbody = $('orders-tbody');
    if (!tbody) return;
    tbody.innerHTML = orders.map(o => `
        <tr>
            <td><strong>#${o.id}</strong></td>
            <td>${o.userId || '—'}</td>
            <td>${o.storeName || '—'}</td>
            <td>₹${o.totalAmount?.toFixed(2) || '—'}</td>
            <td>${statusBadge(o.status)}</td>
            <td>${o.createdAt ? new Date(o.createdAt).toLocaleTimeString() : '—'}</td>
        </tr>
    `).join('');
}

function renderMockOrders() {
    const tbody = $('orders-tbody');
    if (!tbody) return;
    const mock = [
        { id:1042, customer:'Raj Kumar',   store:'Fresh Farms',  amount:'₹233.00', status:'DELIVERED',  time:'2 min ago' },
        { id:1041, customer:'Priya Patel', store:'Daily Basket', amount:'₹187.50', status:'PREPARING',  time:'8 min ago' },
        { id:1040, customer:'Anita Rao',   store:'Fresh Farms',  amount:'₹99.00',  status:'CONFIRMED',  time:'15 min ago'},
        { id:1039, customer:'Mohan Das',   store:'Daily Basket', amount:'₹312.00', status:'PENDING',    time:'22 min ago'},
        { id:1038, customer:'Sara Ali',    store:'Fresh Farms',  amount:'₹56.00',  status:'CANCELLED',  time:'1 hr ago'  },
    ];
    tbody.innerHTML = mock.map(o => `
        <tr>
            <td><strong>#${o.id}</strong></td>
            <td>${o.customer}</td>
            <td>${o.store}</td>
            <td>${o.amount}</td>
            <td>${statusBadge(o.status)}</td>
            <td>${o.time}</td>
        </tr>
    `).join('');
}

// ── Sidebar Toggle ──────────────────────────────────────────────────────────
function toggleSidebar() {
    document.getElementById('sidebar').classList.toggle('open');
}

// ── Bar Chart Animation ─────────────────────────────────────────────────────
function animateBars() {
    document.querySelectorAll('.bar-fill').forEach(bar => {
        const target = bar.style.width;
        bar.style.width = '0';
        requestAnimationFrame(() => {
            setTimeout(() => { bar.style.width = target; }, 100);
        });
    });
}

// ── Init ────────────────────────────────────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
    checkApiStatus();
    loadDashboard();
    animateBars();

    // Nav active state
    const currentPage = location.pathname;
    document.querySelectorAll('.nav-item').forEach(link => {
        if (link.getAttribute('href') && currentPage.includes(link.getAttribute('href').replace('.html', ''))) {
            link.classList.add('active');
        }
    });
});
