//FUNCIONES AJAX MAIN
var mensajeServicioAsiento = {
    OK: "SERVICIO S&Iacute; CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS",
    NO_OK: "SERVICIO NO CUENTA CON INTERFAZ CONTABLE PARA GENERAR ASIENTOS"
};

function setObligatorioDA_Mac(tablaDA, obligatorio, ids) {
    var lblDocObligatorios = "<strong>DOCUMENTOS OBLIGATORIOS</strong>";
    var lblDocOpcionales = "<strong>DOCUMENTOS OPCIONALES</strong>";
    var arrSel = $(tablaDA).getGridParam('selarrrow');
    if (ids === undefined || ids == null) {
        var docAdjuntos = eval($(tablaDA).getGridParam('data'));
        for (var i in docAdjuntos) {
            docAdjuntos[i].obligatorio = (obligatorio === true) ? 0 : 1;
            docAdjuntos[i].dobligatorio = (obligatorio === true) ? lblDocObligatorios : lblDocOpcionales;
        }
        $(tablaDA).setDataJQrid(docAdjuntos);
    } else {
        for (var j in ids) {
            var data = $(tablaDA).getRowData(ids[j]);
            data.obligatorio = (obligatorio === true) ? 0 : 1;
            data.dobligatorio = (obligatorio === true) ? lblDocObligatorios : lblDocOpcionales;
            $(tablaDA).setRowData(data.idDato, data);
        }
    }

    $(tablaDA).trigger('reloadGrid');
    for (var k in arrSel) {
        $(tablaDA).setSelection(arrSel[k], false);
    }
}

function setObligatoriosDA_Mac_Solicitud_Factibilidad(tablaDA, obligatorio, ids) {   //by papu    
    console.log("setObligatoriosDA => Obligatorio: " + obligatorio + " / ids: " + (ids !=null ? ids.toString() : "nulo"));
    var lblDocObligatorios = "<strong>DOCUMENTOS OBLIGATORIOS PRINCIPALES</strong>";
    var lblDocObligatoriosSec = "<strong>DOCUMENTOS OBLIGATORIOS SECUNDARIOS</strong>";
    var lblDocOpcionales = "<strong>DOCUMENTOS OPCIONALES</strong>";
    var arrSel = $(tablaDA).getGridParam('selarrrow');
    if (ids === undefined || ids == null) {
        var docAdjuntos = eval($(tablaDA).getGridParam('data'));
        for (var i in docAdjuntos) {
            /*if (docAdjuntos[i].idDato == 5) {
                docAdjuntos[i].obligatorio = (obligatorio === true) ? 0 : 1;
                docAdjuntos[i].dobligatorio = (obligatorio === true) ? lblDocObligatorios : lblDocObligatorios;
            } else {  */
                docAdjuntos[i].obligatorio = (obligatorio === true) ? 0 : 1;
                docAdjuntos[i].dobligatorio = (obligatorio === true) ? lblDocObligatoriosSec : lblDocOpcionales;
            //}
        }
        $(tablaDA).setDataJQrid(docAdjuntos);
    } else {
        var docAdjuntos = eval($(tablaDA).getGridParam('data'));
         for (var i in docAdjuntos) {
             for (var j in ids) {
//                 console.log('docAdjuntos[i].idDato='+docAdjuntos[i].idDato+ ', ids[j]='+ids[j]);
                 if(ids[j]==docAdjuntos[i].idDato && docAdjuntos[i].idDato != 5){
                 //if(ids[j]==docAdjuntos[i].idDato && ids[j] != 5){                    
                    console.log("aa");
                    var data = docAdjuntos[i];
                    data.obligatorio = (obligatorio === true) ? 0 : 1;
                    data.dobligatorio = (obligatorio === true) ? lblDocObligatoriosSec : lblDocOpcionales;
                    $(tablaDA).setRowData(data.idDato, data);
                    break;
                 //}if(docAdjuntos[i].idDato == 5){
                 }if(ids[j] == docAdjuntos[i].idDato && docAdjuntos[i].idDato == 5){
                     console.log("bb");
                     docAdjuntos[i].obligatorio = (obligatorio === true) ? 0 : 1;
                     docAdjuntos[i].dobligatorio = (obligatorio === true) ? lblDocObligatorios : lblDocObligatorios;
                 }
            }
         }
    }
    $(tablaDA).trigger('reloadGrid');
    for (var k in arrSel) {
        $(tablaDA).setSelection(arrSel[k], false);
    }
}


