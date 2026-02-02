// ==========================
// ADD PAYMENT
// ==========================
function addPayment() {
  console.log("addPayment() called");
  alert("DEBUG: Clicked Record Payment!");

  let tenantId = document.getElementById("tenantId").value;
  let amount = document.getElementById("amount").value;
  let date = document.getElementById("date").value;

  if (!tenantId || !amount || !date) {
    document.getElementById("msg").innerText = "Please fill all fields";
    return;
  }

  let data = `action=add&tenantId=${tenantId}&amount=${amount}&date=${date}`;

  fetch("payment", {
    method: "POST",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: data
  })
    .then(r => r.text())
    .then(msg => {
      document.getElementById("msg").innerText = msg;
      if (msg.includes("success") || msg.includes("added")) {
        document.getElementById("msg").style.color = "green";
        // clear fields
        document.getElementById("tenantId").value = "";
        document.getElementById("amount").value = "";
      } else {
        document.getElementById("msg").style.color = "red";
      }
    })
    .catch(err => {
      alert("Payment Request Failed");
      console.error(err);
    });
}

// ==========================
// LOAD PAYMENTS
// ==========================
function loadPayments() {
  console.log("loadPayments() called");
  let tenantId = document.getElementById("tenantId").value;

  fetch(`payment?action=view&tenantId=${tenantId}`)
    .then(r => r.text())
    .then(xmlStr => new DOMParser().parseFromString(xmlStr, "text/xml"))
    .then(xml => {
      let rows = "";
      let payments = xml.getElementsByTagName("payment");

      if (payments.length === 0) {
        rows = "<tr><td colspan='4'>No payments found</td></tr>";
      }

      for (let p of payments) {
        rows += `
            <tr>
                <td>${p.getElementsByTagName("id")[0].textContent}</td>
                <td>${p.getElementsByTagName("amount")[0].textContent}</td>
                <td>${p.getElementsByTagName("date")[0].textContent}</td>
                <td>${p.getElementsByTagName("status")[0].textContent}</td>
            </tr>`;
      }
      document.getElementById("paymentRows").innerHTML = rows;
    })
    .catch(e => console.error(e));
}
