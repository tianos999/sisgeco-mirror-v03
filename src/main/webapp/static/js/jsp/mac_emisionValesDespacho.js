/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicializar_mac_emisionValesDespacho(){
    crearComponentesEVD_Mac();
    asignarEventosEVD_Mac();    
    iniciarEVD_Mac();
}

function crearComponentesEVD_Mac(){
    
    /*cargaDataAutoComp(listas.listaMedidor, "#txtIdConceptoVentaVA_Mac", "","", function(a){
        iniciarVA_Mac();
        setMensaje("#mensajeVA_Mac", "",0);
        setMensaje("#motivoVA_Mac", "",0);    
        $("#tabsVA_Mac").tabs("option", "selected",0 );
        $('#tabsVA_Mac').tabs({
            disabled: [1]
        });
    }, 1);*/
    
    $("#btnBuscarValeEVD_Mac").button();    
    estilizaBoton("#btnBuscarValeEVD_Mac", BTN.BUSCAR);
    $("#btnRecargarEVD_Mac").button();    
    estilizaBoton("#btnRecargarEVD_Mac", BTN.NUEVO);
    $("#btnDespacharEVD_Mac").button();
    estilizaBoton("#btnDespacharEVD_Mac", BTN.GUARDAR);
    $("#btnCerrarEVD_Mac").button();
    estilizaBoton("#btnCerrarEVD_Mac", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-cierreEVD_Mac", null, function(){
        cerrarPestania();
    }, null, "DESEA CERRAR EL DESPACHO DE VALES DE VENTA DE AGUA");
     crearDialogMensajeConfirmacion("#dialog-realizaDespachoEVD_Mac", null, function(){
        despacharValeEVD_Mac();
    }, null, "DESEA REGISTRAR EL DESPACHO DEL VALE");
    
    var fechaMinima = $.datepicker.parseDate('dd/mm/yy', fechaActualEVD_Mac);
    fechaMinima.setDate(fechaMinima.getDate() - parseInt('4'));
    $("#txtFechaDespachoEVD_Mac").datepicker({
        firstDay: 1, 
        changeMonth: true, 
        changeYear: true,
        dateFormat:'dd/mm/yy',
        maxDate: fechaActualEVD_Mac
    });
    $("#txtFechaDespachoEVD_Mac").mask("99/99/9999");
}

function asignarEventosEVD_Mac(){
    
    saltoSiguiente("#txtNumValeEVD_Mac", "#btnBuscarValeEVD_Mac", 'num');
    saltoSiguiente("#txtCodigoMedidorEVDMAC", "#txtVolumenInicialEVDMAC");
    saltoSiguiente("#txtVolumenInicialEVDMAC", "#txtVolumenFinalEVDMAC");          
    saltoSiguiente("#txtVolumenFinalEVDMAC", "#txtDespachoHI_Mac");          
    saltoSiguiente("#txtDespachoHI_Mac", "#txtDespachoHF_Mac");          
    saltoSiguiente("#txtDespachoHF_Mac", "#txtNombreConductor_Mac");          
    saltoSiguiente("#txtNombreConductor_Mac", "#txtDniConductor_Mac");          
    saltoSiguiente("#txtDniConductor_Mac", "#taObservaciones_Mac");          
    saltoSiguiente("#taObservaciones_Mac", "#btnDespacharEVD_Mac");          
    
    $("#btnRecargarEVD_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoEVD_Mac").val(),"recargar","#divPadreEVD_Mac"); 
    });
    
    $("#btnCerrarEVD_Mac").click(function(){
        $("#dialog-cierreEVD_Mac").dialog("open");      
    });
    
    $("#btnBuscarValeEVD_Mac").click(function(){
        var numCorrVale = $("#txtNumValeEVD_Mac").val();
        if(numCorrVale.length===0){
            setMensaje("#mensajeEVD_Mac","INGRESE UN NUMERO DE VALE PARA CONSULTAR", 3,true);
            $("#txtNumValeEVD_Mac").focus();
            return;
        }else{
            buscarValeEVD_Mac();
        }
    });
    
    $("#btnDespacharEVD_Mac").click(function(){
        var numCorrVale = $("#lblNumValeEVD_Mac").html();
        if(numCorrVale.length===0){
            setMensaje("#mensajeEVD_Mac","INGRESE UN NUMERO DE VALE PARA CONSULTAR", 3,true);
            $("#txtNumValeEVD_Mac").focus();
            return;
        }else{
            var campos=[];
            campos.push(
                {
                    id:"#txtFechaDespachoEVD_Mac",
                    descripcion:"FECHA_DESPACHO"
                },
                {
                    id:"#txtCodigoMedidorEVDMAC",
                    descripcion:"C\xD3DIGO_MEDIDOR"
                },
                {
                    id:"#txtVolumenInicialEVDMAC",
                    descripcion:"LECTURA_INICIAL"
                },
                {
                    id:"#txtVolumenFinalEVDMAC",
                    descripcion:"LECTURA_FINAL"
                },
                {
                    id:"#txtDespachoHI_Mac",
                    descripcion:"HORA_INICIAL"
                },
                {
                    id:"#txtDespachoHF_Mac",
                    descripcion:"HORA_FINAL"
                },
                {
                    id:"#txtNombreConductor_Mac",
                    descripcion:"NOMBRE_CONDUCTOR"
                },
                {
                    id:"#txtDniConductor_Mac",
                    descripcion:"DNI_CONDUCTOR"
                }
            );
            var mensaje = evaluarCamposVacios(campos);
            if($.trim(mensaje).length!=0){
                setMensaje("#mensajeEVD_Mac", "CAMPOS FALTANTES: "+mensaje, 3, true);
                return;
            }
            $("#dialog-realizaDespachoEVD_Mac").dialog("open");
        }
    });
    
}

