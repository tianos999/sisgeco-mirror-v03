/* 
 * @autor pk
 */
var listaEFF_Cat;
function inicializar_cat_emitirFormatoFactibilidad(){
    $("#rowEstablecimientoEFF_Cat").hide();
    $("#btnBuscarEFF_Cat").button();
    $("#btnBuscarReclamoEFF_Cat").button();
    estilizaBoton("#btnBuscarEFF_Cat", BTN.BUSCAR);    
    estilizaBoton("#btnBuscarReclamoEFF_Cat", BTN.BUSCAR);    
    
    $("#btnImprimirFormatoFactibilidadEFF_Cat").button();
    estilizaBoton("#btnImprimirFormatoFactibilidadEFF_Cat", BTN.IMPRIMIR);
    $("#btnAtenderSolicitudEFF_Cat").button();
    estilizaBoton("#btnAtenderSolicitudEFF_Cat", BTN.ATENDER_ENVIAR);
    saltoSiguiente("#txtNumSolicitudEFF_Cat", "#btnBuscarEFF_Cat");
    
    buscaEscogeDocumento({
        input:"#txtNumSolicitudEFF_Cat",
        btn:"#btnBuscarEFF_Cat",
        tipo:TIPO_DOC_BED.SOLICITUD
    });

    $("#btnBuscarEFF_Cat").click(function (){
        isNotVacio($("#txtNumSolicitudEFF_Cat").val())?buscarSolicitudEFF_Cat():  $("#txtNumSolicitudEFF_Cat").focus();
    });
    
    
    $("#btnImprimirFormatoFactibilidadEFF_Cat").click(function(){
        imprimirFormatoFactibilidadEFF_Cat();
    });
    
    $("#btnAtenderSolicitudEFF_Cat").click(function(){
        atenderSolicitudEFF_Cat();
    });
   
    $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled",true);
    $("#btnAtenderSolicitudEFF_Cat").button("option","disabled",true);
    activarComponenteReclamoEFF_Cat(false);
    
    $("#chkFactibleDeudaEFF_Cat").change(function () {
        if ($("#chkFactibleDeudaEFF_Cat").is(":checked")) activarComponenteReclamoEFF_Cat(true);
        else activarComponenteReclamoEFF_Cat(false);
    });
    
    saltoSiguiente("#txtNumReclamoEFF_Cat", "#btnBuscarReclamoEFF_Cat", 'num');

    $("#btnBuscarReclamoEFF_Cat").click(function () {
        var numReclamo = $("#txtNumReclamoEFF_Cat").val();
        if (numReclamo.length == 0) {
            if ($("#rdBuscarNumeroReclamoEFF_Cat").is(":checked")) {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE RECLAMO", 3);
            } else if ($("#rdBuscarNumeroSolicitudAplicacionEFF_Cat").is(":checked")) {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE SOLICITUD DE APLICACI&Oacute;N", 3);
            } else {
                setMensaje("#mensajeRSR_Cat", "CAMPO FALTANTE: N&Uacute;MERO DE RECURSO DE RECONSIDERACI&Oacute;N", 3);
            }

            $("#txtNumReclamoEFF_Cat").focus();
            return;
        }
        buscarReclamoEFF_Cat();
    });
}
function after_ready_cat_emitirFormatoFactibilidad(lista){
    this.listaEFF_Cat=lista;
    
    iniciarFactibilidadEFF_Cat();
    $("#txtNumSolicitudEFF_Cat").focus();
    
    $("#btnBuscarEFF_Cat").button("option","disabled",false);
}
function iniciarSolicitadoEFF_Cat(val){
    (val)? $(".divNoSolicitadoEFF_Cat").show() :  $(".divNoSolicitadoEFF_Cat").hide(); 
    $(".divNoSolicitadoEFF_Cat").find(":checkbox").attr("checked",val).attr("disabled",val);
}

