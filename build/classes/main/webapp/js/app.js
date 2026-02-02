// =====================================
// APP VERIFICATION
// =====================================
alert("JS IS WORKING! App.js loaded.");

// =====================================
// BLOCK FORM SUBMIT (NO PAGE REFRESH)
// =====================================
document.addEventListener("DOMContentLoaded", () => {

    const adminForm = document.getElementById("adminForm");
    const tenantForm = document.getElementById("tenantForm");

    if (adminForm) {
        adminForm.addEventListener("submit", function (event) {
            event.preventDefault(); // 🔴 stop refresh
            adminLogin();
        });
    }

    if (tenantForm) {
        tenantForm.addEventListener("submit", function (event) {
            event.preventDefault(); // 🔴 stop refresh
            tenantLogin();
        });
    }
});

// =====================================
// ADMIN LOGIN
// =====================================
function adminLogin() {

    console.log("adminLogin() called");

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();
    const msg = document.getElementById("msg");

    msg.innerText = "";

    // ---------- validation ----------
    if (username === "" || password === "") {
        msg.innerText = "Enter username and password";
        return;
    }

    fetch("adminLogin", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded",
            "X-Requested-With": "XMLHttpRequest" // 🔴 IMPORTANT (AuthFilter)
        },
        body:
            "username=" + encodeURIComponent(username) +
            "&password=" + encodeURIComponent(password)
    })
        .then(res => {
            if (res.status === 401) {
                throw new Error("Unauthorized");
            }
            return res.text();
        })
        .then(data => {
            console.log("ADMIN SERVER RESPONSE:", data);

            if (data.trim() === "success") {
                // alert("Login Success! Redirecting...");
                window.location.href = "adminDashboard.html";
            } else {
                document.getElementById("msg").innerText = "Login Failed: " + data;
                alert("SERVER_RESPONSE: " + data);
            }
        })
        .catch(err => {
            console.error(err);
            msg.innerText = "Error: " + err;
            alert("JS ERROR: " + err);
        });
}

// =====================================
// TENANT LOGIN
// =====================================
function tenantLogin() {

    console.log("tenantLogin() called");

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();
    const msg = document.getElementById("msg");

    msg.innerText = "";

    // ---------- validation ----------
    if (username === "" || password === "") {
        msg.innerText = "Enter username and password";
        return;
    }

    fetch("tenantLogin", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded",
            "X-Requested-With": "XMLHttpRequest" // 🔴 IMPORTANT
        },
        body:
            "username=" + encodeURIComponent(username) +
            "&password=" + encodeURIComponent(password)
    })
        .then(res => {
            if (res.status === 401) {
                throw new Error("Unauthorized");
            }
            return res.text();
        })
        .then(data => {
            console.log("TENANT SERVER RESPONSE:", data);

            if (data.trim() === "success") {
                window.location.href = "tenantDashboard.html";
            } else {
                msg.innerText = "Invalid tenant credentials";
            }
        })
        .catch(err => {
            console.error(err);
            msg.innerText = "Server error. Please try again.";
        });
}
