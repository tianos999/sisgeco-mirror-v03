//PK
function inicia_rec_PagarReciboFacturacionCheque(isCajeroCerrado,isUsuarioEsRecaudador,isCajaDiaAnteriorCerrada,listaBancos){ 
    //    $("#div_2_PRFC").hide();
    $("#txt_numInscripcion_PRFC").focus();
    $("#divcancelarReciboPRFC").hide();
    $("#btn_buscarRecibo_PRFC").button();
    $("#trEstablecimientoPRFC").hide();
    $("#lbl_establecimientoPRFC").html("&nbsp;");
    estilizaBoton("#btn_buscarRecibo_PRFC", BTN.BUSCAR);
    $("#btn_cancelarrecibo_PRFC").button();
    estilizaBoton("#btn_cancelarrecibo_PRFC", BTN.ACEPTAR);
    $("#btn_cancelarrecibo_PRFC").button('option','disabled',true);
    $("#txtImporteEntregado_PRFC").attr("disabled",true);
    saltoSiguiente("#txt_numInscripcion_PRFC", "#btn_buscarRecibo_PRFC");    
    saltoSiguiente("#txtNumCheque_PRFC", "#txtMontoCheque_PRFC");    
    saltoSiguiente("#txtMontoCheque_PRFC", "#txtIdBanco_PRFC","num",2);    
    saltoSiguiente("#txtIdBanco_PRFC", "#txtImporteEntregado_PRFC",'num',null,function(){
        $("#lblVueltoCalculado_PRFC").html("");
        if (trim($("#txtImporteEntregado_PRFC").val()).length!=0)
        {  
            var vuelto = $("#txtImporteEntregado_PRFC").val() - $("#txtTotal_PRFC").val();
            if(vuelto >= 0){      
                $("#lblVueltoCalculado_PRFC").html(redondea(vuelto, 2));
                $("#btn_cancelarrecibo_PRFC").button('option','disabled',false);
                setMensaje("#mensaPRFC", "REVISE VUELTO", 2);
            }
            else //if(trim($("#txtImporteEntregado_PRFC").val()!=0))
            {
                setMensaje("#mensaPRFC", "IMPORTE ENTREGADO DEBE SER MAYOR AL TOTAL A PAGAR", 3);
                $("#btn_cancelarrecibo_PRFC").button('option','disabled',true);
            }
        }
        else{
            $("#btn_cancelarrecibo_PRFC").button('option','disabled',false);
            setMensaje("#mensaPRFC", "RECIBO FACTURACION PENDIENTE DE PAGO", 2);
        }
    });
    buscaEscogeSuministro({
        input:'#txt_numInscripcion_PRFC',
        btn:'#btn_buscarRecibo_PRFC'
    });
    obtenerGrupos("#txtIdGrupo_PRFC", "#txtDescGrupo_PRFC", "#btn_buscarRecibo_PRFC", false);
    cargaDataAutoComp(listaBancos,"#txtIdBanco_PRFC","#txtDescBanco_PRFC","#btn_cancelarrecibo_PRFC");
    //obtener("#txtIdGrupo_PRFC", "#txtDescGrupo_PRFC", "#btn_buscarRecibo_PRFC", false);
    $("#rbtNumInscrip_PRFC").click(function(){
        if($("#rbtNumInscrip_PRFC").is(":checked")){
            
            $("#txt_numInscripcion_PRFC").attr("disabled",false);
            $("#txtIdGrupo_PRFC").attr("disabled",true);            
            
            $("#mensaPRFC").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
            $("#txt_numInscripcion_PRFC").val('');
            //            $("#div_1_PRFC").fadeIn();
            //            $("#div_2_PRFC").hide();
            //            $("#tablaCajaMensajesEMR_fac").hide();
            $("#txt_numInscripcion_PRFC").focus();
            $("#txtIdGrupo_PRFC").val("");
            $("#txtDescGrupo_PRFC").val("");
            resetearCampos_PRFC();
        }
    });
    $("#rbtGrupo_PRFC").click(function(){
        if($("#rbtGrupo_PRFC").is(":checked")){
            
            $("#txtIdGrupo_PRFC").attr("disabled",false);
            $("#txt_numInscripcion_PRFC").attr("disabled",true);
            
            $("#mensaPRFC").html("<span class='lbinfo'>SELECCI0NE UN GRUPO</span>");
            $("#txtIdGrupo_PRFC").val('');
            $("#txtDescGrupo_PRFC").val('');            
            //            $("#div_2_PRFC").fadeIn();
            //            $("#div_1_PRFC").hide();
            //            $("#tablaCajaMensajesEMR_fac").hide();
            $("#txtIdGrupo_PRFC").focus(); 
            $("#txt_numInscripcion_PRFC").val("");
            resetearCampos_PRFC();
        }
    });
    jQuery("#tbRecFac_PRFC").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'680',
        rowNum: 10,
        rowList: [10],
        colNames:['N&deg; RECIBO', 'N&deg; INSCRIPCI&Oacute;N','ID CORRELATIVO RECIBO','CLIENTE', 'MONTO', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:100,
            align:"center",
            sortable:false
        },
        {
            name:'numInscripcion',
            index:'numInscripcion', 
            width:100,
            align:"center",
            hidden:true
        },
        {
            name:'idCorrRecibo',
            index:'idCorrRecibo', 
            width:100,
            align:"center",
            hidden:true
        },  
        {
            name:'nombreUsuario',
            index:'nombreUsuario', 
            width:300,
            align:"left"
        },
        {
            name:'importeTotalRecibo',
            index:'importeTotalRecibo', 
            width:100,
            align:"right"
        },
        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:25,
            align:'center'
        }
        ],
        pager: "#ptbRecFac_PRFC",
        viewrecords: true,
        loadtext:'Cargando',
        emptyrecords: 'No hay resultados',
        caption: "RECIBO(S) DE FACTURACI&Oacute;N" 
    });
    $.addBtnImprimir("#tbRecFac_PRFC");
        
    crearDialogMensajeConfirmacion( "#dialog-ConfirmaPagarPRFC_REC" , null, function(){
        pagarReciboFacturacionCheque();
    }, 
    null, "\u00BFDESEA PAGAR EL(LOS) RECIBO(S)?");
    $("#btn_cancelarrecibo_PRFC").click(function(){
        if($.trim($("#txtNumCheque_PRFC").val())=="" || $.trim($("#txtMontoCheque_PRFC").val())=="" || $.trim($("#txtIdBanco_PRFC").val())=="" ){
            if($.trim($("#txtNumCheque_PRFC").val())==""){
                setMensaje("#mensaPRFC", "Ingrese el n&uacute;mero de cheque", 3);
                $("#txtNumCheque_PRFC").focus();
            }else {
                if($.trim($("#txtMontoCheque_PRFC").val())==""){
                    setMensaje("#mensaPRFC", "Ingrese el monto del cheque", 3);
                    $("#txtMontoCheque_PRFC").focus();
                }else{
                    setMensaje("#mensaPRFC", "Seleccione el banco", 3);
                    $("#txtIdBanco_PRFC").focus();
                }
               
                        
            }
                    
        //$("#txtIdTipoPago_CANNOT").focus();
        }else {
            if(parseFloat($("#txtMontoCheque_PRFC").val())<parseFloat($("#txtTotal_PRFC").val())){
                setMensaje("#mensaPRFC", "Monto del cheque no puede ser menor al monto total a pagar", 3);
                $("#txtMontoCheque_PRFC").focus();
            }
            else{
                dialogPagarReciboFacturacionCheque();
            }
        }  
    });    
    $("#divcancelarReciboPRFC").show();
    //$("#txt_codigoreciboNota1").focus();

    if(eval(isCajeroCerrado)){
        setMensaje("#mensaPRFC","YA SE EFECTU&Oacute; CIERRE DE CAJA", 3);
        $("#btn_buscarRecibo_PRFC").button("option","disabled",true);
        $("#rbtNumInscrip_PRFC").attr("disabled",true);
        $("#rbtGrupo_PRFC").attr("disabled",true);
    }
    {
        if(isUsuarioEsRecaudador!="true"){
            setMensaje("#mensaPRFC",isUsuarioEsRecaudador, 3);
            $("#btn_buscarRecibo_PRFC").button("option","disabled",true);
            $("#txt_codigoreciboREC1").attr("disabled",true);
            $("#txt_codigoreciboREC2").attr("disabled",true);
            $("#txt_codigoreciboREC3").attr("disabled",true);
        }else{
            if(isCajaDiaAnteriorCerrada!="true"){
                setMensaje("#mensaPRFC",isCajaDiaAnteriorCerrada, 3);
                $("#btn_buscarRecibo_PRFC").button("option","disabled",true);
                $("#txt_codigoreciboREC1").attr("disabled",true);
                $("#txt_codigoreciboREC2").attr("disabled",true);
                $("#txt_codigoreciboREC3").attr("disabled",true);
            }
        }
    }
}