function verificarAsientoActividad_Mac(options) {
    var servicioValidacionRespuesta =
            {numServicio: options.numServicio,
                resultado: false
            };
    ajaxGeneral("validarAsientoDeServicio.htm", {
        numServicio: options.numServicio
    }, function() {
        setMensaje(options.caption, "VALIDANDO ASIENTOS...", MSG.INFO);
    }, function(datare) {
        ejecutarSuccessDefault(datare,
                function(mensaje, datar) {
                    setMensaje(options.caption, mensaje, MSG.INFO2);
                    servicioValidacionRespuesta.resultado = true;
                    options.exito();
                },
                function(mensaje) {
                    setMensaje(options.caption, mensaje, MSG.FRACASO);
                    options.error();
                },
                function(mensaje) {
                    setMensaje(options.caption, mensaje, MSG.FRACASO);
                    options.error();
                });
    }, function(a, b, errorThrow) {
        setMensaje(options.caption, errorThrow, MSG.EXCEPTION);
        options.error();
    }, function() {
        options.complete(servicioValidacionRespuesta);
    }, false);
}

function reiniciarTablaDA_Mac(tablaDA) {
    console.log("reiniciarTablaDA_Mac");
    setObligatoriosDA_Mac_Solicitud_Factibilidad(tablaDA, false, null);
    var docAdjuntos = eval($(tablaDA).getGridParam('data'));
    for (var i in docAdjuntos) {
        docAdjuntos[i].obligatorio = 1;
        docAdjuntos[i].numero = '';
        docAdjuntos[i].fecha = '';
        docAdjuntos[i].lugar = '';
        docAdjuntos[i].especifiqueDato='';
    }
    $(tablaDA).setDataJQrid(docAdjuntos);
    $(tablaDA).trigger('reloadGrid');
}

function estanDAObligatoriosEnTablaDA_Mac(tablaDA, docsObligatorios) {
    var docsFaltantes = [];
    var docsTabla = $(tablaDA).getGridParam('data');
    var docsTablaOb = [];
    for (var k in docsTabla) {
        if (docsTabla[k].obligatorio === 0) {
            docsTablaOb.push(docsTabla[k].idDato);
        }

    }
    dob:
            for (var i in docsObligatorios) {
        for (var j in docsTablaOb) {
            if (docsObligatorios[i] == docsTablaOb[j]) {
                continue dob;
            }
        }
        docsFaltantes.push(docsObligatorios[i]);
    }

    if (docsFaltantes.length > 0) {
        return false;
    }
    return true;
}

function getSelDocAdjFaltantesDA_Mac(tablaDA, docsObligatorios) {
    var docsFaltantes = [];
    var arrSel = $(tablaDA).getGridParam('selarrrow');
    //docsObligatorios.push(5);
    dob:
            for (var i in docsObligatorios) {
        for (var j in arrSel) {
            if (docsObligatorios[i] == arrSel[j]) {
                continue dob;
            }
        }
        docsFaltantes.push(docsObligatorios[i]);
    }
    return docsFaltantes;
}

function getSelDocAdjFaltantesSSCT_Mac(tablaDA, docsObligatorios) {
    var docsFaltantes = [];
    var arrSel = $(tablaDA).getGridParam('selarrrow');
    dob:
            for (var i in docsObligatorios) {
        for (var j in arrSel) {
            if (docsObligatorios[i] == arrSel[j]) {
                continue dob;
            }
        }
        docsFaltantes.push(docsObligatorios[i]);
    }
    return docsFaltantes;
}

function getDocAdjFaltantesDA_Mac1(tablaDA, docsObligatorios) {
    var docsFaltantes = [];
    var docsConContenido = getDataFromConContDA_Mac(tablaDA);
    dob:
            for (var i in docsObligatorios) {
        for (var j in docsConContenido) {
            if (docsObligatorios[i] == docsConContenido[j].idDato) {
                continue dob;
            }
        }
        docsFaltantes.push(docsObligatorios[i]);
    }
    return docsFaltantes;
}

