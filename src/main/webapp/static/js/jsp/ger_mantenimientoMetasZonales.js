function inicializar_ger_mantenimientoMetasZonales(){
    crearComponentesMMZ_Ger();
    asignarEventosMMZ_Ger();
    iniciarMMZ_Ger();
}

function crearComponentesMMZ_Ger(){
    $("#btnBuscarMMZ_Ger").button();
    estilizaBoton("#btnBuscarMMZ_Ger", BTN.BUSCAR); 
    $("#btnNuevoMMZ_Ger").button();
    estilizaBoton("#btnNuevoMMZ_Ger", BTN.NUEVO); 
    $("#btnEditarMMZ_Ger").button();
    estilizaBoton("#btnEditarMMZ_Ger", BTN.EDITAR); 
    $("#btnGuardarMMZ_Ger").button();
    estilizaBoton("#btnGuardarMMZ_Ger", BTN.GUARDAR); 
    $("#btnCancelarMMZ_Ger").button();
    estilizaBoton("#btnCancelarMMZ_Ger", BTN.CANCELAR); 
    crearPeriodo("#txtMesMMZ_Ger", "#txtHPeriodoMMZ_Ger", "#txtAnioMMZ_Ger", "#txtHPeriodoMMZ_Ger", objPeriodo, "#btnBuscarMMZ_Ger");    
    crearTablaMetasZonalesMMZ_Ger();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMMZ_Ger", null, function(){
        administrarMetasZonalesMMZ_Ger();
    }, 
    null, "SE PROCEDER\xC1 A ENVIAR LOS DATOS PARA SU RESPECTIVO PROCESO. \xBF DESEA CONTINUAR \x3F");
}

function asignarEventosMMZ_Ger(){
    $("#btnBuscarMMZ_Ger").click(function(){
        if(!hayCamposVaciosBusqMMZ_Ger()){
            buscarMetasZonalesMMZ_Ger();
        }
    });
    $("#btnNuevoMMZ_Ger").click(function(){
        prepararComponentesEdicionMMZ_Ger(true);
    });
    $("#btnEditarMMZ_Ger").click(function(){
        prepararComponentesEdicionMMZ_Ger(false);
    });
    $("#btnGuardarMMZ_Ger").click(function(){
        verificarDatosEnviarMMZ_Ger();
    });
    $("#btnCancelarMMZ_Ger").click(function(){
        cargaDinamicoComercial($("#txtHIdFlujoMMZ_Ger").val(), "recargar", "#divMantMetasZonalesMMZ_Ger", {});
    });
}

function iniciarMMZ_Ger(){
    llenarTablaMetasZonalesMMZ_Ger();
    prepararComponentesMMZ_Ger();    
}

function prepararComponentesMMZ_Ger(){
    adcoui("#btnNuevoMMZ_Ger", false);
    adcoui("#btnEditarMMZ_Ger", false);
    adcoui("#btnGuardarMMZ_Ger", false);
    $("#txtMesMMZ_Ger").focus();
}

function crearTablaMetasZonalesMMZ_Ger(){
    $("#tbMetasZonalesMMZ_Ger").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 550,
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['Id','Zonal','PMO','Plan Operativo'],
        colModel: [
            {name: 'idCorrZonal', index: 'idCorrZonal', width:2, align:'center', key:true},
            {name: 'descZonal', index: 'descZonal', width:5, align:'left'},
            {name: 'metaCobranzaPMO',index: 'metaPMO',width: 3,align: 'right', editable: true, editoptions:{
                    size: 20,
                    maxlength: 10,
                    dataEvents:[
                    {
                        type: 'keydown',                     
                        fn: function(e) {      
                            var p = permiteOnkeyDown(e, "num");
                            if(p && (e.keyCode ? e.keyCode : e.which) === 13){                               
                                return false;
                            }
                            return p;
                        }
                    }
                    ]
                }},
            {name: 'metaCobranzaPlanOperativo',index: 'metaCobranzaPlanOperativo',width: 3, align: 'right', editable: true, editoptions:{
                    size: 20,
                    maxlength: 10,
                    dataEvents:[
                    {
                        type: 'keydown',                     
                        fn: function(e) {      
                            var p = permiteOnkeyDown(e, "num");
                            if(p && (e.keyCode ? e.keyCode : e.which) === 13){                           
                                return false;
                            }
                            return p;
                        }
                    }
                    ]
                }}
        ],
        pager: "#pTbMetasZonalesMMZ_Ger",
        viewrecords: true,
        hidegrid: false,
        sortable: false, 
        caption: "METAS ZONALES"
    });
    insertarColumnaGrupoHeader("#tbMetasZonalesMMZ_Ger",creaArrayGroupHeader(["metaCobranzaPMO",2,"Metas Cobranza"]));
}

