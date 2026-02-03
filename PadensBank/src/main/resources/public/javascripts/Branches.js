import { createNavbar } from "./navbar.js";
import { getBranches } from "./api.js";

const getIcon = (iconClass) => {
  const icon = document.createElement("i");
  icon.classList.add("bi", iconClass);
  return icon;
};

const isBranchClose = (opensTime, closesTime) => {
  const currentTime = new Date();
  const currentTimeStamp =
    currentTime.getHours() + ":" + currentTime.getMinutes();
  return currentTimeStamp >= opensTime && currentTimeStamp < closesTime;
};

const createIdentificationDetailsSection = ({ name, address }) => {
  const entireElement = document.createElement("section");
  const nameElement = document.createElement("p");
  const addressElement = document.createElement("p");

  entireElement.classList.add("h-100");
  entireElement.setAttribute("dir", "rtl");
  nameElement.classList.add(
    "text-branch-size",
    "color-navy",
    "fw-bold",
    "mb-0",
  );
  addressElement.classList.add("text-branch-size", "color-lightblue", "m-0");

  const nameNode = document.createTextNode(name);
  const addressNode = document.createTextNode(address);

  nameElement.appendChild(nameNode);
  addressElement.appendChild(addressNode);
  entireElement.appendChild(nameElement);
  entireElement.appendChild(addressElement);

  return entireElement;
};

const createCurrentDetailsSection = ({
  hasAtm,
  hasAccessibility,
  openTime,
  closeTime,
}) => {
  const entireElement = document.createElement("section");
  const stateElement = document.createElement("p");

  entireElement.classList.add("d-flex-");
  entireElement.setAttribute("dir", "ltr");
  stateElement.classList.add(
    "text-dark",
    "bg-opacity-50",
    "px-3",
    "py-1",
    "rounded-pill",
  );

  const branchState = isBranchClose(openTime, closeTime);
  stateElement.classList.toggle("bg-success", branchState);
  stateElement.classList.toggle("bg-danger", !branchState);

  const stateNode = document.createTextNode(
    branchState ? "פתוח כעת" : "סגור כעת",
  );

  stateElement.appendChild(stateNode);
  entireElement.appendChild(stateElement);

  if (hasAccessibility) {
    entireElement.appendChild(getIcon("bi-person-wheelchair"));
  }

  if (hasAtm) {
    entireElement.appendChild(getIcon("bi-cash-coin"));
  }

  return entireElement;
};

const generateBranchCard = (branch) => {
  const identificationSection = createIdentificationDetailsSection(branch);
  const detailsSection = createCurrentDetailsSection(branch);

  const cardElement = document.createElement("article");
  cardElement.classList.add("branch-card");

  cardElement.appendChild(detailsSection);
  cardElement.appendChild(identificationSection);

  return cardElement;
};

const loadBranchesDetails = async () => {
  const branches = Array.from(await getBranches());
  const branchesList = document.getElementById("listContainer");

  branches.forEach((branch) => {
    const branchCard = generateBranchCard(branch);
    branchesList.appendChild(branchCard);
  });
};

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("navbar").appendChild(createNavbar());
  const user = JSON.parse(window.localStorage.getItem("user"));
  loadBranchesDetails();
});
