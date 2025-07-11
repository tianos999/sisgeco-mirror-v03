var tablaReFacRRQ_Mac = "#listDetalleRRQ_Mac"; 
var tablaNotasRRQ_Mac = "#listNotasRRQ_Mac";
var editarTablaReFacRQ_Mac = true;

function inicializaRQ_Mac(){
    crearComponentesRQ();
    editarTablaReFacRQ_Mac = true;
}

function crearComponentesRQ(){
    crearTablaRQ_Mac();
    crearTablaNotaRRQ_Mac();
}
function crearTablaRQ_Mac(){
    var data = [];
    var lastSel;
    var boo=false;
    var c = ['id','TipoDocumento','Recibo','Periodo','Estado','Est. Original.','Fecha Canc.','Fecha Venc.','Vol.Fact.','Mon.Fac.','&iquest;Refacturar?','Modo', 'Vol. Nue','Importes','Mon.Nue.','Mon.Nota'];
    //var c = ['id','Recibo','Periodo','Est. Original.','Fecha Canc.','Fecha Venc.','Vol.Fact.','Mont.Fact.','&iquest;Refacturar?','Modo','Vol.Nuev.','Importes','Mont.Nuev.','Mont.Nota'];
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
        name:'tipoDocumentoPago',
        index:'tipoDocumentoPago', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true
    }
    ,{
        name:'codigoRecibo',
        index:'codigoRecibo', 
        width:100, 
        align:'center', 
        sortable:false
    },
    {
        name:'periodoFact',
        index:'periodoFact',
        width:50, 
        align:'center', 
        sortable:false
    },
    {
        name:'descEstadoReciboT', 
        index:'descEstadoReciboT',
        width:70,
        align:'center', 
        sortable:false
    },    
    {
        name:'estadoOriginal', 
        index:'estadoOriginal',
        width:70,
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'fechaCancelacion',
        index:'fechaCancelacion', 
        width:70, 
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'fechaVencimiento', 
        index:'fechaVencimiento', 
        width:70, 
        align:'center' , 
        sortable:false, 
        hidden: true
    },
    {
        name:'volumenFacturado',
        index:'volumenFacturado', 
        width:40,        
        align:'right', 
        sortable:false
    },
    {
        name:'montoTotal',
        index:'montoTotal', 
        width:60,        
        align:'right', 
        sortable:false
    },{
        name:'sel',
        index:'sel', 
        width:65,
        align:'center', 
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[{
                type:'click',
                fn:function(e,d) {
                            asignarModoRefacturaRQ_Mac(lastSel);
                            $(tablaReFacRRQ_Mac).jqGrid("addRowData", 0, {
                                'id': '0',
                                'tipoDocumentoPago': '',
                                'codigoRecibo': '',
                                'periodoFact': '',
                                'descEstadoReciboT': '',
                                'estadoOriginal': '',
                                'fechaCancelacion': '',
                                'fechaVencimiento': '',
                                'volumenFacturado': '',
                                'montoTotal': '',
                                'sel': 'NO',
                                'selModo': '',
                                'nuevoVolumen': '0',
                                'importes': '',
                                'nuevoMonto': '0',
                                'montoNota': '0'
                            });
                            $("#0").css("display", "none");
                            jQuery(tablaReFacRRQ_Mac).jqGrid('setSelection', '0');
                            $(tablaReFacRRQ_Mac).jqGrid('delRowData', '0');
                            actualizarMontoRQ_Mac();
                        }
            }]
        }
    },
    {
        name:'selModo',
        index:'selModo',
        width:75, 
        align:"center",
        sortable:false
    },
    {
        name:'nuevoVolumen',
        index:'nuevoVolumen', 
        width:50,
        align:"center",            
        sortable:false
    },{
        name:'importes',
        index:'importes', 
        width:60,
        align:"right", 
        sortable: false,
        editable: false
    },{
        name:'nuevoMonto',
        index:'nuevoMonto', 
        width:60,
        align:"right",            
        sortable:false
    },
    {
        name:'montoNota',
        index:'montoNota',
        width:50,
        hidden:true
    }
    ];
    
    jQuery(tablaReFacRRQ_Mac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '140px',
        width:680,
        rowNum:100000,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: "#pListReFacSa_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        caption:"LISTADO DE RECIBOS",
        onSelectRow: function(id){
            if ((id && id !== lastSel) || !boo) {
                jQuery(tablaReFacRRQ_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaReFacRRQ_Mac).editRow(id, true);
            }  
            lastSel=id;
        },        
        groupingView : {
            groupField : ['numAuto']
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null  
    });
    $(tablaReFacRRQ_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        "padding":"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaReFacRRQ_Mac).setSelection(9, false);
    $(tablaReFacRRQ_Mac).resetSelection(9);
    $.addBtnImprimir(tablaReFacRRQ_Mac);
}


