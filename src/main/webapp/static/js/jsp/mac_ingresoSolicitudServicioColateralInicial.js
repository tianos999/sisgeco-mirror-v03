function inicializar_mac_ingresoSolicitudServicioColateralInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteISSC_Mac").button();
    estilizaBoton("#btnSiguienteISSC_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorISSC_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);
    
    $("#btnSiguienteISSC_Mac").click(function(){        
        var prueba = [{
            id:"#txtIdProvinciaISSC_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoISSC_Mac",
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#msjErrorISSC_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        } else {
            ajaxGeneral("validandoCierreOficinaDeRecaudacion.htm", {
                idProvincia: $("#txtIdProvinciaISSC_Mac").val(),
                idDistrito: $("#txtIdDistritoISSC_Mac").val()
            }, function() {
                $("#msjErrorISSC_Mac").html("<span class='lbinfo'>VALIDANDO...</span>");
                $("#btnSiguienteISSC_Mac").button("option", "disabled", true);
            }, function(datar) {
                ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        exito = true;
                        $("#btnSiguienteISSC_Mac").button("option", "disabled", false);
                        $("#msjErrorISSC_Mac").html(mensaje);
                        var data = new Object();
                        data.id_provincia= $("#txtIdProvinciaISSC_Mac").val();
                        data.id_distrito= $("#txtIdDistritoISSC_Mac").val();
                        data.provincia= $("#txtDescProvinciaISSC_Mac").val();
                        data.distrito= $("#txtDescDistritoISSC_Mac").val();            
                        cargaDinamicoComercial($("#txtHFlujoISSSCI_Mac").val(), "accionIngresarSolicitudServicioColateral", $("#ingresarSolicitudServicioColateralPadre"),data);
                    }, function(mensaje) {
                    $("#msjErrorISSC_Mac").html(mensaje);
                    $("#btnSiguienteISSC_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSC_Mac").focus();
                }, function(mensaje) {
                    $("#msjErrorISSC_Mac").html(mensaje);
                    $("#btnSiguienteISSC_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSC_Mac").focus();
                });
            },
            function(a, b, errorThrow) {
                $("#msjErrorISSC_Mac").html(errorThrow);
            });
        }
    });
    verificarCambiosAC("#txtIdProvinciaISSC_Mac", ["#txtDescProvinciaISSC_Mac","#txtIdDistritoISSC_Mac", "#txtDescDistritoISSC_Mac"]);
    
    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaISSC_Mac", "#txtDescProvinciaISSC_Mac", "#txtIdDistritoISSC_Mac", 
        function(idProvincia){
            obtenerDistritos(idProvincia, 0, "#txtIdDistritoISSC_Mac","#txtDescDistritoISSC_Mac", "#btnSiguienteISSC_Mac", null);
        }, 1, null, null);
    
    $("#txtIdProvinciaISSC_Mac").focus();
}