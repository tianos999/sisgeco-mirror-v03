/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var tablaCCSS_Mac ="#listCCSS_Mac";
function inicializar_mac_consultarConvenioSuministro(){
    crearComponentesCCSS_Mac();
    asignarEventosCCSS_Mac();    
    iniciarCCSS_Mac();
}

function iniciarCCSS_Mac(){
    $("#txtNumInscripcionCCSS_Mac").focus();
}

function crearComponentesCCSS_Mac(){
    $("#btnBuscarCCSS_Mac").button();
    estilizaBoton("#btnBuscarCCSS_Mac", BTN.BUSCAR);
    $("#btnNuevoCCSS_Mac").button();
    estilizaBoton("#btnNuevoCCSS_Mac", BTN.NUEVO);
    $("#btnCancelarCCSS_Mac").button();
    estilizaBoton("#btnCancelarCCSS_Mac", BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-NuevoCCSS_Mac", null,function(){
        limpiarDatosCCSS_Mac();
        $("#txtNumInscripcionCCSS_Mac").val("");
        $("#txtNumInscripcionCCSS_Mac").focus();
        $("#dialog-NuevoCCSS_Mac").dialog("close");
    },null,"&#191; DESEA REALIZAR NUEVA BUSQUEDA DE CONVENIOS POR SUMINISTRO?");
    crearDialogMensajeConfirmacion("#dialog-CancelarCCSS_Mac", null,function(){
        cerrarPestania();
        $("#dialog-CancelarCCSS_Mac").dialog("close");
    },null,"&#191; DESEA SALIR DE LA BUSQUEDA DE CONVENIOS POR SUMINISTRO?");
    
    crearTablaCCSS_Mac() ;
}

function asignarEventosCCSS_Mac(){
    saltoSiguiente("#txtNumInscripcionCCSS_Mac", "#btnBuscarCCSS_Mac", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCCSS_Mac',
        btn:'#btnBuscarCCSS_Mac'
    });
    $("#btnNuevoCCSS_Mac").click(function(){        
        $("#dialog-NuevoCCSS_Mac").dialog("open");
    });
    $("#btnCancelarCCSS_Mac").click(function(){
        $("#dialog-CancelarCCSS_Mac").dialog("open");
    });
    $("#btnBuscarCCSS_Mac").click(function(){
        validarBuscarCCSS_Mac();
    });
}

function abrirDetalleCCSS_Mac(numConvenio){
    globalConvenioBuscar=numConvenio;
    if(!crearTabNuevo('accionConsultasConvenio','CONSULTAR CONVENIO')){
        var arr= $("a:contains('CONSULTAR CONVENIO')");
        if(arr!==undefined && arr!=null && arr.length!=0){
            $("#txtNumConvenioCCS_Mac").val(numConvenio);
            setTimeout(function(){
                $("#btnBuscarCCS_Mac").click();
            },T_SMALL);
            $(arr[0]).click();
        }
    }
}

function validarBuscarCCSS_Mac(){
    var numInscripcion = $("#txtNumInscripcionCCSS_Mac").val();
    limpiarDatosCCSS_Mac();
    if(numInscripcion.length==0){
        setMensaje("#mensajeCCSS_Mac", "CAMPO FALTANTE: NUMERO DE INSCRIPCION", 3);
        $("#txtNumInscripcionCCSS_Mac").focus();
        return;
    }
    buscarCCSS_Mac(numInscripcion);   
}

function limpiarDatosCCSS_Mac(){
    $("#lblNombreCCSS_Mac").html("");
    $("#lblNumInscripcionCCSS_Mac").html("");
    $("#lblestadoSumiCCSS_Mac").html("");
    $("#lblDireccionCCSS_Mac").html("");
    $("#mensajeCCSS_Mac").html("");
    $(tablaCCSS_Mac).clearGridData();
    $(tablaCCSS_Mac).trigger('reloadGrid');
}

