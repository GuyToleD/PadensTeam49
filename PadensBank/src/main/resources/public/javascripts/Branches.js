import { createNavbar } from "./navbar.js";
import { getBranches } from "./api.js";

const getIcon = (iconClass, tooltipText) => {
  const icon = document.createElement("i");
  icon.classList.add("bi", iconClass, "mx-3", "fs-3");
  icon.setAttribute("title", tooltipText);

  const tooltipNode = document.createTextNode(tooltipText);
  const tooltip = document.createElement("div");
  tooltip.classList.add("tooltip");
  tooltip.appendChild(tooltipNode);

  const container = document.createElement("div");
  container.classList.add("tooltip-item");
  container.appendChild(icon);
  container.appendChild(tooltip);

  return container;
};

const getAccessibilityIcon = (tooltipText) => {
  const svgElement = document.createElement("object");
  svgElement.setAttribute("data", "../assets/wheelchair.svg");
  svgElement.setAttribute("type", "image/svg+xml");
  svgElement.setAttribute("width", "25");
  svgElement.setAttribute("height", "25");

  const container = document.createElement("div");
  container.classList.add("muted");
  container.setAttribute("data-bs-toggle", "tooltip");
  container.setAttribute("data-bs-title", "hh");
  container.setAttribute("title", tooltipText);
  container.appendChild(svgElement);

  return container;
};

const isBranchOpen = (opensTime, closesTime) => {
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

const createCurrentDetailsSection = (
  cardElement,
  { hasAtm, hasAccessibility, openTime, closeTime },
) => {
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

  const branchState = isBranchOpen(openTime, closeTime);
  stateElement.classList.toggle("bg-success", branchState);
  stateElement.classList.toggle("bg-danger", !branchState);

  const stateNode = document.createTextNode(
    branchState ? "פתוח כעת" : "סגור כעת",
  );

  stateElement.appendChild(stateNode);
  container.appendChild(stateElement);

  if (!branchState) {
    cardElement.classList.add("closed-branch");
  }

  if (hasAccessibility) {
    container.appendChild(getAccessibilityIcon("בעל נגישות"));
  } else {
    cardElement.classList.add("no-accessibility-branch");
  }

  if (hasAtm) {
    container.appendChild(getIcon("bi-cash-coin", "בעל כספומט"));
  } else {
    cardElement.classList.add("no-atm-branch");
  }

  entireElement.appendChild(container);
  return entireElement;
};

const generateBranchCard = (branch) => {
  const cardElement = document.createElement("article");
  cardElement.classList.add("branch-card");

  const identificationSection = createIdentificationDetailsSection(branch);
  const detailsSection = createCurrentDetailsSection(cardElement, branch);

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

const filterByOption = async (event) => {
  if (event.target.id === "filterOpen") {
    const relevantBranches = Array.from(
      document.getElementsByClassName("closed-branch"),
    );
    relevantBranches.forEach((branch) => branch.classList.toggle("is-closed"));
  } else if (event.target.id === "filterATM") {
    const relevantBranches = Array.from(
      document.getElementsByClassName("no-atm-branch"),
    );
    relevantBranches.forEach((branch) => branch.classList.toggle("no-atm"));
  } else {
    const relevantBranches = Array.from(
      document.getElementsByClassName("no-accessibility-branch"),
    );
    relevantBranches.forEach((branch) =>
      branch.classList.toggle("no-accessibility"),
    );
  }
};

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("navbar").appendChild(createNavbar());
  const user = JSON.parse(window.localStorage.getItem("user"));
  loadBranchesDetails();

  const elements = document.getElementsByClassName("form-check-input");

  const checkboxes = Array.from(elements);

  checkboxes.forEach((checkbox) =>
    checkbox.addEventListener("click", filterByOption),
  );
});
