function inicializar_cas_seguimientoCargaTrabajo(){
    crearComponentesSCT_Cas();
    asignarEventosSCT_Cas();
    iniciarSCT_Cas();
}

function crearComponentesSCT_Cas(){
    crearTablaSeguimientoCargaTrabajoSCT_Cas();
    $("#btnBuscarSCT_Cas").button();
    estilizaBoton("#btnBuscarSCT_Cas", BTN.BUSCAR);        
    $("#txtFechaSCT_Cas").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActual
    });
    $("#txtFechaSCT_Cas").mask("99/99/9999");
    var dataPD = {
        listaProvincias : listasTO.listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito:  usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaSCT_Cas",
        descCompProvincia : "#txtDescProvinciaSCT_Cas",
        idCompDistrito : "#txtIdDistritoSCT_Cas",
        descCompDistrito : "#txtDescDistritoSCT_Cas",
        idCompSiguiente : "#txtIdAreaSCT_Cas",
        booTodos: true,
        funcionEnd: function(){
            var idAreaBusq = $("#txtHIdAreaSCT_Cas").val();
            var fechaBusq = $("#txtHFechaSCT_Cas").val();
            if(idAreaBusq!=='' && fechaBusq!=='' && usuarioProvincia!==null && usuarioProvincia!==undefined && usuarioProvincia!=='0' 
                && usuarioDistrito!==null && usuarioDistrito!==undefined && usuarioDistrito==='0'){
                    asignarDistritoAutoSCT_Cas();
            }
        }
    };    
    autoSeleccionaProvinciaDistrito(dataPD);
    cargaDataAutoComp(listasTO.listaAreas, "#txtIdAreaSCT_Cas",  "#txtDescAreaSCT_Cas", "#txtIdAcionSCT_Cas", function(idAreaT){
        obtenerAccionesPorAreaCST_Cas(idAreaT);
    }, null, "9004");
}

function asignarEventosSCT_Cas(){
    $("#btnBuscarSCT_Cas").click(function(){
        if(!hayCamposVaciosBusqSCT_Cas()){
            obtenerSeguimientoCargaTrabajoSCT_Cas();
        }
    });
    saltoSiguiente("#txtFechaSCT_Cas","#btnBuscarSCT_Cas");
}

function iniciarSCT_Cas(){
    buscarAutoSegumientoCargaTrabajoSCT_Cas();
}

