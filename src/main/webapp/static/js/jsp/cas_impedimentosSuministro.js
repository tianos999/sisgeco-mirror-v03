var tablaIS_Cas ="#listIS_Cas";
function inicializar_cas_impedimentosSuministro(){
    crearComponentesIS_Cas();
    asignarEventosIS_Cas();    
    iniciarIS_Cas();
}

function iniciarIS_Cas(){
    if($("#autobuscarIS_Cas").val()!=''){
        $("#txtNumInscripcionIS_Cas").val($("#autobuscarIS_Cas").val());
        validarBuscarIS_Cas();
    }
    $("#txtNumInscripcionIS_Cas").focus();
}

function crearComponentesIS_Cas(){
    $("#btnBuscarIS_Cas").button();
    estilizaBoton("#btnBuscarIS_Cas", BTN.BUSCAR);
    $("#btnNuevoIS_Cas").button();
    estilizaBoton("#btnNuevoIS_Cas", BTN.NUEVO);
    $("#btnCancelarIS_Cas").button();
    estilizaBoton("#btnCancelarIS_Cas", BTN.CANCELAR);
    crearDialogMensajeConfirmacion("#dialog-NuevoIS_Cas", null,function(){
        limpiarDatosIS_Cas();
        $("#txtNumInscripcionIS_Cas").val("");
        $("#txtNumInscripcionIS_Cas").focus();
        $("#dialog-NuevoIS_Cas").dialog("close");
    },null,"&#191; DESEA REALIZAR NUEVA B\xDASQUEDA DE LEVANTAMIENTO DE IMPEDIMENTOS PERMANENTES?");
    crearDialogMensajeConfirmacion("#dialog-CancelarIS_Cas", null,function(){
        cerrarPestania();
        $("#dialog-CancelarIS_Cas").dialog("close");
    },null,"&#191; DESEA SALIR DE LEVANTAMIENTO DE IMPEDIMENTOS PERMANENTES?");
    
    crearTablaIS_Cas() ;
}

function asignarEventosIS_Cas(){
    saltoSiguiente("#txtNumInscripcionIS_Cas", "#btnBuscarIS_Cas", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionIS_Cas',
        btn:'#btnBuscarIS_Cas'
    });
    $("#btnNuevoIS_Cas").click(function(){        
        $("#dialog-NuevoIS_Cas").dialog("open");
    });
    $("#btnCancelarIS_Cas").click(function(){
        $("#dialog-CancelarIS_Cas").dialog("open");
    });
    $("#btnBuscarIS_Cas").click(function(){
        validarBuscarIS_Cas();
    });
}

function abrirDetalleIS_Cas(idCorrClienteImpedimento,numSuministroConImpedimento){
    cargaDinamicoComercial($("#idFlujoIS_Cas").val(), "cargarDetalleImpedimentoPermanenteSuministro", $("#divPadreIS_Cas"), {
        idCorrClienteImpedimento: idCorrClienteImpedimento,
        numSuministroConImpedimento: numSuministroConImpedimento
    });
}

function validarBuscarIS_Cas(){
    var numInscripcion = $("#txtNumInscripcionIS_Cas").val();
    limpiarDatosIS_Cas();
    if(numInscripcion.length==0){
        setMensaje("#mensajeIS_Cas", "CAMPO FALTANTE: NUMERO DE INSCRIPCION", 3);
        $("#txtNumInscripcionIS_Cas").focus();
        return;
    }
    buscarIS_Cas(numInscripcion);   
}

function limpiarDatosIS_Cas(){
    $("#lblNombreIS_Cas").html("");
    $("#lblNumInscripcionIS_Cas").html("");
    $("#lblestadoSumiIS_Cas").html("");
    $("#lblDireccionIS_Cas").html("");
    $("#mensajeIS_Cas").html("");
    $(tablaIS_Cas).clearGridData();
    $(tablaIS_Cas).trigger('reloadGrid');
}