function iniciarEVD_Mac(){
    adcoui("#btnDespacharEVD_Mac", false);    
    $("#txtDespachoHI_Mac").mask("Hn:Nn xy");
    $("#txtDespachoHF_Mac").mask("Hn:Nn xy");
}

function despacharValeEVD_Mac(){
    var numCorrVale = $("#lblNumValeEVD_Mac").html();
    var fechaDespacho = $("#txtFechaDespachoEVD_Mac").val();
    var codigoMedidor = $("#txtCodigoMedidorEVDMAC").val();
    var volumenInicial = $("#txtVolumenInicialEVDMAC").val();
    var volumenFinal = $("#txtVolumenFinalEVDMAC").val();
    var horaInicial = $("#txtDespachoHI_Mac").val();
    var horaFinal = $("#txtDespachoHF_Mac").val();
    var nombreConductor= $("#txtNombreConductor_Mac").val();
    var dniConductor = $("#txtDniConductor_Mac").val();
    var observaciones = $("#taObservaciones_Mac").val();
    var url = "despacharValeAgua.htm";
    ajaxGeneral(url,{
        numCorrVale: numCorrVale,
        codigoMedidor : codigoMedidor,
        fechaDespacho: fechaDespacho,
        volumenInicial : volumenInicial,
        volumenFinal : volumenFinal,
        horaInicial : horaInicial,
        horaFinal: horaFinal,
        observaciones : observaciones,
        nombreConductor : nombreConductor,
        dniConductor : dniConductor
    }, function(){
        adcoui("#btnDespacharEVD_Mac", false);
        setMensaje("#mensajeEVD_Mac","DESPACHANDO VALE...", 2);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){                             
            setMensaje("#mensajeEVD_Mac",mensaje, 2);                    
        }, function(error){
            setMensaje("#mensajeEVD_Mac",error, 3);
            adcoui("#btnDespacharEVD_Mac", true);
            $("#btnDespacharEVD_Mac").focus();
        }, function(error){
            setMensaje("#mensajeEVD_Mac",error, 3);
            adcoui("#btnDespacharEVD_Mac", true);
            $("#btnDespacharEVD_Mac").focus();
        });
    }, function(a,b,error){
        setMensaje("#mensajeEVD_Mac",error, 4);
        adcoui("#btnDespacharEVD_Mac", true);
        $("#btnDespacharEVD_Mac").focus();
    }, function(){
        
        });
}

