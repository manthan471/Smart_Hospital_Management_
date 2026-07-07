const TOKEN_KEY = "smartHospitalJwt";
const state = { view: "dashboard", token: localStorage.getItem(TOKEN_KEY) || "", data: { patients: [], doctors: [], departments: [], appointments: [], insurance: [] } };
const bloodGroups = ["A_POSITIVE","B_POSITIVE","AB_POSITIVE","O_POSITIVE","A_NEGATIVE","B_NEGATIVE","AB_NEGATIVE","O_NEGATIVE"];
const content = document.querySelector("#content");
const title = document.querySelector("#title");
const message = document.querySelector("#message");
const authForm = document.querySelector("#authForm");
const authStatus = document.querySelector("#authStatus");
const logoutBtn = document.querySelector("#logoutBtn");

function headers() {
  const result = { "Content-Type": "application/json" };
  if (state.token) result.Authorization = `Bearer ${state.token}`;
  return result;
}

async function api(path, options = {}) {
  const response = await fetch(path, { ...options, headers: { ...headers(), ...(options.headers || {}) } });
  const text = await response.text();
  if (!response.ok) throw new Error(text || `Request failed: ${response.status}`);
  return response.headers.get("content-type")?.includes("application/json") && text ? JSON.parse(text) : text;
}

function esc(value) {
  return String(value ?? "").replace(/[&<>"']/g, ch => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#039;" }[ch]));
}

function note(text, error = false) {
  message.textContent = text;
  message.classList.toggle("error", error);
  message.classList.remove("hidden");
  setTimeout(() => message.classList.add("hidden"), 4500);
}

function authUi() {
  const signedIn = Boolean(state.token);
  authStatus.textContent = signedIn ? "Signed in with JWT" : "Not signed in";
  logoutBtn.classList.toggle("hidden", !signedIn);
}

async function loadAll() {
  if (!state.token) return render();
  const [patients, doctors, departments, appointments, insurance] = await Promise.all([
    api("/patient/get/all"), api("/doctor/get/all"), api("/department/get/all"), api("/appointment/get/all"), api("/insurance/get/all")
  ]);
  state.data = { patients, doctors, departments, appointments, insurance };
  render();
}

function setView(view) {
  state.view = view;
  document.querySelectorAll("#nav button").forEach(btn => btn.classList.toggle("active", btn.dataset.view === view));
  render();
}

function table(headers, rows) {
  if (!rows.length) return `<div class="empty"><h3>No records yet</h3><p>Create a record above, then it will appear here.</p></div>`;
  return `<section class="panel"><div class="table-wrap"><table><thead><tr>${headers.map(h => `<th>${esc(h)}</th>`).join("")}</tr></thead><tbody>${rows.join("")}</tbody></table></div></section>`;
}

function stat(label, value) {
  return `<article class="stat"><span>${esc(label)}</span><strong>${esc(value)}</strong></article>`;
}

function options(items, selected = "") {
  return items.map(item => `<option value="${item.id}" ${String(item.id) === String(selected) ? "selected" : ""}>${esc(item.name || item.policyNumber || item.id)}</option>`).join("");
}

function deptChecks(selected = []) {
  const ids = new Set(selected.map(item => String(item.id)));
  return state.data.departments.map(dept => `<label><input type="checkbox" name="departments" value="${dept.id}" ${ids.has(String(dept.id)) ? "checked" : ""}>${esc(dept.name)}</label>`).join("");
}

function dt(value) { return value ? value.replace("T", " ").slice(0, 16) : ""; }
function inputDt(value) { return value ? value.slice(0, 16) : ""; }
function formValues(form) { return Object.fromEntries(new FormData(form).entries()); }

function render() {
  if (!state.token) {
    title.textContent = "Sign in required";
    content.innerHTML = `<section class="panel"><h3>Login or register</h3><p>Your Spring Security config protects hospital APIs. After login, this page stores the raw JWT returned by /login and sends it as a Bearer token.</p></section>`;
    return;
  }
  if (state.view === "dashboard") return dashboard();
  if (state.view === "patients") return patients();
  if (state.view === "doctors") return doctors();
  if (state.view === "departments") return departments();
  if (state.view === "appointments") return appointments();
  if (state.view === "insurance") return insurance();
}

