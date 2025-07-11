/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaNotasCNP_Mac="#tablaNotasCNP_Mac";
function inicializar_mac_consultarNota(listaTipoDocSolicitante){
    crearComponentesCNP_Mac(listaTipoDocSolicitante);
    asignarEventosCNP_Mac();
}

function crearComponentesCNP_Mac(listaTipoDocSolicitante){    
    $("#txtNumNotaCNP_Mac").focus();    
    $('#div_2_BusquedaNotaCNP_Mac').hide();
    $('#div_3_BusquedaNotaCNP_Mac').hide();
    $("#btnBuscarCNP_Mac").button();
    estilizaBoton("#btnBuscarCNP_Mac", BTN.BUSCAR);
    $("#txtNumNotaCNP_Mac").mask("*999-99999999-99",{
        placeholder:"0"
    });
    crearTablaNotasCNP_Mac();
    buscaEscogeDocumento({
        input:"#txtNumSolicitudCNP_Mac",
        btn:"#btnBuscarCNP_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    buscaEscogeCliente({
        input:'#txtNumDocCNP_Mac',
        btn:"#btnBuscarCNP_Mac",
        idTipoDoc:"#txtIdTipoDocCNP_Mac",
        descTipoDoc:"#txtDescTipoDocCNP_Mac"
    });
    cargaDataAutoComp(listaTipoDocSolicitante, "#txtIdTipoDocCNP_Mac", "#txtDescTipoDocCNP_Mac", "#txtNumDocCNP_Mac", 
        function(id){
            setMaxLengthToTextNumDoc("#txtIdTipoDocCNP_Mac", "#txtNumDocCNP_Mac");
            var longitud = $("#txtNumDocCNP_Mac").attr("maxlength");
            if($("#txtNumDocCNP_Mac").val().length >longitud){
                $("#txtNumDocCNP_Mac").val("");
            }
        },1, '3007');
}

function asignarEventosCNP_Mac(){
    $("#btnBuscarCNP_Mac").click(function(){
        evaluarBusquedaNotaCNP_Mac();
    }); 
    $("#rbtRadioNumRecicboCNP_Mac").click(function(){
        if($("#rbtRadioNumRecicboCNP_Mac").is(":checked")){
            $('#div_1_BusquedaNotaCNP_Mac').fadeIn();
            $('#div_2_BusquedaNotaCNP_Mac').hide();
            $('#div_3_BusquedaNotaCNP_Mac').hide();
            $("#div_opc_BusquedaNotaCNP_Mac").removeClass("w35");
            $("#div_opc_BusquedaNotaCNP_Mac").addClass("w45");
            setMensaje("#mensajeCNP_Mac", "INGRESE N\xdaMERO DE NOTA", 1);
            $('#txtNumNotaCNP_Mac').focus();            
        }    
    });
    $("#rbtRadioSolicitudCNP_Mac").click(function(){
        if($("#rbtRadioSolicitudCNP_Mac").is(":checked")){
            $('#div_1_BusquedaNotaCNP_Mac').hide();
            $('#div_2_BusquedaNotaCNP_Mac').fadeIn();
            $('#div_3_BusquedaNotaCNP_Mac').hide();
            $("#div_opc_BusquedaNotaCNP_Mac").removeClass("w35");
            $("#div_opc_BusquedaNotaCNP_Mac").addClass("w45");
            setMensaje("#mensajeCNP_Mac", "INGRESE N\xdaMERO DE SOLICITUD", 1);
            $('#txtNumSolicitudCNP_Mac').focus();            
        }    
    });   
    $("#rbtRadioClienteCNP_Mac").click(function(){
        if($("#rbtRadioClienteCNP_Mac").is(":checked")){
            $('#div_1_BusquedaNotaCNP_Mac').hide();
            $('#div_2_BusquedaNotaCNP_Mac').hide();
            $('#div_3_BusquedaNotaCNP_Mac').fadeIn();
            $("#div_opc_BusquedaNotaCNP_Mac").removeClass("w45");
            $("#div_opc_BusquedaNotaCNP_Mac").addClass("w35");
            setMensaje("#mensajeCNP_Mac", "SELECCIONE TIPO DOCUMENTO E INGRESE N\xdaMERO", 1);
            $('#txtIdTipoDocCNP_Mac').focus();            
        }    
    });   
    saltoSiguiente("#txtNumNotaCNP_Mac", "#btnBuscarCNP_Mac");
    saltoSiguiente("#txtNumSolicitudCNP_Mac", "#btnBuscarCNP_Mac");
    saltoSiguiente("#txtNumDocCNP_Mac", "#btnBuscarCNP_Mac");
}

function evaluarBusquedaNotaCNP_Mac(){    
    limpiarDatosCNP_Mac();
    var opcion=$("input[name=miRadioConsNotaCNP_Mac]:checked").val();
    var numSolicitud=0,numNota=0,idTipoDoc='',numDoc='';
    switch(opcion){
        case '1':
            numNota = $("#txtNumNotaCNP_Mac").val().toUpperCase();
            var serie = numNota.split("-")[0];
            if(serie.indexOf("S") !== 0){
                numNota = numNota.substring(1);
            }
            var nr_numNota=Number(numNota.split("-")[1]);
            var nr_verificacion=Number(numNota.split("-")[2]);
            if(isNaN(nr_numNota) || isNaN(nr_verificacion) || nr_numNota==0 || nr_verificacion==0){
                setMensaje("#mensajeCNP_Mac","N&Uacute;MERO DE NOTA INCORRECTO", 3);
                $("#txtNumNotaCNP_Mac").focus();
                return;
            }
            break;
        case '2':
            numSolicitud = $("#txtNumSolicitudCNP_Mac").val();    
            if(numSolicitud.length==0){
                setMensaje("#mensajeCNP_Mac","CAMPO FALTANTE: N&Uacute;MERO DE SOLICITUD", 3);
                $("#txtNumSolicitudCNP_Mac").focus();
                return;
            }            
            break;
        case '3':
            var comp = [{
                    id:"#txtIdTipoDocCNP_Mac",
                    descripcion:"TIPO_DOCUMENTO"
                },{
                    id:"#txtNumDocCNP_Mac",
                    descripcion:"NUMERO_DOCUMENTO"
                }];
            var mensaje = evaluarCamposVacios(comp);
            if($.trim(mensaje).length!=0){
                setMensaje("#mensajeCNP_Mac","CAMPOS FALTANTES: "+mensaje, 3);
                return;
            }
            idTipoDoc=$("#txtIdTipoDocCNP_Mac").val();
            numDoc=$("#txtNumDocCNP_Mac").val();
            break;
    }
    buscarNotaCNP_Mac(opcion,numNota,numSolicitud,idTipoDoc,numDoc);
}

