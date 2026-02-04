import { createNavbar } from "./navbar.js";
import { getBranches } from "./api.js";

const getIcon = (iconClass) => {
  const icon = document.createElement("i");
  icon.classList.add("bi", iconClass, "mx-3", "fs-3");
  return icon;
};

const getAccessibilityIcon = () => {
  const element = document.createElement("div");
  element.innerHTML =
    '<svg xmlns="http://www.w3.org/2000/svg" width="25" height="25" fill="currentColor" class="bi bi-person-wheelchair" viewBox="0 0 16 16">' +
    '<path d="M12 3a1.5 1.5 0 1 0 0-3 1.5 1.5 0 0 0 0 3m-.663 2.146a1.5 1.5 0 0 0-.47-2.115l-2.5-1.508a1.5 1.5 0 0 0-1.676.086l-2.329 1.75a.866.866 0 0 0 1.051 1.375L7.361 3.37l.922.71-2.038 2.445A4.73 4.73 0 0 0 2.628 7.67l1.064 1.065a3.25 3.25 0 0 1 4.574 4.574l1.064 1.063a4.73 4.73 0 0 0 1.09-3.998l1.043-.292-.187 2.991a.872.872 0 1 0 1.741.098l.206-4.121A1 1 0 0 0 12.224 8h-2.79zM3.023 9.48a3.25 3.25 0 0 0 4.496 4.496l1.077 1.077a4.75 4.75 0 0 1-6.65-6.65z"/>' +
    "</svg>";

  return element;
};

const isBranchClose = (opensTime, closesTime) => {
  const currentTime = new Date();
  const currentTimeStamp =
    currentTime.getHours() + ":" + currentTime.getMinutes();
  return currentTimeStamp >= opensTime && currentTimeStamp <= closesTime;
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
  const container = document.createElement("div");
  const stateElement = document.createElement("p");

  container.classList.add("d-flex", "justify-content-start", "my-4");
  entireElement.setAttribute("dir", "ltr");
  stateElement.classList.add(
    "text-dark",
    "bg-opacity-50",
    "px-4",
    "py-1",
    "rounded-pill",
    "mx-3",
  );

  const branchState = isBranchClose(openTime, closeTime);
  stateElement.classList.toggle("bg-success", branchState);
  stateElement.classList.toggle("bg-danger", !branchState);

  const stateNode = document.createTextNode(
    branchState ? "פתוח כעת" : "סגור כעת",
  );

  stateElement.appendChild(stateNode);
  container.appendChild(stateElement);

  if (hasAccessibility) {
    container.appendChild(getAccessibilityIcon());
  }

  if (hasAtm) {
    container.appendChild(getIcon("bi-cash-coin"));
  }

  entireElement.appendChild(container);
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
