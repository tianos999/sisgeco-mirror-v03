function iniciarGestionMedidores(){
    crearComponentesGM_CMed();
    asignarEventosGM_CMed();
    iniciarGM_CMed();
}

function afterReadyGestionMedidores(){
    
}

function crearComponentesGM_CMed(){
    $("#btnBuscarGM_CMed").button();
    estilizaBoton("#btnBuscarGM_CMed", BTN.BUSCAR);        
    var dataPD = {
        listaProvincias : datosGM_CMed.listaProvincias,
        usuarioProvincia: datosGM_CMed.usuarioProvincia,
        usuarioDistrito:  datosGM_CMed.usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaGM_CMed",
        descCompProvincia : "#txtDescProvinciaGM_CMed",
        idCompDistrito : "#txtIdDistritoGM_CMed",
        descCompDistrito : "#txtDescDistritoGM_CMed",
        idCompSiguiente : "#txtIdSectorGM_CMed",
        booTodos: false,
        funcionDistrito: funcionAutoComDistritosGM_CMed
    };    
    autoSeleccionaProvinciaDistrito(dataPD);
    crearTablaGestionMedidoresGM_CMed();
}

function asignarEventosGM_CMed(){
    $("#btnBuscarGM_CMed").click(function(){
        if(!hayCamposVaciosBusqGM_CMed()){
            obtenerResumenGestionMedidoresGM_CMed();
        }
    });
}

function funcionAutoComDistritosGM_CMed(idProvincia) {
    return function (idDistrito) {
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorGM_CMed", "#txtDescSectorGM_CMed", "#btnBuscarGM_CMed",null,true);
    };
}

function crearTablaGestionMedidoresGM_CMed(){
    $("#tbGestionMedidoresGM_CMed").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 750,
        rowNum: 50,
        rowList: [50, 100],
        colNames: ['Sector','Categor\xEDa','Hasta 5 a\xF1os','M\xE1s 5 a\xF1os', 'Hasta 1 a\xF1o','M\xE1s 1 a\xF1o', 'Act Sin Medidor', 'Hasta 5 a\xF1os','M\xE1s 5 a\xF1os', 'Hasta 1 a\xF1o','M\xE1s 1 a\xF1o', 
            'Cort Sin Medidor', 'Id Prov', 'Id Dist', 'Id Categoria', 'Prov', 'Dist', 'Sect'],
        colModel: [
            {name: 'idSector', index: 'idSector', width:1, align:'center', sortable: false},
            {name: 'descCategoria', index: 'descCategoria', width:2, align:'left', sortable: false},
            {name: 'actMedOpHasta5anios', index: 'actMedOpHasta5anios', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'actMedOpMas5anios', index: 'actMedOpMas5anios', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'actMedAvHasta1anio', index: 'actMedAvHasta1anio', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'actMedAvMas1anio', index: 'actMedAvMas1anio', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'actSinMedidor',index: 'actSinMedidor',width: 2,align: 'right', classes: 'btnTr'},
            {name: 'cortMedOpHasta5anios', index: 'cortMedOpHasta5anios', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'cortMedOpMas5anios', index: 'cortMedOpMas5anios', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'cortMedAvHasta1anio', index: 'cortMedAvHasta1anio', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'cortMedAvMas1anio', index: 'cortMedAvMas1anio', width: 2, align: 'right', sortable: false, classes: 'btnTr'},
            {name: 'cortSinMedidor',index: 'cortSinMedidor',width: 2,align: 'right', classes: 'btnTr'},
            {name: 'idProvincia',index: 'idProvincia', hidden: true},
            {name: 'idDistrito',index: 'idDistrito', hidden: true},
            {name: 'idCategoria',index: 'idCategoria', hidden: true},
            {name: 'descProvincia',index: 'descProvincia', hidden: true},
            {name: 'descDistrito',index: 'descDistrito', hidden: true},
            {name: 'descSector',index: 'descSector', hidden: true}
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            cargarDetalleGestionMedidoresGM_CMed(rowid, iCol, cellcontent);
        },
        pager: "#pTbGestionMedidoresGM_CMed",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "SITUACI\xD3N DE MEDIDORES"
    });
    insertarColumnaGrupoHeader("#tbGestionMedidoresGM_CMed",
        creaArrayGroupHeader(["actMedOpHasta5anios",2,"Activas Medidor Operat.","actMedAvHasta1anio",2,"Activas Medidor Averiado","cortMedOpHasta5anios",2,"Cortadas Medidor Operat.","cortMedAvHasta1anio",2,"Cort. Medidor Averiado"]));
    $.addBtnImprimir("#tbGestionMedidoresGM_CMed");
}

function obtenerResumenGestionMedidoresGM_CMed(){
    var idProvincia = $("#txtIdProvinciaGM_CMed").val();
    var idDistrito = $("#txtIdDistritoGM_CMed").val();
    var idSector = $("#txtIdSectorGM_CMed").val();
    ajaxGeneral("obtenerResumenGestionMedidores.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idSector: idSector
    },
    function() {
        setMensaje("#mensajeGM_CMed", "BUSCANDO INFORMACI\xD3N. ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbGestionMedidoresGM_CMed").clearGridData();
        adcoui("#btnBuscarGM_CMed",false);
        setCajasOcultasGM_CMed();
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeGM_CMed", mensaje, MSG.INFO2);                    
                    llenarTablaGestionMedidoresGM_CMed(JSON.parse(data));
                }, function(mensaje) {
                    setMensaje("#mensajeGM_CMed", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeGM_CMed", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnBuscarGM_CMed", true);
    });    
}

