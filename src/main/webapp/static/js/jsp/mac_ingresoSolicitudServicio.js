var dataReprISS_Mac;
var existeReprISS_Mac= false;
var esOficioISS_Mac = false;
var esSuministroISS_Mac = false;
var tablaDA_ISS_Mac = "#tablaDocAdjISS_Mac";
var pTablaDA_ISS_Mac = "#ptablaDocAdjISS_Mac";
var dataOficioServicios_ISS_Mac;
function inicia_mac_ingresoSolicitudServicio(){
    $('#div_2_BusquedaSuministroISS_Mac').hide();
    $('#div_3_BusquedaSolAnteriorSS_Mac').hide();
    
    
    buscaEscogeOficioRespuesta({
        input:'#txtNumContratoISS_Mac',
        btn:'#btnBuscarXNumContratoISS_Mac',
        idCorrZonal:"#txtIdCorrZonalISS_Mac",
        descZonal:"#txtDescZonalISS_Mac"
    });
    
    dataReprISS_Mac=null;
    existeReprISS_Mac= false;
    esOficioISS_Mac = false;
    esSuministroISS_Mac = false;
    $("#btnAceptarISS_Mac").button();
    $("#btnBuscarClienteSoliISS_Mac").button();
    $("#btnBuscarClienteReprISS_Mac").button();
    $("#btnImpSolISS_Mac").button();
    $("#btnImpRcbISS_Mac").button();
    $("#btnBuscarSuministroISS_Mac").button();
    $("#btnBuscarSolAnteriorISS_Mac").button();
    $("#btnNuevoISS_Mac").button();
    $("#btnSalirISS_Mac").button();
    $("#btnAddServicioISS_Mac").button();
    $("#btnAceptarDirSoliISS_Mac").button();
    $("#btnAceptarDirReprISS_Mac").button();
    $("#btnAceptarDirPredISS_Mac").button();
    $("#btnDocAdjISS_Mac").button();
    $("#txtIdServicioISS_Mac").focus();    
    $("#btnBuscarXNumContratoISS_Mac").button();
    $("#txtNumContratoISS_Mac").mask("9999-9999",{
        placeholder:"0"
    });
    estilizaBoton("#btnBuscarXNumContratoISS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnImpSolISS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImpRcbISS_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSuministroISS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSolAnteriorISS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnNuevoISS_Mac", BTN.NUEVO);
    estilizaBoton("#btnSalirISS_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnAddServicioISS_Mac", BTN.AGREGAR);
    estilizaBoton("#btnAceptarISS_Mac", BTN.GUARDAR);
    estilizaBoton("#btnBuscarClienteSoliISS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoliISS_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirPredISS_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnDocAdjISS_Mac", BTN.BUSCAR);       
    
    saltoSiguiente("#txtCantServicioISS_Mac","#btnAddServicioISS_Mac");
    saltoSiguiente("#txtNombresSoliISS_Mac" , "#txtApePatSoliISS_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISS_Mac" , "#txtApeMatSoliISS_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISS_Mac" , "#txtTelCellSoliISS_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISS_Mac" , "#txtTelCellSoliISS_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISS_Mac" , "#txtTelFijoSoliISS_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISS_Mac" , "#txtEmailSolISS_Mac", 'car');
    saltoSiguiente("#txtEmailSolISS_Mac" , "#txtNumZonaSoliISS_Mac", null,null,function(){
        if(isNotVacio($("#txtEmailSolISS_Mac").val())){
            if(!valida_email($("#txtEmailSolISS_Mac").val())){
                $("#lblMsjeEmailSolISS_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSolISS_Mac").focus();
                return;            
            }else{
                $("#lblMsjeEmailSolISS_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoliISS_Mac" , "#txtLoteSoliISS_Mac", 'car');    
    saltoSiguiente("#txtLoteSoliISS_Mac" , "#txtNumeroSoliISS_Mac", 'car',null,function(){
        var texto=$('#txtLoteSoliISS_Mac').val();
        if(texto.length==1){
            if(!isNaN(texto)){
                if(texto>0)
                    $('#txtLoteSoliISS_Mac').val('0'+texto);
                else
                    $('#txtLoteSoliISS_Mac').val('');
            }            
        }        
    });
    saltoSiguiente("#txtNumeroSoliISS_Mac" , "#txtRefDirSoliISS_Mac");     
    saltoSiguiente("#txtRefDirSoliISS_Mac" , "#btnAceptarDirSoliISS_Mac", 'car');
    saltoSiguiente("#txtNombresReprISS_Mac" , "#txtApePatReprISS_Mac", 'car');
    saltoSiguiente("#txtApePatReprISS_Mac" , "#txtApeMatReprISS_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISS_Mac" , "#txtTelCellReprISS_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISS_Mac" , "#txtTelFijoReprISS_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISS_Mac" , "#txtEmailReprISS_Mac", 'car');
    saltoSiguiente("#txtEmailReprISS_Mac" , "#txtNumZonaReprISS_Mac", 'car',null,function(){
        if(isNotVacio($("#txtEmailReprISS_Mac").val())){
            if(!valida_email($("#txtEmailReprISS_Mac").val())){
                $("#lblMsjeEmailReprISS_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailReprISS_Mac").focus();
                return;            
            }else{
                $("#lblMsjeEmailReprISS_Mac").html("");
            }
        }
    });
    //saltoSiguiente("#txtMznReprISS_Mac" , "#txtLoteReprISS_Mac", 'car');
    saltoSiguiente("#txtLoteReprISS_Mac" , "#txtNumeroReprISS_Mac", 'car');    
    saltoSiguiente("#txtNumeroReprISS_Mac" , "#txtRefDirReprISS_Mac");
    saltoSiguiente("#txtRefDirReprISS_Mac" , "#btnAceptarDirReprISS_Mac", 'car');    
    //saltoSiguiente("#txtMznPredISS_Mac", "#txtLotePredISS_Mac");
    saltoSiguiente("#txtLotePredISS_Mac", "#txtNumeroPredISS_Mac",null,null,function(){
        var texto=$('#txtLotePredISS_Mac').val();
        if(texto.length==1){
            $('#txtLotePredISS_Mac').val('0'+texto);
        }   
    });
    saltoSiguiente("#txtNumeroPredISS_Mac", "#txtRefDirPredISS_Mac");
    saltoSiguiente("#txtRefDirPredISS_Mac", "#btnAceptarDirPredISS_Mac");    
    saltoSiguiente("#txtNumInscripcionISS_Mac", "#btnBuscarSuministroISS_Mac",'num');
    saltoSiguiente("#txtNumSolAnteriorISS_Mac", "#btnBuscarSolAnteriorISS_Mac",'num');
    saltoSiguiente("#txtNumContratoISS_Mac", "#txtIdCorrZonalISS_Mac");        
    //    registrarFechasDependientes("txt_fecha_vencimiento_ISS_Mac",null, null,null ,null, false);
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcionISS_Mac",
        btn:"#btnBuscarSuministroISS_Mac"
    });
    buscaEscogeDocumento({
        input:"#txtNumSolAnteriorISS_Mac",
        btn:"#btnBuscarSolAnteriorISS_Mac",
        tipo:TIPO_DOC_BED.SOLICITUD
    });
    
    $("#btnDocAdjISS_Mac").click(function(){
        var docadj = getDocAdjObligatoriosFactISS_Mac();
        setObligatorioDA_Mac(tablaDA_ISS_Mac, false, null);
        setObligatorioDA_Mac(tablaDA_ISS_Mac, true, docadj);
    });
    
    $("#btnSalirISS_Mac").click(function(){
        $( "#dialog-CancelarISS_Mac" ).dialog('open');
    });
    
    $("#btnNuevoISS_Mac").click(function(){
        $( "#dialog-NuevoISS_Mac" ).dialog('open');
    });  
    
    $("#btnAceptarISS_Mac").click(function(){
        evaluarFormParaRegistrarISSMac();
    });
    
    $("#chkUInidadInmoliariaSoliISS_Mac").click(function(){
        var inm =  valch("#chkUInidadInmoliariaSoliISS_Mac");
        var tipoSol = valch("#chkTipoSoliISS_Mac");
        
        if(inm===true){
            if(tipoSol == false){                                
                $("#chkTipoSoliISS_Mac").click();
                adco("#chkTipoSoliISS_Mac", false);
            }
        }else{
            if(tipoSol == true){
                adco("#chkTipoSoliISS_Mac", true);
                $("#chkTipoSoliISS_Mac").click();     
            }
        }
        
        if(inm ===true){
            $("#tdJPISS_Mac").show(); 
              
        }else{
            $("#tdJPISS_Mac").hide();           
            mdch("#rdoJuntaPropSiISS_Mac", false);
            mdch("#rdoJuntaPropNoISS_Mac", false);
        }        
    });
    $("#chkTipoSoliISS_Mac").change(function(){
        checkCambiaTieneRepresentante();
    });
    
    $("#rdoPredioFormalISS_Mac").click(function(){
        if(valch("#rdoPredioFormalISS_Mac")===true){
            $("#rdoPredioFormalSiRPISS_Mac").show();
            $("#rdoPredioFormalNoRPISS_Mac").show();
            $("#lblPredioFormalISS_Mac").show();
            $("#lblPredioFormalSiRPISS_Mac").show();
            $("#lblPredioFormalNoRPISS_Mac").show();
            mdch("#rdoPredioFormalSiRPISS_Mac", false);
            mdch("#rdoPredioFormalNoRPISS_Mac", false);
        }       
    });
    $("#rdoPredioInformalISS_Mac").click(function(){
        if(valch("#rdoPredioInformalISS_Mac")===true){
            $("#rdoPredioFormalSiRPISS_Mac").hide();
            $("#rdoPredioFormalNoRPISS_Mac").hide();
            $("#lblPredioFormalISS_Mac").hide();
            $("#lblPredioFormalSiRPISS_Mac").hide();
            $("#lblPredioFormalNoRPISS_Mac").hide();
            mdch("#rdoPredioFormalSiRPISS_Mac", false);
            mdch("#rdoPredioFormalNoRPISS_Mac", false);
        }       
    });        
    
    $("#chkMismaProvDistSoliISS_Mac").change(function(){
        evaluarCambioChkPDSoliISS_Mac();
    });
    
    $("#chkMismaProvDistReprISS_Mac").change(function(){
        evaluarCambioChkPDReprISS_Mac();
    });
    
    $("#chkMismaProvDistPredISS_Mac").change(function(){
        evaluarCambioChkPDPredISS_Mac();
    });
    $("#btnBuscarXNumContratoISS_Mac").click(function(){
        $("#txtNumContratoISS_Mac").val($.trim($("#txtNumContratoISS_Mac").val()));
        var NumOficio = $("#txtNumContratoISS_Mac").val();          
        var oficio_numero = Number(NumOficio.split("-")[0]);
        var oficio_annio = Number(NumOficio.split("-")[1]);
        if(!isNaN(oficio_numero) && !isNaN(oficio_annio) && oficio_numero>0 && oficio_annio>0){
            if($.trim($("#txtIdCorrZonalISS_Mac").val()).length==0){
                setMensaje("#mensajeISS_Mac", "FALTA SELECCIONAR ZONAL", 3);
                $("#txtIdCorrZonalISS_Mac").focus();            
            }else
                $("#dialog-BuscarOficioISS_Mac").dialog("open");        
        }else
        {
            setMensaje("#mensajeISS_Mac", "N&Uacute;MERO DE OFICIO INCORRECTO", 3);
            $("#txtNumContratoISS_Mac").focus();            
        }
        //        if($("#txtNumContratoISS_Mac").val().length==0 || !isNumeric($("#txtNumContratoISS_Mac").val())){
        //            $("#txtNumContratoISS_Mac").focus();
        //            setMensaje("#mensajeISS_Mac", "SOLO NUMEROS EN EL CAMPO CONTRATO", 3);
        //            return;
        //        }
        
    });
    
    $("#btnBuscarSuministroISS_Mac").click(function(){
        $("#txtNumInscripcionISS_Mac").val($.trim($("#txtNumInscripcionISS_Mac").val()));
        if($("#txtNumInscripcionISS_Mac").val().length==0 || !isNumeric($("#txtNumInscripcionISS_Mac").val())){
            $("#txtNumInscripcionISS_Mac").focus();
            setMensaje("#mensajeISS_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroISS_Mac").dialog("open");
    });
    
    $("#btnBuscarSolAnteriorISS_Mac").click(function(){
        if($("#txtNumSolAnteriorISS_Mac").val().length==0 || !isNumeric($("#txtNumSolAnteriorISS_Mac").val())){
            $("#txtNumSolAnteriorISS_Mac").focus();
            setMensaje("#mensajeISS_Mac", "Ingrese el N\u00B0 de Solicitud", 3);
            return;
        }
        else{
            $("#dialog-BuscarSolAnteriorISS_Mac").dialog("open");
        }        
    });
        
    $("#btnAceptarDirSoliISS_Mac").click(function(){
        var comp = [{
                id:"#txtNumZonaSoliISS_Mac",
                descripcion:"ZONA"
            },{
                id:"#txtNumViaSoliISS_Mac",
                descripcion:"V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeISS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: "+mensaje+"</span>");
        }
        else
        {   
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISS_Mac").val(), $("#txtDescZonaSoliISS_Mac").val(), $("#txtTipoViaSoliISS_Mac").val(),
            $("#txtDescViaSoliISS_Mac").val(),$("#txtMznSoliISS_Mac").val(), $("#txtLoteSoliISS_Mac").val(), $("#txtNumeroSoliISS_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeISS_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  "+rptaDir.error+"</span>");
                $("#txtDirSoliISS_Mac").val("");
                gotoHead();
            }
            else{
                if(rptaDir.dir!=null){
                    $("#mensajeISS_Mac").html("");
                    $("#txtDirSoliISS_Mac").val(rptaDir.dir);
                    if($("#txtIdProvinciaSoliISS_Mac").val()==$("#txtHIProvinciaISS_Mac").val() && $("#txtIdDistritoSoliISS_Mac").val()==$("#txtHIDistritoISS_Mac").val()){
                        $("#chkMismaProvDistPredISS_Mac").attr("disabled",false);
                    }
                    $("#chkUInidadInmoliariaSoliISS_Mac").focus();
                }                
            }             
        }       
    });
    
    $("#btnAceptarDirReprISS_Mac").click(function(){
        var comp = [{
                id:"#txtNumZonaReprISS_Mac",
                descripcion:"ZONA"
            },{
                id:"#txtNumViaReprISS_Mac",
                descripcion:"V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeISS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: "+mensaje+"</span>");
        }
        else
        {   
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISS_Mac").val(), $("#txtDescZonaReprISS_Mac").val(), $("#txtTipoViaReprISS_Mac").val(),
            $("#txtDescViaReprISS_Mac").val(),$("#txtMznReprISS_Mac").val(), $("#txtLoteReprISS_Mac").val(), $("#txtNumeroReprISS_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeISS_Mac").html("<span class='lbFracaso'>REPRESENTANTE:  "+rptaDir.error+"</span>");
                $("#txtDirReprISS_Mac").val("");
            }else{
                if(rptaDir.dir!=null){
                    $("#mensajeISS_Mac").html("");
                    $("#txtDirReprISS_Mac").val(rptaDir.dir);
                }                
            }            
        }       
    });
    
    $("#btnAceptarDirPredISS_Mac").click(function(){
        var comp = [{
                id:"#txtNumZonaPredISS_Mac",
                descripcion:"ZONA"
            },{
                id:"#txtNumViaPredISS_Mac",
                descripcion:"V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeISS_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: "+mensaje+"</span>");
        }
        else
        {   
            var rptaDir = evaluaDireccion($("#txtTipoZonaPredISS_Mac").val(), $("#txtDescZonaPredISS_Mac").val(), $("#txtTipoViaPredISS_Mac").val(),
            $("#txtDescViaPredISS_Mac").val(),$("#txtMznPredISS_Mac").val(), $("#txtLotePredISS_Mac").val(), $("#txtNumeroPredISS_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeISS_Mac").html("<span class='lbFracaso'>PREDIO:  "+rptaDir.error+"</span>");
                $("#txtDirPredISS_Mac").val("");
            }else{
                if(rptaDir.dir!=null){
                    $("#mensajeISS_Mac").html("");
                    $("#txtDirPredISS_Mac").val(rptaDir.dir);
                }
            }  
            $("#txtIdCategoriaISS_Mac").focus();
        }       
    });
    $("#btnAddServicioISS_Mac").click(function(){
        var selected = $("#txtIdServicioISS_Mac").val();
        if(selected.length==0){
            setMensaje("#mensajeISS_Mac","INGRESE EL SERVICIO", MSG.FRACASO);
            $("#txtIdServicioISS_Mac").focus();
            return;
        }        
        addServicioISSMac(selected);
        adcoui("#btnAddServicioISS_Mac", false);
        obtenerActividadesISS_Mac(selected);
    });
    
    $("#btnImpSolISS_Mac").click(function(){
        var listServi = eval($("#listServiciosISS_Mac").getGridParam('data'));
        var flag=false;
        for(var i in listServi){
            //fact
            if(listServi[i].id==SERVICIOS.FACT_AGUA || listServi[i].id==SERVICIOS.FACT_DESA || listServi[i].id==SERVICIOS.FACT_AGUA_1a3UU || listServi[i].id==SERVICIOS.FACT_AGUA_4a100UU || listServi[i].id==SERVICIOS.FACT_AGUA_101a500UU || listServi[i].id==SERVICIOS.FACT_AGUA_500aMasUU || listServi[i].id==SERVICIOS.FACT_DESA_1a3UU || listServi[i].id==SERVICIOS.FACT_DESA_4a100UU || listServi[i].id==SERVICIOS.FACT_DESA_101a500UU || listServi[i].id==SERVICIOS.FACT_DESA_500aMasUU){
                flag=true;
            }
        }            
        var numSolicitud = $("#txtNumSolISS_Mac").val();
        if(numSolicitud.length==0){
            $("#msjISS_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }            
        //        if(flag){
        var tipo = flag?1:2;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolISS_Mac","msjISS_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud:numSolicitud,
//            tipo:flag?1:2,
//            duplicado:false
//        });
        //        }else{
        //            $.downloadReporte("solicitudAccesoServicios.htm", {
        //                numSolicitud:numSolicitud,
        //                tipo:2,
        //                duplicado:false
        //            });
        //        }              
    });

    $("#btnImpRcbISS_Mac").click(function(){  
        var numSolicitud = $("#txtNumSolISS_Mac").val();
        if(numSolicitud.length==0){
            $("#msjISS_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }                    
        $("#msjISS_Mac").html("");            
        $.download('GenerarRep_Mac_Recibo_Solitud.htm','filename=reporte&format=pdf&nro_solicitud=' + numSolicitud,"btnImpRcbISS_Mac","mensajeISS_Mac","GENERANDO RECIBO","RECIBO GENERADO CORRECTAMENTE","OCURRIO UN ERROR AL GENERAR RECIBO");                
            
    });
    $("#txtRefDirSoliISS_Mac").keyup(function(){
        if($("#chkMismaProvDistPredISS_Mac").is(":checked")){
            $("#txtRefDirPredISS_Mac").val($("#txtRefDirSoliISS_Mac").val());
        }
    });
    depCompDir("#txtDirSoliISS_Mac", [".clDirSoliISS_Cat"]);
    depCompDir("#txtDirReprISS_Mac", [".clDirReprISS_Cat"]);
    depCompDir("#txtDirPredISS_Mac", [".clDirPredISS_Cat"]);      
}
 
function obtenerActividadesISS_Mac(numServicio){    
    $("#listActividadesISS_Mac").clearGridData();
    ajaxGeneral("obtenerActividadesPorServicio.htm", {
        numServicio: numServicio
    }, 
    function(){        
        setMensaje("#mensajeISS_Mac","BUSCANDO ACTVIDADES ASOCIADAS...",MSG.INFO);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
        function(mensaje,datar ){
            var data = JSON.parse(datar);
            llenarListaActividadesISS_Mac(data);                
            setMensaje("#mensajeISS_Mac",mensaje,MSG.INFO2);
            if(data.length>0){
                var txtPrim = '#txtCantColISS_Mac'+data[0].id;
                $(txtPrim).focusSelAll();
            }
        }, 
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumContratoISS_Mac").focus();
        },
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumContratoISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){ 
        setMensaje("#mensajeISS_Mac",errorThrow,0);
    },
    function(){}, false);
    
}

function llenarListaActividadesISS_Mac(data){    
    for(var i in data){                    
        var txtId = 'txtCantColISS_Mac'+data[i].id;        
        if(data[i].flag_cantidad == true && data[i].uniMedCant == true){
            data[i].cantidad = "<input type=\u0027number\u0027 max=\u00279999\u0027 min=\u00270\u0027 id=\u0027"+txtId+"\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/><spam class=\u0027lbinfo\u0027>&#9650;</spam>";
        }else{
            data[i].cantidad = "<input type=\u0027number\u0027 max=\u00271\u0027 min=\u00270\u0027 id=\u0027"+txtId+"\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/>";
        }
    }
    $("#listActividadesISS_Mac").jqGrid('setGridParam',{
        datatype: 'local',
        data:data
    }).trigger("reloadGrid");
    
    
    for(var ii =0; ii<data.length;ii++){                    
        var txtAct = 'txtCantColISS_Mac'+data[ii].id;
        var txtPost = "";
        if(ii+1==data.length){
            txtPost = 'txtCantColISS_Mac'+data[0].id;
        }else{
            txtPost = 'txtCantColISS_Mac'+data[ii+1].id;
        }                
        saltoSiguiente("#"+txtAct, "#"+txtPost, 'num', 0, function(idActual){
            var max = $(idActual).attr("max");
            var min = $(idActual).attr("min");
            var value = $(idActual).val();
            if(value>max){
                setMensaje("#mensajeISS_Mac", "LA CANTIDAD INGRESADA DEBE ESTAR ENTRE ["+min+" , "+max+"]", MSG.FRACASO, false);
                $(idActual).val("0");
                $(idActual).focus();
                $(idActual).select();
            }
            actualizarPreciosISSMac();                           
        }, false, true);
    }
    
}

function vaciarListaActividadesISSMac(){
    
    $("input[id^='txtCantColISS_Mac']").val("0");
    $("input[id^='txtCantColISS_Mac']").unbind();
    $("#listActividadesISS_Mac").clearGridData();
    $("#listActividadesISS_Mac").trigger('reloadGrid');
}

function getDocAdjObligatoriosFactISS_Mac(){        
    if(getSolFactISS_Mac()===false){
        return [];
    }
    var docadj = [];    
    var tipoDocSol = $("#txtIdTipoDocSoliISS_Mac").val();    
    var unidadInmobiliaria = valch("#chkUInidadInmoliariaSoliISS_Mac");
    var representante = valch("#chkTipoSoliISS_Mac");
    var juntaPropietariosSi = valch("#rdoJuntaPropSiISS_Mac");
    var juntaPropietariosNo = valch("#rdoJuntaPropNoISS_Mac");
    var predioFormal = valch("#rdoPredioFormalISS_Mac");
    var predioSiInscrito = valch("#rdoPredioFormalSiRPISS_Mac");
    var predioNoInscrito = valch("#rdoPredioFormalNoRPISS_Mac");
    var predioInformal = valch("#rdoPredioInformalISS_Mac");
    var predioGranConsumo = valch("#rdoGranConsumoISS_Mac");
    var predioPropiedadHorizontal = valch("#rdoPropiedadHorizontalISS_Mac");
    var categoria = $("#txtIdCategoriaISS_Mac").val();
    
    var dni = "1";
    var ruc = "2";
    var comercial = "3";
    var industrial = "4";
    switch(tipoDocSol){
        case dni:
            if(unidadInmobiliaria == false){
                docadj.push(DA_Mac.DNI);
                if(representante===true){
                    docadj.push(DA_Mac.PODER_FIRMA_LEGAL);
                }                
            }else{
                docadj.push(DA_Mac.DNI);
                if(juntaPropietariosSi===true){
                    docadj.push(DA_Mac.PART_REG_PRESID_JP);    
                }else if(juntaPropietariosNo ===true){
                    docadj.push(DA_Mac.ACTA_ELECC_REPR_50);    
                }
            }            
            break;
        case ruc:
            if(unidadInmobiliaria == false){                            
                docadj.push(DA_Mac.CERT_VIGEN_RP);
            }else{
                docadj.push(DA_Mac.CERT_VIGEN_RP);
                if(juntaPropietariosSi===true){
                    docadj.push(DA_Mac.PART_REG_PRESID_JP);    
                }else if(juntaPropietariosNo ===true){
                    docadj.push(DA_Mac.ACTA_ELECC_REPR_50);    
                }
            }
            break;            
    }
    
    if(predioFormal===true){
        if(predioSiInscrito===true){
            docadj.push(DA_Mac.PART_REG_INSC_PROPD);
        }else if(predioNoInscrito===true){
            docadj.push(DA_Mac.CERT_BUSQ_CATAST_RP);
            docadj.push(DA_Mac.COP_ESC_PUB_CONT_CV);
        }
    }else if(predioInformal===true){
        docadj.push(DA_Mac.COP_CERT_CONS_MUNIC);
    }
    
    docadj.push(DA_Mac.PLAN_CROQ_PREDIO);
    
    if(predioGranConsumo===true){
        docadj.push(DA_Mac.PLAN_INST_SAN_INT);
    }
    if(predioPropiedadHorizontal===true){
        docadj.push(DA_Mac.PLAN_DIS_SAL_ALCAN);
    }
    if(categoria==comercial || categoria==industrial){
        docadj.push(DA_Mac.PLAN_DIS_SAL_ALCAN);
    }
    return docadj;    
}
        
function crearTablaDA_ISS_Mac(fecha){
    var lastSel;
    var boo=false;
    var opciones = {            
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        width:'600',
        rowNum: 21,
        rowList: [20,40],                        
        colNames:['Id','Prioridad','DPrioridad','Descripci&oacute;n','Numero','Lugar','Fecha'],
        colModel:[
            {
                name:'idDato',
                index:'id',
                width:2,
                align:'center',
                sorttype:"int",
                hidden:true,
                key:true
            },{
                name:'obligatorio',
                index:'obligatorio',
                width:2,
                sorttype:"int",
                hidden:true,
                align:'center'
            },{
                name:'dobligatorio',
                index:'dobligatorio', 
                width:1,
                editable:true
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
                hidden:true,
                align:'left',                        
                sortable:false,
                editable:true,
                edittype:'text', 
                editoptions: {
                    size:13, 
                    maxlength: 50, 
                    dataInit: function (elem) { 
                        $(elem).addClass('textUpper')
                    }
                },
                classes:'textUpper'
            } ,{
                name:'lugar',
                index:'lugar',
                width:6,
                hidden:true,
                align:'left',
                sortable:false,
                editable:true,
                edittype:'text', 
                editoptions: {
                    size:20, 
                    maxlength: 500, 
                    dataInit: function (elem) { 
                        $(elem).addClass('textUpper')
                    }
                },
                classes:'textUpper'                    
            } ,{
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
            }],
        multiselect:true,
        onSelectRow: function(id){            
            if((id && id!==lastSel)||!boo){                    
                jQuery("#tablaDocAdjISS_Mac").saveRow(lastSel,true,'clientArray');   
                jQuery("#tablaDocAdjISS_Mac").editRow(id,true);
                boo=true;
                lastSel=id;
            }  
        },
        viewrecords: true,
        grouping:true,
        groupingView : {
            groupField : ['dobligatorio'], 
            groupColumnShow : [false]
        },
        pager: "#ptablaDocAdjISS_Mac",                
        sortname: 'obligatorio '
    };    
    tableToGrid(tablaDA_ISS_Mac, opciones);    
    $(tablaDA_ISS_Mac).trigger('reloadGrid'); 
} 

function addServicioISSMac(selected, disabled){
    
    var tbServicio ={};
    tbServicio = getItemFromLisObjtWithID(getListaServiciosISSMac(),selected);
        
    if(tbServicio !==null){        
        var modo ="";
        if(disabled !==undefined && disabled !==null ){
            modo = disabled? "disabled":"";
        }
        tbServicio.cantidad = 1;        
        tbServicio.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 "+modo+" id='btnDelISS_Mac'"+selected+" onclick='eliminarFilaISSMac("+selected+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
        $("#listServiciosISS_Mac").addRowData($("#listServiciosISS_Mac").getGridParam('records'),tbServicio,"last");
        $("#listServiciosISS_Mac").trigger('reloadGrid');            
        asignarValorAC("#txtIdAreaResISS_Mac", "#txtDescAreaResISS_Mac", tbServicio.idArea);
        $("#mensajeISS_Mac").html("");
        actualizarObsISS_Mac();
        activarComponentesVistaISS_Mac();
        $("#txtIdServicioISS_Mac").val("");
        $("#txtDescServicioISS_Mac").val("");
        $("#txtCantServicioISS_Mac").val("");        
    }
    else if(tbServicioRep!== null){             
        //        precio = importeConIGVMenosIGV(precio, $("#txtHIGVISS_Mac").val());        
        //        tbServicioRep.precio += precio;
        //        tbServicioRep.cantidad += cantidad;
        //        tbServicioRep.precio = Number(redondea(tbServicioRep.precio,2));
        //        $("#listServiciosISS_Mac").setRowData(tbServicioRep.id, tbServicioRep);
        //        $("#listServiciosISS_Mac").trigger('reloadGrid');
        //        actualizarPreciosISSMac();
        //        $("#mensajeISS_Mac").html("");
    }
}

function getSolFactISS_Mac(){
    var listaServicios = eval($("#listServiciosISS_Mac").getGridParam('data'));
    for(var i in listaServicios){
        if(listaServicios[i].id==SERVICIOS.FACT_AGUA || listaServicios[i].id==SERVICIOS.FACT_AGUA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_500aMasUU){            
            return true;
        }else if(listaServicios[i].id==SERVICIOS.FACT_DESA || listaServicios[i].id==SERVICIOS.FACT_DESA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_DESA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_DESA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_DESA_500aMasUU){
            return true;
        }
    }
    return false;
}

function setEDDiamConAD_ISS_Mac(){
    var listaServicios = eval($("#listServiciosISS_Mac").getGridParam('data'));
    var idDisabledDiamAgua = $("#txtIdDiametroCoaguaISS_Mac").prop('disabled');
    var idDisabledDiamDesa = $("#txtIdDiametroCodesaISS_Mac").prop('disabled');
    var servAgua = false;
    var servDesa = false;
    for(var i in listaServicios){ 
        if(listaServicios[i].id==SERVICIOS.FACT_AGUA || listaServicios[i].id==SERVICIOS.FACT_AGUA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_500aMasUU){           
            servAgua = true;
        }else if(listaServicios[i].id==SERVICIOS.FACT_DESA || listaServicios[i].id==SERVICIOS.FACT_DESA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_DESA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_DESA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_DESA_500aMasUU){
            servDesa = true;
        }
    }
    
    if(servAgua===true){
        if(idDisabledDiamAgua===true){
            $("#txtIdDiametroCoaguaISS_Mac").val("");
            $("#txtDescDiametroCoaguaISS_Mac").val("");
            adco("#txtIdDiametroCoaguaISS_Mac", true);
        }
    }else{
        $("#txtIdDiametroCoaguaISS_Mac").val("");
        $("#txtDescDiametroCoaguaISS_Mac").val("");
        adco("#txtIdDiametroCoaguaISS_Mac", false);
    }
    if(servDesa===true){
        if(idDisabledDiamDesa===true){
            $("#txtIdDiametroCodesaISS_Mac").val("");
            $("#txtDescDiametroCodesaISS_Mac").val("");
            adco("#txtIdDiametroCodesaISS_Mac", true);
        }
    }else{
        $("#txtIdDiametroCodesaISS_Mac").val("");
        $("#txtDescDiametroCodesaISS_Mac").val("");
        adco("#txtIdDiametroCodesaISS_Mac", false);
    }
}

function activarComponentesVistaISS_Mac(){        
    if(getSolFactISS_Mac()===true){
    
        $("#tabsISS_Mac").tabs({
            disabled: [2]
        });
    }else{
        $("#tabsISS_Mac").tabs({
            disabled: [2,3,4,5]
        });
    }
    setEDDiamConAD_ISS_Mac();
}

function buscarSolicitudPorOficioISS_Mac(){ 
    var exito= false;    
    var NumOficio = $("#txtNumContratoISS_Mac").val();
    var oficio_numero = Number(NumOficio.split("-")[0]);        
    var oficio_annio = Number(NumOficio.split("-")[1]);
    var idCorrZonal=$("#txtIdCorrZonalISS_Mac").val();
    ajaxGeneral("obtenerSolServFromOficioRpta.htm", {
        oficioNumero: oficio_numero,        
        oficioAnnio: oficio_annio,
        idCorrZonal: idCorrZonal
    }, 
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",true);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",true);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",true);
        $("#btnAceptarISS_Mac").button("option","disabled",true);   
        $("#btnSalirISS_Mac").button("option","disabled",true);   
        setMensaje("#mensajeISS_Mac","BUSCANDO OFICIO DE RESPUESTA...",1);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
        function(mensaje,datar ){ 
            var data = JSON.parse(datar); 
            /**/
            procesarDataOficioServiciosISS_Mac(data);
            /**/
                
        }, 
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumContratoISS_Mac").focus();
        },
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumContratoISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){ 
        setMensaje("#mensajeISS_Mac",errorThrow,0);
    },
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",exito);
        $("#txtNumContratoISS_Mac").attr("disabled",exito);
        $("#txtIdCorrZonalISS_Mac").attr("disabled",exito);
        $("#txtNumInscripcionISS_Mac").attr("disabled",exito);
        $("#txtNumSolAnteriorISS_Mac").attr("disabled",exito);
        $("#btnNuevoISS_Mac").button("option","disabled",!exito);
        $("#btnAddServicioISS_Mac").button("option","disabled",exito);           
        $("#btnSalirISS_Mac").button("option","disabled",false);   
        $('input[name=miRadioSolServicioISS_Mac]').attr("disabled",exito);
    }, false
);
}

