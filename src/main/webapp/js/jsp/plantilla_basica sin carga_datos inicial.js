
function ready_PK_NOMBRE_ARCHIVO() {    
    crearComponentesPK_SUFIJO();
    asignarEventosPK_SUFIJO();
}
function crearComponentesPK_SUFIJO() {
    $("#btnBuscarPK_SUFIJO").button();
    estilizaBoton("#btnBuscarPK_SUFIJO", BTN.BUSCAR);
    cargaDataAutoComp(datosPK_SUFIJO.listaProvincias, "#txtIdProvinciaPK_SUFIJO", "#txtDesProvinciaPK_SUFIJO", "#txtIdDistritoPK_SUFIJO",
            function (idProvincia) {
                obtenerDistritos(idProvincia, datosPK_SUFIJO.usuarioDistrito, "#txtIdDistritoPK_SUFIJO", "#txtDesDistritoPK_SUFIJO", "#btnBuscarPK_SUFIJO");
            });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: datosPK_SUFIJO.usuarioProvincia,
        usuarioDistrito: datosPK_SUFIJO.usuarioDistrito,
        usuarioZonal: datosPK_SUFIJO.usuarioZonal,
        idCompProvincia: "#txtIdProvinciaPK_SUFIJO",
        descCompProvincia: "#txtDesProvinciaPK_SUFIJO",
        idCompDistrito: "#txtIdDistritoPK_SUFIJO",
        descCompDistrito: "#txtDesDistritoPK_SUFIJO"      
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);    
    crearTablaPk_TABLAPK_SUFIJO();
}
function asignarEventosPK_SUFIJO() {
    $("#btnBuscarPK_SUFIJO").click(function () {verificarCamposBuscarPK_SUFIJO();});
    var idProvincia = $("#txtIdProvinciaPK_SUFIJO").val();
    var idDistrito = $("#txtIdDistritoPK_SUFIJO").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== "") buscarPadronVisitasPK_SUFIJO(idProvincia, idDistrito);
}
function verificarCamposBuscarPK_SUFIJO() {
    var campos = [
        {id: "#txtIdProvinciaPK_SUFIJO", descripcion: "PROVINCIA"},
        {id: "#txtIdDistritoPK_SUFIJO", descripcion: "DISTRITO"}      
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#divMensajePK_SUFIJO", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {
        var idProvincia = $("#txtIdProvinciaPK_SUFIJO").val();
        var idDistrito = $("#txtIdDistritoPK_SUFIJO").val();        
        buscarPadronVisitasPK_SUFIJO(idProvincia, idDistrito);
    }
}
function crearTablaPk_TABLAPK_SUFIJO() {
    var lastSel;
    $("#tbPk_TABLAPK_SUFIJO").jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID','ID', 'PK_NOMBRE_COLUMNA_1', 'PK_NOMBRE_COLUMNA_2'],
        colModel: [
            { name: 'id', index:'id', width:1, align:'center', sortable:false, hidden:true},
            { name: 'idPersonal', index: 'idPersonal', width: 1, search: true, align: 'center' },                        
            { name: 'PK_COLUMNA_1', index: 'PK_COLUMNA_1', width: 3, search: true, align: 'center' },
            { name: 'PK_COLUMNA_2', index: 'PK_COLUMNA_2', width: 2, align: 'center', search: true }
        ],
        pager: "#pTbPk_TABLAPK_SUFIJO",
        viewrecords: true,        
        caption: "PK_TABLA",
        loadComplete: function(){},
        onSelectRow: function (id, status) {},
        onSelectAll: function(rowid, status){},
        ondblClickRow:function(id, iRow, iCol, e){},
        beforeSelectRow: function(rowid, e) {}
    });    
    $.addBtnImprimir("#tbPk_TABLAPK_SUFIJO");
    $.addFuncBuscar("#tbPk_TABLAPK_SUFIJO");
    var pager = $("#tbPk_TABLAPK_SUFIJO").getGridParam('pager');
    $("#tbPk_TABLAPK_SUFIJO").navButtonAdd(pager, {
        caption: "Exportar",
        buttonicon: "ui-icon-image",
        onClickButton: function () {            
            if($("#tbPk_TABLAPK_SUFIJO").getGridParam("reccount")) exportarReportePK_SUFIJO();
        },
        position: "last"
    });
}

function exportarReportePK_SUFIJO(){
    var idProvincia= $("#txtIdProvinciaPK_SUFIJO").val();;
    var idDistrito= $("#txtIdDistritoPK_SUFIJO").val();;
    $.download('.htm','filename=reporte&format=xls&idProvincia='+idProvincia+'&idDistrito='+ idDistrito, null, "divMensajePK_SUFIJO", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}

function buscarPadronVisitasPK_SUFIJO(idProvincia, idDistrito){
    var data = {
        idProyectoOtass: idProyectoOtass,
        idProvincia: idProvincia,                
    };
    ajaxGeneralMejorado(["mensajePK_SUFIJO", "REGISTRANDO..."], ".clsBtnPK_SUFIJO", null, ".htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                consultarPersonalOtass();
        });});  
}