function buscarIS_Cas(numInscripcion){
    var exito = false;
    $("#idHiddenNumSuministroIS_Cas").val(numInscripcion);
    ajaxGeneral("obtenerImpedimentosPermanentesPorSuministro.htm", {
        numInscripcion:numInscripcion
    }, 
    function(){
        adcoui("#btnBuscarIS_Cas", false);      
        setMensaje("#mensajeIS_Cas","BUSCANDO", 1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                
            var d = JSON.parse(data);            
            llenarDatosIS_Cas(d);
            setMensaje("#mensajeIS_Cas",mensaje, 2);
            exito = true;
        }, function(mensaje){
            setMensaje("#mensajeIS_Cas",mensaje, 3); 
        },  function(mensaje){
            setMensaje("#mensajeIS_Cas",mensaje, 3); 
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeIS_Cas",errorThrow, 3);
    }, function(){
        adcoui("#btnBuscarIS_Cas", true);
        $("#txtNumInscripcionIS_Cas").focus();
    });
}

function llenarDatosIS_Cas(data){    
    $("#lblNombreIS_Cas").html(data.nombreCliente);
    $("#lblNumInscripcionIS_Cas").html(data.numInscripcion);
    if(data.habilitado){
        $("#lblestadoSumiIS_Cas").html("<span class='lbinfo'>ACTIVO</span>");
    }else{
        $("#lblestadoSumiIS_Cas").html("<span class='lbFracaso'>ANULADO</span>");
    }
    $("#lblDireccionIS_Cas").html(data.direccionPredio);    
    var listaImpedimentosPermanentesSuministro = data.listaImpedimentosPermanentes;
    var numSuministroConImpedimento = $("#idHiddenNumSuministroIS_Cas").val();
    for(var i in listaImpedimentosPermanentesSuministro){
        var id = listaImpedimentosPermanentesSuministro[i].idCorrClienteImpedimento;
        if(data.habilitado){
            listaImpedimentosPermanentesSuministro[i].idBtn = '<button id=\u0027btnIS_Cas'+id+'\u0027 class=\u0027btnTr\u0027 type=\u0027button\u0027 onclick=\u0027abrirDetalleIS_Cas('+id+','+numSuministroConImpedimento+');\u0027 >'+id+'</button>';
        }else{
            listaImpedimentosPermanentesSuministro[i].idBtn = '<button id=\u0027btnIS_Cas'+id+'\u0027 class=\u0027btnTr\u0027 type=\u0027button\u0027 onclick=\u0027abrirDetalleIS_Cas('+id+','+numSuministroConImpedimento+');\u0027  disabled>'+id+'</button>';
        }
    }
    $(tablaIS_Cas).setDataJQrid(listaImpedimentosPermanentesSuministro);
    $(tablaIS_Cas).setCaption("RELACI\xD3N DE IMPEDIMENTO(S) PERMANENTE(S) DEL SUMINISTRO "+ data.numInscripcion);
}

function crearTablaIS_Cas(){
    var c = ['ID','ID','Fecha Impedimento','Impedimento'];
    var cm = [
    {
        name:'idCorrClienteImpedimento',
        index:'idCorrClienteImpedimento', 
        sorttype:"int",
        width:1, 
        align:'center', 
        hidden:true
    },{
        name:'idBtn',
        index:'idBtn', 
        width:1, 
        align:'center', 
        key:true
    },{
        name:'fechaImpedimento',
        index:'fechaImpedimento', 
        width:1,
        align:'center'
    },{
        name:'impedimento',
        index:'impedimento', 
        width:4,
        align:'left' 
    }];
    $(tablaIS_Cas).jqGrid({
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
        sortname:'idCorrClienteImpedimento',
        rowList:[10,15,20],        
        scrollrows : true,        
        pager: "#pListIS_Cas",
        viewrecords: true,
        caption: "RELACI\xD3N DE IMPEDIMENTO(S) PERMANENTE(S) DEL SUMINISTRO"
    });         
    $.addBtnImprimir(tablaIS_Cas);    
}