function procesarDataOficioServiciosISS_Mac(data){
    var respuesta = {
        exito:false, 
        mensaje:'',
        data: []
    };
    var servSol = data.listOficioRptaDetalleServicioses;
    var agua = false;
    var desague = false;
                
    for(var i in servSol){
        if(servSol[i].idTipoServicioT === TIPOSERVICIO.AGUA){
            agua = true;
        }
        if(servSol[i].idTipoServicioT === TIPOSERVICIO.DESAGUE){
            desague = true;
        }
    }
                
    if(agua===true && desague === true){
        var html = "\n\
            <p align='center' id='mensajeTServOficioISS_Mac'>\n\
                <strong>\n\
                    <span style='font-size:9px' class='textUpper'>\n\
                        SE ENCONTR\u00d3 PRESUPUESTO PARA LA EJECUCI\u00d3N DE AGUA Y ALCANTRARILLADO, SELECCIONE EL PRESUPUESTO A CARGAR<br/>\n\
                    </span>\n\
                </strong>\n\
            </p>\n\
            <p align='left'>\n\
                <input type='radio' id='rdoTServOficio"+TIPOSERVICIO.AGUA+"ISS_Mac' name='rdoTServOficioISS_Mac' value='"+TIPOSERVICIO.AGUA+"'/><label for='rdoTServOficio"+TIPOSERVICIO.AGUA+"ISS_Mac'>AGUA</label><br/>\n\
                <input type='radio' id='rdoTServOficio"+TIPOSERVICIO.DESAGUE+"ISS_Mac' name='rdoTServOficioISS_Mac' value='"+TIPOSERVICIO.DESAGUE+"'/><label for='rdoTServOficio"+TIPOSERVICIO.DESAGUE+"ISS_Mac'>ALCANTARILLADO</label><br/>\n\
                <input type='radio' id='rdoTServOficio"+TIPOSERVICIO.AGUA_DESAGUE+"ISS_Mac' name='rdoTServOficioISS_Mac' value='"+TIPOSERVICIO.AGUA_DESAGUE+"'/><label for='rdoTServOficio"+TIPOSERVICIO.AGUA_DESAGUE+"ISS_Mac'>AGUA Y ALCANTARILLADO</label><br/>\n\
            </p>";
        dataOficioServicios_ISS_Mac = data;        
        $("#dialog-OficioServicioSolicitadosISS_Mac").dialog('open');                    
        $("#dialog-OficioServicioSolicitadosISS_Mac").html(html);
    }else{        
        respuesta.exito = true;
        respuesta.mensaje = "OFICIO ENCONTRADO";
        respuesta.data = data;
        procesarDataOficioISS_Mac(respuesta);
    }
}

