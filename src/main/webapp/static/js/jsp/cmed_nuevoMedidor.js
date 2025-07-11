function iniciar_cmed_nuevoMedidor(fechaActual){
    $("#btnGuardarNM").button();
    $("#buscarNM").button();
    estilizaBoton("#buscarNM",BTN.BUSCAR);
    estilizaBoton("#btnGuardarNM",BTN.GUARDAR);
    $('#tabsNM').crearTabs();
    
    $("#cmbMarcaNM").change(function(){
        funcion_ajax_cargaMarcaModelo($("#cmbMarcaNM").val(),$("#cmbModeloNM"));
    });
        
    saltoSiguiente("#txtCodMedidorNM", "#buscarNM");
    saltoSiguiente("#cmbMarcaNM", "#cmbModeloNM");
    saltoSiguiente("#cmbModeloNM", "#cmbCondicionNM");
    saltoSiguiente("#cmbCondicionNM", "#cmbClaseNM");        
    saltoSiguiente("#cmbClaseNM", "#cmbCapacidadNM");
    saltoSiguiente("#cmbCapacidadNM", "#cmbProcedenciaNM");
    saltoSiguiente("#cmbProcedenciaNM", "#cmbDiametroNM");
    saltoSiguiente("#cmbDiametroNM", "#txtAnioFabNM");
    saltoSiguiente("#txtAnioFabNM", "#cmbTipoMedicionNM");
    saltoSiguiente("#cmbTipoMedicionNM", "#cmbTipoUVM_NM");
    saltoSiguiente("#cmbTipoUVM_NM", "#cmbTipoCertificadoAprobacionNM");
    saltoSiguiente("#cmbTipoCertificadoAprobacionNM", "#cmbTipoFabricanteNM");
    saltoSiguiente("#cmbTipoFabricanteNM", "#cmbTipoVerificacionNM");
    saltoSiguiente("#cmbAlcanceNM", "#txtPmaNM");
    saltoSiguiente("#txtPmaNM", "#txtTmaNM");
    saltoSiguiente("#txtTmaNM", "#cmbSensibilidadNM");
    saltoSiguiente("#cmbSensibilidadNM", "#cmbLugarNM");
    saltoSiguiente("#cmbLugarNM", "#cmbFlujoNM");    
    saltoSiguiente("#cmbFlujoNM", "#cmbTipoLecturaNM");
    saltoSiguiente("#cmbTipoLecturaNM", "#cmbTipoNM");
    saltoSiguiente("#cmbTipoNM", "#cmbSubTipoNM");
    saltoSiguiente("#cmbSubTipoNM", "#cmbEsferaNM");
    saltoSiguiente("#cmbEsferaNM", "#cmbTransmisionNM");
    saltoSiguiente("#cmbTransmisionNM", "#txtPrecintoNM");
    saltoSiguiente("#txtPrecintoNM", "#cmbColorNM");
    saltoSiguiente("#cmbColorNM", "#cmbMaterialNM");
    saltoSiguiente("#cmbMaterialNM", "#btnGuardarNM");    
    
    saltoSiguiente("#txtLote", "#cmbCondicionNM");
    saltoSiguiente("#cmbExtremos", "#cmbColorNM");
    
    saltoSiguiente("#cmbTipoVerificacionNM", "#cmbTipoSolicitanteVerificacionNM");
    saltoSiguiente("#cmbTipoSolicitanteVerificacionNM", "#txtCertificadoVerificacionNM");
    saltoSiguiente("#txtCertificadoVerificacionNM", "#txtFechaVerificacionNM");
    saltoSiguiente("#txtFechaVerificacionNM", "#txtErrorRelativoQPermanenteNM");
    saltoSiguiente("#txtErrorRelativoQPermanenteNM", "#txtErrorRelativoQTransicionNM");
    saltoSiguiente("#txtErrorRelativoQTransicionNM", "#txtErrorRelativoQMinimoNM");
    saltoSiguiente("#txtErrorRelativoQMinimoNM", "#cmbTipoResultadoVerificacionNM");
    saltoSiguiente("#cmbTipoResultadoVerificacionNM", "#cmbAlcanceNM");
    
    ejecutarAccionEnterComponente("#cmbMarcaNM", function(){
        funcion_ajax_cargaMarcaModelo($("#cmbMarcaNM").val(),$("#cmbModeloNM"));
    }, "#cmbModeloNM");       
    
    $("#buscarNM").click(function(){
        var codigoMedidor=$("#txtCodMedidorNM").val();
        if(codigoMedidor.length<6){
            if(codigoMedidor.length!=0)
                $("#mensaNM").html("<span class='lbFracaso'>LA CANTIDAD MINIMA DE DIGITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 6</span>");
            $("#txtCodMedidorNM").focus();            
        }else{           
            ajaxGeneral("buscarMedidorPreliminar.htm", {
                codigoMedidor:codigoMedidor
            }, 
            function(){
                setMensaje("#mensaNM","BUSCANDO...",1);                            
                $("#buscarNM").button("option","disabled",true);
                $("#txtIdMedidorNM").val("");                
                bloqueaContenedor("#registrarMedidorPadre");
            },
            function(datare){                    
                ejecutarSuccessDefault(datare, 
                    function(mensaje, datare){
                        if(!$("#chkmasivoNM").is(":checked")){
                            $("#frmMedidorNuevo").get(0).reset();
                            $("#cmbModeloNM").html("");
                        }                            
                        habilita_deshabilita_nuevo_admin_medidor(true,true);
                        $("#btnGuardarNM").button("option", "disabled", false);
                        $("#mensaNM").html("<span class='lbinfo'>LOS CAMPOS CON (*) SON OBLIGATORIOS</span>");
                        $("#cmbMarcaNM").focus();
                        $("#txtIdMedidorNM").val(codigoMedidor);
                        //Se registra siempre medidores operativos.
                        $("#cmbEstadoConservacionNM").val("1");
                        $("#cmbEstadoConservacionNM").attr("disabled",true);
                        
                    }, function(fracaso){
                        $("#mensaNM").html(fracaso);
                        habilita_deshabilita_nuevo_admin_medidor(false,true);
                        $("#btnGuardarNM").button("option", "disabled", true);
                    },function(errorExcepcion){
                        $("#mensaNM").html(errorExcepcion);
                    }
                    );
            },
            function(jqXHR, textStatus, errorThrown){
                $("#mensaNM").html("<span class='lbExcpErr'>"+errorThrown+"</span>");
            },
            function(){
                $("#buscarNM").button("option","disabled",false);
                $("#buscarNM").blur(); 
                desbloqueaContenedor("#registrarMedidorPadre");
            }
            );         
        }        
    });
    
   
    $("#btnGuardarNM").click(function(){
        $("#mensaNM").html("<br/>");
        if($("#txtCodMedidorNM").val().length==0){
            $("#txtCodMedidorNM").focus();
        }else{
            var prueba = [
            {
                id:"#cmbMarcaNM",
                descripcion:"MARCA"
            },

            {
                id:"#cmbModeloNM",
                descripcion:"MODELO"
            },

            {
                id:"#cmbCondicionNM",
                descripcion:"CONDICION"
            },            

            {
                id:"#cmbClaseNM",
                descripcion:"CLASE"
            },

            {
                id:"#cmbCapacidadNM",
                descripcion:"CAPACIDAD"
            },

            {
                id:"#cmbProcedenciaNM",
                descripcion:"PROCEDENCIA"
            },

            {
                id:"#cmbDiametroNM",
                descripcion:"DI&Aacute;METRO"
            },

            {
                id:"#txtAnioFabNM",
                descripcion:"A&Ntilde;O_FAB"
            },

            {
                id:"#cmbTipoMedicionNM",
                descripcion:"TIPO_MEDICI\xD3N"
            },
            {
                id:"#cmbEstadoConservacionNM",
                descripcion:"ESTADO_CONSERVACI\xD3N"
            },
            {
                id:"#cmbTipoUVM_NM",
                descripcion:"TIPO_UNIDAD_VERIFICACI\xD3N_METROL\xD3GICA"
            },
            {
                id:"#cmbTipoCertificadoAprobacionNM",
                descripcion:"TIPO_CERTIFICADO_APROBACI\xD3N_MODELO"
            },
            {
                id: "#cmbTipoFabricanteNM",
                descripcion: "FABRICANTE"
            },
            {
                id: "#cmbAlcanceNM",
                descripcion: "ALCANCE"
            },
            {
                id: "#txtPmaNM",
                descripcion: "PMA"
            },
            {
                id: "#txtTmaNM",
                descripcion: "TMA"
            },
            {
                id: "#cmbSensibilidadNM",
                descripcion: "SENSIBILIDAD"
            },
            {
                id:"#cmbTipoVerificacionNM",
                descripcion:"TIPO_VERIFICACI\xF3N"
            },
            {
                id:"#cmbTipoSolicitanteVerificacionNM",
                descripcion:"TIPO_SOLICITANTE_DE_VERIFICACI\xF3N"
            },
            {
                id: "#txtCertificadoVerificacionNM",
                descripcion: "CERTIFICADO_VERIFICACI\xF3N"
            },
            {
                id: "#txtFechaVerificacionNM",
                descripcion: "FECHA_VERIFICACI\xF3N"
            },
            {
                id: "#txtErrorRelativoQPermanenteNM",
                descripcion: "ERROR_RELATIVO_QPERMANENTE"
            },
            {
                id: "#txtErrorRelativoQTransicionNM",
                descripcion: "ERROR_RELATIVO_QTRANSICI\xF3N"
            },
            {
                id: "#txtErrorRelativoQMinimoNM",
                descripcion: "ERROR_RELATIVO_QM\xEDNIMO"
            },
            {
                id: "#cmbTipoResultadoVerificacionNM",
                descripcion: "RESULTADO_VERIFICACI\xF3N_INICIAL"
            }
            ];
            var mensaje = evaluarCamposVacios(prueba,"-1");
            if($.trim(mensaje).length!=0){
                $("#mensaNM").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            }else{
                $("#dialog-guardarMedidorNM_Cmed").dialog("open");
            }
        }
    });
       
    $("#btnGuardarNM").button("option", "disabled", true);
    habilita_deshabilita_nuevo_admin_medidor(false,true);
    $("#dialog-guardarMedidorNM_Cmed").dialog("open")    ;

    crearDialogMensajeConfirmacion("#dialog-guardarMedidorNM_Cmed", null ,
        function(){
            guardaNuevoMedidorNM();
            $("#dialog-guardarMedidorNM_Cmed").dialog("close");
        },
        null, "\u00BF Esta Seguro que desea registrar un nuevo medidor ? ");
    $("#registrarMedidorPadre").show();
    
    $("#txtFechaVerificacionNM").datepicker({
        showWeek: false,
        firstDay: 1,
        changeMonth: true,
        changeYear: true,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaVerificacionNM").valid();
            $("#txtErrorRelativoQPermanenteNM").focus();
        }
    });
}
function guardaNuevoMedidorNM(){    
    var codigoMedi=$("#txtIdMedidorNM").val();
    ajaxGeneral("registrarMedidor.htm", {
        codMedi:codigoMedi,
        idMarca:$("#cmbMarcaNM").val(),
        idModelo:$("#cmbModeloNM").val(),
        Condicion:$("#cmbCondicionNM").val(),
        tipoMedi:$("#cmbTipoNM").val(),
        Lugar:$("#cmbLugarNM").val(),
        subTipo:$("#cmbSubTipoNM").val(),
        clase:$("#cmbClaseNM").val(),
        proceden:$("#cmbProcedenciaNM").val(),
        capaci:$("#cmbCapacidadNM").val(),
        diam:$("#cmbDiametroNM").val(),
        Transmi:$("#cmbTransmisionNM").val(),
        esfer:$("#cmbEsferaNM").val(),
        color:$("#cmbColorNM").val(),
        flujo:$("#cmbFlujoNM").val(),
        materi:$("#cmbMaterialNM").val(),
        tipoLectura:$("#cmbTipoLecturaNM").val(),
        anioFab:$("#txtAnioFabNM").val(),
        precin:$("#txtPrecintoNM").val(),
        idTipoMediMedidor:$("#cmbTipoMedicionNM").val(),
        idEstadoConservacion:$("#cmbEstadoConservacionNM").val(),
        idTipoUVM:$("#cmbTipoUVM_NM").val(),
        idTipoCertificadoAprobacion:$("#cmbTipoCertificadoAprobacionNM").val(),
        fabricante: $("#cmbTipoFabricanteNM").val(),
        alcance: $("#cmbAlcanceNM").val(),
        pma: $("#txtPmaNM").val(),
        tma: $("#txtTmaNM").val(),
        sensibilidad: $("#cmbSensibilidadNM").val(),
        nroCertificadoVerificacion: $("#txtCertificadoVerificacionNM").val(),
        fechaVerificacion: $("#txtFechaVerificacionNM").val(),
        errorRelativoQPermanente: $("#txtErrorRelativoQPermanenteNM").val(),
        errorRelativoQTransicion: $("#txtErrorRelativoQTransicionNM").val(),
        errorRelativoQMinimo: $("#txtErrorRelativoQMinimoNM").val(),
        idTipoResultadoVerificacion: $("#cmbTipoResultadoVerificacionNM").val(),
        idTipoVerificacionMedidor: $("#cmbTipoVerificacionNM").val(),
        idTipoSolicitanteVerificacionMedidor: $("#cmbTipoSolicitanteVerificacionNM").val()
    }, function(){
        $("#btnGuardarNM").button("option","disabled",true);
        $("#mensaNM").html("<span class='lbinfo'>REGISTRANDO MEDIDOR...</span>");
    }, function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datar){
                
                if($("#chkmasivoNM").is(":checked")){
                    $("#txtIdMedidorNM").val('');
                    $("#txtCodMedidorNM").val('');
                    $("#txtCodMedidorNM").focus();
                    $("#mensaNM").html(mensaje+"<span class='lbinfo2'>, Registre un nuevo Medidor</span>");
                    return;
                }
                else{
                    if(window.inicia_cmed_administrarMedidor){
                        $("#mensaNM").html(mensaje+"<span class='lbinfo2'>, ser\xE1 redirigido a la pantalla de Administraci\xF3n</span>");
                        var crearTabNuevo=true;
                        var indTab=-1;
                        $('#tabs_procesos ul li a').each(function(i) {
                            indTab=indTab+1;
                            if (this.text == 'ADMINISTRAR MEDIDOR') {
                                crearTabNuevo=false;
                                return false;
                            }
                        });
                        if(indTab!=0)
                        {
                            indTab=indTab/2;
                        }
                        if(crearTabNuevo==false){
                            $("#btnGuardarNM").button("option", "disabled", true);
                            var ajaxpetnm=cargaDinamicoComercial($("#idFlujoNM").val(),"accionVaciarMedidor","#administrarMedidorPadre",{
                                numTab:0
                            });
                            var tcarga = setInterval(function(){
                                if (ajaxpetnm.readyState==4 && ajaxpetnm.status==200){
                                    $("#txtCodMedidorAdm_Ad").val(codigoMedi);
                                    funcion_ajax_carga_datos_medidor(codigoMedi);
                                    $( "#tabs_procesos" ).tabs({
                                        selected: indTab
                                    });
                                    clearInterval(tcarga);
                                }else if (ajaxpetnm.status==404){
                                    clearInterval(tcarga);
                                }
                            },1);
                        }
                        else{
                            $("#tabs_procesos ul li a:contains('REGISTRAR NUEVO MEDIDOR'):first").html("<span>ADMINISTRAR MEDIDOR</span>");
                            cargaDinamicoComercial($("#idFlujoNM").val(), "accionCargaMedidor","#registrarMedidorPadre",{
                                id:codigoMedi
                            });
                        }
                    }else{
                        $("#mensaNM").html(mensaje);
                    }
                }
            }, function(mensaje){
                $("#frmMedidorNuevo").get(0).reset();
                $("#cmbModeloNM").html("");
                habilita_deshabilita_nuevo_admin_medidor(false,true);
                $("#mensaNM").html(mensaje);
            }, function(mensaje){
                $("#mensaNM").html(mensaje);
            }
            );
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensaNM").html("<span class='lbExcpErr'>"+errorThrown+"</span>");
    }, function(){
//        $("#btnGuardarRegOcu_CAS").button("option","disabled",false);            
    }
    );
}