function crearTablaSeguimientoCargaTrabajoSCT_Cas(){
    $("#tbSeguimientoCargaTrabajoSCT_Cas").jqGrid({
        datatype: "local",
        height: 'auto',
        width: 740,
        rowNum: 20,
        rowList: [20, 50],
        colNames: ['Prov.','Dist.','Ciclo','Ejecutadas', 'No Ejecutadas','Reportadas', 'No Reportadas', 'Enviadas', 'No Enviadas', 'Anuladas', 'Total', 'Id Prov', 'Id Dist'],
        colModel: [
            {name: 'descProvincia',index: 'idProvincia',width:2,align:'center'},
            {name: 'descDistrito',index: 'idDistrito',width:2,align:'center'},
            {name: 'idCiclo',index: 'idCiclo',width: 2,align: 'center'},
            {name: 'reportadasEjecutadas',index: 'reportadasEjecutadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'reportadasNoEjecutadas',index: 'reportadasNoEjecutadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalReportadas',index: 'totalReportadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalNoReportadas',index: 'totalNoReportadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalEnviadas',index: 'totalEnviadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalNoEnviadas',index: 'totalNoEnviadas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalAnuladas',index: 'totalAnuladas',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'totalAcciones',index: 'totalAcciones',width: 2,align: 'center', classes: 'btnTr'},
            {name: 'idProvincia',index: 'idProvincia', hidden: true},
            {name: 'idDistrito',index: 'idDistrito', hidden: true}
        ],
        onCellSelect: function (rowid, iCol, cellcontent, e) {
            cargarDetalleSeguimientoCargaTrabajoCST_Cas(rowid, iCol, cellcontent);
        },
        pager: "#pTbSeguimientoCargaTrabajoSCT_Cas",
        viewrecords: true,
        hidegrid: false,
        sortable: false,
        caption: "SEGUIMIENTO CARGA DE TRABAJO"
    });
    insertarColumnaGrupoHeader("#tbSeguimientoCargaTrabajoSCT_Cas",
    creaArrayGroupHeader(["reportadasEjecutadas",2,"Ejecutadas","totalReportadas",2,"Reportadas",
        "totalEnviadas",3,"Totales"]));
    $.addBtnImprimir("#tbSeguimientoCargaTrabajoSCT_Cas");
}

function llenarTablaSeguimientoCargaTrabajoSCT_Cas(data){
    $("#tbSeguimientoCargaTrabajoSCT_Cas").jqGrid('setGridParam',{
        data: data
    });
    $("#tbSeguimientoCargaTrabajoSCT_Cas").trigger('reloadGrid');
}

function hayCamposVaciosBusqSCT_Cas(){    
    var componentes = [{
        id:"#txtIdProvinciaSCT_Cas",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoSCT_Cas",
        descripcion:"DISTRITO"
    },{
        id:"#txtIdAreaSCT_Cas",
        descripcion:"\xC1REA"
    },{
        id:"#txtFechaSCT_Cas",
        descripcion:"FECHA"
    }];
    var mensaje = evaluarCamposVacios(componentes);
    if(isNotVacio(mensaje)){
        setMensaje("#mensajeSCT_Cas","CAMPOS FALTANTES: "+mensaje,MSG.FRACASO);
        return true;
    }
    return false;
}

function obtenerSeguimientoCargaTrabajoSCT_Cas(){
    var idProvincia = $("#txtIdProvinciaSCT_Cas").val();
    var idDistrito = $("#txtIdDistritoSCT_Cas").val();
    var idAreaT = $("#txtIdAreaSCT_Cas").val();
    var idTipoAccion = $("#txtIdAcionSCT_Cas").val();
    var fecha = $("#txtFechaSCT_Cas").val();
    ajaxGeneral("obtenerSeguimientoCargaTrabajo.htm", {
        idProvincia: idProvincia,
        idDistrito: idDistrito,
        idAreaT: idAreaT,
        idTipoAccion: idTipoAccion,
        fecha: fecha
    },
    function() {
        setMensaje("#mensajeSCT_Cas", "BUSCANDO INFORMACI\xD3N. ESPERE POR FAVOR ...", MSG.INFO);
        $("#tbSeguimientoCargaTrabajoSCT_Cas").clearGridData();
        adcoui("#btnBuscarSCT_Cas",false);
        setCajasHiddenSCT_Cas();
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    setMensaje("#mensajeSCT_Cas", mensaje, MSG.INFO2);                    
                    llenarTablaSeguimientoCargaTrabajoSCT_Cas(JSON.parse(data));
                }, function(mensaje) {
                    setMensaje("#mensajeSCT_Cas", mensaje, MSG.FRACASO);
                }, function(mensaje) {
                    setMensaje("#mensajeSCT_Cas", mensaje, MSG.EXCEPTION);                        
        });
    }, function() {
    }, function() {
        adcoui("#btnBuscarSCT_Cas", true);
    });    
}

function obtenerAccionesPorAreaCST_Cas(idArea){
    var listaAccionesTmp = listasTO.listaAcciones;
    var listaAcciones= new Array();
    for(var i in listaAccionesTmp){ 
        if(listaAccionesTmp[i].idSis.toString()===idArea){
            var obj = new Object();;
            obj.id=listaAccionesTmp[i].id;
            obj.descripcion=decodificaHtml(listaAccionesTmp[i].descripcion);
            listaAcciones.push(obj);
        }
    }
    cargaDataAutoComp(listaAcciones, "#txtIdAcionSCT_Cas", "#txtDescAccionSCT_Cas", "#txtFechaSCT_Cas");
}