function procesarDataOficioISS_Mac(respuesta){
    cargaDatosFromContratoISS_Mac(respuesta.data);    
    setMensaje("#mensajeISS_Mac",respuesta.mensaje,2);
    $("#btnAceptarISS_Mac").focus();      
    $("#btnAceptarISS_Mac").button("option","disabled",false);
}
    
function buscarSuministroISS_Mac(){    
    var exito= false;
    ajaxGeneral("obtenerServiciosFaltantesSuministro.htm", {
        numInscripcion:$("#txtNumInscripcionISS_Mac").val()
    }, 
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",true);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",true);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",true);
        $("#btnAceptarISS_Mac").button("option","disabled",true);
        $("#btnSalirISS_Mac").button("option","disabled",true);
        setMensaje("#mensajeISS_Mac","BUSCANDO SUMINISTRO...",1);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
        function(mensaje,datar ){ 
            var data = JSON.parse(datar);
            reiniciarFormISS_Mac();
            cargaDatosFromSuministroISS_Mac(data);
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtIdServicioISS_Mac").focus();
            exito = true;                
            $("#txtIdServicioISS_Mac").focus();                
        }, 
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumInscripcionISS_Mac").focus();
        },
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);                 
            $("#txtNumInscripcionISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeISS_Mac",errorThrow,0);
    }, 
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",exito);
        $("#txtNumContratoISS_Mac").attr("disabled",exito);
        $("#txtIdCorrZonalISS_Mac").attr("disabled",exito);
        $("#txtNumInscripcionISS_Mac").attr("disabled",exito);
        $("#txtNumSolAnteriorISS_Mac").attr("disabled",exito);
        $("#btnNuevoISS_Mac").button("option","disabled",!exito);
        $("#btnAceptarISS_Mac").button("option","disabled",false);
        $("#btnSalirISS_Mac").button("option","disabled",false);
        $('input[name=miRadioSolServicioISS_Mac]').attr("disabled",exito);
    }
);
}

function buscarSolAnteriorSS_Mac(){
    var exito=false;
    var numSolicitud = $("#txtNumSolAnteriorISS_Mac").val();
    ajaxGeneral("obtenerSolServFromSolAnterior.htm", {
        numSolicitud: numSolicitud
    }, 
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",true);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",true);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",true);
        $("#btnAceptarISS_Mac").button("option","disabled",true);   
        $("#btnSalirISS_Mac").button("option","disabled",true);   
        setMensaje("#mensajeISS_Mac","BUSCANDO SOLICITUD...",1);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
        function(mensaje,datar ){ 
            var data = JSON.parse(datar);                    
            cargaDatosFromSolAnteriorISS_Mac(data);                    
            exito = true;
            setMensaje("#mensajeISS_Mac","SOLICITUD N\u00B0 "+numSolicitud+" ENCONTRADA",2);
            $("#btnAceptarISS_Mac").focus();      
            $("#btnAceptarISS_Mac").button("option","disabled",false); 
        }, 
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumSolAnteriorISS_Mac").focus();
        },
        function(mensaje){
            setMensaje("#mensajeISS_Mac",mensaje,0);
            $("#txtNumSolAnteriorISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){ 
        setMensaje("#mensajeISS_Mac",errorThrow,0);
    },
    function(){
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",exito);
        $("#txtNumContratoISS_Mac").attr("disabled",exito);
        $("#txtIdCorrZonalISS_Mac").attr("disabled",exito);
        $("#txtNumInscripcionISS_Mac").attr("disabled",exito);
        $("#txtNumSolAnteriorISS_Mac").attr("disabled",exito);
        $("#btnNuevoISS_Mac").button("option","disabled",!exito);
        //            $("#btnAddServicioISS_Mac").button("option","disabled",exito);           
        $("#btnSalirISS_Mac").button("option","disabled",false);   
        $('input[name=miRadioSolServicioISS_Mac]').attr("disabled",exito);
    }
);
}
    
function cargaDatosFromContratoISS_Mac(data){    
    var of= $("#txtNumContratoISS_Mac").val();
    var idCorrZonal=$("#txtIdCorrZonalISS_Mac").val();
    var descZonal=$("#txtDescZonalISS_Mac").val();
    reiniciarFormISS_Mac();
    $("#txtNumContratoISS_Mac").val(of);    
    $("#txtIdCorrZonalISS_Mac").val(idCorrZonal);    
    $("#txtDescZonalISS_Mac").val(descZonal);    
    $(".clServISS_Mac").attr("disabled",true);
    var servSol = data.listOficioRptaDetalleServicioses;
    var oficioRpta= data.oficioRpta;
    $("#txtHNumeroOficioISS_Mac").val(oficioRpta.numOficio);
    existeReprISS_Mac= false;
    esOficioISS_Mac = true;
    var datComp = data.listDatosComplementarios;
    var solServ = data.solicitudServicio;
    for(var i in servSol){
        addServicioISSMac(servSol[i].numServicio, true, false, servSol[i].montoSinIgv, servSol[i].cantidadMaterial, true);
    }             
    $("#tabsISS_Mac").tabs({
        disabled: [2,5]
    });
    for(var i in datComp){
        if(datComp[i].idTipoComplementoSolicitud=="1"){
            var d = datComp[i];
            d.idTipoComprobanteRegistral=solServ.idTipoComprobanteRegistral;
            d.numPartidaRegistral=solServ.numPartidaRegistral
            d.idCategoria = solServ.idCategoria;
            d.descClienteRucEstablecimiento = solServ.descripcionClienteRucEstablecimiento;
            llenaCamposSoliISS_Mac(d);    
        }            
        else if(datComp[i].idTipoComplementoSolicitud=="2"){                
            dataReprISS_Mac=datComp[i];
            dataReprISS_Mac.ciudad=solServ.ciudad;
            dataReprISS_Mac.docAvalador=solServ.docAvalador;
            dataReprISS_Mac.fechaInscripcion=solServ.fechaInscripcion;            
            existeReprISS_Mac= true;
            llenaCamposReprISS_Mac(dataReprISS_Mac);
            $("#chkTipoSoliISS_Mac").attr("checked",existeReprISS_Mac);
            checkCambiaTieneRepresentante();
        }                
        else if(datComp[i].idTipoComplementoSolicitud=="3")
            llenaCamposPredISS_Mac(datComp[i]);            
    }  
}
    
function cargaDatosFromSuministroISS_Mac(data){    
    var numInscripcion= data.numInscripcion;
    esSuministroISS_Mac = true;
    $("#txtNumInscripcionISS_Mac").val(numInscripcion);
    $("#txtNumInscripcionISS_Mac").attr("disabled",true);
    $("#btnNuevoISS_Mac").button("option","disabled",false);
    //        $("#tabsISS_Mac").tabs({ disabled: [2,5]});          
    console.log("PK_2");
    var dataTitular = data.cliente;
    dataTitular.dt = data.direccionTitular;
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    var dataPredio = data.direccionPredio;        
    llenaCamposSoli2ISS_Mac(dataTitular);
    llenaCamposPred2ISS_Mac(dataPredio);
    var filtro = eval(data.listaServicios);
    cargaDataAutoComp(filtro, "#txtIdServicioISS_Mac", "#txtDescServicioISS_Mac", "#btnAddServicioISS_Mac", function(id){        
        var tbServicio ={};
        tbServicio = getItemFromLisObjtWithID(getListaServiciosISSMac(),id);        
        if(eval(tbServicio.flag_cantidad)){
            saltoSiguiente("#txtIdServicioISS_Mac","#txtCantServicioISS_Mac");
            $("#txtCantServicioISS_Mac").attr("readonly",false);
            $("#txtCantServicioISS_Mac").val("");
            $("#txtCantServicioISS_Mac").focus();
            
        }else{
            $("#txtCantServicioISS_Mac").attr("readonly",true);
            $("#txtCantServicioISS_Mac").val("1");
            $("#btnAddServicioISS_Mac").focus();    
        }
        
    },2);        
}

function cargaDatosFromSolAnteriorISS_Mac(data){    
    reiniciarFormISS_Mac();
    //    $(".clServISS_Mac").attr("disabled",true);
    var servSol = data.listServiciosSolicitados;
    existeReprISS_Mac= false;
    esSuministroISS_Mac=false;
    var datComp = data.listDatosComplementarios;
    var solServ = data.solicitudServicio;
    var docAdj=data.listDocumentosAdjuntos;
    for(var i in servSol){
        addServicioISSMac(servSol[i].numServicio, true, false, null,servSol[i].cantidad);
    }             
    $("#tabsISS_Mac").tabs({
        disabled: [2]
    });
    for(var i in datComp){
        if(datComp[i].idTipoComplementoSolicitud=="1"){
            var d = datComp[i];
            d.idTipoComprobanteRegistral=solServ.idTipoComprobanteRegistral;
            d.numPartidaRegistral=solServ.numPartidaRegistral
            d.idCategoria = solServ.idCategoria;
            d.descClienteRucEstablecimiento = solServ.descripcionClienteRucEstablecimiento;
            d.idCodesaDiametro=solServ.idCodesaDiametro;
            d.idCoaguaDiametro=solServ.idCoaguaDiametro;
            llenaCamposSoliISS_Mac(d);    
        }            
        else if(datComp[i].idTipoComplementoSolicitud=="2"){                
            dataReprISS_Mac=datComp[i];
            dataReprISS_Mac.ciudad=solServ.ciudad;
            dataReprISS_Mac.docAvalador=solServ.docAvalador;
            dataReprISS_Mac.fechaInscripcion=solServ.fechaInscripcion;            
            existeReprISS_Mac= true;
            llenaCamposReprISS_Mac(dataReprISS_Mac);
            $("#chkTipoSoliISS_Mac").attr("checked",existeReprISS_Mac);
            checkCambiaTieneRepresentante();
        }                
        else if(datComp[i].idTipoComplementoSolicitud=="3")
            llenaCamposPredISS_Mac(datComp[i]);            
    }
    if(docAdj!=null && docAdj.length>0){
        checkDocumentosAdjuntos(docAdj);
    }
}

function evaluarFormParaRegistrarISSMac(){
    var evaluacion = evaluarPaginaISSMac();
    if(evaluacion.length>0){
        setMensaje("#mensajeISS_Mac",evaluacion, 3 );
        return;
    }
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO?";    
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+"</span></strong></p>";
    if(getSolFactISS_Mac()===true && esOficioISS_Mac===false){
        var docsObligatorios = getDocAdjObligatoriosFactISS_Mac();
        var docsFaltante = getSelDocAdjFaltantesDA_Mac(tablaDA_ISS_Mac, docsObligatorios);
        if(docsFaltante.length>0){
            var mdf = "<span class='lbFracaso'>FALTA RECEPCIONAR "+docsFaltante.length+" DOCUMENTOS OBLIGATORIOS<span>";
            msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+", <br/>"+mdf+"<br/></span></strong></p>";
        }
    }
    
    $("#dialog-GuardarISS_Mac").dialog('open'); 
    $("#dialog-GuardarISS_Mac").html(msj);    
}

function evaluarCambioChkPDSoliISS_Mac(){
    $("#txtDirSoliISS_Mac").val("");
    if($("#chkMismaProvDistSoliISS_Mac").is(":checked")){            
        $("#txtIdProvinciaSoliISS_Mac").val($("#txtHIProvinciaISS_Mac").val());
        $("#txtDescProvinciaSoliISS_Mac").val($("#txtHProvinciaISS_Mac").val());
        $("#txtIdDistritoSoliISS_Mac").val($("#txtHIDistritoISS_Mac").val());
        $("#txtDescDistritoSoliISS_Mac").val($("#txtHDistritoISS_Mac").val());
        cargaZVDefaultSoliISSMac();
        $(".clPDDepSoliISS_Mac").attr("disabled",false);
        $(".clPDSoliISS_Mac").attr("disabled",true);
        $("#txtNumZonaSoliISS_Mac").focus();
        $(".clPDDepSoliISS_Mac").val("");
        saltoSiguiente("#txtEmailSolISS_Mac" , "#txtNumZonaSoliISS_Mac", 'car');
    }
    else{
        $(".clPDSoliISS_Mac").val("");
        $(".clPDSoliISS_Mac").attr("disabled",false);
        $(".clPDDepSoliISS_Mac").val("");
        $(".clPDDepSoliISS_Mac").attr("disabled",true);
        $("#txtIdProvinciaSoliISS_Mac").focus();
        saltoSiguiente("#txtEmailSolISS_Mac" , "#txtIdProvinciaSoliISS_Mac", 'car');
    }        
}

