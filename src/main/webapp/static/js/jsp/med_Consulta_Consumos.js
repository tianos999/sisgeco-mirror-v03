function inicializar_med_Consulta_Consumos(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo){
    crearComponentesCC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo);
    asignarEventosCC_Med();
    iniciarCC_Med();
}

function iniciarCC_Med(){
    adcoui("#btn_GenerarCritica_CC_Med", false);
    adcoui("#btn_GenerarCritica_PDF_CC_Med", false);
    adcoui("#btn_GenerarCritica_XLS_CC_Med", false);
    $("#div_tabla_Observaciones_CC_Med").hide();
    llenarTablaSuministros_CC_Med({});
}

function crearComponentesCC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito,objPeriodo){
    $("#btn_Buscar_CC_Med").button();
    estilizaBoton("#btn_Buscar_CC_Med", BTN.BUSCAR);
    $("#btn_chekear_todos_CC_Med").button();
    $("#btn_GenerarCritica_PDF_CC_Med").button();
    $("#btn_GenerarCritica_XLS_CC_Med").button();
    $("#btn_GenerarCritica_CC_Med").button();
    $("#txtIdProvinciaCC_Med").focus();
    carga_Prov_Dist_Sec_Busca_CC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito,objPeriodo);
    $("#dialog-ConsumosSuministro_CC_Med" ).dialog({
        autoOpen: false,
        height: 500,
        width: 750,
        modal: true,

        resizable: false,
        buttons: {
            Cancelar: function() {
                $( this ).dialog( "close" );
            }
        }
    });
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaCC_Med":usuarioDistrito==0?"#txtIdDistritoCC_Med":"#txtIdCiclo_CC_Med";
    crearPeriodo("#txtMesCC_MED", "#txtHPeriodoCC_Med", "#txtAnioCC_MED", "#txtHPeriodoCC_Med", objPeriodo, idSiguientePeriodo);    
    if(objPeriodo.periodo.mes==13)
        $("#txtMesCC_MED").focus();
}

function asignarEventosCC_Med(){    
    saltoSiguiente("#txtIdProvinciaCC_Med", "#txtIdDistritoCC_Med");
    saltoSiguiente("#txtIdDistritoCC_Med", "#txtIdCiclo_CC_Med");
    saltoSiguiente("#txtIdCiclo_CC_Med", "#txtIdSectorCC_Med");
    saltoSiguiente("#txtIdSectorCC_Med", "#btn_Buscar_CC_Med");
    saltoSiguiente("#chk_arriba_abajo_CC_Med", "#txt_id_Porc_ArrAbaj_CC_Med");
    saltoSiguiente("#txt_id_Porc_ArrAbaj_CC_Med", "#chk_observaciones_CC_Med");
    saltoSiguiente("#chk_observaciones_CC_Med", "#btn_GenerarCritica_CC_Med");    
    
    $("#btn_Buscar_CC_Med").click(function(){
        var compRutaCrit_MTSD = [
        {
            id:"#txtMesCC_MED" , 
            descripcion : "MES_PERIODO"
        },

        {
            id:"#txtAnioCC_MED" , 
            descripcion : "ANIO_PERIODO"
        },

        {
            id:"#txtIdProvinciaCC_Med" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txtIdDistritoCC_Med" , 
            descripcion : "DISTRITO"
        },

        {
            id:"#txtIdSectorCC_Med" , 
            descripcion : "SECTOR"
        },

        {
            id:"#txtIdCiclo_CC_Med" , 
            descripcion : "CICLO"
        },          
        ];
        var mensaje = evaluarCamposVacios(compRutaCrit_MTSD);

        if($.trim(mensaje).length!=0)
            $("#mensaje_CC_Med").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        else
        {
            buscarConsumosGenerados_CC_Med();
        }       
    });
       
    $("#btn_GenerarCritica_CC_Med").click(function(){
        verificarCampos_MCL();            
    });
}

function buscarConsumosGenerados_CC_Med(){
    var data={
        anio:$("#txtAnioCC_MED").val(),
        mes:$("#txtMesCC_MED").val(),
        idProvincia:$("#txtIdProvinciaCC_Med").val(),
        idDistrito:$("#txtIdDistritoCC_Med").val(),
        idCiclo:$("#txtIdCiclo_CC_Med").val(),
        idSector:$("#txtIdSectorCC_Med").val()

    }
    ajaxGeneral("buscarConsumosPeriodo.htm", data, function(){
        adcoui("#btn_Buscar_CC_Med", false);
        $("#id_tabla_ConsumosSuministros_CC_Med").clearGridData();
        setMensaje("#mensaje_CC_Med","BUSCANDO ...",1);        
    }, function(datar){

        ejecutarSuccessDefault(datar, function(msg,datar){
            $("#mensaje_CC_Med").html(msg);
            var data=JSON.parse(datar);
            llenarTablaSuministros_CC_Med(data.data);
        },
        function(msg){
            $("#mensaje_CC_Med").html(msg);
            llenarTablaSuministros_CC_Med({});
        },
        function(msg){
            $("#mensaje_CC_Med").html(msg);
        });
    }, null, function(){
        adcoui("#btn_Buscar_CC_Med", true);
    }, false);
}
function bloquearParametros_MCL(boo){
    $("#txtIdProvinciaCC_Med").attr("disabled",boo);
    $("#txtIdDistritoCC_Med").attr("disabled",boo);
    $("#txtIdSectorCC_Med").attr("disabled",boo);
    $("#txtIdCiclo_CC_Med").attr("disabled",boo);
    $("#txtDescProvinciaCC_Med").attr("disabled",boo);
    $("#txtDescDistritoCC_Med").attr("disabled",boo);
    $("#txtDescSectorCC_Med").attr("disabled",boo);
    $("#txtDescCiclo_CC_Med").attr("disabled",boo);
    if(boo==false){
        $("#txtIdProvinciaCC_Med").val('');
        $("#txtDescProvinciaCC_Med").val('');
        $("#txtIdDistritoCC_Med").val('');
        $("#txtDescDistritoCC_Med").val('');
        $("#txtIdSectorCC_Med").val('');
        $("#txtDescSectorCC_Med").val('');
        $("#txtIdCiclo_CC_Med").val('');
        $("#txtDescCiclo_CC_Med").val('');
    }

}

