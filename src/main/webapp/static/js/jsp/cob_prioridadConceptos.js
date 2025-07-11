function after_ready_cob_prioridad_conceptos(){
    $("#btnGuardarPC_COB").button();
   
    estilizaBoton("#btnGuardarPC_COB", BTN.GUARDAR);  
    jQuery("#list48PC_COB").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 'auto',
        rowList: [10,15],
        rowNum:10,
        colNames:['Id','Descripcion', 'Prioridad'],
        colModel:[
        {
            name:'idConcepto',
            index:'idConcepto', 
            width:25, 
            sorttype:"int", 
            align: 'center'
        },

        {
            name:'descripcionConcepto',
            index:'descripcionConcepto', 
            width:250,
            align:'left',
            classes:'textUpper'
        },
        {
            name:'prioridad',
            index:'prioridad', 
            width:50,
            align:'center',
            sorttype: 'int'
        }

        ],
        pager: "#plist48PC_COB",
        viewrecords: true,       
        groupingView : {
            groupField : ['idConcepto']
        },
        onSelectRow:function(id){
            var rowSelected = $(this).getRowData(id);    
            $("#txtIdConceptoPC_COB").val(rowSelected.idConcepto);
            $("#txtDescConceptoPC_COB").val(rowSelected.descripcionConcepto);
            //$("#txtPrioridadPC_COB").val(rowSelected.prioridad);
            $("#txtPrioridadPC_COB").focus(); 
            $("#btnGuardarPC_COB").button("option","disabled", false);  
        },
        caption: "CONCEPTOS ORDENADOS POR PRIORIDAD"
    });
    
 
    $(".divReporteCob").each(function(){
        $(this).hide()
    });
    $("#btnGuardarPC_COB").button("option","disabled", true);  
 
    buscaConceptosPrioridadesPC_COB();
    asignaEventosPC_COB();
}
function buscaConceptosPrioridadesPC_COB(){
    ajaxGeneral("buscarPrioridadConceptos.htm", {}, 
        function(){
            //        $(".rstAdminUU_Cat").each(function(){$(this).val("");});
            setMensaje("#mensajePC_COB","BUSCANDO...",1);
               
        }, 
        function(datare){
            ejecutarSuccessDefault(datare, 
                function(msg,dat){                    
                    var datar=JSON.parse(dat);
                    setMensaje("#mensajePC_COB", msg, 2);    
                    $("#list48PC_COB").clearGridData();
                    $("#list48PC_COB").jqGrid('setGridParam',{
                        data: datar
                    });             
                    $("#list48PC_COB").trigger('reloadGrid'); 
                },                    
                function(msg){
                    $("#mensajePC_COB").html(msg);            
                }, function(msg){
                    $("#mensajePC_COB").html(msg);            
                });
        }, 
        function(){}, 
        function(){
            $("#txtIdConceptoPC_COB").val("");
            $("#txtDescConceptoPC_COB").val("");   
        }
        ); 
}
function asignaEventosPC_COB(){
    $("#btnGuardarPC_COB").click(function(){
        var prioridad = trim($("#txtPrioridadPC_COB").val());
        if(prioridad.length > 0){
            $("#dialog-ConfirmaGuardarPC_COB").dialog("open");
        }else{
            setMensaje("#mensajePC_COB", "CAMPO FALTANTE: PRIORIDAD", 3);  
        }
    });
    saltoSiguiente("#txtPrioridadPC_COB", "#btnGuardarPC_COB");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarPC_COB", null,
        guardaPrioridadPC_COB,null,"&#191; ESTA SEGURO QUE DESEA ESTABLECER LA PRIORIDAD AL CONCEPTO?");
    
}
function guardaPrioridadPC_COB(){
    var data = new Object();
    data.idConcepto = $("#txtIdConceptoPC_COB").val();
    data.prioridad = $("#txtPrioridadPC_COB").val();
    ajaxGeneral("guardarConceptoPrioridad.htm", data,function(){
        $("#mensajePC_COB").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardarPC_COB").button('option','disabled',true);  
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajePC_COB").html(msg);
            reiniciarTablaPC_COB();
        }, function(msg){
            $("#mensajePC_COB").html(msg); 
            $("#txtPrioridadPC_COB").focus(); 
            $("#btnGuardarPC_COB").button('option','disabled',true);
            $("#txtPrioridadPC_COB").attr('disabled',true);
            $("#btnGuardarPC_COB").button("option","disabled",false);
            
        }, function(msg){
            $("#mensajePC_COB").html(msg);                
            $("#btnGuardarPC_COB").button("option","disabled",false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajePC_COB").html(errorThrown);            
        $("#btnGuardarPC_COB").button('option','disabled',false);
    }, function(){ 
        $("#txtPrioridadPC_COB").val('');
        $("#btnGuardarPC_COB").button('option','disabled',true);

    });
}
function reiniciarTablaPC_COB(){ 
    buscaConceptosPrioridadesPC_COB();    
    
}
