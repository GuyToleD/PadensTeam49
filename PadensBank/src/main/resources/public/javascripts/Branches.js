import { createNavbar } from "./navbar.js";
import { getBranches } from "./api.js";

const generateBranchCard = (branch) => {};

const loadBranchesDetails = () => {
  const branches = getBranches();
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