function getDocAdjFaltantesDA_Mac(tablaDA, docsObligatorios) {
    var docsFaltantes = [];
    var docsConContenido = getDataFromConContDA_Mac(tablaDA);
    dob:
            for (var i in docsObligatorios) {
        for (var j in docsConContenido) {
            if (docsObligatorios[i] == docsConContenido[j].idDato) {
                continue dob;
            }
        }
        docsFaltantes.push(docsObligatorios[i]);
    }
    return docsFaltantes;
}

function getDocAdjFaltantesNumeroDA_Mac(tablaDA) {
    var dataConContenido = getDataFromConContDA_Mac(tablaDA);
    var dataNumFaltantes = [];
    for (var i in dataConContenido) {
        var numero = dataConContenido[i].numero;
        if (numero.trim().length == 0) {
            dataNumFaltantes.push(dataConContenido[i]);
        }
    }
    return dataNumFaltantes;
}

//function getDataFromConContDA_Mac(tablaDA){
//    var objDat = []; 
//    var docAdjuntos = eval($(tablaDA).getGridParam('data'));    
//    var arrSel = $(tablaDA).getGridParam('selarrrow');
//    $("#jqg_tablaDocAdjISS_Mac_"+docAdjuntos[i].idDato).prop("checked")
//    for(var i in docAdjuntos){   
//        
//        var rec = false;
//        for(var k in arrSel){
//            if(docAdjuntos.idDato == arrSel[k]){
//                rec = true;
//            }
//        }
//        var obj = {
//            idDato:docAdjuntos[i].idDato,
//            numero: null,//docAdjuntos[i].numero.toUpperCase(),
//            lugar:null, //docAdjuntos[i].lugar.toUpperCase(),
//            fecha:null, //docAdjuntos[i].fecha,
//            flagRecibido:rec
//        }
//        objDat.push(obj);            
//    }
//    return objDat;        
//}
function getDataToSendDA_Mac(tabla, docsObligatorios) {
    var docsFaltante = getSelDocAdjFaltantesDA_Mac(tabla, docsObligatorios);
    var solicitados = $(tabla).getGridParam('selarrrow');
    var dato=$(tabla).getGridParam('data');
    var objDat = [];
    for (var i in solicitados) {
        for(var j in dato){
            if(solicitados[i]==dato[j]['idDato']){
        var obj = {
            idDato: solicitados[i],
            numero: null, //docAdjuntos[i].numero.toUpperCase(),
            lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
            fecha: null, //docAdjuntos[i].fecha,
                flagRecibido: true,
                especifiqueDato:dato[j]['especifiqueDato']
                };
                objDat.push(obj);   
            }
        }  
    }
    
    for (var k in docsFaltante) {
                var objr = {
                    idDato: docsFaltante[k],
                    numero: null, //docAdjuntos[i].numero.toUpperCase(),
                    lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
                    fecha: null, //docAdjuntos[i].fecha,
                    flagRecibido: false 
                };
               objDat.push(objr);      
    }
    return objDat;
}

function getDataToSendSSCT_Mac(tabla, docsObligatorios) {
    var docsFaltante = getSelDocAdjFaltantesSSCT_Mac(tabla, docsObligatorios);
    var solicitados = $(tabla).getGridParam('selarrrow');
    var dato=$(tabla).getGridParam('data');
    var objDat = [];
    for (var i in solicitados) {
        for(var j in dato){
            if(solicitados[i]==dato[j]['idDato']){
        var obj = {
            idDato: solicitados[i],
            numero: null, //docAdjuntos[i].numero.toUpperCase(),
            lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
            fecha: null, //docAdjuntos[i].fecha,
                flagRecibido: true,
                especifiqueDato:dato[j]['especifiqueDato']
                };
                objDat.push(obj);   
            }
        }  
    }
    
    for (var k in docsFaltante) {
                var objr = {
                    idDato: docsFaltante[k],
                    numero: null, //docAdjuntos[i].numero.toUpperCase(),
                    lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
                    fecha: null, //docAdjuntos[i].fecha,
                    flagRecibido: false 
                };
               objDat.push(objr);      
    }
    return objDat;
}

