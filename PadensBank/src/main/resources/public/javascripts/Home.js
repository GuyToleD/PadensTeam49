import { createNavbar } from "./navbar.js";
import { getTransactions } from "./api.js";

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

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("navbar").appendChild(createNavbar());
  const user = JSON.parse(window.localStorage.getItem("user"));
  loadAccountCurrency(user);
  loadAccountTransactions(user);
});
