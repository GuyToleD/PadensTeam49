import { createNavbar } from './navbar.js';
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
    const xValues = ["January", "February", "Merch", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
    const yValuesOutcome = [];
    const yValuesIncome = [];

    
    try {
        const outcomeReq = await (await fetch(`transactions/${user.accountNum}/outcome`)).json();
        const incomeReq = await (await fetch(`transactions/${user.accountNum}/income`)).json();
        generateData(outcomeReq, yValuesOutcome);
        generateData(incomeReq, yValuesIncome);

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

function generateData(values, array) {
  values.forEach(value => {array.push(value.amount);})
}