function getDataToSendDA_Mac_old(tabla, docsObligatorios) {
    var docsFaltante = getSelDocAdjFaltantesDA_Mac(tabla, docsObligatorios);
    var solicitados = $(tabla).getGridParam('selarrrow');
    var objDat = [];
    for (var i in solicitados) {
        var obj = {
            idDato: solicitados[i],
            numero: null, //docAdjuntos[i].numero.toUpperCase(),
            lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
            fecha: null, //docAdjuntos[i].fecha,
            flagRecibido: true
        };
        objDat.push(obj);
    }

    for (var k in docsFaltante) {
        var objr = {
            idDato: docsFaltante[k],
            numero: null, //docAdjuntos[i].numero.toUpperCase(),
            lugar: null, //docAdjuntos[i].lugar.toUpperCase(),
            fecha: null, //docAdjuntos[i].fecha,
            flagRecibido: false
        };
        objDat.push(objr);
    }
    return objDat;
}

function importeConIGVMenosIGV(importe, igv) {
    igv = Number(igv);
    return Number(redondea(importe / (1 + igv), 2));
}

function crearTablaDuplicados_Mac(tabla) {
    var c = ['id', 'Duplicados'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            key: true,
            hidden: true,
            align: 'center',
            sortable: false
        }, {
            name: 'duplicado',
            index: 'duplicado',
            width: 300,
            align: 'left',
            sortable: false

        }];
    tableToGrid(tabla, {
        colNames: c,
        colModel: cm,
        width: 300,
        caption: 'Duplicados',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 25,
        rowList: [20],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        align: 'center',
        cmTemplate: {
            title: false
        },
        onSelectRow: function(rowid, status, e) {
            var idInput = $("#listDuplicados_Mac input[value='" + rowid + "']").attr("id");
            if (status && $("#hddOpcionDUP_Mac").val() != rowid.toString()) {
                mdch("#" + idInput, true);
                seleccionarReporteDUP_Mac(rowid);
            }
        }
    });
    var grid = tabla.split("#", tabla.length)[1];
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(tabla).trigger('reloadGrid');
    $.addBtnImprimir(tabla);
}
//DIBUJA TABLA QUE CONTIENE LOS DOCUMENTOS ADJUNTOS QUE DESEA ANEXAR A UN DOCUMENTO
//idTabla: ID DE LA TABLA A DIBUJAR
//opcionesTabla: PROPIEDADES DE LA TABLA A DIBUJAR
function crearTablaDocumentosAdjuntosDup_Mac(idDiv, idTabla, listDocAdjuntos, functionSelecRow) {
    var grid = idTabla.split("#", idTabla.length)[1];
    $(idDiv).html("<table id='" + grid + "'></table><div id='p" + grid + "'></div>");
    var c = ['id', 'Documentos Adjuntos', 'flagAdjunto'];
    var cm = [
        {
            name: 'id',
            index: 'id',
            key: true,
            hidden: true,
            align: 'center',
            sortable: false,
            sorttype: 'int'
        }, {
            name: 'docAdjunto',
            index: 'docAdjunto',
            width: 300,
            align: 'left',
            sortable: false,
            editable: true
        }, {
            name: 'flagAdjunto',
            index: 'flagAdjunto',
            hidden: true,
            sorttype: 'boolean'
        }];
    $(idTabla).jqGrid({
        data: listDocAdjuntos,
        colNames: c,
        colModel: cm,
        width: 300,
        caption: 'DOCUMENTOS ADJUNTOS',
        height: 'auto',
        datatype: 'local',
        url: 'clientArray',
        cellsubmit: 'clientArray',
        rowNum: 16,
        rowList: [16],
        viewrecords: true,
        viewGrid: true,
        hidegrid: false,
        align: 'center',
        multiselect: true,
        cmTemplate: {
            title: false
        },
        onSelectRow: function(id, status) {
            $(idTabla).setCell(id, 'flagAdjunto', status);
        },
        onSelectAll: function(aRowids, status) {
            var list = $(idTabla).getCol('id');
            for (var i in list) {
                $(idTabla).setCell(list[i], 'flagAdjunto', status);
            }
        }
    });
    $("#gview_" + grid + " > .ui-jqgrid-titlebar").hide();
    $(idTabla).trigger('reloadGrid');
}