function llenarTablaMetasZonalesMMZ_Ger(){
    var lista = listasTO.listaZonales;
    var data = [];
    for(var i in lista){
        data.push({
            idCorrZonal: lista[i].id,
            descZonal: lista[i].descripcion
        });
    }
    $("#tbMetasZonalesMMZ_Ger").jqGrid('setGridParam',{
        data: data
    });
    $("#tbMetasZonalesMMZ_Ger").trigger('reloadGrid');
}

function hayCamposVaciosBusqMMZ_Ger(){    
    var componentes = [{
        id:"#txtMesMMZ_Ger",
        descripcion:"MES"
    },{
        id: "#txtAnioMMZ_Ger",
        descripcion: "A\xD1O"
    }];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeMMZ_Ger","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarMetasZonalesMMZ_Ger(){
    var mes = $("#txtMesMMZ_Ger").val();
    var anio = $("#txtAnioMMZ_Ger").val();
    ajaxGeneral("buscarMetasZonales.htm", {
        mes: mes,
        anio: anio
    },
    function() {
        setMensaje("#mensajeMMZ_Ger", "BUSCANDO METAS ZONALES PARA EL PERIODO "+mes+"-"+anio+". ESPERE POR FAVOR ...", MSG.INFO);
        limpiarTablaMetasZonalesMMZ_Ger();
        adcoui("#btnBuscarMMZ_Ger",false);
        adcoui("#btnNuevoMMZ_Ger",false);
        adcoui("#btnEditarMMZ_Ger",false);
        adcoui("#btnGuardarMMZ_Ger",false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.INFO2);                    
                    llenarMetasTablaMetasZonalesMMZ_Ger(JSON.parse(data));
                    adcoui("#btnEditarMMZ_Ger", true);
                }, function(mensaje) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.FRACASO);
                    adcoui("#btnNuevoMMZ_Ger", true);
                }, function(mensaje) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnBuscarMMZ_Ger", true);        
        $("#txtMesMMZ_Ger").focus();
    });    
}

function limpiarTablaMetasZonalesMMZ_Ger(){
    var lista = $("#tbMetasZonalesMMZ_Ger").getGridParam('data');
    for(var i in lista){
        lista[i].metaCobranzaPMO = '';
        lista[i].metaCobranzaPlanOperativo = '';
    }
    $("#tbMetasZonalesMMZ_Ger").trigger('reloadGrid');
}

function llenarMetasTablaMetasZonalesMMZ_Ger(lista){
    for(var i in lista){
        $("#tbMetasZonalesMMZ_Ger").setCell(lista[i].idCorrZonal, 'metaCobranzaPMO', lista[i].metaCobranzaPMO);
        $("#tbMetasZonalesMMZ_Ger").setCell(lista[i].idCorrZonal, 'metaCobranzaPlanOperativo', lista[i].metaCobranzaPlanOperativo);
    }
}

