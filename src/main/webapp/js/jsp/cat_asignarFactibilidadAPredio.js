/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicia_asignarFactibilidadAPredioCat(listaProvincias,usuarioProvincia,usuarioDistrito){    
    crearComponentesAFP_Cat();   
    asignarEventosAFP_Cat();    
    adcoui("#btnAsignarAFP_Cat", false);
    $("#txtIdProvinciaAFP_Cat").focus();
    carga_Prov_Dist_Sec_Manz_AFP_Cat(listaProvincias,usuarioProvincia,usuarioDistrito);
    $("#txtDescProvinciaAFP_Cat").hide();
    $("#txtDescDistritoAFP_Cat").hide();
    $("#txtDescSectorAFP_Cat").hide();
    $("#txtDescManzanaAFP_Cat").hide();
}

function crearComponentesAFP_Cat(){
    $("#btnBuscarAFP_Cat").button();
    $("#btnAsignarAFP_Cat").button();    
    estilizaBoton("#btnBuscarAFP_Cat", BTN.BUSCAR);    
    estilizaBoton("#btnAsignarAFP_Cat", BTN.GUARDAR);   
    crearDialogMensajeConfirmacion("#dialog-AsignarAFP_Cat", null, function(){
        asignarAFP_Cat();
    },
    null, "&#191; DESEA ASIGNAR FACTIBILIDAD A PREDIO ?");
}

function asignarEventosAFP_Cat(){
    saltoSiguiente("#txtIdProvinciaAFP_Cat", "#txtIdDistritoAFP_Cat", 'num');
    saltoSiguiente("#txtIdDistritoAFP_Cat", "#txtNumSectorAFP_Cat", 'num');
    saltoSiguiente("#txtNumSectorAFP_Cat", "#txtManzanaAFP_Cat", 'num');
    saltoSiguiente("#txtManzanaAFP_Cat", "#txtLoteAFP_Cat", 'num');
    saltoSiguiente("#txtLoteAFP_Cat", "#txtSubLoteAFP_Cat", 'num');
    saltoSiguiente("#txtSubLoteAFP_Cat", "#txtNumFacAFP_Cat", 'num');
    saltoSiguiente("#txtNumFacAFP_Cat", "#btnBuscarAFP_Cat", 'num');    
    
    $("#btnBuscarAFP_Cat").click(function(){
        buscarAFP_Cat();
    });    
    $("#btnAsignarAFP_Cat").click(function(){
        abrirDialogoAsignarAFP_Cat();
    });    
}

