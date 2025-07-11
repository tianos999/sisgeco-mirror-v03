function inicializar_cat_administrarPredioTitular(){
    $("#btnBuscarClienteAPT_Cat").button();
    estilizaBoton("#btnBuscarClienteAPT_Cat", BTN.BUSCAR);
    saltoSiguiente("#txtNombresAPT_Cat" , "#txtApePatAPT_Cat", 'car');
    saltoSiguiente("#txtApePatAPT_Cat" , "#txtApeMatAPT_Cat", 'car');
    saltoSiguiente("#txtApeMatAPT_Cat" , "#txtIdProvinciaAPT_Cat", 'car');
    saltoSiguiente("#txtRazSocialAPT_Cat" , "#txtIdProvinciaAPT_Cat", 'car');
}
function evento_change_chkAceptaCambioAPT_Cat(flag,idTipoDocumentoT){
    $("#chkAceptaCambioAPT_Cat").change(function(){
        if($("#chkAceptaCambioAPT_Cat").is(":checked")){
            $("#btnBuscarClienteAPT_Cat").button("option","disabled",false);
            $(".clDocCliAPT").val("");$(".clDatCliAPT").val("");$(".clDocCliAPT").attr("disabled", false);$("#mensajeAPT_Cat").html("<span class='lbinfo'>INGRESE EL N&Uacute;MERO DE PARA BUSCAR O INGRESAR EL TITULAR</span>");
            $("#txtIdTipoDocAPT_Cat").focus();
        }else{
            $("#formAPT_Cat").get(0).reset();$(".clDocCliAPT").attr("disabled", true);$(".clDatCliAPT").attr("disabled", true);
            $("#btnBuscarClienteAPT_Cat").button("option","disabled",true);$("#mensajeAPT_Cat").html("<span class='lbinfo'>NO SE VA A MODIFICAR EL TITULAR DEL PREDIO</span>");
            if(flag){
                asignarValorAC("#txtIdTipoDocAPT_Cat", "#txtDescTipoDocAPT_Cat", idTipoDocumentoT);
            }
        }
    });
}
function inicioAPT_Cat(listaTipoDocSolicitante,listaProvinciaSF){
    verificarCambiosAC("#txtIdProvinciaAPT_Cat", ["#txtDescProvinciaAPT_Cat","#txtIdDistritoAPT_Cat","#txtDescDistritoAPT_Cat"], function(){$("#txtIdDistritoAPT_Cat").autocomplete("destroy");});
    cargaDataAutoComp(listaProvinciaSF, "#txtIdProvinciaAPT_Cat", "#txtDescProvinciaAPT_Cat", "#txtIdDistritoAPT_Cat", 
    function(idProvincia){
        obtenerDistritos(idProvincia, "0","#txtIdDistritoAPT_Cat", "#txtDescDistritoAPT_Cat", "#txtIdDistritoAPT_Cat");
    });

    cargaDatosCliente(listaTipoDocSolicitante, "#txtIdTipoDocAPT_Cat","#txtDescTipoDocAPT_Cat","#txtDocAPT_Cat","#btnBuscarClienteAPT_Cat","#mensajeAPT_Cat",".clDocCliAPT",".clDatCliAPT",
    function(){}, 
    function(cliente,tipoDoc){                
        var dir= cliente.to_ClienteDireccion;
        $("#txtTelCellAPT_Cat").val(cliente.celularCliente);$("#txtTelFijoAPT_Cat").val(cliente.telefonoCliente);
        if(tipoDoc==2){$("#txtRazSocialAPT_Cat").val(cliente.nombreCliente);} 
        else{$("#txtNombresAPT_Cat").val(cliente.nombreCliente);$("#txtApePatAPT_Cat").val(cliente.apellidoPaterno);$("#txtApeMatAPT_Cat").val(cliente.apellidoMaterno);}                
        $("#txtIdProvinciaAPT_Cat").val(dir.idProvincia);$("#txtDescProvinciaAPT_Cat").val(dir.descProvincia);
        $("#txtIdDistritoAPT_Cat").val(dir.idDistrito);$("#txtDescDistritoAPT_Cat").val(dir.descDistrito);   
        $("#mensajeAPT_Cat").html("<span class='lbinfo2'>CLIENTE ENCONTRADO</span>");
    },            
    function(tipoDoc){ 
        $("#btnAceptarDirAPT_Cat").button("option","disabled",false);
        var estado =tipoDoc==2;
        $("#txtNombresAPT_Cat").attr("disabled",estado);$("#txtApePatAPT_Cat").attr("disabled",estado);
        $("#txtApeMatAPT_Cat").attr("disabled",estado);$("#txtRazSocialAPT_Cat").attr("disabled",!estado);                
        if(estado){$("#txtRazSocialAPT_Cat").focus();}else{$("#txtNombresAPT_Cat").focus();}
        $("#mensajeAPT_Cat").append("<span class='lbinfo'>, REGISTRE UN NUEVO TITULAR</span>");
    }
);      
}