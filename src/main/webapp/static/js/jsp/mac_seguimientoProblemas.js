/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_Mac_seguimientoProblema(){
    $("#btnBusRecSPR_Mac").button();
//    $("#btnRegresarMAS_Mac").button();  
    saltoSiguiente("#txtCodRecSPR_Mac","#btnBusRecSPR_Mac",'num');
    buscaEscogeDocumento({
        input:"#txtCodRecSPR_Mac",
        btn:"#btnBusRecSPR_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });
    estilizaBoton("#btnBusRecSPR_Mac", BTN.BUSCAR);
    $("#btnBusRecSPR_Mac").click(function(){
        buscarRecSPR_Mac($.trim($('#txtCodRecSPR_Mac').val()))
        });           
}    
function after_ready_Mac_seguimientoProblema(){
    creartablaSPR_Mac();
    $("#txtCodRecSPR_Mac").focus();
}
function buscarRecSPR_Mac(numProblema){
    var solonum=/^[0-9]/;
    if($.trim(numProblema)=='' || !numProblema.match(solonum) || $.trim(numProblema)=='-1'){
        $("#txtCodRecSPR_Mac").focus();
        return;
    } 
    
    ajaxGeneral("listaRecorridoProblema.htm", {
        numProblema:numProblema
    },
    function(){
        $("#btnBusRecSPR_Mac").blur();
        $("#tablaProblema_Mac").clearGridData();
        $("#txtFechaProblemaSPR_Mac").val("");
        $("#txtNombreClienteSPR_Mac").val("");
        $("#txtDireccionClienteSPR_Mac").val("");
        $("#txtTipoProblemaSPR_Mac").val("");
        $("#txtPlazoMaxAtencionSPR_Mac").val("");
        $("#txtPrioridadProblemaSPR_Mac").val("");
        $("#txtNumDiasTranscSPR_Mac").val("");
        $("#txtSuministroSPR_Mac").val("");
        $("#mensajeSPR_Mac").html("");
        $("#btnBusRecSPR_Mac").button('option','disabled',true);
        $("#mensajeSPR_Mac").html("<span class='lbinfo'>Buscando Recorrido del problema...</span>");
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar,
            function(mensaje,datar){                
                var data = JSON.parse(datar);
                $("#txtFechaProblemaSPR_Mac").val(data.fecha);
                $("#txtNombreClienteSPR_Mac").val(data.idCliente +" - "+data.cliente);
                $("#txtDireccionClienteSPR_Mac").val(data.direccion);
                $("#txtTipoProblemaSPR_Mac").val(data.tipoProblema);
                $("#txtPlazoMaxAtencionSPR_Mac").val(data.plazoMaxAtencion);
                $("#txtNumDiasTranscSPR_Mac").val(data.numDiasTransc+" D\xcdA(S)");
                $("#txtPrioridadProblemaSPR_Mac").val(data.desEstadoReclamo);
                $("#txtSuministroSPR_Mac").val(data.numInscripcion>0?data.numInscripcion:"");
                $("#mensajeSPR_Mac").html(mensaje); 
                
                $("#tablaProblema_Mac").setDataJQrid(data.lista);                
            },
            function(mensaje){
                $("#mensajeSPR_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeSPR_Mac").html(mensaje);
            });
       
    }, function(){}, function(){
        $("#btnBusRecSPR_Mac").button('option','disabled',false);
        $("#txtCodRecSPR_Mac").focus();
    });       
}
    
function creartablaSPR_Mac(){
    $("#divTablaSPR_Mac").html("<table id='tablaProblema_Mac'></table><div id='ptablaProblema_Mac'></div>");
       
    $("#tablaProblema_Mac").jqGrid({
        datatype: "local",
        caption:'Recorrido del problema',
        height: 'auto',
        width:730,
        rowNum: 10,
        rowList: [10,20,30],
        viewrecords: true,
        view:true,
        colNames:['idCorrSeguimientoReclamos','Fecha Seguimiento','Area Anterior','Tarea Actual','Fecha Atencion','Area Actual','Tarea Siguiente','Usuario'],
        colModel:[                            
        {
                name: 'idCorrSeguimientoReclamos',
                index: 'idCorrSeguimientoReclamos',
                key: true,
                hidden: true
        },
        {
            name:'fechaSeguimiento',
            index:'fechaSeguimiento',
            width:60,
            align:'center'
        },
        {
            name:'idAreaActualTDesc',
            index:'idAreaActualTDesc',
            width:80,
            align:'center'
        },
        {
            name:'tareaAreaActual',
            index:'tareaAreaActual',
            width:200,
            align:'left'
        },
        {
            name:'fechaTareaRealizada',
            index:'fechaTareaRealizada',
            width:60,
            align:'center'
        },
        {
            name:'idAreaSiguienteTDesc',
            index:'idAreaSiguienteTDesc',
            width:80,
            align:'center'
        },
        {
            name:'tareaAreaSiguiente',
            index:'tareaAreaSiguiente',
            width:200,
            align:'left'
        },
        {
            name: 'idUsuario',
            index: 'idUsuario',
            width: 50,
            align: 'left'
        }],
        pager: "#ptablaProblema_Mac",
        gridComplete:function (){
            cambiarTitle($("#tablaProblema_Mac").jqGrid('getGridParam','data'), 'tablaProblema_Mac','idCorrSeguimientoReclamos', 'idUsuario', 'desUsuario');    
        }
    }).navGrid("#ptablaProblema_Mac",{
        view:true,
        edit:false,
        add:false,
        search:false,
        del:false,
        refresh:false
    },{},{},{},{},{
        jqModal:false,
        width:600,
        overlay:false
    });
    $.addBtnImprimir("#tablaProblema_Mac");
}