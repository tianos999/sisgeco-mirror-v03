/*
 * @autor pk
 */

function crearComponentesCIP_Fac(objPeriodo){
    $("#buscarCIP_Fac").button();
    estilizaBoton("#buscarCIP_Fac",BTN.BUSCAR);
    crearPeriodo("#txtMesCIP_Fac", "#txtHPeriodoCIP_Fac", "#txtAnioCIP_Fac", "#txtHPeriodoCIP_Fac", objPeriodo, "#txtNumInscripcionCIP_Fac");
    saltoSiguiente("#txtNumInscripcionCIP_Fac", "#buscarCIP_Fac", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCIP_Fac',
        btn:'#buscarCIP_Fac'
    });
    crearTablaImportesPreFacturacion_CIP_Fac();
}

function asignarEventosCIP_Fac(){
    $("#buscarCIP_Fac").click(function(){
        var prueba =[];
        prueba.push({
            id:"#txtMesCIP_Fac" , 
            descripcion : "MES"
        });
        prueba.push({
            id:"#txtAnioCIP_Fac" , 
            descripcion : "A&Ntilde;O"
        });
        prueba.push({
            id:"#txtNumInscripcionCIP_Fac" , 
            descripcion : "N&deg;_DE_INSCRIPCI&Oacute;N"
        });
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajesCIP_Fac").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            buscarCIP_Fac();
        }
    });
}

function buscarCIP_Fac(){
    var exito = false;
    ajaxGeneral("consultarImportesFacturados.htm", {
        num_inscripcion:$("#txtNumInscripcionCIP_Fac").val(),
        mes:$("#txtMesCIP_Fac").val(),
        anio:$("#txtAnioCIP_Fac").val()
    },
    function(){
        setMensaje("#mensajesCIP_Fac", "CONSULTANDO ... ", 1, true);
        $("#buscarCIP_Fac").button("option","disabled",true);
    },
        function(datar){
            ejecutarSuccessDefault(datar, 
                function(msg,datat){
                    exito = true;
                    $("#mensajesCIP_Fac").html(msg);
                    var obj=JSON.parse(datat);
                    llenarDatosCIP_Fac(obj);
                }, function(msg){
                    $("#mensajesCIP_Fac").html(msg);
                }, function(msg){
                    $("#mensajesCIP_Fac").html(msg);
                });
        },
        function(){},function(){
            $("#buscarCIP_Fac").button("option","disabled",false);
            if(exito!==true){
                limpiarDatosCIP_Fac();
                $("#txtNumInscripcionCIP_Fac").focus();
            }
        },true);
    
}

function llenarDatosCIP_Fac(datos){
    $("#txt_nombre_CIP_Fac").val(datos.nombre_titular);
    $("#txt_estado_suministro_CIP_Fac").val(datos.habilitado?"HABILITADO":"DESHABILITADO");
    $("#txt_consumoAgua_CIP_Fac").val(datos.consumo);
    $("#txt_consumoDesague_CIP_Fac").val(datos.consumo_desague);
    $("#txt_origen_CIP_Fac").val(datos.origen_consumo);
    $("#txt_tipo_lectura_CIP_Fac").val(datos.tipo_lectura);
    if((isNotVacio(datos.fecha_lectura) && datos.fecha_lectura.indexOf("SUMINISTRO SIN MEDICI&Oacute;N")==-1) && (isNotVacio(datos.fecha_lectura_ant) && datos.fecha_lectura_ant.indexOf("SUMINISTRO SIN MEDICI&Oacute;N")==-1)){
        $("#txt_fecha_CIP_Fac").val("DESDE "+datos.fecha_lectura_ant+" HASTA "+datos.fecha_lectura);
    }else{
        $("#txt_fecha_CIP_Fac").val(datos.fecha_lectura);
    }
    $("#txt_impedimento_CIP_Fac").val(datos.tipo_impedimento);
//    $("#txt_cant_unidad_CIP_Fac").val(datos.cant_unidad_uso);
    $("#txt_lectura_CIP_Fac").val(datos.lectura);
    $("#txt_lectura_ant_CIP_Fac").val(datos.lectura_ant);
//    $("#txt_categoria_suministro_CIP_Fac").val(getDescripcionCategoriasFromListTO(datos.lista_categorias));
    $("#txt_categoria_suministro_CIP_Fac").val(getCategoriasWithCantUnidUsoFromListTO(datos.lista_categorias,datos.cant_unidad_uso));
//    $("#txt_tarifa_suministro_CIP_Fac").val('Sin Definir');
    
    var lista_importes=datos.data;
    var suma=0;
    if(lista_importes!=null){
        for(var i in lista_importes){
            if(lista_importes[i].flag_impo==true){
                suma=suma+parseFloat(lista_importes[i].monto_imponible);
                lista_importes[i].monto_imponible='<div align=right >'+eval(lista_importes[i].monto_imponible).toFixed(2)+'</div>';
            }
            else{
                suma=suma+parseFloat(lista_importes[i].no_imponible);
                lista_importes[i].no_imponible='<div align=right >'+eval(lista_importes[i].no_imponible).toFixed(2)+'</div>';
            }
        }
        lista_importes=lista_importes.concat([{
            cod_cargo:"***",
            concepto:"<strong>TOTAL A PAGAR</strong>",
            no_imponible:"",
            monto_imponible:"<div align=right ><strong  >"+suma.toFixed(2)+"</strong></div>"
        }]);
    }
    $("#listaImportesCIP_Fac").clearGridData();
    $("#listaImportesCIP_Fac").trigger('reloadGrid');
    $("#listaImportesCIP_Fac").jqGrid('setGridParam',{
        data: lista_importes
    });
    $("#listaImportesCIP_Fac").trigger('reloadGrid');
}

function limpiarDatosCIP_Fac(){
    $("#datosCIP_Fac input").val("");
    $("#listaImportesCIP_Fac").clearGridData();
    $("#listaImportesCIP_Fac").trigger('reloadGrid');
}

function inicializar_fac_consultarImportesPreFacturacion(objPeriodo){
    crearComponentesCIP_Fac(objPeriodo);
    asignarEventosCIP_Fac();
    iniciarCIP_Fac();
}
function iniciarCIP_Fac(){
    $("#txtNumInscripcionCIP_Fac").focus();
}
function crearTablaImportesPreFacturacion_CIP_Fac(){
    jQuery("#listaImportesCIP_Fac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        rownumbers: true,
        width:720,
        rowNum: 10,
        rowList: [5,10],
        colNames:['Cod.Concepto','Concepto','No Imponible','Imponible'],
        colModel:[
        {
            name:'cod_cargo',
            index:'cod_cargo',
            sorttype:"int",
            width:2,
            align:'center'
        },

        {
            name:'concepto',
            index:'concepto',
            width:20,
            align:'left'
        },

        {
            name:'no_imponible',
            index:'no_imponible',
            width:6,
            align:'center'
        },

        {
            name:'monto_imponible',
            index:'monto_imponible',
            width:6,
            align:'center'
        }
        ],
        pager: "#plistaImportesCIP_Fac",
        viewrecords: true,
                
        groupingView : {
            groupField : ['cod_cargo']
        }
    });
    $.addBtnImprimir("#listaImportesCIP_Fac");
}