function buscarCCSS_Mac(numInscripcion){
    var exito = false;
    ajaxGeneral("obtenerConveniosPorSuministro.htm", {
        numInscripcion:numInscripcion
    }, 
    function(){
        adcoui("#btnBuscarCCSS_Mac", false);      
        setMensaje("#mensajeCCSS_Mac","BUSCANDO", 1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            var d = JSON.parse(data);            
            llenarDatosCCSS_Mac(d);
            setMensaje("#mensajeCCSS_Mac",mensaje, 2);
            exito = true;
        }, function(mensaje){
            setMensaje("#mensajeCCSS_Mac",mensaje, 3); 
        },  function(mensaje){
            setMensaje("#mensajeCCSS_Mac",mensaje, 3); 
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeCCSS_Mac",errorThrow, 3);
    }, function(){
        adcoui("#btnBuscarCCSS_Mac", true);
        $("#txtNumInscripcionCCSS_Mac").focus();
    });
}

function llenarDatosCCSS_Mac(data){    
    $("#lblNombreCCSS_Mac").html(data.nombreCliente);
    $("#lblNumInscripcionCCSS_Mac").html(data.numInscripcion);
    if(data.habilitado){
        $("#lblestadoSumiCCSS_Mac").html("<span class='lbinfo'>ACTIVO</span>");
    }else{
        $("#lblestadoSumiCCSS_Mac").html("<span class='lbFracaso'>ANULADO</span>");
    }
    $("#lblDireccionCCSS_Mac").html(data.direccionPredio);    
    var listaConvenios = data.listaDataConvenio;
    for(var i in listaConvenios){
        var id = listaConvenios[i].idCorrConvenios;
        var tipoConvenio = listaConvenios[i].idTipoConvenioT;
        if(data.habilitado){
            listaConvenios[i].idBtn = '<button id=\u0027btnCCSS_Mac'+id+'\u0027 class=\u0027btnTr\u0027 type=\u0027button\u0027 onclick=\u0027abrirDetalleCCSS_Mac('+id+');\u0027 >'+id+'</button>';
        }else{
            listaConvenios[i].idBtn = '<button id=\u0027btnCCSS_Mac'+id+'\u0027 class=\u0027btnTr\u0027 type=\u0027button\u0027 onclick=\u0027abrirDetalleCCSS_Mac('+id+');\u0027  disabled>'+id+'</button>';
        }
        if(tipoConvenio !== TIPO_CONVENIO.POR_ENCARGATURA){
            listaConvenios[i].btnImprimirConvenio='<button id=\x27btnprintconvenio'+i+'\x27 class=\u0027btnprint\u0027 type=\u0027button\u0027 title=\u0027Imprimir Convenio\u0027  onclick="imprimirDuplicadoConvenioCCSS_Mac(\''+
                id+'\',\''+tipoConvenio+'\',\'btnprintconvenio'+i+'\');"><span class=\x27ui-icon ui-icon-print\x27></span></button>';
        }else{
            listaConvenios[i].btnImprimirConvenio='NO DISPONIBLE';
        }        
    }
    $(tablaCCSS_Mac).setDataJQrid(listaConvenios);
    $(tablaCCSS_Mac).setCaption("RELACION DE CONVENIOS DEL SUMINISTRO "+ data.numInscripcion);
}

function crearTablaCCSS_Mac(){      
    var c = ['ID','ID','Fecha Celebraci&oacute;n','Fecha Suspensi&oacute;n','Fecha Termino','Tipo','Estado','Imprimir'];
    var cm = [
    {
        name:'idCorrConvenios',
        index:'idCorrConvenios', 
        sorttype:"int",
        width:1, 
        align:'center', 
        hidden:true
    },{
        name:'idBtn',
        index:'idBtn', 
        width:70, 
        align:'center', 
        key:true
    },{
        name:'fechaCelebracion',
        index:'fechaCelebracion', 
        width:100,
        align:'center'
    },{
        name:'fechaSuspension',
        index:'fechaSuspension', 
        width:100,
        align:'center'
    },{
        name:'fechaTermino',
        index:'fechaTermino', 
        width:100,
        align:'center' 
    },{
        name:'tipoConvenioT',
        index:'tipoConvenioT', 
        width:100,
        align:'center' 
    },{
        name:'estadoConvenioT',
        index:'estadoConvenioT', 
        width:100,
        align:'center' 
    },{
        name:'btnImprimirConvenio',
        index:'btnImprimirConvenio', 
        width:80, 
        align:'center'
    }];
    $(tablaCCSS_Mac).jqGrid({
        data: [],
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: 'auto',
        width:650,
        rowNum:10, 
        colNames:c,
        colModel:cm,
        sortname:'idCorrConvenios',
        rowList:[10,15,20],        
        scrollrows : true,        
        pager: "#pListCCSS_Mac",
        viewrecords: true,
        caption: "RELACION DE CONVENIOS DE SUMINISTRO"
    });         
    $.addBtnImprimir(tablaCCSS_Mac);    
}

function imprimirDuplicadoConvenioCCSS_Mac(idConvenio, idTipoConvenio, boton){
    if(idConvenio.length==0){
        setMensaje("#mensajeCCSS_Mac","NO SE PUEDE IMPRIMIR CONVENIO", 2);
        return;
    }                    
    $("#mensajeCCSS_Mac").html("");            
    $.download('GenerarRepMacConvenio.htm','filename=reporte&format=pdf&duplicado=true&idCorrConvenio=' + idConvenio+'&idTipoConvenio='+idTipoConvenio,boton,
        "mensajeCCSS_Mac","GENERANDO DUPLICADO DE CONVENIO","DUPLICADO DE CONVENIO GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR DUPLICADO DE CONVENIO");
}