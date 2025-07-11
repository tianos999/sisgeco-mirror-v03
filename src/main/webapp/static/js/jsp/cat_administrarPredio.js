
function inicializar_cat_administrarPredio(listaProvinciasPredio,usuarioProvincia,usuarioDistrito){
    $("#rbtNumPredio").click(function(){
        if($("#rbtNumPredio").is(":checked")){
            $("#mensajeAP_Cat").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE PREDIO</span>");
            $("#div_1_AP_Cat").fadeIn();
            $("#div_2_AP_Cat").hide();
            $("#div_3_AP_Cat").hide();
            $("#div_4_AP_Cat").hide();
            $("#txt_numPredioAP_Cat").focus();
        }
    });
    $("#rbtCodCatastral").click(function(){
        if($("#rbtCodCatastral").is(":checked")){
            $("#mensajeAP_Cat").html("<span class='lbinfo'>INGRESE C&Oacute;DIGO CATASTRAL</span>");
            $("#div_1_AP_Cat").hide();
            $("#div_2_AP_Cat").fadeIn();
            $("#div_3_AP_Cat").hide();
            $("#div_4_AP_Cat").hide();
            seleccionaProvinciaDistrito(listaProvinciasPredio,usuarioProvincia, usuarioDistrito);
        }
    });
    $("#rbtDirecc").click(function(){
        if($("#rbtDirecc").is(":checked")){
            $("#mensajeAP_Cat").html("<span class='lbinfo'>INGRESE DIRECCI&Oacute;N</span>");
            $("#div_1_AP_Cat").hide();
            $("#div_2_AP_Cat").hide();
            $("#div_3_AP_Cat").fadeIn();
            $("#div_4_AP_Cat").hide();
            $("#txt_direccionAP_Cat").focus();
        }
    });
    $("#rbtSuministro").click(function(){
        if($("#rbtSuministro").is(":checked")){
            $("#mensajeAP_Cat").html("<span class='lbinfo'>INGRESE N\u00b0 DE SUMINISTRO</span>");
            $("#div_1_AP_Cat").hide();
            $("#div_2_AP_Cat").hide();
            $("#div_3_AP_Cat").hide();
            $("#div_4_AP_Cat").fadeIn();
            $("#txt_suministroAP_Cat").focus();
        }
    });
    
    $("#btn_buscarPredio_AP_Cat").click(function(){
        var tipo_busq=0;
        var compPredio_AP_Cat;
        if($("#rbtNumPredio").is(":checked")){
            compPredio_AP_Cat = [{
                id:"#txt_numPredioAP_Cat" , 
                descripcion : "NUM_PREDIO"
            }];
            tipo_busq=1;  
        }else
        if($("#rbtCodCatastral").is(":checked")){
            compPredio_AP_Cat = [
            {
                id:"#txt_idProvinciaAP_Cat" , 
                descripcion : "PROVINCIA"
            },

            {
                id:"#txt_idDistritoAP_Cat" , 
                descripcion : "DISTRITO"
            },

            {
                id:"#txt_idSectorAP_Cat" , 
                descripcion : "SECTOR"
            },

            {
                id:"#txt_idManzanaAP_Cat" , 
                descripcion : "MANZANA"
            }];
            tipo_busq=2;
        }else
        if($("#rbtDirecc").is(":checked")){
            $("#txt_idProvinciaAP_Cat").val("");
            $("#txt_idDistritoAP_Cat").val("");
            compPredio_AP_Cat = [
            {
                id:"#txt_direccionAP_Cat" , 
                descripcion : "DIRECCION"
            }];
            tipo_busq=3;
        }else
        if($("#rbtSuministro").is(":checked")){
            compPredio_AP_Cat = [
            {
                id:"#txt_suministroAP_Cat" , 
                descripcion : "N\u00b0_SUMINISTRO"
            }];
            tipo_busq=4;
        }
        var mensaje = evaluarCamposVacios(compPredio_AP_Cat);
        if($.trim(mensaje).length!=0){
            $("#mensajeAP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
        }else{
            
            $("#listPredios_AP_Cat").jqGrid('setGridParam',{
                        data: null
                    });
            
            var data={
                numPredio:$("#txt_numPredioAP_Cat").val()==''?"0":$.trim($("#txt_numPredioAP_Cat").val()),
                idProvincia:$("#txt_idProvinciaAP_Cat").val()==''?usuarioProvincia:$.trim($("#txt_idProvinciaAP_Cat").val()),
                idDistrito:$("#txt_idDistritoAP_Cat").val()==''?usuarioDistrito:$.trim($("#txt_idDistritoAP_Cat").val()),
                idSector:$("#txt_idSectorAP_Cat").val()==''?"0":$.trim($("#txt_idSectorAP_Cat").val()),
                idManzana:$("#txt_idManzanaAP_Cat").val()==''?"0":$.trim($("#txt_idManzanaAP_Cat").val()),
                idLote:$("#txt_idLoteAP_Cat").val()==''?"0":$.trim($("#txt_idLoteAP_Cat").val()),
                idSublote:$("#txt_idSubLoteAP_Cat").val()==''?"0":$.trim($("#txt_idSubLoteAP_Cat").val()),
                direccion:$.trim($("#txt_direccionAP_Cat").val()),
                numSuministro:$("#txt_suministroAP_Cat").val()==''?"0":$.trim($("#txt_suministroAP_Cat").val()),
                tipo_busq:tipo_busq
            };
            ajaxGeneral("buscarPredio_AP_Cat.htm",data, function(){
                $("#btn_buscarPredio_AP_Cat").blur();
                $("#mensajeAP_Cat").html("<span class='lbinfo'>BUSCANDO DATOS...</span>");
                $("#btn_buscarPredio_AP_Cat").button("option","disabled",true);
            },function(datar){
                ejecutarSuccessDefault(datar,function(msg,datat){
                    $("#mensajeAP_Cat").html(msg);
                    var datap=JSON.parse(datat);
                    var dataT=datap.data;
                    for(var i in dataT){
                        if($.trim(dataT[i].estado)=="4"){
                            dataT[i].numPredio="<input type='button' class=btnTr name='btn"+dataT[i].numPredio+"_AP_Cat' id='btn"+dataT[i].numPredio+"_AP_Cat' value='"+dataT[i].numPredio+"'onclick=mensajitoAP_Cat(); />";
                        }else{
                            dataT[i].numPredio="<input type='button' class=btnTr name='btn"+dataT[i].numPredio+"_AP_Cat' id='btn"+dataT[i].numPredio+"_AP_Cat' value='"+dataT[i].numPredio+"' onclick=admin_Unidad_AP_Cat(this.value);  />";
                        }                            
                    }
                    $("#hdd_id_Provincia").val(datap.idProvincia);
                    $("#hdd_id_Distrito").val(datap.idDistrito);
                    $("#listPredios_AP_Cat").jqGrid('setGridParam',{
                        data: dataT
                    });                    
                    $("#listPredios_AP_Cat").trigger('reloadGrid');
                },function(msg){
                    $("#mensajeAP_Cat").html(msg);
                    crearTablaPREDIOS_AP_Cat();
                },function(msg){
                    $("#mensajeAP_Cat").html(msg);
                });
            }, function(){}, function(){
                $("#btn_buscarPredio_AP_Cat").button("option","disabled",false);
            }, false); 
        }
          
    });
}
function  admin_Unidad_AP_Cat(numPredio){
    var data={
        numPredio:numPredio,
        idProvincia:$("#hdd_id_Provincia").val(),
        idDistrito:$("#hdd_id_Distrito").val()
    };
    cargaDinamicoComercial($("#idFlujo_AP_Cat").val(), "accionActualizarPredio", "#miDivAdminPredio", data);

}

function crearTablaPREDIOS_AP_Cat(){
    var lastSel;
    $("#id_tabla_Predios_AP_Cat").html("<table id='listPredios_AP_Cat'></table><div id='plistPredios_AP_Cat'></div>");    
    jQuery("#listPredios_AP_Cat").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        width:720,
        rowNum: 10,
        rowList: [5,10],                        
        colNames:['Num.Predio','Estado','Cod.Catastral','Direccion','Titular'],
        colModel:[
        {
            name:'numPredio',
            index:'numPredio',
            width:1,sorttype:"int",
            align:'center'
        },

        {
            name:'estado',
            index:'estado',
            width:1,
            align:'center'
        },

        {
            name:'codCatastral',
            index:'codCatastral',
            width:2,
            align:'center'
        },

        {
            name:'direccion',
            index:'direccion',
            width:3,
            align:'center'
        },

        {
            name:'titular',
            index:'titular',
            width:3,
            align:'center'
        }
        ],
        pager: "#plistPredios_AP_Cat",
        viewrecords: true,
        sortname: 'numPredio',
        
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery("#listPredios_AP_Cat").saveRow(lastSel,true,'clientArray');   
                jQuery("#listPredios_AP_Cat").editRow(id,true);
            }  
            lastSel=id;
        },
        modal: false,
        groupingView : {
            groupField : ['numPredio']
        },
        caption: "PREDIOS ENCONTRADOS"
    }).navGrid('#plistPredios_AP_Cat', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#listPredios_AP_Cat");
}
function mensajitoAP_Cat(){
    $("#mensajeAP_Cat").html( "<span class='lbFracaso'> PREDIO ANULADO</span>");
}
function after_ready_cat_administrarPredio(){
    $("#div_2_AP_Cat").hide();
    $("#div_3_AP_Cat").hide();
    $("#div_4_AP_Cat").hide();

    saltoSiguiente("#txt_numPredioAP_Cat", "#btn_buscarPredio_AP_Cat",'num');
    saltoSiguiente("#txt_idLoteAP_Cat", "#txt_idSubLoteAP_Cat");
    saltoSiguiente("#txt_idSubLoteAP_Cat", "#btn_buscarPredio_AP_Cat");
    saltoSiguiente("#txt_direccionAP_Cat", "#btn_buscarPredio_AP_Cat");
    saltoSiguiente("#txt_suministroAP_Cat", "#btn_buscarPredio_AP_Cat");
    $("#btn_buscarPredio_AP_Cat").button();
    estilizaBoton("#btn_buscarPredio_AP_Cat", BTN.BUSCAR);
    
    buscaEscogeSuministro({
        input:"#txt_suministroAP_Cat",
        btn:"#btn_buscarPredio_AP_Cat"
    });

    crearTablaPREDIOS_AP_Cat();
    $("#txt_numPredioAP_Cat").focus(); 
}
function seleccionaProvinciaDistrito(listaProvinciasPredio,usuarioProvincia, usuarioDistrito){
    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvinciasPredio,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txt_idProvinciaAP_Cat",
        descCompProvincia : "#txt_descProvinciaAP_Cat",
        idCompDistrito : "#txt_idDistritoAP_Cat",
        descCompDistrito : "#txt_descDistritoAP_Cat",            
        idCompSiguiente : "#txt_idSectorAP_Cat",
        funcionDistrito : funcionAutoCompDistritoAP_Cat
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoAP_Cat(idProvincia){
    return  function(idDistrito){                
        obtenerSectorComercial(idProvincia, idDistrito,"#txt_idSectorAP_Cat", "#txt_descSectorAP_Cat", "#txt_idManzanaAP_Cat",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txt_idManzanaAP_Cat", "#txt_descManzanaAP_Cat", "#txt_idLoteAP_Cat");
            });
    };
}
