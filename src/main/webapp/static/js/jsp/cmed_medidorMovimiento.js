function inicia_cmed_medidorMovimiento(MiMovimiento,medidorInoperativoMotivo,listaPruebas,listaMantenimientos,listaTipMovi,listaMotivoDescarte,listaMotivo,idMedMov, fechaActual){
    $( "#txtFecha" ).datepicker({
        showWeek: true,
        firstDay: 1
    });
    $("#btnGuardarMeMov").button();
    $("#btnNuevoMante").button();
    $("#btnDecOpMeMov").button();
    $("#btnNuevaPruebaC").button();
    $("#btnEliminarMeMov").button();
    $("#btnRegresarMeMov").button();
    $("#btnMantMeMov").button();
    //<security:authorize access="hasRole('PERFIL_CM_DECINO')">
    $("#btnDecInopMeMov").button();
    estilizaBoton("#btnDecInopMeMov", BTN.ACEPTAR);
    //</security:authorize>
    estilizaBoton("#btnEliminarMeMov", BTN.ELIMINAR);
    estilizaBoton("#btnRegresarMeMov", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnGuardarMeMov", BTN.GUARDAR);
    estilizaBoton("#btnNuevoMante", BTN.NUEVO);
    estilizaBoton("#btnNuevaPruebaC", BTN.NUEVO);
    estilizaBoton("#btnDecOpMeMov", BTN.ACEPTAR);
    saltoSiguiente("#txtFechaMeMov","#txtIdMotivoMeMov");
    saltoSiguiente("#txtProyectoMeMov","#txtDocRefMeMov");
    saltoSiguiente("#txtDocRefMeMov","#btnGuardarMeMov");
    saltoSiguiente("#txtFechaMeMovRet","#obsMeMovRet");
    saltoSiguiente("#obsMeMovRet","#btnDecInopMeMov");
    
    $("#frmMeMov").validate({
        rules:{
            txtFechaMeMov:{
                dateITA: true
            },
            txtFechaMeMovRet:{
                dateITA: true
            }
        },
        messages:{
            txtFechaMeMov: "Fecha Inv&aacute;lida",
            txtFechaMeMovRet: "Fecha Inv&aacute;lida"
        }
    });
    
    cargaDataAutoComp(listaTipMovi, "#txtIdTipoMeMov", "#txtDescTipoMeMov", "#txtFechaMeMov", function(idTipoMov){
        if($("#id_tipoMovAntMM_Cmed").val()!== idTipoMov ){
            if($("#id_tipoMovAntMM_Cmed").val() !==""){
                $("#id_CambioMovSeleccionadoMM_Cmed").val("true");
            }else{
                $("#id_CambioMovSeleccionadoMM_Cmed").val("false");
            }            
        }else{
            $("#id_CambioMovSeleccionadoMM_Cmed").val("false");
        }
        
    },null, "201");
    cargaDataAutoComp(listaMotivoDescarte, "#txtIdMotivoMeMovRe", "#txtDescMotivoMeMovRe", "#txtFechaMeMovRet",null, null, "307");
    cargaDataAutoComp(listaMotivo, "#txtIdMotivoMeMov", "#txtDescMotivoMeMov", "#txtProyectoMeMov",null, null, "202");
    
    $("#btnRegresarMeMov").click(function(){
        cargaDinamicoComercial($("#idFlujoMM_Cmed").val(),"accionAtras","#administrarMedidorPadre",{
            id:$("#lblCodMediMeMov").val(),
            numTab:1
        });
    })
    $("#btnGuardarMeMov").click(function(){
        var compMeMov = [
        {
            id:"#txtIdTipoMeMov",
            descripcion:"TIPO_MOVIMIENTO"
        },

        {
            id:"#txtFechaMeMov",
            descripcion:"FECHA_MOVIMIENTO"
        },

        {
            id:"#txtIdMotivoMeMov",
            descripcion:"MOTIVO_MOVIMIENTO"
        }];
        var mensaje = evaluarCamposVacios(compMeMov);
        if($.trim(mensaje).length!=0){
            $("#mensa_MeMov").html("<span class='lbFracaso'>CAMPOS FALTANTES : "+mensaje+"</span>");            
        }else{
            if( $("#txtFechaMeMov").valid()){
                if( validarTipoMov_Reclamo()){
                    if(validarTipoMovimiento()){
                        $("#mensa_MeMov").html("");
                        $("#dialog-guardarMovimientoMM_Cmed").dialog("open");
                    }else{
                        $("#mensa_MeMov").html("<label class='lbFracaso'>El Motivo por Ingreso puede ser solo por RECLAMO,NUEVO MEDIDORES Y MANTENIMIENTOS</label>");
                    }   
                }
                else{
                    $("#mensa_MeMov").html("<label class='lbFracaso'>El MEDIDOR no tiene cliente asignado, para ser ingresado como Reclamo.</label>");
                }
            }
            else
            {
                $("#mensa_MeMov").html("<label class='lbFracaso'>Fecha movimiento inv&aacute;lida</label>")
            };
        }
    });
        
        
    $('#btnDecInopMeMov').click(function(){            
        var prueba = [
        {
            id:"#txtIdMotivoMeMovRe",
            descripcion:"MOTIVO_DECLARAR_INOPERATIVO"
        },

        {
            id:"#txtFechaMeMovRet",
            descripcion:"FECHA_DECLARAR_INOPERATIVO"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){      
            $("#mensa_MeMov").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");                
        }else{
            $("#mensa_MeMov").html("");
            $("#dialog-declararInoperativoMM_Cmed").dialog("open");
        }
    });
    $('#btnDecOpMeMov').click(function(){            
        $("#dialog-declararOperativoMM_Cmed").dialog("open");
    });

    $("#btnEliminarMeMov").click(function(){
        $('#dialog-elimMov').dialog('open');
    });
    $("#txtFechaMeMov").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        maxDate:fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaMeMov").valid();
            $("#txtIdMotivoMeMov").focus();
        }
    });
    
    $("#txtFechaMeMovRet").datepicker({
        showWeek: false,
        firstDay: 1,
        dateFormat: 'dd/mm/yy',
        minDate:$("#txtFechaMeMov").val(),
        maxDate:fechaActual,
        onSelect: function(dateText, inst){
            $("#txtFechaMeMovRet").valid();
            $("#obsMeMovRet").focus();
        }
    });
    ejecutarAccionChangeComponente("#txtFechaMeMovRet", function(){
        $("#obsMeMovRet").focus()
    });
    ejecutarAccionChangeComponente("#txtFechaMeMov", function(){
        $("#txtIdMotivoMeMov").focus()
    });
    $("#txtFechaMeMov").mask("99/99/9999");
    $("#txtFechaMeMovRet").mask("99/99/9999");
    $("#txtFechaMeMov").keypress(function(event){
        if(event.which==13){
            $("#txtIdMotivoMeMov").focus();
            return false;
        }
    });
     
    $("#btnNuevaPruebaC").click(function(){
        var compMeMov = [
        {
            id:"#txtIdTipoMeMov",
            descripcion:"TIPO_MOVIMIENTO"
        }];
        var mensaje = evaluarCamposVacios(compMeMov);
        if($.trim(mensaje).length!==0){
            $("#mensa_MeMov").html("<span class='lbFracaso'>CAMPOS FALTANTE : "+mensaje+". DEBE ACTUALIZAR LOS CAMBIOS DEL MOVIMIENTO</span>");
            return;
        }
        if($("#id_CambioMovSeleccionadoMM_Cmed").val()==='true'){
            $("#mensa_MeMov").html("<label class='lbFracaso'>SE HA CAMBIADO EL TIPO DE MOVIMIENTO. DEBE ACTUALIZAR LOS CAMBIOS DEL MOVIMIENTO</label>");
            return;   
        }
        cargaDinamicoComercial($("#idFlujoMM_Cmed").val(),"accionNuevaCargaPruebaC","#administrarMedidorPadre",{
            id:$("#lblCodMediMeMov").val(), 
            clMe:$("#nombreClienteMeMov").val(),
            diMe:$("#direccionClienteMeMov").val(),
            numInscri:$("#num_inscClienteMeMov").val(),
            numPrueba:null, 
            numMoviMeMov:$("#numMoviMeMov").val(),
            tipMoviMeMov:$("#txtIdTipoMeMov").val(),
            fecMovi:$("#txtFechaMeMov").val(),
            idDiametroMedidor : $("#idDiametroMedMov").val()
        });
    });
    
    $("#btnNuevoMante").click(function(){
        cargaDinamicoComercial($("#idFlujoMM_Cmed").val(),"accionNuevoMantenimiento","#administrarMedidorPadre",{
            id:$("#lblCodMediMeMov").val(), 
            clMe:$("#nombreClienteMeMov").val(),
            diMe:$("#direccionClienteMeMov").val(),
            numInscri:$("#num_inscClienteMeMov").val(), 
            numMoviMeMov:$("#numMoviMeMov").val(),
            estMed:$("#estMedidor").val(),
            numMante:"null"
        });
    });
    
    if($("#idMedMov").val()!="null" && $("#idMedMov").val()!="-1"){
        var memov=JSON.parse(MiMovimiento);
        $("#id_tipoMovAntMM_Cmed").val(memov.idTipoMovimientoT);
        asignarValorAC("#txtIdTipoMeMov", "#txtDescTipoMeMov", memov.idTipoMovimientoT);
        asignarValorAC("#txtIdMotivoMeMov", "#txtDescMotivoMeMov",memov.idMotivoT);
        $("#txtFechaMeMov").val(memov.fecha);
        $("#txtProyectoMeMov").val(memov.proyecto);
        $("#txtDocRefMeMov").val(memov.docReferencia);
        //<c:if test="${medidorInoperativo !=null}"> 
        if(medidorInoperativoMotivo !== undefined && medidorInoperativoMotivo !== null && medidorInoperativoMotivo!=""){
            asignarValorAC("#txtIdMotivoMeMovRe", "#txtDescMotivoMeMovRe", ($.trim(medidorInoperativoMotivo)));
        }            
    //    </c:if>
    }
    var idf=$("#idFlujoMM_Cmed").val();
    var datar=eval(listaPruebas);
    if(datar!=null){
        var tamanio_datar=datar.length;
        
        for(var i in datar){
            var ddd="<input type='button' class='btnTr' onclick='cargar_Prueba_Constr(\u0022"+datar[i].numPrueba+"\u0022)'  value='"+datar[i].numPrueba+"'>";
            datar[i].numPrueba=ddd;
            if(datar[i].flagManipulado==true)
                datar[i].flagManipulado="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
            else
                datar[i].flagManipulado="<input type='checkbox' onClick='this.checked= !this.checked'>";
                
            if(datar[i].flagSegundaPrueba==true)
                datar[i].flagSegundaPrueba="<input type='checkbox' checked onClick='this.checked= !this.checked'>";
            else
                datar[i].flagSegundaPrueba="<input type='checkbox' onClick='this.checked= !this.checked'>";
        }
        jQuery("#listPrbContrt").jqGrid({
            data: datar,
            datatype: "local",
            height: 'auto',
            width:680,
            rowNum: 5,
            rowList: [5],
            colNames:['Numero','2da Prueba','Resultado', 'Fecha','Tipo Prueba','Manipulado','Operador'],
            colModel:[
            {
                name:'numPrueba',
                index:'numPrueba', 
                width:60,
                sorttype:"int",
                align:'center'
            },

            {
                name:'flagSegundaPrueba',
                index:'flagSegundaPrueba',
                width:90,
                align:'center'
            },

            {
                name:'idResultadoT',
                index:'idResultadoT', 
                width:90,
                align:'center'
            },

            {
                name:'fecha',
                index:'fecha', 
                width:100,
                align:'center'
            },

            {
                name:'idTipoPruebaT',
                index:'idTipoPruebaT', 
                width:100,
                align:'center'
            },

            {
                name:'flagManipulado',
                index:'flagManipulado', 
                width:100,
                align:'center'
            },

            {
                name:'idOperador',
                index:'idOperador', 
                width:70,
                align:'center'
            }
            ],
            pager: "#plistPrbContrt",
            viewrecords: true,
            sortname: 'numPrueba',

            groupingView : {
                groupField : ['fecha']
            },
            caption: "Lista de Pruebas de Contrastaci\u00F3n - Medidor"
        });
        $.addBtnImprimir("#listPrbContrt");
    }
    var jdatar=eval(listaMantenimientos);
    if(jdatar!=null){
        //var jtamanio_datar=jdatar.length;        
        for(var j in jdatar){
            var jac="<input type='button' class='btnTr' onclick='cargar_Mante(\u0022"+jdatar[j].idMantenimiento+"\u0022)'  value='"+jdatar[j].idMantenimiento+"'>";
            jdatar[j].idMantenimiento=jac;
        }
        jQuery("#listMantenimiento").jqGrid({
            data: jdatar,
            datatype: "local",
            height: 'auto',
            rowNum: 5,
            width:680,
            rowList: [5,10,15,20,30],
            colNames:['Num Mantenimiento','num Mov', 'Medidor','Fecha','Motivo','Observacion'],
            colModel:[
            {
                name:'idMantenimiento',
                index:'idMantenimiento', 
                sorttype:"int",
                width:60
            },

            {
                name:'numMovimiento',
                index:'numMovimiento', 
                width:90
            },

            {
                name:'idMedidor',
                index:'idMedidor', 
                width:100
            },

            {
                name:'fechaMantenimiento',
                index:'fechaMantenimiento', 
                width:100
            },

            {
                name:'idMotivo',
                index:'idMotivo', 
                width:100
            },

            {
                name:'observacion',
                index:'observacion', 
                width:100
            }
            ],
            pager: "#plistMantenimiento",
            viewrecords: true,
            sortname: 'NumMante',

            groupingView : {
                groupField : ['NumMante']
            },
            caption: "Lista de Mantenimientos - Medidor"

        });
        $.addBtnImprimir("#listMantenimiento");
    }
    
    crearDialogMensajeConfirmacion("#dialog-elimMov" , null,
        function(){
            funcion_ajax_eliminar_movimiento($("#idFlujoMM_Cmed").val());
            $( "#dialog-elimMov" ).dialog( "close" );
            return false;
        },null,
        "\u00BF SEGURO QUE DESEA ELIMINAR EL MOVIMIENTO DEL MEDIDOR ?"
        );
    crearDialogMensajeConfirmacion("#dialog-declararInoperativoMM_Cmed" , null,
        function(){
            funcion_ajax_declarar_medidor_inoperativo($("#idFlujoMM_Cmed").val());
            $('#btnDecInopMeMov').button('option','disabled',true);
            $( "#dialog-declararInoperativoMM_Cmed" ).dialog( "close" );
            return false;
        },null,
        "\u00BF SEGURO QUE DESEA DECLARAR EL MEDIDOR INOPERATIVO  ?"
        );
    
    crearDialogMensajeConfirmacion("#dialog-declararOperativoMM_Cmed" , null,
        function(){
            funcion_ajax_declarar_medidor_operativo($("#idFlujoMM_Cmed").val());
            $('#btnDecOpMeMov').button('option','disabled',true);
            $( "#dialog-declararOperativoMM_Cmed" ).dialog( "close" );
            return false;
        },null,
        "\u00BF SEGURO QUE DESEA DECLARAR EL MEDIDOR OPERATIVO  ?"
        );
    
    
    crearDialogMensajeConfirmacion("#dialog-guardarMovimientoMM_Cmed" , null,
        function(){            
            funcion_ajax_guardar_movimiento($("#idFlujoMM_Cmed").val(), $("#nombreClienteMeMov").val(),
                $("#direccionClienteMeMov").val(),$("#num_inscClienteMeMov").val(),$("#estMedidor").val(),
                $("#idDiametroMedMov").val());
            $( "#dialog-guardarMovimientoMM_Cmed" ).dialog( "close" );
            return false;
        },null,
        "\u00BF SEGURO QUE DESEA GUARDAR LOS CAMBIOS  ?"
        );
    //###################### READY
    if(($("#txt_TipoPlanPrev_SinEjecutar").val()!=0 ) && (idMedMov=='-1' || idMedMov == 'null')){
        var idMotivoMeMov=$("#txt_TipoPlanPrev_SinEjecutar").val();
        asignarValorAC("#txtIdTipoMeMov", "#txtDescTipoMeMov", '001')
        asignarValorAC("#txtIdMotivoMeMov", "#txtDescMotivoMeMov", idMotivoMeMov=='01'?'09':idMotivoMeMov);
        $("#txtIdTipoMeMov").attr('disabled',true);
        $("#txtIdMotivoMeMov").attr('disabled',true);
        $("#btnGuardarMeMov").button('option','disabled',false);
        $("#mensa_MeMov").html("<label class='lbinfo2'>EL MEDIDOR PERTENECE A UN PLAN DE "+$("#txtDescMotivoMeMov").val()+"</label>");
        $("#txtFechaMeMov").focus()
    }
}
function cargar_Prueba_Constr(numPrue){
    cargaDinamicoComercial($("#idFlujoMM_Cmed").val(),"accionNuevaCargaPruebaC","#administrarMedidorPadre",{
        id:$("#lblCodMediMeMov").val(), 
        clMe:$("#nombreClienteMeMov").val(),
        diMe:$("#direccionClienteMeMov").val(),
        numInscri:$("#num_inscClienteMeMov").val(), 
        numPrueba:numPrue,
        idDiametroMedidor:$("#idDiametroMedMov").val()
    });
}
function cargar_Mante(idMantenimiento){
    cargaDinamicoComercial($("#idFlujoMM_Cmed").val(),"accionNuevoMantenimiento","#administrarMedidorPadre",{
        id:$("#lblCodMediMeMov").val(), 
        clMe:$("#nombreClienteMeMov").val(),
        diMe:$("#direccionClienteMeMov").val(),
        numInscri:$("#num_inscClienteMeMov").val(), 
        numMoviMeMov:$("#numMoviMeMov").val(),
        estMed:$("#estMedidor").val(),
        numMante:idMantenimiento
    });
}
function funcion_ajax_eliminar_movimiento(url){
        
    var dataPost ={
        id:$("#numMoviMeMov").val()
    };
    ajaxGeneral("eliminaMovimiento.htm", dataPost, function(){
        $("#btnEliminarMeMov").button("option","disabled",true);
    }, 
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datar){
                $("#mensa_MeMov").html(mensaje+"<span class='lbinfo2'>, Regresando...</span>");
                setTimeout(function(){
                    cargaDinamicoComercial(url,"accionAtras","#administrarMedidorPadre",{
                        id:$("#lblCodMediMeMov").val(),
                        numTab:1
                    })
                },T_SMALL);
            }, 
            function(mensaje){
                $("#mensa_MeMov").html(mensaje);
            },
            function(mensaje){
                $("#mensa_MeMov").html(mensaje);
            });
    }, 
    function(){  }, 
        function(){
            $("#btnEliminarMeMov").button("option","disabled",false);
        }
        );
}
         