function dashboard() {
  title.textContent = "Dashboard";
  const d = state.data;
  content.innerHTML = `<section class="stats">${stat("Patients", d.patients.length)}${stat("Doctors", d.doctors.length)}${stat("Departments", d.departments.length)}${stat("Appointments", d.appointments.length)}</section>${table(["Time","Patient","Doctor","Reason"], d.appointments.slice(-5).map(a => `<tr><td>${dt(a.appointmenttime)}</td><td>${esc(a.patient?.name)}</td><td>${esc(a.doctor?.name)}</td><td>${esc(a.reason)}</td></tr>`))}`;
}

function patients(editId = "") {
  title.textContent = "Patients";
  const e = state.data.patients.find(x => String(x.id) === String(editId));
  content.innerHTML = `<section class="panel"><h3>${e ? "Update" : "Add"} patient</h3><form id="patientForm" class="grid"><input type="hidden" name="id" value="${esc(e?.id)}"><label>Name<input name="name" required value="${esc(e?.name)}"></label><label>Email<input type="email" name="email" required value="${esc(e?.email)}"></label><label>Birth date<input type="date" name="birthDate" value="${esc(e?.birthDate)}"></label><label>Gender<select name="gender">${["Male","Female","Other"].map(g => `<option ${e?.gender === g ? "selected" : ""}>${g}</option>`).join("")}</select></label><label>Blood group<select name="bloodgroup">${bloodGroups.map(g => `<option value="${g}" ${e?.bloodgroup === g ? "selected" : ""}>${g.replace("_", " ")}</option>`).join("")}</select></label><label>Insurance provider<input name="insuranceProvider" value="${esc(e?.insurance?.provider)}"></label><label>Policy number<input name="policyNumber" value="${esc(e?.insurance?.policyNumber)}"></label><label>Valid until<input type="date" name="validUntil" value="${esc(e?.insurance?.validUntil)}"></label><div class="actions wide"><button class="primary">${e ? "Save changes" : "Add patient"}</button>${e ? `<button class="secondary" type="button" data-cancel>Cancel</button>` : ""}</div></form></section>${table(["Name","Email","Blood","Insurance","Actions"], state.data.patients.map(p => `<tr><td>${esc(p.name)}<br><small>${esc(p.gender)} ${esc(p.birthDate)}</small></td><td>${esc(p.email)}</td><td><span class="tag">${esc(p.bloodgroup)}</span></td><td>${esc(p.insurance?.provider || "None")}<br><small>${esc(p.insurance?.policyNumber || "")}</small></td><td class="row-actions"><button class="secondary" data-edit="patients:${p.id}">Edit</button><button class="danger" data-del="/patient:${p.id}:patient">Delete</button></td></tr>`))}`;
}

function doctors(editId = "") {
  title.textContent = "Doctors";
  const e = state.data.doctors.find(x => String(x.id) === String(editId));
  content.innerHTML = `<section class="panel"><h3>${e ? "Update" : "Add"} doctor</h3><form id="doctorForm" class="grid"><input type="hidden" name="id" value="${esc(e?.id)}"><label>Name<input name="name" required value="${esc(e?.name)}"></label><label>Email<input type="email" name="email" required value="${esc(e?.email)}"></label><label>Specialization<input name="specialization" required value="${esc(e?.specialization)}"></label><div class="wide"><label>Departments</label><div class="checks">${deptChecks(e?.departments || [])}</div></div><div class="actions wide"><button class="primary">${e ? "Save changes" : "Add doctor"}</button>${e ? `<button class="secondary" type="button" data-cancel>Cancel</button>` : ""}</div></form></section>${table(["Name","Specialization","Email","Departments","Actions"], state.data.doctors.map(d => `<tr><td>${esc(d.name)}</td><td>${esc(d.specialization)}</td><td>${esc(d.email)}</td><td>${(d.departments || []).map(dep => `<span class="tag">${esc(dep.name)}</span>`).join("")}</td><td class="row-actions"><button class="secondary" data-edit="doctors:${d.id}">Edit</button><button class="danger" data-del="/doctor:${d.id}:doctor">Delete</button></td></tr>`))}`;
}