function prepararComponentesEdicionMMZ_Ger(flagNuevo){    
    if(hayCamposVaciosBusqMMZ_Ger()){
        setMensaje("#mensajeMMZ_Ger", flagNuevo?"DEBE INDICAR EL PERIODO PARA INGRESAR LAS NUEVAS METAS"
        :"DEBE INDICAR EL PERIODO PARA EDITAR LAS METAS", MSG.FRACASO);
    }else{
        setMensaje("#mensajeMMZ_Ger", flagNuevo?"INGRESE LAS METAS PARA EL PERIODO "+$("#txtMesMMZ_Ger").val()+"-"+$("#txtAnioMMZ_Ger").val()+", LUEGO PRESIONE EL BOT\xD3N GUARDAR"
        :"PROCEDA A ACTUALIZAR LAS METAS PARA EL PERIODO "+$("#txtMesMMZ_Ger").val()+"-"+$("#txtAnioMMZ_Ger").val()+", LUEGO PRESIONE EL BOT\xD3N GUARDAR", MSG.INFO);
        adco("#txtMesMMZ_Ger", false);
        adco("#txtAnioMMZ_Ger", false);
        adcoui("#btnBuscarMMZ_Ger", false);
        adcoui("#btnNuevoMMZ_Ger", false);
        adcoui("#btnGuardarMMZ_Ger", true);
        adcoui("#btnEditarMMZ_Ger", false);
        habilitarCajasTablaMMZ_Ger(true);
    }
    $("#txtHAccionMMZ_Ger").val(flagNuevo?"N":"A");
}

function habilitarCajasTablaMMZ_Ger(modo){
    var lista = $("#tbMetasZonalesMMZ_Ger").getGridParam('data');
    for(var i in lista){
        if(modo){
            $("#tbMetasZonalesMMZ_Ger").editRow(lista[i].idCorrZonal, false);
        }else{
            $("#tbMetasZonalesMMZ_Ger").saveRow(lista[i].idCorrZonal, true,'clientArray');
        }
    }
    $('#1_metaCobranzaPMO').focus(); 
}

function verificarDatosEnviarMMZ_Ger(){
    habilitarCajasTablaMMZ_Ger(false);
    if(existenCamposVaciosEnviarMMZ_Ger()){
        habilitarCajasTablaMMZ_Ger(true);
        setMensaje("#mensajeMMZ_Ger", "EXISTEN CAMPOS VAC\xEDOS. POR FAVOR PROCEDA A COMPLETARLOS", MSG.FRACASO);
    }else{
        $("#dialog-ConfirmaGuardarMMZ_Ger").dialog("open");
    }
}

function existenCamposVaciosEnviarMMZ_Ger(){
    var lista = $("#tbMetasZonalesMMZ_Ger").getGridParam('data');
    for(var i in lista){
        if(!isNotVacio(lista[i].metaCobranzaPMO) || !isNotVacio(lista[i].metaCobranzaPlanOperativo)){
            return true;
        }
    }
    return false;
}

function administrarMetasZonalesMMZ_Ger(){
    var exito = false;
    var esNuevo = $("#txtHAccionMMZ_Ger").val()==="N";
    var mes = $("#txtMesMMZ_Ger").val();
    var anio = $("#txtAnioMMZ_Ger").val();
    var lMetasZonales = getMetasZonalesMMZ_Ger();
    ajaxGeneral("administrarMetasZonales.htm", {
        esNuevo: esNuevo,
        mes: mes,
        anio: anio,
        lMetasZonales: lMetasZonales
    },
    function() {
        setMensaje("#mensajeMMZ_Ger", (esNuevo?"REGISTRANDO":"ACTUALIZANDO")+" METAS ZONALES... ESPERE POR FAVOR", MSG.INFO);
        adcoui("#btnGuardarMMZ_Ger",false);
        adcoui("#btnCancelarMMZ_Ger",false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.INFO2);
                    exito = true;
                }, function(mensaje) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeMMZ_Ger", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnGuardarMMZ_Ger", !exito);
        adcoui("#btnCancelarMMZ_Ger", true);
        adcoui("#btnNuevoMMZ_Ger", exito);
    }); 
}

function getMetasZonalesMMZ_Ger(){
    var lMetas = $("#tbMetasZonalesMMZ_Ger").getGridParam('data');
    var lista = [];
    for(var i in lMetas){
        lista.push({
            idCorrZonal: lMetas[i].idCorrZonal,
            metaCobranzaPMO: lMetas[i].metaCobranzaPMO.toString(),
            metaCobranzaPlanOperativo: lMetas[i].metaCobranzaPlanOperativo.toString()
        }); 
    }
    return JSON.stringify(lista);
}