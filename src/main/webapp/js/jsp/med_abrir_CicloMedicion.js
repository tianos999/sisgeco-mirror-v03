function inicializar_med_abrir_CicloMedicion(){
    $("#btn_Buscar_ACM_Med").click(function(){
        if($("#btn_Buscar_ACM_Med").val()=="BUSCAR CICLOS"){
            var compCicloMed_MTSD = [
                {id:"#txt_id_Provincia_ACM_Med" , descripcion : "ID_PROVINCIA"},
                {id:"#txt_id_Distrito_ACM_Med" , descripcion : "ID_DISTRITO"}
            ];
            var mensaje = evaluarCamposVacios(compCicloMed_MTSD);

            if($.trim(mensaje).length!=0)
                $("#mensaje_ACM_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
            else
            {   buscarRutasAvanzeMedicion_MCL();
            }
            
        }
        else {
            bloquearParametros_ACM_Med(false);
            llenarTablaCiclo_Medicion_ACM_Med({});
        }
    });
}
function buscarCiclosMedicion(){
    ajaxGeneral("",{idProvincia:$("#txt_id_Provincia_ACM_Med").val(),idDistrito:$("#txt_id_Distrito_ACM_Med").val()}, function(){},
    function(datar){

    }, function(){}, function(){},false);
}
function bloquearParametros_ACM_Med(boo){
    $("#txt_id_Provincia_ACM_Med").attr("disabled",boo);
    $("#txt_id_Distrito_ACM_Med").attr("disabled",boo);
    $("#txt_desc_Provincia_ACM_Med").attr("disabled",boo);
    $("#txt_desc_Distrito_ACM_Med").attr("disabled",boo);

    if(boo==false){
        $("#txt_id_Provincia_ACM_Med").val('');$("#txt_desc_Provincia_ACM_Med").val('');
        $("#txt_id_Distrito_ACM_Med").val('');$("#txt_desc_Distrito_ACM_Med").val('');
    }

}
function llenarTablaCiclo_Medicion_ACM_Med(datar){
    $("#id_tabla_cicloMedicion_ACM_Med").jqGrid('setGridParam',{data: datar});
    $("#pid_tabla_cicloMedicion_ACM_Med").trigger('reloadGrid');
}
function after_ready_med_abrir_CicloMedicion(listaProvincias_ACM,usuarioDistrito){
    $("#btn_chekear_todos_ACM_Med").button();
    $("#btn_GenerarCritica_PDF_ACM_Med").button();
    $("#btn_GenerarCritica_XLS_ACM_Med").button();
    $("#btn_GenerarCritica_ACM_Med").button();
    $("#txt_id_Provincia_ACM_Med").focus();
    cargaDataAutoComp(listaProvincias_ACM, "#txt_id_Provincia_ACM_Med", "#txt_desc_Provincia_ACM_Med", "#txt_id_Distrito_ACM_Med", 
    function(idProvincia){
        obtenerDistritos(idProvincia,usuarioDistrito,"#txt_id_Distrito_ACM_Med", "#txt_desc_Distrito_ACM_Med", "#btn_buscar_ACM_Med");
    });
    crearDialogMensajeConfirmacion("#dialog-AbrirCicloMedicion_ACM_Med",null,function(){ criticar_Lecturas_MCL()}, null, "SE GENERARA LAS CRITICAS PARA LAS RUTAS SELECCIONADAS.");
    var lastSel;
    $("#div_tabla_rutas_ACM_Med").html("<table width='100%' id='id_tabla_cicloMedicion_ACM_Med' ></table><div style='width:100%;' id='pid_tabla_cicloMedicion_ACM_Med' align='center'></div>");
    jQuery("#id_tabla_rutas_ACM_Med").jqGrid({
        data: {},
        datatype: "local",
        height: 'auto',
        width:640,
        url:'clientArray',
        rowNum: 10,
        rowList: [10,15,20],
        colNames:['DISTRITO','CICLO MED.','ESTADO','ACCI&Oacute;N'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
            {name:'id_distrito',index:'id_distrito',sorttype:"int", width:1,align:'center'},
            {name:'id_ciclo',index:'id_ciclo',sorttype:"int", width:1,align:'center'},
            {name:'estado',index:'estado', width:1,align:'center'},
            {name:'accion',index:'accion', width:1,align:'center'}
        ],
        pager: "#pid_tabla_rutas_ACM_Med",
        viewrecords: true,
        sortname: 'id_ciclo',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#id_tabla_rutas_ACM_Med").saveRow(lastSel,true,'clientArray');   
                jQuery("#id_tabla_rutas_ACM_Med").editRow(id,true);
            }  
            lastSel=id
        },modal: false,
        groupingView : {
            groupField : ['num_ruta_lectura']
        },
        caption: "CICLOS DE MEDICI&Oacute;N"
    }).navGrid('#pid_tabla_cicloMedicion_ACM_Med', {search:true, edit: false, add:false, del:false, searchtext:"Buscar"});
    $.addBtnImprimir("#id_tabla_rutas_ACM_Med");
}