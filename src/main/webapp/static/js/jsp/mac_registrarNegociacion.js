var tablaNego_Mac = "#listNego_Mac";
var editarTablaNego_Mac = false;
var recibosNotaNego_Mac = [];
var hayResolucion=false;
var idTipoOperacionNegociacion;
var tipoDocumentoReclamo = 1;
var tipoDocumentoReconsideracion = 2;
var tipoDocumento;

function inicializar_mac_registrarNegociacion(listas){
    crearComponentesNego_Mac(listas);
    asignarEventosNego_Mac();
    iniciarNego_Mac();
    editarTablaNego_Mac = true;
    
    buscaEscogeDocumento({
        input:"#txtNumReclamoNego_Mac",
        btn:"#btnBuscarReclamoNego_Mac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    
    $("#txtNumReclamoNego_Mac").focus();
}

function cargar(){
    //estilizaBoton("#btnAddNegRes_Mac",BTN.GUARDAR);
    $("#btnAddNegRes_Mac").button();
    $("#btnAddNegRes_Mac").click(function(){
        agregarTabla();
    });    
}

function agregarTabla(){
    
    var articulo = $("#txtArticuloNegRes_Mac").val();
    var descripcion = $("#txtDescNegRes_Mac").val().toUpperCase();
    
    if(articulo.length === 0){
        setMensaje("#mensajeNego_Mac","INGRESE ARTICULO",3);
        $("#txtArticuloNegRes_Mac").focus();
        return;
    }
    if(descripcion.length === 0){
        setMensaje("#mensajeNego_Mac","INGRESE DESCRIPCI\xd3N",3);
        $("#txtDescNegRes_Mac").focus();
        return;
    }
    
    var data = $("#tablaResolucionNegociacion").getGridParam('data');
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delDescripcionRN_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id: nextIndex,
        articulo:articulo,
        descripcion:descripcion,
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#tablaResolucionNegociacion").setDataJQrid(data);
    $("#txtArticuloNegRes_Mac").val("");
    $("#txtDescNegRes_Mac").val("");
    $("#txtArticuloNegRes_Mac").focus();
//DesHabBtnGuardar(nextIndex, "btnRegistrarNego_Mac");
}

function delDescripcionRN_Mac(id){
    $("#tablaResolucionNegociacion").delRowData(id);
    $("#tablaResolucionNegociacion").trigger('reloadGrid');
    $("#txtArticuloNegRes_Mac").focus();
//DesHabBtnGuardar(id, "btnRegistrarNego_Mac");
}

function DesHabBtnGuardar(filas, boton){
    if(filas<=1){
        $("#"+boton).button("option","disabled",true);
    }
    else{
        $("#"+boton).button("option","disabled",false);
    }
}

function crearComponentesNego_Mac(listas){
    $("#tabsNego_Mac").crearTabs({
        selects:[{
            index:1,
            input:"#txtPropuestaEPSNego_Mac"
        }]
    });
    //$("#btnBuscarClienteSoliNego_Mac").button();
    $("#btnAgregarPrbNego_Mac").button();
    $("#btnBuscarReclamoNego_Mac").button();
    $("#btnRecargarNego_Mac").button();
    $("#btnRegistrarNego_Mac").button();
    $("#btnImprimirFormato8Nego_Mac").button();
    
    //estilizaBoton("#btnBuscarClienteSoliNego_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarReclamoNego_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAgregarPrbNego_Mac", BTN.AGREGAR);
    estilizaBoton("#btnRecargarNego_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarNego_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirFormato8Nego_Mac", BTN.IMPRIMIR);
    
    saltoSiguiente("#txtPropuestaEPSNego_Mac", "#txtPropuestaReclamanteNego_Mac");
    saltoSiguiente("#txtPropuestaReclamanteNego_Mac", "#txtPuntosDeAcuerdoNego_Mac");
    saltoSiguiente("#txtPuntosDeAcuerdoNego_Mac", "#txtPuntosDesacuerdoNego_Mac");
    saltoSiguiente("#txtPuntosDesacuerdoNego_Mac", "#txtObservacionesNego_Mac");
    saltoSiguiente("#txtObservacionesNego_Mac", "#chkSubsisteReclamoNego_Mac");
    saltoSiguiente("#txtArticuloNegRes_Mac", "#txtDescNegRes_Mac");
        
    crearTablaNego_Mac();
    crearTablaNotaNego_Mac();
    
    //    clickComponentesNego_Mac(listas.tipoReclamoComercialRF,listas.tipoReclamoComercialNRF);
    
    //    limitarCajaTexto("#txtPruebaNego_Mac", 512);
    //    limitarCajaTexto("#txtFundamentoNego_Mac", 2048);
    limitarCajaTexto("#txtPropuestaEPSNego_Mac",10240);
    limitarCajaTexto("#txtPropuestaReclamanteNego_Mac",10240);
    limitarCajaTexto("#txtPuntosDeAcuerdoNego_Mac",5120);
    limitarCajaTexto("#txtPuntosDesacuerdoNego_Mac",5120);
    limitarCajaTexto("#txtObservacionesNego_Mac",10240);
    
    crearDialogMensajeConfirmacion("#dialog-registrarNegociacionNego_Mac", null,function(){
        registrarNego_Mac();
        $("#dialog-registrarNegociacionNego_Mac").dialog("close");
    },null,"&#191; DESEA " + (idTipoOperacionNegociacion = TIPO_OPERACION_NEGOCIACION.REGISTRO ? "REGISTRAR" : "EDITAR") + " NEGOCIACION?");
    
    
    crearDialogMensajeConfirmacion("#dialog-detalleReciboNego_Mac", function(){
        var idCorrRecFac = $("#txtHIdCorrRecFacNego_Mac").val();
        var codigo = $("#txtHCodigoFacNego_Mac").val();
        setMensaje("#mensajeReciboNego_Mac", "BUSCANDO RECIBO "+codigo, 1);
        var flag = false;
        $.each(recibosNotaNego_Mac, function(){
            if(this.idCorrRecFac ==idCorrRecFac){
                var conceptosTemp = [];
                for(var j in this.dataConceptos){
                    conceptosTemp.push(this.dataConceptos[j]);
                }
                llenarTablaConceptosNego_Mac(conceptosTemp);
                setMensaje("#mensajeReciboNego_Mac", "RECIBO "+this.recibo+" ENCONTRADO", MSG.INFO2);
                flag = true;
                return;
            }
        });
        if(flag===false){
            obtenerReciboNego_Mac(idCorrRecFac, codigo);
        }
    },function(){
        var dataConceptos = $("#listDetalleNego_Mac").getGridParam('data');
        var conceptos = [];
        
        $.each(dataConceptos, function(){
            if(this.numServicio != P_TOT && this.numServicio != P_DIF){
                conceptos.push(this);
            }
        });
        var tieneContenidoMixto = contenidoMixtoParaNota(conceptos);
        if(tieneContenidoMixto){
            setMensaje("#mensajeReciboNego_Mac", "LA NOTA NO PUEDE SER MIXTA. DEBE SER DE CR\xC9DITO O D\xC9BITO.", MSG.FRACASO);
            return;
        }else{
            setMensaje("#mensajeNego_Mac", "", MSG.INFO2);
        }
        var recibo = {
            idCorrRecFac : $("#txtHIdCorrRecFacNego_Mac").val(),
            recibo : $("#txtHCodigoFacNego_Mac").val(),
            dataConceptos:conceptos,
            estado : $("#txtHResultadoNotaNego_Mac").val(),
            total : $("#listDetalleNego_Mac").getCell(P_TOT, 'nuevoMonto'),
            totalNota : $("#listDetalleNego_Mac").getCell(P_DIF, 'nuevoMonto')
        };
        var flag = false;            
            rec:
            for(var i in recibosNotaNego_Mac){
                if(recibosNotaNego_Mac[i].idCorrRecFac==recibo.idCorrRecFac){
                    conc:
                    for(var j in recibosNotaNego_Mac[i].dataConceptos){
                        for(var k in recibo.dataConceptos){
                            if(recibosNotaNego_Mac[i].dataConceptos[j].idCorrRecFac == recibo.dataConceptos[k].idCorrRecFac){
                                recibosNotaNego_Mac[i].dataConceptos[j].nuevoMonto = recibo.dataConceptos[k].nuevoMonto;
                                continue conc;
                            }
                        }
                    }
                recibosNotaNego_Mac[i].estado = recibo.estado;
                flag = true;
                break rec;
                }
            }
       
        if(flag===false){
            recibosNotaNego_Mac.push(recibo);
        }
        $(tablaNego_Mac).setCell(recibo.idCorrRecFac, 'nuevoMonto', recibo.total);
        $(tablaNego_Mac).setCell(recibo.idCorrRecFac, 'montoNota', recibo.totalNota);
        var nuevoMonto = $.trim(recibo.total);   
        var montoFacturado = $('#listNego_Mac').getCell(recibo.idCorrRecFac, 'montoPendiente');   
        if(Number(nuevoMonto) >= Number(montoFacturado))
            setMensaje("#mensajeNego_Mac", "NO SE REBAJ\xd3 EL MONTO A PAGAR DEL RECIBO.", 3);            
        else setMensaje("#mensajeNego_Mac", "", 0);        
        $("#dialog-detalleReciboNego_Mac").dialog('close');
    },function(){
        $("#dialog-detalleReciboNego_Mac").dialog('close');
    },"", 730,400, null, null, false, "IMPORTES DEL RECIBO");
    
    crearDialogMensajeConfirmacion("#dialog-nuevoNegociacionNego_Mac", null,function(){
        iniciarNego_Mac();
        $("#txtNumReclamoNego_Mac").focus();
        $("#dialog-nuevoNegociacionNego_Mac").dialog("close");
    },null,"&#191; DESEA INGRESAR UNA NUEVA NEGOCIACION?");
    
    var listaTipoDoc = listas.listaTipoDoc;
    cargaDataAutoComp(listaTipoDoc, "#txtIdTipoDocSoliNego_Mac", "#txtDescTipoDocSoliNego_Mac","#txtDocSoliNego_Mac");
    
    /*
    cargaDatosCliente(listaTipoDoc, "#txtIdTipoDocSoliNego_Mac","#txtDescTipoDocSoliNego_Mac","#txtDocSoliNego_Mac","#btnBuscarClienteSoliNego_Mac","#mensajeNego_Mac",".clDocCliSoliNego_Mac",".clDatCliSoliNego_Mac",
        function(){
        }, 
        function(cliente,tipoDoc){
            //llenarDatosClienteNego_Mac(cliente, tipoDoc);
        },            
        function(tipoDoc){
            var estado =tipoDoc==2;
            $("#txtNombresSoliNego_Mac").attr("disabled",estado);
            $("#txtApePatSoliNego_Mac").attr("disabled",estado);
            $("#txtApeMatSoliNego_Mac").attr("disabled",estado);
            $("#txtRazSocialSoliNego_Mac").attr("disabled",!estado);
            if(estado){
                $("#txtRazSocialSoliNego_Mac").focus();
            }else{
                $("#txtNombresSoliNego_Mac").focus();
            }         
        },".trPersonaSoliNego_Mac",".trInstitucionSoliNego_Mac");*/
        
    verificarCambiosAC("#txtIdProvinciaNego_Mac", ["#txtDescProvinciaNego_Mac","#txtIdDistritoNego_Mac", "#txtDescDistritoNego_Mac"]);
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listas.listaProvinciasGenCarg,
        usuarioProvincia:listas.usuarioProvincia,
        usuarioDistrito: listas.usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaNego_Mac",
        descCompProvincia : "#txtDescProvinciaNego_Mac",
        idCompDistrito : "#txtIdDistritoNego_Mac",
        descCompDistrito : "#txtDescDistritoNego_Mac",
        idCompSiguiente : "#rdBusquedaXNumReclamoNego_Mac",
        clickIguales : true
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}

function imprimirFormato8Nego_Mac(){
    var numNego = $("#lblNumNegociacionNego_Mac").html();
    if(numNego.length>0) $.download('generarReporteNegociacion.htm','filename=reporte&format=pdf&numNegociacion='+numNego,"btnImprimirFormato8Nego_Mac","mensajeNego_Mac","Imprimiendo formato...","FORMATO IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR");
    else setMensaje("#mensajeNego_Mac", "DEBE REGISTRAR UNA NEGOCIACION", 3);    
}

function llenarDatosClienteNego_Mac(cliente,tipoDoc){
    $("#txtTelCellSoliNego_Mac").val(cliente.celularCliente);
    $("#txtTelFijoSoliNego_Mac").val(cliente.telefonoCliente);
    if(tipoDoc===TIPO_DOCUMENTO.RUC){
        $("#txtRazSocialSoliNego_Mac").val(cliente.nombreCliente);
        $("#txtRazSocialSoliNego_Mac").focus();
    }
    else{
        $("#txtNombresSoliNego_Mac").val(cliente.nombreCliente);
        $("#txtApePatSoliNego_Mac").val(cliente.apellidoPaterno);
        $("#txtApeMatSoliNego_Mac").val(cliente.apellidoMaterno);
        $("#txtIdCompRegNego_Mac").focus();
    }
}

function asignarEventosNego_Mac(){
    seleccionaCheckNeg_Mac();
    saltoSiguiente("#rdBusquedaXNumReclamoNego_Mac", "#rdBusquedaXNumReconsideracionNego_Mac");
    saltoSiguiente("#rdBusquedaXNumReconsideracionNego_Mac", "#txtNumReclamoNego_Mac");
    saltoSiguiente("#txtNumReclamoNego_Mac", "#btnBuscarReclamoNego_Mac",'num');
    saltoSiguiente("#txtPruebaNego_Mac", "#btnAgregarPrbNego_Mac");
    
    $("#rdBusquedaXNumReclamoNego_Mac").click(function(){
        $("#txtNumReclamoNego_Mac").focus();
        buscaEscogeDocumento({
            input:"#txtNumReclamoNego_Mac",
            btn:"#btnBuscarReclamoNego_Mac",
            tipo:TIPO_DOC_BED.RECLAMO
        });
    });
    $("#rdBusquedaXNumReconsideracionNego_Mac").click(function(){
        $("#txtNumReclamoNego_Mac").focus();
        buscaEscogeDocumento({
            input:"#txtNumReclamoNego_Mac",
            btn:"#btnBuscarReclamoNego_Mac",
            tipo:TIPO_DOC_BED.RECONSIDERACION
        }); 
    });
    
    $("#btnRecargarNego_Mac").click(function(){
        $("#dialog-nuevoNegociacionNego_Mac").dialog("open");
    });
    $("#btnRegistrarNego_Mac").click(function(){
        verificarDatosNego_Mac();
    });
    $("#btnAgregarPrbNego_Mac").click(function(){
        agregarPruebaNego_Mac();
    });
    
    $("#btnImprimirFormato8Nego_Mac").click(function(){
        imprimirFormato8Nego_Mac();
    });
    
    $("#btnBuscarReclamoNego_Mac").click(function(){
        iniciarNego_Mac();
        var numReclamo = $("#txtNumReclamoNego_Mac").val();
        if(numReclamo.length===0){
            setMensaje("#mensajeNego_Mac", "CAMPO FALTANTE: NUMERO DE DOCUMENTO", 2);
            $("#txtNumReclamoNego_Mac").focus();
            return;
        }
        if($("#rdBusquedaXNumReclamoNego_Mac").attr("checked")){
            buscarReclamoNego_Mac();
            $(".tdOculto").hide();
        }else if($("#rdBusquedaXNumReconsideracionNego_Mac").attr("checked")){
            buscarReconsideracionNego_Mac();
            $(".tdOculto").show();
        }
        $(".clTxtResolucion").attr("disabled", false);
    });
    $("#chkLiberarRecibos_Mac").click(function(){
        if($("#chkLiberarRecibos_Mac").is(":checked"))
            $("#dialog_liberarRecibos").dialog("open");        
    });
    crearDialogMensajeConfirmacion("#dialog_liberarRecibos", null,
    function(){$("#chkLiberarRecibos_Mac").attr("checked",true)},
    function(){$("#chkLiberarRecibos_Mac").attr("checked",false)},
    "<span class=\u0027lbFraca  so\u0027>REGRESARA AL ESTADO ORIGINAL LOS RECIBOS. INDICAR AL CLIENTE QUE SI NO CANCELA LOS PENDIENTES LIBERADOS PODRIA ENTRAR A UN PROGRAMA DE CORTES. &#191;DESEA LIBERAR RECIBOS?</span>");    
    
    $("#chkCargarDatosResolucionAnteriorRes_Mac").click(function(){
        if($("#chkCargarDatosResolucionAnteriorRes_Mac").is(":checked")){
            
            $('#txtVistoNegRes_Mac').val($('#txtHHVistoAntNego_Mac').val());
            $('#txtConsideracionNegRes_Mac').val($('#txtHHConsideracionAntNego_Mac').val());
            $('#txtAnalisisNegRes_Mac').val($('#txtHHAnalisisAntNego_Mac').val());    
            $('#txtResuelveNegRes_Mac').val($('#txtHHResuelveAntNego_Mac').val());  
    
        }else{
            $('#txtVistoNegRes_Mac').val($('#txtHHVistoNego_Mac').val());
            $('#txtConsideracionNegRes_Mac').val($('#txtHHConsideracionNego_Mac').val());
            $('#txtAnalisisNegRes_Mac').val($('#txtHHAnalisisNego_Mac').val());    
            $('#txtResuelveNegRes_Mac').val($('#txtHHResuelveNego_Mac').val());  
        }            
    });
}
function seleccionaCheckNeg_Mac(){
    $("#chkClienteNoPresenteNego_Mac, #chkClienteDesacuerdoTotalNego_Mac, #chkClienteDesacuerdoParcialNego_Mac, #chkReclamoInfundadoNego_Mac, #chkFundadoNego_Mac, #chkInfundadoNego_Mac, #chkClienteAcuerdoNego_Mac, #chkClienteDesacuerdoNego_Mac").click(function(){
        var estadoCliente=["NO ASISTI\xd3","EL CLIENTE EST\xc1 TOTALMENTE EN DESACUERDO","EL CLIENTE EST\xc1 PARCIALMENTE EN DESACUERDO", "EL CLIENTE EST\xc1 DE ACUERDO", "EL CLIENTE EST\xc1 EN DESACUERDO"];
        var resultadoReclamo=["FUNDADO","INFUNDADO"];
        var idInput=$(this).attr('id');
        var variableAReemplazarEnAnalisis= "EL CLIENTE EST\xc1 DE ACUERDO";//"estado_cliente";
        var variableAReemplazarEnArticulos= "FUNDADO";//"resultado_reclamo";
        //Accion 1: checked, 2:unchecked                
        if($(this).is(":checked")){            
            if(($("#txtAnalisisNegRes_Mac").val()).search("NO ASISTI\xd3")!==-1)variableAReemplazarEnAnalisis="NO ASISTI\xd3";
            if(($("#txtAnalisisNegRes_Mac").val()).search("EL CLIENTE EST\xc1 TOTALMENTE EN DESACUERDO")!==-1)variableAReemplazarEnAnalisis="EL CLIENTE EST\xc1 TOTALMENTE EN DESACUERDO";
            if(($("#txtAnalisisNegRes_Mac").val()).search("EL CLIENTE EST\xc1 PARCIALMENTE EN DESACUERDO")!==-1)variableAReemplazarEnAnalisis="EL CLIENTE EST\xc1 PARCIALMENTE EN DESACUERDO";
            if(($("#txtAnalisisNegRes_Mac").val()).search("EL CLIENTE EST\xc1 DE ACUERDO")!==-1)variableAReemplazarEnAnalisis="EL CLIENTE EST\xc1 DE ACUERDO";
            if(($("#txtAnalisisNegRes_Mac").val()).search("EL CLIENTE EST\xc1 EN DESACUERDO")!==-1)variableAReemplazarEnAnalisis="EL CLIENTE EST\xc1 EN DESACUERDO";
            if(($("#txtResuelveNegRes_Mac").val()).search("FUNDADO")!==-1)variableAReemplazarEnArticulos="FUNDADO";
            if(($("#txtResuelveNegRes_Mac").val()).search("INFUNDADO")!==-1)variableAReemplazarEnArticulos="INFUNDADO";
            replaceEstadoClienteYActivaCheckNego_Mac(idInput,variableAReemplazarEnAnalisis,estadoCliente,variableAReemplazarEnArticulos,resultadoReclamo,1);            
        }
        else replaceEstadoClienteYActivaCheckNego_Mac(idInput,estadoCliente,variableAReemplazarEnAnalisis,resultadoReclamo,variableAReemplazarEnArticulos,2);
    });
    checkChangeAutoIncluyentes("#chkClienteDesacuerdoTotalNego_Mac","#chkSubsisteReclamoNego_Mac");
    checkChangeAutoIncluyentes("#chkClienteDesacuerdoParcialNego_Mac","#chkSubsisteReclamoNego_Mac");
    checkChangeAutoIncluyentes("#chkClienteDesacuerdoTotalNego_Mac","#chkReclamoInfundadoNego_Mac",false);
    checkChangeAutoIncluyentes("#chkClienteDesacuerdoParcialNego_Mac","#chkReclamoInfundadoNego_Mac",false);
    checkChangeAutoIncluyentes("#chkReclamoInfundadoNego_Mac","#chkSubsisteReclamoNego_Mac",false);
    //checkChangeAutoExcluyentes("#chkClienteNoPresenteNego_Mac","#chkSubsisteReclamoNego_Mac",false); //ACUTUALIZACION
    checkChangeAutoExcluyentes("#chkReclamoInfundadoNego_Mac","#chkReclamoImprocedenteNego_Mac");
    checkChangeAutoExcluyentes("#chkClienteDesacuerdoTotalNego_Mac","#chkClienteDesacuerdoParcialNego_Mac");
    
    checkChangeAutoExcluyentes("#chkClienteAcuerdoNego_Mac","#chkClienteDesacuerdoNego_Mac", true);        
    checkChangeAutoExcluyentes("#chkClienteAcuerdoNego_Mac","#chkSubsisteReclamoNego_Mac", true);    
    
    checkChangeAutoExcluyentes("#chkFundadoNego_Mac","#chkInfundadoNego_Mac", true);        
        
    checkChangeAutoIncluyentes("#chkClienteDesacuerdoNego_Mac","#chkSubsisteReclamoNego_Mac");        
    checkChangeAutoIncluyentes("#chkClienteNoPresenteNego_Mac","#chkSubsisteReclamoNego_Mac");    
}
//REEMPLAZAR EN ANALISIS EL RESULTADO DE NEGOCIACI�N: NO PRESENTE, DESACUERDO TOTAL-PARCIAL
function replaceEstadoClienteYActivaCheckNego_Mac(input,texto1,texto2,texto3,texto4,accion ){
    var cad1=$("#txtAnalisisNegRes_Mac").val();
    var cad3=$("#txtResuelveNegRes_Mac").val();
    var cad2;
    var cad4;
    if(input==="chkClienteNoPresenteNego_Mac"){
        //Para campo analisis
        if(accion===1)cad2= cad1.replace(texto1,texto2[0]);
        if(accion===2)cad2= cad1.replace(texto1[0],texto2);        
        $("#txtAnalisisNegRes_Mac").val(cad2);
        //Para campo articulos
        if(accion===1)cad4= cad3.replace(texto3,texto4[0]);
        if(accion===2)cad4= cad3.replace(texto3[0],texto4);            
        $("#txtResuelveNegRes_Mac").val(cad4);
    }
    else{
        if(input==="chkClienteDesacuerdoTotalNego_Mac"){
            //Para campo analisis
            if(accion===1)cad2= cad1.replace(texto1,texto2[1]);
            if(accion===2)cad2= cad1.replace(texto1[1],texto2);            
            $("#txtAnalisisNegRes_Mac").val(cad2);
            //Para campo articulos
            if(accion===1)cad4= cad3.replace(texto3,texto4[1]);
            if(accion===2)cad4= cad3.replace(texto3[1],texto4);            
            $("#txtResuelveNegRes_Mac").val(cad4);
        }
        else{
            if(input==="chkClienteDesacuerdoParcialNego_Mac"){
                //Para campo analisis
                if(accion===1)cad2= cad1.replace(texto1,texto2[2]);
                if(accion===2)cad2= cad1.replace(texto1[2],texto2);               
                $("#txtAnalisisNegRes_Mac").val(cad2);
                //Para campo articulos
                if(accion===1)cad4= cad3.replace(texto3,texto4[1]);
                if(accion===2)cad4= cad3.replace(texto3[1],texto4);            
                $("#txtResuelveNegRes_Mac").val(cad4);
            }
        }
        
        if(input==="chkClienteAcuerdoNego_Mac"){
            //Para campo analisis
            if(accion===1)cad2= cad1.replace(texto1,texto2[3]);
            if(accion===2)cad2= cad1.replace(texto1[4],texto2);            
            $("#txtAnalisisNegRes_Mac").val(cad2);           
        }
        else{
            if(input==="chkClienteDesacuerdoNego_Mac"){
                //Para campo analisis
                if(accion===1)cad2= cad1.replace(texto1,texto2[4]);
                if(accion===2)cad2= cad1.replace(texto1[3],texto2);               
                $("#txtAnalisisNegRes_Mac").val(cad2);
            }
        }
    }
    if(input==="chkReclamoInfundadoNego_Mac"){        
        //Para campo articulos
        if(accion===1)cad4= cad3.replace(texto3,texto4[1]);
        if(accion===2)cad4= cad3.replace(texto3[1],texto3[0]);//texto4
        $("#txtResuelveNegRes_Mac").val(cad4);
    }
    if(input==="chkFundadoNego_Mac"){        
        //Para campo articulos
        if(accion===1)cad4= cad3.replace(texto3,texto4[0]);
        if(accion===2)cad4= cad3.replace(texto3[0],texto3[1]);//texto4
        $("#txtResuelveNegRes_Mac").val(cad4);
    }
    if(input==="chkInfundadoNego_Mac"){        
        //Para campo articulos
        if(accion===1)cad4= cad3.replace(texto3,texto4[1]);
        if(accion===2)cad4= cad3.replace(texto3[1],texto3[0]);//texto4
        $("#txtResuelveNegRes_Mac").val(cad4);
    }    
    //input=check del evento, accion=unchecked o checked
    eventoAlSeleccionarCheckNeg_Mac(input,accion);
}

function eventoAlSeleccionarCheckNeg_Mac(checkbox,accion){
    //DEFINICION DE FUNCIONES PARA CHECKED Y UNCHECKED
    var f_hayResolucion = function(){
        //SOLO VERIFICAR CUANDO SEA RECLAMO, CUANDO SEA RECONSIDERACION YA ANTES DE SE SETEO TRUE A LA RESOLUCION
        console.log("HR/tipoDocumento : " + tipoDocumento + " - "+ tipoDocumentoReclamo);
        if(tipoDocumento === tipoDocumentoReclamo){
//            $("#tabsNego_Mac").tabs({disabled: false});
            $("#tabsNego_Mac").tabs("enable", 3); 
            hayResolucion=true;
            console.log("hay resolucion: " + hayResolucion);
        }
    };
    var f_noHayResolucion = function(){
        if(tipoDocumento === tipoDocumentoReclamo){
//            $("#tabsNego_Mac").tabs({disabled: [3]});
            $("#tabsNego_Mac").tabs("disable", 3); 
            hayResolucion=false;
        }
    };    
    var f_hayRefacturacionRecibos = function(){        
        $("#tabsNego_Mac").tabs("enable", 2); 
    };
    var f_noHayRefacturacionRecibos = function(){        
        $("#tabsNego_Mac").tabs("disable", 2); 
    };
    
    var f_activarCheckLiberarRecibos =function(){
        //$("#chkLiberarRecibos_Mac").attr("checked", false);
        //$("#chkLiberarRecibos_Mac").attr("disabled", false);
    };
    var f_desactivarCheckLiberarRecibos =function(){
        //$("#chkLiberarRecibos_Mac").attr("checked", false);
        //$("#chkLiberarRecibos_Mac").attr("disabled", true);
    };
    var f_clienteNoPresente = function() {
        $("#chkClienteDesacuerdoTotalNego_Mac").attr("disabled", true);
        $("#chkClienteDesacuerdoTotalNego_Mac").attr("checked", false);
        $("#chkClienteDesacuerdoParcialNego_Mac").attr("disabled", true);
        $("#chkClienteDesacuerdoParcialNego_Mac").attr("checked", false);
//        $("#chkReclamoInfundadoNego_Mac").attr('disabled',false);
//        $("#chkReclamoInfundadoNego_Mac").attr('checked',false);
        
        $("#chkClienteAcuerdoNego_Mac").attr("disabled", true);
        $("#chkClienteAcuerdoNego_Mac").attr("checked", false);
        $("#chkClienteDesacuerdoNego_Mac").attr("disabled", true);
        $("#chkClienteDesacuerdoNego_Mac").attr("checked", false);
        
        f_hayResolucion();
    };
    var f_clientePresente = function() {
        $("#chkClienteDesacuerdoTotalNego_Mac").attr("disabled", false);
        $("#chkClienteDesacuerdoParcialNego_Mac").attr("disabled", false);            
//        $("#chkReclamoInfundadoNego_Mac").attr('disabled',true);
//        $("#chkReclamoInfundadoNego_Mac").attr('checked',false);
        
        $("#chkClienteAcuerdoNego_Mac").attr("disabled", false);        
        $("#chkClienteDesacuerdoNego_Mac").attr("disabled", false);
             
        f_desactivarCheckLiberarRecibos();
        f_hayResolucion();//NO HAY HASTA QUE SE DETERMINE SI EST� DE ACUERDO O NO
    };
    var f_clienteDesacuerdoTotal= function() {//Check autoincluyente con check infundado
        f_activarCheckLiberarRecibos();
        f_hayResolucion();
    };
    var f_clienteNoDesacuerdoTotal = function() {
        f_desactivarCheckLiberarRecibos();
        f_hayResolucion();
    };
    var f_clienteDesacuerdoParcial= function() {//Check autoincluyente con check infundado
        f_activarCheckLiberarRecibos();
        f_hayResolucion();
    };
    var f_clienteNoDesacuerdoParcial = function() {
        f_desactivarCheckLiberarRecibos();
        f_hayResolucion();
    };
    var f_reclamoInfundado= function() {//SIMPRE HABRA RESOLUCI�N PUES CLIENTE EST� NO PRESENTE
        f_activarCheckLiberarRecibos();        
        f_noHayRefacturacionRecibos();
    };
    var f_reclamoFundado = function() {
        f_desactivarCheckLiberarRecibos();        
        f_hayRefacturacionRecibos();
    };
    switch (accion){
        case 1: //check
            switch(checkbox){
                case "chkClienteNoPresenteNego_Mac":
                    f_clienteNoPresente();
                    break;
                case "chkClienteDesacuerdoTotalNego_Mac":
                    f_clienteDesacuerdoTotal();
                    break;
                case "chkClienteDesacuerdoParcialNego_Mac":
                    f_clienteDesacuerdoParcial();
                    break;
                case "chkFundadoNego_Mac":
                    f_reclamoFundado();
                    break;
                case "chkInfundadoNego_Mac":
                    f_reclamoInfundado();
                    break;
                case "chkClienteAcuerdoNego_Mac":
                    f_hayResolucion();
                    $("#tabsNego_Mac").tabs("disable", 3);
                    break;
                case "chkClienteDesacuerdoNego_Mac":
                    f_hayResolucion();
                    break;
            }
            break;
        case 2: //uncheck
            switch(checkbox){
                case "chkClienteNoPresenteNego_Mac":
                    f_clientePresente();
                    break;
                case "chkClienteDesacuerdoTotalNego_Mac":
                    f_clienteNoDesacuerdoTotal();
                    break;
                case "chkClienteDesacuerdoParcialNego_Mac":
                    f_clienteNoDesacuerdoParcial();
                    break;
                case "chkFundadoNego_Mac":
                    f_reclamoInfundado();
                    break;
                case "chkInfundadoNego_Mac":
                    f_reclamoFundado();
                    break;
                case "chkClienteAcuerdoNego_Mac":
                    f_hayResolucion();
                    $("#tabsNego_Mac").tabs("disable", 3);
                    break;
                case "chkClienteDesacuerdoNego_Mac":
                    f_hayResolucion();
                    break;
            }
            break;        
    }
}
function validarResolucionNego_Mac(){
    
    var campos = [];
    campos.push({
        id:"#txtVistoNegRes_Mac",
        descripcion:"VISTO"
    },{
        id:"#txtConsideracionNegRes_Mac",
        descripcion:"MATERIA_CONTROVERTIDA"
    },{
        id:"#txtAnalisisNegRes_Mac",
        descripcion:"ANALISIS"
    },{
        id:"#txtResuelveNegRes_Mac",
        descripcion:"SE_RESUELVE"
    }
    );
    var mensaje = evaluarCamposVacios(campos);
    //var numArt= $("#tablaResolucionNegociacion").getGridParam('records');
    //if(numArt==0)mensaje=(mensaje=="")?"ART\xcdCULOS":mensaje+", ART\xcdCULOS";
    if($("#txtAnalisisNegRes_Mac").val().indexOf("_")!=-1)mensaje=(mensaje=="")?"COMPLETAR DATOS EN CAMPO ANALISIS INDICADO CON __":mensaje+", COMPLETAR DATOS EN CAMPO ANALISIS INDICADO CON __";
    if(mensaje.length >0){
        setMensaje("#mensajeNego_Mac", "CAMPOS FALTANTES EN RESOLUCION: "+ mensaje, 3);
        $("#tabsNego_Mac").tabs({
            selected: 3
        });
        return false;
    }else return true;    
}
function agregarPruebaNego_Mac(){
    var prueba = $("#txtPruebaNego_Mac").val();
    if(prueba.length==0){
        setMensaje("#mensajeNego_Mac","INGRESE PRUEBA",3);
        $("#txtPruebaNego_Mac").focus();
        return;
    }
    
    var data = $("#listaPruebasNego_Mac").getGridParam('data');
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaNego_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        descripcion:prueba.toUpperCase(),
        eliminar:btnEliminar
    };
    data.push(obj);
    $("#listaPruebasNego_Mac").setDataJQrid(data);
    $("#txtPruebaNego_Mac").val("");
    $("#txtPruebaNego_Mac").focus();
}

function delPruebaNego_Mac(id){
    $("#listaPruebasNego_Mac").delRowData(id);
    $("#listaPruebasNego_Mac").trigger('reloadGrid');
    $("#txtPruebaNego_Mac").focus();
}

function activarComponentesNego_Mac(reclamoParaNegociacion, reclamoNegociacion){
    
    tipoDocumento = reclamoNegociacion;
    if(idTipoOperacionNegociacion == TIPO_OPERACION_NEGOCIACION.REGISTRO){
        $("#tabsNego_Mac").tabs('select',0);
        //QUE HAYA SIEMPRE RESOLUCI�N EN RECONSIDERACI�N
        if(reclamoNegociacion === tipoDocumentoReclamo){
            $('#tabsNego_Mac').tabs({ disabled: [3] });
            hayResolucion=true;
            tipoDocumento = tipoDocumentoReclamo;
        } else{
            $('#tabsNego_Mac').tabs({ disabled: [] });
            hayResolucion=true;
            tipoDocumento = tipoDocumentoReconsideracion;
            //replaceEstadoClienteYActivaCheckNego_Mac("chkClienteNoPresenteNego_Mac",["estado_cliente"],"EL CLIENTE EST\xc1 TOTALMENTE EN DESACUERDO",["FUNDADO","INFUNDADO"],"resultado_reclamo",2);
        }
    }
    else{//Edicion         
        $("#txtHHFlagEdicionResolucionNego_Mac").val(reclamoParaNegociacion.flagEdicionResolucion);
        $("#txtHHFlagEdicionActaNego_Mac").val(reclamoParaNegociacion.flagEdicionActa);
        $("#txtHHFlagEdicionReciboNego_Mac").val(reclamoParaNegociacion.flagEdicionRecibo);                
        var tabResolucion = reclamoParaNegociacion.flagEdicionResolucion;
        var tabActa = reclamoParaNegociacion.flagEdicionActa;
        var tabRecibo = reclamoParaNegociacion.flagEdicionRecibo;
        $('#tabsNego_Mac').tabs({ disabled: [0,1,2,3] });

        if(tabResolucion) {$('#tabsNego_Mac').tabs("enable",3); hayResolucion=true;}; //para cuando  seq editable recibo acta y resol y siempre generar resolucion
        if(tabRecibo) $('#tabsNego_Mac').tabs("enable",2);
        if(tabActa) $('#tabsNego_Mac').tabs("enable",1);        
    }
        
    adcoui("#btnRegistrarNego_Mac", false);
//adcoui("#btnBuscarClienteSoliNego_Mac", false);
}

function buscarReclamoNego_Mac(){
    var exito = false;
    idTipoOperacionNegociacion = $("#rdRegistroNegociacion_Mac").is(":checked")? TIPO_OPERACION_NEGOCIACION.REGISTRO : TIPO_OPERACION_NEGOCIACION.EDICION;
    ajaxGeneral("buscarDatosReclamoParaNegociacion.htm", {
        idTipoOperacionNegociacion: idTipoOperacionNegociacion,
        numReclamo: $("#txtNumReclamoNego_Mac").val()
    }, function(){
        adcoui("#btnBuscarReclamoNego_Mac", exito);
        setMensaje("#mensajeNego_Mac", "BUSCANDO RECLAMO...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data);
            exito = true;
            activarComponentesNego_Mac(dataJSON, tipoDocumentoReclamo);
            asignarDatosNego_Mac(dataJSON);
            var listaReciboFacturacion = dataJSON.listaReciboDeReclamo;
            var categorias = dataJSON.listaCategorias;
            var categoriaSuministro = getCategoriasFromListTO(categorias);
            llenarTablaNego_Mac(listaReciboFacturacion);
            $("#txtDescCategoriaNego_Mac").html(categoriaSuministro);
            setMensaje("#mensajeNego_Mac", mensaje, 2);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 4);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeNego_Mac", errorThrow, 4);
    }, function(){        
        adcoui("#btnBuscarReclamoNego_Mac", exito);
        adcoui("#btnRegistrarNego_Mac", exito);
        //        adco("#txtIdProvinciaNego_Mac", !exito);
        //        adco("#txtIdDistritoNego_Mac", !exito);
        adco("input[name=rdTipoBusquedaNego_Mac]", !exito);
        //adco("#txtNumReclamoNego_Mac", !exito);
        //adcoui("#btnBuscarClienteSoliNego_Mac", exito);
        if(exito!==true){
            $("#txtNumReclamoNego_Mac").focus();
        }else{
            $("#txtIdTipoDocSoliNego_Mac").focus();
        }
    });
}

function buscarReconsideracionNego_Mac(){
    var url = "buscarDatosReconsideracionParaNegociacion.htm";
    var numReconsideracion = $("#txtNumReclamoNego_Mac").val();
    var exito = false;
    idTipoOperacionNegociacion = $("#rdRegistroNegociacion_Mac").is(":checked")? TIPO_OPERACION_NEGOCIACION.REGISTRO : TIPO_OPERACION_NEGOCIACION.EDICION;
    ajaxGeneral(url, {
        idTipoOperacionNegociacion: idTipoOperacionNegociacion,
        numReconsideracion:numReconsideracion
    }, function(){
        adcoui("#btnBuscarReclamoNego_Mac", exito);
        setMensaje("#mensajeNego_Mac", "BUSCANDO RECONSIDERACI\xd3N ...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data);
            exito = true;
            activarComponentesNego_Mac(dataJSON, tipoDocumentoReconsideracion);
            asignarDatosNego_Mac(dataJSON);
            $("#lblNumReconsideracionNego_Mac").html(numReconsideracion);
            var listaReciboFacturacion = dataJSON.listaReciboDeReclamo;
            var categorias = dataJSON.listaCategorias;
            var categoriaSuministro = getCategoriasFromListTO(categorias);
            llenarTablaNego_Mac(listaReciboFacturacion);
            $("#txtDescCategoriaNego_Mac").html(categoriaSuministro);
            setMensaje("#mensajeNego_Mac", mensaje, 2);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 4);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeNego_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarReclamoNego_Mac", exito);
        adcoui("#btnRegistrarNego_Mac", exito);
        //adco("#txtIdProvinciaNego_Mac", !exito);
        //adco("#txtIdDistritoNego_Mac", !exito);
        adco("input[name=rdTipoBusquedaNego_Mac]", !exito);
        //adco("#txtNumReclamoNego_Mac", !exito);
        //adcoui("#btnBuscarClienteSoliNego_Mac", exito);
        if(exito!==true){
            $("#txtNumReclamoNego_Mac").focus();
        }else{
            $("#txtIdTipoDocSoliNego_Mac").focus();
        }
    });
}

function getDataDetalleReciboNego_Mac(idCorrRecFac){
    var detalleRecibo = [];
    for(var i in recibosNotaNego_Mac){
        if(recibosNotaNego_Mac[i].idCorrRecFac== idCorrRecFac){
            for(var j in recibosNotaNego_Mac[i].dataConceptos){
                detalleRecibo.push({
                    idCorrRecFac:recibosNotaNego_Mac[i].dataConceptos[j].idCorrRecFac,
                    serv:recibosNotaNego_Mac[i].dataConceptos[j].idConcepto,
                    monto:recibosNotaNego_Mac[i].dataConceptos[j].nuevoMonto
                });
            }
            break;
        }
    }
    return detalleRecibo;
}

function getDataPostNego_Mac(){
    var recibosSelecc = [];    
    var listaRecibosFactu = $(tablaNego_Mac).getGridParam('data');
    for(var i in listaRecibosFactu)console.log(listaRecibosFactu[i]);
    for(var i in listaRecibosFactu){
        if(listaRecibosFactu[i].sel == "SI"){
            var miObjetoRecibo = {};
            miObjetoRecibo.id=listaRecibosFactu[i].id;
            miObjetoRecibo.nuevoMonto=$.trim(listaRecibosFactu[i].nuevoMonto);
            miObjetoRecibo.nuevoVolumen=$("#txtNVNego_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.modo = $("#cmbSelModoNego_Mac"+miObjetoRecibo.id).val();
            miObjetoRecibo.montoNota = $.trim(listaRecibosFactu[i].montoNota);
            if( miObjetoRecibo.modo == "2" ){
                miObjetoRecibo.servconcs = JSON.stringify(getDataDetalleReciboNego_Mac(miObjetoRecibo.id));
            }
            miObjetoRecibo.tipoNotaGenerada=getTipoNotaGeneradaNego_Mac(listaRecibosFactu[i]);
            recibosSelecc.push(miObjetoRecibo);
        }
    }
    /*var data_resolucion = "";
    for(var i in recibosSelecc)console.log(recibosSelecc[i]);
    var datax = $("#tablaResolucionNegociacion").getGridParam('data');    
    datax.sort(sortByArticulo);    
    for(var i in datax){        
        data_resolucion = data_resolucion + "<b>ARTICULO "+datax[i].articulo +"</b>"+ "<br/><br/>" + datax[i].descripcion+"<br/><br/>";
    }
    */
   var data_analisis = $("#txtAnalisisNegRes_Mac").val().replace(/\n/g, "<br/>");
   var data_resolucion = $("#txtResuelveNegRes_Mac").val().replace(/\n/g, "<br/>");
    if(tipoDocumento === tipoDocumentoReclamo && $("#chkFundadoNego_Mac").is(":checked")&& $("#chkClienteAcuerdoNego_Mac").is(":checked")) {
        data_analisis = analisisClienteDeAcuerdo();
        data_resolucion = resuelveClienteDeAcuerdo();
    }
    return {
        numReclamo:$("#rdBusquedaXNumReclamoNego_Mac").attr("checked")?$("#lblNumReclamoNego_Mac").html():"-1",
        horaIniNego : $("#lblHoraNegociacionInicialNego_Mac").html(),
        numInscripcion : $("#lblNumInscripcionNego_Mac").html(),
        recibosSele: JSON.stringify(recibosSelecc),
        prop_eps : esn($("#txtPropuestaEPSNego_Mac").val()),
        prop_reclamante : esn($("#txtPropuestaReclamanteNego_Mac").val()),
        puntos_acuerdo:esn($("#txtPuntosDeAcuerdoNego_Mac").val()),
        puntos_desacuerdo:esn($("#txtPuntosDesacuerdoNego_Mac").val()),
        observaciones:esn($("#txtObservacionesNego_Mac").val()),
        subsisteReclamo : valch("#chkSubsisteReclamoNego_Mac"),
        clientePresente : !valch("#chkClienteNoPresenteNego_Mac"),        
        clienteDesacuerdoTotal : valch("#chkClienteDesacuerdoNego_Mac"), //valch("#chkClienteDesacuerdoTotalNego_Mac"), ACTUALIZACION        
        clienteDesacuerdoParcial : valch("#chkClienteDesacuerdoParcialNego_Mac"),
        negoFavorEPS : valch("#chkNegociacionFavorEpsNego_Mac"),
        reclamoFundado : valch("#chkFundadoNego_Mac"),// !valch("#chkReclamoInfundadoNego_Mac"), ACTUALIZACION        
        reclamoImprocedente: valch("#chkReclamoImprocedenteNego_Mac"),
        visto: $("#txtVistoNegRes_Mac").val().replace(/\n/g, "<br/>"),//reemplaza todas la ocurrencias de salto de linea (\n)
        consideracion: $("#txtConsideracionNegRes_Mac").val().replace(/\n/g, "<br/>"),//Materia controvertida
        analisis: data_analisis,//Campo nuevo
        resolucion: data_resolucion,
        numReconsideracion: $("#rdBusquedaXNumReconsideracionNego_Mac").attr("checked")?$("#lblNumReconsideracionNego_Mac").html():"-1",
        hayResolucion:hayResolucion,
        liberarRecibos:valch("#chkLiberarRecibos_Mac"),
        idTipoOperacionNegociacion: idTipoOperacionNegociacion,
        idCorrNegociacion: $("#txtHHNumNegociacionNego_Mac").val(),
        flagEdicionResolucion: $("#txtHHFlagEdicionResolucionNego_Mac").val(),
        flagEdicionActa: $("#txtHHFlagEdicionActaNego_Mac").val(),
        flagEdicionRecibo: $("#txtHHFlagEdicionReciboNego_Mac").val()
    };

}
function getTipoNotaGeneradaNego_Mac(reciboRefacturado){
    var tipoNotaGenerada=0;
    if($.trim(reciboRefacturado.fechaCancelacion)===""){
        //MODO VOLUMEN
        if($("#cmbSelModoNego_Mac"+reciboRefacturado.idCorrRecFac).val()==="1"){            
            var nuevoVolumen = $.trim($("#txtNVNego_Mac"+reciboRefacturado.idCorrRecFac).val());
            var volumenFacturado = reciboRefacturado.volumenFacturado;
            if(Number(nuevoVolumen)<Number(volumenFacturado))tipoNotaGenerada=TIPO_NOTA_GENERADA.CREDITO;
            else tipoNotaGenerada=TIPO_NOTA_GENERADA.DEBITO;
        }
        //MODO IMPORTES
        else{
            var nuevoMonto = $.trim(reciboRefacturado.nuevoMonto);
            var montoFacturado = $.trim(reciboRefacturado.montoPendiente);
            if(Number(nuevoMonto)<Number(montoFacturado))tipoNotaGenerada=TIPO_NOTA_GENERADA.CREDITO;
            else tipoNotaGenerada=TIPO_NOTA_GENERADA.DEBITO;
        }
    }
    else{
        tipoNotaGenerada= TIPO_NOTA_GENERADA.COBRANZA;
    }
    return tipoNotaGenerada;        
}
function verificarDatosNego_Mac(){
    /*
    var campos = [];
    campos.push({
        id:"#txtIdProvinciaNego_Mac",
        descripcion:"PROVINCIA"
    },{
        id:"#txtIdDistritoNego_Mac",
        descripcion:"DISTRITO"
    });
    var mensaje = evaluarCamposVacios(campos);
    if(mensaje.length >0){
        setMensaje("#mensajeNego_Mac", "CAMPOS FALTANTES EN SOLICITANTE: "+ mensaje, 3);
        $("#tabsNego_Mac").tabs({
            selected: 0
        });
        return;
    }*/
    campos =[];
    var idTipoDoc = $("#txtIdTipoDocSoliNego_Mac").val();
    campos.push({
        id:"#txtIdTipoDocSoliNego_Mac",
        descripcion:"TIPO_DOCUMENTO"
    },{
        id:"#txtDocSoliNego_Mac",
        descripcion:"NUMERO_DOCUMENTO"
    });
    if(idTipoDoc == "2"){
        campos.push({
            id:"#txtRazSocialSoliNego_Mac",
            descripcion:"RAZON_SOCIAL"
        });
    }else{
        campos.push({
            id:"#txtNombresSoliNego_Mac",
            descripcion:"NOMBRES"
        },{
            id:"#txtApePatSoliNego_Mac",
            descripcion:"APELLIDO_PATERNO"
        },{
            id:"#txtApeMatSoliNego_Mac",
            descripcion:"APELLIDO_MATERNO"
        });
    }
    
    mensaje = evaluarCamposVacios(campos);
    if(mensaje.length >0){
        setMensaje("#mensajeNego_Mac", "CAMPOS FALTANTES EN SOLICITANTE: "+ mensaje, 3);
        $("#tabsNego_Mac").tabs({
            selected: 0
        });    
        return;
    }                    
    
    if(idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.REGISTRO || (idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.EDICION && $("#txtHHFlagEdicionActaNego_Mac").val()==="true")){ 
        
        if(!$("#chkFundadoNego_Mac").is(":checked") && !$("#chkInfundadoNego_Mac").is(":checked")){
            setMensaje("#mensajeNego_Mac", "DEBE INDICAR SI EL RECLAMO ES FUNDADO O INFUNDADO.", 3);
            $("#chkFundadoNego_Mac").focus();
            return;
        }
        
        campos= [];
        campos.push({
            id:"#txtPropuestaEPSNego_Mac",
            descripcion:"PROPUESTA_EPS"
        });    
        //VALIDACI�N DE CAMPOS Y CHECK     
        if($("#chkClienteNoPresenteNego_Mac").is(":checked")){  
            //CLIENTE NO PRESENTE 
            var mensajeAux="";
            if($.trim($("#txtPropuestaReclamanteNego_Mac").val())!=""){
                mensajeAux=mensajeAux+"PROPUESTA RECLAMANTE, "; 
                $("#txtPropuestaReclamanteNego_Mac").focus();
            }        
            if($.trim($("#txtPuntosDeAcuerdoNego_Mac").val())!=""){
                mensajeAux=mensajeAux+"PUNTOS DE ACUERDO, ";
                $("#txtPuntosDeAcuerdoNego_Mac").focus();
            }
            if($.trim($("#txtPuntosDesacuerdoNego_Mac").val())!=""){
                mensajeAux=mensajeAux+"PUNTOS DE DESACUERDO, ";
                $("#txtPuntosDesacuerdoNego_Mac").focus();
            }        
            if(mensajeAux.length>0){
                setMensaje("#mensajeNego_Mac", "EL CLIENTE NO ESTA PRESENTE. LOS CAMPOS "+mensajeAux+ " DEBEN ESTAR VACIOS.", 3);
                return;
            }
        }else{
            //CLIENTE PRESENTE
            campos.push({
                id:"#txtPropuestaReclamanteNego_Mac",
                descripcion:"PROPUESTA_RECLAMANTE"
            });
            //SUBSISTE EL RECLAMO CLIENTE PRESENTE Y NO ESTA DE ACUERDO(TOTAL O PARCIAL)
            //#chkSubsisteReclamoNego_Mac -> SE ACTIVA SI #chkClienteDesacuerdoTotalNego_Mac #chkClienteDesacuerdoParcialNego_Mac
            //ACTUALIZACION FORMA ANTIGUA CUANDO SUBSITE RECLAMO DEPENDIA DE SI EL CLIENTE ESTA DE ACUERDO O NO
            /*if($("#chkSubsisteReclamoNego_Mac").is(":checked")){
                if($("#chkClienteDesacuerdoTotalNego_Mac").is(":checked")){
                    campos.push({
                        id:"#txtPuntosDesacuerdoNego_Mac",
                        descripcion:"PUNTOS_DE_DESACUERDO"
                    });
                    if($.trim($("#txtPuntosDeAcuerdoNego_Mac").val())!=""){
                        setMensaje("#mensajeNego_Mac", "EL CLIENTE EST\xc1 EN DESACUERDO TOTAL, EL CAMPO PUNTOS DE ACUERDO DEBE ESTAR VACIO", 3);
                        $("#txtPuntosDeAcuerdoNego_Mac").focus();
                        return;
                    }
                }
                if($("#chkClienteDesacuerdoParcialNego_Mac").is(":checked")){
                    campos.push({
                        id:"#txtPuntosDeAcuerdoNego_Mac",
                        descripcion:"PUNTOS_DE_ACUERDO"
                    },{
                        id:"#txtPuntosDesacuerdoNego_Mac",
                        descripcion:"PUNTOS_DE_DESACUERDO"
                    });
                }    
            }else{//NO SUSBSISTE RECLAMO: CLIENTE PRESENTE Y DE ACUERDO            
                campos.push({
                        id:"#txtPuntosDeAcuerdoNego_Mac",
                        descripcion:"PUNTOS_DE_ACUERDO"
                });
                if($.trim($("#txtPuntosDesacuerdoNego_Mac").val())!=""){
                    setMensaje("#mensajeNego_Mac", "SI NO SUBSISTE EL RECLAMO (PORQUE HAY ACUERDO) CAMPO PUNTOS DE DESACUERDO DEBE ESTAR VACIO", 3);
                    $("#txtPuntosDesacuerdoNego_Mac").focus();
                    return;
                }

            }
            */
           
            // Actualizacion
            if($("#chkClienteAcuerdoNego_Mac").is(":checked")){
                campos.push({
                    id:"#txtPuntosDeAcuerdoNego_Mac",
                    descripcion:"PUNTOS_DE_ACUERDO"
                });
                if($.trim($("#txtPuntosDesacuerdoNego_Mac").val())!=""){
                    setMensaje("#mensajeNego_Mac", "EL CLIENTE EST\xc1 DE ACUERDO, EL CAMPO PUNTOS DE DESACUERDO DEBE ESTAR VACIO", 3);
                    $("#txtPuntosDesacuerdoNego_Mac").focus();
                    return;
                }
            }
            if($("#chkClienteDesacuerdoNego_Mac").is(":checked")){
                campos.push({
                    id:"#txtPuntosDesacuerdoNego_Mac",
                    descripcion:"PUNTOS_DE_DESACUERDO"
                });
                if($.trim($("#txtPuntosDeAcuerdoNego_Mac").val())!=""){
                        setMensaje("#mensajeNego_Mac", "EL CLIENTE EST\xc1 EN DESACUERDO, EL CAMPO PUNTOS DE ACUERDO DEBE ESTAR VACIO", 3);
                        $("#txtPuntosDeAcuerdoNego_Mac").focus();
                        return;
                }
            } 
            if(!$("#chkClienteAcuerdoNego_Mac").is(":checked") && !$("#chkClienteDesacuerdoNego_Mac").is(":checked")){        
                setMensaje("#mensajeNego_Mac", "DEBE INDICAR SI EL CLIENTE EST\xc1 DE ACUERDO O EN DESACUERDO.", 3);
                $("#chkClienteAcuerdoNego_Mac").focus();
                return;
            }
        }

        campos.push({
            id:"#txtObservacionesNego_Mac",
            descripcion:"OBSERVACIONES"
        });

        mensaje = evaluarCamposVacios(campos);
        if(mensaje.length >0){
            setMensaje("#mensajeNego_Mac", "CAMPOS FALTANTES: "+ mensaje, 3);
            $("#tabsNego_Mac").tabs({
                selected: 1
            });    
            return;
        }                
    }
    
    if(idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.REGISTRO || (idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.EDICION && $("#txtHHFlagEdicionReciboNego_Mac").val()==="true" || idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.EDICION && $("#chkInfundadoNego_Mac").is(":checked"))){
            
        var listaRecibosFactu = $(tablaNego_Mac).getGridParam('data');
        if(listaRecibosFactu.length>0){
            //var tieneSeleccionados = tieneElementosSeleccNego_Mac();
            //if((!$("#chkReclamoImprocedenteNego_Mac").is(":checked") && !$("#chkReclamoInfundadoNego_Mac").is(":checked")) && $("#txtHHidTipoReclamoProblemaNego_Mac").val() !== ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR){            
            //ACTUALIZACION FORMA ANTIGUA CUANDO SUBSITE RECLAMO DEPENDIA DE SI EL CLIENTE ESTA DE ACUERDO O NO 
            if(((idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.REGISTRO && !$("#chkReclamoImprocedenteNego_Mac").is(":checked") && $("#chkFundadoNego_Mac").is(":checked")) || (idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.EDICION && $("#txtHHFlagEdicionReciboNego_Mac").val()==="true")) && $("#txtHHidTipoReclamoProblemaNego_Mac").val() !== ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR){            

                var tieneSeleccionados = tieneElementosSeleccNego_Mac();
                if(tieneSeleccionados == false){
                    setMensaje("#mensajeNego_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoNoTienenModoSeleccionado = numRecibosSeleccionadoNoTienenModoSeleccionadoNego_Mac();
                if(numRecibosSeleccionadoNoTienenModoSeleccionado!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoNoTienenModoSeleccionado+" RECIBO(S) A REFACTURAR QUE NO SE LE HA SELECCIONADO EL MODO.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoModoVolumenVacio = numRecibosSeleccionadoModoVolumenVacioNego_Mac();
                if(numRecibosSeleccionadoModoVolumenVacio!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoModoVolumenVacio+" RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" QUE NO SE HA INGRESADO VOLUMEN NUEVO.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoModoImportesVacio = numRecibosSeleccionadoModoImportesVacioNego_Mac();
                if(numRecibosSeleccionadoModoImportesVacio!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoModoImportesVacio+" RECIBO(S) A REFACTURAR CON MODO \"IMPORTE\" SIN NUEVO MONTO. CLICK EN BOTON IMPORTES PARA REFACTURAR.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoModoVolumenDecimal = numRecibosSeleccionadoModoVolumenDecimalNego_Mac();
                if(numRecibosSeleccionadoModoVolumenDecimal!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoModoVolumenDecimal+" RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" CUYO NUEVO VOLUMEN ES DECIMAL.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado = numRecibosSeleccionadoModoVolumenMayorAVolumenFacturadoNego_Mac();
                if(numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado+" RECIBO(S) A REFACTURAR CON MODO \"VOLUMEN\" CUYO NUEVO VOLUMEN ES MENOR O IGUAL AL VOLUMEN FACTURADO.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
                var numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado = numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturadoNego_Mac();
                if(numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado!=0){
                    setMensaje("#mensajeNego_Mac", "EXISTE "+numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado+" RECIBO(S) A REFACTURAR CON MODO \"IMPORTES\" CUYO NUEVO MONTO ES MAYOR O IGUAL AL MONTO FACTURADO.", 3);
                    $("#tabsNego_Mac").tabs({
                        selected: 2
                    });
                    return;
                }
            }
        //}
        /*var debeAsignarNuevoMontoVolumen = tieneVolumenNuevoMontoSeleccNego_Mac();
            if(debeAsignarNuevoMontoVolumen){
                setMensaje("#mensajeNego_Mac", "HA SELECCIONADO REFACTURAR UN RECIBO; DEBE ASIGNAR NUEVO MONTO O VOLUMEN", 3);
                $("#tabsNego_Mac").tabs({
                    selected: 2
                });
                return;
            }*/
        }
    }
    if(hayResolucion) if(!validarResolucionNego_Mac())return;    
    $("#dialog-registrarNegociacionNego_Mac").dialog("open");        
}

function registrarNego_Mac(){    
    var dataPost = getDataPostNego_Mac();
    var url = "registrarNegociacion.htm";   
    var exito = false;
    ajaxGeneral(url, dataPost, function(){
        adcoui("#btnRegistrarNego_Mac", false);
        setMensaje("#mensajeNego_Mac", "REGISTRANDO NEGOCIACI\xD3N...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            setMensaje("#mensajeNego_Mac", mensaje, 2);
            $("#lblNumNegociacionNego_Mac").html(data);
            adcoui("#btnImprimirFormato8Nego_Mac", true);
            $(".clTxtResolucion").attr("disabled", true);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeNego_Mac", mensaje, 4);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeNego_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnRegistrarNego_Mac", !exito);
    });
}

function asignarDatosNego_Mac(data){    
    $("#lblNumNegociacionNego_Mac").html(data.idCorrNegociacion == null ? "POR GENERAR": data.idCorrNegociacion);
    $("#lblNumInscripcionNego_Mac").html(data.numInscripcion);
    $("#lblHoraNegociacionInicialNego_Mac").html(data.horaIniNegociacion);
    $("#lblNumReclamoNego_Mac").html(data.numReclamo);
    $("#lblFundamentoReclamoNego_Mac").html(data.fundamentoReclamo);
    $("#lblFechaReclamoNego_Mac").html(data.fechaReclamo);
    $("#lblHoraReclamo_Mac").html(data.horaReclamo);
    $("#lblEstadoReclamoNego_Mac").html(data.descEstadoReclamo);
    $("#lblTipoProblemaNego_Mac").html(data.idTipoReclamoProblema + " - " + data.descTipoReclamoProblema);    
    asignarValorAC("#txtIdTipoDocSoliNego_Mac", "#txtDescTipoDocSoliNego_Mac", data.idTipoDocumentoT);    
    $("#txtDocSoliNego_Mac").val(data.idCliente);
    if(data.idTipoDocumentoT === TIPO_DOCUMENTO.DNI  || data.idTipoDocumentoT === TIPO_DOCUMENTO.CARNET_EXTRANJERIA){
        $(".trInstitucionSoliNego_Mac").hide();
        $(".trPersonaSoliNego_Mac").show();
        $("#txtNombresSoliNego_Mac").val(data.nombres);
        $("#txtApePatSoliNego_Mac").val(data.apPaterno);
        $("#txtApeMatSoliNego_Mac").val(data.apMaterno);
        
        $('#txtSolicitanteNegRes_Mac').val(':  '+data.solicitante);//Solicitante: paterno+materno+nombres
    }else if (data.idTipoDocumentoT === TIPO_DOCUMENTO.RUC){
        $(".trPersonaSoliNego_Mac").hide();
        $(".trInstitucionSoliNego_Mac").show();
        $("#txtRazSocialSoliNego_Mac").val(data.razonSocial);        
        $('#txtSolicitanteNegRes_Mac').val(':  '+data.razonSocial);
    }
    
    $('#txtEmpPrestadoraNegRes_Mac').val(':  '+data.entidadPrestadora);//Puede cambiar
    $('#txtFecReclamoNegRes_Mac').val(':  '+data.fechaReclamo);
    $('#txtDireccionConexionNegRes_Mac').val(':  '+data.direccionSuministro);
    $('#txtNumInscripcionNegRes_Mac').val(':  '+ (data.numInscripcion === null ? '' : data.numInscripcion));
    $('#txtDireccionProcesalNegRes_Mac').val(':  '+data.direccionProcesal);
    
    $('#txtHHidTipoReclamoProblemaNego_Mac').val(data.idTipoReclamoProblema);
    $("#txtHHNumNegociacionNego_Mac").val(data.idCorrNegociacion);
    
    //Acta
    if(idTipoOperacionNegociacion === TIPO_OPERACION_NEGOCIACION.EDICION){
        if(data.flagEdicionActa === true){
            $("#txtPropuestaEPSNego_Mac").val(decodificaHtml(decodificaTagBreakHtml(data.toNegociacion.propuestaEps)));
            $("#txtPropuestaReclamanteNego_Mac").val(decodificaHtml(decodificaTagBreakHtml(data.toNegociacion.propuestaReclamante)));
            $("#txtPuntosDeAcuerdoNego_Mac").val(decodificaHtml(decodificaTagBreakHtml(data.toNegociacion.puntosAcuerdo)));
            $("#txtPuntosDesacuerdoNego_Mac").val(decodificaHtml(decodificaTagBreakHtml(data.toNegociacion.puntosDesacuerdo)));
            $("#txtObservacionesNego_Mac").val(decodificaHtml(decodificaTagBreakHtml(data.toNegociacion.observaciones)));
            $("#chkClienteNoPresenteNego_Mac").attr("checked", !data.toNegociacion.flagClientePresente);
            $("#chkClienteDesacuerdoTotalNego_Mac").attr("checked", data.toNegociacion.flagClienteDesacuerdo);
            $("#chkClienteDesacuerdoParcialNego_Mac").attr("checked", data.toNegociacion.flagClienteDesacuerdoParcial);            
            $("#chkFundadoNego_Mac").attr("checked", data.toNegociacion.flagFundado);
            $("#chkInfundadoNego_Mac").attr("checked", !data.toNegociacion.flagFundado);
            $("#chkReclamoImprocedenteNego_Mac").attr("checked", data.toNegociacion.flagImprocedente);
            $("#chkSubsisteReclamoNego_Mac").attr("checked", !data.toNegociacion.flagFundado);
            $("#chkClienteAcuerdoNego_Mac").attr("checked", data.toNegociacion.flagClientePresente ? !data.toNegociacion.flagClienteDesacuerdo: false);            
            $("#chkClienteDesacuerdoNego_Mac").attr("checked", data.toNegociacion.flagClientePresente ? data.toNegociacion.flagClienteDesacuerdo: false);
            $("#chkFundadoNego_Mac").attr("checked", data.toNegociacion.flagFundado);
            $("#chkInfundadoNego_Mac").attr("checked", !data.toNegociacion.flagFundado);
            //$(".check_activo").attr("disabled",true);
        }
        if(data.flagEdicionRecibo === true || data.flagEdicionResolucion === true) $(".check_activo").attr("disabled",false);
        else $(".check_activo").attr("disabled",true);
    }
    //Resolucion
    $('#txtVistoNegRes_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.visto)));
    $('#txtConsideracionNegRes_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.materiaControvertida)));
    $('#txtAnalisisNegRes_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.analisis)));    
    $('#txtResuelveNegRes_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.resolucion)));          
    
    console.log("data.flagTieneResolucionAnterior: " + data.flagTieneResolucionAnterior);
    if(data.flagTieneResolucionAnterior === true) {
        $("#chkCargarDatosResolucionAnteriorRes_Mac").attr("disabled", false);
        $('#txtHHVistoNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.visto)));
        $('#txtHHConsideracionNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.materiaControvertida)));
        $('#txtHHAnalisisNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.analisis)));    
        $('#txtHHResuelveNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacion.resolucion)));  

        $('#txtHHVistoAntNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacionAnterior.visto)));
        $('#txtHHConsideracionAntNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacionAnterior.materiaControvertida)));
        $('#txtHHAnalisisAntNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacionAnterior.analisis)));    
        $('#txtHHResuelveAntNego_Mac').val(decodificaHtml(decodificaTagBreakHtml(data.resolucionParaNegociacionAnterior.resolucion)));      
    }    
    else $("#chkCargarDatosResolucionAnteriorRes_Mac").attr("disabled", true);
}
    
function iniciarNego_Mac(){
    setMensaje("#mensajeNego_Mac", "INGRESE NUMERO DE DOCUMENTO DE ACUERDO LO SELECCIONADO",1);
    adcoui("#btnRegistrarNego_Mac", false);
    adcoui("#btnImprimirFormato8Nego_Mac", false);
    //adcoui("#btnBuscarClienteSoliNego_Mac", false);
    adcoui("#btnBuscarReclamoNego_Mac", true);
    //    adco("#txtIdProvinciaNego_Mac", true);
    //    adco("#txtIdDistritoNego_Mac", true);
    adco("input[name=rdTipoBusquedaNego_Mac]", true);
    adco("#txtNumReclamoNego_Mac", true);
    $('#tabsNego_Mac').tabs({disabled: []});
    $('#tabsNego_Mac').tabs("option", "selected", 0 );
    $('#tabsNego_Mac').tabs({disabled: [0,1,2,3]});
    $("#txtCantRecibosNego_Mac").text("0");
    $("#tablaDatosNego_Mac label").html("");
    $("#tabsNego_Mac").find(":input").each(function(){        
        $(this).val($(this).defaultValue);
    });
    $(".cls_cajas_regisNegoAcuerdos").val("");
    $(".checks_tabNego_Mac").attr("checked",false);
    $(".check_activo").attr("disabled",false);
    $(".check_activo").attr("disabled",false);
    $(".check_desactivo").attr("disabled",true);
    $(tablaNego_Mac).clearGridData();
    $("#listDetalleNego_Mac").clearGridData();
    recibosNotaNego_Mac = [];
    $(".tdOculto").hide();
    $("#chkLiberarRecibos_Mac").attr("checked",false);
    $("#chkLiberarRecibos_Mac").attr("disabled",true);
    hayResolucion=false;
    
    jQuery("#tablaResolucionNegociacion").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: 'auto',
        //rownumbers: true,
        width:'680',
        rowNum: 500,
        rowList: [5,10],
        caption:"LISTA DE ARTICULOS",
        colNames:['N&deg Articulo','Articulo','Descripcion','Eliminar'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:60,            
            align:"center", 
            sorttype:"int"
        },
        {
            name:'articulo',
            index:'articulo', 
            width:100,
            align:"center"
            //,hidden:true
        },
        {
            name:'descripcion',
            index:'descripcion', 
            width:490,
            align:"center"
        },
        {
            name:'eliminar',
            index:'eliminar', 
            width:50,
            align:"center"
        }
        ],
        viewrecords: true
    });
    //estilizaBoton("#btnAddNegRes_Mac",BTN.GUARDAR);     
    $("#tablaResolucionNegociacion").clearGridData();
    $("#chkCargarDatosResolucionAnteriorRes_Mac").attr("checked", false);
    $("#chkCargarDatosResolucionAnteriorRes_Mac").attr("disabled", false);
}

function crearTablaNego_Mac(){
    var data = [];
    var lastSel;
    var boo=false;
    var c = ['id','Recibo','Periodo','Est. Original.','Fecha Can.','Fecha Ven.','Vol.Fac.','Mon.Fac.','&iquest;Refacturar?','Modo','Vol.Nue.','Importes','Mon.Nue.','Mon.Nota'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },{
        name:'recibo',
        index:'recibo', 
        width:100, 
        align:'center', 
        sortable:false
    },    
    {
        name:'periodoFact',
        index:'periodoFact',
        width:50, 
        align:'center', 
        sortable:false
    },
    {
        name:'estadoOriginal',
        index:'estadoOriginal', 
        width:70, 
        align:'center', 
        sortable:false
    },
    {
        name:'fechaCancelacion',
        index:'fechaCancelacion', 
        width:70, 
        align:'center', 
        sortable:false,
        hidden:true
    },
    {
        name:'fechaVencimiento', 
        index:'fechaVencimiento', 
        width:65, 
        align:'center' , 
        sortable:false, 
        hidden: true
    },
    {
        name:'volumenFacturado',
        index:'volumenFacturado', 
        width:40,        
        align:'right', 
        sortable:false
    },
    {
        name:'montoPendiente',
        index:'montoPendiente', 
        width:60,        
        align:'right', 
        sortable:false
    },{
        name:'sel',
        index:'sel', 
        width:65,
        align:'center', 
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[{
                type:'click',
                fn:function(e,d) {
                    asignarModoRefacturaNego_Mac(lastSel);                    
                    $(tablaNego_Mac).jqGrid("addRowData",0,{
                        'id':'0',
                        'recibo':'',                        
                        'periodoFact':'',
                        'fechaVencimiento':'',
                        'volumenFacturado':'',     
                        'montoPendiente':'',     
                        'sel':'NO',
                        
                        'nuevoVolumen':'0',
                        'nuevoMontob':'',
                        'nuevoMonto':'0'
                    });
                    $("#0").css("display", "none");
                    jQuery(tablaNego_Mac).jqGrid('setSelection',"0");                
                    $(tablaNego_Mac).jqGrid('delRowData','0');                    
                    actualizarMontoNego_Mac();                    
                    
                }
            }]
        }
    },
    {
        name:'selModo',
        index:'selModo',
        width:75, 
        align:"center",
        sortable:false
    },
    {
        name:'nuevoVolumen',
        index:'nuevoVolumen', 
        width:50,  
        align:"center",
        sortable:false
    },{
        name:'nuevoMontob',
        index:'nuevoMontob', 
        width:50,
        align:"center",
        sortable:false,
        editable:false
    },{
        name:'nuevoMonto',
        index:'nuevoMonto', 
        width:60,
        align:"right", 
        sortable:false
    },{
        name:'montoNota',
        index:'montoNota',
        width:50,
        hidden:true
    }
    ];
    
    jQuery(tablaNego_Mac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '140px',
        width:670,
        rowNum:100000,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: "#pListNego_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        caption:"LISTADO DE RECIBOS",
        onSelectRow: function(id){
            if((id && id!==lastSel)||!boo){                    
                jQuery(tablaNego_Mac).saveRow(lastSel,true,'clientArray');   
                jQuery(tablaNego_Mac).editRow(id,true);
            }  
            lastSel=id;
        },
        beforeSelectRow: function(id, e) {//cuando es infundado que no sea editable la colimna
            //Para que no sea editable
            if($("#chkInfundadoNego_Mac").is(":checked")){
                return false;
            }
            return true;
        },
        groupingView : {
            groupField : ['numAuto']
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null    
    });         
    $(tablaNego_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        "padding":"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaNego_Mac).setSelection(9, false);
    $(tablaNego_Mac).resetSelection(9);
    $.addBtnImprimir(tablaNego_Mac);
}

function asignarModoRefacturaNego_Mac(idCorrRecFac){    
    var data = $(tablaNego_Mac).getGridParam("data");
    var i=0;
    for(i in data){
        if(data[i].id == idCorrRecFac){
            var sel = data[i].sel;
            if(sel =='SI'){                    
                adco("#cmbSelModoNego_Mac"+idCorrRecFac, false);                
                adco("#btnImportesNego_Mac"+idCorrRecFac, false);
                $("#txtNVNego_Mac"+idCorrRecFac).attr('value', '');
                eliminarRecibosNotaNego_Mac(idCorrRecFac);
                radco("#txtNVNego_Mac"+idCorrRecFac, false);
                adco("#txtNVNego_Mac"+idCorrRecFac, false);
            }else{                
                adco("#cmbSelModoNego_Mac"+idCorrRecFac, true);                                
            }            
            break;
        }
    }  
    $(tablaNego_Mac).setCell(idCorrRecFac, 'selModo',$("#cmbSelModoNego_Mac"+idCorrRecFac).prop("outerHTML"));
    $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoMontob',$("#btnImportesNego_Mac"+idCorrRecFac).prop("outerHTML"));
    $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoVolumen',$("#txtNVNego_Mac"+idCorrRecFac).prop("outerHTML"));
    
}

function ingresaMontoDatoNego_Mac(id){
    $(tablaNego_Mac).setCell(id, 'nuevoVolumen', '');
    $(tablaNego_Mac).trigger("reloadGrid");
}
function ingresaVolumenDatoNego_Mac(id){
    $(tablaNego_Mac).setCell(id, 'nuevoMonto', '');
    var data = $(tablaNego_Mac).getGridParam("data");
    for(var i in data){
        if(data[i].id == id){
            var sel = data[i].sel;            
            if(sel =='NO'){
                $(tablaNego_Mac).setCell(id, 'nuevoVolumen','');
            }            
        }
    }
    $(tablaNego_Mac).trigger("reloadGrid");
}

function llenarTablaNego_Mac(recibos){
    
    for(var i in recibos){
        console.log("recibos[i].fechaCancelacion : "+recibos[i].fechaCancelacion);
        recibos[i].id = recibos[i].idCorrRecFac;
        recibos[i].recibo = recibos[i].codigoRecibo;
        recibos[i].estado = recibos[i].descEstadoReciboT;
        recibos[i].periodoFact = recibos[i].anioFacturacion+"-"+(recibos[i].mesFacturacion<10?"0"+recibos[i].mesFacturacion:recibos[i].mesFacturacion);
        //recibos[i].fechaCancelacion = recibos[i].fechaCancelacion;
        recibos[i].sel = "NO";
        recibos[i].selModo = "<select id=\"cmbSelModoNego_Mac"+recibos[i].idCorrRecFac+"\" onclick=\"adVINego_Mac("+recibos[i].idCorrRecFac+",this.value)\" disabled=\"disabled\"><option value=\"0\">Selecc.</option><option value=\"1\">Volumen</option><option value=\"2\">Importes</option></select>";
        recibos[i].montoPendiente = Number(recibos[i].montoTotal).toFixed(2);
        recibos[i].nuevoMonto = '';        
        recibos[i].nuevoMontob = "<button id=\"btnImportesNego_Mac"+recibos[i].idCorrRecFac+"\" disabled type=\"button\" onclick=\"abrirDialogReciboNego_Mac('"+recibos[i].idCorrRecFac+"','"+recibos[i].recibo+"');\" class=\"btnTr\">Importes</button>"
        recibos[i].nuevoVolumen = "<input id=\"txtNVNego_Mac"+recibos[i].idCorrRecFac+"\" value=\"\" name=\"txtNVNego_Mac"+recibos[i].idCorrRecFac+"\" disabled onclick=\"return entrarTxtNVNego_Mac("+recibos[i].idCorrRecFac+");\" class=\"tdDer\" size=\"6\" maxlength=\"6\" type=\"text\" onkeydown=\"return permiteOnkeyDown(event, \'num\') && enterTxtNVNego_Mac("+recibos[i].idCorrRecFac+",event)\" onblur=\"return salirTxtNVNego_Mac("+recibos[i].idCorrRecFac+");\" />";                
        recibos[i].estadoOriginal = (recibos[i].descEstadoOriginalReciboT.split(" "))[0];
        //VolumenFacturado se agrega autom�ticamente por tener mismo nombre atributo y columna
    }            
    var cant = recibos.length-1;
    $(tablaNego_Mac).setDataJQrid(recibos);
    $(tablaNego_Mac).setSelection(cant, true);
}

function enterTxtNVNego_Mac(id, event){
    if ( event.which == 13 ) {        
        salirTxtNVNego_Mac(id);
    }    
}
function entrarTxtNVNego_Mac(idCorrRecFac){
    radco("#txtNVNego_Mac"+idCorrRecFac, false);
    $("#txtNVNego_Mac"+idCorrRecFac).focus();    
}

function salirTxtNVNego_Mac(idCorrRecFac){    
    var nueVol = $.trim($("#txtNVNego_Mac"+idCorrRecFac).val());
    if(nueVol%1 != 0 ){
        setMensaje("#mensajeNego_Mac", "VOLUMEN NUEVO NO PUEDE SER DECIMAL",3);
        $("#txtNVNego_Mac"+idCorrRecFac).focus();
    }else
    {
    var volumenFacturado = $('#listNego_Mac').getCell(idCorrRecFac, 'volumenFacturado');   
        if(Number(nueVol) >= Number(volumenFacturado)){    
            setMensaje("#mensajeNego_Mac", "VOLUMEN NUEVO "+ nueVol +" DEBE SER MENOR AL VOLUMEN FACTURADO "+volumenFacturado,3);
            $("#txtNVNego_Mac"+idCorrRecFac).focus();
        }
        else{
            radco("#txtNVNego_Mac"+idCorrRecFac, true);
            $("#txtNVNego_Mac"+idCorrRecFac).attr('value',$("#txtNVNego_Mac"+idCorrRecFac).val());    
            $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoVolumen',$("#txtNVNego_Mac"+idCorrRecFac).prop("outerHTML"));            
            setMensaje("#mensajeNego_Mac", "",0);
        }
    }
}

function eliminarRecibosNotaNego_Mac(idCorrRecFac){    
    $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoMonto', ' ');
    for(var j in recibosNotaNego_Mac){
        if(recibosNotaNego_Mac[j].idCorrRecFac == idCorrRecFac){                        
            recibosNotaNego_Mac.splice(j, 1);
            break;
        }
    }
}

function adVINego_Mac(idCorrRecFac, valComb){
    if(valComb=="1"){
        adco("#txtNVNego_Mac"+idCorrRecFac, true);   
        radco("#txtNVNego_Mac"+idCorrRecFac, false);
        adco("#btnImportesNego_Mac"+idCorrRecFac, false);   
        eliminarRecibosNotaNego_Mac(idCorrRecFac);
        $("#txtNVNego_Mac"+idCorrRecFac).attr('value','');        
    }else if(valComb=="2"){
        $("#txtNVNego_Mac"+idCorrRecFac).attr('value','');  
        adco("#txtNVNego_Mac"+idCorrRecFac, false);
        adco("#btnImportesNego_Mac"+idCorrRecFac,true );
        $(tablaNego_Mac).setCell(idCorrRecFac,"nuevoMonto",' ');        
    }else{
        $("#txtNVNego_Mac"+idCorrRecFac).attr('value','');  
        eliminarRecibosNotaNego_Mac(idCorrRecFac);
        adco("#txtNVNego_Mac"+idCorrRecFac, false);
        adco("#btnImportesNego_Mac"+idCorrRecFac, false);        
    }    
    $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoMontob',$("#btnImportesNego_Mac"+idCorrRecFac).prop("outerHTML"));
    $(tablaNego_Mac).setCell(idCorrRecFac, 'nuevoVolumen',$("#txtNVNego_Mac"+idCorrRecFac).prop("outerHTML"));
}

function abrirDialogReciboNego_Mac(idCorrRecFac, codigoFac){
    reiniciarDialogRecibosNego_Mac();
    $("#txtHIdCorrRecFacNego_Mac").val(idCorrRecFac);
    $("#txtHCodigoFacNego_Mac").val(codigoFac);
    $("#dialog-detalleReciboNego_Mac").dialog("open");
}

function llenarTablaConceptosNego_Mac(dataConceptos, totEq){
    
    if(dataConceptos.length!==0){
        jQuery.each(dataConceptos,function(){                     
            var total = this.monto*this.cantidad;
            this.monto=total;            
            this.order = this.numServicio;
            if(this.nuevoMonto=== undefined){
                this.nuevoMonto=total;    
            }
        });                    
        dataConceptos.push({
            nuevoMonto:0,
            monto:0,
            imponible:false,
            descripcionServicio:"<strong>TOTAL</strong>",
            numServicio:P_TOT,
            order:'',
            idCorrRecFac:'0'
        });
        dataConceptos.push({
            nuevoMonto:0,
            monto:0,
            imponible:false,
            descripcionServicio:"<strong>TOTAL DE LA NOTA(NUEVO MONTO - MONTO ORIGINAL)</strong>",
            numServicio:P_DIF,
            order:'',
            idCorrRecFac:'0'
        });                     
    }
    $("#listDetalleNego_Mac").jqGrid('setGridParam',{
        data:dataConceptos
    });
    $("#listDetalleNego_Mac").trigger('reloadGrid');
    ordenarDataNego_Mac();
    actualizarMontosNego_Mac(totEq);
}

function ordenarDataNego_Mac(){
    var tabla = "#listDetalleNego_Mac";
    var conceptos = $(tabla).getGridParam("data");
    conceptos.sort(compareDetalleRecibo_Fac);
    $(tabla).jqGrid('setGridParam',{
        data:conceptos
    });
    $(tabla).trigger('reloadGrid');
}

function actualizarMontosNego_Mac(totalesIguales){
    var tabla = "#listDetalleNego_Mac";
    var servicios = $(tabla).getGridParam("data");
    
    var montoImponibleOrg = Number(0);    
    var montoNoImponibleOrg = Number(0);
    var montoIGVOrg = Number(0);
    var redondeoOrg = Number(0);
    var totalFullOrg = Number(0);
    var totalOrg = Number(0);
    
    var montoImponible = Number(0);
    var montoNoImponible = Number(0);    
    var montoIGV = Number(0);    
    var redondeo = Number(0);
    var totalFull = Number(0);    
    var total = Number(0);
    
    var igvUtilizado = Number(0);
    
    for(var i in servicios){
        if(servicios[i].numServicio === P_TOT || servicios[i].imponible === false){                
            if(servicios[i].numServicio === P_IGV){    
                montoIGVOrg = Number(servicios[i].monto);
                continue;
            }
            if(servicios[i].numServicio === P_RED){    
                redondeoOrg = Number(servicios[i].monto);
                continue;
            }
            continue;
        }        
        montoImponibleOrg+=Number(servicios[i].monto); 
    }
    igvUtilizado = Number((montoIGVOrg/montoImponibleOrg)*100).toFixed(0);
    
    for(var i in servicios){
        if(servicios[i].numServicio === P_TOT || servicios[i].imponible === false){                            
            if(servicios[i].numServicio !== P_DIF &&servicios[i].numServicio !== P_IGV && servicios[i].numServicio !== P_RED && servicios[i].numServicio !== P_TOT){
                montoNoImponible+= Number(servicios[i].nuevoMonto);
                montoNoImponibleOrg+= Number(servicios[i].monto);
                continue;
            }
            continue;
        }        
        montoImponible+=Number(servicios[i].nuevoMonto);         
    }    
    montoImponible=montoImponible.toFixed(2);    
    montoNoImponible=montoNoImponible.toFixed(2);
    montoIGV = Number(montoImponible*igvUtilizado/100).toFixed(2);
    
    montoImponibleOrg=montoImponibleOrg.toFixed(2);
    montoNoImponibleOrg=montoNoImponibleOrg.toFixed(2);
    montoIGVOrg = Number(montoIGVOrg).toFixed(2);
    
    totalFullOrg = parseFloat(montoNoImponibleOrg.valueOf())+parseFloat(montoImponibleOrg.valueOf())+parseFloat(montoIGVOrg.valueOf());    
    totalOrg = totalFullOrg - Math.abs(redondeoOrg);//redondeaMonto(totalFullOrg);    
    redondeoOrg = Number(redondeoOrg).toFixed(2);
    totalOrg = Number(totalOrg).toFixed(2);
    console.log("totalOrg: "+totalOrg);
    var montoTotalFueRedondeadoConCircularAnterior = esMontoTotalConRedondeoAnterior(totalOrg);
    totalFull = parseFloat(montoNoImponible.valueOf())+parseFloat(montoImponible.valueOf())+parseFloat(montoIGV.valueOf());
    if(montoTotalFueRedondeadoConCircularAnterior){
        total = redondeaMontoCircularAnterior(totalFull);
    }else{
        total = redondeaMonto(totalFull);
    }
    redondeo = Number(totalFull - total).toFixed(2);
    
    $(tabla).setCell(P_IGV, 'nuevoMonto', montoIGV);
    $(tabla).setCell(P_RED,  'nuevoMonto', redondeo);
    $(tabla).setCell(P_TOT, 'nuevoMonto', total);     
    $(tabla).setCell(P_TOT, 'monto', totalOrg);
    if(totalesIguales!== undefined && totalesIguales===true){
        $(tabla).setCell(P_TOT, 'monto', totalOrg);
        $(tabla).setCell(P_RED,  'monto', Math.abs(redondeoOrg));
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
        $(tabla).setCell(P_DIF, 'monto', null,0);
    }    
    var totalOriginal = $(tabla).getCell(P_TOT, 'monto');
    var dif = Number(total-totalOriginal).toFixed(2);
    $("#lblResultadoNego_Mac").html("SE GENERAR&Aacute; UNA ");
    if(dif>0){
        $("#lblResultadoNego_Mac").show();
        $("#lblResultadoNotaNego_Mac").html("NOTA DE DEBITO");
        $("#txtHResultadoNotaNego_Mac").val("2");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    }else if(dif<0){
        $("#lblResultadoNego_Mac").show();
        $("#lblResultadoNotaNego_Mac").html("NOTA DE CREDITO");
        $("#txtHResultadoNotaNego_Mac").val("1");
        $(tabla).setCell(P_DIF, 'nuevoMonto', dif);
    }else{
        $("#lblResultadoNego_Mac").show();
        $("#txtHResultadoNotaNego_Mac").val("0");
        $("#lblResultadoNotaNego_Mac").html("---");
        $(tabla).setCell(P_DIF, 'nuevoMonto', 0);
    }    
    $(tabla).trigger("reloadGrid");
}

function obtenerReciboNego_Mac(idCorrRecFac, codigo){
    var url = "detalleReciboFacturacionNegociacion.htm";
    ajaxGeneral(url, {
        idCorrRecFac: idCorrRecFac
    }, 
    function(){        
        setMensaje("#mensajeReciboNego_Mac", "BUSCANDO RECIBO... "+codigo,1);
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var dataRecibo=JSON.parse(datar);
                var dataConceptos=dataRecibo.detalleServConcs; 
                llenarTablaConceptosNego_Mac(dataConceptos, true);
                setMensaje("#mensajeReciboNego_Mac", mensaje,2);
            },function(mensaje){
                setMensaje("#mensajeNego_Mac", mensaje,0);
            },function(mensaje){
                setMensaje("#mensajeNego_Mac", mensaje,0);
            }, true);
    }, function(a,b,errorThrow){
        setMensaje("#mensajeReciboNego_Mac", errorThrow,0);
    }, function(){
        
        });
}

function actualizarMontoNego_Mac(){
    var montoTotal = 0.00;
    var listaRecibos = $(tablaNego_Mac).getGridParam('data');
    var cantSel = 0;
    
    for(var i in listaRecibos){
        if(listaRecibos[i].sel==="SI"){
            montoTotal = parseFloat(montoTotal)+parseFloat(listaRecibos[i].montoPendiente);
            cantSel++;
        }
    }        
    $("#txtCantRecibosNego_Mac").html(cantSel);
}
function tieneElementosSeleccNego_Mac(){
    
    var data = $(tablaNego_Mac).getGridParam('data');    
    var array = [];    
    for(var i in data){
        if(data[i].sel === "SI"){
            array.push(data[i].id);
        }
    }
    if(array.length >0){
        return true;
    }
    else {
        return false;
    }
}
function tieneVolumenNuevoMontoSeleccNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');    
    var flag = false;
    for(var i in data){
        if(data[i].sel === "SI"){
            if(data[i].nuevoMonto==="" && data[i].nuevoVolumen==="")
                flag = true;
            break;
        }
    }
    return flag;
}

function reiniciarDialogRecibosNego_Mac(){
    $("#listDetalleNego_Mac").clearGridData();
    $("#listDetalleNego_Mac").trigger('reloadGrid');
    $("#lblResultadoNego_Mac").html("SE GENERAR&Aacute; UNA");
    $("#lblResultadoNotaNego_Mac").html("");
    $("#txtHIdCorrRecFacNego_Mac").val("");
    $("#txtHCodigoFacNego_Mac").val("");
}

function crearTablaNotaNego_Mac(){
    var lastSel;
    var boo=false;
    var tabla = "#listDetalleNego_Mac";
    jQuery(tabla).jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 500,
        rowList: [500],
        colNames:['N\u00B0 Servicio','Serv','Descripcion', 'Monto Original', 'Nuevo Monto','IMPONIBLE','idCorrRecFac'],
        colModel:[
        {
            name:'order',
            index:'order', 
            width:1,            
            align:"center", 
            sorttype:"int",
            sortable:false
        },
        {
            name:'numServicio',
            index:'numServicio', 
            width:1,
            key:true,
            hidden:true,
            align:"center", 
            sortable:false
        },
        {
            name:'descripcionServicio',
            index:'descripcionServicio', 
            width:3,
            align:"left", 
            sortable:false
        },
        {
            name:'monto',
            index:'monto', 
            width:1,
            align:"right", 
            sortable:false,
            formatter:'number'
        },
        {
            name:'nuevoMonto',
            index:'nuevoMonto', 
            width:1,
            align:"right",            
            sortable:false,
            editable:true,
            editrules:{
                number: true,                
                required:true,
                integer:false,
                minValue:0
            },
            editoptions:{
                dataEvents:[
                {
                    type: 'keydown',                     
                    fn: function(e) {                        
                        var p = permiteOnkeyDown(e, "num");
                        if(p && (e.keyCode ? e.keyCode : e.which) === 13){
                            jQuery(tabla).saveRow(lastSel,true,'clientArray');                                                    
                            actualizarMontosNego_Mac();
                        }
                        return p;
                    }
                },{
                    type:'blur',
                    fn:function(e) {
                        jQuery(tabla).saveRow(lastSel,true,'clientArray');
                        actualizarMontosNego_Mac();                        
                    }
                }
                ]
            },
            formatter:'number'
        },{
            name:'imponible',
            index:'imponible', 
            sortable:false, 
            width:1,
            align:"right",
            hidden:true
        },{
            name:'idCorrRecFac',
            index:'idCorrRecFac',             
            hidden:true            
        }
        ],        
        viewrecords: true,        
        loadtext:'cargando',
        emptyrecords: 'No hay resultados',
        onSelectRow: function(id){   
            if(editarTablaNego_Mac!==true){
                return;
            }
//            var servicios = $(tabla).getGridParam("data");
//            for(var i in servicios){                  
//                if(id==servicios[i].numServicio&&servicios[i].imponible===false){
//                    return;
//                }                
//            }      
            if(!esConceptoParaRefacturar(id)){
                return;
            }
            if((id && id!==lastSel)||!boo){                    
                jQuery(tabla).saveRow(lastSel,true,'clientArray');   
                jQuery(tabla).editRow(id,true);
                boo=false;
            }  
            lastSel=id
        },
        afterInsertRow:function (rowid,rowdata,rowelem){
//            if(rowdata.imponible !== true){
            if(!esConceptoParaRefacturar(rowid)){
                var color ='rgb(255,255,120)';
                if(rowdata.numServicio==P_TOT||rowdata.numServicio==P_DIF){
                    color = 'rgb(147,198,131)';
                }
                $("#"+rowid).find('td').each(function(i){
                    $(this).parent().css('background', color);                                                            
                });                
            }
            if(rowdata.numServicio == P_DIF){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){
                        case 2:
                            $(this).attr('colspan','2');
                            break;
                        case 3:
                            $(this).css('display','none');
                            break;
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }                          
                });                 
            }
            if(rowdata.numServicio == P_TOT){                    
                $("#"+rowid).find('td').each(function(i){
                    switch(i){                        
                        case 3:                            
                        case 4:
                            $(this).css('font-weight','bold');
                            $(this).css('font-size','13px');
                            break;
                    }
                });                 
            }
        },        
        caption: "DETALLE DEL RECIBO" 
    });
    $.addBtnImprimir(tabla);
}

function numRecibosSeleccionadoNoTienenModoSeleccionadoNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoNoTienenModoSeleccionado=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="0"){
                numRecibosSeleccionadoNoTienenModoSeleccionado++;
            }
        }
    return numRecibosSeleccionadoNoTienenModoSeleccionado;
}

function numRecibosSeleccionadoModoVolumenVacioNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenVacio=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="1"){
                if($.trim($("#txtNVNego_Mac"+data[i].idCorrRecFac).val())==="")
                    numRecibosSeleccionadoModoVolumenVacio++;
            }
        }
    return numRecibosSeleccionadoModoVolumenVacio;
}

function numRecibosSeleccionadoModoImportesVacioNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoImportesVacio=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="2"){
                if($.trim(data[i].nuevoMonto)==="")
                    numRecibosSeleccionadoModoImportesVacio++;
            }
        }
    return numRecibosSeleccionadoModoImportesVacio;
}