function crearTablaNotasCNP_Mac(){  
    $(tablaNotasCNP_Mac).html("<table id='listNotasCNP_Mac'></table><div id='plistNotasCNP_Mac'></div>");    
    var c = ['idCorrTbNota','N\xB0 Nota','Cliente','Direcci\xf3n','N\xb0 Sol.','Tipo Nota','Fec. Vencim.','Estado','Total','Tot. Usuario','Imprimir'];
    var cm = [
    {
        name:'id_corr_tb_nota',
        index:'id_corr_tb_nota', 
        hidden: true
    },
    {
        name:'num_nota',
        index:'num_nota', 
        width:3, 
        align:'center',
        key:true
    },{
        name:'cliente',
        index:'cliente', 
        width:4.5, 
        align:'left'
    },{
        name:'direccion',
        index:'direccion', 
        width:5.5, 
        align:'left'
    },{
        name:'num_solicitud',
        index:'num_solicitud', 
        width:2, 
        align:'center'
    },{
        name:'tipo_nota',
        index:'tipo_nota', 
        width:2, 
        align:'center'
    },{
        name:'fec_vencimiento',
        index:'fec_vencimiento', 
        width:3, 
        align:'center'
    },{
        name:'desc_estado_nota',
        index:'desc_estado_nota', 
        width:3, 
        align:'center'
    },{
        name:'total_nota',
        index:'total_nota', 
        width:3, 
        align:'center'
    },{
        name:'total_pago_usuario',
        index:'total_pago_usuario', 
        width:3, 
        align:'center'
    },{
        name:'btn_imprimir_nota',
        index:'btn_imprimir_nota', 
        width:2, 
        align:'center'
    }];
    var data=[];
    jQuery("#listNotasCNP_Mac").jqGrid({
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
        pager: "#plistNotasCNP_Mac",
        viewrecords: true,
        sortname: 'numNota',
        caption:"Listado de Notas",
        hidegrid: false
    });   
    $.addBtnImprimir("#listNotasCNP_Mac");
}
function limpiarDatosCNP_Mac(){
    setMensaje("#mensajeCNP_Mac","", 1);
    
    $("#listNotasCNP_Mac").clearGridData();
    $("#listNotasCNP_Mac").trigger('reloadGrid');
}
function buscarNotaCNP_Mac(opcion,numNota,numSolicitud,idTipoDoc,numDoc){
     var dataToSend = {
        opcBusqueda:opcion,
        numNota:numNota,
        numSolicitud : numSolicitud,
        idTipoDoc:idTipoDoc,
        numDoc:numDoc
    };
    ajaxGeneral("buscarNotaCNP_MAC.htm", dataToSend, 
        function(){
            adcoui("#btnBuscarCNP_Mac", false);      
            setMensaje("#mensajeCNP_Mac","CONSULTANDO", 1);
            $("#listNotasCNP_Mac").clearGridData();
        },function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                      
                var d = JSON.parse(data);
                for(var i in d){
                    if(d[i].num_solicitud==0)d[i].num_solicitud='--';
                    d[i].btn_imprimir_nota='<button id=\x27btnprintnota'+i+'\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir Nota\u0027  onclick="printDuplicadoNotaCNP_Mac(\''+d[i].id_corr_tb_nota+'\',\'btnprintnota'+i+'\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';
                }
                 $("#listNotasCNP_Mac").setDataJQrid(d);
                $("#listNotasCNP_Mac").trigger('reloadGrid');
                setMensaje("#mensajeCNP_Mac",mensaje, 2);
            }, function(mensaje){
                setMensaje("#mensajeCNP_Mac",mensaje, 3); 
                adcoui("#btnAnularCNP_Mac", false);  
            },  function(mensaje){
                setMensaje("#mensajeCNP_Mac",mensaje, 3); 
                adcoui("#btnAnularCCS_Mac", false);  
            });
        }, function(a,b,errorThrow){
            setMensaje("#mensajeCCS_Mac",errorThrow, 3);
        }, function(){           
            adcoui("#btnBuscarCNP_Mac", true);
//            $("#txtNumConvenioCCS_Mac").focus();
        });
}
function printDuplicadoNotaCNP_Mac(idCorrTbNota,boton){
    if(idCorrTbNota.length==0){
        setMensaje("#mensajeCNP_Mac","NO SE PUEDE IMPRIMIR NOTA", 2);
        return;
    }                    
    $("#mensajeCNP_Mac").html("");            
    $.download('GenerarRep_Fact_Nota.htm','filename=reporte&format=pdf&duplicado=true&id_corr_nota=' + idCorrTbNota,boton,"mensajeCNP_Mac","GENERANDO NOTA","NOTA GENERADA CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR NOTA");
}