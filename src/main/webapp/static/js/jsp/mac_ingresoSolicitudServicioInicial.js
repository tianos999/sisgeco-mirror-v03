function inicializar_mac_ingresoSolicitudServicioInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito,sufijo,transition){
    $("#btnSiguiente"+sufijo).button();
    estilizaBoton("#btnSiguiente"+sufijo, BTN.SIGUIENTE);
    
    $("#btnSiguiente"+sufijo).click(function(){        
        var prueba = [{
            id:"#txtIdProvincia"+sufijo,
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistrito"+sufijo,
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#msjError"+sufijo).html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        } else {
            ajaxGeneral("validandoCierreOficinaDeRecaudacion.htm", {
                idProvincia: $("#txtIdProvincia"+sufijo).val(),
                idDistrito: $("#txtIdDistrito"+sufijo).val()
            }, function() {
                $("#msjError"+sufijo).html("<span class='lbinfo'>VALIDANDO...</span>");
                $("#btnSiguiente"+sufijo).button("option", "disabled", true);
            }, function(datar) {
                ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        exito = true;
                        $("#btnSiguiente"+sufijo).button("option", "disabled", false);
                        $("#msjError"+sufijo).html(mensaje);
                        var data = new Object();
                        data.id_provincia= $("#txtIdProvincia"+sufijo).val();
                        data.id_distrito= $("#txtIdDistrito"+sufijo).val();
                        data.provincia= $("#txtDescProvincia"+sufijo).val();
                        data.distrito= $("#txtDescDistrito"+sufijo).val();            
                        cargaDinamicoComercial($("#txtHFlujo"+sufijo).val(), transition, $("#ingresarSolicitudServicioPadre"+sufijo), data);
                    }, function(mensaje) {
                    $("#msjError"+sufijo).html(mensaje);
                    $("#btnSiguiente"+sufijo).button("option", "disabled", false);
                    $("#btnSiguiente"+sufijo).focus();
                }, function(mensaje) {
                    $("#msjError"+sufijo).html(mensaje);
                    $("#btnSiguiente"+sufijo).button("option", "disabled", false);
                    $("#btnSiguiente"+sufijo).focus();
                });
            },
            function(a, b, errorThrow) {
                $("#msjError"+sufijo).html(errorThrow);
            });
        }
    });
    verificarCambiosAC("#txtIdProvincia"+sufijo, ["#txtDescProvincia"+sufijo,"#txtIdDistrito"+sufijo, "#txtDescDistrito"+sufijo]);

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvincia"+sufijo,
        descCompProvincia : "#txtDescProvincia"+sufijo,
        idCompDistrito : "#txtIdDistrito"+sufijo,
        descCompDistrito : "#txtDescDistrito"+sufijo,
        idCompSiguiente : "#btnSiguiente"+sufijo,
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}