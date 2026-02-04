import { createNavbar } from './navbar.js';
import { getMonthlyIncomeById, getMonthlyOutcomeById } from './api.js';
// import * as Utils from 'util';

document.addEventListener("DOMContentLoaded", async () => {
    document.getElementById("navbar").appendChild(createNavbar());
    const user = JSON.parse(window.localStorage.getItem('user'));
    const buttons = document.getElementsByClassName("statistics-nav-item");
    const buttonElements = Array.from(buttons);

    buttonElements.forEach((element) => element.addEventListener("click", changeActiveButton))
    
    await displayGraph(user);
})

const changeActiveButton = (event) => {
    if (!event.currentTarget.classList.contains("statistics-active-item")) {
        const buttons = document.getElementsByClassName("statistics-nav-item");
        const buttonElements = Array.from(buttons);

        buttonElements.forEach((element) => element.classList.toggle("statistics-active-item"))
    }
}

const displayGraph = async (user) => {
    // Replace with automatic values
    const months = ["January", "February", "Merch", "April", "May", "June", "July", "August", "September", "October", "November", "December"];


    
    try {
        const yValuesOutcome = await getMonthlyOutcomeById(user.accountNum);
        const yValuesIncome = await getMonthlyIncomeById(user.accountNum);
        const xValues = generateMonths(months);

        new Chart("transaction-graph", {
                type: "line",
                data: {
                    labels: xValues,
                    datasets: [
                    {
                        backgroundColor:"rgba(240, 161, 13, 0.83)",
                        borderColor: "rgba(240, 161, 13, 0.83)",
                        data: yValuesOutcome,
                        label: "הוצאות",
                    }, 
                    {
                        backgroundColor:"rgba(240, 13, 100, 0.83)",
                        borderColor: "rgba(240, 13, 100, 0.83)",
                        data: yValuesIncome,
                        label: "הכנסות",
                    }
                    ]
                },   
            });
    } catch (error) {
        alert("יש בעיה");
    }
};

const generateMonths = (months) => {
    const xValues = [];
    const indexArray = [];
    let month = parseInt(new Date().getMonth() + 1);

    for (let index = 0; index < months.length; index++) {
        indexArray.push(month);
        month = (month + 1) % 12;
    }

    for (let index = 0; index < months.length; index++) {
        xValues.push(months[indexArray[index]]);
    }

    return xValues;
}