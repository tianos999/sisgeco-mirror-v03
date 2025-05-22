function inicializar_mac_ingresoRedactarCartaUsuario(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnSiguienteISSF_Mac").button();
    estilizaBoton("#btnSiguienteISSF_Mac", BTN.SIGUIENTE);
    setMensaje("#msjIRCU_Mac", "INGRESE PROVINCIA Y DISTRITO DONDE SER&Aacute; REDACTADA LA CARTA AL USUARIO", MSG.INFO);
    
    $("#btnSiguienteISSF_Mac").click(function(){
        var prueba = [{
            id:"#txtIdProvinciaIRCU_Mac",
            descripcion:"PROVINCIA"
        },{
            id:"#txtIdDistritoIRCU_Mac",
            descripcion:"DISTRITO"
        }];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#msjIRCU_Mac", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);
        }else{
            var data = new Object();
            data.id_provincia= $("#txtIdProvinciaIRCU_Mac").val();
            data.id_distrito= $("#txtIdDistritoIRCU_Mac").val();
            data.provincia= $("#txtDescProvinciaIRCU_Mac").val();
            data.distrito= $("#txtDescDistritoIRCU_Mac").val();            
            cargaDinamicoComercial($("#txtHFlujoIRCU_Mac").val(), "accionRedactarCartaUsuario", "#ingresarRedactarCartaUsuario",data);
        }
    });
    verificarCambiosAC("#txtIdProvinciaIRCU_Mac", ["#txtDescProvinciaIRCU_Mac","#txtIdDistritoIRCU_Mac", "#txtDescDistritoIRCU_Mac"]);
    
    //    cargaDataAutoComp(listaProvinciasGenCarg, "#txtIdProvinciaIRCU_Mac", "#txtDescProvinciaIRCU_Mac", "#txtIdDistritoIRCU_Mac", 
    //        function(idProvincia){
    //            obtenerDistritos(idProvincia, 0, "#txtIdDistritoIRCU_Mac","#txtDescDistritoIRCU_Mac", "#btnSiguienteISSF_Mac", null);
    //        }, 1, null, null);
    //    
    //    $("#txtIdProvinciaIRCU_Mac").focus();

    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaIRCU_Mac",
        descCompProvincia : "#txtDescProvinciaIRCU_Mac",
        idCompDistrito : "#txtIdDistritoIRCU_Mac",
        descCompDistrito : "#txtDescDistritoIRCU_Mac",
        idCompSiguiente : "#btnSiguienteISSF_Mac",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

}