function numRecibosSeleccionadoModoVolumenDecimalNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenDecimal=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="1"){
                var nueVol=$.trim($("#txtNVNego_Mac"+data[i].idCorrRecFac).val());
                if(nueVol%1 != 0)
                    numRecibosSeleccionadoModoVolumenDecimal++;
            }
        }
    return numRecibosSeleccionadoModoVolumenDecimal;
}

function numRecibosSeleccionadoModoVolumenMayorAVolumenFacturadoNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="1"){
                var nueVol=$.trim($("#txtNVNego_Mac"+data[i].idCorrRecFac).val());                
                var volumenFacturado = $('#listNego_Mac').getCell(data[i].idCorrRecFac, 'volumenFacturado');   
                if(Number(nueVol) >= Number(volumenFacturado))
                    numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado++;
            }
        }
    return numRecibosSeleccionadoModoVolumenMayorAVolumenFacturado;
}

function numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturadoNego_Mac(){
    var data = $(tablaNego_Mac).getGridParam('data');
    var numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado=0;
    for(var i in data)
        if(data[i].sel === "SI"){
            if($("#cmbSelModoNego_Mac"+data[i].idCorrRecFac).val()==="2"){
                var nuevoMonto=$.trim($('#listNego_Mac').getCell(data[i].idCorrRecFac, 'nuevoMonto'));                
                var montoFacturado = $('#listNego_Mac').getCell(data[i].idCorrRecFac, 'montoPendiente');   
                if(Number(nuevoMonto) >= Number(montoFacturado))
                    numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado++;
            }
        }
    return numRecibosSeleccionadoModoImportesMontoNuevoMayorIgualMontoFacturado;
}