function cargarDetalleSeguimientoCargaTrabajoCST_Cas(rowid, iCol, content){
    if(iCol>2 && content>0){
        var detSeg = $("#tbSeguimientoCargaTrabajoSCT_Cas").getRowData(rowid);
        var idProvincia = detSeg.idProvincia;
        var idDistrito = detSeg.idDistrito;
        var idCiclo = detSeg.idCiclo;
        var title = "";
        switch (iCol){
            case 3:
                title = "DETALLES DE ACCIONES EJECUTADAS";
                break;
            case 4:
                title = "DETALLES DE ACCIONES NO EJECUTADAS";
                break;
            case 5:
                title = "DETALLES DE ACCIONES REPORTADAS";
                break;
            case 6:
                title = "DETALLES DE ACCIONES NO REPORTADAS";
                break;
            case 7:
                title = "DETALLES DE ACCIONES ENVIADAS";
                break;
            case 8:
                title = "DETALLES DE ACCIONES NO ENVIADAS";
                break;
            case 9:
                title = "DETALLES DE ACCIONES ANULADAS";
                break;
            case 10:
                title = "DETALLES DE TODAS LAS ACCIONES";
                break;
        }
        cargaDinamicoComercial($("#idFlujoSCT_Cas").val(),"detallar", "#divSegumientoCargaTrabajoSCT_Cas", {
            title: title,
            idProvinciaBusq: $("#txtHIdProvinciaBusqSCT_Cas").val(),
            idDistritoBusq: $("#txtHIdDistritoBusqSCT_Cas").val(),
            idProvincia: idProvincia,
            descProvincia: detSeg.descProvincia,
            idDistrito: idDistrito,
            descDistrito: detSeg.descDistrito,
            idCiclo: idCiclo,
            idArea: $("#txtHIdAreaSCT_Cas").val(),
            descArea: $("#txtHDescAreaSCT_Cas").val(),
            idAccion: $("#txtHIdAccionSCT_Cas").val(),
            descAccion: $("#txtHDescAccionSCT_Cas").val(),
            fecha: $("#txtHFechaSCT_Cas").val(),
            numAcciones: content,
            idFiltroSeguimiento: iCol
        });
    }else{
        if(content === '0')setMensaje("#mensajeSCT_Cas", "NO EXISTEN DETALLES PARA MOSTRAR", MSG.FRACASO);
    }    
}

function setCajasHiddenSCT_Cas(){
    $("#txtHIdProvinciaBusqSCT_Cas").val($("#txtIdProvinciaSCT_Cas").val());
    $("#txtHIdDistritoBusqSCT_Cas").val($("#txtIdDistritoSCT_Cas").val());
    $("#txtHIdAreaSCT_Cas").val($("#txtIdAreaSCT_Cas").val());
    $("#txtHDescAreaSCT_Cas").val($("#txtDescAreaSCT_Cas").val());
    $("#txtHIdAccionSCT_Cas").val($("#txtIdAcionSCT_Cas").val());
    $("#txtHDescAccionSCT_Cas").val($("#txtDescAccionSCT_Cas").val());
    $("#txtHFechaSCT_Cas").val($("#txtFechaSCT_Cas").val());
}

function buscarAutoSegumientoCargaTrabajoSCT_Cas(){
    var idAreaBusq = $("#txtHIdAreaSCT_Cas").val();
    var fechaBusq = $("#txtHFechaSCT_Cas").val();
    if(idAreaBusq!==null && idAreaBusq!==undefined && idAreaBusq!=='' && fechaBusq!==null && fechaBusq!==undefined && fechaBusq!==''){
        if(usuarioProvincia!==null && usuarioProvincia!==undefined && usuarioProvincia==='0'){
            asignarValorAC("#txtIdProvinciaSCT_Cas", "#txtDescProvinciaSCT_Cas", $("#txtHIdProvinciaBusqSCT_Cas").val(), function(idProvincia){
                obtenerDistritos(idProvincia, usuarioDistrito, "#txtIdDistritoSCT_Cas", "#txtDescDistritoSCT_Cas", "#txtIdAreaSCT_Cas", null, true, null, function(){
                    if(usuarioDistrito!==null && usuarioDistrito!==undefined && usuarioDistrito==='0'){
                        asignarDistritoAutoSCT_Cas();
                    }
                });
            });
        }        
        asignarValorAC("#txtIdAreaSCT_Cas", "#txtDescAreaSCT_Cas", idAreaBusq, function(idAreaT){
            obtenerAccionesPorAreaCST_Cas(idAreaT);
        });
        asignarValorAC("#txtIdAcionSCT_Cas", "#txtDescAccionSCT_Cas", $("#txtHIdAccionSCT_Cas").val());
        $("#txtFechaSCT_Cas").val(fechaBusq);                
    }    
}

function asignarDistritoAutoSCT_Cas(){
    asignarValorAC("#txtIdDistritoSCT_Cas", "#txtDescDistritoSCT_Cas", $("#txtHIdDistritoBusqSCT_Cas").val());
    $("#btnBuscarSCT_Cas").click();
}