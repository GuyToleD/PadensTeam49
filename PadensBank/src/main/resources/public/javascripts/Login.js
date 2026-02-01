import { login } from "./api.js";

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("login").addEventListener("click", () => {
    loginUser(
      document.getElementById("accountNum").value,
      document.getElementById("password").value
    );
  });
});

const loginUser = async (accountNum, password) => {
  try {
    const userData = await login(accountNum, password);

    window.localStorage.setItem("user", JSON.stringify(userData));
    window.location.href = "/home";
  } catch (error) {
    Swal.fire({
      title: "שגיאה",
      text: "התחברות לא הצליחה",
      icon: "error",
      confirmButtonText: "סגור",
    });
  }
};