function imprimirFormatoFactibilidadEFF_Cat(){        
    var num_solic = $("#hhdNumSolicitudEFF_Cat").val();        
    if(num_solic.length==0){
        setMensaje("#mensaEFF_Cat", "NO HAY FACTIBILIDAD POR IMPRIMIR", 2);
        return;
    }
    //$("#mensaEFF_Cat").html("");
    $.download('GenerarRep_Cat_Formato_Factibilidad.htm','filename=reporte&format=pdf&num_solicitud=' + num_solic,"btnImprimirFormatoFactibilidadEFF_Cat","mensajeReporteEFF_Cat", "GENERANDO FORMATO DE FACTIBILIDAD","FORMATO FACTIBILIDAD GENERADA CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR EL FORMATO FACTIBILIDAD");
//    $.downloadReporte("factibilidadServicios.htm",{
//        numFactibilidad:numFac,
//        duplicado:false
//    });
}     
   
function limpiarComponentesEFF_Cat(){
    $(".rstFactibilidadEFF_Cat").each(function (){
        $(this).val("");
    })
}


function getListTabla(listTabla){
    return jQuery(listTabla).getGridParam('data');
}    
  
function iniciarFactibilidadEFF_Cat(){
    limpiarComponentesEFF_Cat();
    $("#btnBuscarEFF_Cat").button("option","disabled",true);
    $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled",true);     
    $("#btnAtenderSolicitudEFF_Cat").button("option","disabled",true);     
   
}
function buscarSolicitudEFF_Cat(){
    iniciarFactibilidadEFF_Cat();
    ajaxGeneral("buscarSolicitud_Fact.htm",  {
        numSolicitud:$("#txtNumSolicitudEFF_Cat").val(),
        idAreaConsulta:AREA.CATASTRO
    },
    function(){
        $("#btnBuscarEFF_Cat").blur();
        $("#btnBuscarEFF_Cat").button('option','disabled',true);
        $("#btnGuardarFactibilidadEFF_Cat").button('option','disabled',true);
        $("#mensa2EFF_Cat").text("");
        $("#rowEstablecimientoEFF_Cat").hide();
        $("#mensajeReporteEFF_Cat").html("");
        setMensaje("#mensaEFF_Cat","BUSCANDO...",1);                    
    }, function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datare){
                var data=JSON.parse(datare);
                var datar=data.suministroHeader;
                $("#mensaEFF_Cat").html(mensaje);
                $("#lblNumSolicitudEFF_Cat").val(datar.numSolicitud);
                $("#hhdNumSolicitudEFF_Cat").val(datar.numSolicitud);
                $("#lblTipoServicioEFF_Cat").val(datar.descTipoServicio);
                $("#lblNombreCLienteEFF_Cat").val(datar.nombreCliente);
                $("#lblDireccion_PredioEFF_Cat").val(datar.direccionPredio);
                $("#hddNumInscripcionEFF_Cat").val(datar.numInscripcion);
                $("#txtNumInscripcionEFF_Cat").val((datar.numInscripcion != 0)?datar.numInscripcion:'NO TIENE SUMINISTRO');
                $("#txtServExistEFF_Cat").val(datar.descTipoServExist);
                $("#hddTipoFactibilidad").val(datar.tipoFactibilidad);
                $("#hddTipoServFactEFF_Cat").val("0");
                $("#hddTipoConexionEFF_Cat").val(datar.idTipoServicio);
                if(datar.descripcionEstablecimiento!=null && $.trim(datar.descripcionEstablecimiento).length>0){
                    $("#lblEstablecimientoEFF_Cat").val(datar.descripcionEstablecimiento);
                    $("#rowEstablecimientoEFF_Cat").show();
                }
                $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled",false);
                $("#btnAtenderSolicitudEFF_Cat").button("option","disabled",false);
                $("#btnImprimirFormatoFactibilidadEFF_Cat").focus();
                $("#chkFactibleDeudaEFF_Cat").attr("disabled", false);
            }, function(mensaje){
                $("#txtNumSolicitudEFF_Cat").focus();
                $("#mensaEFF_Cat").html(mensaje);
            }, function(mensaje){
                $("#txtNumSolicitudEFF_Cat").focus();
                $("#mensaEFF_Cat").html(mensaje);
            });
    }, 
    function(jqXHR, textStatus, mensaje){
        $("#mensaEFF_Cat").html(mensaje);
    }, 
    function(){ 
        $("#btnBuscarEFF_Cat").button("option","disabled",false); 
    });
}

