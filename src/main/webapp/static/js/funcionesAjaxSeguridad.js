//administracion Usuarios
var ajaxloading = "<p class='lblinfo2' style='margin-top:100px;width=100%'>Cargando...</p><p align='center' ><img src='../resources/imagenes/loading_ajax.gif'></p>";
var ajaxloading2 = "<p class='lblinfo2' style='margin-top:100px;width=100%;'>Cargando...</p><p align='center' ><img src='../resources/imagenes/loading_process.gif'></p>";
function funcion_ajax_cambiarContrasena(contrasena, numCambioContrasena)
{
    $.ajax({
        type: 'POST',
        data: {
            pass: contrasena,
            numCambioContrasena: numCambioContrasena
        },
        url: "cambiarContrasenaUsuario.htm",
        success: function(datar) {
            var datar = JSON.parse(datar);
            if (datar.rpta === "exito") {
                $("#mensaje").html("<p class='lbinfo2'>Actualizaci&oacute;n Exitosa");
                $("#contrasena_nueva").attr('disabled', true);
                $("#contrasena_actual").attr('disabled', true);
                $("#btnCambiar").button("option", "disabled", 'true');
                $("#resete").button("option", "disabled", 'true');
                $("#btnCancelar").button("option", "disabled", 'true');
                $("#mensaje1").html("<p align='center'><img src='resources/imagenes/loading_process.gif'></p>");
                setTimeout(function() {
                    window.location = 'login.htm';
                }, T_NORMAL);
            } else {
                $("#mensaje").html(datar.rpta);
            }
        },
        error: function() {
            $("#mensaje").html("...Ocurri&oacute; alg&uacute;n error en la transferencia !");
        }
    });
}
function trim(myString) {
    return myString.replace(/^\s+/g, '').replace(/\s+$/g, '');
}
function  valida_email(valor)
{
    var reg = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
//    var reg = /(^[a-zA-Z0-9._-]{1,30})@([a-zA-Z0-9.-]{1,30}$)/;
    return reg.test(valor);
}
function permite(elEvento, permitidos) {
    // Variables que definen los caracteres permitidos
    var numeros = "0123456789";
    var caracteres = "abcdefghijklmn\xF1opqrstuvwxyzABCDEFGHIJKLMN\xD1OPQRSTUVWXYZ";
    var numeros_caracteres = numeros + caracteres;
    var teclas_especiales = [8, 13, 32, 9, 35, 36, 37, 39, 46];
    var aceptado = false;
    // Seleccionar los caracteres a partir del parametro de la funcion
    switch (permitidos) {
        case 'num':
            permitidos = numeros;
            break;
        case 'car':
            permitidos = caracteres;
            aceptado = true;
            break;
        case 'num_car':
            permitidos = numeros_caracteres;
            aceptado = true;
            break;
    }
    // Obtener la tecla pulsada
    var evento = elEvento || window.event;
    var codigoCaracter = evento.charCode || evento.keyCode;
    var caracter = String.fromCharCode(codigoCaracter);
    // Comprobar si la tecla pulsada es alguna de las teclas especiales
    // (teclas de borrado y flechas horizontales)
    var tecla_especial = false;
    // para ? ?
    
    if ((elEvento.which == 241 || elEvento.which == 209) && aceptado) {
        return true;
    }

    for (var i in teclas_especiales) {
        if (codigoCaracter == teclas_especiales[i] && evento.shiftKey != 1) {
            tecla_especial = true;
            break;
        }
    }
    return permitidos.indexOf(caracter) != -1 || tecla_especial;
}