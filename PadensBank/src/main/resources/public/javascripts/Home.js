import { createNavbar } from "./navbar.js";
import { getTransactions } from "./api.js";

let transactions;

const showTransactionDetails = ({ currentTarget }) => {
  const transaction = transactions[currentTarget.value];
  const user = JSON.parse(window.localStorage.getItem("user"));

  const titleElement = document.getElementById("dialog-title-tran");
  const dateElement = document.getElementById("tran-date");
  const amountElement = document.getElementById("tran-amount");
  const accountElement = document.getElementById("tran-acount_num");

  const titleNode = document.createTextNode(transaction.description);
  const dateNode = document.createTextNode(transaction.date);
  const amountNode = document.createTextNode(transaction.amount);
  const accountNode = document.createTextNode(
    user.accountNum == transaction.fromAccount
      ? transaction.toAccount
      : transaction.fromAccount,
  );

  titleElement.empty;

  titleElement.replaceChild(titleNode);
  dateElement.replaceChild(dateNode);
  amountElement.replaceChild(amountNode);
  accountElement.replaceChild(accountNode);
};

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

  const card = document.createElement("button");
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

  transactions = Array.from(await getTransactions(accountNum));
  let tranIndex = 0;

  transactions.forEach((transaction) => {
    const card = generateTransactionCard(accountNum, transaction);

    card.value = tranIndex++;
    //card.addEventListener("click", showTransactionDetails);

    card.setAttribute("type", "button");
    card.setAttribute("data-toggle", "modal");
    card.setAttribute("data-target", "#transaction-modal");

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
