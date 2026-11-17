const form = document.querySelector("#machine-form");
const input = document.querySelector("#machine-number");
const error = document.querySelector("#form-error");
const results = document.querySelector("#results");
const grid = document.querySelector("#inventory-grid");

const demoInventory = [
  { name: "Snickers Berry Whip 75", emoji: "🍫", price: "₹75", stock: 14, capacity: 20 },
  { name: "Wholy Fudgy Cake Hazelnut Chocolate 35", emoji: "🍰", price: "₹35", stock: 13, capacity: 15 },
  { name: "The Drill Bite - Coffee Cocoa", emoji: "🍪", price: "₹60", stock: 9, capacity: 12 },
  { name: "Wholy Fudgy Cake Mocha Chocolate 35", emoji: "🍫", price: "₹35", stock: 10, capacity: 15 }
];

function renderInventory(machineNumber, inventory) {
  document.querySelector("#result-machine-number").textContent = `#${machineNumber}`;
  document.querySelector("#item-count").textContent = `${inventory.length} items`;
  grid.innerHTML = inventory.map(item => {
    const stockClass = item.stock === 0 ? "out" : item.stock <= 3 ? "low" : "";
    const stockText = item.stock === 0 ? "Out of stock" : `${item.stock} left`;
    return `<article class="item-card">
      <div class="item-emoji">${item.image ? `<img class="item-image" src="${item.image}" alt="${item.name}" loading="lazy" />` : item.emoji}</div>
      <h3>${item.name}</h3>
      <div class="item-meta"><span>${item.price}</span><span class="stock ${stockClass}">${stockText}</span></div>
    </article>`;
  }).join("");
  results.hidden = false;
  results.scrollIntoView({ behavior: "smooth", block: "start" });
}

function field(value, fallback = "") {
  return value == null ? fallback : value;
}

async function loadInventory(machineNumber) {
  const response = await fetch(`inventory-${machineNumber}.json`, { cache: "no-store" });
  if (!response.ok) throw new Error("No saved inventory snapshot exists for this machine.");
  const snapshot = await response.json();
  return (snapshot.items || []).map(item => {
    const stock = Number(field(item.remaining_capacity, 0));
    return {
      ...item,
      name: field(item.name, "Unknown item"),
      emoji: item.emoji || "📦",
      image: item.image || "",
      price: item.price != null ? `₹${item.price}` : "Price unavailable",
      stock: Number(item.stock ?? stock),
      capacity: Number(item.capacity ?? item.stock ?? stock)
    };
  }).filter(item => item.stock > 0);
}

form.addEventListener("submit", async event => {
  event.preventDefault();
  const machineNumber = input.value.trim();
  error.textContent = "";
  input.setCustomValidity("");
  if (!/^\d{6}$/.test(machineNumber)) {
    error.textContent = "Please enter a valid 6-digit machine number.";
    input.focus();
    return;
  }
  const button = document.querySelector("#check-button");
  button.disabled = true;
  button.querySelector("span").textContent = "Loading...";
  try {
    const inventory = await loadInventory(machineNumber);
    renderInventory(machineNumber, inventory);
    document.querySelector(".demo-note").textContent = "Saved inventory snapshot loaded locally.";
  } catch (requestError) {
    error.textContent = requestError.message;
  } finally {
    button.disabled = false;
    button.querySelector("span").textContent = "Check machine";
  }
});

input.addEventListener("input", () => {
  input.value = input.value.replace(/\D/g, "").slice(0, 6);
  error.textContent = "";
});
