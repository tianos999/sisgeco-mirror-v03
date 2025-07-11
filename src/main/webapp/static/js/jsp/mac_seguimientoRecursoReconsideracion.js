/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_Mac_seguimientoRecursoReconsideracion(){
    $("#btnBusRecSRR_Mac").button();
//    $("#btnRegresarMAS_Mac").button();  
    saltoSiguiente("#txtCodRecSRR_Mac","#btnBusRecSRR_Mac",'num');
    buscaEscogeDocumento({
        input:"#txtCodRecSRR_Mac",
        btn:"#btnBusRecSRR_Mac",
        tipo:TIPO_DOC_BED.RECONSIDERACION
    });
    estilizaBoton("#btnBusRecSRR_Mac", BTN.BUSCAR);
    $("#btnBusRecSRR_Mac").click(function(){
        buscarRecSRR_Mac($.trim($('#txtCodRecSRR_Mac').val()));
        });
        
    buscaEscogeDocumento({
        input:"#txtCodRecSRR_Mac",
        btn:"#btnBusRecSRR_Mac",
        tipo:TIPO_DOC_BED.RECONSIDERACION
    });
   
     
}    
function after_ready_Mac_seguimientoRecursoReconsideracion(){
    creartablaSRR_Mac();
    $("#txtCodRecSRR_Mac").focus();
}
function buscarRecSRR_Mac(numRec){
    var solonum=/^[0-9]/;
    if($.trim(numRec)=='' || !numRec.match(solonum) || $.trim(numRec)=='-1'){
        $("#txtCodRecSRR_Mac").focus();
        return;
    } 
    
    ajaxGeneral("listaRecorridoRecursoReconsideracion.htm", {
        numRec:numRec
    },
    function(){
        $("#btnBusRecSRR_Mac").blur();
        $("#tablaReconsideracion_Mac").clearGridData();
        $("#txtFechaReconsideracionSRR_Mac").val("");
        $("#txtNombreClienteSRR_Mac").val("");
        $("#txtDireccionClienteSRR_Mac").val("");
        $("#txtNumDiasTranscSRR_Mac").val("");
        $("#txtEstadoReconsideracionSRR_Mac").val("");
        $("#txtSuministroSRR_Mac").val("");
        $("#mensajeSRR_Mac").html("");
        $("#btnBusRecSRR_Mac").button('option','disabled',true);
        $("#mensajeSRR_Mac").html("<span class='lbinfo'>Buscando Recorrido de la Reconsideraci\xD3n...</span>");
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar,
            function(mensaje,datar){                
                var data = JSON.parse(datar);
                $("#txtFechaReconsideracionSRR_Mac").val(data.fecha);
                $("#txtNombreClienteSRR_Mac").val(data.idCliente +" - "+data.cliente);
                $("#txtDireccionClienteSRR_Mac").val(data.direccion);
                $("#txtNumDiasTranscSRR_Mac").val(data.numDiasTransc+' D\xcdA(S)');
                $("#txtEstadoReconsideracionSRR_Mac").val(data.desEstadoReclamo);
                $("#txtSuministroSRR_Mac").val(data.numInscripcion);
                $("#mensajeSRR_Mac").html(mensaje);                 
                $("#tablaReconsideracion_Mac").setDataJQrid(data.lista); 
            },
            function(mensaje){
                $("#mensajeSRR_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeSRR_Mac").html(mensaje);
            });
       
    }, function(){}, function(){
        $("#btnBusRecSRR_Mac").button('option','disabled',false);
        $("#txtCodRecSRR_Mac").focus();
    });       
}
    
function creartablaSRR_Mac(){
    $("#divTablaSRR_Mac").html("<table id='tablaReconsideracion_Mac'></table><div id='ptablaReconsideracion_Mac'></div>");
       
    $("#tablaReconsideracion_Mac").jqGrid({
        datatype: "local",
        caption:'Recorrido de la reconsideraci&oacute;n',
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
        pager: "#ptablaReconsideracion_Mac",
        gridComplete:function (){
           cambiarTitle($("#tablaReconsideracion_Mac").jqGrid('getGridParam','data'),'tablaReconsideracion_Mac', 'idCorrSeguimientoReclamos','idUsuario', 'desUsuario');    
        }
    }).navGrid("#ptablaReconsideracion_Mac",{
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
    $.addBtnImprimir("#tablaReconsideracion_Mac");
}