function evaluarCambioChkPDReprISS_Mac(){
    $("#txtDirReprISS_Mac").val("");
    if($("#chkMismaProvDistReprISS_Mac").is(":checked")){            
        $("#txtIdProvinciaReprISS_Mac").val($("#txtHIProvinciaISS_Mac").val());
        $("#txtDescProvinciaReprISS_Mac").val($("#txtHProvinciaISS_Mac").val());
        $("#txtIdDistritoReprISS_Mac").val($("#txtHIDistritoISS_Mac").val());
        $("#txtDescDistritoReprISS_Mac").val($("#txtHDistritoISS_Mac").val());
        cargaZVDefaultReprISSMac();
        $(".clPDDepReprISS_Mac").attr("disabled",false);
        $(".clPDReprISS_Mac").attr("disabled",true);
        $("#txtNumZonaReprISS_Mac").focus();
        $(".clPDDepReprISS_Mac").val("");
        saltoSiguiente("#txtEmailReprISS_Mac" , "#txtNumZonaReprISS_Mac", 'car');
    }else{
        $(".clPDReprISS_Mac").val("");
        $(".clPDReprISS_Mac").attr("disabled",false);
        $(".clPDDepReprISS_Mac").val("");
        $(".clPDDepReprISS_Mac").attr("disabled",true);
        $("#txtIdProvinciaReprISS_Mac").focus();
        saltoSiguiente("#txtEmailReprISS_Mac" , "#txtIdProvinciaReprISS_Mac", 'car');
    }
}

function evaluarCambioChkPDPredISS_Mac(){
    if($("#chkMismaProvDistPredISS_Mac").is(":checked")){
        $(".clPDDepPredISS_Mac").attr("disabled",true);
        $("#txtNumZonaPredISS_Mac").val($("#txtNumZonaSoliISS_Mac").val());
        $("#txtTipoZonaPredISS_Mac").val($("#txtTipoZonaSoliISS_Mac").val());
        $("#txtDescZonaPredISS_Mac").val($("#txtDescZonaSoliISS_Mac").val());
        $("#txtNumViaPredISS_Mac").val($("#txtNumViaSoliISS_Mac").val());
        $("#txtTipoViaPredISS_Mac").val($("#txtTipoViaSoliISS_Mac").val());
        $("#txtDescViaPredISS_Mac").val($("#txtDescViaSoliISS_Mac").val());
        $("#txtIdMznPredISS_Mac").val($("#txtIdMznSoliISS_Mac").val());
        $("#txtMznPredISS_Mac").val($("#txtMznSoliISS_Mac").val());
        $("#txtLotePredISS_Mac").val($("#txtLoteSoliISS_Mac").val());
        $("#txtNumeroPredISS_Mac").val($("#txtNumeroSoliISS_Mac").val());
        $("#txtRefDirPredISS_Mac").val($("#txtRefDirSoliISS_Mac").val());
        $("#txtDirPredISS_Mac").val($("#txtDirSoliISS_Mac").val());
        $("#btnAceptarDirPredISS_Mac").button("option","disabled",true);
        $("#txtIdCategoriaISS_Mac").focus();
    }else{
        $(".clPDDepPredISS_Mac").attr("disabled",false);
        $(".clPDDepPredISS_Mac").val("");
        $("#btnAceptarDirPredISS_Mac").button("option","disabled",false);
        $("#txtNumZonaPredISS_Mac").focus();
    }
}

function limpiaCamposChkPDPredISS_Mac(){     
    if($("#chkMismaProvDistPredISS_Mac").is(":checked")){
        $(".clPDDepPredISS_Mac").attr("disabled",false);
        $(".clPDDepPredISS_Mac").val("");
        $("#btnAceptarDirPredISS_Mac").button("option","disabled",false);        
        $("#chkMismaProvDistPredISS_Mac").attr("checked",false);           
    }
}
    
