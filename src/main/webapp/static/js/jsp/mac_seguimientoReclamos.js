/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_sis_seguimientoReclamos(){
    $("#btnBusRecSR_Sis").button();
//    $("#btnRegresarMAS_Sis").button();  
    saltoSiguiente("#txtCodRecSR_Sis","#btnBusRecSR_Sis",'num');
     buscaEscogeDocumento({
        input:"#txtCodRecSR_Sis",
        btn:"#btnBusRecSR_Sis",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    estilizaBoton("#btnBusRecSR_Sis", BTN.BUSCAR);
    $("#btnBusRecSR_Sis").click(function(){
        buscarRecSR_Sis($.trim($('#txtCodRecSR_Sis').val()));
        });
}    
function after_ready_sis_seguimientoReclamos(){
    creartablaSR_Sis();
    $("#txtCodRecSR_Sis").focus();
}
function buscarRecSR_Sis(numRec){
    var solonum=/^[0-9]/;
    if($.trim(numRec)=='' || !numRec.match(solonum) || $.trim(numRec)=='-1'){
        $("#txtCodRecSR_Sis").focus();
        return;
    } 
    
    ajaxGeneral("listaRecorridoReclamo.htm", {
        numRec:numRec
    },
    function(){
        $("#btnBusRecSR_Sis").blur();
        $("#tabla_rec_reclamo_Sis").clearGridData();
        $("#txtFechaReclamoSR_Sis").val("");
        $("#txtNombreClienteSR_Sis").val("");
        $("#txtDireccionClienteSR_Sis").val("");
        $("#txtNumDiasTrasncSR_Sis").val("");
        $("#txtEstadoReclamoSR_Sis").val("");
        $("#txtSuministroSR_Sis").val("");
        $("#mensajeSR_Sis").html("");
        $("#btnBusRecSR_Sis").button('option','disabled',true);
        $("#mensajeSR_Sis").html("<span class='lbinfo'>Buscando Recorrido del Reclamo...</span>");
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar,
            function(mensaje,datar){                
                var data = JSON.parse(datar);
                $("#txtFechaReclamoSR_Sis").val(data.fecha);
                $("#txtNombreClienteSR_Sis").val(data.idCliente +" - "+data.cliente);
                $("#txtDireccionClienteSR_Sis").val(data.direccion);
                $("#txtNumDiasTrasncSR_Sis").val(data.numDiasTransc+' D\xcdA(S)');
                $("#txtEstadoReclamoSR_Sis").val(data.desEstadoReclamo);
                console.log("data.numInscripcion : " + data.numInscripcion);
                $("#txtSuministroSR_Sis").val(data.numInscripcion);
                $("#mensajeSR_Sis").html(mensaje);                
                $("#tabla_rec_reclamo_Sis").jqGrid('setGridParam',{
                    data:data.lista
                    });
                $("#tabla_rec_reclamo_Sis").trigger('reloadGrid'); 
            },
            function(mensaje){
                $("#mensajeSR_Sis").html(mensaje);
            },
            function(mensaje){
                $("#mensajeSR_Sis").html(mensaje);
            });
       
    }, function(){}, function(){
        $("#btnBusRecSR_Sis").button('option','disabled',false);
        $("#txtCodRecSR_Sis").focus();
    });       
}
    
function creartablaSR_Sis(){
    $("#divTablaSR_Sis").html("<table id='tabla_rec_reclamo_Sis'></table><div id='tabla_rec_reclamo2_Sis'></div>");
       
    $("#tabla_rec_reclamo_Sis").jqGrid({
        datatype: "local",
        caption:'Recorrido del reclamo',
        height: 'auto',
        width:730,
        rowNum: 10,
        rowList: [10,20,30],
        viewrecords: true,
        view:true,
        colNames:['idCorrSeguimientoReclamos','Fecha Seg.','Area Anterior','Tarea Actual','Fecha Ate.','Area Actual','Tarea Siguiente','Usuario'],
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
        pager: "#tabla_rec_reclamo2_Sis",
        gridComplete:function (){
            cambiarTitle($("#tabla_rec_reclamo_Sis").jqGrid('getGridParam','data'), 'tabla_rec_reclamo_Sis','idCorrSeguimientoReclamos', 'idUsuario', 'desUsuario');    
        }
    }).navGrid("#tabla_rec_reclamo2_Sis",{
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
    $.addBtnImprimir("#tabla_rec_reclamo_Sis");
}