function crearTablaNotaRRQ_Mac(){
    var lastSel;
    var boo=false;
    var tabla = "#listNotasRRQ_Mac";
    jQuery(tabla).jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 500,
        rowList: [500],
        colNames:['N\u00B0 Servicio','Serv','Descripcion', 'Monto Original', 'Nuevo Monto','IMPONIBLE','idCorrRecFac'],
        colModel:[
        {
            name:'order',
            index:'order', 
            width:1,            
            align:"center", 
            sorttype:"int",
            sortable:false
        },
        {
            name:'numServicio',
            index:'numServicio', 
            width:1,
            key:true,
            hidden:true,
            align:"center", 
            sortable:false
        },
        {
            name:'descripcionServicio',
            index:'descripcionServicio', 
            width:3,
            align:"left", 
            sortable:false
        },
        {
            name:'monto',
            index:'monto', 
            width:1,
            align:"right", 
            sortable:false,
            formatter:'number'
        },
        {
            name:'nuevoMonto',
            index:'nuevoMonto', 
            width:1,
            align:"right",            
            sortable:false,
            editable:true,
            editrules:{
                number: true,                
                required:true,
                integer:false,
                minValue:0
            },
            editoptions:{
                dataEvents:[
                {
                    type: 'keydown',                     
                    fn: function(e) {                        
                        var p = permiteOnkeyDown(e, "num");
                        if(p && (e.keyCode ? e.keyCode : e.which) === 13){
                            jQuery(tabla).saveRow(lastSel,true,'clientArray'); 
                                console.log('va a actualizar montos');
                                 actualizarMontosQRS_Mac();
                        }
                        return p;
                    }
                },{
                    type:'blur',
                    fn:function(e) {
                        jQuery(tabla).saveRow(lastSel,true,'clientArray');
                                console.log('segundo evento');
                                actualizarMontosQRS_Mac();                        
                    }
                }
                ]
            },
            formatter:'number'
        },{
            name:'imponible',
            index:'imponible', 
            sortable:false, 
            width:1,
            align:"right",
            hidden:true
        },{
            name:'idCorrRecFac',
            index:'idCorrRecFac',             
            hidden:true            
        }
        ],        
        viewrecords: true,        
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        onSelectRow: function(id){   
            if(editarTablaReFacRQ_Mac!==true){
                return;
            }
//            var servicios = $(tabla).getGridParam("data");
//            for(var i in servicios){                  
//                if(id==servicios[i].numServicio&&servicios[i].imponible===false){
//                    return;
//                }                
//            }      
            if(!esConceptoParaRefacturar(id)){
                return;
            }
            if((id && id!==lastSel)||!boo){                    
                jQuery(tabla).saveRow(lastSel,true,'clientArray');   
                jQuery(tabla).editRow(id,true);
                boo=false;
            }  
            lastSel=id
        },
        afterInsertRow:function (rowid,rowdata,rowelem){
//            if(rowdata.imponible !== true){
            if(!esConceptoParaRefacturar(rowid)){
                var color ='rgb(255,255,120)';
                if(rowdata.numServicio==P_TOT||rowdata.numServicio==P_DIF){
                    color = 'rgb(147,198,131)';
                }
                $("#"+rowid).find('td').each(function(i){
                    $(this).parent().css('background', color);                                                            
                });                
            }
            if(rowdata.numServicio == P_DIF){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){
                        case 2:
                            $(this).attr('colspan','2');
                            break;
                        case 3:
                            $(this).css('display','none');
                            break;
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }                          
                });                 
            }
            if(rowdata.numServicio == P_TOT){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){                        
                        case 3:                            
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }
                });                 
            }
        },        
        caption: "DETALLE DEL RECIBO" 
    });
    $.addBtnImprimir(tabla);
}
 

function asignarModoRefacturaRQ_Mac(idCorrRecFac) {
    var data = $(tablaReFacRRQ_Mac).getGridParam("data");  // tablaNotasRRQ_Mac  tablaReFacSa_Mac
    var i = 0;
    for (i in data) {
        if (data[i].id == idCorrRecFac) {
            var sel = data[i].sel;
            if (sel == 'SI') {
                adco("#cmbSelModoRQ_Mac" + idCorrRecFac, false);
                adco("#btnImportesRQ_Mac" + idCorrRecFac, false);
                $("#txtNVRQ_Mac" + idCorrRecFac).attr('value', '');
                eliminarRecibosNotaRQ_Mac(idCorrRecFac);
                radco("#txtNVRQ_Mac" + idCorrRecFac, false);
                adco("#txtNVRQ_Mac" + idCorrRecFac, false);
            } else {
                adco("#cmbSelModoRQ_Mac" + idCorrRecFac, true);
            }
            break;
        }
    }
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'selModo', $("#cmbSelModoRQ_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'importes', $("#btnImportesRQ_Mac" + idCorrRecFac).prop("outerHTML"));
    $(tablaReFacRRQ_Mac).setCell(idCorrRecFac, 'nuevoVolumen', $("#txtNVRQ_Mac" + idCorrRecFac).prop("outerHTML"));
}

function actualizarMontoRQ_Mac() {
    var montoTotal = 0.00;
    var listaRecibos = $(tablaReFacRRQ_Mac).getGridParam('data');
    var cantSel = 0;

    for (var i in listaRecibos) {
        if (listaRecibos[i].sel === "SI") {
            montoTotal = parseFloat(montoTotal) ;//+ parseFloat(listaRecibos[i].montoPendiente);
            cantSel++;
        }
    }
    $("#txtCantRecibosRQ_Mac").html(cantSel);
}
