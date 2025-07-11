/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaColateralesCRC_Mac="#tablaColateralesCRC_Mac";
function inicializar_mac_consultarColateral(listaTipoDocSolicitante){
    crearComponentesCRC_Mac(listaTipoDocSolicitante);
    asignarEventosCRC_Mac();
}

function crearComponentesCRC_Mac(listaTipoDocSolicitante){    
    $("#txtNumReciboCRC_Mac").focus();    
    $('#div_2_BusquedaColateralCRC_Mac').hide();
    $('#div_3_BusquedaColateralCRC_Mac').hide();
    $("#btnBuscarCRC_Mac").button();
    estilizaBoton("#btnBuscarCRC_Mac", BTN.BUSCAR);
    $("#txtNumReciboCRC_Mac").mask("*999-99999999-99",{
        placeholder:"0"
    });
    crearTablaColateralesCRC_Mac();
    buscaEscogeDocumento({
        input:"#txtNumSolicitudCRC_Mac",
        btn:"#btnBuscarCRC_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    buscaEscogeCliente({
        input:'#txtNumDocCRC_Mac',
        btn:"#btnBuscarCRC_Mac",
        idTipoDoc:"#txtIdTipoDocCRC_Mac",
        descTipoDoc:"#txtDescTipoDocCRC_Mac"
    });
    cargaDataAutoComp(listaTipoDocSolicitante, "#txtIdTipoDocCRC_Mac", "#txtDescTipoDocCRC_Mac", "#txtNumDocCRC_Mac", 
        function(id){
            setMaxLengthToTextNumDoc("#txtIdTipoDocCRC_Mac", "#txtNumDocCRC_Mac");
            var longitud = $("#txtNumDocCRC_Mac").attr("maxlength");
            if($("#txtNumDocCRC_Mac").val().length >longitud){
                $("#txtNumDocCRC_Mac").val("");
            }
        },1, '3007');
}

function asignarEventosCRC_Mac(){
    $("#btnBuscarCRC_Mac").click(function(){
        evaluarBusquedaColateralCRC_Mac();
    }); 
    $("#rbtRadioNumRecicboCRC_Mac").click(function(){
        if($("#rbtRadioNumRecicboCRC_Mac").is(":checked")){
            $('#div_1_BusquedaColateralCRC_Mac').fadeIn();
            $('#div_2_BusquedaColateralCRC_Mac').hide();
            $('#div_3_BusquedaColateralCRC_Mac').hide();
            $("#div_opc_BusquedaColateralCRC_Mac").removeClass("w35");
            $("#div_opc_BusquedaColateralCRC_Mac").addClass("w45");
            setMensaje("#mensajeCRC_Mac", "INGRESE N\xdaMERO DE RECIBO COLATERAL", 1);
            $('#txtNumReciboCRC_Mac').focus();            
        }    
    });
    $("#rbtRadioSolicitudCRC_Mac").click(function(){
        if($("#rbtRadioSolicitudCRC_Mac").is(":checked")){
            $('#div_1_BusquedaColateralCRC_Mac').hide();
            $('#div_2_BusquedaColateralCRC_Mac').fadeIn();
            $('#div_3_BusquedaColateralCRC_Mac').hide();
            $("#div_opc_BusquedaColateralCRC_Mac").removeClass("w35");
            $("#div_opc_BusquedaColateralCRC_Mac").addClass("w45");
            setMensaje("#mensajeCRC_Mac", "INGRESE N\xdaMERO DE SOLICITUD", 1);
            $('#txtNumSolicitudCRC_Mac').focus();            
        }    
    });   
    $("#rbtRadioClienteCRC_Mac").click(function(){
        if($("#rbtRadioClienteCRC_Mac").is(":checked")){
            $('#div_1_BusquedaColateralCRC_Mac').hide();
            $('#div_2_BusquedaColateralCRC_Mac').hide();
            $('#div_3_BusquedaColateralCRC_Mac').fadeIn();
            $("#div_opc_BusquedaColateralCRC_Mac").removeClass("w45");
            $("#div_opc_BusquedaColateralCRC_Mac").addClass("w35");
            setMensaje("#mensajeCRC_Mac", "SELECCIONE TIPO DOCUMENTO E INGRESE N\xdaMERO", 1);
            $('#txtIdTipoDocCRC_Mac').focus();            
        }    
    });   
    saltoSiguiente("#txtNumReciboCRC_Mac", "#btnBuscarCRC_Mac");
    saltoSiguiente("#txtNumSolicitudCRC_Mac", "#btnBuscarCRC_Mac");
    saltoSiguiente("#txtNumDocCRC_Mac", "#btnBuscarCRC_Mac");
}