function analisisClienteDeAcuerdo() {
    var analisisClienteDeAcuerdo = $('#txtAnalisisNegRes_Mac').val();
    analisisClienteDeAcuerdo = analisisClienteDeAcuerdo + "<br/>PROPUESTA DE LA EPS<br/>";
    analisisClienteDeAcuerdo = analisisClienteDeAcuerdo + $("#txtPropuestaEPSNego_Mac").val();
    analisisClienteDeAcuerdo = analisisClienteDeAcuerdo + "<br/>PROPUESTA DEL RECLAMANTE<br/>";
    analisisClienteDeAcuerdo = analisisClienteDeAcuerdo + $("#txtPropuestaReclamanteNego_Mac").val();
    analisisClienteDeAcuerdo = analisisClienteDeAcuerdo + "<br/>";
    return analisisClienteDeAcuerdo;
}
function resuelveClienteDeAcuerdo() {
    var resuelveClienteDeAcuerdo = "ART�CULO �NICO<br/>";
    resuelveClienteDeAcuerdo = resuelveClienteDeAcuerdo + $("#txtPuntosDeAcuerdoNego_Mac").val();
    resuelveClienteDeAcuerdo = resuelveClienteDeAcuerdo + "<br/>";
    return resuelveClienteDeAcuerdo;
}

    
