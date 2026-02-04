import { createNavbar } from "./navbar.js";

const isTransactionUp = (fromAccount, accountNum) => {
  return fromAccount == accountNum ? "down" : "up";
};

const generateTransactionCard = (
  accountNum,
  { amount, description, fromAccount, toAccount },
) => {};

const loadAccountTransactions = async ({ accountNum }) => {
  const transactionsList = document.getElementById("transaction-list");

  const transactions = Array.from(await getTransactions());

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
});
