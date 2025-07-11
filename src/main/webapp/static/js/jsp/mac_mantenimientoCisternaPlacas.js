/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_mantenimientoCisternaPlacas(tabla, pie){
    crearComponentesMCP_Mac(tabla, pie);
    asignarEventosMCP_Mac();    
    iniciarMCP_Mac();
}

function editarCisternaMCP_Mac(idCisterna){
    cargaDinamicoComercial($("#idFlujoMCP_Mac").val(),'accionEditarCisternaPlaca','#divPadreMCP_Mac',{idCisterna:idCisterna});
}

function crearComponentesMCP_Mac(tabla, pie){    
    crearTablaCisternaMCP_Mac(tabla, pie);    
    $("#btnNuevoMCP_Mac").button();
    estilizaBoton("#btnNuevoMCP_Mac", BTN.NUEVO);    
}

function crearTablaCisternaMCP_Mac(tabla, pie){
    var c = ['ID','PLACA CISTERNA', 'MEDIO DESPACHO', 'TARJ PROPIEDAD', 'AUT SANITARIA', 'CERT DESINFECCI\xD3N', 'FEC EMISI\xD3N', 'FEC CADUCIDAD'];
    var cm = [{
        name:'idCorrCisterna',
        index:'idCorrCisterna',
        width:1,
        align:'center',
        hidden:true,
        key: true
    },{
        name:'numeroPlaca',
        index:'numeroPlaca',
        width:2,
        align:'center',
        classes: 'btnTr'
    },{
        name:'descTipoMedioDespachoT',
        index:'descTipoMedioDespachoT',
        width:3,
        align:'center'        
    },{
        name:'tarjetaPropiedad',
        index:'tarjetaPropiedad',
        width:2,
        align:'center'        
    },{
        name:'numAutorizacionSanitaria',
        index:'numAutorizacionSanitaria',
        width:2,
        align:'center'        
    },{
        name: 'numCertificadoDesinfeccion',
        index: 'numCertificadoDesinfeccion',
        width: 2,
        align:'center'
    },{
        name: 'fecEmisionCert',
        index: 'fecEmisionCert',
        width: 2,
        align:'center'
    },{
        name: 'fecCaducidadCert',
        index: 'fecCaducidadCert',
        width: 2,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:680,
        caption: 'PLACAS DE CISTERNAS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,        
        hidegrid: false,
        pager: pie,
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            if(iCol === 1){
                editarCisternaMCP_Mac(rowid);
            }            
        }
    });
    $.addBtnImprimir(tabla);
    $.addFuncBuscar(tabla);
}

function asignarEventosMCP_Mac(){    
    $("#btnNuevoMCP_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoMCP_Mac").val(), "accionNuevaCisternaPlaca", "#divPadreMCP_Mac");                    
    });
}

function iniciarMCP_Mac(){
    llenarTablaCisternaMCP_Mac();
}

function llenarTablaCisternaMCP_Mac(){
    var lista = listasTOMCP_Mac.listaCisternas;
    if(lista !== null && lista !== undefined && lista.length > 0){
        $("#listaCisternasMCP_Mac").jqGrid('setGridParam',{data: lista});
        $("#listaCisternasMCP_Mac").trigger('reloadGrid');
        setMensaje("#mensajeMCP_Mac", "SE OBTUVIERON "+lista.length+" CISTERNA(S)", MSG.INFO2);
    }else{
        setMensaje("#mensajeMCP_Mac", "NO HAY CISTERNAS REGISTRADAS", MSG.FRACASO);
    }
}
