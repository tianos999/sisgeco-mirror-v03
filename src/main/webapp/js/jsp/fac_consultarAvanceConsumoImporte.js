/*
 * @autor pk
 */
function crearComponentesCACI_Fac(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo){
    $("#btnActualizarConsultaCACI_Fac").button();
    estilizaBoton("#btnActualizarConsultaCACI_Fac", BTN.ACTUALIZAR_RECARGAR);
    $("#btnBuscarCACI_Fac").button();
    estilizaBoton("#btnBuscarCACI_Fac", BTN.BUSCAR);    
    crearTablaCACI_Fac("#listAvanceCACI_Fac","#plistAvanceCACI_Fac");    
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia : usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCACI_Fac",
        descCompProvincia : "#txtDescProvinciaCACI_Fac",
        idCompDistrito : "#txtIdDistritoCACI_Fac",
        descCompDistrito : "#txtDescDistritoCACI_Fac",         
        idCompSiguiente: "#txtIdCicloCACI_Fac",
        funcionDistrito : funcionDistritoAutoCompFac_CACI
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    crearPeriodo("#txtMesCACI_Fac", "#txtHPeriodoCACI_FAc", "#txtAnioCACI_Fac", "#txtHPeriodoCACI_FAc", objPeriodo, "#txtIdDistritoCACI_Fac");
}

function asignarEventosCACI_Fac(){
    $("#btnActualizarConsultaCACI_Fac").click(function(){
        cargaDinamicoComercial($("#idFlujoCACI_Fac").val(), "recargar", "#divPadreCACI_Fac");
    });  
}

function inicializar_fac_consultarAvanceConsumoImporte(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo){    
    crearComponentesCACI_Fac(listaProvincias, usuarioProvincia, usuarioDistrito, objPeriodo);
    asignarEventosCACI_Fac();
    iniciarCACI_Fac();    
    
}
function iniciarCACI_Fac(){
    $("#btnActualizarConsultaCACI_Fac").focus();    
}


function funcionDistritoAutoCompFac_CACI(idProvincia){
    return function(idDistrito){        
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCACI_Fac", "#txtDescCicloCACI_Fac", "#btnBuscarCACI_Fac");
    };
}

function crearTablaCACI_Fac(tabla, pie){
    var c = ['Provincia','Distrito','Ciclo','Fecha Inicio','Generados','Total','Avance (%)'];
    var cm = [
    {
        name:'provincia',
        index:'provincia', 
        width:3, 
        align:'center'
    },
    {
        name:'distrito', 
        index:'distrito',
        width:3,
        align:'center'
    },
    {
        name:'ciclo',
        index:'ciclo',
        width:1, 
        align:'center', 
        sortable:false
    },
    {
        name:'fecha', 
        index:'fecha', 
        width:3, 
        align:'center' , 
        sortable:false
    },
    {
        name:'avance',
        index:'avance', 
        width:2,
        align:'center'
    }, 
    {
        name:'total',
        index:'total', 
        width:2,
        align:'center'
    }, 
    {
        name:'porcentaje',
        index:'porcentaje', 
        width:2,
        align:'center', 
        classes:'titulo2'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:680,
        caption: 'Avance Consumos',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname: 'provincia',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');           
    $.addBtnImprimir(tabla);
}