function buscarValeEVD_Mac(){
    var numCorrVale = $("#txtNumValeEVD_Mac").val();
    var url = "buscarInfoValeDespacho.htm";
    var exito=false;
    ajaxGeneral(url,{
        numCorrVale: numCorrVale
    }, function(){
        adcoui("#btnBuscarValeEVD_Mac", false);
        setMensaje("#mensajeEVD_Mac","BUSCANDO VALE...", 2);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var d = JSON.parse(data);
            llenarCabeceraEVD_Mac(d);
            $("#txtFechaDespachoEVD_Mac").datepicker("option", "minDate", d.fechaRegistroVale);
            $("#txtFechaDespachoEVD_Mac").datepicker("option", "maxDate", d.fechaVencimientoVale);
            setMensaje("#mensajeEVD_Mac",mensaje, 2);  
            adcoui("#btnDespacharEVD_Mac", true);            
            exito=true;            
        }, function(error){
            setMensaje("#mensajeEVD_Mac",error, 3);
            adcoui("#btnBuscarValeEVD_Mac", true);
            $("#txtNumValeEVD_Mac").focus();
            exito=false;            
        }, function(error){
            setMensaje("#mensajeEVD_Mac",error, 3);
            adcoui("#btnBuscarValeEVD_Mac", true);
            $("#txtNumValeEVD_Mac").focus();
            exito=false;
        });
    }, function(a,b,error){
        setMensaje("#mensajeEVD_Mac",error, 4);
        adcoui("#btnBuscarValeEVD_Mac", true);
        $("#txtNumValeEVD_Mac").focus();
        exito=false;
    }, function(){
            habilitarCajasEVD_Mac(exito);
            if(exito)$("#txtFechaDespachoEVD_Mac").focus();
        });
}
function llenarCabeceraEVD_Mac(data){
    $("#lblNumValeEVD_Mac").html(data.idCorrVale);
    $("#lblNumCompraEVD_Mac").html(data.idCorrCompra);
    $("#lblValeEVD_Mac").html(data.enumVale);
    $("#lblVolumenEVD_Mac").html(data.volumenDespacho);
    $("#lblPozoEVD_Mac").html(data.idPozo+"-"+data.descPozo);
    $("#lblCisternaParticularEVD_Mac").html(data.cisternaParticular);
    $("#lblCisternaEPSEVD_Mac").html(data.cisternaEPS);
    $("#lblNombreClienteEVD_Mac").html(data.nombreCliente);
    $("#lblInfoZonalEVD_Mac").html(data.zonal);
    $("#lblInfoVencimientoEVD_Mac").html(data.fechaVencimientoVale);
    $("#txtCodigoMedidorEVDMAC").val(data.codigoMedidor);    
    
}

function after_ready_mac_emisionValesDespacho(listaPozos){    
    if(listaPozos.length>0){
        var pozos="";
        for(var i in listaPozos){
            pozos+=listaPozos[i].id+"-"+listaPozos[i].descripcion+", ";
        }
        pozos=pozos.substr(0, pozos.length-2);
        setMensaje("#mensajeEVD_Mac","NO PUEDE DESPACHAR AGUA POR TENER LIQUIDACIONES PENDIENTES EN LOS POZOS: "+pozos, 3);
         adco("#txtNumValeEVD_Mac", false);
        adcoui("#btnBuscarValeEVD_Mac", false);         
    }else{
        $("#txtNumValeEVD_Mac").focus();    
    }
    habilitarCajasEVD_Mac(false);
}

function habilitarCajasEVD_Mac(flag){
    adco("#txtCodigoMedidorEVDMAC",flag);
    adco("#txtVolumenInicialEVDMAC",flag);
    adco("#txtVolumenFinalEVDMAC",flag);
    adco("#txtDespachoHI_Mac",flag);
    adco("#txtDespachoHF_Mac",flag);
    adco("#txtNombreConductor_Mac",flag);
    adco("#txtDniConductor_Mac",flag);
    adco("#taObservaciones_Mac",flag);
    adco("#txtFechaDespachoEVD_Mac",flag);
}