function crearComponentesISS_Mac(fecha){
    $("#rbtRadioNumOficioISS_Mac").click(function(){
        if($("#rbtRadioNumOficioISS_Mac").is(":checked")){
            $('#div_1_BusquedaOficioISS_Mac').fadeIn();
            $('#div_2_BusquedaSuministroISS_Mac').hide();
            $('#div_3_BusquedaSolAnteriorSS_Mac').hide();
            $('#txtNumContratoISS_Mac').focus();    
            setMensaje("#mensajeISS_Mac", "INGRESE N\xDAMERO DE OFICIO", 1);
        }    
    });
    $("#rbtRadioSuministroISS_Mac").click(function(){
        if($("#rbtRadioSuministroISS_Mac").is(":checked")){
            $('#div_1_BusquedaOficioISS_Mac').hide();
            $('#div_2_BusquedaSuministroISS_Mac').fadeIn();
            $('#div_3_BusquedaSolAnteriorSS_Mac').hide();
            $('#txtNumInscripcionISS_Mac').focus();            
            setMensaje("#mensajeISS_Mac", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 1);
        }    
    });   
    $("#rbtRadioSolAnteriorISS_Mac").click(function(){
        if($("#rbtRadioSolAnteriorISS_Mac").is(":checked")){
            $('#div_1_BusquedaOficioISS_Mac').hide();
            $('#div_2_BusquedaSuministroISS_Mac').hide();
            $('#div_3_BusquedaSolAnteriorSS_Mac').fadeIn();
            $('#txtNumSolAnteriorISS_Mac').focus();            
            setMensaje("#mensajeISS_Mac", "INGRESE N\xDAMERO DE SOLICITUD", 1);
        }    
    });   
    
    $('#tabsISS_Mac').crearTabs({
        selects:[{
                index:5,
                input:"#xxx",
                event:function(){
                    $("#btnDocAdjISS_Mac").click();
                }
            },{
                index:3,
                input:"#xxx",
                event:function(){
                    $("#txtNumZonaPredISS_Mac").focus();
                }
            }]
    });  
    
    crearDialogMensajeConfirmacion("#dialog-NuevoISS_Mac", null,
    function(){
        reiniciarFormISS_Mac();            
    },
    null,'\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');
    
    crearDialogMensajeConfirmacion("#dialog-OficioServicioSolicitadosISS_Mac", null,
    function(){
        var seleccion = $('input[name=rdoTServOficioISS_Mac]:checked').val();
        if(seleccion === undefined){
            setMensaje("#mensajeTServOficioISS_Mac", "SELECCIONE UN PRESUPUESTO" , MSG.FRACASO);
        }else{
            var respuesta = {};
            if(seleccion!== TIPOSERVICIO.AGUA_DESAGUE){
                var servicios = dataOficioServicios_ISS_Mac.listOficioRptaDetalleServicioses;
                var serviciosFiltro = [];
                for(var i in servicios){
                    if(servicios[i].idTipoServicioT == seleccion){
                        serviciosFiltro.push(servicios[i]);
                    }
                }
                dataOficioServicios_ISS_Mac.listOficioRptaDetalleServicioses = serviciosFiltro;
                if(seleccion === TIPOSERVICIO.AGUA ){
                    respuesta.mensaje = "OFICIO ENCONTRADO, S&Oacute;LO SE HAN CARGADO LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE AGUA";
                }else{
                    respuesta.mensaje = "OFICIO ENCONTRADO, S&Oacute;LO SE HAN CARGADO LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE ALCANTARILLADO";
                }                    
            }else{
                respuesta.mensaje = "OFICIO ENCONTRADO, SE CARGARON LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE AGUA Y ALCANTARILLADO ";
            }
            respuesta.exito = true;                
            respuesta.data = dataOficioServicios_ISS_Mac;
            procesarDataOficioISS_Mac(respuesta);                
            $("#dialog-OficioServicioSolicitadosISS_Mac").dialog("close");
        }            
    },
    function(){
        reiniciarFormISS_Mac();
        $("#dialog-OficioServicioSolicitadosISS_Mac").dialog("close");
    },'', null, 200, null, null, false, 'SELECCIONE LOS PRESUPUESTOS A CARGAR');    
        
    crearDialogMensajeConfirmacion("#dialog-BuscarOficioISS_Mac", null,            
    function(){
        buscarSolicitudPorOficioISS_Mac();
    },
    null,'\u00BFDESEA CARGAR SOLICITUD DESDE EL OFICIO DE RESPUESTA? EL BUSCAR EL OFICIO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);
    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroISS_Mac", null,            
    function(){
        buscarSuministroISS_Mac();
    },
    null,'\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);
    crearDialogMensajeConfirmacion("#dialog-BuscarSolAnteriorISS_Mac", null,            
    function(){
        buscarSolAnteriorSS_Mac();
    },
    null,'\u00BFDESEA CARGAR SOLICITUD ANTERIOR? EL BUSCAR LA SOLICITUD ANTERIOR IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);
    crearDialogMensajeConfirmacion("#dialog-NuevoReprISS_Mac", null, function(){
        llenaCamposReprISS_Mac(dataReprISS_Mac);
    },
    function(){
        $("#dialog-NuevoReprISS_Mac").dialog('close');
        llenaCamposReprISS_Mac(null);
    },
    '\u00BFSE ENCONTR&Oacute; UN REPRESENTANTE, DESEA CARGARLO O ASIGNAR UN NUEVO REPRESENTANTE?',null,null,"CARGAR","ASIGNAR");
    crearDialogMensajeConfirmacion("#dialog-GuardarISS_Mac", null,
    function(){            
        guardarSolicitudServicioISS_Mac();            
    },
    null,'\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO?');
    crearDialogMensajeConfirmacion("#dialog-CancelarISS_Mac", null,
    function(){
        cargaDinamicoComercial($("#idFlujoISS_Mac").val(), "atras", $("#txtHDivPadreISS_Mac").val(), {
            id_provincia:$("#txtHIProvinciaISS_Mac").val() , 
            id_distrito: $("#txtHIDistritoISS_Mac").val(), 
            distrito:$("#txtHDistritoISS_Mac").val() , 
            provincia:$("#txtHProvinciaISS_Mac").val()
        });
    },
    null,'\u00BFDESEA TERMINAR EL REGISTRO DE SOLICITUDES DE SERVICIO?');
   
    crearTablaISS_Mac();  
    crearTablaActividadesISS_Mac();
    crearTablaDA_ISS_Mac(fecha);      
    limitarCajaTexto("#txtObsISS_Mac", 100);
    limitarCajaTexto("#txtRefDirSoliISS_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISS_Mac", 100);
    limitarCajaTexto("#txtRefDirPredISS_Mac", 100);
}

function reiniciarFormISS_Mac(){
    esSuministroISS_Mac = false;
    esOficioISS_Mac = false;
    //    $("#formISS_Mac").get(0).reset();
    cargarServiciosISS_Mac();    
    $('input[name=miRadioSolServicioISS_Mac]').attr("disabled",false);
    $("#txtNumContratoISS_Mac").attr("disabled",false);
    $("#txtIdCorrZonalISS_Mac").attr("disabled",false);
    $("#txtDocReprISS_Mac").removeAttr("readonly");    
    $("#txtNumInscripcionISS_Mac").attr("disabled",false);        
    $("#txtNumSolAnteriorISS_Mac").attr("disabled",false);        
    $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",false);
    $("#btnBuscarClienteSoliISS_Mac").button("option","disabled",false);
    $("#btnBuscarSuministroISS_Mac").button("option","disabled",false);
    $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",false);
    $("#btnAddServicioISS_Mac").button("option","disabled",false);
    $("#btnBuscarClienteReprISS_Mac").button("option","disabled",false);        
    $("#chkMismaProvDistPredISS_Mac").change();     
    $("#rbtRadioNumOficioISS_Mac").click();
    iniciarISS_Mac();
    
    gotoHead();
}

function cargarServiciosISS_Mac(){
    cargaDataAutoComp(getListaServiciosISSMac(), "#txtIdServicioISS_Mac", "#txtDescServicioISS_Mac", null, function(id){        
        $("#btnAddServicioISS_Mac").focus();          
    },2, null, function(){
        obtenerServiciosISS_MAc();
        cargarServiciosISS_Mac();        
    });
}

function cargaInicioISS_Mac(){        
    cargarServiciosISS_Mac();
    verificarCambiosAC("#txtIdProvinciaSoliISS_Mac", ["#txtDescProvinciaSoliISS_Mac","#txtIdDistritoSoliISS_Mac","#txtDescDistritoSoliISS_Mac",".clPDDepSoliISS_Mac","#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtIdDistritoSoliISS_Mac", ["#txtDescDistritoSoliISS_Mac",".clPDDepSoliISS_Mac","#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtNumZonaSoliISS_Mac", ["#txtTipoZonaSoliISS_Mac","#txtDescZonaSoliISS_Mac","#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtNumViaSoliISS_Mac", ["#txtTipoViaSoliISS_Mac","#txtDescViaSoliISS_Mac","#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtMznSoliISS_Mac", ["#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtLoteSoliISS_Mac", ["#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    verificarCambiosAC("#txtNumeroSoliISS_Mac", ["#txtDirSoliISS_Mac"], function(){
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
    });
    cargaDataAutoComp(getProvinciasISS_Mac(), "#txtIdProvinciaSoliISS_Mac", "#txtDescProvinciaSoliISS_Mac", "#txtIdDistritoSoliISS_Mac", 
    function(idProvincia){
        obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISS_Mac", "#txtDescDistritoSoliISS_Mac", "#txtNumZonaSoliISS_Mac", 
        function(idDistrito){
            $(".clPDDepSoliISS_Mac").attr("disabled",false);
            if(idProvincia==$("#txtHIProvinciaISS_Mac").val()&&idDistrito==$("#txtHIDistritoISS_Mac").val()){
                cargaZVDefaultSoliISSMac();
                return;
            }
            obtenerZonas(idProvincia, idDistrito,"#txtNumZonaSoliISS_Mac" ,"#txtTipoZonaSoliISS_Mac", "#txtDescZonaSoliISS_Mac", "#txtNumViaSoliISS_Mac");
            obtenerVias(idProvincia, idDistrito,"#txtNumViaSoliISS_Mac", "#txtTipoViaSoliISS_Mac" ,"#txtDescViaSoliISS_Mac", "#txtMznSoliISS_Mac");
        }, null, true);
    });

    verificarCambiosAC("#txtIdProvinciaReprISS_Mac", ["#txtDescProvinciaReprISS_Mac","#txtIdDistritoReprISS_Mac","#txtDescDistritoReprISS_Mac",".clPDDepReprISS_Mac","#txtDirReprISS_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISS_Mac", ["#txtDescDistritoReprISS_Mac",".clPDDepReprISS_Mac","#txtDirReprISS_Mac"]);        
    verificarCambiosAC("#txtNumZonaReprISS_Mac", ["#txtTipoZonaReprISS_Mac","#txtDescZonaReprISS_Mac","#txtDirReprISS_Mac"]);
    verificarCambiosAC("#txtNumViaReprISS_Mac", ["#txtTipoViaReprISS_Mac","#txtDescViaReprISS_Mac","#txtDirReprISS_Mac"]);
    verificarCambiosAC("#txtMznReprISS_Mac", ["#txtDirReprISS_Mac"]);
    verificarCambiosAC("#txtLoteReprISS_Mac", ["#txtDirReprISS_Mac"]);
    verificarCambiosAC("#txtNumeroReprISS_Mac", ["#txtDirReprISS_Mac"]);
    cargaDataAutoComp(getProvinciasISS_Mac(), "#txtIdProvinciaReprISS_Mac", "#txtDescProvinciaReprISS_Mac", "#txtIdDistritoReprISS_Mac", 
    function(idProvincia){
        obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISS_Mac", "#txtDescDistritoReprISS_Mac", "#txtNumZonaReprISS_Mac",
        function(idDistrito){
            $(".clPDDepReprISS_Mac").attr("disabled",false);
            if(idProvincia==$("#txtHIProvinciaISS_Mac").val()&&idDistrito==$("#txtHIDistritoISS_Mac").val()){
                cargaZVDefaultReprISSMac();
                return;
            }
            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaReprISS_Mac","#txtTipoZonaReprISS_Mac", "#txtDescZonaReprISS_Mac", "#txtNumViaReprISS_Mac" );
            obtenerVias(idProvincia, idDistrito, "#txtNumViaReprISS_Mac","#txtTipoViaReprISS_Mac", "#txtDescViaReprISS_Mac", "#txtMznReprISS_Mac");
        }, null,  true);
    });

    verificarCambiosAC("#txtNumZonaPredISS_Mac", ["#txtTipoZonaPredISS_Mac","#txtDescZonaPredISS_Mac", "#txtDirPredISS_Mac"]);
    verificarCambiosAC("#txtNumViaPredISS_Mac", ["#txtTipoViaPredISS_Mac","#txtDescViaPredISS_Mac","#txtDirPredISS_Mac"]);
    verificarCambiosAC("#txtMznPredISS_Mac", ["#txtDirPredISS_Mac"]);
    verificarCambiosAC("#txtLotePredISS_Mac", ["#txtDirPredISS_Mac"]);
    verificarCambiosAC("#txtNumeroPredISS_Mac", ["#txtDirPredISS_Mac"]);
    cargaDataAutoCompConTipo(getListaZonasISSMac(), "#txtNumZonaPredISS_Mac", "#txtDescZonaPredISS_Mac", "#txtTipoZonaPredISS_Mac", "#txtNumViaPredISS_Mac",  2, null, function(){
        obtenerZonas($("#txtIdProvinciaPredISS_Mac").val(), $("#txtIdDistritoPredISS_Mac").val(), "#txtNumZonaPredISS_Mac", "#txtTipoZonaPredISS_Mac", "#txtDescZonaPredISS_Mac", "#txtNumViaPredISS_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSMac(), "#txtNumViaPredISS_Mac", "#txtDescViaPredISS_Mac", "#txtTipoViaPredISS_Mac", "#txtMznPredISS_Mac", 2, null, function(){
        obtenerZonas($("#txtIdProvinciaPredISS_Mac").val(), $("#txtIdDistritoPredISS_Mac").val(), "#txtNumViaPredISS_Mac", "#txtTipoViaPredISS_Mac", "#txtDescViaPredISS_Mac", "#txtMznPredISS_Mac", false);
    });
    cargaDataAutoComp(getListaTipoEdificacionISS_Mac(), "#txtIdEdificacionISS_Mac", "#txtDescEdificacionISS_Mac");
    cargaDataAutoComp(getListaTipoCategoriaISS_Mac(), "#txtIdCategoriaISS_Mac", "#txtDescCategoriaISS_Mac", "#txtIdEdificacionISS_Mac",function(idCategoria){
        cargarTipoEdificacionPorTipoUsoSSMac( idCategoria,getListaTipoEdificacionISS_Mac());
    },null,'8045');    
    cargaDataAutoComp(getListaDiametroConAguaISS_Mac(), "#txtIdDiametroCoaguaISS_Mac", "#txtDescDiametroCoaguaISS_Mac","#txtIdDiametroCodesaISS_Mac", null,null, "3015");
    cargaDataAutoComp(getListaDiametroConDesaISS_Mac(), "#txtIdDiametroCodesaISS_Mac", "#txtDescDiametroCodesaISS_Mac","#txtDescDiametroCodesaISS_Mac", null,null, "3013");
    cargaDataListAuto(getListaManzanasMunicipalesISS_Mac(),"#datalistManzanasMuniISS_Mac","#txtMznSoliISS_Mac","#txtLoteSoliISS_Mac","8054", function(){
        verificarCambiosAC("#txtMznSoliISS_Mac", ["#txtDirSoliISS_Mac"], function(){
            limpiaCamposChkPDPredISS_Mac();
            $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
        });
    });
    cargaDataListAuto(getListaManzanasMunicipalesISS_Mac(),"#datalistManzanasMuniISS_Mac","#txtMznReprISS_Mac","#txtLoteReprISS_Mac","8054",function(){
        verificarCambiosAC("#txtMznReprISS_Mac", ["#txtDirReprISS_Mac"]);
    });
    cargaDataListAuto(getListaManzanasMunicipalesISS_Mac(),"#datalistManzanasMuniISS_Mac","#txtMznPredISS_Mac","#txtLotePredISS_Mac","8054",function(){
        verificarCambiosAC("#txtMznPredISS_Mac", ["#txtDirPredISS_Mac"]);
    });
    cargaZVDefaultSoliISSMac(); 

    cargaDataAutoComp(getListaAreaInicialISS_Mac(), "#txtIdAreaResISS_Mac", "#txtDescAreaResISS_Mac", "#txtObsISS_Mac",null, 1, "3032");
    cargaDatosCliente(getListaTipoDocISS_Mac(), "#txtIdTipoDocSoliISS_Mac","#txtDescTipoDocSoliISS_Mac","#txtDocSoliISS_Mac","#btnBuscarClienteSoliISS_Mac","#mensajeISS_Mac",".clDocCliSoliISS",".clDatCliSoliISS",
    function(){
        $("#btnAceptarDirSoliISS_Mac").button("option","disabled",true);
        $("#chkMismaProvDistSoliISS_Mac").attr("checked", false);
        $("#txtIdDistritoSoliISS_Mac").autocomplete("destroy");
        limpiaCamposChkPDPredISS_Mac();
        $("#chkMismaProvDistPredISS_Mac").attr("disabled",true);
        $("#txtEstablecimientoSoliISS_Mac").attr("disabled",true);
    }, 
    function(cliente,tipoDoc){                
        var dir= cliente.to_ClienteDireccion;
        $("#txtTelCellSoliISS_Mac").val(cliente.celularCliente);
        $("#txtTelFijoSoliISS_Mac").val(cliente.telefonoCliente);
        $("#txtIdProvinciaSoliISS_Mac").val(dir.idProvincia);
        $("#txtDescProvinciaSoliISS_Mac").val(dir.descProvincia);
        $("#txtIdDistritoSoliISS_Mac").val(dir.idDistrito);
        $("#txtDescDistritoSoliISS_Mac").val(dir.descDistrito);
        $("#txtNumZonaSoliISS_Mac").val(dir.numZona);
        $("#txtTipoZonaSoliISS_Mac").val(dir.tipoZona);
        $("#txtDescZonaSoliISS_Mac").val(dir.descZona);
        $("#txtNumViaSoliISS_Mac").val(dir.numVia);
        $("#txtTipoViaSoliISS_Mac").val(dir.tipoVia);
        $("#txtDescViaSoliISS_Mac").val(dir.descVia);
        $("#txtMznSoliISS_Mac").val(dir.manzana);
        $("#txtLoteSoliISS_Mac").val(dir.lote=="0"?"":dir.lote);
        $("#txtNumeroSoliISS_Mac").val(dir.numero=="0"?"":dir.numero);
        $("#txtRefDirSoliISS_Mac").val(dir.referencia);
        $("#txtDirSoliISS_Mac").val(dir.direccionCompleta);                   
        if(tipoDoc==2){
            $("#txtRazSocialSoliISS_Mac").val(cliente.nombreCliente);
            $("#txtEstablecimientoSoliISS_Mac").removeAttr("disabled");
            $("#txtEstablecimientoSoliISS_Mac").removeAttr("readonly");
            saltoSiguiente("#txtEstablecimientoSoliISS_Mac","#chkUInidadInmoliariaSoliISS_Mac");
            $("#txtEstablecimientoSoliISS_Mac").focus();                
        } 
        else{
            $("#txtNombresSoliISS_Mac").val(cliente.nombreCliente);
            $("#txtApePatSoliISS_Mac").val(cliente.apellidoPaterno);
            $("#txtApeMatSoliISS_Mac").val(cliente.apellidoMaterno);
            $("#chkUInidadInmoliariaSoliISS_Mac").focus();
        }           
        if($("#txtIdProvinciaSoliISS_Mac").val()==$("#txtHIProvinciaISS_Mac").val() && $("#txtIdDistritoSoliISS_Mac").val()==$("#txtHIDistritoISS_Mac").val()){
            $("#chkMismaProvDistPredISS_Mac").attr("disabled",false);
        }
    },            
    function(tipoDoc){ 
        $("#btnAceptarDirSoliISS_Mac").button("option","disabled",false);
        var estado =tipoDoc==2;
        $("#txtNombresSoliISS_Mac").attr("disabled",estado);
        $("#txtApePatSoliISS_Mac").attr("disabled",estado);
        $("#txtApeMatSoliISS_Mac").attr("disabled",estado);
        $("#txtRazSocialSoliISS_Mac").attr("disabled",!estado);
        $("#txtEstablecimientoSoliISS_Mac").attr("disabled",true);
        $("#chkMismaProvDistSoliISS_Mac").attr("checked", true);
        evaluarCambioChkPDSoliISS_Mac(); 
        if(estado){
            saltoSiguiente("#txtEstablecimientoSoliISS_Mac","#txtTelCellSoliISS_Mac");
            $("#txtRazSocialSoliISS_Mac").focus();
        }
        else{
            $("#txtNombresSoliISS_Mac").focus();
        }
    },".trPersonaSoliISS_Mac",".trInstitucionSoliISS_Mac");
    cargaDataAutoComp(getListaZonalesISS_Mac(), "#txtIdCorrZonalISS_Mac", "#txtDescZonalISS_Mac", "#btnBuscarXNumContratoISS_Mac");
    var arrListaTipoDocRepr = getListaTipoDocISS_Mac();
    arrListaTipoDocRepr.splice(1, 1); 

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISS_Mac","#txtDescTipoDocReprISS_Mac","#txtDocReprISS_Mac","#btnBuscarClienteReprISS_Mac","#mensajeISS_Mac",".clDocCliReprISS",".clDatCliReprISS",
    function(){
        $("#btnAceptarDirReprISS_Mac").button("option","disabled",true);
        estilizaBoton("#btnAceptarDirReprISS_Mac", BTN.ACEPTAR);
        $("#chkMismaProvDistReprISS_Mac").attr("checked", false);
        $("#txtIdDistritoReprISS_Mac").autocomplete("destroy");
    }, 
    function(cliente,tipoDoc){                
        var dir= cliente.to_ClienteDireccion;
        $("#txtTelCellReprISS_Mac").val(cliente.celularCliente);
        $("#txtTelFijoReprISS_Mac").val(cliente.telefonoCliente);
        $("#txtIdProvinciaReprISS_Mac").val(dir.idProvincia);
        $("#txtDescProvinciaReprISS_Mac").val(dir.descProvincia);
        $("#txtIdDistritoReprISS_Mac").val(dir.idDistrito);
        $("#txtDescDistritoReprISS_Mac").val(dir.descDistrito);
        $("#txtNumZonaReprISS_Mac").val(dir.numZona);
        $("#txtTipoZonaReprISS_Mac").val(dir.tipoZona);
        $("#txtDescZonaReprISS_Mac").val(dir.descZona);
        $("#txtNumViaReprISS_Mac").val(dir.numVia);
        $("#txtTipoViaReprISS_Mac").val(dir.tipoVia);
        $("#txtDescViaReprISS_Mac").val(dir.descVia);
        $("#txtMznReprISS_Mac").val(dir.manzana);
        $("#txtLoteReprISS_Mac").val(dir.lote=="0"?"":dir.lote);
        $("#txtNumeroReprISS_Mac").val(dir.numero=="0"?"":dir.numero);
        $("#txtRefDirReprISS_Mac").val(dir.referencia);
        $("#txtDirReprISS_Mac").val(dir.direccionCompleta);              
        if(tipoDoc==2){
            $("#txtRazSocialReprISS_Mac").val(cliente.nombreCliente);
        } 
        else{
            $("#txtNombresReprISS_Mac").val(cliente.nombreCliente);
            $("#txtApePatReprISS_Mac").val(cliente.apellidoPaterno);
            $("#txtApeMatReprISS_Mac").val(cliente.apellidoMaterno);
        }            
    },            
    function(tipoDoc){ 
        $("#btnAceptarDirReprISS_Mac").button("option","disabled",false);
        var estado =tipoDoc==2;
        $("#txtNombresReprISS_Mac").attr("disabled",estado);
        $("#txtApePatReprISS_Mac").attr("disabled",estado);
        $("#txtApeMatReprISS_Mac").attr("disabled",estado);
        $("#txtRazSocialReprISS_Mac").attr("disabled",!estado);                
        $("#chkMismaProvDistReprISS_Mac").attr("checked", true);
        evaluarCambioChkPDReprISS_Mac(); 
        if(estado){
            $("#txtRazSocialReprISS_Mac").focus();
        }else{
            $("#txtNombresReprISS_Mac").focus();
        }
    }
);
       
}
    
function cargaZVDefaultSoliISSMac(){
    cargaDataAutoCompConTipo(getListaZonasISSMac(), "#txtNumZonaSoliISS_Mac", "#txtDescZonaSoliISS_Mac","#txtTipoZonaSoliISS_Mac", "#txtNumViaSoliISS_Mac",2, null, function(){
        obtenerZonas($("#txtIdProvinciaSoliISS_Mac").val(), $("#txtIdDistritoSoliISS_Mac").val(), "#txtNumZonaSoliISS_Mac", "#txtTipoZonaSoliISS_Mac","#txtDescZonaSoliISS_Mac", "#txtNumViaSoliISS_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSMac(), "#txtNumViaSoliISS_Mac", "#txtDescViaSoliISS_Mac","#txtTipoViaSoliISS_Mac", "#txtMznSoliISS_Mac",2, null, function(){
        obtenerVias($("#txtIdProvinciaSoliISS_Mac").val(), $("#txtIdDistritoSoliISS_Mac").val(), "#txtNumViaSoliISS_Mac", "#txtTipoViaSoliISS_Mac","#txtDescViaSoliISS_Mac", "#txtMznSoliISS_Mac", false);
    });
}


function cargaZVDefaultReprISSMac(){
    cargaDataAutoCompConTipo(getListaZonasISSMac(), "#txtNumZonaReprISS_Mac", "#txtDescZonaReprISS_Mac","#txtTipoZonaReprISS_Mac", "#txtNumViaReprISS_Mac",2, null, function(){
        obtenerZonas($("#txtIdProvinciaReprISS_Mac").val(), $("#txtIdDistritoReprISS_Mac").val(), "#txtNumZonaReprISS_Mac", "#txtTipoZonaReprISS_Mac","#txtDescZonaReprISS_Mac", "#txtNumViaReprISS_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSMac(), "#txtNumViaReprISS_Mac", "#txtDescViaReprISS_Mac","#txtTipoViaReprISS_Mac", "#txtMznReprISS_Mac",2, null, function(){
        obtenerVias($("#txtIdProvinciaReprISS_Mac").val(), $("#txtIdDistritoReprISS_Mac").val(), "#txtNumViaReprISS_Mac", "#txtTipoViaReprISS_Mac","#txtDescViaReprISS_Mac", "#txtMznReprISS_Mac", false);
    });        
}

function getListaServiciosISSMac(){
    return "";
}

function getListaZonasISSMac(){
    return "";
}

function getListaViasISSMac(){
    return "";
}

function iniciarISS_Mac(){        
    existeReprISS_Mac= false;
    $(".clServISS_Mac").attr("disabled",false);
    $(".clDatCompSoliISS").attr("disabled",false);
    $(".clDatCompReprISS").attr("disabled",false);
    $(".clDatCliReprISS").attr("disabled",true);
    $("#btnAceptarDirReprISS_Mac").button("option","disabled",true);
    $("#btnImpSolISS_Mac").button("option","disabled",true);
    $("#btnImpRcbISS_Mac").button("option","disabled",true);
    $("#btnNuevoISS_Mac").button("option","disabled",true);
    $("#btnAceptarISS_Mac").button("option","disabled",false);
    $("#mensajeISS_Mac").html("");
    $("#listServiciosISS_Mac").clearGridData();
    $("#listServiciosISS_Mac").trigger('reloadGrid');
    $("#tabsISS_Mac").tabs("option", "selected", 0 );
    $("#tabsISS_Mac").tabs({
        disabled: false
    });
    $("#tabsISS_Mac").tabs({
        disabled: [1,2,3,4,5]
    });
    $(".clDocCliSoliISS").attr("disabled", false);
    $(".clDocCliReprISS").attr("disabled", false);
    $("#btnBuscarClienteSoliISS_Mac").attr("value","BUSCAR");
    $("#txtDocSoliISS_Mac").attr("readonly",false);
    $("#rdoPredioFormalSiRPISS_Mac").hide();
    $("#rdoPredioFormalNoRPISS_Mac").hide();
    $("#lblPredioFormalISS_Mac").hide();
    $("#lblPredioFormalSiRPISS_Mac").hide();
    $("#lblPredioFormalNoRPISS_Mac").hide();
    $("#tdJPISS_Mac").hide();
    mdch("#rdoPredioFormalSiRPISS_Mac", false);
    mdch("#rdoPredioFormalNoRPISS_Mac", false);
    mdch("#chkTipoSoliISS_Mac", false);
    adco("#chkTipoSoliISS_Mac", true);
    mdch("#chkUInidadInmoliariaSoliISS_Mac", false);
    mdch("#chkTipoSoliISS_Mac", false);
    reiniciarTablaDA_Mac(tablaDA_ISS_Mac);
    
    $("#txtIdServicioISS_Mac").focus();
    $("#rdoGranConsumoISS_Mac").attr("disabled",true);
    $("#rdoPropiedadHorizontalISS_Mac").attr("disabled",true);
    
    $('#txtNumSolISS_Mac').val("");
    $('#txtNumContratoISS_Mac').val("");
    $('#txtIdCorrZonalISS_Mac').val("");
    $('#txtDescZonalISS_Mac').val("");
    $('#txtHNumeroOficioISS_Mac').val("");
    $('#txtNumInscripcionISS_Mac').val("");
    $('#txtNumSolAnteriorISS_Mac').val("");
}

function obtenerDatosFaltantesSolicitud(){
    ajaxGeneral("obtenerServicios.htm",{},function(){
        setMensaje("#mensajeISS_Mac", "Cargando Servicios ...", 1);
        $("#tabsISS_MacDatosIniciales").block(
        {
            message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>",
            css:{
                backgroundColor: '#B0C4DE',
                opacity: 0.4
            }
        }
    ); 
    }, function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){
            getListaServiciosISSMac=function(){
                return eval(data);
            };
            obtenerZonasViasISS_Mac();
        }, 
        function(mensaje){}, function(mensaje){});
    }, function(){}, function(){}, true);
}

function obtenerServiciosISS_MAc(){
    ajaxGeneral("obtenerServicios.htm",{},function(){    
    }, function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){
            getListaServiciosISSMac=function(){
                return eval(data);
            };                
        }, 
        function(mensaje){}, function(mensaje){});
    }, function(){}, function(){}, false);
}

function obtenerZonasViasISS_Mac(){
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia:$("#txtHIProvinciaISS_Mac").val(),
        idDistrito: $("#txtHIDistritoISS_Mac").val(), 
        todos: false
    },                     
    function(){
        setMensaje("#mensajeISS_Mac", "Cargando Zonas ...", 1);
    }, function(datar){                        
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){                            
            getListaZonasISSMac = function(){
                return eval(data);
            }; 
            ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                idProvincia:$("#txtHIProvinciaISS_Mac").val(),
                idDistrito: $("#txtHIDistritoISS_Mac").val(), 
                todos: false
            }, 
            function(){
                setMensaje("#mensajeISS_Mac", "Cargando Vias ...", 1);
            }, function(datar){
                ejecutarSuccessDefault(datar, 
                function(mensaje, data){
                    getListaViasISSMac = function(){
                        return eval(data);
                    }
                    cargaInicioISS_Mac();
                    setMensaje("#mensajeISS_Mac", "Carga Completa", 2);
                    $("#tabsISS_MacDatosIniciales").unblock();                                            
                }, 
                function(mensaje){
                    setMensaje("#mensajeISS_Mac", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                }, function(mensaje){});
            }, function(){}, function(){}, true);
        }, 
        function(mensaje){
            setMensaje("#mensajeISS_Mac", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
        }, function(mensaje){});
    }, function(){
    }, function(){}, true);
}

