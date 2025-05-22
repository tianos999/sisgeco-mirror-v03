/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_Mac_seguimientoIncidencia(){
    $("#btnBusRecSI_Mac").button();
//    $("#btnRegresarMAS_Mac").button();  
    saltoSiguiente("#txtCodRecSI_Mac","#btnBusRecSI_Mac",'num');
    buscaEscogeDocumento({
        input:"#txtCodRecSI_Mac",
        btn:"#btnBusRecSI_Mac",
        tipo:TIPO_DOC_BED.INCIDENCIA
    });
    estilizaBoton("#btnBusRecSI_Mac", BTN.BUSCAR);
    $("#btnBusRecSI_Mac").click(function(){
        buscarRecSI_Mac($.trim($('#txtCodRecSI_Mac').val()))
        });           
}    
function after_ready_Mac_seguimientoIncidencia(){
    creartablaSI_Mac();
    $("#txtCodRecSI_Mac").focus();
}
function buscarRecSI_Mac(numIncidencia){
    var solonum=/^[0-9]/;
    if($.trim(numIncidencia)=='' || !numIncidencia.match(solonum) || $.trim(numIncidencia)=='-1'){
        $("#txtCodRecSI_Mac").focus();
        return;
    } 
    ajaxGeneral("listaRecorridoIncidencia.htm", {
        numIncidencia:numIncidencia
    },
    function(){
        $("#btnBusRecSI_Mac").blur();
        $("#tablaIncidencia_Mac").clearGridData();
        $("#txtFechaIncidenciaSI_Mac").val("");
        $("#txtNombreClienteSI_Mac").val("");
        $("#txtDireccionClienteSI_Mac").val("");
        $("#txtTipoIncidenciaSI_Mac").val("");
        $("#txtPlazoMaxAtencionSI_Mac").val("");
        $("#txtPrioridadIncidenciaSI_Mac").val("");
        $("#txtNumDiasTranscSI_Mac").val("");
        $("#txtSuministroSI_Mac").val("");
        $("#mensajeSI_Mac").html("");
        $("#btnBusRecSI_Mac").button('option','disabled',true);
        $("#mensajeSI_Mac").html("<span class='lbinfo'>Buscando Recorrido del incidencia...</span>");
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar,
            function(mensaje,datar){                
                var data = JSON.parse(datar);
                $("#txtFechaIncidenciaSI_Mac").val(data.fecha);
                $("#txtNombreClienteSI_Mac").val(data.idCliente +" - "+data.cliente);
                $("#txtDireccionClienteSI_Mac").val(data.direccion);
                $("#txtTipoIncidenciaSI_Mac").val(data.tipoIncidencia);
                $("#txtPlazoMaxAtencionSI_Mac").val(data.plazoMaxAtencion);
                $("#txtNumDiasTranscSI_Mac").val(data.numDiasTransc+" D\xcdA(S)");
                $("#txtPrioridadIncidenciaSI_Mac").val(data.desEstadoReclamo);
                $("#txtSuministroSI_Mac").val(data.numInscripcion>0?data.numInscripcion:"");
                $("#mensajeSI_Mac").html(mensaje); 
                
                $("#tablaIncidencia_Mac").setDataJQrid(data.lista);                
            },
            function(mensaje){
                $("#mensajeSI_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeSI_Mac").html(mensaje);
            });
       
    }, function(){}, function(){
        $("#btnBusRecSI_Mac").button('option','disabled',false);
        $("#txtCodRecSI_Mac").focus();
    });       
}
    
function creartablaSI_Mac(){
    $("#divTablaSI_Mac").html("<table id='tablaIncidencia_Mac'></table><div id='ptablaIncidencia_Mac'></div>");
       
    $("#tablaIncidencia_Mac").jqGrid({
        datatype: "local",
        caption:'Recorrido del incidencia',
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
        pager: "#ptablaIncidencia_Mac",
        gridComplete:function (){
            cambiarTitle($("#tablaIncidencia_Mac").jqGrid('getGridParam','data'), 'tablaIncidencia_Mac','idCorrSeguimientoReclamos', 'idUsuario', 'desUsuario');    
        }
    }).navGrid("#ptablaIncidencia_Mac",{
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
    $.addBtnImprimir("#tablaIncidencia_Mac");
}