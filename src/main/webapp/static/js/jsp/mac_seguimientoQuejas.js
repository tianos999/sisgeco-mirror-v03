/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_seguimientoQuejas(){
    $("#btnBusRecSQ_Mac").button();
//    $("#btnRegresarMAS_Sis").button();  
    saltoSiguiente("#txtCodRecSQ_Mac","#btnBusRecSQ_Mac",'num');
     buscaEscogeDocumento({
        input:"#txtCodRecSQ_Mac",
        btn:"#btnBusRecSQ_Mac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    estilizaBoton("#btnBusRecSQ_Mac", BTN.BUSCAR);
    $("#btnBusRecSQ_Mac").click(function(){
        buscarQuejaSQ_Mac($.trim($('#txtCodRecSQ_Mac').val()));
        });
}    
function after_ready_seguimientoQuejas(){
    creartablaSQ_Mac();
    $("#txtCodRecSQ_Mac").focus();
}
function buscarQuejaSQ_Mac(numQueja){
    var solonum=/^[0-9]/;
    if($.trim(numQueja)=='' || !numQueja.match(solonum) || $.trim(numQueja)=='-1'){
        $("#txtCodRecSQ_Mac").focus();
        return;
    } 
    
    ajaxGeneral("listaRecorridoQueja.htm", {
        numQueja:numQueja
    },
    function(){
        $("#btnBusRecSQ_Mac").blur();
        $("#tabla_rec_queja_Sis").clearGridData();
        $("#txtFechaQuejaSQ_Mac").val("");
        $("#txtNombreClienteSQ_Mac").val("");
        $("#txtDireccionClienteSQ_Mac").val("");
        $("#txtNumDiasTrasncSQ_Mac").val("");
        $("#txtEstadoQuejaSQ_Mac").val("");
        $("#txtSuministroSQ_Mac").val("");
        $("#mensajeSQ_Mac").html("");
        $("#btnBusRecSQ_Mac").button('option','disabled',true);
        $("#mensajeSQ_Mac").html("<span class='lbinfo'>Buscando Recorrido del Queja...</span>");
    }, 
    function(datar){            
        ejecutarSuccessDefault(datar,
            function(mensaje,datar){                
                var data = JSON.parse(datar);
                $("#txtFechaQuejaSQ_Mac").val(data.fecha);
                $("#txtNombreClienteSQ_Mac").val(data.idCliente +" - "+data.cliente);
                $("#txtDireccionClienteSQ_Mac").val(data.direccion);
                $("#txtNumDiasTrasncSQ_Mac").val(data.numDiasTransc+' D\xcdA(S)');
                $("#txtEstadoQuejaSQ_Mac").val(data.desEstadoQueja);
                console.log("data.numInscripcion : " + data.numInscripcion);
                $("#txtSuministroSQ_Mac").val(data.numInscripcion);
                $("#mensajeSQ_Mac").html(mensaje);                
                $("#tabla_rec_queja_Sis").jqGrid('setGridParam',{
                    data:data.lista
                    });
                $("#tabla_rec_queja_Sis").trigger('reloadGrid'); 
            },
            function(mensaje){
                $("#mensajeSQ_Mac").html(mensaje);
            },
            function(mensaje){
                $("#mensajeSQ_Mac").html(mensaje);
            });
       
    }, function(){}, function(){
        $("#btnBusRecSQ_Mac").button('option','disabled',false);
        $("#txtCodRecSQ_Mac").focus();
    });       
}
    
function creartablaSQ_Mac(){
    $("#divTablaSQ_Mac").html("<table id='tabla_rec_queja_Sis'></table><div id='tabla_rec_queja2_Sis'></div>");
       
    $("#tabla_rec_queja_Sis").jqGrid({
        datatype: "local",
        caption:'Recorrido del queja',
        height: 'auto',
        width:730,
        rowNum: 10,
        rowList: [10,20,30],
        viewrecords: true,
        view:true,
        colNames:['idCorrSeguimientoQuejas','Fecha Seg.','Area Anterior','Tarea Actual','Fecha Ate.','Area Actual','Tarea Siguiente','Usuario'],
        colModel:[                            
        {
                name: 'idCorrSeguimientoQuejas',
                index: 'idCorrSeguimientoQuejas',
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
        pager: "#tabla_rec_queja2_Sis",
        gridComplete:function (){
            cambiarTitle($("#tabla_rec_queja_Sis").jqGrid('getGridParam','data'), 'tabla_rec_queja_Sis','idCorrSeguimientoQuejas', 'idUsuario', 'desUsuario');    
        }
    }).navGrid("#tabla_rec_queja2_Sis",{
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
    $.addBtnImprimir("#tabla_rec_queja_Sis");
}