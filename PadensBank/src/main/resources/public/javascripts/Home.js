import { createNavbar } from "./navbar.js";
import { getTransactions, getCategories, postTransaction } from "./api.js";

let formModal;

const isTransactionUp = (fromAccount, accountNum) => {
  return fromAccount == accountNum ? "down" : "up";
};

const generateTransactionCard = (
  accountNum,
  { amount, description, fromAccount },
) => {
  const amountNode = document.createTextNode("₪" + amount.toLocaleString());
  const desNode = document.createTextNode(description);

  const amountContainer = document.createElement("span");
  amountContainer.classList.add("text-muted", "h5");
  const desContainer = document.createElement("span");
  desContainer.classList.add("h5");

  const card = document.createElement("article");
  card.classList.add(
    "my-1",
    "py-3",
    "px-3",
    "transition",
    isTransactionUp(fromAccount, accountNum),
  );

  amountContainer.appendChild(amountNode);
  desContainer.appendChild(desNode);
  card.appendChild(amountContainer);
  card.appendChild(desContainer);

  return card;
};

const loadAccountTransactions = async ({ accountNum }) => {
  const transactionsList = document.getElementById("transaction-list");

  const transactions = Array.from(await getTransactions(accountNum));

  transactions.forEach((transaction) => {
    const card = generateTransactionCard(accountNum, transaction);
    transactionsList.appendChild(card);
  });
};

const loadAccountCurrency = async ({ balance }) => {
  const currencyElement = document.getElementById("account-currency");

  const amountNode = document.createTextNode("₪" + balance.toLocaleString());

  currencyElement.appendChild(amountNode);
};

const formData = [
  {
    name: "account-number",
    element: document.getElementById("account-number"),
    rules: [(accountNumber) => accountNumber >= 10000],
  },
  {
    name: "amount",
    element: document.getElementById("amount"),
    rules: [(amount) => (/^[0-9]+.[0-9]+$/i).test(amount)],
  },
  {
    name: "categories",
    element: document.getElementById("categories"),
    rules: [],
  },
  {
    name: "description",
    element: document.getElementById("description"),
    rules: [(description) => 3 <= description && description <= 50],
  },
];

const isValueValid = (rules, value) => rules.every((rule) => rule(value));

const displayValidation = (condition, element) => {
  element.classList.toggle("is-valid", condition);
  element.classList.toggle("is-invalid", !condition);
}

const validateForm = () => {
  const invalidFields = formData
    .filter(({ element, rules }) => {
      const isValid = !isValueValid(rules, element.value);
      displayValidation(!isValid, element);
      return isValid;
    });

    return invalidFields.length === 0;
}

const validateInput = (event) => {
  const data = formData.filter((data) => data.name === event.target.id);
  const isValid = isValueValid(data[0].rules, data[0].element.value);

  displayValidation(isValid, data[0].element);
}

const onSubmit = (event) => {
  event.preventDefault();
  const user = JSON.parse(window.localStorage.getItem("user"));
  
  postTransaction(
    user.accountNum,
    document.getElementById("amount").textContent,
    document.getElementById("description").textContent,
    document.getElementById("categories").value,
    document.getElementById("account-number").textContent,
  );
}

const createCategoryDropDown = async () => {
  const selectionElement = document.getElementById("categories");
  const categories = await getCategories();

  categories.forEach((category) => {
    const optionItem = document.createElement("option");
    optionItem.setAttribute("value", category.id);
    const text = document.createTextNode(category.categoryName);
    optionItem.appendChild(text);
    selectionElement.appendChild(optionItem);
  });
}

const loadModal = () => {
 let newModalElement = document.getElementById("newTransactionModal");
 formModal = new bootstrap.Modal(newModalElement);
}

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("navbar").appendChild(createNavbar());
  const user = JSON.parse(window.localStorage.getItem("user"));
  loadAccountCurrency(user);
  loadAccountTransactions(user);
  createCategoryDropDown();
  const inputElements = Array.from(document.getElementsByTagName("input"));
  
  inputElements.forEach(element => element.addEventListener("input", validateInput));

  document.getElementById("submit-button").addEventListener("click", onSubmit);

  loadModal();
  document.getElementById("show-form").addEventListener("click", () => formModal.show());
});
