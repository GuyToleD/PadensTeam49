import { createNavbar } from './navbar.js';

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("navbar").appendChild(createNavbar());
    const user = JSON.parse(window.localStorage.getItem('user'));
})

const displayGraph = () => {
    
}