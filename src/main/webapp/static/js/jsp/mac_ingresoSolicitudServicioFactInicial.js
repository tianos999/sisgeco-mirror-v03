function inicializar_mac_ingresoSolicitudServicioFactInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteISSF_Mac").button();
    estilizaBoton("#btnSiguienteISSF_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorISSF_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);
    
    $("#btnSiguienteISSF_Mac").click(function(){
        var prueba = [{
            id:"#txtIdProvinciaISSF_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoISSF_Mac",
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#msjErrorISSF_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        } else {
            ajaxGeneral("validandoCierreOficinaDeRecaudacion.htm", {
                idProvincia: $("#txtIdProvinciaISSF_Mac").val(),
                idDistrito: $("#txtIdDistritoISSF_Mac").val()
            }, function() {
                $("#msjErrorISSF_Mac").html("<span class='lbinfo'>VALIDANDO...</span>");
                $("#btnSiguienteISSF_Mac").button("option", "disabled", true);
            }, function(datar) {
                ejecutarSuccessDefault(datar,
                    function(mensaje, data) {
                        exito = true;
                        $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                        $("#msjErrorISSF_Mac").html(mensaje);
                        var data = new Object();
                        data.id_provincia= $("#txtIdProvinciaISSF_Mac").val();
                        data.id_distrito= $("#txtIdDistritoISSF_Mac").val();
                        data.provincia= $("#txtDescProvinciaISSF_Mac").val();
                        data.distrito= $("#txtDescDistritoISSF_Mac").val();            
                        cargaDinamicoComercial($("#txtHFlujoISSSCI_Mac").val(), "accionIngresarSolicitudServicioFact", "#ingresarSolicitudServicioFactPadre",data);
                    }, function(mensaje) {
                    $("#msjErrorISSF_Mac").html(mensaje);
                    $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSF_Mac").focus();
                }, function(mensaje) {
                    $("#msjErrorISSF_Mac").html(mensaje);
                    $("#btnSiguienteISSF_Mac").button("option", "disabled", false);
                    $("#btnSiguienteISSF_Mac").focus();
                });
            },
            function(a, b, errorThrow) {
                $("#msjErrorISSF_Mac").html(errorThrow);
            });
        }
    });
    verificarCambiosAC("#txtIdProvinciaISSF_Mac", ["#txtDescProvinciaISSF_Mac","#txtIdDistritoISSF_Mac", "#txtDescDistritoISSF_Mac"]);
    
    //    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaISSF_Mac", "#txtDescProvinciaISSF_Mac", "#txtIdDistritoISSF_Mac", 
    //        function(idProvincia){
    //            obtenerDistritos(idProvincia, 0, "#txtIdDistritoISSF_Mac","#txtDescDistritoISSF_Mac", "#btnSiguienteISSF_Mac", null);
    //        }, 1, null, null);
    //    
    //    $("#txtIdProvinciaISSF_Mac").focus();

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaISSF_Mac",
        descCompProvincia : "#txtDescProvinciaISSF_Mac",
        idCompDistrito : "#txtIdDistritoISSF_Mac",
        descCompDistrito : "#txtDescDistritoISSF_Mac",
        idCompSiguiente : "#btnSiguienteISSF_Mac",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}