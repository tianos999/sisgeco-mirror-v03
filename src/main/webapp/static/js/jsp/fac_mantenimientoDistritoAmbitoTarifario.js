function inicializar_fac_mantenimientoDistritoAmbitoTarifario(){
    $("#btnGuardarMDAT_Fac").click(function(){
        var data;
        if($("#idTodaEmpresaDAT_Fac").val()!=0){
            data = [
            {
                id:"#idNuevoAmbitoTarifarioMDAT_Fac",
                descripcion:"ID_AMBITO_TARIFARIO"
            }
            ]
        }
        else{
            data = [
            {
                id:"#idNuevoAmbitoTarifarioMDAT_Fac",
                descripcion:"ID_AMBITO_TARIFARIO"
            },

            {
                id:"#idProvinciaTodaMDAT_Fac",
                descripcion:"PROVINCIA"
            },

            {
                id:"#idDistritoTodaMDAT_Fac",
                descripcion:"DISTRITO"
            }
            ]                           
        }
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!=0){  
            $("#mensajeMDAT_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }
        else{
            var idAmbitoTarifario =  trim($("#idAmbitoTarifarioMDAT_Fac").val());
            if(idAmbitoTarifario.length == 0){
                $("#dialog-ConfirmaGuardarMADT_Fac").dialog("open");
            }
            else{
                $("#dialog-ConfirmaModificarMADT_Fac").dialog("open");
            }             
        }
    });
    $("#btnBuscarMDAT_Fac").click(function(){
        buscaAmbitoTarifarioDistrito(true);   
    });
    
    $("#btnCancelarMDAT_Fac").click(function(){
        cerrarPestania();
    });
}
function cargarComponentesDistritoMATR_Fac(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMADT_Fac", null,
        function(){
            guardaDistritoAmbitoTarifario(trim($("#idNuevoAmbitoTarifarioMDAT_Fac").val()));
        },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR AMBITO TARIFARIO ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarMADT_Fac", null,
        function(){
            modificarDistritoAmbitoTarifario();
        },null,"&#191; ESTA SEGURO QUE DESEA MODIFICAR AMBITO TARIFARIO ?");
    $("#btnGuardarMDAT_Fac").button();       
    $("#btnCancelarMDAT_Fac").button();
    $("#btnBuscarMDAT_Fac").button();
    estilizaBoton("#btnGuardarMDAT_Fac", BTN.GUARDAR);
    estilizaBoton("#btnCancelarMDAT_Fac", BTN.CANCELAR);
    estilizaBoton("#btnBuscarMDAT_Fac", BTN.BUSCAR);
}
function guardaDistritoAmbitoTarifario(idAmbitoTarifario){
    var data = {
        idAmbitoTarifario : idAmbitoTarifario,
        idProvincia : $("#idProvinciaTodaMDAT_Fac").val(),
        idDistrito : $("#idDistritoTodaMDAT_Fac").val(),
        descDistrito : $("#descNuevoAmbitoTarifarioMDAT_Fac").val()
    }
    //    alert(JSON.stringify(data));
    ajaxGeneral("guardaDistritoAmbitoTarifario.htm", data, function(){
        setMensaje("#mensajeMDAT_Fac", "GUARDANDO...", 1);
        $("#btnGuardarMDAT_Fac").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            $("#mensajeMDAT_Fac").html(mensaje);            
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);  
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);  
        })

    },
    function(jqXHR, textStatus, mensaje){
        $("#mensajeMDAT_Fac").html(mensaje);
    }, function(){
        //        buscaAmbitoTarifarioDistrito(false);
        });
}
function modificarDistritoAmbitoTarifario(){   
    var data = {
        idAmbitoTarifario : $("#idAmbitoTarifarioMDAT_Fac").val(),
        idNuevoAmbitoTarifario : $("#idNuevoAmbitoTarifarioMDAT_Fac").val(),
        idProvincia: $("#idProvinciaTodaMDAT_Fac").val(),
        idDistrito: $("#idDistritoTodaMDAT_Fac").val(),
        descDistrito: $("#descAmbitoTarifarioMDAT_Fac").val()
    }
    ajaxGeneral("modificaDistritoAmbitoTarifario.htm", data, function(){
        setMensaje("#mensajeMDAT_Fac", "GUARDANDO...", 1);
        $("#btnGuardarMDAT_Fac").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){             
            $("#mensajeMDAT_Fac").html(mensaje);
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);  
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);  
        })

    },
    function(jqXHR, textStatus, mensaje){
        $("#mensajeMDAT_Fac").html(mensaje);
    }, function(){
        buscaAmbitoTarifarioDistrito(false);
    });
}
function buscaAmbitoTarifarioDistrito(mostrarMensaje){
    var data = {
        idProvincia: $("#idProvinciaTodaMDAT_Fac").val(),
        idDistrito: $("#idDistritoTodaMDAT_Fac").val()
    }
    ajaxGeneral("buscarAmbitosTarifariosDistrito.htm", data, function(){
        $("#btnGuardarMDAT_Fac").button("option","disabled",true);
        radco("#idNuevoAmbitoTarifarioMDAT_Fac", true);
        $("#descAmbitoTarifarioMDAT_Fac").val("");
        if(mostrarMensaje)
            setMensaje("#mensajeMDAT_Fac", "OBTENIENDO AMBITO TARIFARIO DE DISTRITO...", 1);
        
    }, function(data){
        ejecutarSuccessDefault(data, function(mensaje , datare){
            if(mostrarMensaje)
                $("#mensajeMDAT_Fac").html(mensaje);
            var datar = JSON.parse(datare);
           
            $("#idAmbitoTarifarioMDAT_Fac").val(datar.idAmbitoTarifario);                    
            $("#descAmbitoTarifarioMDAT_Fac").val(datar.descripcion);           
            radco("#idNuevoAmbitoTarifarioMDAT_Fac", false);
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);
        }, function(mensaje){
            $("#mensajeMDAT_Fac").html(mensaje);
            $("#descAmbitoTarifarioMDAT_Fac").val("SIN ASIGNAR");

        })
    }, function(jqXHR, textStatus, mensaje){
        $("#mensajeMDAT_Fac").html(mensaje);
    },function(){
        $("#btnGuardarMDAT_Fac").button("option","disabled",false);
        obtenerAmbitosTarifarios("#idNuevoAmbitoTarifarioMDAT_Fac", "#descNuevoAmbitoTarifarioMDAT_Fac", "#btnGuardarMDAT_Fac");
        $("#idNuevoAmbitoTarifarioMDAT_Fac").focus();
    });
}
function after_ready_fac_mantenimientoDistritoAmbitoTarifario(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito,usuarioZonal){
    cargarComponentesDistritoMATR_Fac();
                 
 
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#idProvinciaTodaMDAT_Fac",
        descCompProvincia : "#descProvinciaTodaMDAT_Fac",
        idCompDistrito : "#idDistritoTodaMDAT_Fac",
        descCompDistrito : "#descDistritoTodaMDAT_Fac", 
        idCompSiguiente : "#btnBuscarMDAT_Fac"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    
}