function inicializar_mac_consultarCargosSuministro(){
    crearComponentesCCPS_Mac();
    asignarEventosCCPS_Mac();
    iniciarCCPS_Mac();
}

function crearComponentesCCPS_Mac(){
    crearTablaCargosSuminisitroCCPS_Mac();
    $("#btnBuscarCCPS_Mac").button();
    estilizaBoton("#btnBuscarCCPS_Mac", BTN.BUSCAR);  
    cargaDataAutoComp(agregaItemTodos(listasTO.listaEstados), "#txtIdEstadoCargoCCPS_Mac",  "#txtDescCargoCCPS_Mac", "#txtIdConceptoCCPS_Mac", null, null, "4019");
    cargaDataAutoComp(listasTO.listaConceptos, "#txtIdConceptoCCPS_Mac",  "#txtDescConceptoCCPS_Mac", "#chkAnuladosCCPS_Mac", null, null, null, function(){
        obtenerConceptos("#txtIdConceptoCCPS_Mac",  "#txtDescConceptoCCPS_Mac", "#chkAnuladosCCPS_Mac");              
    });
}

function asignarEventosCCPS_Mac(){
    $("#btnBuscarCCPS_Mac").click(function(){
        if(!hayCamposVaciosBusqCCPS_Mac()){
            buscarCargosPorSuministroCCPS_Mac();
        }
    });    
    buscaEscogeSuministro({
        input: '#txtNumInscripcionCCPS_Mac',
        next: '#txtIdEstadoCargoCCPS_Mac'
    });
    saltoSiguiente("#txtNumInscripcionCCPS_Mac","#txtIdEstadoCargoCCPS_Mac");
    saltoSiguiente("#chkAnuladosCCPS_Mac","#btnBuscarCCPS_Mac");
}

function iniciarCCPS_Mac(){
    $("#txtNumInscripcionCCPS_Mac").focus();
}

function crearTablaCargosSuminisitroCCPS_Mac(){
    $("#tbCargosSuministroCCPS_Mac").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 10,
        rowList: [10, 20, 50],
        colNames: ['IdCargo','Id Cpto','Concepto','Periodo', 'Estado', 'monto', 'Regist.Por', 'Usu.Reg', 'F.Registro', 'Anulado Por', 'Usu.Anul', 'F.Anulaci\xF3n','Observaci\xF3n/Sustento'],
        colModel: [
            {name: 'idCorrCargo',index: 'idCorrCargo',key:true,hidden:true},
            {name: 'idConcepto',index: 'idConcepto',width:40,align:'center'},
            {name: 'descConcepto',index: 'descConcepto',width:190,align:'left'},
            {name: 'periodo',index: 'periodo',width: 60,align: 'center'},
            {name: 'estadoCargo',index: 'estadoCargo',width: 100,align: 'center'},
            {name: 'monto',index: 'monto',width: 60,align: 'right', formatter: 'number'},
            {name: 'idUsuarioRegistro',index: 'idUsuarioRegistro',width: 60,align: 'center'},
            {name: 'usuarioRegistro',index: 'iusuarioRegistro',hidden:true},
            {name: 'fechaRegistro',index: 'fechaRegistro',width: 60,align: 'center'},
            {name: 'idUsuarioAnulacion',index: 'idUsuarioAnulacion',width: 60,align: 'center'},
            {name: 'usuarioAnulacion',index: 'usuarioAnulacion',hidden: true},
            {name: 'fechaAnulacion',index: 'fechaAnulacion',width: 60,align: 'center'},
            {name: 'observacion',index: 'observacion',width: 400,align: 'left'}
        ],
        pager: "#pTbCargosSuministroCCPS_Mac",
        gridComplete: function(){
            setTablaListaCargosSuministroCCPS_Mac($("#tbCargosSuministroCCPS_Mac").getRowData());
        },
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "CARGOS DE SUMINISTRO",
        shrinkToFit: false,
        forceFit: true
    });
    $.addFuncBuscar("#tbCargosSuministroCCPS_Mac");
}

function llenarTablaCargosSuministroCCPS_Mac(data){
    $("#tbCargosSuministroCCPS_Mac").jqGrid('setGridParam',{
        data: data
    });    
    $("#tbCargosSuministroCCPS_Mac").trigger('reloadGrid');
}

function hayCamposVaciosBusqCCPS_Mac(){    
    var componentes = [{
        id:"#txtNumInscripcionCCPS_Mac",
        descripcion:"SUMINISTRO"
    }];
    if(!valch("#chkAnuladosCCPS_Mac")){
        componentes.push({
            id:"#txtIdEstadoCargoCCPS_Mac",
            descripcion:"ESTADO_CARGO_SUMINISTRO"
        });
    }
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeCCPS_Mac","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function buscarCargosPorSuministroCCPS_Mac(){
    var numInscripcion = $("#txtNumInscripcionCCPS_Mac").val();
    var idEstCargoT = $("#txtIdEstadoCargoCCPS_Mac").val();
    var idConcepto = $("#txtIdConceptoCCPS_Mac").val();
    var flagAnulados = valch("#chkAnuladosCCPS_Mac");
    ajaxGeneral("buscarCargosPorSuministro.htm", {
        numInscripcion: numInscripcion,
        idEstCargoT: idEstCargoT,
        idConcepto: idConcepto,
        flagAnulados: flagAnulados
    },
    function() {
        setMensaje("#mensajeCCPS_Mac", "BUSCANDO CARGOS DE SUMISTRO "+numInscripcion+". ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbCargosSuministroCCPS_Mac").clearGridData();
        adcoui("#btnBuscarCCPS_Mac",false);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeCCPS_Mac", mensaje, MSG.INFO2);                    
                    llenarTablaCargosSuministroCCPS_Mac(JSON.parse(data));
                }, function(mensaje) {
                    setMensaje("#mensajeCCPS_Mac", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeCCPS_Mac", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnBuscarCCPS_Mac", true);
        $("#txtNumInscripcionCCPS_Mac").focus();
    });    
}

function setTablaListaCargosSuministroCCPS_Mac(lista){
    for(var i in lista){
        $("#tbCargosSuministroCCPS_Mac").setCell(lista[i].idCorrCargo, 'idUsuarioRegistro', lista[i].idUsuarioRegistro, null, {title: lista[i].usuarioRegistro});
        $("#tbCargosSuministroCCPS_Mac").setCell(lista[i].idCorrCargo, 'idUsuarioAnulacion', lista[i].idUsuarioAnulacion, null, {title: lista[i].usuarioAnulacion});        
    }    
}