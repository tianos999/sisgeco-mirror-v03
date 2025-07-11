var dataAutoSeleccionaProvinciaDistritoGM_CAS;
function inicializar_cas_generarMuestreo(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo){
        crearComponentesGM_CAS(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo);
        asignarEventosGM_CAS();
        iniciarGM_CAS();
 }
 function crearComponentesGM_CAS(listaProvinciasGenCarg,usuarioProvincia,usuarioDistrito, objPeriodo){
    $("#btnGenerarPrevioGM_CAS").button();
    $("#btnReiniciarPrevioGM_CAS").button();
    $("#btnDescargarGM_CAS").button();
    $("#btnGenerarGM_CAS").button();
    $("#btnSuminSinSecGM_CAS").button();
    $("#btnCerrarGM_CAS").button();
    estilizaBoton("#btnGenerarPrevioGM_CAS",BTN.GENERAR);
    estilizaBoton("#btnGenerarGM_CAS",BTN.GENERAR);
    estilizaBoton("#btnReiniciarPrevioGM_CAS",BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnCerrarGM_CAS",BTN.CANCELAR);
    estilizaBoton("#btnDescargarGM_CAS",BTN.DESCARGAR_ARCHIVO);
    crearDialogMensajeConfirmacion("#dialog-generarMuestreo_CAS", null,
        function(){
            generarMuestreoGM_CAS();
            $("#dialog-generarMuestreo_CAS").dialog("close");
        },
        null,
        "&#191;Seguro que desea Generar Muestreo?");
     
    dataAutoSeleccionaProvinciaDistritoGM_CAS = {
        listaProvincias : listaProvinciasGenCarg,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGM_CAS",
        descCompProvincia : "#txtDescProvinciaGM_CAS",
        idCompDistrito : "#txtIdDistritoGM_CAS",
        descCompDistrito : "#txtDescDistritoGM_CAS",
        funcionDistrito : funcionAutoComDistritosGM_CAS
    };
    var idSiguientePeriodo = usuarioProvincia==0?"#txtIdProvinciaGM_CAS":usuarioDistrito==0?"#txtIdDistritoGM_CAS":"#txtIdCicloGM_CAS";
    crearPeriodo("#txtMesGM_CAS", "#txtHPeriodoGM_CAS", "#txtAnioGM_CAS", "#txtHPeriodoGM_CAS", objPeriodo, idSiguientePeriodo);    
    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistritoGM_CAS);
}
function funcionAutoComDistritosGM_CAS(idProvincia){
    return function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGM_CAS", "#txtDescCicloGM_CAS", "#btnGenerarPrevioGM_CAS");
    };
}
function asignarEventosGM_CAS(){
    saltoSiguiente("#txtIdProvinciaGM_CAS","#txtIdDistritoGM_CAS");
    saltoSiguiente("#txtIdDistritoGM_CAS","#txtIdCicloGM_CAS");
    saltoSiguiente("#txtIdCicloGM_CAS","#btnGenerarPrevioGM_CAS");
    $("#btnReiniciarPrevioGM_CAS").click(function(){
        cargaDinamicoComercial($("#id_flujo_GeneraMuestreoCAS").val(), "accionReiniciarPrevioMuestreo", $("#div_generarMuestreo_CAS"), {});
    });
    $("#btnGenerarPrevioGM_CAS").click(function(){
        vdPrevioGM_CAS();
    }); 
    
    $("#btnGenerarGM_CAS").click(function(){
        $("#dialog-generarMuestreo_CAS").dialog("open");
    });
    
    $("#btnDescargarGM_CAS").click(function(){
        generarReporteMuestreoGM_CAS();
    });
}
function generarReporteMuestreoGM_CAS(){
    var idMuestreo= $("#idNumMuestreoGeneradoGM_CAS").val();
    $.download('emitirMuestreo.htm','filename=reporte&format=xls&idMuestreo='+idMuestreo,"btnDescargarGM_CAS","mensa1GM_CAS");
    $("#btnDescargarGM_CAS").button("option","disabled",true);
}
function iniciarGM_CAS(){
    adcoui("#btnGenerarGM_CAS", false);
    $("#btnGenerarGM_CAS").hide();
    $("#btnDescargarGM_CAS").hide();
}
function vdPrevioGM_CAS(){
    var prueba = [
    {
        id:"#txtMesGM_CAS",
        descripcion:"MES"
    },

    {
        id:"#txtAnioGM_CAS",
        descripcion:"A&Ntilde;O"
    },
    {
        id:"#txtIdProvinciaGM_CAS",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoGM_CAS",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdCicloGM_CAS",
        descripcion:"CICLO"
    }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensa1GM_CAS").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        $("#txtIdProvinciaGM_CAS").focus();
    }else{
        generarPrevioGM_CAS();
    }
}
function generarPrevioGM_CAS(){
    var data = new Object();
    data.mes = $("#txtMesGM_CAS").val();
    data.anio = $("#txtAnioGM_CAS").val();
    data.idProvincia = $("#txtIdProvinciaGM_CAS").val();
    data.idDistrito = $("#txtIdDistritoGM_CAS").val();
    data.idCiclo = $("#txtIdCicloGM_CAS").val();
    if($("#rdoRepartoRecibosGM_CAS").is(":checked")){
        data.opcionGeneracionMuestreo = TIPO_MUESTREO.REPARTO_RECIBOS;
    }
    if($("#rdoTomaLecturasGM_CAS").is(":checked")){
        data.opcionGeneracionMuestreo = TIPO_MUESTREO.TOMA_LECTURAS;
    }
    ajaxGeneral("obtenerPrevioMuestreoGM_CAS.htm", data, function(){
        $("#btnGenerarGM_CAS").hide();
        $("#btnDescargarGM_CAS").hide();
        $("#btnGenerarPrevioGM_CAS").button("option","disabled",true);
        $("#btnGenerarGM_CAS").button("option","disabled",true);
        $("#btnReiniciarPrevioGM_CAS").button("option","disabled",true);
        $("#btnCerrarGM_CAS").button("option","disabled",true);
        $("input:radio[name=rdoGM_CAS]").attr("disabled",true);
        $(".paramBusquedaGM_CAS").attr("disabled",true);
        $("#mensa1GM_CAS").html("<span class='lbinfo'>OBTENIENDO MUESTREO...</span>");
        $("#div_Tabla_PrevioMuestreo_GM_CAS").html(ajaxloadingTabla);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#btnGenerarGM_CAS").show();
            $("#btnGenerarGM_CAS").button("option","disabled",false);
            $("#mensa1GM_CAS").html(msg);
            llenaTablaPrevioMuestreoGM_CAS(datat);
        }, function(msg,data){
            if (data != null) {
                $("#idNumMuestreoGeneradoGM_CAS").val(data);
                $("#btnDescargarGM_CAS").show();
            } 
            $("#mensa1GM_CAS").html(msg);
            $("#div_Tabla_PrevioMuestreo_GM_CAS").html("");
        }, function(msg){
            $("#mensa1GM_CAS").html(msg);
            $("#div_Tabla_PrevioMuestreo_GM_CAS").html("");
        });
    }, function(){
        }, function(){
            $("#btnGenerarPrevioGM_CAS").button("option","disabled",false);
            $("#btnReiniciarPrevioGM_CAS").button("option","disabled",false);
            $("#btnCerrarGM_CAS").button("option","disabled",false);
            $("#btnReiniciarPrevioGM_CAS").focus();
        });
}
function llenaTablaPrevioMuestreoGM_CAS(datar){
    var lastSel;
    $("#div_Tabla_PrevioMuestreo_GM_CAS").html("<table id='list_tabla_PrevioMuestreoGM_CAS'></table><div id='plist_tabla_PrevioMuestreoGM_CAS'></div>");
    jQuery("#list_tabla_PrevioMuestreoGM_CAS").jqGrid({
        data: datar,
        datatype: "local",
        height: "auto", 
        url:"clientArray",
        width:'550',
        rowNum: 15,
        rowList: [15],
        colNames:['N\u00B0 Inscripci&oacute;n','Cod. Catastral','Cliente','Direcci&oacute;n','Medidor'],
        cellsubmit:'clientArray',
        editurl:'clientArray', 
        colModel:[
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:20,
            align:'center',sorttype:"int",
            search:false,
            key:true
        },
        {
            name:'codCatastral',
            index:'codCatastral',
            width:30,
            align:'center',
            search:true
        },
        {
            name:'nombreCliente',
            index:'nombreCliente',
            width:50,
            align:'center'
        },
        {
            name:'direccion',
            index:'direccion',
            width:50,
            align:'center'
        },
        {
            name:'idMedidor',
            index:'idMedidor',
            width:20,
            align:'left',
            hidden:true
        }
        ],

        pager: "#plist_tabla_PrevioMuestreoGM_CAS",
        viewrecords: true,
        caption: "Tabla Previo Muestreo"
    }).navGrid('#plist_tabla_PrevioMuestreoGM_CAS', {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addBtnImprimir("#list_tabla_PrevioMuestreoGM_CAS");

}
function generarMuestreoGM_CAS(){
    var data = new Object();
    data.mes = $("#txtMesGM_CAS").val();
    data.anio = $("#txtAnioGM_CAS").val();
    data.idProvincia = $("#txtIdProvinciaGM_CAS").val();
    data.idDistrito = $("#txtIdDistritoGM_CAS").val();
    data.idCiclo = $("#txtIdCicloGM_CAS").val();
    var suministrosParaMuestreo=[];    
    var dataObtenida = $("#list_tabla_PrevioMuestreoGM_CAS").getGridParam('data');    
    for(var i in dataObtenida){
        suministrosParaMuestreo.push({
                numIncripcion:dataObtenida[i].numInscripcion, 
                idMedidor: dataObtenida[i].idMedidor
            });
    }
    data.suministrosParaMuestreo = JSON.stringify(suministrosParaMuestreo);
    if($("#rdoRepartoRecibosGM_CAS").is(":checked")){
        data.tipoMuestreo = TIPO_MUESTREO.REPARTO_RECIBOS;
    }
    if($("#rdoTomaLecturasGM_CAS").is(":checked")){
        data.tipoMuestreo = TIPO_MUESTREO.TOMA_LECTURAS;
    }
    
    ajaxGeneral("generarMuestreoGM_CAS.htm", data, function(){
        $("#btnGenerarGM_CAS").button("option","disabled",true);
        $("#btnReiniciarPrevioGM_CAS").button("option","disabled",true);
        $("#btnCerrarGM_CAS").button("option","disabled",true);
        $("#mensa1GM_CAS").html("<span class='lbinfo'>GENERANDO MUESTREO...</span>");
        $("#idNumMuestreoGeneradoGM_CAS").val("");
        $("#btnDescargarGM_CAS").hide();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#idNumMuestreoGeneradoGM_CAS").val(data);
            $("#mensa1GM_CAS").html(msg);
            $("#btnDescargarGM_CAS").show();
        }, function(msg){
            $("#mensa1GM_CAS").html(msg);
            $("#btnGenerarGM_CAS").button("option","disabled",false);
        }, function(msg){
            $("#mensa1GM_CAS").html(msg);
            $("#btnGenerarGM_CAS").button("option","disabled",false);
        });
    }, function(){
        }, function(){
            $("#btnReiniciarPrevioGM_CAS").button("option","disabled",false);
            $("#btnCerrarGM_CAS").button("option","disabled",false);
            $("#btnReiniciarPrevioGM_CAS").focus();
        });
}