function dialogPagarReciboFacturacionCheque(){
    $("#dialog-ConfirmaPagarPRFC_REC").dialog("open");
}
function pagarReciboFacturacionCheque(){
    $("#mensaPRFC").html('<span class="lbinfo">PAGANDO RECIBO(S) DE FACTURACION...</span>');
    $("#btn_buscarRecibo_PRFC").blur();
    //var idTipoPago=$.trim($("#txtIdTipoPago_CANNOT").val());
    var exito = false;
    var recibos=jQuery("#tbRecFac_PRFC").jqGrid('getCol','id',false);
    //    for (var i = 1; i < recibos.length; i++) {
    //                    alert(columna[i])
    //    }
    
    ajaxGeneral("pagarReciboFacturacionCheque.htm", {
        num_cheque:$("#txtNumCheque_PRFC").val(),
        id_banco:$("#txtIdBanco_PRFC").val(),
        monto:$("#txtMontoCheque_PRFC").val(),
        idTipoPago:2,
        listaRecibos:JSON.stringify(recibos)
    }, function(){
        adcoui("#btn_cancelarrecibo_PRFC", false);
        adcoui("#btn_buscarRecibo_PRFC", false);  
    },
    function(datar){
       
        ejecutarSuccessDefault(datar,
            function(mensaje , datar){
                var data = JSON.parse(datar);
                $("#mensaPRFC").html(mensaje);
                //$("#txt_codigoreciboNota1").focus();                    
                exito = true;
                imprimirTicket_PRFC(data.idCorrTicket);
            },function(mensaje){
                $("#mensaPRFC").html(mensaje);
            //$("#txt_codigoreciboNota1").focus();
            },function(mensaje){
                $("#mensaPRFC").html(mensaje);
            //$("#txt_codigoreciboNota1").focus();
            });
        adcoui("#btn_buscarRecibo_PRFC", true);
        
    }, function(){}, function(){            
        if(exito===false){
            adcoui("#btn_cancelarrecibo_PRFC", true);
        }
    });
}
var tipo_busqueda_anterior=0;
function buscarReciboFacturacion(){
    
    $("#id_recan_PRFC").val("");
    $("#lbl_clientePRFC").html("");
    $("#lbl_direccionPRFC").html("");
    $("#id_solicitud_PRFC").val("");
    $("#lblVueltoCalculado_PRFC").html("");
    $("#txtImporteEntregado_PRFC").val("");
    
    idRecFac="";
    
    var tipo_busqueda=0;
    var inscripcion_grupo;
    var comp_PRFC;
    if($("#rbtNumInscrip_PRFC").is(":checked")){
        comp_PRFC = [{
            id:"#txt_numInscripcion_PRFC" , 
            descripcion : "N&Uacute;MERO_INSCRIPCI&Oacute;N"
        }];
        inscripcion_grupo=$.trim($("#txt_numInscripcion_PRFC").val());
        tipo_busqueda=1;  
    }
    if($("#rbtGrupo_PRFC").is(":checked")){
        comp_PRFC = [
        {
            id:"#txtIdGrupo_PRFC" , 
            descripcion : "GRUPO"
        }];
        inscripcion_grupo=$.trim($("#txtIdGrupo_PRFC").val());
        tipo_busqueda=2;
    }
    var mensaje = evaluarCamposVacios(comp_PRFC);
    if($.trim(mensaje).length!=0){  
        $("#mensaPRFC").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{
        
        $("#trEstablecimientoPRFC").hide();
        $("#lbl_establecimientoPRFC").html("&nbsp;");
        
        ajaxGeneral("buscarReciboFacturacionCheque.htm", {        
            inscripcion_grupo:inscripcion_grupo,            
            tipo_busqueda:tipo_busqueda
        }, 
        function(){
            adcoui("#btn_buscarRecibo_PRFC", false);
            adcoui("#btn_cancelarrecibo_PRFC", false);
            $("#txtTotal_PRFC").val("");
            $("#btn_buscarRecibo_PRFC").unbind();
            $("#mensaPRFC").html('<span class="lbinfo2">BUSCANDO RECIBO DE FACTURACI&Oacute;N...</span>');
            // (tipo_busqueda==2)?$("#tbRecFac_PRFC").clearGridData():$("#txt_numInscripcion_PRFC").focus();
            $("#tbRecFac_PRFC").clearGridData();
            $("#txt_numInscripcion_PRFC").focus();
       
        }, function(datar){
            adcoui("#btn_cancelarrecibo_PRFC", true)
            ejecutarSuccessDefault(datar,
                function(mensaje , miData){
                    $("#mensaPRFC").html(mensaje);
                    var datat=JSON.parse(miData);
                    if(datat.length>0){
                        for(var i in datat){                      
                            cargaTablaReciboFacturacion(datat[i],datat[i].id); 
                        }                        
                    }
                    $("#txtNumCheque_PRFC").val('');
                    $("#txtNumCheque_PRFC").attr("disabled",false);
                    $("#txtIdBanco_PRFC").val('');
                    $("#txtIdBanco_PRFC").attr("disabled",false);
                    $("#txtMontoCheque_PRFC").val('');
                    $("#txtMontoCheque_PRFC").attr("disabled",false);
                    $("#txtNumCheque_PRFC").focus();

                },function(mensaje){
                    $("#mensaPRFC").html(mensaje);
                    if (jQuery("#tbRecFac_PRFC").jqGrid('getGridParam', 'records')==0)adcoui("#btn_cancelarrecibo_PRFC", false);

                
                },function(mensaje){
                    $("#mensaPRFC").html(mensaje);
                    if (jQuery("#tbRecFac_PRFC").jqGrid('getGridParam', 'records')==0)adcoui("#btn_cancelarrecibo_PRFC", false);

                });
        }, function(){}, function(){
            adcoui("#btn_buscarRecibo_PRFC", true);        
        });
        
        tipo_busqueda_anterior=tipo_busqueda;
    }    
}
var idRecFac="";
function cargaTablaReciboFacturacion(miData,selected,disabled){    
    var tbReciboFacturacion  = getItemFromJQGRID("#tbRecFac_PRFC", selected);
    if(tbReciboFacturacion !==null){
        idRecFac=idRecFac+tbReciboFacturacion.id+", ";
        $("#mensaPRFC").html("<span class='lbFracaso'>RECIBO(S) DE FACTURACI&Oacute;N "+ idRecFac + " YA AGREGADO(S)</span>");        
        return;
    }
    var modo ="";
    if(disabled !==undefined && disabled !==null ){
        modo = disabled? "disabled":"";
    }
    miData.importeTotalRecibo=(miData.importeTotalRecibo).toFixed(2);
    miData.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 "+modo+" id='btnDelISS_Mac'"+selected+" onclick='eliminarFila_PRFC(\""+selected+"\")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";    
    //  Number(redondea(importe/(1+igv), 2));
    //$("#tbRecFac_PRFC").clearGridData();    
    $("#tbRecFac_PRFC").addRowData($("#tbRecFac_PRFC").getGridParam('records'),miData,'last');
    //    $("#tbRecFac_PRFC").jqGrid('setGridParam',{ 
    //        data: miData
    //    });
    $("#tbRecFac_PRFC").trigger('reloadGrid');        
    actualizarPrecios_PRFC();
    
}
function actualizarPrecios_PRFC(){
    var dataTmp = [];
    var importe=0;                        
    dataTmp= eval($("#tbRecFac_PRFC").getGridParam('data'));
    
    var tot="#txtTotal_PRFC";     
    for(var i in dataTmp){
        importe= Number(importe)+Number(dataTmp[i].importeTotalRecibo);
    }
    
    var total = Number(redondeaMonto(importe)).toFixed(2);

    $(tot).val(total);        
}
function eliminarFila_PRFC(id){    
    var dataTmp = [];
    ($("#tbRecFac_PRFC").delRowData(id))?setMensaje("#mensaPRFC", "Recibo "+ id+ " quitado de la lista", 1):setMensaje("#mensaPRFC", "Recibo "+ id+ " no se quit&oacute; ning&uacute;n recibo", 1);
    $("#tbRecFac_PRFC").trigger('reloadGrid');          

    actualizarPrecios_PRFC();

    if (jQuery("#tbRecFac_PRFC").jqGrid('getGridParam', 'records')==0){
        adcoui("#btn_cancelarrecibo_PRFC", false);
        $("#txtNumCheque_PRFC").attr("disabled",true);
        $("#txtIdBanco_PRFC").attr("disabled",true);        
        $("#txtMontoCheque_PRFC").attr("disabled",true);                
    }
}
function resetearCampos_PRFC() {
    $("#txtNumCheque_PRFC").val("");
    $("#txtNumCheque_PRFC").attr("disabled",true);
    $("#txtMontoCheque_PRFC").val("");
    $("#txtMontoCheque_PRFC").attr("disabled",true);
    $("#txtIdBanco_PRFC").val("");
    $("#txtIdBanco_PRFC").attr("disabled",true);
    $("#txtDescBanco_PRFC").val("");
    $("#tbRecFac_PRFC").clearGridData();
    $("#btn_cancelarrecibo_PRFC").button("option","disabled",true);
}

function imprimirTicket_PRFC(idCorrTicket){
    imprimirTicket(idCorrTicket,false);
}