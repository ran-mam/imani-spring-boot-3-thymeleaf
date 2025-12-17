const offcanvas = document.getElementById("offcanvasNavbar");
const navbar = document.getElementById('navbar');
const offcanvasToggler = document.getElementById('offcanvas-toggler');
const offcanvasClose = document.getElementById('offcanvas-close');
const mainContent = document.getElementById('main-content');
const menuItem = document.querySelectorAll('.c-drop-item a');
const currentPath = location.pathname;
const coll = document.getElementsByClassName("c-collapsible");
const dropdownMenu = document.querySelectorAll('.c-dropown-menu');

dropdownMenu.forEach(d => {
    // max-height: 0;

    // d.style.maxHeight = '0'
})

// ------------active menu---------------

menuItem.forEach(a => {
    const parent = a.parentElement.parentElement.parentElement.previousElementSibling;
    var content = parent.nextElementSibling;
    if (a.getAttribute('href') === currentPath) {
        a.classList.toggle("c-active");
        parent.classList.toggle("c-active");
        parent.classList.toggle('c-active-link');
        content.style.maxHeight = content.scrollHeight + "px";
    }
})


// ------------menu---------------

window.addEventListener("resize", function () {
    if (window.innerWidth <= 992) {
        offcanvas.style.transform = 'translateX(-300px)';
        navbar.style.marginLeft = '0';
        mainContent.style.marginLeft = '0';
        displayOffcanvasClose();

    } else {
        offcanvas.style.transform = 'translateX(0)';
        navbar.style.marginLeft = '300px';
        mainContent.style.marginLeft = '300px';
        offcanvasClose.style.display = 'none';
    }
})

offcanvasToggler.addEventListener('click', function () {
    offcanvas.style.transform = 'translateX(0)';

    if (window.innerWidth <= 992) displayOffcanvasClose();
})

offcanvasClose.addEventListener('click', function () {
    offcanvas.style.transform = 'translateX(-300px)';

    if (window.innerWidth <= 992) displayOffcanvasClose();
})

function displayOffcanvasClose() {
    offcanvasClose.style.display = offcanvas.style.transform.includes('300') ? 'none' : 'block';
}

// ------------dropdown offcanvas---------------

for (let i = 0; i < coll.length; i++) {
    coll[i].addEventListener("click", function () {
        var content = this.nextElementSibling;
        content.style.transition = 'max-height 0.4s ease-out';
        for (let j = 0; j < coll.length; j++) {
            if (i != j) {
                coll[j].classList.remove("c-active");
                coll[j].nextElementSibling.style.maxHeight = null;
            }
        }
        this.classList.toggle("c-active");
        content.style.maxHeight = content.style.maxHeight ? null : content.scrollHeight + "px";
    });
}