function llenarTablaSuministros_CC_Med(datar){
    var tabla = "#id_tabla_ConsumosSuministros_CC_Med";
    var pie = "#pid_tabla_ConsumosSuministros_CC_Med";
    
    $("#div_tabla_rutas_CC_Med").html("<table width='100%' id='"+"id_tabla_ConsumosSuministros_CC_Med"+"' ></table><div style='width:100%;' id='"+"pid_tabla_ConsumosSuministros_CC_Med"+"' align='center'></div>");
    var tamanio_datar=datar.length;
    for(var i in datar){
        datar[i].consumo=datar[i].consumo;

    }
    var lastSel;
    jQuery(tabla).jqGrid({
        data: datar,
        datatype: "local",
        height: 'auto',
        width:740,
        url:'clientArray',
        rowNum: 15,
        rowList: [10,15,20],
        colNames:['Nro Inscripcion','Nombre','TipoSumin','Serv.Contr','Serv.Generado','Vol. Prom.','Lectura','Lect. Ant.','Cons.Agua','Cons.Desague','Cons.Difer', 'Cod Lectura', 'Orig. Consumo'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'num_inscrip',
            index:'num_inscrip', 
            width:3,
            align:'center',
            key:true, 
            sorttype:"int"
        },

        {
            name:'nombre',
            index:'nombre', 
            width:8,
            align:'left'
        },
        {
            name:'tipo_sumin',
            index:'tipo_sumin', 
            width:1,
            align:'center'
        },
        {
            name:'servicio_contratado',
            index:'servicio_contratado', 
            width:2,
            align:'center',
            hidden:true
        },
        {
            name:'servicio_generado',
            index:'servicio_generado', 
            width:2,
            align:'center'
        },
        {
            name:'volumen',
            index:'volumen', 
            width:2,
            align:'center', 
            sorttype:"float"
        },

        {
            name:'lectura',
            index:'lectura', 
            width:2,
            align:'center', 
            sorttype:"int"
        },

        {
            name:'lectura_anterior',
            index:'lectura_anterior', 
            width:2,
            editable:false,
            align:'center', 
            sorttype:"int"
        },

        {
            name:'consumo',
            index:'consumo', 
            width:2,
            align:'center', 
            sorttype:"int"
        },
        {
            name:'consumo_desague',
            index:'consumo_desague', 
            width:2,
            align:'center', 
            sorttype:"int"
        },
        {
            name:'consumo_diferencial',
            index:'consumo_diferencial', 
            width:2,
            align:'center', 
            sorttype:"int"
        },

        {
            name:'tipo_lectura',
            index:'tipo_lectura', 
            width:3,
            align:'center'
        },
        {
            name:'origen_consumo',
            index:'origen_consumo', 
            width:5,
            editable:false,
            align:'center'
        }               

        ],
        pager: pie,
        viewrecords: true,
        //sortname: 'num_inscrip',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery(tabla).saveRow(lastSel,true,'clientArray');   
                jQuery(tabla).editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['num_inscrip']
        },
        gridComplete: function () {
            $(tabla).find("tr td:nth-child(6)").css("font-weight", "bold");
        }, 
        loadtext: "Buscando...",       
        caption: "CONSUMOS DE SUMINISTRO"
    });
    $.addFuncBuscar(tabla);    
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}

function carga_Prov_Dist_Sec_Busca_CC_Med(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito) {
   
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCC_Med",
        descCompProvincia : "#txtDescProvinciaCC_Med",
        idCompDistrito : "#txtIdDistritoCC_Med",
        descCompDistrito : "#txtDescDistritoCC_Med",            
        idCompSiguiente : "#txtIdCiclo_CC_Med",
        funcionDistrito : funcionDistritosAutoCompMed_CC
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritosAutoCompMed_CC(idProvincia){
    return function(idDistrito){        
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorCC_Med", "#txtDescSectorCC_Med", "#btn_Buscar_CC_Med",null,false,false);
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCiclo_CC_Med", "#txtDescCiclo_CC_Med", "#txtIdSectorCC_Med",null,false,false);
    }
}