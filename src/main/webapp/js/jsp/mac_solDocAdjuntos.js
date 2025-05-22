var tablaSDA_Mac = "#tablaSDA_Mac";
var ptablaSDA_Mac = "#ptablaSDA_Mac";
var daSDA_Mac = [];
var estadoSolicitud;
var faltaDocumentos=false;
function crearComponentesSDA_Mac (fecha){
    crearTablaSDA_Mac(fecha);
    $("#btnBuscarSDA_Mac").button();
    $("#btnAceptarSDA_Mac").button();
    $("#btnNuevoSDA_Mac").button();
    $("#btnCancelarSDA_Mac").button();
    $("#btnConfirmarSolSDA_Mac").button();
    estilizaBoton("#btnBuscarSDA_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarSDA_Mac", BTN.GUARDAR);        
    estilizaBoton("#btnCancelarSDA_Mac", BTN.CANCELAR);
    estilizaBoton("#btnNuevoSDA_Mac", BTN.NUEVO);
    estilizaBoton("#btnConfirmarSolSDA_Mac", BTN.SIGUIENTE);
    
    crearDialogMensajeConfirmacion("#dialog-confirmacionSDA_Mac", null,
        function(){
            guardaDocumentosSDA_Mac();
        },
        null,
        "&#191; Seguro que desea actualizar ?");
    crearDialogMensajeConfirmacion("#dialog-cerrarSDA_Mac", null,
        function(){
            cerrarPestania();
        },
        null,
        "&#191; Seguro que desea cerrar ?");
}

function getDataPostSDA_Mac(){
    var docsObligatorios = [];
    for(var i in daSDA_Mac){
        docsObligatorios[i] = daSDA_Mac[i].idDato;
    }
    var dataToSendDA_Mac = getDataToSendDA_Mac(tablaSDA_Mac, docsObligatorios);
    var data = {
        numSolicitud :$("#txtNumSolSDA_Mac").html(),
        listaDatosAdjuntosSolicitud: dataToSendDA_Mac
    };
    
    return data;
}

function verificarDocAdjSDA_Mac(){
    var docsObligatorios = [];
    for(var i in daSDA_Mac){
        docsObligatorios[i] = daSDA_Mac[i].idDato;
    }
    var dataToSendDA_Mac = getDataToSendDA_Mac(tablaSDA_Mac, docsObligatorios);
    var ok = "\u00BFDESEA ACTUALIZAR LOS DATOS ADJUNTOS?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+"</span></strong></p>";
    var faltantes = 0;
    var mdf =""; 
    var docuPropiedadPredio=0;
    for(var j in dataToSendDA_Mac){
        if(dataToSendDA_Mac[j].idDato==1||dataToSendDA_Mac[j].idDato==3||dataToSendDA_Mac[j].idDato==4||dataToSendDA_Mac[j].idDato==50){
            if(dataToSendDA_Mac[j].flagRecibido){
               docuPropiedadPredio++; 
            }
        }
        else if(dataToSendDA_Mac[j].flagRecibido ===false){
            faltantes++;
        }
    }
    if(docuPropiedadPredio==0){
         mdf = "<span class='lbFracaso'>FALTA RECEPCIONAR DOCUMENTO QUE ACREDITE LA PROPIEDAD DEL PREDIO Y "+faltantes+" DOCUMENTOS OBLIGATORIOS<span>";
        msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+", <br/>"+mdf+"<br/></span></strong></p>";
        faltaDocumentos=true;
    }
    else if(faltantes>0){
        mdf = "<span class='lbFracaso'>FALTA RECEPCIONAR "+faltantes+" DOCUMENTOS OBLIGATORIOS<span>";
        msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+", <br/>"+mdf+"<br/></span></strong></p>";
        faltaDocumentos=true;
    }else {
        faltaDocumentos=false;
    };
    
    $("#dialog-confirmacionSDA_Mac").dialog("open");
    $("#dialog-confirmacionSDA_Mac").html(msj);
}

function asignaEventosSDA_Mac(){
    saltoSiguiente("#txtNumSolicitudSDA_Mac", "#btnBuscarSDA_Mac");
    $("#btnBuscarSDA_Mac").click(function(){
        var numSolicitud = $("#txtNumSolicitudSDA_Mac").val();
        reiniciarSDA_Mac();
        if(numSolicitud.length==0){
            $("#mensajeSDA_Mac").html("<span class='lbFracaso'> INGRESE N&Uacute;MERO DE SOLICITUD</span>");
            $("#txtNumSolicitudSDA_Mac").focus();
        }else{
            buscaDocumentosSDA_Mac(numSolicitud);
        }
    });
   
    $("#btnNuevoSDA_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoSDA_Mac").val(), "recargar", "#divPadreSDA_Mac", {});
    });
    $("#btnAceptarSDA_Mac").click(function(){
        verificarDocAdjSDA_Mac();
    });
    $("#btnCancelarSDA_Mac").click(function(){
        $("#dialog-cerrarSDA_Mac").dialog("open");
    });
    
    $("#btnConfirmarSolSDA_Mac").click(function(){
        var numsol = $("#txtNumSolSDA_Mac").html();
        globalSolicitudConfirmar=numsol;
        var pestania = "CONFIRMACI\xd3N SOLICITUD SERVICIO";
        if(!crearTabNuevo('accionConfirmacionSolicitudServicio',pestania,AREA.MAC)){
            var arr= $("a:contains('"+pestania+"')");
            if(arr!==undefined && arr!==null && arr.length!==0){
                $("#txtNumSolicitudCSS_Mac").val(numsol);
                setTimeout(function(){
                    $("#btnBuscarCSS_Mac").click();
                },T_SMALL);
                $(arr[0]).click();
            }
        }
    });
}

