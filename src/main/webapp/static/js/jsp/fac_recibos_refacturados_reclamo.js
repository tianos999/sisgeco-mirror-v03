var tablaReFacRe_fac = "#listReFacRe_fac";
function inicializar_fac_recibos_refacturados_reclamo(listas){
    crearComponentesReFacRe_fac(listas);
    asignarEventosReFacRe_fac();
    iniciarReFacRe_fac();
}
function crearComponentesReFacRe_fac(listas){
    $("#tabsReFacRe_fac").crearTabs({
        selects:[{
            index:1,
            input:"#txtFundamentoReFacRe_fac"
        }]
    });
    $("#btnBuscarReclamoReFacRe_fac").button();
    $("#btnRecargarReFacRe_fac").button();
    
    estilizaBoton("#btnBuscarReclamoReFacRe_fac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarReFacRe_fac", BTN.ACTUALIZAR_RECARGAR);
        
    crearTablaReFacRe_fac();
    
    verificarCambiosAC("#txtIdProvinciaReFacRe_fac", ["#txtDescProvinciaReFacRe_fac","#txtIdDistritoReFacRe_fac", "#txtDescDistritoReFacRe_fac"]);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listas.listaProvinciasGenCarg,
        usuarioProvincia:listas.usuarioProvincia,
        usuarioDistrito: listas.usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaReFacRe_fac",
        descCompProvincia : "#txtDescProvinciaReFacRe_fac",
        idCompDistrito : "#txtIdDistritoReFacRe_fac",
        descCompDistrito : "#txtDescDistritoReFacRe_fac",
        idCompSiguiente : "#txtNumReclamoReFacRe_fac",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function asignarEventosReFacRe_fac(){
    
    saltoSiguiente("#txtNumReclamoReFacRe_fac", "#btnBuscarReclamoReFacRe_fac", 'num');
    buscaEscogeDocumento({
        input:"#txtNumReclamoReFacRe_fac",
        btn:"#btnBuscarReclamoReFacRe_fac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    
    $("#btnRecargarReFacRe_fac").click(function(){
        $("#dialog-nuevoNegociacionReFacRe_fac").dialog("open");
    });
    
    $("#btnBuscarReclamoReFacRe_fac").click(function(){
        var numReclamo = $("#txtNumReclamoReFacRe_fac").val();
        if(numReclamo.length==0){
            setMensaje("#mensajeReFacRe_fac", "CAMPO FALTANTE: NUMERO DE RECLAMO", 3);
            $("#txtNumReclamoReFacRe_fac").focus();
            return;
        }
        buscarReclamoReFacRe_fac();
    });    
}
function iniciarReFacRe_fac(){
    adcoui("#btnBuscarReclamoReFacRe_fac", true);
    $('#tabsReFacRe_fac').tabs("option", "selected", 0 );    
    
    $("#tablaDatosReFacRe_fac label").html("");
    $("#tabsReFacRe_fac").find(":input").each(function(){        
        $(this).val($(this).defaultValue);
    });
    $(tablaReFacRe_fac).clearGridData();
}
function crearTablaReFacRe_fac(){
    var data = [];
    var lastSel;
    var boo=false;
    var c = ['id','Recibo','Estado','Periodo','Monto Refact.','Volumen Refact.'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },{
        name:'recibo',
        index:'recibo', 
        width:150, 
        align:'center', 
        sortable:false
    },
    {
        name:'estado', 
        index:'estado',
        width:100,
        align:'center', 
        sortable:false
    },
    {
        name:'periodoFact',
        index:'periodoFact',
        width:70, 
        align:'center', 
        sortable:false
    },
    {
        name:'montoPendiente',
        index:'montoPendiente', 
        width:60,        
        align:'right', 
        sortable:false
    },{
        name:'volRefac',
        index:'volRefac', 
        width:60,        
        align:'right', 
        sortable:false
    }
    ];
    
    jQuery(tablaReFacRe_fac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '140px',
        width:670,
        rowNum:100000,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: "#pListReFacRe_fac",
        viewrecords: true,
        sortname: 'periodoFact',
        caption:"LISTADO DE RECIBOS",        
        groupingView : {
            groupField : ['numAuto']
        }
    });
    $.addBtnImprimir(tablaReFacRe_fac);
}
function buscarReclamoReFacRe_fac(){
    var url = "buscarDatosReclamoParaNegociacionConsulta.htm";
    var numReclamo = $("#txtNumReclamoReFacRe_fac").val();    
    ajaxGeneral(url, {
        numReclamo:numReclamo
    }, function(){
        adcoui("#btnBuscarReclamoReFacRe_fac",false);
        setMensaje("#mensajeReFacRe_fac", "BUSCANDO RECLAMO...", 1);
        $(".lblReFacRe_fac").text("");
        $(tablaReFacRe_fac).clearGridData();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data)            
            asignarDatosReFacRe_fac(dataJSON);
            var listaReciboFacturacion = dataJSON.listaReciboDeReclamo;            
            llenarTablaReFacRe_fac(listaReciboFacturacion);
            setMensaje("#mensajeReFacRe_fac", mensaje, 2);                                        
        }, function(mensaje){
            setMensaje("#mensajeReFacRe_fac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeReFacRe_fac", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeReFacRe_fac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarReclamoReFacRe_fac", true);
    });  
}
function llenarTablaReFacRe_fac(recibos){    
    for(var i in recibos){
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].recibo = recibos[i].codigoRecibo;
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion+"-"+(recibos[i].mesFacturacion<10?"0"+recibos[i].mesFacturacion:recibos[i].mesFacturacion);        
        recibos[i].montoPendiente = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].volRefac = recibos[i].volumenRefacturado;
    }        
    var cant = recibos.length-1;
    $(tablaReFacRe_fac).setDataJQrid(recibos);    
    $(tablaReFacRe_fac).setSelection(cant, true);
}
function asignarDatosReFacRe_fac(data){    
    $("#lblNumNegociacionReFacRe_fac").html(data.numNegociacion);
    $("#lblNumInscripcionReFacRe_fac").html(data.numInscripcion);
    $("#lblHoraNegociacionInicialReFacRe_fac").html(data.horaIniNegociacion);
    $("#lblNumReclamoReFacRe_fac").html(data.numReclamo);
    $("#lblFundamentoReclamoReFacRe_fac").html(data.fundamentoReclamo);
    $("#lblFechaReclamoReFacRe_fac").html(data.fechaReclamo);
    $("#lblFechaNegociacionReFacRe_fac").html(data.fechaNegociacion);
    $("#lblHoraReclamo_Mac").html(data.horaReclamo);
    $("#lblEstadoReclamoReFacRe_fac").html(data.descEstadoReclamo);
    $("#lblTipoProblemaReFacRe_fac").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);    
    if(data.idTipoDocumentoT==="1"){
        $("#lblReclamanteReFacRe_fac").html(data.idCliente+" - "+ data.nombres+" "+data.apPaterno+" "+data.apMaterno);
    }else if (data.idTipoDocumentoT==="2"){
        $("#lblReclamanteReFacRe_fac").html(data.idCliente+" - "+data.razonSocial);
    }
}