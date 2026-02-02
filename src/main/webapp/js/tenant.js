// ==========================
// LOAD TENANTS
// ==========================
alert("JS FILE LOADED! (v2)"); // 🔴 Global check

function loadTenants() {

  document.getElementById("loading").style.display = "block";
  document.getElementById("emptyMsg").style.display = "none";

  fetch("tenant?action=view")
    .then(res => res.text())
    .then(xmlStr => new DOMParser().parseFromString(xmlStr, "text/xml"))
    .then(xml => {

      document.getElementById("loading").style.display = "none";

      let tenants = xml.getElementsByTagName("tenant");
      let rows = "";

      if (tenants.length === 0) {
        document.getElementById("emptyMsg").style.display = "block";
        document.getElementById("tenantRows").innerHTML = "";
        return;
      }

      for (let t of tenants) {
        let id = t.getElementsByTagName("id")[0].textContent;

        rows += `
          <tr>
            <td>${id}</td>
            <td><input id="name_${id}" value="${t.getElementsByTagName("name")[0].textContent}"></td>
            <td><input id="email_${id}" value="${t.getElementsByTagName("email")[0].textContent}"></td>
            <td><input id="phone_${id}" value="${t.getElementsByTagName("phone")[0].textContent}"></td>
            <td><input id="room_${id}" value="${t.getElementsByTagName("room")[0].textContent}"></td>
            <td><input id="rent_${id}" value="${t.getElementsByTagName("rent")[0].textContent}"></td>
            <td>${t.getElementsByTagName("status")[0].textContent}</td>
            <td>
              <button onclick="updateTenant(${id})">Update</button>
              <button class="danger" onclick="deleteTenant(${id})">Delete</button>
            </td>
          </tr>
        `;
      }

      document.getElementById("tenantRows").innerHTML = rows;
    })
    .catch(err => {
      console.error(err);
      alert("Failed to load tenants");
    });
}

// ==========================
// UPDATE TENANT
// ==========================
function updateTenant(id) {

  if (!confirm("Update tenant details?")) return;

  let data =
    `action=update&id=${id}` +
    `&name=${encodeURIComponent(document.getElementById("name_" + id).value)}` +
    `&email=${encodeURIComponent(document.getElementById("email_" + id).value)}` +
    `&phone=${encodeURIComponent(document.getElementById("phone_" + id).value)}` +
    `&room=${document.getElementById("room_" + id).value}` +
    `&rent=${document.getElementById("rent_" + id).value}`;

  fetch("tenant", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: data
  })
    .then(() => loadTenants())
    .catch(() => alert("Update failed"));
}

// ==========================
// DELETE TENANT
// ==========================
function deleteTenant(id) {

  if (!confirm("Are you sure you want to delete this tenant?")) return;

  fetch("tenant", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: `action=delete&id=${id}`
  })
    .then(() => loadTenants())
    .catch(() => alert("Delete failed"));
}

// ==========================
// AUTO LOAD ON PAGE OPEN
// ==========================
if (document.getElementById("tenantRows")) {
  loadTenants();
}

// ==========================
// ADD TENANT
// ==========================
// ==========================
// ADD TENANT
// ==========================
function addTenant() {
  console.log("addTenant() called");

  // Get values
  let name = document.getElementById("name").value;
  let email = document.getElementById("email").value;
  let phone = document.getElementById("phone").value;
  let room = document.getElementById("roomNumber").value;
  let rent = document.getElementById("rent").value;
  let username = document.getElementById("username").value;
  let password = document.getElementById("password").value;

  // Validation
  if (!name || !email || !phone || !room || !rent || !username || !password) {
    document.getElementById("msg").innerText = "Please fill all fields";
    document.getElementById("msg").style.color = "red";
    return;
  }

  let data =
    `action=add` +
    `&name=${encodeURIComponent(name)}` +
    `&email=${encodeURIComponent(email)}` +
    `&phone=${encodeURIComponent(phone)}` +
    `&room=${room}` +
    `&rent=${rent}` +
    `&username=${encodeURIComponent(username)}` +
    `&password=${encodeURIComponent(password)}`;

  fetch("tenant", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: data
  })
    .then(res => res.text())
    .then(msg => {
      document.getElementById("msg").innerText = msg;

      if (msg.includes("added")) {
        document.getElementById("msg").style.color = "green";

        // 🔴 SHOW CREDENTIALS TO ADMIN
        alert(`✅ TENANT REGISTERED!\n\nPlease share these credentials with the tenant:\n\nUsername: ${username}\nPassword: ${password}\n\n(Click OK to clear form)`);

        document.querySelectorAll("input").forEach(i => i.value = "");
      } else {
        document.getElementById("msg").style.color = "red";
      }
    })
    .catch(() => {
      document.getElementById("msg").innerText = "Request failed";
      document.getElementById("msg").style.color = "red";
    });
}
