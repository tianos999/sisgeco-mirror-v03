function inicializa_cambiarContrasenia(usuario) {
    $("#btnCambiar").button();
    $("#resete").button();
    $("#btnContinuar").button();
    $("#btnCancelar").button();
    $("#btnCambiar").button("option", "disabled", 'true');
    $("#contrasena_actual").focus();
    
    $("#btnContinuar").hide();
    $("#contrasena_actual").focus();

    $("#contrasena_actual").keypress(function(event) {
        $("#btnCambiar").button("option", "disabled", '');
        if (event.which === 13) {
            $("#contrasena_nueva").focus();
            return false;
        }
    });
    $("#contrasena_nueva").keypress(function(event) {
        $("#btnCambiar").button("option", "disabled", '');
        if (event.which === 13) {
            $("#btnCambiar").focus();
            return false;
        }
    });
    $("#btnCambiar").click(function() {
        var compCambiarContrasena = [
            {id: "#contrasena_actual", descripcion: "CONTRASE&ntilde;A_ACTUAL"},
            {id: "#contrasena_nueva", descripcion: "CONTRASE&ntilde;A_NUEVA"}
        ];
        var mensaje = evaluarCamposVacios(compCambiarContrasena);
        if ($.trim(mensaje).length !== 0) {
            $("#mensaje").html("CAMPOS FALTANTES: " + mensaje);
        }
        else
        {
            if ($.trim($("#contrasena_actual").val()) === $.trim($("#contrasena_nueva").val()))
            {
                funcion_ajax_cambiarContrasena($("#contrasena_actual").val(), $("#tkRECCON").val());
            }
            else
            {
                $("#mensaje").html("Las contrase\u00F1as no coinciden");
            }
        }
    });

    $("#btnContinuar").click(function() {
        window.location = 'login.htm';
    });

    $("#btnCancelar").click(function() {
        window.location = 'login.htm';
    });
}