function funcion_ajax_declarar_medidor_inoperativo(url){
    var dataPost ={
        medidor:$("#lblCodMediMeMov").val(), 
        motivo:$("#txtIdMotivoMeMovRe").val(),
        fecha:$("#txtFechaMeMovRet").val(),
        observacion:$("#obsMeMovRet").val(),   
        movimiento:$("#numMoviMeMov").val()
    };
                
    ajaxGeneral( "declararMedidorInoperativo.htm", dataPost, 
        function(){
            $("#mensa_MeMov").html("<span class='lbinfo2'>DECLARANDO INOPERATIVO...</span>");
            $('#btnDecInopMeMov').button('option','disabled',true);
        }, function(datar){
            ejecutarSuccessDefault(datar, 
                function(mensaje, datar){
                    $("#mensa_MeMov").html(mensaje +"<span class='lbinfo2'>, Regresando...</span>");
                    setTimeout(function(){
                        cargaDinamicoComercial(url,"accionAtras","#administrarMedidorPadre",{
                            id:$("#lblCodMediMeMov").val(),
                            numTab:1
                        })
                    },T_SMALL);
                }, 
                function(mensaje){
                    $("#mensa_MeMov").html(mensaje);
                },
                function(mensaje){
                    $("#mensa_MeMov").html(mensaje);
                    
                });
        }, function(){
            
        }, function(){
            $('#btnDecInopMeMov').button('option','disabled',false);
        });
}

function validarTipoMov_Reclamo(){  
    if($("#txtIdMotivoMeMov").val().indexOf("01")!=-1 && $("#num_inscClienteMeMov").val().indexOf("NO HAY CLIENTE ASOCIADO AL MEDIDOR")!=-1){     
        return false;
    }else{
        return true;
    }
}
function validarTipoMovimiento(){  
    if((($("#txtIdMotivoMeMov").val()=='01')||($("#txtIdMotivoMeMov").val()=='02')||($("#txtIdMotivoMeMov").val()=='06')||($("#txtIdMotivoMeMov").val()=='09'))){     
        return true;
    }else{
        return false;
    }
}