function checkCambiaTieneRepresentante(){    
    if($("#chkTipoSoliISS_Mac").is(":checked")){
        $("#tabsISS_Mac").tabs({
            disabled :false
        });
        if(esOficioISS_Mac === true &&existeReprISS_Mac === true){
            $("#tabsISS_Mac").tabs({
                disabled: [5]
            });                
            $("#dialog-NuevoReprISS_Mac").dialog("open");
        }
    }            
    else{
        $("#tabsISS_Mac").tabs({
            disabled :false
        });
        if(esOficioISS_Mac == true){
            $("#tabsISS_Mac").tabs({
                disabled: [2,5]
            }); 
        }
        else{
            $("#tabsISS_Mac").tabs({
                disabled: [2]
            }); 
        }
    }
}

function guardarSolicitudServicioSumISS_Mac(){    
    var data = {};
    var arrayServicios =[];
    var arrayDocumentos={};
    var representante = {};
    arrayServicios = getDataFromServiciosISSMac();
    var docsObligatorios = getDocAdjObligatoriosFactISS_Mac();
    arrayDocumentos = getDataToSendDA_Mac(tablaDA_ISS_Mac, docsObligatorios);//getDataFromConContDA_Mac(tablaDA_ISS_Mac);    
    
    data.numInscripcion=$("#txtNumInscripcionISS_Mac").val();
    data.provincia=$("#txtHIProvinciaISS_Mac").val();
    data.distrito=$("#txtHIDistritoISS_Mac").val();
    data.observaciones=$("#txtObsISS_Mac").val();    
    
    data.listServicios=JSON.stringify(arrayServicios);    
    data.listDocs=JSON.stringify(arrayDocumentos);    
    data.categoria = $("#txtIdCategoriaISS_Mac").val();
    data.edificacion = $("#txtIdEdificacionISS_Mac").val();
    //    data.fecha_vencimiento=$("#txt_fecha_vencimiento_ISS_Mac").val();
    data.areaIni=$("#txtIdAreaResISS_Mac").val(); 
    if($("#chkTipoSoliISS_Mac").is(":checked")){
        representante = getDataFromReprISSMac();
        data.representante = JSON.stringify(representante);
    }else{
        data.representante = "";
    }
    var exito = false;
    ajaxGeneral("registrarSolicitudServicioDesdeSuministro.htm", data, function(){
        $("#mensajeISS_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISS_Mac").button("option","disabled",true);
        $("#btnNuevoISS_Mac").button("option","disabled",true);
        $("#btnSalirISS_Mac").button("option","disabled",true);
        $("#txtNumContratoISS_Mac").attr("disabled",true);        
        $("#txtIdCorrZonalISS_Mac").attr("disabled",true);        
    }, function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){                
            $("#btnImpSolISS_Mac").button("option","disabled",false);
            var dataJSON = JSON.parse(data);
            $("#txtNumSolISS_Mac").val(dataJSON.numSolicitud); 
            if(dataJSON.generaRecibo===1){
                adcoui("#btnImpRcbISS_Mac", true);
            }
                
            $("#mensajeISS_Mac").html(mensaje);
            exito = true;
            $("#btnImpSolISS_Mac").focus();
        }, function(mensaje){
            $("#mensajeISS_Mac").html(mensaje);
            $("#btnAceptarISS_Mac").focus();
        }, function(mensaje){
            $("#mensajeISS_Mac").html(mensaje);
            $("#btnAceptarISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){
        $("#mensajeISS_Mac").html(errorThrow);
    }, 
    function(){
        $("#btnAceptarISS_Mac").button("option","disabled",exito);        
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",exito);
        $("#btnNuevoISS_Mac").button("option","disabled",!exito);         
        $("#btnSalirISS_Mac").button("option","disabled",!exito);
    }
);
}


function guardarSolicitudServicioEspISS_Mac(){
    var data = {};
    
    var NumOficio = $("#txtNumContratoISS_Mac").val();    
    var numCorrOficio = $("#txtHNumeroOficioISS_Mac").val();    
    if($.trim(NumOficio).length>0 && $.trim(numCorrOficio).length>0){
        var oficio_numero = Number(numCorrOficio);
        var oficio_annio = Number(NumOficio.split("-")[1]);
        data.oficioNumero = oficio_numero;
        data.oficioAnio = oficio_annio;
    }else{
        data.oficioNumero = "";
        data.oficioAnio = "";
    }
    var arrayDatComp =[];
    var arrayServicios = getDataFromServiciosISSMac();
    var objDatSoli = getDataFromSoliISSMac();
    var objDatRepr = getDataFromReprISSMac();
    var objDatPred = getDataFromPredISSMac();
    var docsObligatorios = getDocAdjObligatoriosFactISS_Mac();
    var arrayDocumentos = getDataToSendDA_Mac(tablaDA_ISS_Mac, docsObligatorios);
    
    arrayDatComp.push(objDatSoli);
    if($("#chkTipoSoliISS_Mac").is(":checked")){
        data.tipoSolicitud="2";
        arrayDatComp.push(objDatRepr);
    }else{
        data.tipoSolicitud="1";
    }            
    arrayDatComp.push(objDatPred);             
    data.provincia=$("#txtHIProvinciaISS_Mac").val();
    data.distrito=$("#txtHIDistritoISS_Mac").val();
    data.medidor="";       
    

    //    var listTmp = eval($("#listServiciosISS_Mac").getGridParam('data'));
    //    var agua = '';
    //    var desague = '';
    //    for(var i in listTmp){
    //        
    //        switch(listTmp[i].idTserv){
    //            case '2' :
    //                agua = '2';
    //                break ;
    //            case '3' :
    //                desague = '3';
    //                break ;
    //        }
    //    }
    //    
    //    if(agua=='2'&& desague =='3'){
    //        data.tipoServicio='1';
    //    }
    //    else if (agua=='2' && desague ===''){
    //        data.tipoServicio='2';
    //    }
    //    else if (agua==='' && desague =='3'){
    //        data.tipoServicio='3';
    //    }
   

    data.observaciones=$("#txtObsISS_Mac").val();
    data.areaDerivar=$("#txtIdAreaResISS_Mac").val(); 
    
    data.categoria = objDatPred.cat;
    data.edificacion = objDatPred.edif;

    data.listServicios=JSON.stringify(arrayServicios);
    data.listDatComp=JSON.stringify(arrayDatComp);
    data.docs=JSON.stringify(arrayDocumentos);
    //    data.fecha_vencimiento=$("#txt_fecha_vencimiento_ISS_Mac").val();
    data.idDiametroCoagua=$("#txtIdDiametroCoaguaISS_Mac").val();
    data.idDiametroCodesa=$("#txtIdDiametroCodesaISS_Mac").val();
    data.documentosCompletos= true;
    var exito = false;    
    var url = "registrarSolicitudServicio.htm";
    if(getSolFactISS_Mac()===true && esOficioISS_Mac===false){
        data.documentosCompletos= false;
       
        var docsFaltante = getSelDocAdjFaltantesDA_Mac(tablaDA_ISS_Mac, docsObligatorios);
        if (docsFaltante.length===0){
            data.documentosCompletos= true;
        }
    }
     
    ajaxGeneral(url, {
        prov:data.provincia,
        dist:data.distrito,
        tipoSol:data.tipoSolicitud,
        medidor:data.medidor,
        obs:data.observaciones,
        areaIni:data.areaDerivar,            
        tipoServ:data.tipoServicio,
        ciudadInsc:data.ciudadInsc,
        fechaInsc:data.fechaInsc,
        docAval:data.docAval,            
        listServicios:data.listServicios,
        listDatComp:data.listDatComp,
        categoria: data.categoria,
        edificacion: data.edificacion,
        listDocs: data.docs,
        numPartReg:data.numPartReg,
        tipoCompReg:data.tipoCompReg,
        oficioNumero:data.oficioNumero,
        oficioAnio:data.oficioAnio    ,
        //        fecha_vencimiento:data.fecha_vencimiento,
        idDiametroCoagua:data.idDiametroCoagua,
        idDiametroCodesa:data.idDiametroCodesa,
        documentosCompletos:data.documentosCompletos
    }, function(){
        $("#mensajeISS_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISS_Mac").button("option","disabled",true);
        $("#txtNumContratoISS_Mac").attr("disabled",true);        
        $("#txtIdCorrZonalISS_Mac").attr("disabled",true);        
        $("#txtNumInscripcionISS_Mac").attr("disabled",true);
        $("#txtNumSolAnteriorISS_Mac").attr("disabled",true);
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",true);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",true);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",true);
        $("#btnSalirISS_Mac").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje, data){
            exito=true;
            $("#btnImpSolISS_Mac").button("option","disabled",false);                
            var dataJSON = JSON.parse(data);
            $("#txtNumSolISS_Mac").val(dataJSON.numSolicitud); 
            if(dataJSON.generaRecibo===true){
                adcoui("#btnImpRcbISS_Mac", true);
            }
            $("#mensajeISS_Mac").html(mensaje);
            $("#btnImpSolISS_Mac").focus();
        }, function(mensaje){
            $("#mensajeISS_Mac").html(mensaje);
            $("#btnAceptarISS_Mac").focus();
        }, function(mensaje){
            $("#mensajeISS_Mac").html(mensaje);
            $("#btnAceptarISS_Mac").focus();
        });
    }, 
    function(a,b,errorThrow){
        $("#mensajeISS_Mac").html(errorThrow);
    }, 
    function(){
        $("#btnAceptarISS_Mac").button("option","disabled",exito);        
        $("#btnBuscarXNumContratoISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISS_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISS_Mac").button("option","disabled",exito);
        $("#btnNuevoISS_Mac").button("option","disabled",!exito);
        $("#btnSalirISS_Mac").button("option","disabled",false);
    }
);
}

function guardarSolicitudServicioISS_Mac(){
    if(esSuministroISS_Mac===true){        
        guardarSolicitudServicioSumISS_Mac();
    }else{        
        guardarSolicitudServicioEspISS_Mac();
    }
}

function crearTablaISS_Mac(){    
    jQuery("#listServiciosISS_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:650,                
        rowNum: 3,
        rowList: [3,5],
        colNames:['N&deg;','Servicio','Cant.','Cliente', 'Tiempo', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
            {
                name:'id',
                index:'id',
                width:2,
                align:'left',
                key:true,
                sortable:false
            },

            {
                name:'descripcion',
                index:'descripcion',
                width:18,
                align:'left',
                sortable:false
            },

            {
                name:'cantidad',
                index:'cantidad',
                width:2,
                sorttype:"int",
                align:'left', 
                hidden:true,
                sortable:false
            },

            {
                name:'descTipoCliente',
                index:'descTipoCliente',
                width:6,
                align:'left',
                sortable:false
            },
            {
                name:'tiempo',
                index:'tiempo',
                width:4,
                align:'center',
                sortable:false
            },
            {
                name:'btnEliminar',
                index:'btnEliminar', 
                width:2,
                align:'center',
                sortable:false
            }
        ],
        //        pager: "#plistServiciosISS_Mac",
        viewrecords: true,
        hidegrid: false,
        caption:"Servicios",
        sortname: 'sublote'            
    });     
    $.addBtnImprimir("#listServiciosISS_Mac");
}



function crearTablaActividadesISS_Mac(){    
    jQuery("#listActividadesISS_Mac").jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:450,                
        //        rowNum: 3,
        //        rowList: [3,5],
        colNames:['N&deg;','Actividad','Costo','Cantidad'],
        colModel:[
            {
                name:'id',
                index:'id',
                width:2,
                align:'left',
                key:true,
                sortable:false
            },

            {
                name:'descripcion',
                index:'descripcion',
                width:18,
                align:'left',
                sortable:false
            },

            {
                name:'precio',
                index:'precio',
                width:4,
                sorttype:"int",
                align:'right',
                formatter: 'number', 
                formatoptions: {
                    decimalPlaces: 2 , 
                    decimalSeparator:"."
                },
                sortable:false
            },

            {
                name:'cantidad',
                index:'cantidad',
                width:4,
                align:'left',
                sortable:false
            }
        ],
        //        pager: "#plistActividadesISS_Mac",
        viewrecords: true,
        caption:"Actividades",
        hidegrid: false,
        sortname: 'sublote'            
    });     
}

function eliminarFilaISSMac(numServicio){    
    var dataTmp = [];
    $("#listServiciosISS_Mac").delRowData(numServicio);
    $("#listServiciosISS_Mac").trigger('reloadGrid');          
    dataTmp= eval($("#listServiciosISS_Mac").getGridParam('data'));
    if(dataTmp.length===0){
        $("#txtIdAreaResISS_Mac").val("");
        $("#txtDescAreaResISS_Mac").val("");
    }            
    vaciarListaActividadesISSMac();
    actualizarPreciosISSMac();
    actualizarObsISS_Mac();
    activarComponentesVistaISS_Mac();
    adcoui("#btnAddServicioISS_Mac", true);
    $("#txtIdServicioISS_Mac").focus();
}
    
