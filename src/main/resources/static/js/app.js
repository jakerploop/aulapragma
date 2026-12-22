/*
 * AulaPragma · app.js
 * Semana 01: apertura y cierre básico del menú de navegación en móvil.
 */
(function () {
    'use strict';

    var botonMenu = document.getElementById('botonMenu');
    var menuPrincipal = document.getElementById('menuPrincipal');

    if (botonMenu && menuPrincipal) {
        botonMenu.addEventListener('click', function () {
            var abierto = botonMenu.getAttribute('aria-expanded') === 'true';
            botonMenu.setAttribute('aria-expanded', String(!abierto));
            botonMenu.setAttribute('aria-label', abierto ? 'Abrir menú de navegación' : 'Cerrar menú de navegación');
            menuPrincipal.classList.toggle('abierto', !abierto);
        });
    }
})();
