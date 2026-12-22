/*
 * AulaPragma · app.js
 * Semana 02: menú móvil + inscripción simulada y compartir en el detalle del curso.
 */
(function () {
    'use strict';

    /* ---------- Menú de navegación móvil ---------- */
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

    /* ---------- Inscripción simulada ---------- */
    var btnInscribir = document.getElementById('btnInscribir');
    var estadoInscripcion = document.getElementById('estadoInscripcion');

    if (btnInscribir && estadoInscripcion) {
        btnInscribir.addEventListener('click', function () {
            estadoInscripcion.textContent = '¡Listo! Tu inscripción simulada fue registrada. Te escribiremos con los siguientes pasos.';
            estadoInscripcion.hidden = false;
            btnInscribir.textContent = 'Inscripción registrada';
            btnInscribir.disabled = true;
        });
    }

    /* ---------- Compartir curso ---------- */
    var btnCompartir = document.getElementById('btnCompartir');
    var estadoCompartir = document.getElementById('estadoCompartir');

    if (btnCompartir && estadoCompartir) {
        btnCompartir.addEventListener('click', function () {
            var url = window.location.origin + btnCompartir.getAttribute('data-url');
            var titulo = btnCompartir.getAttribute('data-titulo') || document.title;

            function confirmar() {
                estadoCompartir.textContent = 'Enlace copiado al portapapeles.';
            }

            function copiarConRespaldo() {
                var campo = document.createElement('textarea');
                campo.value = url;
                campo.setAttribute('readonly', '');
                campo.style.position = 'fixed';
                campo.style.opacity = '0';
                document.body.appendChild(campo);
                campo.select();
                try {
                    document.execCommand('copy');
                    confirmar();
                } catch (error) {
                    estadoCompartir.textContent = 'No se pudo copiar el enlace. Copia esta dirección: ' + url;
                }
                document.body.removeChild(campo);
            }

            if (navigator.share) {
                navigator.share({ title: titulo, url: url }).then(confirmar).catch(function () { /* usuario canceló */ });
            } else if (navigator.clipboard && navigator.clipboard.writeText) {
                navigator.clipboard.writeText(url).then(confirmar).catch(copiarConRespaldo);
            } else {
                copiarConRespaldo();
            }
        });
    }
})();