function actualizarObsISS_Mac(){
    var listaServicios = eval($("#listServiciosISS_Mac").getGridParam("data"));
    var msjObservacion="";
    if(listaServicios.length>0){
        msjObservacion="SERVICIOS SOLICITADOS: ";
    }else{}
    for(var i in listaServicios){
        msjObservacion = msjObservacion+"\u000A"+listaServicios[i].descripcion;
    }
    //    $("#txtObsISS_Mac").val(msjObservacion);
}

/*
 *MODO SE UTILIZA TRUE CUANDO EL PRECIO DE LA GRILLA YA POSE EL IGV*/    
function actualizarPreciosISSMac(){
    var dataTmp = [];
    var importe=Number(0);
    var igvH =$("#txtHIGVISS_Mac").val();
    var imp ="#txtImporteISS_Mac";
    var red="#txtRedondeoISS_Mac";
    var tot="#txtTotalISS_Mac";     
    var igv="#txtIGVISS_Mac";     
    
    dataTmp= eval($("#listActividadesISS_Mac").getGridParam('data'));    
    igvH=Number(igvH);
    $("input[id^='txtCantColISS_Mac']").each(function(id,input){        
        if(isNumeric($(input).val())){
            importe = importe + Number(dataTmp[id].precio*$(input).val());
        }
    });

    importe = Number(redondea(importe,2));
    
    
    var montos = getMontosCalculados(importe, igvH);
    
    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}   

function evaluarPaginaISSMac(){
    //EN SERVICIOS
    var listServ= [];
    listServ = eval($("#listServiciosISS_Mac").getGridParam('data'));
    if(listServ.length===0)            
    {
        $("#tabsISS_Mac").tabs("option", "selected", 0 );
        $("#txtIdServicioISS_Mac").focus();
        return "NO SE HAN ELEGIDO SERVICIOS";
    }

    //EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id:"#txtDocSoliISS_Mac",
        descripcion:"NUM_DOC"
    });
    
    if($("#txtIdTipoDocSoliISS_Mac").val()!=2){   
        compSoli.push({
            id:"#txtNombresSoliISS_Mac",
            descripcion:"NOMBRES"
        },{
            id:"#txtApePatSoliISS_Mac",
            descripcion:"APELLIDO_PATERNO"
        },{
            id:"#txtApeMatSoliISS_Mac",
            descripcion:"APELLIDO_MATERNO"
        });
    }else{
        compSoli.push({
            id:"#txtRazSocialSoliISS_Mac",
            descripcion:"RAZON_SOCIAL"
        });
        if($("#txtEstablecimientoSoliISS_Mac").is(":disabled")!== true)
        {
            compSoli.push({
                id:"#txtEstablecimientoSoliISS_Mac",
                descripcion:"ESTABLECIMIENTO"
            });
        }
    }
    compSoli.push({
        id:"#txtDirSoliISS_Mac",
        descripcion:"DIRECCI&Oacute;N"
    });
    if($("#txtNumInscripcionISS_Mac").attr("disabled")){
        compSoli.pop();
        compSoli.pop();        
    }
    
    var mensajeSoli = evaluarCamposVacios(compSoli);
    if($.trim(mensajeSoli).length !==0){  
        $("#tabsISS_Mac").tabs("option", "selected", 1 );
        return "CAMPOS FALTANTES EN SOLICITANTE: "+mensajeSoli;
    }
    
    if($("#txtIdTipoDocSoliISS_Mac").val()==2){
        if(!$("#chkTipoSoliISS_Mac").is(":checked")){
            $("#tabsISS_Mac").tabs("option", "selected", 1 );
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }        
    }
    
    if(getSolFactISS_Mac()===true){
        var isUnidadInmo = valch("#chkUInidadInmoliariaSoliISS_Mac");
        if(isUnidadInmo===true){
            var siJunta = valch("#rdoJuntaPropSiISS_Mac");
            var noJunta = valch("#rdoJuntaPropNoISS_Mac");
            if(siJunta===false && noJunta===false){
                return "SOLICITANTE: ESPECIFICAR SI EXISTE JUNTA DE PROPIETARIOS DE LA UNIDAD INMOBILIARIA";    
            }
        }
    }
    
    if(($.trim($("#txtEmailSolISS_Mac").val()).length!=0)){
        if(!valida_email($("#txtEmailSolISS_Mac").val())){
            var salida= "";
            salida=salida+"CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailSolISS_Mac").focus();            
            return ""+salida;
        }
    }
    
    if($.trim(evaluarCamposVacios([{
            id:"#txtDirSoliISS_Mac",
            descripcion:"DIRECCI&Oacute;N"
        }])).length !==0){
        $("#tabsISS_Mac").tabs("option", "selected", 1 );
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    
    //EN REPRESENTANTE        
    if($("#chkTipoSoliISS_Mac").is(":checked")){
        if($.trim(evaluarCamposVacios([{
                id:"#txtDirReprISS_Mac",
                descripcion:"DIRECCION"
            }])).length !==0){
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }            
        var compRepr = [
            {
                id:"#txtIdTipoDocReprISS_Mac",
                descripcion:"TIPO_DOCUMENTO"
            },

            {
                id:"#txtDocReprISS_Mac",
                descripcion:"NUM_DOC"
            },

            {
                id:"#txtNombresReprISS_Mac",
                descripcion:"NOMBRES"
            },

            {
                id:"#txtApePatReprISS_Mac",
                descripcion:"APELLIDO_PATERNO"
            },

            {
                id:"#txtApeMatReprISS_Mac",
                descripcion:"APELLIDO_MATERNO"
            },

            {
                id:"#txtDirReprISS_Mac",
                descripcion:"DIRECCI&Oacute;N"
            }];
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if($.trim(mensajeRepr).length !==0){  
            $("#tabsISS_Mac").tabs("option", "selected", 2 );
            return "CAMPOS FALTANTES EN REPRESENTANTE: "+mensajeRepr;
        }                        
    }        
    //EN PREDIO
    if(getSolFactISS_Mac()===true){
        var dataCamposPredio = [
            {
                id:"#txtDirPredISS_Mac",
                descripcion:"DIRECCI&Oacute;N_(LLENE_LOS_CAMPOS_NECESARIOS_Y_ACEPTE_DIRECCI&Oacute;N)"
            }];

        dataCamposPredio.push({
            id:"#txtIdCategoriaISS_Mac",
            descripcion:"CATEGOR&Iacute;A"
        },{
            id:"#txtIdEdificacionISS_Mac",
            descripcion:"EDIFICACI&Oacute;N"
        });


        var mensajePredio = evaluarCamposVacios(dataCamposPredio);
        if($.trim(mensajePredio).length !==0){  
            $("#tabsISS_Mac").tabs("option", "selected", 3 );
            return "CAMPOS FALTANTES EN PREDIO: "+mensajePredio;
        }
        
        var predioFormal = valch("#rdoPredioFormalISS_Mac");
        var predioInformal = valch("#rdoPredioInformalISS_Mac");
        if(predioFormal===false && predioInformal===false){
            return "CAMPOS FALTANTES EN PREDIO: SELECCIONAR SI EL PREDIO ES FORMAL O INFORMAL";
        }
        if(predioFormal===true){
            var predioSiInscrito = valch("#rdoPredioFormalSiRPISS_Mac");
            var predioNoInscrito = valch("#rdoPredioFormalNoRPISS_Mac");
            if(predioSiInscrito===false && predioNoInscrito===false){
                return "SI EL PREDIO ES FORMAL DEBE SELECCIONAR SI SE ENCUENTRA INSCRITO EN REGISTROS P&Uacute;BLICOS";
            }
        }
        
    }
    
    //SI ES QUE SE HA SELECCIONADO DIR SOLICITANTE = DIR PREDIO
    if($("#chkMismaProvDistPredISS_Mac").is(":checked")){
        if($("#txtDirPredISS_Mac").val() !=$("#txtDirSoliISS_Mac").val()){
            
            return "LA DIRECCI&Oacute;N DEL PREDIO DEBE SER IGUAL A LA DEL SOLICITANTE. RESUELVA Y ACEPTE DIRECCIONES";
        }            
    }
    //EN COMPLEMENTARIOS
    var compComp = [                
        {
            id:"#txtIdAreaResISS_Mac",
            descripcion:"AREA_RESPONSABLE"
        }
    ];
   
    
    if(getSolFactISS_Mac()===true){
        var listaServicios = eval($("#listServiciosISS_Mac").getGridParam('data'));
        var conAgua = false;
        var conDesa = false;
        for(var i in listaServicios){
            if(listaServicios[i].id==SERVICIOS.FACT_AGUA || listaServicios[i].id==SERVICIOS.FACT_AGUA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_AGUA_500aMasUU){            
                conAgua = true;
            }else if(listaServicios[i].id==SERVICIOS.FACT_DESA || listaServicios[i].id==SERVICIOS.FACT_DESA_1a3UU || listaServicios[i].id==SERVICIOS.FACT_DESA_4a100UU || listaServicios[i].id==SERVICIOS.FACT_DESA_101a500UU || listaServicios[i].id==SERVICIOS.FACT_DESA_500aMasUU){
                conDesa = true;
            }
        }
        
        if(conAgua===true && $("#txtIdDiametroCoaguaISS_Mac").val().length===0){
            compComp.push({
                id:"#txtIdDiametroCoaguaISS_Mac",
                descripcion:"DIAMETRO_CONEXION_AGUA"
            });
        }
        if(conDesa===true && $("#txtIdDiametroCodesaISS_Mac").val().length===0){
            compComp.push({
                id:"#txtIdDiametroCodesaISS_Mac",
                descripcion:"DIAMETRO_CONEXION_DESAGUE"
            });
        }
    }
    
    var mensajeComp = evaluarCamposVacios(compComp);
    if($.trim(mensajeComp).length !==0){
        $("#tabsISS_Mac").tabs("option", "selected", 4 );
        return "CAMPOS COMPLEMENTARIO: "+mensajeComp;
    }

    //EN DOCUMENTOS ADJUNTOS
    if(getSolFactISS_Mac()===true){
        if(esOficioISS_Mac===false){    
            $("#btnDocAdjISS_Mac").click();           
            return "";   
        }
        return "";        
    }
    return "";
}


function getDataFromServiciosISSMac(){
    var listTmp= [];
    listTmp = eval($("#listServiciosISS_Mac").getGridParam('data'));
    var list = [];
    for(var i in listTmp){
        var srv = {};
        srv.num = listTmp[i].id;        
        list.push(srv);
    }
    return list;
}

function getDataFromSoliISSMac(){
    var objDatComp={};       
    if($("#txtIdTipoDocSoliISS_Mac").val()==2){
        objDatComp.nombre=$("#txtRazSocialSoliISS_Mac").val();
        objDatComp.establecimiento=$("#txtEstablecimientoSoliISS_Mac").val();
        objDatComp.apeMat="";
        objDatComp.apePat="";
    }else{
        objDatComp.nombre=$("#txtNombresSoliISS_Mac").val();
        objDatComp.apeMat=$("#txtApeMatSoliISS_Mac").val();
        objDatComp.apePat=$("#txtApePatSoliISS_Mac").val();
        objDatComp.establecimiento="";
    }
    objDatComp.apeMat=$("#txtApeMatSoliISS_Mac").val();
    objDatComp.apePat=$("#txtApePatSoliISS_Mac").val();
    objDatComp.codigo=$("#txtDocSoliISS_Mac").val();
    objDatComp.dir=$("#txtDirSoliISS_Mac").val();
    objDatComp.dist=$("#txtIdDistritoSoliISS_Mac").val();
    objDatComp.prov=$("#txtIdProvinciaSoliISS_Mac").val();
    objDatComp.tipoComp="1";
    objDatComp.tipoDoc=$("#txtIdTipoDocSoliISS_Mac").val();
    objDatComp.lote=$("#txtLoteSoliISS_Mac").val();
    objDatComp.mzn=$("#txtMznSoliISS_Mac").val();        
    objDatComp.numMun=$("#txtNumeroSoliISS_Mac").val();
    objDatComp.numVia=$("#txtNumViaSoliISS_Mac").val();
    objDatComp.numZona=$("#txtNumZonaSoliISS_Mac").val();
    objDatComp.telcel=$("#txtTelCellSoliISS_Mac").val();
    objDatComp.telfijo=$("#txtTelFijoSoliISS_Mac").val();        
    objDatComp.email=$("#txtEmailSolISS_Mac").val();
    objDatComp.ref=$("#txtRefDirSoliISS_Mac").val();
    objDatComp.tipoUso="";
    objDatComp.unidadInmobiliaria=$("#chkUInidadInmoliariaSoliISS_Mac").is(":checked");
    objDatComp.juntaPropietarios=$("#rdoJuntaPropSiISS_Mac").is(":checked");
    objDatComp.predioFormal=false;
    objDatComp.inscritoSunarp=false;
    objDatComp.unidadGranConsumo=false;
    objDatComp.propiedadHorizontal=false;
    objDatComp.edif="";
    return objDatComp;
}

function getDataFromReprISSMac(){
    var objDatComp= {}; 
    objDatComp.apeMat=$("#txtApeMatReprISS_Mac").val();
    objDatComp.apePat=$("#txtApePatReprISS_Mac").val();
    objDatComp.codigo=$("#txtDocReprISS_Mac").val();
    objDatComp.dir=$("#txtDirReprISS_Mac").val();
    objDatComp.dist=$("#txtIdDistritoReprISS_Mac").val();
    objDatComp.prov=$("#txtIdProvinciaReprISS_Mac").val();
    objDatComp.tipoComp="2";
    objDatComp.tipoDoc=$("#txtIdTipoDocReprISS_Mac").val();
    objDatComp.lote=$("#txtLoteReprISS_Mac").val();
    objDatComp.mzn=$("#txtMznReprISS_Mac").val();
    objDatComp.nombre=$("#txtNombresReprISS_Mac").val();
    objDatComp.numMun=$("#txtNumeroReprISS_Mac").val();
    objDatComp.numVia=$("#txtNumViaReprISS_Mac").val();
    objDatComp.numZona=$("#txtNumZonaReprISS_Mac").val();
    objDatComp.telcel=$("#txtTelCellReprISS_Mac").val();
    objDatComp.telfijo=$("#txtTelFijoReprISS_Mac").val();
    objDatComp.email=$("#txtEmailReprISS_Mac").val();
    objDatComp.ref=$("#txtRefDirReprISS_Mac").val();
    objDatComp.ref=$("#txtRefDirReprISS_Mac").val();
    objDatComp.tipoUso="";
    objDatComp.unidadInmobiliaria=false;
    objDatComp.juntaPropietarios=false;
    objDatComp.predioFormal=false;
    objDatComp.inscritoSunarp=false;
    objDatComp.unidadGranConsumo=false;
    objDatComp.propiedadHorizontal=false;
    objDatComp.establecimiento="";
    objDatComp.edif="";
    return objDatComp;
}

function getDataFromPredISSMac(){
    var objDatComp= {};        
    objDatComp.apeMat="";
    objDatComp.apePat="";
    objDatComp.codigo="";
    objDatComp.establecimiento="";
    objDatComp.dir=$("#txtDirPredISS_Mac").val();
    objDatComp.dist=$("#txtIdDistritoPredISS_Mac").val();
    objDatComp.prov=$("#txtIdProvinciaPredISS_Mac").val();
    objDatComp.tipoComp="3";
    objDatComp.tipoDoc="";
    objDatComp.lote=$("#txtLotePredISS_Mac").val();
    objDatComp.mzn=$("#txtMznPredISS_Mac").val();
    objDatComp.nombre="";
    objDatComp.numMun=$("#txtNumeroPredISS_Mac").val();
    objDatComp.numVia=$("#txtNumViaPredISS_Mac").val();
    objDatComp.numZona=$("#txtNumZonaPredISS_Mac").val();
    objDatComp.telcel="";
    objDatComp.telfijo="";        
    objDatComp.email="";        
    objDatComp.ref=$("#txtRefDirPredISS_Mac").val();
    objDatComp.cat=$("#txtIdCategoriaISS_Mac").val();      
    objDatComp.edif=$("#txtIdEdificacionISS_Mac").val();
    objDatComp.tipoUso=$("#txtIdCategoriaISS_Mac").val();
    objDatComp.unidadInmobiliaria=false;
    objDatComp.juntaPropietarios=false;
    objDatComp.predioFormal=$("#rdoPredioFormalISS_Mac").is(":checked");
    objDatComp.inscritoSunarp=$("#rdoPredioFormalSiRPISS_Mac").is(":checked");    
    objDatComp.unidadGranConsumo=$("#rdoGranConsumoISS_Mac").is(":checked");
    objDatComp.propiedadHorizontal=$("#rdoPropiedadHorizontalISS_Mac").is(":checked");
    return objDatComp;
}