function departments(editId = "") {
  title.textContent = "Departments";
  const e = state.data.departments.find(x => String(x.id) === String(editId));
  content.innerHTML = `<section class="panel"><h3>${e ? "Update" : "Add"} department</h3><form id="departmentForm" class="grid"><input type="hidden" name="id" value="${esc(e?.id)}"><label>Name<input name="name" required value="${esc(e?.name)}"></label><div class="actions"><button class="primary">${e ? "Save changes" : "Add department"}</button>${e ? `<button class="secondary" type="button" data-cancel>Cancel</button>` : ""}</div></form></section>${table(["Name","Actions"], state.data.departments.map(d => `<tr><td>${esc(d.name)}</td><td class="row-actions"><button class="secondary" data-edit="departments:${d.id}">Edit</button><button class="danger" data-del="/department:${d.id}:department">Delete</button></td></tr>`))}`;
}

function appointments(editId = "") {
  title.textContent = "Appointments";
  const e = state.data.appointments.find(x => String(x.id) === String(editId));
  content.innerHTML = `<section class="panel"><h3>${e ? "Update" : "Add"} appointment</h3><form id="appointmentForm" class="grid"><input type="hidden" name="id" value="${esc(e?.id)}"><label>Time<input type="datetime-local" name="appointmenttime" required value="${inputDt(e?.appointmenttime)}"></label><label>Patient<select name="patientId" required><option value="">Select patient</option>${options(state.data.patients, e?.patient?.id)}</select></label><label>Doctor<select name="doctorId" required><option value="">Select doctor</option>${options(state.data.doctors, e?.doctor?.id)}</select></label><label class="wide">Reason<textarea name="reason" required>${esc(e?.reason)}</textarea></label><div class="actions wide"><button class="primary">${e ? "Save changes" : "Add appointment"}</button>${e ? `<button class="secondary" type="button" data-cancel>Cancel</button>` : ""}</div></form></section>${table(["Time","Patient","Doctor","Reason","Actions"], state.data.appointments.map(a => `<tr><td>${dt(a.appointmenttime)}</td><td>${esc(a.patient?.name)}</td><td>${esc(a.doctor?.name)}</td><td>${esc(a.reason)}</td><td class="row-actions"><button class="secondary" data-edit="appointments:${a.id}">Edit</button><button class="danger" data-del="/appointment:${a.id}:appointment">Delete</button></td></tr>`))}`;
}

function insurance(editId = "") {
  title.textContent = "Insurance";
  const e = state.data.insurance.find(x => String(x.id) === String(editId));
  content.innerHTML = `<section class="panel"><h3>${e ? "Update" : "Assign"} insurance</h3><form id="insuranceForm" class="grid"><input type="hidden" name="id" value="${esc(e?.id)}"><label>Patient<select name="patientId" ${e ? "disabled" : "required"}><option value="">Select patient</option>${options(state.data.patients, e?.patient?.id)}</select></label><label>Provider<input name="provider" required value="${esc(e?.provider)}"></label><label>Policy number<input name="policyNumber" required value="${esc(e?.policyNumber)}"></label><label>Valid until<input type="date" name="validUntil" required value="${esc(e?.validUntil)}"></label><div class="actions"><button class="primary">${e ? "Save changes" : "Assign insurance"}</button>${e ? `<button class="secondary" type="button" data-cancel>Cancel</button>` : ""}</div></form></section>${table(["Policy","Provider","Valid until","Created","Actions"], state.data.insurance.map(i => `<tr><td>${esc(i.policyNumber)}</td><td>${esc(i.provider)}</td><td>${esc(i.validUntil)}</td><td>${dt(i.createdAt)}</td><td class="row-actions"><button class="secondary" data-edit="insurance:${i.id}">Edit</button><button class="danger" data-del="/insurance:${i.id}:insurance">Delete</button></td></tr>`))}`;
}