function buscarAFP_Cat(){
    $("#divDatosAFP_Cat").find(":input").val("");
    $("#txtHNumPredioAFP_Cat").val("");
    $("#txtHNumFactibilidadAFP_Cat").val("");
    adcoui("#btnAsignarAFP_Cat", false);
    
    var prueba = [
    {
        id:"#txtIdProvinciaAFP_Cat", 
        descripcion:"PROVINCIA"
    },
    {
        id:"#txtIdDistritoAFP_Cat", 
        descripcion:"DISTRITO"
    },
    {
        id:"#txtNumSectorAFP_Cat", 
        descripcion:"SECTOR"
    },
    {
        id:"#txtManzanaAFP_Cat", 
        descripcion:"MANZANA"
    },
    {
        id:"#txtLoteAFP_Cat", 
        descripcion:"LOTE"
    },
    {
        id:"#txtSubLoteAFP_Cat", 
        descripcion:"SUBLOTE"
    },
    {
        id:"#txtNumFacAFP_Cat", 
        descripcion:"NUMERO_FACTIBILIDAD"
    },
    ]
    var evaluar = evaluarCamposVacios(prueba);    
    
    if(evaluar.length!==0){
        setMensaje("#mensajeAFP_Cat", "CAMPO(S) FALTANTE(S): "+evaluar, 3);
        return;
    }
    
    ajaxGeneral("verificarPredioFactibilidad.htm",     {
        idProvincia:$("#txtIdProvinciaAFP_Cat").val(),
        idDistrito:$("#txtIdDistritoAFP_Cat").val(),
        numSector:$("#txtNumSectorAFP_Cat").val(),
        manzana:$("#txtManzanaAFP_Cat").val(),
        lote:$("#txtLoteAFP_Cat").val(),
        subLote:$("#txtSubLoteAFP_Cat").val(),
        numFactibilidad:$("#txtNumFacAFP_Cat").val()
    },
    function(){
        adcoui("#btnBuscarAFP_Cat", false);
        adcoui("#btnAsignarAFP_Cat", false);
        setMensaje("#mensajeAFP_Cat", "BUSCANDO PREDIO Y FACTIBILIDAD",  1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){            
            setMensaje("#mensajeAFP_Cat", mensaje,  0);
            var d = JSON.parse(data);
            $("#txtNumPredio2AFP_Cat").val(d.numPredio);
            $("#txtHNumPredioAFP_Cat").val(d.numPredio);            
            $("#txtHNumFactibilidadAFP_Cat").val(d.numFactibilidad);            
            $("#txtDireccionPredioAFP_Cat").val(d.direccionPredio);
            $("#txtNumFac2AFP_Cat").val(d.numFactibilidad);
            $("#txtNombreSolAFP_Cat").val(d.nombreSolicitante);
            $("#txtDireccionSolAFP_Cat").val(d.direccionSolicitud);
            $("#txtServFacAFP_Cat").val(d.tipoServicioFactibleT); 
            adcoui("#btnAsignarAFP_Cat", true);
            $("#btnAsignarAFP_Cat").focus();
        }, function(mensaje){
            setMensaje("#mensajeAFP_Cat", mensaje,  0);
        }, function(mensaje){
            setMensaje("#mensajeAFP_Cat", mensaje,  0);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeAFP_Cat", errorThrow,  0);
    }, function(){
        adcoui("#btnBuscarAFP_Cat", true);
    });
}

function abrirDialogoAsignarAFP_Cat(){    
    var prueba = [
    {
        id:"#txtHNumPredioAFP_Cat", 
        descripcion:"NUMERO_PREDIO"
    },{
        id:"#txtHNumFactibilidadAFP_Cat", 
        descripcion:"NUMERO_FACTIBILIDAD"
    }
    ]
    var evaluar = evaluarCamposVacios(prueba);        
    if(evaluar.length!==0){
        setMensaje("#mensajeAFP_Cat", "CAMPO(S) FALTANTE(S): "+evaluar, 3);
        return;
    }
    $("#dialog-AsignarAFP_Cat").dialog("open");
}

function asignarAFP_Cat(){
    ajaxGeneral("asignarFactibilidadAPredio.htm",     {
        numPredio:$("#txtHNumPredioAFP_Cat").val(),
        numFactibilidad:$("#txtHNumFactibilidadAFP_Cat").val()
    },
    function(){
        adcoui("#btnBuscarAFP_Cat", false);
        adcoui("#btnAsignarAFP_Cat", false);
        setMensaje("#mensajeAFP_Cat", "ASIGNANDO FACTIBILIDAD A PREDIO",  1);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){       
            setMensaje("#mensajeAFP_Cat", mensaje,  0);      
            $("#divDatosAFP_Cat").find(":input").val("");
            $("#txtIdProvinciaAFP_Cat").focus();
        }, function(mensaje){
            setMensaje("#mensajeAFP_Cat", mensaje,  0);
        }, function(mensaje){
            setMensaje("#mensajeAFP_Cat", mensaje,  0);
        });
    }, function(a,b,errorThrow){
        setMensaje("#mensajeAFP_Cat", errorThrow,  0);
    }, function(){
        adcoui("#btnBuscarAFP_Cat", true);        
    });
}
function carga_Prov_Dist_Sec_Manz_AFP_Cat(listaProvincias,usuarioProvincia,usuarioDistrito){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias:listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaAFP_Cat",
        descCompProvincia : "#txtDescProvinciaAFP_Cat",
        idCompDistrito : "#txtIdDistritoAFP_Cat",
        descCompDistrito : "#txtDescDistritoAFP_Cat",            
        idCompSiguiente : "#txtNumSectorAFP_Cat",
        funcionDistrito: funcionAutoCompDistrito_AFPCat_Sec_Manz_Busca
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistrito_AFPCat_Sec_Manz_Busca(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito,"#txtNumSectorAFP_Cat", "#txtDescSectorAFP_Cat", "#txtManzanaAFP_Cat",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial,"#txtManzanaAFP_Cat", "#txtDescManzanaAFP_Cat", "#txtLoteAFP_Cat",null,false);
            },false);
    }
}