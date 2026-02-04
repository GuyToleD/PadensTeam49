import { createNavbar } from "./navbar.js";
import { getBranches } from "./api.js";

const getIcon = (iconClass) => {
  const icon = document.createElement("i");
  icon.classList.add("bi", iconClass, "mx-3", "fs-3");
  return icon;
};

const getAccessibilityIcon = () => {
  const svgElement = document.createElement("object");
  svgElement.setAttribute("data", "../assets/wheelchair.svg");
  svgElement.setAttribute("type", "image/svg+xml");
  svgElement.setAttribute("width", "25");
  svgElement.setAttribute("height", "25");

  return svgElement;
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
    "fs-5",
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