function llenaCamposSoliISS_Mac(data){    
    $("#txtDocSoliISS_Mac").val(data.codigoCliente); 
    asignarValorAC("#txtIdTipoDocSoliISS_Mac", "#txtDescTipoDocSoliISS_Mac", data.idTipoDocumento);
    $("#txtTelCellSoliISS_Mac").val(data.telefono);
    $("#txtTelFijoSoliISS_Mac").val(data.telefono);
    $("#txtIdProvinciaSoliISS_Mac").val(data.idProvincia);
    $("#txtDescProvinciaSoliISS_Mac").val(data.descripcionProvincia);
    $("#txtIdDistritoSoliISS_Mac").val(data.idDistrito);
    $("#txtDescDistritoSoliISS_Mac").val(data.descripcionDistrito);    
    $("#txtNumZonaSoliISS_Mac").val(data.zona.numZona);
    $("#txtTipoZonaSoliISS_Mac").val(data.zona.idTipoZonaT);
    $("#txtDescZonaSoliISS_Mac").val(data.zona.descripcionZona);
    $("#txtNumViaSoliISS_Mac").val(data.via.numVia);
    $("#txtTipoViaSoliISS_Mac").val(data.via.idTipoViaT);
    $("#txtDescViaSoliISS_Mac").val(data.via.descripcionVia);
    $("#txtMznSoliISS_Mac").val(data.manzana);
    $("#txtLoteSoliISS_Mac").val(data.lote=="0"?"":data.lote);
    $("#txtNumeroSoliISS_Mac").val(data.nroMunicipal=="0"?"":data.nroMunicipal);
    $("#txtRefDirSoliISS_Mac").val(data.referencia);
    $("#txtDirSoliISS_Mac").val(data.direccion);
    asignarValorAC("#txtIdCategoriaISS_Mac", "#txtDescCategoriaISS_Mac", data.idCategoria);
    if(data.idTipoDocumento=="2"){
        $("#txtRazSocialSoliISS_Mac").val(data.nombre);
        $("#txtEstablecimientoSoliISS_Mac").val(data.descClienteRucEstablecimiento);        
    } 
    else{
        $("#txtNombresSoliISS_Mac").val(data.nombre);
        $("#txtApePatSoliISS_Mac").val(data.apellidoPaterno);
        $("#txtApeMatSoliISS_Mac").val(data.apellidoMaterno);
    }
    if(data.idCoaguaDiametro!=null)asignarValorAC("#txtIdDiametroCoaguaISS_Mac", "#txtDescDiametroCoaguaISS_Mac", data.idCoaguaDiametro);
    if(data.idCodesaDiametro!=null)asignarValorAC("#txtIdDiametroCodesaISS_Mac", "#txtDescDiametroCodesaISS_Mac", data.idCodesaDiametro);
    verificarTipoDocCliente(data.idTipoDocumento,"#txtDocSoliISS_Mac",".trPersonaSoliISS_Mac",".trInstitucionSoliISS_Mac");
    $(".clDatCliSoliISS").attr("disabled",true);
    $(".clPDDepSoliISS_Mac").attr("disabled",true);
    $(".clPDSoliISS_Mac").attr("disabled",true);
    $(".clDocCliSoliISS").attr("disabled",true);
    $(".clDatCompSoliISS").attr("disabled",true);
    $("#btnBuscarClienteSoliISS_Mac").button("option", "disabled",true);
    $("#btnAceptarDirSoliISS_Mac").button("option", "disabled",true);
}

function llenaCamposSoli2ISS_Mac(data){
    $("#txtDocSoliISS_Mac").val(data.tbClientePK.idCliente); 
    asignarValorAC("#txtIdTipoDocSoliISS_Mac", "#txtDescTipoDocSoliISS_Mac", data.tbClientePK.idTipoDocumentoT);
    $("#txtTelCellSoliISS_Mac").val(data.telefonoCliente);
    $("#txtTelFijoSoliISS_Mac").val(data.telefonoCliente);
    if(data.tbClientePK.idTipoDocumentoT=="2"){
        $("#txtRazSocialSoliISS_Mac").val(data.nombreCliente);
        $("#txtEstablecimientoSoliISS_Mac").val(data.descEstablecimiento);
        verificarTipoDocCliente(data.tbClientePK.idTipoDocumentoT,"#txtDocSoliISS_Mac",".trPersonaSoliISS_Mac",".trInstitucionSoliISS_Mac");
    } 
    else{
        $("#txtNombresSoliISS_Mac").val(data.nombreCliente);
        $("#txtApePatSoliISS_Mac").val(data.apellidoPaterno);
        $("#txtApeMatSoliISS_Mac").val(data.apellidoMaterno);
    }
    
    $("#txtIdProvinciaSoliISS_Mac").val(data.dt.idProvincia);
    $("#txtDescProvinciaSoliISS_Mac").val(data.dt.descProvincia);
    $("#txtIdDistritoSoliISS_Mac").val(data.dt.idDistrito);
    $("#txtDescDistritoSoliISS_Mac").val(data.dt.descDistrito);    
    $("#txtNumZonaSoliISS_Mac").val(data.dt.numZona);
    $("#txtTipoZonaSoliISS_Mac").val(data.dt.tipoZona);
    $("#txtDescZonaSoliISS_Mac").val(data.dt.descZona);
    $("#txtNumViaSoliISS_Mac").val(data.dt.numVia);
    $("#txtTipoViaSoliISS_Mac").val(data.dt.tipoVia);
    $("#txtDescViaSoliISS_Mac").val(data.dt.descVia);
    $("#txtMznSoliISS_Mac").val(data.dt.manzana);
    $("#txtLoteSoliISS_Mac").val(data.dt.lote);
    $("#txtNumeroSoliISS_Mac").val(data.dt.numero);
    $("#txtRefDirSoliISS_Mac").val(data.dt.referencia);
    $("#txtDirSoliISS_Mac").val(data.dt.direccionCompleta);
       
    $(".clPDDepSoliISS_Mac").attr("disabled",true);
    $(".clPDSoliISS_Mac").attr("disabled",true);
    $(".clDocCliSoliISS").attr("disabled",true);
    $("#btnBuscarClienteSoliISS_Mac").button("option", "disabled",true);
    $(".clDatCompSoliISS").attr("disabled",true);
    
    //    $("#btnAceptarDirSoliISS_Mac").button("option", "disabled",true);
}

function llenaCamposPred2ISS_Mac(data){
    $("#txtIdProvinciaPredISS_Mac").val(data.idProvincia);
    $("#txtDescProvinciaPredISS_Mac").val(data.descProvincia);
    $("#txtIdDistritoPredISS_Mac").val(data.idDistrito);
    $("#txtDescDistritoPredISS_Mac").val(data.descDistrito);    
    $("#txtNumZonaPredISS_Mac").val(data.numZona);
    $("#txtTipoZonaPredISS_Mac").val(data.tipoZona);
    $("#txtDescZonaPredISS_Mac").val(data.descZona);
    $("#txtNumViaPredISS_Mac").val(data.numVia);
    $("#txtTipoViaPredISS_Mac").val(data.tipoVia);
    $("#txtDescViaPredISS_Mac").val(data.descVia);
    $("#txtMznPredISS_Mac").val(data.manzana);
    $("#txtLotePredISS_Mac").val(data.lote);
    $("#txtNumeroPredISS_Mac").val(data.numero);
    $("#txtRefDirPredISS_Mac").val(data.referencia);
    $("#txtDirPredISS_Mac").val(data.direccionCompleta);
    
    $(".clPDDepPredISS_Mac").attr("disabled",true);
    $("#btnAceptarDirPredISS_Mac").button("option", "disabled",true);
}

function llenaCamposReprISS_Mac(data){
    if(data !==null){
        $("#txtDocReprISS_Mac").val(data.codigoCliente); 
        asignarValorAC("#txtIdTipoDocReprISS_Mac", "#txtDescTipoDocReprISS_Mac", data.idTipoDocumento);
        $("#txtTelCellReprISS_Mac").val(data.telefono);
        $("#txtTelFijoReprISS_Mac").val(data.telefono);
        $("#txtIdProvinciaReprISS_Mac").val(data.idProvincia);
        $("#txtDescProvinciaReprISS_Mac").val(data.descripcionProvincia);
        $("#txtIdDistritoReprISS_Mac").val(data.idDistrito);
        $("#txtDescDistritoReprISS_Mac").val(data.descripcionDistrito);    
        $("#txtNumZonaReprISS_Mac").val(data.zona.numZona);
        $("#txtTipoZonaReprISS_Mac").val(data.zona.idTipoZonaT);
        $("#txtDescZonaReprISS_Mac").val(data.zona.descripcionZona);
        $("#txtNumViaReprISS_Mac").val(data.via.numVia);
        $("#txtTipoViaReprISS_Mac").val(data.via.idTipoViaT);
        $("#txtDescViaReprISS_Mac").val(data.via.descripcionVia);
        $("#txtMznReprISS_Mac").val(data.manzana);
        $("#txtLoteReprISS_Mac").val(data.lote=="0"?"":data.lote);
        $("#txtNumeroReprISS_Mac").val(data.nroMunicipal=="0"?"":data.nroMunicipal);
        $("#txtRefDirReprISS_Mac").val(data.referencia);
        $("#txtDirReprISS_Mac").val(data.direccion);                
        if(data.idTipoDocumento=="2"){
            $("#txtRazSocialReprISS_Mac").val(data.nombre);
            verificarTipoDocCliente(data.idTipoDocumento,"#txtDocReprISS_Mac",".trPersonaReprISS_Mac",".trInstitucionSoliISS_Mac");
        } 
        else{
            $("#txtNombresReprISS_Mac").val(data.nombre);
            $("#txtApePatReprISS_Mac").val(data.apellidoPaterno);
            $("#txtApeMatReprISS_Mac").val(data.apellidoMaterno);
        }
        $(".clPDDepReprISS_Mac").attr("disabled",true);
        $(".clPDReprISS_Mac").attr("disabled",true);
        $(".clDocCliReprISS").attr("disabled",true);
        $(".clDatCompReprISS").attr("disabled",true);
        $("#btnBuscarClienteReprISS_Mac").button("option", "disabled",true);
        $("#btnAceptarDirReprISS_Mac").button("option", "disabled",true);
    }else{        
        $("#divReprISS_Mac :[type=text], :[type=textarea] ").val("");
        $(".clPDDepReprISS_Mac").attr("disabled",true);
        $(".clPDReprISS_Mac").attr("disabled",true);
        $(".clDocCliReprISS").attr("disabled",false);
        $(".clDatCompReprISS").attr("disabled",false);
        $("#btnBuscarClienteReprISS_Mac").button("option", "disabled",false);
        $("#btnAceptarDirReprISS_Mac").button("option", "disabled",true);
    }    
}

function llenaCamposPredISS_Mac(data){    
    $("#txtIdProvinciaPredISS_Mac").val(data.idProvincia);
    $("#txtDescProvinciaPredISS_Mac").val(data.descripcionProvincia);
    $("#txtIdDistritoPredISS_Mac").val(data.idDistrito);
    $("#txtDescDistritoPredISS_Mac").val(data.descripcionDistrito);    
    $("#txtNumZonaPredISS_Mac").val(data.zona.numZona);
    $("#txtTipoZonaPredISS_Mac").val(data.zona.idTipoZonaT);
    $("#txtDescZonaPredISS_Mac").val(data.zona.descripcionZona);
    $("#txtNumViaPredISS_Mac").val(data.via.numVia);
    $("#txtTipoViaPredISS_Mac").val(data.via.idTipoViaT);
    $("#txtDescViaPredISS_Mac").val(data.via.descripcionVia);
    $("#txtMznPredISS_Mac").val(data.manzana);
    $("#txtLotePredISS_Mac").val(data.lote=="0"?"":data.lote);
    $("#txtNumeroPredISS_Mac").val(data.nroMunicipal=="0"?"":data.nroMunicipal);
    $("#txtRefDirPredISS_Mac").val(data.referencia);
    $("#txtDirPredISS_Mac").val(data.direccion);      
    if(data.idTipoEdificacion!=null)asignarValorAC('#txtIdEdificacionISS_Mac', '#txtDescEdificacionISS_Mac', data.idTipoEdificacion, null);
    if(data.predioFormal!=null){
        if(data.predioFormal){
            $('#rdoPredioFormalISS_Mac').attr("checked",true);
            $('#rdoPredioFormalISS_Mac').click();
            data.predioInscritoSunarp?$('#rdoPredioFormalSiRPISS_Mac').attr("checked",true):$('#rdoPredioFormalNoRPISS_Mac').attr("checked",true);
        }else{
            $('#rdoPredioInformalISS_Mac').attr("checked",true);
        }
    }
    $(".clPDDepPredISS_Mac").attr("disabled",true);
    $("#btnAceptarDirPredISS_Mac").button("option", "disabled",true);
}
function cargarTipoEdificacionPorTipoUsoSSMac( idTipoUso,listaTipoEdificacion){
    var nuevaListaTipoEdificacion;
    asignarValorAC("#txtIdEdificacionISS_Mac", "#txtDescEdificacionISS_Mac", "");
    $("#rdoGranConsumoISS_Mac").attr("checked",false);
    $("#rdoPropiedadHorizontalISS_Mac").attr("checked",false);
    switch(idTipoUso){
        case TIPOUSO.DOMESTICO:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion){
                if(tipoEdificacion.id===TIPOEDIFICACION.LOCAL_UNICO ||tipoEdificacion.id===TIPOEDIFICACION.MULTILOCAL ||tipoEdificacion.id===TIPOEDIFICACION.UNICA){
                    return false;
                }else{
                    return true;
                }
            });
            break;
        case TIPOUSO.COMERCIAL:
        case TIPOUSO.INDUSTRIAL:
        case TIPOUSO.ESTATAL:
        case TIPOUSO.SOCIAL:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion){
                if(tipoEdificacion.id===TIPOEDIFICACION.UNIFAMILIAR ||tipoEdificacion.id===TIPOEDIFICACION.MULTIFAMILIAR ||tipoEdificacion.id===TIPOEDIFICACION.CONJUNTO_HABITACIONAL || tipoEdificacion.id===TIPOEDIFICACION.UNICA){
                    return false;
                }else{
                    return true;
                }
            });
            break;
        case TIPOUSO.TEMPORAL:
        case TIPOUSO.PILETA:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion){
                if(tipoEdificacion.id===TIPOEDIFICACION.UNICA){
                    return true;
                }else{
                    return false;
                }
            });
            break;
    }
    cargaDataAutoComp(nuevaListaTipoEdificacion, "#txtIdEdificacionISS_Mac", "#txtDescEdificacionISS_Mac","#rdoPredioInformalISS_Mac",function(idTipoEdificacion){
        checkarUnidadGranConsumoSSMac(idTipoEdificacion);        
    });
}
function checkarUnidadGranConsumoSSMac(idTipoEdificacion){
    $("#rdoGranConsumoISS_Mac").attr("checked",false);
    $("#rdoPropiedadHorizontalISS_Mac").attr("checked",false);
    if(idTipoEdificacion===TIPOEDIFICACION.MULTIFAMILIAR || idTipoEdificacion===TIPOEDIFICACION.CONJUNTO_HABITACIONAL){
        $("#rdoGranConsumoISS_Mac").attr("checked",true);
        $("#rdoPropiedadHorizontalISS_Mac").attr("checked",true);
        return;
    }else{
        var idTipoUso = $("#txtIdCategoriaISS_Mac").val();    
        if(idTipoUso===TIPOUSO.COMERCIAL || idTipoUso===TIPOUSO.INDUSTRIAL || idTipoUso===TIPOUSO.ESTATAL){
            $("#rdoGranConsumoISS_Mac").attr("checked",true);
        }
    }
}

function checkDocumentosAdjuntos(docAdj){
    for(var i in docAdj){
        if(docAdj[i].flagRecibido)$(tablaDA_ISS_Mac).setSelection(docAdj[i].idDato, true);
    }
}