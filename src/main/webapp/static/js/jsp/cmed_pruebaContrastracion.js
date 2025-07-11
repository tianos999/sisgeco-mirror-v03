function inicia_cmed_pruebaContrastracion(fecMovi, fechaActual){
    $("#txtIdResultadoPC").attr('disabled',true);
    $("#btnCalcResPC").click(function(){
        $("#btnCalcResPC").button("option","disabled",true);
        $("#msjCalcResPC").text("");
        
        if($("#txtP1").val()!=="" & $("#txtP2").val()!=="" & $("#txtP3").val()!=="" & $("#txtP4").val()!=="" & $("#txtP5").val()!==""
            & $("#txtT1").val()!=="" & $("#txtT2").val()!=="" & $("#txtT3").val()!=="" & $("#txtT4").val()!=="" & $("#txtT5").val()!==""
            & $("#txtM1").val()!=="" & $("#txtM2").val()!=="" & $("#txtM3").val()!=="" & $("#txtM4").val()!=="" & $("#txtM5").val()!==""
            & $("#txtM6").val()!==""){
            $("#txtP6").val($("#txtT5").val());
            var idNorma = $("#txtIdNormaCaudalContrastacionPC").val();
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_1996){
                $("#txtT6").val($("#txtM5").val());
            }else{
                if($.trim($("#txtT6").val()).length===0){
                    $("#msjCalcResPC").html("<span class='lbFracaso'>INGRESE LECTURA FINAL AL QTRANSICI&Oacute;N</span>");
                    $("#btnCalcResPC").button("option","disabled",false);
                    return;
                }
            }
            
            
            ajaxGeneral("calcularPrueba.htm", {
                txtP4:$("#txtP4").val(),
                txtP5:$("#txtP5").val(),
                txtP6:$("#txtP6").val(),
                txtP7:$("#txtP7").val(),
                txtP8:$("#txtP8").val(),
                txtP9:$("#txtP9").val(),
                txtT4:$("#txtT4").val(),
                txtT5:$("#txtT5").val(),
                txtT6:$("#txtT6").val(),
                txtT7:$("#txtT7").val(),
                txtT8:$("#txtT8").val(),
                txtT9:$("#txtT9").val(),
                txtM4:$("#txtM4").val(),
                txtM5:$("#txtM5").val(),
                txtM6:$("#txtM6").val(),
                txtM7:$("#txtM7").val(),
                txtM8:$("#txtM8").val(),
                txtM9:$("#txtM9").val()
            }, function(){},function(data)
            {
                $("#msjCalcResPC").text("Calculando...");
                try{
                    data = JSON.parse(data);
                }catch(ex){
                    $("#msjCalcResPC").html(msjErrorJSONData);
                    return;
                }
                $("#txtP7").val(data.txtP7);
                $("#txtP8").val(data.txtP8);
                $("#txtT7").val(data.txtT7);
                $("#txtT8").val(data.txtT8);
                $("#txtM7").val(data.txtM7);
                $("#txtM8").val(data.txtM8);
                asignarValorAC("#txtIdResultadoPC","#txtDescResultadoPC",data.cmbResultado);
                //$("#cmbResultado").val(data.cmbResultado);
                $("#txtIdLugarCtratcPC").focus();
            },
            function(){},
                function()
                {
                    $("#btnCalcResPC").button("option","disabled",false);
                    $("#msjCalcResPC").text("");
                    $("#btnCalcResPC").blur();
                }
                );
        }else{
            $("#msjCalcResPC").html("<span class='lbFracaso'>Faltan Datos para el C\u00E1lculo</span>");
            $("#btnCalcResPC").button("option","disabled",false);
        }
        saltoSiguiente("#txtHoraFinPC","#txtIdNormaCaudalContrastacionPC");
    });
    crearDialogMensajeConfirmacion("#dialog-GnrPruebaContr_GPC", null,
        function(){
            guardarPruebaContrastacionPC_Cmed(); 
            $("#dialog-GnrPruebaContr_GPC").dialog('close');
        }, null, "&#191; Est\u00E1 Seguro de Guardar la Prueba de Contrastaci\u00F3n ?",null,null);
    
    
    crearDialogMensajeConfirmacion("#dialog-GnrPruebaContr_EPC", null,function(){
        eliminarPruebaContrastacionPC_Cmed();
        $("#dialog-GnrPruebaContr_EPC").dialog('close');
    }, null, "&#191;Est\u00E1 Seguro de Eliminar la Prueba de Contrastaci\u00F3n?",null,null);
    
    $("#btnGuardarPC").click(function(){
        if($("#txtP1").val()!=="" & $("#txtP2").val()!=="" & $("#txtP3").val()!=="" & $("#txtP4").val()!=="" & $("#txtP5").val()!==""
            & $("#txtT1").val()!=="" & $("#txtT2").val()!=="" & $("#txtT3").val()!=="" & $("#txtT4").val()!=="" & $("#txtT5").val()!==""
            & $("#txtM1").val()!=="" & $("#txtM2").val()!=="" & $("#txtM3").val()!=="" & $("#txtM4").val()!=="" & $("#txtM5").val()!==""
            & $("#txtM6").val()!=="" & $("#txtP6").val()!=="" & $("#txtP7").val()!=="" & $("#txtP8").val() !=="" & $("#txtT6").val()!== "" 
            & $("#txtT7").val()!=="" & $("#txtT8").val()!=="" & $("#txtM7").val()!=="" & $("#txtM8").val()!==""){            
            var prueba = [
            {
                id:"#txtHoraInicioPC",
                descripcion:"HORA_INICIO"
            },

            {
                id:"#txtHoraFinPC",
                descripcion:"HORA_FIN"
            },

            {
                id:"#txtVolInicioPC",
                descripcion:"VOL_INICIO"
            },            

            {
                id:"#txtVolFinPC",
                descripcion:"VOL_FIN"
            },

            {
                id:"#txtIdOperadorPC",
                descripcion:"OPERADOR"
            },

            {
                id:"#txtFechaPC",
                descripcion:"FECHA_PRUEBA"
            }
            ];  
            var mensaje = evaluarCamposVacios(prueba);
            if($.trim(mensaje).length===0){
                $("#dialog-GnrPruebaContr_GPC").dialog('open');
            }
            else{
                $('html,body').animate({
                    scrollTop:'0px'
                }, 200);
                $("#id_msg_PC").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            }
        }
        else{
            $('html,body').animate({
                scrollTop:'0px'
            }, 200);
            $("#id_msg_PC").html("<p class='lbFracaso'>CAMPOS FALTANTES PARA EL CALCULO DE LA PRUEBA</p>");
        }
    });
    
    $("#btnEliminarPC").click(function(){
        $("#dialog-GnrPruebaContr_EPC").dialog('open');
    });
    $("#btnIrHistoricoCLienteMedidorPC").click(function(){
        irActualizarHistoricoClienteMedidor();
    });
    $("#btnCancelarPC").click(function(){
        regresar_AdminMed();
    });
    $("#txtFechaPC").keypress(function(event){
        if(event.which===13){
            $("#txtHoraInicioPC").focus();
            return false;
        }
    });
    $("#txtHoraInicioPC").keypress(function(event){
        if(event.which===13 || event.keyCode===9){
            if(validaHora(this,this.value,"#txtFormatoHI")){
                $("#txtHoraFinPC").attr('disabled', false);
                $("#txtHoraFinPC").focus();
            }else{
                $("#txtHoraInicioPC").focus();
                $("#txtHoraFinPC").attr('disabled', true);
            }
            return false;
        }
    });
    $("#txtHoraInicioPC").blur(function(event){
        if(validaHora(this,this.value,"#txtFormatoHI")){
            $("#txtHoraFinPC").attr('disabled', false);
            $("#txtHoraFinPC").focus();
        }else{
            $("#txtHoraInicioPC").focus();
            $("#txtHoraFinPC").attr('disabled', true);
        }
    });
    $("#txtHoraFinPC").blur(function(event){
        if(validaHora(this,this.value,"#txtFormatoHF")){
            validarHoras();
        }else{
            $("#txtHoraFinPC").focus();
        }
    });
    $("#txtHoraFinPC").keypress(function(event){
        if(event.which===13 || event.keyCode===9){
            if(validaHora(this,this.value,"#txtFormatoHF")){                
                validarHoras();
            }else{
                $("#txtHoraFinPC").focus();
            }            
            return false;
        }
    });
    
    $("#txtVolInicioPC").keypress(function(event){
        if(event.which===13){
            $("#txtVolFinPC").focus();
            return false;
        }
    });
    $("#txtVolFinPC").keypress(function(event){
        if(event.which===13){
            $("#txtFechaPC").focus();
            return false;
        }
    });
    //$("#txtOperadorPC").keypress(function(event){if(event.which==13){$("#txtP1").focus();return false;}});
    $("#txtP1").keypress(function(event){
        if(event.which===13){
            $("#txtT1").focus();
            return false;
        }
    });
    $("#txtT1").keypress(function(event){
        if(event.which===13){
            $("#txtM1").focus();
            return false;
        }
    });
    $("#txtM1").keypress(function(event){
        if(event.which===13){
            $("#txtP2").focus();
            return false;
        }
    });
    $("#txtP2").keypress(function(event){
        if(event.which===13){
            $("#txtT2").focus();
            return false;
        }
    });
    $("#txtT2").keypress(function(event){
        if(event.which===13){
            $("#txtM2").focus();
            return false;
        }
    });
    $("#txtM2").keypress(function(event){
        if(event.which===13){
            $("#txtP3").focus();
            return false;
        }
    });
    $("#txtP3").keypress(function(event){
        if(event.which===13){
            $("#txtT3").focus();
            return false;
        }
    });
    $("#txtT3").keypress(function(event){
        if(event.which===13){
            $("#txtM3").focus();
            return false;
        }
    });
    $("#txtM3").keypress(function(event){
        if(event.which===13){
            $("#txtP4").focus();
            return false;
        }
    });
    $("#txtP4").keypress(function(event){
        if(event.which===13){
            $("#txtT4").focus();
            return false;
        }
    });
    $("#txtT4").keypress(function(event){
        if(event.which===13){
            $("#txtM4").focus();
            return false;
        }
    });
    $("#txtM4").keypress(function(event){
        if(event.which===13){
            $("#txtP5").focus();
            return false;
        }
    });
    $("#txtP5").keypress(function(event){
        if(event.which===13){
            $("#txtT5").focus();
            return false;
        }
    });
    $("#txtT5").keypress(function(event){
        if(event.which===13){
            $("#txtM5").focus();
            return false;
        }
    });
    $("#txtM5").keypress(function(event){
        if(event.which===13){
            $("#txtM6").focus();
            return false;
        }
    });
    $("#txtM6").keypress(function(event){
        if(event.which===13){
            $("#btnCalcResPC").focus();
            return false;
        }
    });
    //####################### READY ####################
    $("#btnGuardarPC").button();
    $("#btnEliminarPC").button();
    $("#btnCalcResPC").button();
    $("#btnCancelarPC").button();
    $("#btnImprimirPC").button();
    $("#btnIrHistoricoCLienteMedidorPC").button();
    estilizaBoton("#btnGuardarPC", BTN.GUARDAR);
    estilizaBoton("#btnEliminarPC", BTN.ELIMINAR);
    estilizaBoton("#btnCalcResPC", BTN.GENERAR);
    estilizaBoton("#btnCancelarPC", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnImprimirPC", BTN.IMPRIMIR);
    estilizaBoton("#btnIrHistoricoCLienteMedidorPC",BTN.SIGUIENTE);
    saltoSiguiente("#chkSegundaPrueba", "#txtFechaPC");
    saltoSiguiente("#txtVolInicioPC", "#txtVolFinPC");
    saltoSiguiente("#txtHoraFinPC", "#txtIdNormaCaudalContrastacionPC");
    
    //===================================================
    saltoSiguiente("#txtP1", "#txtT1");
    saltoSiguiente("#txtT1", "#txtM1");
    saltoSiguiente("#txtM1", "#txtP2");
    saltoSiguiente("#txtP2", "#txtT2");
    saltoSiguiente("#txtT2", "#txtM2");
    saltoSiguiente("#txtM2", "#txtP3");
    saltoSiguiente("#txtP3", "#txtT3");
    saltoSiguiente("#txtT3", "#txtM3");
    saltoSiguiente("#txtM3", "#txtP4");
    saltoSiguiente("#txtP4", "#txtT4");
    saltoSiguiente("#txtT4", "#txtM4");
    saltoSiguiente("#txtM4", "#txtP5");
    saltoSiguiente("#txtP5", "#txtT5");
    saltoSiguiente("#txtT5", "#txtM5");
    saltoSiguiente("#txtM5", "#txtM6");
    //saltoSiguiente("#txtM6", "#btnCalcResPC");
    //===================================================
    $("#txtHoraInicioPC").mask("Hn:Nn xy");
    $("#txtHoraFinPC").mask("Hn:Nn xy");
    $("#f1").validate({
        rules:{
            txtFechaPC:{
                dateITA: true
            }
        },
        messages:{
            txtFechaPC: "Fecha Invalida"
        }
    });
    $( "#txtFechaPC" ).datepicker({
        showWeek: false,
        firstDay: 1,
        minDate:fecMovi,
        dateFormat: 'dd/mm/yy',
        maxDate: fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaPC").valid();
            $("#txtHoraInicioPC").focus();
        }
    });
    
    if($("#id_tipoMovi_PC").val()==="002"){
        $("#chkSegundaPrueba").attr("checked",true);
    }else{
        $("#chkSegundaPrueba").attr("checked",false);
    }
}
function irActualizarHistoricoClienteMedidor(){
    if(window.inicia_cmed_historicoMedidorCliente){
        var crearPestaniaNueva=true;
        var indTab=-1;
        $('#tabs_procesos ul li a').each(function(i) {
            indTab=indTab+1;
            if (this.text === 'ADMIN. HIST. CLIENTE-MEDIDOR') {
                crearPestaniaNueva=false;
                return false;
            }
        });
        if(indTab!==0)
        {
            indTab=indTab/2;
        }
        if(crearPestaniaNueva===false){
            var numInscripcion;
            if(isNaN($("#numInscripPC").val())){
                numInscripcion = "";
            }else{
                numInscripcion = $("#numInscripPC").val();
            }
            var ajaxpetnm=cargaDinamicoComercial($("#id_flujo_PC").val(),"goHistMedidores","#div_AdminHistMed",{
                numInscri:numInscripcion
            });
            var tcarga = setInterval(function(){
                if (ajaxpetnm.readyState===4 && ajaxpetnm.status===200){
                    $( "#tabs_procesos" ).tabs({
                        selected: indTab
                    });
                    clearInterval(tcarga);
                }else if (ajaxpetnm.status===404){
                    clearInterval(tcarga);
                }
            },1);
        }else{
            crearTabNuevo('accionHistoricoMedidorCliente',"ADMIN. HIST. CLIENTE-MEDIDOR");
        }
    }
}
function eliminarPruebaContrastacionPC_Cmed(){
        
    var dataPost ={
        numPruebaC:$("#numPruebaC").val()
    };
    ajaxGeneral("eliminarPrueba.htm", dataPost,
        function(){
            $("#btnEliminarPC").button("option","disabled",true);
        },
        function(data){
            ejecutarSuccessDefault(data,
                function(mensaje,data){
                    $("#id_msg_PC").html(mensaje);
                    setTimeout(function(){
                        regresar_AdminMed();
                    },T_NORMAL);
                }, function(mensaje){
                    $("#id_msg_PC").html(mensaje);
                }, function(mensaje){
                    $("#id_msg_PC").html(mensaje);
                });
        }, 
        function(){            
            $("#btnGuardarPC").button("option","disabled",true);
            $("#btnEliminarPC").button("option","disabled",true);
            $("#btnImprimirPC").button("option","disabled",true);
            $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",true);
        },
        function(){
            $("#btnGuardarPC").button("option","disabled",true);
            $("#btnEliminarPC").button("option","disabled",true);
            $("#btnImprimirPC").button("option","disabled",true);
            $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",true);
        });
}
function paraDescartarPC_Cmed(){
    var paraDescartar = false;
    if($("#txtIdResultadoPC").val()!== TIPORESULTADOPRUEBACONTRASTACION.APROBADO && ($("#txtIdMaprePC").val()=== TIPOMAPRE.PARACAMBIOKIT ||$("#txtIdMaprePC").val()=== TIPOMAPRE.DESCARTADOPORDESGASTE)){
        paraDescartar = true;
    }
    return paraDescartar;
}
function guardarPruebaContrastacionPC_Cmed(){
    var numSuministroPC_Cmed ="";
    if(!isNaN($("#numInscripPC").val())){
        numSuministroPC_Cmed = $("#numInscripPC").val();
    }
    var dataPost =  {
        idMed:$("#idMePC").val(),
        numInscripPC:numSuministroPC_Cmed,
        numPrueba:$("#numPrueba").val(),
        numMovMed:$("#numMovPC").val(),
        txtFecha:$("#txtFechaPC").val(),
        txtHoraInicio:$("#txtHoraInicioPC").val(),
        txtHoraFin:$("#txtHoraFinPC").val(),
        txtVolInicio:$("#txtVolInicioPC").val(),
        txtVolFin:$("#txtVolFinPC").val(),
        txtOperador:$.trim($("#txtIdOperadorPC").val()),
        chkSegundaPrueba:$("#chkSegundaPrueba").is(":checked")? true: false,
        txtP1:$("#txtP1").val(),
        txtP2:$("#txtP2").val(),
        txtP3:$("#txtP3").val(),
        txtP4:$("#txtP4").val(),
        txtP5:$("#txtP5").val(),
        txtP6:$("#txtP6").val(),
        txtP7:$("#txtP7").val(),
        txtP8:$("#txtP8").val(),
        txtP9:$("#txtP9").val(),
        txtT1:$("#txtT1").val(),
        txtT2:$("#txtT2").val(),
        txtT3:$("#txtT3").val(),
        txtT4:$("#txtT4").val(),
        txtT5:$("#txtT5").val(),
        txtT6:$("#txtT6").val(),
        txtT7:$("#txtT7").val(),
        txtT8:$("#txtT8").val(),
        txtT9:$("#txtT9").val(),
        txtM1:$("#txtM1").val(),
        txtM2:$("#txtM2").val(),
        txtM3:$("#txtM3").val(),
        txtM4:$("#txtM4").val(),
        txtM5:$("#txtM5").val(),
        txtM6:$("#txtM6").val(),
        txtM7:$("#txtM7").val(),
        txtM8:$("#txtM8").val(),
        txtM9:$("#txtM9").val(),
        cmbResultado:$("#txtIdResultadoPC").val(),
        cmbLugarCtratc:$("#txtIdLugarCtratcPC").val(),
        cmbMapre:$("#txtIdMaprePC").val(),
        cmbMacro:$("#txtIdMacroPC").val(),
        chkManipulado:$("#chkManipulado").is(":checked")? true: false,
        txtObs:$("#txtObs").val(),
        descartarMedidor : paraDescartarPC_Cmed()
    };
    ajaxGeneral("guardarPrueba.htm",dataPost,
        function(){
            $("#btnGuardarPC").button("option","disabled",true);
        }, 
        function(data){
            ejecutarSuccessDefault(data, 
                function(mensaje, data){
                    $("#id_msg_PC").html(mensaje);
                    $("#btnEliminarPC").button("option","disabled",false);
                    $("#msjReporteActaContrastacion").text("");
                    $("#btnImprimirPC").button("option","disabled",false);
                    $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",false);
                    $("#numPrueba").val(data);
                    $("#numPruebaC").val(data);
                }, 
                function(mensaje){
                    $("#id_msg_PC").html(mensaje);
                    $("#btnGuardarPC").button("option","disabled",false);
                    $("#btnEliminarPC").button("option","disabled",true);
                    $("#btnImprimirPC").button("option","disabled",true);
                    $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",true);
                }, 
                function(mensaje){
                    $("#id_msg_PC").html(mensaje);
                    $("#btnGuardarPC").button("option","disabled",false);
                    $("#btnEliminarPC").button("option","disabled",true);
                    $("#btnImprimirPC").button("option","disabled",true);
                    $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",true);
                });
        }, 
        function(){
                    
        }, function(){
                    
        });
}
function cargar_data_Prueba_Constrastacion(v){
    if(v!== undefined && v !== null && v!=='')
    {
        var objTO=eval(v);
        $("#numMovPC").val(objTO.numMovPC);
        $("#txtFechaPC").datepicker("option","minDate", objTO.fec_movimiento );
        ejecutarAccionChangeComponente("#txtFechaPC", function(){
            $("#txtHoraInicioPC").focus();
        });
        $("#txtFechaPC").val(objTO.fecha);
        $("#txtHoraInicioPC").val(objTO.hora_inic);
        $("#txtHoraFinPC").val(objTO.hora_fin);
        $("#txtVolInicioPC").val(objTO.vol_inic);
        $("#txtVolFinPC").val(objTO.vol_fin);
        // $("#txtOperadorPC").val($.trim(objTO.operador.toString()));
        $("#chkSegundaPrueba").attr('checked',objTO.chk_segunda_prueba);
        asignarValorAC("#txtIdTipoContPC", "#txtDescTipoContPC",1);
        asignarValorAC("#txtIdOperadorPC", "#txtDescOperadorPC",$.trim(objTO.operador.toString()));
        if(objTO.txtP1===QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA){ // objTO.txtP1 ES NUMÉRICO.
            asignarValorAC("#txtIdNormaCaudalContrastacionPC","#txtDescNormaCaudalContrastacionPC",NORMACAUDALCONTRASTACION.NORMA_005_3_2011);
            $("#txtT6").removeClass("txtpcobd");
            $("#txtT6").addClass("txtpcob");
            $("#txtT6").attr('disabled',false);
            saltoSiguiente("#txtT5", "#txtT6");
            saltoSiguiente("#txtT6", "#txtM5");
        }
        if(objTO.txtP1===QPERMANENTE.NORMA_005_3_1996_MEDIA_PULGADA ||objTO.txtP1===QPERMANENTE.NORMA_005_3_1996_TRES_CUARTOS_PULGADA || objTO.txtP1===QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA){
            asignarValorAC("#txtIdNormaCaudalContrastacionPC","#txtDescNormaCaudalContrastacionPC",NORMACAUDALCONTRASTACION.NORMA_005_3_1996);
            $("#txtT6").removeClass("txtpcob");
            $("#txtT6").addClass("txtpcobd");
            saltoSiguiente("#txtT5", "#txtM5");
            $("#txtT6").attr('disabled',true);
        }
        $("#txtP1").val(objTO.txtP1);
        $("#txtP2").val(objTO.txtP2);
        $("#txtP3").val(objTO.txtP3);
        $("#txtP4").val(objTO.txtP4);
        $("#txtP5").val(objTO.txtP5);
        $("#txtP6").val(objTO.txtP6);
        $("#txtP7").val(objTO.txtP7);
        $("#txtP8").val(objTO.txtP8);
        $("#txtP9").val(objTO.txtP9);
        $("#txtT1").val(objTO.txtT1);
        $("#txtT2").val(objTO.txtT2);
        $("#txtT3").val(objTO.txtT3);
        $("#txtT4").val(objTO.txtT4);
        $("#txtT5").val(objTO.txtT5);
        $("#txtT6").val(objTO.txtT6);
        $("#txtT7").val(objTO.txtT7);
        $("#txtT8").val(objTO.txtT8);
        $("#txtT9").val(objTO.txtT9);
        $("#txtM1").val(objTO.txtM1);
        $("#txtM2").val(objTO.txtM2);
        $("#txtM3").val(objTO.txtM3);
        $("#txtM4").val(objTO.txtM4);
        $("#txtM5").val(objTO.txtM5);
        $("#txtM6").val(objTO.txtM6);
        $("#txtM7").val(objTO.txtM7);
        $("#txtM8").val(objTO.txtM8);
        $("#txtM9").val(objTO.txtM9);
        // $("#cmbResultado").val($.trim(objTO.cmbResultado));
        asignarValorAC("#txtIdResultadoPC","#txtDescResultadoPC",$.trim(objTO.cmbResultado));
        //$("#cmbLugarCtratc").val(objTO.cmbLugarCtratc);
        asignarValorAC("#txtIdLugarCtratcPC","#txtDescLugarCtratcPC",objTO.cmbLugarCtratc);
        //$("#cmbMapre").val(objTO.cmbMapre);
        asignarValorAC("#txtIdMaprePC","#txtDescMaprePC",objTO.cmbMapre);
        //$("#cmbMacro").val(objTO.cmbMacro);
        asignarValorAC("#txtIdMacroPC","#txtDescMacroPC",objTO.cmbMacro);        
        $("#chkManipulado").attr('checked',objTO.flag_manipulado);
        $("#txtObs").val(objTO.txtObs);
    }
    else{
        if($("#numPrueba").val()==='null'){
            $("#numPrueba").val('Por Generar') ;
        }
        $("#txtHoraFinPC").attr('disabled', true);
        $("#btnEliminarPC").button("option","disabled",true);
        $("#btnImprimirPC").button("option","disabled",true);
        $("#btnIrHistoricoCLienteMedidorPC").button("option","disabled",true);
    }
    $("#txtP1").attr('disabled', true);
    $("#txtT1").attr('disabled', true);
    $("#txtM1").attr('disabled', true);
}
function validarHoras(){
    var horaIni = $.trim($("#txtHoraInicioPC").val()).toUpperCase().split(":");
    var horaFin = $.trim($("#txtHoraFinPC").val()).toUpperCase().split(":");
    var hhIni = parseInt(horaIni[0],10);
    var mmIni = parseInt(horaIni[1],10);
    var hhFin = parseInt(horaFin[0],10);
    var mmFin = parseInt(horaFin[1],10);        
    var amPmIni = $.trim($("#txtHoraInicioPC").val()).toUpperCase().split(" ")[1];
    var amPmFin = $.trim($("#txtHoraFinPC").val()).toUpperCase().split(" ")[1];        
    if((hhFin>=hhIni) &&((amPmFin===amPmIni) || (amPmFin==="PM"))){
        if(hhFin===hhIni){
            if(mmFin<=mmIni){                    
                $("#id_msg_PC").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
            }else{
                $("#txtVolInicioPC").focus();
                $("#id_msg_PC").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            }
        }else{
            $("#txtP1").focus();
            $("#id_msg_PC").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
        }
    }else{
        if((amPmFin==="PM" && amPmIni==="AM")){
            $("#id_msg_PC").html("<span class='lbinfo'>Los Campos con Asterisco(*) son Obligatorios</span>");
            $("#txtVolInicioPC").focus();
        }else{
            $("#id_msg_PC").html("<span class='lbFracaso'>HORA DE INICIO NO PUEDE SER MAYOR A HORA DE FIN</span>");
        }            
    }        
}
function generarActaContrastacionReporte(){
    $("#msjReporteActaContrastacion").text("");        
    $.download('ReporteContrast.htm','filename=reporte&format=pdf&numPruebaC=' + $("#numPruebaC").val(),"btnImprimirPC","id_msg_PC");
}
function regresar_AdminMed(){
    cargaDinamicoComercial($("#id_flujo_PC").val(),"accionAtras","#administrarMedidorPadre",{
        id:$("#idMePC").val(),
        numTab:2
    });
}
function consultaErrorMedidorPruebaContrastacion_PC(){
    ajaxGeneral("consultaERROR.htm", {
        id:$("#idMePC").val()
    }, function(){},
        function(data){
            try{
                data=JSON.parse(data);
            }catch(ex){
                $("#id_msg_PC").html(msjErrorJSONData) ;
                return;
            }
            $("#txtP9").val(data[0].txtP9);
            $("#txtT9").val(data[0].txtT9);
            $("#txtM9").val(data[0].txtM9);
        }, function(){}, function(){});
} 
function cargaListasVistaPruebaContrastacion(listaTipoConstr, listaLugarContrastacion, listaOperador,listaResultado,listaMapre,listaMacro,listaNormaCaudalContrastacion){    
    cargaDataAutoComp(listaTipoConstr, "#txtIdTipoContPC", "#txtDescTipoContPC", "#txtIdOperadorPC",null,null, "205");
    cargaDataAutoComp(listaOperador, "#txtIdOperadorPC", "#txtDescOperadorPC", "#txtVolInicioPC", null,null, "600");
    cargaDataAutoComp(listaResultado, "#txtIdResultadoPC", "#txtDescResultadoPC", "#txtIdMaprePC", null,null, "302");
    cargaDataAutoComp(listaMapre, "#txtIdMaprePC", "#txtDescMaprePC", "#txtIdMacroPC",null, null, "303");
    cargaDataAutoComp(listaLugarContrastacion, "#txtIdLugarCtratcPC", "#txtDescLugarCtratcPC", "#txtIdMaprePC", null,null, "204");
    cargaDataAutoComp(listaMacro, "#txtIdMacroPC", "#txtDescMacroPC", "#btnGuardarPC", null,null, "304");
    cargaDataAutoComp(listaNormaCaudalContrastacion, "#txtIdNormaCaudalContrastacionPC", "#txtDescNormaCaudalContrastacionPC", "#txtP2", function(idNorma){
        escogeNormaCaudalesCOntrastacion(idNorma);
    },null, "703");
}
function escogeNormaCaudalesCOntrastacion(idNorma){
    var idDiametroMedidor = $("#idDiametroMedMov_PC").val();
    var caudalPermanente;
    var caudalTransicion;
    var caudalMinimo;
    var isNORMA_005_3_2011 = false;
    switch(idDiametroMedidor){
        case TIPODIAMETRO.DIAMETRO_MEDIA_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_MEDIA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_TRES_CUARTOS_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){  // PARA 3/4" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_TRES_CUARTOS_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_PULGADA:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){ // PARA 1" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
        case TIPODIAMETRO.DIAMETRO_UNA_Y_MEDIA_PULGADA:
        case TIPODIAMETRO.DIAMETRO_DOS_PULGADAS:
            if(idNorma===NORMACAUDALCONTRASTACION.NORMA_005_3_2011){ // PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 2011. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                isNORMA_005_3_2011 = true;
                caudalPermanente = QPERMANENTE.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_2011_MEDIA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_2011_MEDIA_PULGADA;
            }else{// PARA 1y1/2" y 2" NO PASARON CAUDALES EN NORMA 1996. CAMBIAR CUANDO YA SE TENGAN LOS CAUDALES.
                caudalPermanente = QPERMANENTE.NORMA_005_3_1996_UNA_PULGADA;
                caudalTransicion = QTRANSICION.NORMA_005_3_1996_UNA_PULGADA;
                caudalMinimo = QMINIMO.NORMA_005_3_1996_UNA_PULGADA;
            }
            break;
    }
    if(isNORMA_005_3_2011){
        $("#txtT6").removeClass("txtpcobd");
        $("#txtT6").addClass("txtpcob");
        $("#txtT6").attr('disabled',false);
        saltoSiguiente("#txtT5", "#txtT6");
        saltoSiguiente("#txtT6", "#txtM5");
        $("#txtP1").attr('disabled', false);
        $("#txtT1").attr('disabled', false);
        $("#txtM1").attr('disabled', false);
    }else{
        $("#txtT6").removeClass("txtpcob");
        $("#txtT6").addClass("txtpcobd");
        saltoSiguiente("#txtT5", "#txtM5");
        $("#txtT6").attr('disabled',true);
        $("#txtP1").attr('disabled', true);
        $("#txtT1").attr('disabled', true);
        $("#txtM1").attr('disabled', true);
    }
    $("#txtP1").val(caudalPermanente);
    $("#txtT1").val(caudalTransicion);
    $("#txtM1").val(caudalMinimo);
}