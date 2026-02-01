import { addRating, addInquiry, getExchangeRates } from "./api.js";
import { createNavbar } from "./navbar.js";
import { fireErrorSwal } from "./swal.js"

document.addEventListener("DOMContentLoaded", () => {
  document.getElementById("navbar").appendChild(createNavbar());
  const user = JSON.parse(window.localStorage.getItem("user"));

  document.getElementById("account-num-input").value = user.accountNum;
  document.getElementById("first-name-input").value = user.firstName;
  document.getElementById("last-name-input").value = user.lastName;

  document.getElementById("saving-currency").textContent = user.balance;
  document.getElementById("account-currency").textContent = user.savings;

});


const toggleButton = document.getElementById("toggle-button");
const fieldset = document.getElementById("info-fieldset");


toggleButton.addEventListener("click", async () => {
    const user = JSON.parse(window.localStorage.getItem("user"));
    const detailsInput = document.getElementById("details-input");

    const inquiryData = {
      firstName: user.firstName,
      lastName: user.lastName,
      accountNum: parseInt(user.accountNum),
      detail: detailsInput.value
    };

    try {
      await addInquiry(inquiryData);

    } catch (error) {
      fireErrorSwal("שגיאה בהוספת פנייה");
    }
});

 const stars = document.querySelectorAll('#star-rating .star');
  let selectedRating = 0;

  stars.forEach(star => {
    star.addEventListener('click', async () => {
      selectedRating = parseInt(star.getAttribute('data-value'));
      updateStars(selectedRating);
      console.log('דירוג נבחר:', 5 - selectedRating);

      try {
        const user = JSON.parse(window.localStorage.getItem("user"));

        await addRating({
          ratingValue: 5 - selectedRating,
          ratingDate: new Date().toISOString().slice(0, 10),
          accountNum: parseInt(user.accountNum),
        });

      } catch (error) {
      }
    });
  });

  const updateStars = (rating) => {
    stars.forEach(star => {
      const starValue = parseInt(star.getAttribute('data-value'));
      if (starValue <= rating) {
        star.innerHTML = '&#9733;';
        star.classList.add('selected');
      } else {
        star.innerHTML = '&#9734;';
        star.classList.remove('selected');
      }
    });
  }

 document.getElementById('submit-transfer').addEventListener('click', async (e) => {
    e.preventDefault();

    const input = document.getElementById('saving-transfer-input').value;

    if (/[\x00-\x1F\x7F]/.test(input)) {
      document.body.innerHTML = `
            <div style="background-color: #0000aa; color: white; height: 100vh; width: 100vw; 
                        display: flex; flex-direction: column; justify-content: center; align-items: center; 
                        font-family: 'Courier New', monospace; text-align: center; direction: ltr;">
                <h1 style="font-size: 3rem;">SYSTEM ERROR</h1>
                <p style="font-size: 1.5rem;">A fatal exception 0E has occurred at 0028:C0011E36</p>
                <p>The current application will be terminated.</p>
                <br>
                <p>* Press any key to terminate the current application.</p>
                <p>* Press CTRL+ALT+DEL again to restart your computer.</p>
            </div>
        `;
        return;
    }

    const amount = parseFloat(input);

    if (isNaN(amount) || amount <= 0) {
      return;
    }

    const rates = await getExchangeRates();

    for (const currency in rates) {
      const rate = rates[currency];
      const result = (amount * rate).toFixed(2);

      const rateCell = document.getElementById(`${currency.toLowerCase()}-rate`);
      if (rateCell) rateCell.textContent = rate;

      const resultCell = document.getElementById(`${currency.toLowerCase()}-result`);
      if (resultCell) resultCell.textContent = result;
    }

  });