function evaluarBusquedaColateralCRC_Mac(){    
    limpiarDatosCRC_Mac();
    var opcion=$("input[name=miRadioConsColateralCRC_Mac]:checked").val();
    var numSolicitud=0,numRecibo=0,idTipoDoc='',numDoc='';
    switch(opcion){
        case '1':
            numRecibo = $("#txtNumReciboCRC_Mac").val().toUpperCase();
            var nr_numrecibo=Number(numRecibo.split("-")[1]);
            var nr_verificacion=Number(numRecibo.split("-")[2]);
            if(isNaN(nr_numrecibo) || isNaN(nr_verificacion) || nr_numrecibo==0 || nr_verificacion==0){
                setMensaje("#mensajeCRC_Mac","N&Uacute;MERO DE RECIBO COLATERAL INCORRECTO", 3);
                $("#txtNumReciboCRC_Mac").focus();
                return;
            }
            break;
        case '2':
            numSolicitud = $("#txtNumSolicitudCRC_Mac").val();    
            if(numSolicitud.length==0){
                setMensaje("#mensajeCRC_Mac","CAMPO FALTANTE: N&Uacute;MERO DE SOLICITUD", 3);
                $("#txtNumSolicitudCRC_Mac").focus();
                return;
            }            
            break;
        case '3':
            var comp = [{
                    id:"#txtIdTipoDocCRC_Mac",
                    descripcion:"TIPO_DOCUMENTO"
                },{
                    id:"#txtNumDocCRC_Mac",
                    descripcion:"NUMERO_DOCUMENTO"
                }];
            var mensaje = evaluarCamposVacios(comp);
            if($.trim(mensaje).length!=0){
                setMensaje("#mensajeCRC_Mac","CAMPOS FALTANTES: "+mensaje, 3);
                return;
            }
            idTipoDoc=$("#txtIdTipoDocCRC_Mac").val();
            numDoc=$("#txtNumDocCRC_Mac").val();
            break;
    }
    buscarColateralCRC_Mac(opcion,numRecibo,numSolicitud,idTipoDoc,numDoc);
}

function crearTablaColateralesCRC_Mac(){  
    $(tablaColateralesCRC_Mac).html("<table id='listColateralesCRC_Mac'></table><div id='plistColateralesCRC_Mac'></div>");    
    var c = ['N\xB0 Recibo','Cliente','Direcci\xf3n','N\xb0 Sol.','Fec. Vencim.','Estado','Total','Imprimir'];
    var cm = [
    {
        name:'num_reccol',
        index:'num_reccol', 
        width:3, 
        align:'center',
        key:true
    },{
        name:'cliente',
        index:'cliente', 
        width:6, 
        align:'left'
    },{
        name:'direccion',
        index:'direccion', 
        width:6, 
        align:'left'
    },{
        name:'num_solicitud',
        index:'num_solicitud', 
        width:2, 
        align:'center'
    },{
        name:'fec_vencimiento',
        index:'fec_vencimiento', 
        width:3, 
        align:'center'
    },{
        name:'desc_estado_reccol',
        index:'desc_estado_reccol', 
        width:3, 
        align:'center'
    },{
        name:'monto_total_reccol',
        index:'monto_total_reccol', 
        width:3, 
        align:'center'
    },{
        name:'btn_imprimir_reccol',
        index:'btn_imprimir_reccol', 
        width:2, 
        align:'center'
    }];
    var data=[];
    jQuery("#listColateralesCRC_Mac").jqGrid({
        data: data,
        datatype: "local",
        height: "auto",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        rowList: [10,15,25],
        width:700,
        rowNum:100000,
        colNames:c,
        colModel:cm,
        pager: "#plistColateralesCRC_Mac",
        viewrecords: true,
        sortname: 'numrecibo',
        caption:"Listado de Recibos Colaterales",
        hidegrid: false
    });   
    $.addBtnImprimir("#listColateralesCRC_Mac");
}
function limpiarDatosCRC_Mac(){
    setMensaje("#mensajeCRC_Mac","", 1);
    
    $("#listColateralesCRC_Mac").clearGridData();
    $("#listColateralesCRC_Mac").trigger('reloadGrid');
}
function buscarColateralCRC_Mac(opcion,numRecibo,numSolicitud,idTipoDoc,numDoc){
     var dataToSend = {
        opcBusqueda:opcion,
        numRecibo:numRecibo,
        numSolicitud : numSolicitud,
        idTipoDoc:idTipoDoc,
        numDoc:numDoc
    };
    ajaxGeneral("buscarColateralCRC_MAC.htm", dataToSend, 
        function(){
            adcoui("#btnBuscarCRC_Mac", false);      
            setMensaje("#mensajeCRC_Mac","CONSULTANDO", 1);
            $("#listColateralesCRC_Mac").clearGridData();
        },function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                      
                var d = JSON.parse(data);
                for(var i in d){
                    d[i].btn_imprimir_reccol='<button id=\x27btnprintreccol'+i+'\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir Colateral\u0027  onclick="printDuplicadoRecColCRC_Mac(\''+d[i].num_solicitud+'\',\'btnprintreccol'+i+'\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';
                }
                 $("#listColateralesCRC_Mac").setDataJQrid(d);
                $("#listColateralesCRC_Mac").trigger('reloadGrid');
                setMensaje("#mensajeCRC_Mac",mensaje, 2);
            }, function(mensaje){
                setMensaje("#mensajeCRC_Mac",mensaje, 3); 
                adcoui("#btnAnularCRC_Mac", false);  
            },  function(mensaje){
                setMensaje("#mensajeCRC_Mac",mensaje, 3); 
                adcoui("#btnAnularCCS_Mac", false);  
            });
        }, function(a,b,errorThrow){
            setMensaje("#mensajeCCS_Mac",errorThrow, 3);
        }, function(){           
            adcoui("#btnBuscarCRC_Mac", true);
//            $("#txtNumConvenioCCS_Mac").focus();
        });
}
function printDuplicadoRecColCRC_Mac(numSolicitud,boton){
    if(numSolicitud.length==0){
        setMensaje("#mensajeCRC_Mac","NO SE PUEDE IMPRIMIR RECIBO COLATERAL", 2);
        return;
    }                    
    $("#mensajeCRC_Mac").html("");            
    $.download('GenerarRep_Mac_Recibo_Solitud.htm','filename=reporte&format=pdf&duplicado=true&nro_solicitud=' + numSolicitud,boton,"mensajeCRC_Mac","GENERANDO RECIBO","RECIBO GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR RECIBO");                
}