function iniciaSDA_Mac(){
    $("#txtNumSolicitudSDA_Mac").focus();
    adcoui("#btnAceptarSDA_Mac", false);
    adcoui("#btnConfirmarSolSDA_Mac", false);
}

function reiniciarSDA_Mac(){
    $("#txtNumSolSDA_Mac").html("");
    $("#txtEstadoSolSDA_Mac").html("");
    $("#txtServicioSDA_Mac").html("");
    $("#txtNumSolicitudSDA_Mac").val("");
    daSDA_Mac = [];
    setMensaje("#mensajeSDA_Mac", "INGRESE N&Uacute;MERO DE SOLICITUD", 1);
    var dataTabla = $(tablaSDA_Mac).getGridParam("data");
    for(var i in dataTabla){
        $(tablaSDA_Mac).setCell(dataTabla[i].idDato,'2','','',{
            'bgcolor':'transparent'
        });
    }
    adcoui("#btnAceptarSDA_Mac", false);
    adcoui("#btnConfirmarSolSDA_Mac", false);
    $("#tablaSDA_Mac").resetSelection();
}

function inicializar_mac_solDocAdjuntos(fecha){
    crearComponentesSDA_Mac(fecha);
    asignaEventosSDA_Mac();
    iniciaSDA_Mac();
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudSDA_Mac",
        btn:"#btnBuscarSDA_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
}

function crearTablaSDA_Mac(fecha){
    var lastSel;
    var boo=false;
    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        width:'600',
        rowNum: 60,
        rowList: [60],  
        //rowList: [20,40],    
        colNames:['Id','Descripci&oacute;n','(*)N&uacute;mero','bN&uacute;mero','Lugar','bLugar','Fecha','bFecha'],
        colModel:[
        {
            name:'idDato',
            index:'idDato',
            width:1,
            align:'center',
            sorttype:"int",
            hidden:false,
            key:true
        },{
            name:'descripcionDato',
            index:'descripcionDato',
            width:16,
            sortable:false,
            align:'justify'
        },{
            name:'numero',
            index:'numero',
            width:4,
            align:'left',
            hidden:true,
            sortable:false,
            editable:true,
            edittype:'text',
            editoptions: {
                size:13, 
                maxlength: 50, 
                dataInit: function (elem) { 
                    $(elem).addClass('textUpper');
                }
            },
            classes:'textUpper'
        },{
            name:'bnumero',
            index:'bnumero',
            width:8,
            hidden:true
        },{
            name:'lugar',
            index:'lugar',
            width:6,
            align:'left',
            hidden:true,
            sortable:false,
            editable:true,
            edittype:'text',
            editoptions: {
                size:20, 
                maxlength: 500,
                dataInit: function (elem) {
                    $(elem).addClass('textUpper');
                }
            },
            classes:'textUpper'
        },{
            name:'blugar',
            index:'blugar',
            width:16,
            hidden:true
        },{
            name:'fecha',
            index:'fecha',
            width:3,
            hidden:true,
            align:'center',
            sortable:false,
            editable:true,
            edittype:'text', 
            editoptions: {
                size:9,
                readonly:'',
                maxlength: 500,
                dataInit: function (elem) {
                    $(elem).datepicker({
                        firstDay: 1, 
                        maxDate: fecha
                    });
                }
            },
            classes:'textUpper'
        },{
            name:'bfecha',
            index:'bfecha',
            width:16,
            hidden:true
        }],
        multiselect:true,
        onSelectRow: function(id,status){
            if(!status){
                for(var j in daSDA_Mac){
                    if(daSDA_Mac[j].flagRecibido==true){
                        if(daSDA_Mac[j].idDato == id){
                            $(tablaSDA_Mac).setSelection(daSDA_Mac[j].idDato, false);
                        }
                    }
                }
            }
        },
        viewrecords: true,
        caption:'DOCUMENTOS QUE ADJUNTA EL SOLICITANTE',
        pager: ptablaSDA_Mac,
        sortname: 'id'
    };    
    tableToGrid(tablaSDA_Mac, opciones);
    $(tablaSDA_Mac).trigger('reloadGrid');
}


