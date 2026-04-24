const BASE = "http://localhost:8083/expense";

// Add transaction
function addTransaction() {
    const data = {
        title: document.getElementById("title").value,
        amount: parseFloat(document.getElementById("amount").value),
        type: document.getElementById("type").value,
        category: document.getElementById("category").value,
        date: document.getElementById("date").value
    };

    fetch(BASE + "/add", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    })
    .then(() => {
        clearForm();
        loadData();
    });
}

// Load data
function loadData() {
    fetch(BASE + "/all")
    .then(res => res.json())
    .then(data => {

        let income = 0, expense = 0;
        const list = document.getElementById("list");
        list.innerHTML = "";

        data.forEach(t => {
            if (t.type === "income") income += t.amount;
            else expense += t.amount;

            const li = document.createElement("li");
            li.innerHTML = `
                <span>${t.title} - ₹${t.amount} (${t.type})</span>
                <span>${t.date}</span>
            `;
            list.appendChild(li);
        });

        document.getElementById("income").innerText = "₹" + income;
        document.getElementById("expense").innerText = "₹" + expense;
        document.getElementById("balance").innerText = "₹" + (income - expense);
    });
}

// Sidebar toggle (mobile)
function toggleSidebar() {
    document.getElementById("sidebar").classList.toggle("active");
}

// Active menu
function setActive(el) {
    document.querySelectorAll(".sidebar li").forEach(li => li.classList.remove("active"));
    el.classList.add("active");
}

// Clear form
function clearForm() {
    document.getElementById("title").value = "";
    document.getElementById("amount").value = "";
    document.getElementById("category").value = "";
    document.getElementById("date").value = "";
}

// Logout
function logout() {
    localStorage.removeItem("user");
    window.location.href = "index.html";
}

loadData();