async function save(base, id, body) {
  return api(id ? `${base}/update/${id}` : `${base}/add`, { method: id ? "PUT" : "POST", body: JSON.stringify(body) });
}

content.addEventListener("submit", async event => {
  event.preventDefault();
  const form = event.target;
  const v = formValues(form);
  try {
    if (form.id === "patientForm") {
      const insurance = v.insuranceProvider || v.policyNumber || v.validUntil ? { provider: v.insuranceProvider, policyNumber: v.policyNumber, validUntil: v.validUntil } : null;
      await save("/patient", v.id, { name: v.name, email: v.email, birthDate: v.birthDate, gender: v.gender, bloodgroup: v.bloodgroup, insurance });
      note("Patient saved");
    }
    if (form.id === "doctorForm") {
      const departments = [...form.querySelectorAll('input[name="departments"]:checked')].map(input => ({ id: Number(input.value) }));
      await save("/doctor", v.id, { name: v.name, email: v.email, specialization: v.specialization, departments });
      note("Doctor saved");
    }
    if (form.id === "departmentForm") {
      await save("/department", v.id, { name: v.name });
      note("Department saved");
    }
    if (form.id === "appointmentForm") {
      const body = { appointmenttime: v.appointmenttime, reason: v.reason, patient: { id: Number(v.patientId) }, doctor: { id: Number(v.doctorId) } };
      if (v.id) await api(`/appointment/update/${v.id}?doctorId=${v.doctorId}&patientId=${v.patientId}`, { method: "PUT", body: JSON.stringify(body) });
      else await api("/appointment/add", { method: "POST", body: JSON.stringify(body) });
      note("Appointment saved");
    }
    if (form.id === "insuranceForm") {
      const body = { provider: v.provider, policyNumber: v.policyNumber, validUntil: v.validUntil };
      if (v.id) await api(`/insurance/update/${v.id}`, { method: "PUT", body: JSON.stringify(body) });
      else await api(`/insurance/assign/${v.patientId}`, { method: "POST", body: JSON.stringify(body) });
      note("Insurance saved");
    }
    await loadAll();
  } catch (error) { note(error.message, true); }
});

content.addEventListener("click", async event => {
  const button = event.target.closest("button");
  if (!button) return;
  if (button.dataset.cancel !== undefined) return render();
  if (button.dataset.edit) {
    const [view, id] = button.dataset.edit.split(":");
    ({ patients, doctors, departments, appointments, insurance })[view](id);
  }
  if (button.dataset.del) {
    const [base, id, label] = button.dataset.del.split(":");
    if (!confirm(`Delete this ${label}?`)) return;
    try { await api(`${base}/delete/${id}`, { method: "DELETE" }); note(`${label} deleted`); await loadAll(); }
    catch (error) { note(error.message, true); }
  }
});

authForm.addEventListener("submit", async event => {
  event.preventDefault();
  try {
    const token = await api("/login", { method: "POST", body: JSON.stringify(formValues(authForm)) });
    if (!token || token === "FAIL") throw new Error("Invalid username or password");
    state.token = token;
    localStorage.setItem(TOKEN_KEY, token);
    authUi();
    note("Login successful");
    await loadAll();
  } catch (error) { note(error.message, true); }
});

document.querySelector("#registerBtn").addEventListener("click", async () => {
  const user = formValues(authForm);
  if (!user.username || !user.password) return note("Enter username and password before registering", true);
  try { await api("/user/add", { method: "POST", body: JSON.stringify(user) }); note("User registered. You can login now."); }
  catch (error) { note(error.message.includes("Duplicate entry") ? "This username is already registered. Login with the same password, or choose a new username." : error.message, true); }
});

logoutBtn.addEventListener("click", () => { state.token = ""; localStorage.removeItem(TOKEN_KEY); authUi(); render(); });
document.querySelector("#refreshBtn").addEventListener("click", () => loadAll().catch(error => note(error.message, true)));
document.querySelectorAll("#nav button").forEach(btn => btn.addEventListener("click", () => setView(btn.dataset.view)));

authUi();
loadAll().catch(error => note(error.message, true));