function llenarTablaGestionMedidoresGM_CMed(data){
    $("#tbGestionMedidoresGM_CMed").jqGrid('setGridParam',{
        data: data
    });
    $("#tbGestionMedidoresGM_CMed").trigger('reloadGrid');
}

function hayCamposVaciosBusqGM_CMed(){    
    var componentes = [{
        id:"#txtIdProvinciaGM_CMed",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoGM_CMed",
        descripcion:"DISTRITO"
    },{
        id:"#txtIdSectorGM_CMed",
        descripcion:"SECTOR_COMERCIAL"
    }];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeGM_CMed","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function cargarDetalleGestionMedidoresGM_CMed(rowid, iCol, content){
    if(iCol>1 && content>0){
        var detalle = $("#tbGestionMedidoresGM_CMed").getRowData(rowid);
        var title = "";
        switch (iCol){
            case 2:
                title = "CONEXIONES ACTIVAS CON MEDIDOR OPERATIVO HASTA 5 A\xD1OS";
                break;
            case 3:
                title = "CONEXIONES ACTIVAS CON MEDIDOR OPERATIVO M\xC1S DE 5 A\xD1OS";
                break;
            case 4:
                title = "CONEXIONES ACTIVAS CON MEDIDOR AVERIADO HASTA 1 A\xD1O";
                break;
            case 5:
                title = "CONEXIONES ACTIVAS CON MEDIDOR AVERIADO M\xC1S DE 1 A\xD1O";
                break;
            case 6:
                title = "CONEXIONES ACTIVAS SIN MEDIDOR";
                break;
            case 7:
                title = "CONEXIONES CORTADAS CON MEDIDOR OPERATIVO HASTA 5 A\xD1OS";
                break;
            case 8:
                title = "CONEXIONES CORTADAS CON MEDIDOR OPERATIVO M\xC1S DE 5 A\xD1OS";
                break;
            case 9:
                title = "CONEXIONES CORTADAS CON MEDIDOR AVERIADO HASTA 1 A\xD1O";
                break;
            case 10:
                title = "CONEXIONES CORTADAS CON MEDIDOR AVERIADO M\xC1S DE 1 A\xD1O";
                break;
            case 11:
                title = "CONEXIONES CORTADAS SIN MEDIDOR";
                break;
        }
        cargaDinamicoComercial($("#idFlujoGM_CMed").val(),"detallar", "#divGestionMedidoresGM_CMed", {
            title: title,
            idProvinciaBusq: $("#txtHIdProvinciaBusqGM_CMed").val(),
            idDistritoBusq: $("#txtHIdDistritoBusqGM_CMed").val(),
            idSectorBusq: $("#txtHIdSectorBusqGM_CMed").val(),
            descProvincia: detalle.descProvincia,
            descDistrito: detalle.descDistrito,
            idSector: detalle.idSector,
            descSector: detalle.descSector,
            idCategoria: detalle.idCategoria,
            descCategoria: detalle.idCategoria === '-1' ? 'TODAS CATEGOR\xEDAS' : detalle.descCategoria,
            idFiltro: iCol
        });
    }else{
        if(content === '0')setMensaje("#mensajeGM_CMed", "NO EXISTEN DETALLES PARA MOSTRAR", MSG.FRACASO);
    }    
}

function setCajasOcultasGM_CMed(){
    $("#txtHIdProvinciaBusqGM_CMed").val($("#txtIdProvinciaGM_CMed").val());
    $("#txtHIdDistritoBusqGM_CMed").val($("#txtIdDistritoGM_CMed").val());
    $("#txtHIdSectorBusqGM_CMed").val($("#txtIdSectorGM_CMed").val());
}

function buscarAutoGestionMedidoresGM_CMed(){
    var idSectorBusq = $("#txtHIdSectorBusqGM_CMed").val();
    if(idSectorBusq!==null && idSectorBusq!==undefined && idSectorBusq!==''){
        if(datosGM_CMed.usuarioProvincia!==null && datosGM_CMed.usuarioProvincia!==undefined && datosGM_CMed.usuarioProvincia==='0'){
            asignarValorAC("#txtIdProvinciaGM_CMed", "#txtDescProvinciaGM_CMed", $("#txtHIdProvinciaBusqGM_CMed").val(), function(idProvincia){
                obtenerDistritos(idProvincia, datosGM_CMed.usuarioDistrito, "#txtIdDistritoGM_CMed", "#txtDescDistritoGM_CMed", "#txtIdSectorGM_CMed", null, true, null, function(){
                    if(datosGM_CMed.usuarioDistrito!==null && datosGM_CMed.usuarioDistrito!==undefined && datosGM_CMed.usuarioDistrito==='0'){
                        asignarValorAC("#txtIdDistritoGM_CMed", "#txtDescDistritoGM_CMed", $("#txtHIdDistritoBusqGM_CMed").val(), function (idDistrito){
                            obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorGM_CMed", "#txtDescSectorGM_CMed", "#btnBuscarGM_CMed",null,true, null, function(){
                                asignarValorAC("#txtIdSectorGM_CMed", "#txtDescSectorGM_CMed", $("#txtHIdSectorBusqGM_CMed").val());
                                $("#btnBuscarGM_CMed").click();
                            }); 
                        });                                               
                    }                    
                });
            });
        }        
    }    
}

function iniciarGM_CMed(){
    buscarAutoGestionMedidoresGM_CMed();
}