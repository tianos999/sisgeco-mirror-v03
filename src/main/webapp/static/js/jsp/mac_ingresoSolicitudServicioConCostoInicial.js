function inicializar_mac_ingresoSolicitudServicioConCostoInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteISSCC_Mac").button();
    estilizaBoton("#btnSiguienteISSCC_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorISSCC_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);
    
    $("#btnSiguienteISSCC_Mac").click(function(){        
        var prueba = [{
            id:"#txtIdProvinciaISSCC_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoISSCC_Mac",
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#msjErrorISSCC_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        } else {
            ajaxGeneral("validandoCierreOficinaDeRecaudacion.htm", {
                idProvincia: $("#txtIdProvinciaISSCC_Mac").val(),
                idDistrito: $("#txtIdDistritoISSCC_Mac").val()
            }, function() {
                $("#msjErrorISSCC_Mac").html("<span class='lbinfo'>VALIDANDO...</span>");
                $("#btnSiguienteISSCC_Mac").button("option", "disabled", true);
            }, function(datar) {
                ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        exito = true;
                        $("#btnSiguienteISSCC_Mac").button("option", "disabled", false);
                        $("#msjErrorISSCC_Mac").html(mensaje);
                        var data = new Object();
                        data.id_provincia= $("#txtIdProvinciaISSCC_Mac").val();
                        data.id_distrito= $("#txtIdDistritoISSCC_Mac").val();
                        data.provincia= $("#txtDescProvinciaISSCC_Mac").val();
                        data.distrito= $("#txtDescDistritoISSCC_Mac").val();            
                        cargaDinamicoComercial($("#txtHFlujoISSSCI_Mac").val(), "accionIngresarSolicitudServicioConCosto", $("#ingresarSolicitudServicioConCostoPadre"),data);
                    }, function(mensaje) {
                    $("#msjErrorISSCC_Mac").html(mensaje);
                    $("#btnSiguienteISSCC_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSCC_Mac").focus();
                }, function(mensaje) {
                    $("#msjErrorISSCC_Mac").html(mensaje);
                    $("#btnSiguienteISSCC_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSCC_Mac").focus();
                });
            },
            function(a, b, errorThrow) {
                $("#msjErrorISSCC_Mac").html(errorThrow);
            });
        }
    });
    verificarCambiosAC("#txtIdProvinciaISSCC_Mac", ["#txtDescProvinciaISSCC_Mac","#txtIdDistritoISSCC_Mac", "#txtDescDistritoISSCC_Mac"]);
    
    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaISSCC_Mac", "#txtDescProvinciaISSCC_Mac", "#txtIdDistritoISSCC_Mac", 
        function(idProvincia){
            obtenerDistritos(idProvincia, 0, "#txtIdDistritoISSCC_Mac","#txtDescDistritoISSCC_Mac", "#btnSiguienteISSCC_Mac", null);
        }, 1, null, null);
    
    $("#txtIdProvinciaISSCC_Mac").focus();
}