function buscaDocumentosSDA_Mac(numSolicitud){
    var exito = false;
    ajaxGeneral("buscaDocumentosAdjuntosSolicitud.htm",{
        numSolicitud: numSolicitud
    },function(){
        setMensaje("#mensajeSDA_Mac","BUSCANDO...",1);
        adcoui("#btnBuscarSDA_Mac", false);
        $("#txtDocOtrosSDA_Mac").val("");
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeSDA_Mac").html(mensaje);
            var data = JSON.parse(datare);
            llenarDatosSDA_Mac(data);
            exito = true;
        },function(mensaje){
            $("#mensajeSDA_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeSDA_Mac").html(mensaje);
        });  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeSDA_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarSDA_Mac", true);
        adcoui("#btnAceptarSDA_Mac", exito);
        $("#txtNumSolicitudSDA_Mac").focus();
    });
}

function llenarDatosSDA_Mac(data){
    $("#txtNumSolSDA_Mac").html(data.numSolicitud);
    $("#txtServicioSDA_Mac").html(data.serviciosSolicitados);
    $("#txtEstadoSolSDA_Mac").html(data.estadoSolicitud.descripcion);
    var dataDA = data.listaDatosAdjuntosSolicitud;
//    var dataTabla = $(tablaSDA_Mac).getGridParam('data');
    daSDA_Mac = dataDA;
    estadoSolicitud=data.estadoSolicitud.id;
        /*fordt:
        for(var i in dataTabla){
            dataTabla[i].numero = "";
            dataTabla[i].bnumero = true;
            dataTabla[i].fecha = "";
            dataTabla[i].bfecha = true;
            dataTabla[i].lugar = "";
            dataTabla[i].blugar = true;   
            for(var j in dataDA){
                
                if(dataTabla[i].idDato == dataDA[j].idDato){
                    if(dataDA[j].lugar.length>0){
                        dataTabla[i].lugar = dataDA[j].lugar;
                        dataTabla[i].blugar = false;    
                    }
                    if(dataDA[j].numero.length>0){
                        dataTabla[i].numero = dataDA[j].numero;
                        dataTabla[i].bnumero = false;
                    }
                    if(dataDA[j].fecha.length>0){
                        dataTabla[i].fecha = dataDA[j].fecha;
                        dataTabla[i].bfecha = false;
                    }                        
                    continue fordt;
                }
            }       
        }     */
//    $(tablaSDA_Mac).setDataJQrid(dataTabla);
    for(var k in dataDA){
        if(dataDA[k].flagRecibido==true){
            $(tablaSDA_Mac).setSelection(dataDA[k].idDato, true);
        }else{
             $(tablaSDA_Mac).setCell(dataDA[k].idDato,'2','','',{
                'bgcolor':'#FFFFAA'
            });
        }
         
        /*if(dataDA[k].lugar.length>0){
            $(tablaSDA_Mac).setCell(dataDA[k].idDato,'4','','',{
                'bgcolor':'#DBDBDB'
            });
        }
        if(dataDA[k].numero.length>0){            
            $(tablaSDA_Mac).setCell(dataDA[k].idDato,'2','','',{
                'bgcolor':'#DBDBDB'
            });
        }
        if(dataDA[k].fecha.length>0){
            $(tablaSDA_Mac).setCell(dataDA[k].idDato,'6','','',{
                'bgcolor':'#DBDBDB'
            });
        }
         */
        /*if(dataDA[k].flagRecibido==true){
            $(tablaSDA_Mac).setSelection(dataDA[k].idDato, false);
            $(tablaSDA_Mac).setCell(dataDA[k].idDato,'2','','',{
                'bgcolor':'#FFEF83'
            });
        }else{
            $(tablaSDA_Mac).setCell(dataDA[k].idDato,'2','','',{
                'bgcolor':'#FFFFAA'
            });
            faltaDocumento = true;
        }     */
    }
}

function guardaDocumentosSDA_Mac(){
    var dataPost = getDataPostSDA_Mac(); 
    var exito = false;
    ajaxGeneral("guardaDocumentosAdjuntosSolicitud.htm",{
        data: JSON.stringify(dataPost)
    },function(){
        setMensaje("#mensajeSDA_Mac", "Guardando ...", 2);
        adcoui("#btnBuscarSDA_Mac", false);
        adcoui("#btnAceptarSDA_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeSDA_Mac").html(mensaje);
            exito = true;
        },function(mensaje){
            $("#mensajeSDA_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeSDA_Mac").html(mensaje);
        });
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeSDA_Mac").html(mensaje);
        $("#btnBuscarSDA_Mac").button("option", "disabled",true);
    },function(){
        adcoui("#btnBuscarSDA_Mac", exito);
        adcoui("#btnAceptarSDA_Mac", exito);
        if(exito ===true){
            if(estadoSolicitud ==4){
                if(faltaDocumentos){
                    setMensaje("#mensajeSDA_Mac", $("#mensajeSDA_Mac span").html()+". PARA CONFIRMAR LA SOLICITUD, DEBE ADJUNTAR TODOS LOS DOCUMENTOS OBLIGATORIOS", 2);
                    adcoui("#btnBuscarSDA_Mac", true);
                    adcoui("#btnAceptarSDA_Mac", true);
                }else{
                    adcoui("#btnBuscarSDA_Mac", false);
                    adcoui("#btnAceptarSDA_Mac", false);
                    adcoui("#btnConfirmarSolSDA_Mac", true);
                }
            }
        }
    });
}