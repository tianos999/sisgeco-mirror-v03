
function ready_PK_NOMBRE_ARCHIVO() {    
    crearComponentesPK_SUFIJO();
    asignarEventosPK_SUFIJO();
}
function crearComponentesPK_SUFIJO() {
    $("#btnBuscarPK_SUFIJO").button();
    estilizaBoton("#btnBuscarPK_SUFIJO", BTN.BUSCAR);    
    crearTablaPK_TABLAPK_SUFIJO();
}
function asignarEventosPK_SUFIJO() {
    $("#btnBuscarPK_SUFIJO").click(function () {verificarCamposBuscarPK_SUFIJO();});    
}
function verificarCamposBuscarPK_SUFIJO() {
    var campos = [
        {id: "#txtPK_CAMPO_1PK_SUFIJO", descripcion: PK_CAMPO_1}        
    ];
    var mensaje = evaluarCamposVacios(campos);
    if ($.trim(mensaje).length !== 0)
        setMensaje("#divMensajePK_SUFIJO", "CAMPOS FALTANTES: " + mensaje, MSG.FRACASO);
    else {
        var x = $("#txtPK_CAMPO_1PK_SUFIJO").val();        
        buscarPadronVisitasPK_SUFIJO(x);
    }
}
function crearTablaPK_TABLAPK_SUFIJO() {
    var lastSel;
    $("#tbPK_TABLAPK_SUFIJO").jqGrid({
        datatype: "local",
        editurl:'clientArray',
        height: 'auto',
        width: '750',
        rowNum: 10,
        rowList: [10],
        colNames: ['ID', 'PK_NOMBRE_COLUMNA_1', 'PK_NOMBRE_COLUMNA_2'],
        colModel: [
            { name: 'id', index:'id', width:1, align:'center', sortable:false, hidden:true},            
            { name: 'PK_COLUMNA_1', index: 'PK_COLUMNA_1', width: 3, search: true, align: 'center' },
            { name: 'PK_COLUMNA_2', index: 'PK_COLUMNA_2', width: 2, align: 'center', search: true }
        ],
        pager: "#pTbPK_TABLAPK_SUFIJO",
        viewrecords: true,        
        caption: "PK_TABLAS",
        loadComplete: function(){},
        onSelectRow: function (id, status) {},
        onSelectAll: function(rowid, status){},
        ondblClickRow:function(id, iRow, iCol, e){},
        beforeSelectRow: function(rowid, e) {}
    });    
    $.addBtnImprimir("#tbPK_TABLAPK_SUFIJO");
    $.addFuncBuscar("#tbPK_TABLAPK_SUFIJO");
    var pager = $("#tbPK_TABLAPK_SUFIJO").getGridParam('pager');
    $("#tbPK_TABLAPK_SUFIJO").navButtonAdd(pager, {
        caption: "Exportar",
        buttonicon: "ui-icon-image",
        onClickButton: function () {            
            if($("#tbPK_TABLAPK_SUFIJO").getGridParam("reccount")) exportarReportePK_SUFIJO();
        },
        position: "last"
    });
}

function exportarReportePK_SUFIJO(){
    var x= $("#txtPK_CAMPO_1PK_SUFIJO").val();    
    $.download('.htm','filename=reporte&format=xls&idProvincia='+x, null, "divMensajePK_SUFIJO", "EXPORTANDO...", "SE EXPORTO CORRECTAMENTE", "OCURRIO UN ERROR AL INTENTAR EXPORTAR");
}

function buscarPadronVisitasPK_SUFIJO(x){
    var data = {
        PK_CAMPO_1: x        
    };
    ajaxGeneralMejorado(["mensajePK_SUFIJO", "REGISTRANDO..."], ".clsBtnPK_SUFIJO", null, ".htm", data, function(){}, 
        function(datar, lblMje){ 
            ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){
                consultarPersonalOtass();
        });});  
}