function atenderSolicitudEFF_Cat(){
    var numsol = $("#hhdNumSolicitudEFF_Cat").val();
    globalSolicitudAtender=numsol;
    if(!crearTabNuevo('accionDerivarSolicitudes','DERIVAR SOLICITUDES',AREA.CATASTRO)){
        var arr= $("a:contains('DERIVAR SOLICITUDES')");
        if(arr!==undefined && arr!=null && arr.length!=0){
            $("#txtNumBuscarSolicitud_AS").val(numsol);
            setTimeout(function(){
                $("#btnBuscarSolicitud_AS").click();
            },T_SMALL);
            $(arr[0]).click();
        }
    }
} 

function activarComponenteReclamoEFF_Cat(b){
    $(".cl_BusquedaReclamoEFF_Cat").attr("disabled", !b);
    $("#btnBuscarReclamoEFF_Cat").button("option","disabled", !b);
    $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled", b);
    $("#btnAtenderSolicitudEFF_Cat").button("option","disabled", b);    
    if(b) $("#txtNumReclamoEFF_Cat").focus();
    else $("#btnImprimirFormatoFactibilidadEFF_Cat").focus();
}

function buscarReclamoEFF_Cat() {
    
    var url = "buscarDocumentoParaRegistrarSuministro.htm"; // UTILIZA EL MISMO METODO PARA REGISTAR SUMINISTRO POR RECLAMO
    var tipoDocumentoReclamo = -1;
    if ($("#rdBuscarNumeroReclamoEFF_Cat").is(":checked")) {
        tipoDocumentoReclamo = 1;
    } else if ($("#rdBuscarNumeroRecursoReconsideracionEFF_Cat").is(":checked")) {
        tipoDocumentoReclamo = 2;
    } else {
        tipoDocumentoReclamo = 3;
    }
    var numDocumentoReclamo = $("#txtNumReclamoEFF_Cat").val();
    var data = {
        numDocumentoReclamo: numDocumentoReclamo,
        tipoDocumentoReclamo: tipoDocumentoReclamo
    };
    ajaxGeneral(url, data, function () {
        adcoui("#btnBuscarReclamoEFF_Cat", false);
        setMensaje("#mensaEFF_Cat", "BUSCANDO DOCUMENTO...", 1);               
        $("#txtHNumDocumentoEFF_Cat").val("");
        //$("#btnBuscarReclamoEFF_Cat").button("option","disabled", true);
        //$("#btnAtenderSolicitudEFF_Cat").button("option","disabled", true);
        $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled", true);
        $("#btnAtenderSolicitudEFF_Cat").button("option","disabled", true);
    }, function (datar) {
        ejecutarSuccessDefault(datar, function (mensaje, data) {
            var datosReclamoRegistrarSuministro = JSON.parse(data);
            var datosSuministroRegistrarSuministro = datosReclamoRegistrarSuministro.datosSuministroRegistrarSuministro;
            $("#txtHNumDocumentoEFF_Cat").val(numDocumentoReclamo);
            $("#txtHTipoDocumentoEFF_Cat").val(tipoDocumentoReclamo);            
            //$("#txtHNumInscripcionRSR_Cat").val(datosReclamoRegistrarSuministro.numInscripcion);
            //asignarDatosCabeceraRSR_Cat(datosReclamoRegistrarSuministro);            
            //asignarDatosSuministroRSR_Cat(datosSuministroRegistrarSuministro);            
            $("#btnImprimirFormatoFactibilidadEFF_Cat").button("option","disabled", false);
            $("#btnAtenderSolicitudEFF_Cat").button("option","disabled", false);
            setMensaje("#mensaEFF_Cat", mensaje, 2);            
        }, function (mensaje) {
            setMensaje("#mensaEFF_Cat", mensaje, 3);
        }, function (mensaje) {
            setMensaje("#mensaEFF_Cat", mensaje, 4);
        });
    }, function (a, b, errorThrow) {
        setMensaje("#mensaEFF_Cat", errorThrow, 4);
    }, function () {
        adcoui("#mensaEFF_Cat", true);
        adcoui("#btnBuscarReclamoEFF_Cat", true);
    });
}