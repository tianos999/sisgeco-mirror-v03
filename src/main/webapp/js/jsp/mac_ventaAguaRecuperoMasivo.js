function inicializar_mac_ventaAguaRecuperoMasivo(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){    
    crearComponentesVARM_Mac(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito);
    asignarEventosVARM_Mac();
}
function crearComponentesVARM_Mac(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito){
    $("#btnBuscarRecuperosVARM_Mac").button();
    $("#btnEjecutarRecuperoMasivoVARM_Mac").button();
    $("#btnNuevoVARM_Mac").button();
    $("#btnCerrarVARM_Mac").button();
    estilizaBoton("#btnBuscarRecuperosVARM_Mac",BTN.BUSCAR);
    estilizaBoton("#btnEjecutarRecuperoMasivoVARM_Mac",BTN.GENERAR);
    estilizaBoton("#btnNuevoVARM_Mac",BTN.NUEVO);
    estilizaBoton("#btnCerrarVARM_Mac",BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaNuevoVARM_Mac" ,null,
        function(){
            cargaDinamicoComercial($("#id_flujoRecuperoMasivoVARM_Mac").val(), 'recargar', '#div_RecuperoMasivoVARM_Mac');
        }, 
        null, "&#191; DESEA RECARGAR PARA REALIZAR UN NUEVO RECUPERO MASIVO?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaSalirVARM_Mac" ,null,
        function(){
            cerrarPestania();
        }, 
        null, "&#191; DESEA SALIR DEL RECUPERO MASIVO DE VENTA DE AGUA ?");

    crearDialogMensajeConfirmacion("#dialog-ConfirmaRecuperoVARM_Mac" ,null,
        function(){
            ejecutarRecuperoMasivoVARM_Mac();
        }, 
        null, "&#191; DESEA REALIZAR EL RECUPERO MASIVO?");
    crearDialogInformacion("#dialog-verRecuperoSuministroVARM_Mac", null, 750, 445, "Cerrar","Lista de Recuperos Pendientes del Suministro"); 
    dataAutoSeleccionaProvinciaDistritoVARM_Mac = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaVARM_Mac",
        descCompProvincia : "#txtDescProvinciaVARM_Mac",
        idCompDistrito : "#txtIdDistritoVARM_Mac",
        descCompDistrito : "#txtDescDistritoVARM_Mac",
        funcionDistrito : funcionAutoComDistritosVARM_Mac
    };
    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoVARM_Mac);
    $("#divTablaRecuperosMasivoVARM_Mac").hide();
    crearTablaRecuperosPendientesMasivoVARM_Mac("#tablaRecuperosMasivoVARM_Mac","#ptablaRecuperosMasivoVARM_Mac");
    crearTablaRecuperosSuministroVARM_Mac("#tablaRecuperosXSuministroVARM_Mac","#ptablaRecuperosXSuministroVARM_Mac");
}
function crearTablaRecuperosPendientesMasivoVARM_Mac(tabla, pie){
    var c = ['id','Suministro','Monto','N&ordm; de Recuperos'];
    var cm =[ 
        {
        name:'numInscripcionOculto',
        index:'numInscripcionOculto',
        sorttype:"int",
        hidden:true,
        width:4,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        sorttype:"int",
        width:4,
        align:'center'
    },{
        name:'monto',
        index:'monto',
        width:3,
        align:'center'
    },{
        name:'numRecupero',
        index:'numRecupero',
        width:3,
        align:'center'
    }];
    jQuery(tabla).jqGrid({
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Lista Suministros con Recupero Pendiente',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname:'numInscripcion',
        sortorder:'desc',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
}
function crearTablaRecuperosSuministroVARM_Mac(tabla, pie){
    var c = ['Codigo Venta', 'Solicitud','N&ordm Inscripci&oacute;n','Cantidad(m<sup>3</sup>)','Precio'];
    var cm =[ {
        name:'codigoVenta',
        index:'codigoVenta',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'numSolicitud',
        index:'numSolicitud',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'numInscripcion',
        index:'numInscripcion',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'cantidad',
        index:'cantidad',
        sorttype:"int",
        width:2,
        align:'center'
    },{
        name:'precioM3',
        index:'precioM3',
        width:2,
        align:'center'
    }];
    jQuery(tabla).jqGrid({
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Recuperos pendientes',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname:'codigoVenta',
        sortorder:'desc',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
}
function funcionAutoComDistritosVARM_Mac(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloVARM_Mac", "#txtDescCicloVARM_Mac", "#btnBuscarRecuperosVARM_Mac");
    };
}
function asignarEventosVARM_Mac(){
    saltoSiguiente("#txtIdProvinciaVARM_Mac","#txtIdDistritoVARM_Mac");
    saltoSiguiente("#txtIdDistritoVARM_Mac","#txtIdCicloVARM_Mac");
    saltoSiguiente("#txtIdCicloVARM_Mac","#btnBuscarRecuperosVARM_Mac");
    $("#btnBuscarRecuperosVARM_Mac").click(function(){
        vdPrevioGPL_Fac();
    });    
    $("#btnNuevoVARM_Mac").click(function(){
        $("#dialog-ConfirmaNuevoVARM_Mac").dialog('open');
    });
    $("#btnCerrarVARM_Mac").click(function(){
        $("#dialog-ConfirmaSalirVARM_Mac").dialog("open");
    });
    $("#btnBuscarRecuperosVARM_Mac").click(function(){
        var prueba = [
        {
            id:"#txtIdProvinciaVARM_Mac",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoVARM_Mac",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdCicloVARM_Mac",
            descripcion:"CICLO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensaVARM_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdCicloVARM_Mac").focus();
        }else{
            buscarVentaPendienteRecuperoMasivoVARM_Mac(); 
        }
    });
    $("#btnEjecutarRecuperoMasivoVARM_Mac").click(function(){
        var prueba = [
        {
            id:"#txtIdProvinciaVARM_Mac",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoVARM_Mac",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdCicloVARM_Mac",
            descripcion:"CICLO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensaVARM_Mac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdCicloVARM_Mac").focus();
        }else{
            $("#dialog-ConfirmaRecuperoVARM_Mac").dialog('open');
        }
        
    });
    adcoui("#btnEjecutarRecuperoMasivoVARM_Mac", false);
}
function buscarVentaPendienteRecuperoMasivoVARM_Mac(){
    var url ="buscarRecuperoMasivoProvinciaDistritoCiclo.htm";
    var dataToSend = {
        idProvincia : $("#txtIdProvinciaVARM_Mac").val(),
        idDistrito: $("#txtIdDistritoVARM_Mac").val(),
        idCiclo: $("#txtIdCicloVARM_Mac").val()
    };     
    ajaxGeneral(url,dataToSend,
        function(){
            adcoui("#btnBuscarRecuperosVARM_Mac", false); 
            adcoui("#btnEjecutarRecuperoMasivoVARM_Mac", false);
            setMensaje("#mensaVARM_Mac", "CARGANDO RECUPEROS DE SUMINISTRO ...", 1);
            $("#tablaRecuperosMasivoVARM_Mac").clearGridData();
            $("#tablaRecuperosMasivoVARM_Mac").trigger('reloadGrid');
            $("#divTablaRecuperosMasivoVARM_Mac").hide();   
        }, function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, data){
                    var dataJson = JSON.parse(data);
                    $("#divTablaRecuperosMasivoVARM_Mac").show();             
                    for(var i in dataJson){
                        dataJson[i].numInscripcionOculto = dataJson[i].numInscripcion;
                        var btnSuministro="<input type='button' class='btnTr' onclick='cargaRecuperoSuministroVARM_Mac(\u0022"+dataJson[i].numInscripcion+"\u0022)'  value='"+dataJson[i].numInscripcion+"'>";
                        dataJson[i].numInscripcion=btnSuministro;
                    }
                    $("#tablaRecuperosMasivoVARM_Mac").setDataJQrid(dataJson);                        
                    $("#tablaRecuperosMasivoVARM_Mac").jqGrid('setCaption', 'SUMINISTROS CON RECUPERO(S) PENDIENTE(S) ');
                    $("#mensaVARM_Mac").html(mensaje);
                    adcoui("#btnEjecutarRecuperoMasivoVARM_Mac", true);
                }, 
                function(mensaje){
                    $("#mensaVARM_Mac").html(mensaje);
                },
                function(mensaje){
                    $("#mensaVARM_Mac").html(mensaje);
                }
                );            
        }, function(a,b,errorThrow){
            $("#mensaVARM_Mac").html(errorThrow);
        }, function(){
            adcoui("#btnBuscarRecuperosVARM_Mac", true);
            $("#txtIdCicloVARM_Mac").focus();
        });
}
function cargaRecuperoSuministroVARM_Mac(numInscripcion){
    var data = new Object();
    data.numSuministro = numInscripcion;
    ajaxGeneral("buscarDataCompraVentaAguaRecuperoXSuministro.htm", data, function(){
        $("#tablaRecuperosXSuministroVARM_Mac").clearGridData();
        $("#tablaRecuperosXSuministroVARM_Mac").trigger('reloadGrid');
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#tablaRecuperosXSuministroVARM_Mac").setDataJQrid(datat);
            $("#dialog-verRecuperoSuministroVARM_Mac").dialog("open");
            $("#lblverRecuperoSuministroVARM_Mac").html(msg);
        }, function(msg){
            $("#lblverRecuperoSuministroVARM_Mac").html(msg);
        }, function(msg){
            $("#lblverRecuperoSuministroVARM_Mac").html(msg);
        });
    }, function(){

        }, function(){
            
        });
}
function ejecutarRecuperoMasivoVARM_Mac(){
    var url ="ejecutarRecuperoMasivo.htm";
    var arraySuministroRecuperarRecupero = [];
    var data = $("#tablaRecuperosMasivoVARM_Mac").getGridParam('data');    
    for(var i in data){
        arraySuministroRecuperarRecupero.push(data[i].numInscripcionOculto);
    }
    var dataToSend = {
        listaSuministros:arraySuministroRecuperarRecupero
    };
    var exito = false;
    ajaxGeneral(url,dataToSend,
        function(){
            adcoui("#btnEjecutarRecuperoMasivoVARM_Mac", false);
            setMensaje("#mensaVARM_Mac", "REGISTRANDO PETICION DE RECUPERO ...", 1);
        }, function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, data){
                    exito = true;
                    $("#mensaVARM_Mac").html(mensaje);
                }, 
                function(mensaje){
                    $("#mensaVARM_Mac").html(mensaje);
                },
                function(mensaje){
                    $("#mensaVARM_Mac").html(mensaje);
                }
                );            
        }, function(a,b,errorThrow){
            $("#mensaVARM_Mac").html(errorThrow);
        }, function(){
            adcoui("#btnEjecutarRecuperoMasivoVARM_Mac", !exito);
        });
}