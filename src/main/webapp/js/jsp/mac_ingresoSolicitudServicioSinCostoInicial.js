function inicializar_mac_ingresoSolicitudServicioSinCostoInicial(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteISSSC_Mac").button();
    estilizaBoton("#btnSiguienteISSSC_Mac", BTN.SIGUIENTE);
    setMensaje("#msjErrorISSSC_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; ATENDIDA LA SOLICITUD", MSG.INFO);
    
    $("#btnSiguienteISSSC_Mac").click(function(){        
        var prueba = [{
            id:"#txtIdProvinciaISSSC_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoISSSC_Mac",
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#msjErrorISSSC_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        }else{
            var data = new Object();
            data.id_provincia= $("#txtIdProvinciaISSSC_Mac").val();
            data.id_distrito= $("#txtIdDistritoISSSC_Mac").val();
            data.provincia= $("#txtDescProvinciaISSSC_Mac").val();
            data.distrito= $("#txtDescDistritoISSSC_Mac").val();            
            cargaDinamicoComercial($("#txtHFlujoISSSCI_Mac").val(), "accionIngresarSolicitudServicioSinCosto", $("#ingresarSolicitudServicioSinCostoPadre"),data);
        }
    });
    verificarCambiosAC("#txtIdProvinciaISSSC_Mac", ["#txtDescProvinciaISSSC_Mac","#txtIdDistritoISSSC_Mac", "#txtDescDistritoISSSC_Mac"]);
    
    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaISSSC_Mac", "#txtDescProvinciaISSSC_Mac", "#txtIdDistritoISSSC_Mac", 
        function(idProvincia){
            obtenerDistritos(idProvincia, 0, "#txtIdDistritoISSSC_Mac","#txtDescDistritoISSSC_Mac", "#btnSiguienteISSSC_Mac", null);
        }, 1, null, null);
    
    $("#txtIdProvinciaISSSC_Mac").focus();
}