var maxRangoTarifaMATR_Fac = 999999999;

function inicializar_fac_mantenimientoAmbitoTarifarioRango(listaTipoServicio,listaCategorias){
    crearComponentesMATR_Fac(listaTipoServicio,listaCategorias);
    asignarEventosMATR_Fac();
    iniciarVistaMATR_Fac();
}

function iniciarVistaMATR_Fac(){
    var esNuevo = esNuevoMATR_Fac();
    if(esNuevo===true){
        adcoui(".clBtnMATR_Fac", false);
        adcoui("#btnEliminarMATR_Fac", false);
        $("#txtIdCategoriaMATR_Fac").focus();
    }else{
        adcoui(".clBtnMATR_Fac", true);
        $(".clDatCompMATR_Fac").removeAttr("disabled");
        $("#txtVolMinMATR_Fac").focus();
    }
    agregarVolAsigMATR_Fac = true;
    agregarTarifaMATR_Fac = true;
}

function esNuevoMATR_Fac(){
    return ($.trim($("#txtHIdAmbitoTarifarioCategoriaMATR_Fac").val()).length ===0);
}

function asignarEventosMATR_Fac(){
    saltoSiguiente("#txtVolMinMATR_Fac", "#txtVolAsigMATR_Fac", 'num',0);
    saltoSiguiente("#txtRangoMinMATR_Fac", "#txtRangoMaxMATR_Fac", 'num');
    saltoSiguiente("#txtRangoMaxMATR_Fac", "#chkRangoTarifaMATR_Fac", 'num');
    saltoSiguiente("#chkRangoTarifaMATR_Fac", "#txtRangoTarifaMATR_Fac");
    saltoSiguiente("#txtRangoTarifaMATR_Fac", "#btnAgregarRangoMATR_Fac",'num',4);
    saltoSiguiente("#txtVolAsigMATR_Fac", "#btnGuardarVolAsigMATR_Fac", 'num');

    $("#btnCancelarMATR_Fac").click(function(){
        if(!estaLlenoFormulario()||!esNuevoMATR_Fac()){
            cargaDinamicoComercial($("#idFlujoMATR_Fac").val(), "accionAtras", "#divMATR_FAC",{
                idAmbitoTarifario:$("#txtHIdAmbitoTarifarioMATR_Fac").val()
            });
        }else{
            $("#dialog-ConfirmaRegresarCategoriaAAmbito").dialog("open");        
        }
    });

    $("#btnGuardarMATR_Fac").click(function(){
        validarEjecutarGuardarMATR_Fac();
    });

    $("#btnNuevoRangoMATR_Fac").click(function(){
        nuevoRangoMATR_Fac();
    });

    $("#btnAgregarRangoMATR_Fac").click(function(){
        validarEjecutarAgregarRangoMATR_Fac();
    });

    $("#chkRangoTarifaMATR_Fac").click(function(){
        asignarRangoMaximoMATR_Fac();
    });

    $("#btnNuevoVolAsigMATR_Fac").click(function(){
        nuevoVolAsigMATR_Fac();
    });

    $("#btnGuardarVolAsigMATR_Fac").click(function(){
        validarEjecutarGuardarVolAsigMATR_Fac();
    });

    $("#btnRefrescarListaVAMATR_Fac").click(function (){
        obtenerListaVAMATR_Fac();
    });

    $("#btnRefrescarListaTMATR_Fac").click(function (){
        obtenerListaTMATR_Fac();
    });

    $("#btnEliminarMATR_Fac").click(function (){
        validaDarBajaMATR_Fac();
    });
}

function validaDarBajaMATR_Fac(){
    $("#dialog-ConfirmaEliminarMATR_Fac").dialog("open");
}

function obtenerListaTMATR_Fac(){
    ajaxGeneral("buscarAmbitoTarifarioTarifas.htm", {
        idAmbitoTarifarioCategoria:$("#txtHIdAmbitoTarifarioCategoriaMATR_Fac").val()
    },
    function(){
        $("#btnNuevoRangoMATR_Fac").click();
        $("#listRangosMATR_Fac").clearGridData();
        $("#btnRefrescarListaTMATR_Fac").button("option","disabled",true);
        setMensaje("#mensajeMATR_Fac", "OBTENIENDO TARIFAS...", 1);
    },
    function(data){
        ejecutarSuccessDefault(data, function(mensaje, datar){
            var tarifas = JSON.parse(datar);
            setMensaje("#mensajeMATR_Fac", "SE ENCONTRARON "+tarifas.length+" TARIFAS", 2);
            for(var i in tarifas){
                tarifas[i]=getTarifaMATR_Fac(tarifas[i]);
            }
            $("#listRangosMATR_Fac").jqGrid('setGridParam',{
                data:tarifas
            });
            $("#listRangosMATR_Fac").trigger('reloadGrid');
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        }); 
    },
    function(a,b,errorThrow){
        $("#mensajeMATR_Fac").html(errorThrow);
    },
    function(){
        $("#btnRefrescarListaTMATR_Fac").button("option","disabled",false);
    },false
    );
}

function obtenerListaVAMATR_Fac(){
    ajaxGeneral("buscarAmbitoTarifarioCategoriaVolumenesAsignados.htm", {
        idAmbitoTarifarioCategoria:$("#txtHIdAmbitoTarifarioCategoriaMATR_Fac").val()
    },
    function(){
        $("#btnNuevoVolAsigMATR_Fac").click();
        $("#listVolAsigMATR_Fac").clearGridData();
        $("#btnRefrescarListaVAMATR_Fac").button("option","disabled",true);
        setMensaje("#mensajeMATR_Fac", "OBTENIENDO TARIFAS...", 1);
    },
    function(data){
        ejecutarSuccessDefault(data, function(mensaje, datar){
            var volumenes = JSON.parse(datar);
            setMensaje("#mensajeMATR_Fac", "SE ENCONTRARON "+volumenes.length+" TARIFAS", 2);
            for(var i in volumenes){
                volumenes[i]=getVolAsigMATR_Fac(volumenes[i]);
            }                    
            $("#listVolAsigMATR_Fac").jqGrid('setGridParam',{
                data:volumenes
            });
            $("#listVolAsigMATR_Fac").trigger('reloadGrid');
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        }); 
    },
    function(a,b,errorThrow){
        $("#mensajeMATR_Fac").html(errorThrow);
    },
    function(){
        $("#btnRefrescarListaVAMATR_Fac").button("option","disabled",false);
    },false
    );
}

function validarEjecutarGuardarVolAsigMATR_Fac(){    
    var vol = $.trim($("#txtVolAsigMATR_Fac").val());        
    if(vol.length===0){
        setMensaje("#mensajeMATR_Fac", "CAMPO FALTANTE: VOLUMEN ASIGNADO", 3);
        $("#txtVolAsigMATR_Fac").focus();
        return;
    }
    var volumenes = eval($("#listVolAsigMATR_Fac").getGridParam('data'));
    for(var i in volumenes){
        if(volumenes[i].volumen==vol){
            setMensaje("#mensajeMATR_Fac", "EL VOLUMEN "+vol+" YA EXISTE", 3);
            $("#txtVolAsigMATR_Fac").focus();
            return;
        }
    }        
    guardar_actualizarVolAsigMATR_Fac();
}

function nuevoVolAsigMATR_Fac(){
    $("#txtIdVolAsigMATR_Fac").val("");
    $("#txtVolAsigMATR_Fac").val("");
    $("#txtVolAsigMATR_Fac").focus();
    $("#btnGuardarVolAsigMATR_Fac").attr("value","AGREGAR");
    $("#btnDelVolAsigMATR_Fac_"+$("#txtHIdVolAsigMATR_Fac").val()).attr("disabled",false);
    agregarVolAsigMATR_Fac=true;
}

function asignarRangoMaximoMATR_Fac(){
    if(valch("#chkRangoTarifaMATR_Fac")===true){
        $("#txtRangoMaxMATR_Fac").val(maxRangoTarifaMATR_Fac);
        $("#txtRangoMaxMATR_Fac").attr("disabled",true);
        saltoSiguiente("#txtRangoMinMATR_Fac", "#chkRangoTarifaMATR_Fac", 'num');
    }else{
        $("#txtRangoMaxMATR_Fac").attr("disabled", false);
        $("#txtRangoMaxMATR_Fac").val("");
        saltoSiguiente("#txtRangoMinMATR_Fac", "#txtRangoMaxMATR_Fac", 'num');
        $("#txtRangoMaxMATR_Fac").focus();
    }
}

function validarEjecutarAgregarRangoMATR_Fac(){
    var prueba = [{
            id:"#txtIdServicioMATR_Fac", 
            descripcion:"DESCRIPCI&Oacute;N_SERVICIO"
        },{
            id:"#txtRangoMinMATR_Fac", 
            descripcion:"RANGO_M&Iacute;NIMO"
        }];
    if(valch("#chkRangoTarifaMATR_Fac")!==true){
        prueba.push({
            id:"#txtRangoMaxMATR_Fac", 
            descripcion:"RANGO_MAXIMO"
        });
    }    
    prueba.push({
        id:"#txtRangoTarifaMATR_Fac", 
        descripcion:"TARIFA"
    });
    var mensaje = evaluarCamposVacios(prueba);
    if(mensaje.length!==0){
        setMensaje("#mensajeMATR_Fac", "CAMPOS FALTANTES: "+mensaje, 3);
        return;
    }    

    var rmin=Number($("#txtRangoMinMATR_Fac").val());
    var rmax=Number($("#txtRangoMaxMATR_Fac").val());
    if(!$("#chkRangoTarifaMATR_Fac").is(":checked") && rmin>=rmax){
        setMensaje("#mensajeMATR_Fac", "ERROR EN TARIFAS: EL RANGO M&Iacute;NIMO DEBE SER MENOR AL RANGO M&Aacute;XIMO"+mensaje, 3);
        $("#txtRangoMinMATR_Fac").focus();
        return;
    }
    agregarRangoMATR_Fac();
}

function agregarRangoMATR_Fac(){    
    var tarifa ={};
    var tmpString ;
    var esNuevo = agregarTarifaMATR_Fac;
    if(esNuevo){
        var aleatorio = Math.round(Math.random()*(maxRangoTarifaMATR_Fac-1000000)+1000000);        
        tarifa.idBtn = "<input type=\u0027button\u0027 id=\u0027btn_Edit_MCTR_FAC_"+aleatorio+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027editarTarifaMATR_Fac("+aleatorio+")\u0027 value=\u0027Nuevo\u0027/>";
        tarifa.id=aleatorio;
        tarifa.idServ = $("#txtIdServicioMATR_Fac").val();
        tarifa.serv = $("#txtDescServicioMATR_Fac").val();
        tarifa.rmax = Number($("#txtRangoMaxMATR_Fac").val());
        tarifa.rmin = Number($("#txtRangoMinMATR_Fac").val());
        tarifa.tarifa = Number($("#txtRangoTarifaMATR_Fac").val());
        tarifa.del= "<button onclick=\u0027delTarifaMATR_Fac("+aleatorio+")\u0027 id=\u0027btnDelTarifaMATR_Fac_"+aleatorio+"\u0027 class=\u0027ui-button\u0027 type=\u0027button\u0027><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
        tmpString = "000000"+tarifa.rmin;
        tarifa.sort=tarifa.idServ+"-"+tmpString.substr(tmpString.length-5,tmpString.length);
        $("#listRangosMATR_Fac").addRowData($("#listRangosMATR_Fac").getGridParam('records'),tarifa,"last");
        jQuery("#listRangosMATR_Fac").trigger("reloadGrid");
        $("#btnNuevoRangoMATR_Fac").click();
        $("#mensajeMATR_Fac").html("<span class=\'lbinfo2\'>SE HA AGREGADO UNA NUEVA TARIFA. PARA GUARDAR LOS CAMBIOS GUARDE EL &Aacute;MBITO TARIFARIO CATEGOR&Iacute;A</span>");
    }
    else{
        tarifa = getItemFromJQGRID("#listRangosMATR_Fac", $("#txtHIdRangoServicioMATR_Fac").val());
        tarifa.idServ = $("#txtIdServicioMATR_Fac").val();
        tarifa.serv=$("#txtDescServicioMATR_Fac").val();
        tarifa.rmax = Number($("#txtRangoMaxMATR_Fac").val());
        tarifa.rmin = Number($("#txtRangoMinMATR_Fac").val());
        tarifa.tarifa = Number($("#txtRangoTarifaMATR_Fac").val());
        tmpString = "000000"+tarifa.rmin;
        tarifa.sort=tarifa.idServ+"-"+tmpString.substr(tmpString.length-5,tmpString.length);
        var tarifas = eval($("#listRangosMATR_Fac").getGridParam('data'));
        $("#btnDelTarifaMATR_Fac_"+$("#txtHIdRangoServicioMATR_Fac").val()).attr("disabled",false);
        for(var i in tarifas){
            if(tarifas[i].id==tarifa.id){
                tarifas[i]=tarifa;
                break;
            }
        }
        $("#listRangosMATR_Fac").clearGridData();
        $("#listRangosMATR_Fac").jqGrid('setGridParam',{
            data:tarifas
        });
        $("#listRangosMATR_Fac").trigger('reloadGrid');
        $("#btnNuevoRangoMATR_Fac").click();      
        $("#mensajeMATR_Fac").html("<span class=\'lbinfo2\'>SE HA MODIFICADO LA TARIFA. PARA GUARDAR LOS CAMBIOS GUARDE EL &Aacute;MBITO TARIFARIO CATEGOR&Iacute;A</span>");
    }
}

function nuevoRangoMATR_Fac(){
    $("#btnDelTarifaMATR_Fac_"+$("#txtHIdRangoServicioMATR_Fac").val()).attr("disabled",false);
    $("#txtIdRangoServicioMATR_Fac").val("");
    $("#txtHIdRangoServicioMATR_Fac").val("");
    $("#txtIdServicioMATR_Fac").val("");
    $("#txtDescServicioMATR_Fac").val("");
    $("#txtRangoMinMATR_Fac").val("");
    $("#txtRangoMaxMATR_Fac").val("");
    $("#txtRangoTarifaMATR_Fac").val("");

    $("#txtRangoMaxMATR_Fac").attr("disabled",false);    
    $("#chkRangoTarifaMATR_Fac").attr("checked",false);
    $("#btnAgregarRangoMATR_Fac").attr("value","AGREGAR");
    $("#txtIdServicioMATR_Fac").attr("readonly",false);
    saltoSiguiente("#txtRangoMinMATR_Fac", "#txtRangoMaxMATR_Fac", 'num');
    $("#mensajeMATR_Fac").html("");
    agregarTarifaMATR_Fac=true;
    $("#txtIdServicioMATR_Fac").focus();
}

function validarEjecutarGuardarMATR_Fac(){
    var prueba = [{
            id:"#txtIdCategoriaMATR_Fac", 
            descripcion:"CATEGOR&Iacute;A"
        },{
            id:"#txtVolMinMATR_Fac", 
            descripcion:"VOLUMEN M&Iacute;NIMO"
        }];        
    var mensaje = evaluarCamposVacios(prueba);
    if(mensaje.length!==0){
        setMensaje("#mensajeMATR_Fac", "CAMPOS FALTANTES: "+mensaje, 3);
        return;
    }

    var rangos = $("#listRangosMATR_Fac").getGridParam('data');
    var volasig = $("#listVolAsigMATR_Fac").getGridParam('data');
    var recordsRangos = rangos.length;
    var recordsVolAsig = volasig.length;

    if(recordsVolAsig==0){
        setMensaje("#mensajeMATR_Fac", "ERROR EN VOL&Uacute;MENES ASIGNADOS: DEBEN EXISTIR AL MENOS UN VOLUMEN ASIGNADO" , 3);        
        $("#txtVolAsigMATR_Fac").focus();
        return;
    } 
    if(recordsRangos<2){
        setMensaje("#mensajeMATR_Fac", "ERROR EN TARIFAS: DEBEN EXISTIR AL MENOS DOS RANGOS (SERV. AGUA Y SERV. DESAG&Uuml;E)", 3);        
        $("#txtIdServicioMATR_Fac").focus();
        return;
    } 

    var validaVolumenes = validaVolumenesMATR_Fac();
    if(validaVolumenes === true){
        $("#mensajeMATR_Fac").html("");
    }else{
        return;
    }    
    var validaRangos = validaRangosMATR_Fac();
    if(validaRangos === true){
        $("#mensajeMATR_Fac").html("");
        $("#dialog-ConfirmaGuardarMATR_Fac").dialog("open");
    }
}

function validaVolumenesMATR_Fac(){
    var volasig = $("#listVolAsigMATR_Fac").getGridParam('data');    
    var recordsVolAsig = volasig.length;
    var i  = 0;
    var j  = 0;
    var rep = false;
    for(i =0;i <recordsVolAsig-1; i++){
        for(j =i+1;j <recordsVolAsig; j++){
            if(volasig[i]==volasig[j]){
                rep = true;
                break;
            }
        }  
    }
    if(rep ===true){
        setMensaje("#mensajeMATR_Fac", "ERROR EN VOL&Uacute;MENES ASIGNADOS: EXISTEN VOL&Uacute;MENES REPETIDOS", 3);        
        $("#txtIdServicioMATR_Fac").focus();
        return false;
    }
    var $radio = $('input[name=rdo_Edit_MATR_Fac]:checked');
    if($radio.val() ===undefined){
        setMensaje("#mensajeMATR_Fac", "ERROR EN VOL&Uacute;MENES ASIGNADOS: DEBE SELECCIONAR UN VOLUMEN COMO PMO", 3);        
        $("#txtIdServicioMATR_Fac").focus();
        return false;
    }
    return !rep;
}

function crearComponentesMATR_Fac(listaTipoServicio,listaCategorias){
    $("#btnGuardarMATR_Fac").button();
    $("#btnEliminarMATR_Fac").button();
    $("#btnCancelarMATR_Fac").button();
    $("#btnAgregarRangoMATR_Fac").button();
    $("#btnNuevoRangoMATR_Fac").button();
    $("#btnRefrescarListaTMATR_Fac").button(); 

    $("#btnNuevoVolAsigMATR_Fac").button();
    $("#btnGuardarVolAsigMATR_Fac").button();
    $("#btnRefrescarListaVAMATR_Fac").button();

    estilizaBoton("#btnNuevoVolAsigMATR_Fac", BTN.NUEVO);
    estilizaBoton("#btnRefrescarListaVAMATR_Fac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnGuardarVolAsigMATR_Fac", BTN.AGREGAR); 
    estilizaBoton("#btnGuardarMATR_Fac", BTN.GUARDAR);
    estilizaBoton("#btnEliminarMATR_Fac", BTN.ELIMINAR);
    estilizaBoton("#btnCancelarMATR_Fac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnAgregarRangoMATR_Fac", BTN.AGREGAR);
    estilizaBoton("#btnNuevoRangoMATR_Fac", BTN.NUEVO);
    estilizaBoton("#btnRefrescarListaTMATR_Fac", BTN.ACTUALIZAR_RECARGAR);    
    crearTablaVolAsigMATR_Fac("#listVolAsigMATR_Fac","#plistVolAsigMATR_Fac");    
    crearTablaMATR_Fac("#listRangosMATR_Fac","#plistRangosMATR_Fac");        

    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarMATR_Fac", null,
    function(){
        darBajaAmbitoCategoriaMATR_Fac();
    },null,"&#191; ESTA SEGURO QUE DESEA DESHABILITAR EL &Aacute;MBITO - CATEGOR&Iacute;A Y SUS RANGOS ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarMATR_Fac", null,
    function(){
        guardarCategoriaMATR_Fac();
    },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR EL &Aacute;MBITO - CATEGOR&Iacute;A Y SUS RANGOS ?");
    crearDialogMensajeConfirmacion("#dialog-ConfirmaRegresarCategoriaAAmbito", null,
    function(){
        cargaDinamicoComercial($("#idFlujoMATR_Fac").val(), "accionAtras", "#divMATR_FAC",{
                idAmbitoTarifario:$("#txtHIdAmbitoTarifarioMATR_Fac").val()
            });
    },null,"SE PERDERAN LOS DATOS LLENADOS. &#191; ESTA SEGURO QUE DESEA REGRESAR ?");

    cargaDataAutoComp(listaTipoServicio, "#txtIdServicioMATR_Fac", "#txtDescServicioMATR_Fac", "#txtRangoMinMATR_Fac",null, null, "3006");    
    var esNuevo = esNuevoMATR_Fac();

    if(esNuevo === true){        
        cargaDataAutoComp(eval(listaCategorias), "#txtIdCategoriaMATR_Fac", "#txtDescCategoriaMATR_Fac",  "#txtVolMinMATR_Fac");
        $("#txtIdCategoriaMATR_Fac").focus();
        $("#btnEliminarMATR_Fac").button("option","disabled",true);
        $("#btnRefrescarListaTMATR_Fac").button("option","disabled",true);
    }
}

function adbotonesMATR_Fac(boo){
    adcoui("#btnNuevoRangoMATR_Fac", boo);
    adcoui("#btnAgregarRangoMATR_Fac", boo);
    adcoui("#btnNuevoVolAsigMATR_Fac", boo);
    adcoui("#btnGuardarVolAsigMATR_Fac", boo);
    adcoui("#btnRefrescarListaVAMATR_Fac", boo);
    adcoui("#btnRefrescarListaTMATR_Fac", boo);
    adcoui("#btnGuardarMATR_Fac", boo);
    adcoui("#btnEliminarMATR_Fac", boo);
    adcoui("#btnCancelarMATR_Fac", boo);    
}

function darBajaAmbitoCategoriaMATR_Fac(){
    var dataToSend = {
        idAmbitoTarifarioCategoria:$("#txtHIdAmbitoTarifarioCategoriaMATR_Fac").val()
    };
    ajaxGeneral("deshabilitarAmbitoTarifarioCategoria.htm", dataToSend,
    function(){
        adbotonesMATR_Fac(false);
        setMensaje("#mensajeMATR_Fac", "DESHABILITANDO &Aacute;MBITO CATEGOR&Iacute;A TARIFA", 1);
    }, 
    function(data){
        ejecutarSuccessDefault(data, function(mensaje, data){
            setMensaje("#mensajeMATR_Fac", mensaje, 0);
            setTimeout(function(){
                cargaDinamicoComercial($("#idFlujoMATR_Fac").val(), "accionAtras", "#divMATR_FAC",{
                    idAmbitoTarifario:$("#txtHIdAmbitoTarifarioMATR_Fac").val()
                });
            }, T_NORMAL);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
            adbotonesMATR_Fac(true);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
            adbotonesMATR_Fac(true);
        }); 
    },
    function(a,b,errorThrow){
        $("#mensajeMATR_Fac").html(errorThrow);
        adbotonesMATR_Fac(true);
    },
    function(){            
    },false
    );
}

function crearTablaVolAsigMATR_Fac(tabla, pie){
    var c = ['ID','ID','ID','VOL','PMO','PMO','VSORT','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'];
    var cm = [
        {
            name:'id',
            index:'id',
            width:2,
            align:'center', 
            key:true , 
            hidden:true    
        },{
            name:'id',
            index:'id',
            width:2,
            align:'center', 
            key:true , 
            hidden:true    
        },{
            name:'idBtn',
            index:'idBtn',
            width:2,
            sorttype:"int",
            align:'center'
        },
        {
            name:'volumen',
            index:'volumen',
            width:2,
            align:'right'                  
        },
        {
            name:'pmo',
            index:'pmo',
            width:2,
            align:'center'                  
        },{
            name:'espmo',
            index:'espmo',
            width:2,
            align:'center',
            hidden:true                   
        },
        {
            name:'vsort',
            index:'vsort',
            width:4,
            align:'left',
            hidden:true 
        },
        {
            name:'del',
            index:'del',
            width:1,
            align:'center'
        }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:220,
        caption: 'VOL&Uacute;MENES ASIGNADOS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        recordtext: "",
        emptyrecords: "" , 
        sortname:'vsort',
        pager: pie            
    });
    $(tabla).trigger('reloadGrid');
    $("#gbox_listVolAsigMATR_Fac").addClass("center");
    $.addBtnImprimir(tabla);
}

function clickRdoMATR_Fac(id){
    var pmo = "<input type=\u0027radio\u0027 id=\u0027rdo_Edit_MATR_Fac_"+id+"\u0027 name=\u0027rdo_Edit_MATR_Fac\u0027  onclick=\u0027clickRdoMATR_Fac("+id+");\u0027 checked >";
    $("#listVolAsigMATR_Fac").setCell(id, 'pmo',pmo);
}

function crearTablaMATR_Fac(tabla, pie){
    var c = ['ID','ID','SORT','IDSERV','SERVICIO','RANGO MINIMO','RANGO MAXIMO','TARIFA','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'];
    var cm = [
        {
            name:'idBtn',
            index:'idBtn',
            width:3,
            align:'center'
        },{
            name:'id',
            index:'id',
            width:2,
            align:'center', 
            key:true , 
            hidden:true                   
        },{
            name:'sort',
            index:'sort',
            width:2,
            align:'center',             
            hidden:true                   
        },{
            name:'idServ',
            index:'idServ',
            width:1,
            align:'left'  , 
            hidden:true               
        },{
            name:'serv',
            index:'serv',
            width:6,
            sorttype:"int",
            align:'center'                 
        },    
        {
            name:'rmin',
            index:'rmin',
            width:5,
            align:'center'                 
        },
        {
            name:'rmax',
            index:'rmax',
            width:5,
            align:'center'                  
        },
        {
            name:'tarifa',
            index:'tarifa',
            width:5,
            align:'center'
            ,
            formatter:'number'//con ','
            ,
            formatoptions: {
                decimalSeparator: ".", 
                decimalPlaces: 4
            } 
        },
        {
            name:'del',
            index:'del',
            width:2,
            align:'center', 
            sortable:false
        } ];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:460,
        caption:'TARIFAS',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        recordtext: "",
        emptyrecords: "" , 
        sortname:'sort',
        pager: pie
    });
    $(tabla).trigger('reloadGrid');
    $("#gbox_listRangosMATR_Fac").addClass("center");    
    $.addBtnImprimir(tabla);
}

//MANTENIMIENTO AMBITO TARIFARIO RANGO

function validaRangosMATR_Fac(){
    var tarifas = eval($("#listRangosMATR_Fac").getGridParam('data'));
    var tarifaTServ1=[];
    var tarifaTServ2 =[];
    var tarifaServ1;
    var tarifaServ2;
    var tmpServicio = tarifas[0].idServ;
    var existenDifServ = false;
    tarifaTServ1.push(tarifas[0]);
    tarifaServ1 = tarifas[0].serv;
    var i;     
    for(i=1; i<tarifas.length; i++){            
        if(tarifas[i].idServ!=tmpServicio){
            existenDifServ=true;
            tarifaTServ2.push(tarifas[i]);
            tarifaServ2 = tarifas[i].serv;
        }
        else{
            tarifaTServ1.push(tarifas[i]);
            tarifaServ1 = tarifas[i].serv;
        }
    }
    if(!existenDifServ){
        $("#mensajeMATR_Fac").html("<span class=\'lbFracaso\'>DEBE EXISTIR AL MENOS UN RANGO DE CADA TIPO DE SERVICIO (UNO DE AGUA Y UNO DE DESAG&Uuml;E)</span>");
        $("#txtIdServicioMATR_Fac").focus();
        return false;
    }        
    tarifaTServ1.sort(sortTarifaMATR_Fac);
    tarifaTServ2.sort(sortTarifaMATR_Fac);                 
    if(tarifaTServ1.length==1){
        if(!(Number(tarifaTServ1[0].rmin)===0 && Number(tarifaTServ1[0].rmax)==maxRangoTarifaMATR_Fac)){
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" DEBE EXISTIR AL MENOS EL RANGO [0,MAX]", 3);                    
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        }
        return true;
    }else{
        var zeroServ1=false;
        var nueveServ1 = false;   
        var t1;
        var t2;
        for(i=0; i<tarifaTServ1.length-1; i++){                                         
            t1 = tarifaTServ1[i];
            t2 = tarifaTServ1[i+1];                 
            if(t1.rmin==t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" NO DEBE REPETIRSE EL RANGO M\xCDNIMO "+t1.rmin, 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax==t2.rmax){
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" NO DEBE REPETIRSE EL RANGO M\xC1XIMO "+t1.rmax, 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax > t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+", LOS RANGOS ["+t1.rmin+","+t1.rmax+"] Y  ["+t2.rmin+","+t2.rmax+"] SON DISCONTINUOS", 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax!=t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" FALTA EL RANGO ["+t1.rmax+","+t2.rmin+"]", 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            zeroServ1 = zeroServ1? zeroServ1:(Number(t1.rmin)==0);
            nueveServ1 = nueveServ1? nueveServ1:(Number(t2.rmax)==maxRangoTarifaMATR_Fac);
        }
        if(!zeroServ1){        
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" FALTA UN RANGO CON M\xCDNIMO '0'", 3);
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        }
        if(!nueveServ1){        
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ1+" FALTA UN RANGO CON M\xC1XIMO '"+maxRangoTarifaMATR_Fac+"'", 3);
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        }            
    }
    if(tarifaTServ2.length==1){
        if(!(Number(tarifaTServ2[0].rmin)===0 && Number(tarifaTServ2[0].rmax)==maxRangoTarifaMATR_Fac)){
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" DEBE EXISTIR AL MENOS EL RANGO [0,MAX]", 3);                    
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        }
        return true;
    }else{
        var zeroServ2=false;
        var nueveServ2 = false; 
        for(i=0; i<tarifaTServ2.length-1; i++){                                         
            t1 = tarifaTServ2[i];
            t2 = tarifaTServ2[i+1];                
            if(t1.rmin==t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" NO DEBE REPETIRSE EL RANGO M\xCDNIMO "+t1.rmin, 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax==t2.rmax){
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" NO DEBE REPETIRSE EL RANGO M\xC1XIMO "+t1.rmax, 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax > t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+", LOS RANGOS ["+t1.rmin+","+t1.rmax+"] Y  ["+t2.rmin+","+t2.rmax+"] SON DISCONTINUOS", 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            if(t1.rmax!=t2.rmin){        
                setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" FALTA EL RANGO ["+t1.rmax+","+t2.rmin+"]", 3);                    
                $("#txtIdServicioMATR_Fac").focus();
                return false;
            }
            zeroServ2 = zeroServ2? zeroServ2:(Number(t1.rmin)==0);
            nueveServ2 = nueveServ2? nueveServ2:(Number(t2.rmax)==maxRangoTarifaMATR_Fac);
        }   
        if(!zeroServ2){        
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" FALTA UN RANGO CON M\xCDNIMO '0'", 3);
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        }
        if(!nueveServ2){        
            setMensaje("#mensajeMATR_Fac", "PARA EL SERVICIO "+tarifaServ2+" FALTA UN RANGO CON M\xC1XIMO '"+maxRangoTarifaMATR_Fac+"'", 3);
            $("#txtIdServicioMATR_Fac").focus();
            return false;
        } 
    }   
    return true;
}

function sortTarifaMATR_Fac(tarifa1, tarifa2){        
    return tarifa1.rmin-tarifa2.rmin;
}

function guardar_actualizarVolAsigMATR_Fac(){
    var volumenAsignado=$("#txtVolAsigMATR_Fac").val();
    var tmpString;
    if(agregarVolAsigMATR_Fac){
        var aleatorio = Math.round(Math.random()*(maxRangoTarifaMATR_Fac-1000000)+1000000);
        var vol ={};
        tmpString = "000000"+volumenAsignado;
        vol.vsort=tmpString.substr(tmpString.length-5,tmpString.length);
        vol.idBtn = "<input type=\u0027button\u0027 id=\u0027btn_Edit_MATR_Fac_"+aleatorio+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027editarVolAsigMATR_Fac("+aleatorio+")\u0027 value=\u0027Nuevo\u0027/>";
        vol.pmo = "<input type=\u0027radio\u0027 id=\u0027rdo_Edit_MATR_Fac_"+aleatorio+"\u0027 name=\u0027rdo_Edit_MATR_Fac\u0027  onclick=\u0027clickRdoMATR_Fac("+aleatorio+");\u0027  >";
        vol.espmo = false;
        vol.id=aleatorio;
        vol.volumen = volumenAsignado;                        
        vol.del= "<button onclick=\u0027eliminarVolAsigMATR_Fac("+aleatorio+","+vol.volumen+")\u0027 id=\u0027btnDelVolAsigMATR_Fac_"+aleatorio+"\u0027 class=\u0027ui-button\u0027 type=\u0027button\u0027><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
        $("#listVolAsigMATR_Fac").addRowData($("#listVolAsigMATR_Fac").getGridParam('records'),vol,"last");
        jQuery("#listVolAsigMATR_Fac").trigger("reloadGrid");
        $("#btnNuevoVolAsigMATR_Fac").click();
        setMensaje("#mensajeMATR_Fac", "SE HA AGREGADO UN VOLUMEN. PARA GUARDAR LOS CAMBIOS GUARDE EL &Aacute;MBITO TARIFARIO - CATEGOR&Iacute;A", 2);
    }else{
        var volumen = getItemFromJQGRID("#listVolAsigMATR_Fac", $("#txtHIdVolAsigMATR_Fac").val());
        volumen.volumen = Number($("#txtVolAsigMATR_Fac").val());
        tmpString = "000000"+volumen.volumen;
        volumen.vsort=tmpString.substr(tmpString.length-5,tmpString.length);
        var volumenes = eval($("#listVolAsigMATR_Fac").getGridParam('data'));
        for(var i in volumenes){
            if(volumenes[i].id==volumen.id){
                volumenes[i]=volumen;
                break;
            }
        }
        $("#listVolAsigMATR_Fac").clearGridData();
        $("#listVolAsigMATR_Fac").jqGrid('setGridParam',{
            data:volumenes
        });
        $("#listVolAsigMATR_Fac").trigger('reloadGrid');
        $("#btnNuevoVolAsigMATR_Fac").click();
        $("#btnDelVolAsigMATR_Fac_"+$("#txtHIdVolAsigMATR_Fac").val()).attr("disabled",false);
        setMensaje("#mensajeMATR_Fac", "SE HA MODIFICADO EL VOLUMEN. PARA GUARDAR LOS CAMBIOS GUARDE EL &Aacute;MBITO TARIFARIO - CATEGOR&Iacute;A", 2);
    }
}


function getVolAsigMATR_Fac(volumen){
    volumen.idBtn = "<input type=\u0027button\u0027 id=\u0027btn_Edit_MATR_Fac_"+volumen.idCorrCategoriaVolumenAsignado+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027editarVolAsigMATR_Fac("+(volumen.idCorrCategoriaVolumenAsignado)+")\u0027 value=\u0027"+ volumen.idCorrCategoriaVolumenAsignado+"\u0027/>";
    volumen.id=volumen.idCorrCategoriaVolumenAsignado;
    volumen.volumen = volumen.volumenAsignado;
    var check = (volumen.pmo === true?'checked':'');
    volumen.espmo= volumen.pmo;    
    volumen.pmo = "<input type=\u0027radio\u0027 id=\u0027rdo_Edit_MATR_Fac_"+volumen.idCorrCategoriaVolumenAsignado+"\u0027 name=\u0027rdo_Edit_MATR_Fac\u0027  onclick=\u0027clickRdoMATR_Fac("+volumen.idCorrCategoriaVolumenAsignado+");\u0027   "+check+">";
    volumen.del= "<button onclick=\u0027eliminarVolAsigMATR_Fac("+(volumen.idCorrCategoriaVolumenAsignado)+","+volumen.volumen+")\u0027 id=\u0027btnDelVolAsigMATR_Fac_"+volumen.idCorrCategoriaVolumenAsignado+"\u0027 class=\u0027ui-button\u0027 type=\u0027button\u0027><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    var tmpString = "000000"+volumen.volumen;
    volumen.vsort=tmpString.substr(tmpString.length-5,tmpString.length);
    return volumen;
}
    
function eliminarVolAsigMATR_Fac(idVolAsignado){    
    jQuery("#listVolAsigMATR_Fac").delRowData(idVolAsignado);
    jQuery("#listVolAsigMATR_Fac").trigger('reloadGrid');         
}    
    
function editarVolAsigMATR_Fac(idVolAsignado){        
    $("#btnNuevoVolAsigMATR_Fac").click();
    $("#btnGuardarVolAsigMATR_Fac").attr("value","ACTUALIZAR");
    var volasig = eval($("#listVolAsigMATR_Fac").getGridParam('data'));
    var vol = getItemFromJQGRID("#listVolAsigMATR_Fac", idVolAsignado);

    $("#btnDelVolAsigMATR_Fac_"+idVolAsignado).attr("disabled",true);
    if(idVolAsignado>1000000){
        $("#txtIdVolAsigMATR_Fac").val("Nuevo");
    }
    else{
        $("#txtIdVolAsigMATR_Fac").val(idVolAsignado);
    }
    $("#txtHIdVolAsigMATR_Fac").val(idVolAsignado);        
    $("#txtVolAsigMATR_Fac").val(vol.volumen);
    agregarVolAsigMATR_Fac=false;
}

function dataAEnviarMATR_Fac(){
    var dataToSend={};
    dataToSend.isNuevo=esNuevoMATR_Fac();
    dataToSend.idAmbitoTarifario=$("#txtIdAmbTarMATR_Fac").val();
    dataToSend.idAmbitoTarifarioCat=$("#txtIdAmbTarCatMATR_Fac").val();
    dataToSend.idCategoria=$("#txtIdCategoriaMATR_Fac").val();
    dataToSend.volmin = $("#txtVolMinMATR_Fac").val();
    var tarifas = eval($("#listRangosMATR_Fac").getGridParam('data'));  
    var tarifasToSend = [];
    for(var i in tarifas){
        var tmpTarifa = {
            id:tarifas[i].id,
            idServ:tarifas[i].idServ,
            rmax:tarifas[i].rmax,
            rmin:tarifas[i].rmin,
            tar: tarifas[i].tarifa
        };
        tarifasToSend.push(tmpTarifa);
    }
    var volasig = eval($("#listVolAsigMATR_Fac").getGridParam('data'));  
    var volasigToSend = [];
    for(var j in volasig){
        var tmpVolAsig = {
            id:volasig[j].id,
            volumen:volasig[j].volumen,
            pmo:valch("#rdo_Edit_MATR_Fac_"+volasig[j].id)
        };
        volasigToSend.push(tmpVolAsig);
    }
    dataToSend.listaTarifas=JSON.stringify(tarifasToSend);
    dataToSend.listaVolAsig=JSON.stringify(volasigToSend);
    return dataToSend;
}

function guardarCategoriaMATR_Fac(){    
    var dataToSend = dataAEnviarMATR_Fac();
    ajaxGeneral("guardarActualizarAmbitoTarifarioCategoria.htm", dataToSend,
    function(){
        $("#btnGuardarMATR_Fac").button("option","disabled",true);
        setMensaje("#mensajeMATR_Fac", "GUARDANDO &Aacute;MBITO CATEGOR&Iacute;A TARIFA", 1);
    }, 
    function(data){
        ejecutarSuccessDefault(data, function(mensaje, data){
            $("#txtIdAmbTarCatMATR_Fac").val(data);
            $("#txtHIdAmbitoTarifarioCategoriaMATR_Fac").val(data);                
            $("#btnEliminarMATR_Fac").button("option","disabled",false);
            radco("#txtIdCategoriaMATR_Fac", true);//Solo debe ser editable la cat. actual   
            obtenerListaTMATR_Fac();
            obtenerListaVAMATR_Fac();
            $("#mensajeMATR_Fac").html(mensaje);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        },
        function(mensaje){
            $("#mensajeMATR_Fac").html(mensaje);
        }); 
    },
    function(a,b,errorThrow){
        $("#mensajeMATR_Fac").html(errorThrow);
    },
    function(){
        $("#btnGuardarMATR_Fac").button("option","disabled",false);
    },false
    );
}

function delTarifaMATR_Fac(idAmbitoTarifarioTarifa){
    $("#mensajeMATR_Fac").html("");
    jQuery("#listRangosMATR_Fac").delRowData(idAmbitoTarifarioTarifa);
    jQuery("#listRangosMATR_Fac").trigger('reloadGrid');
    $("#mensajeMATR_Fac").html("<span class=\'lbinfo2\'>SE HA ELIMINADO EL RANGO, ACTUALICE LA LISTA DE TARIFAS. PARA GUARDAR LOS CAMBIOS GUARDE EL &Aacute;MBITO TARIFARIO CATEGOR&Iacute;A</span>");
}

function editarTarifaMATR_Fac(idAmbitoTarifarioTarifa){
    $("#btnNuevoRangoMATR_Fac").click();
    $("#btnDelTarifaMATR_Fac_"+idAmbitoTarifarioTarifa).attr("disabled",true);
    if(idAmbitoTarifarioTarifa>1000000){
        $("#txtIdRangoServicioMATR_Fac").val("Nuevo");
    }
    else{
        $("#txtIdRangoServicioMATR_Fac").val(idAmbitoTarifarioTarifa);
    }            
    $("#txtHIdRangoServicioMATR_Fac").val(idAmbitoTarifarioTarifa);
    var tarifa = getItemFromJQGRID("#listRangosMATR_Fac", idAmbitoTarifarioTarifa);
    $("#txtIdServicioMATR_Fac").val(tarifa.idServ);
    $("#txtDescServicioMATR_Fac").val(tarifa.serv);
    $("#txtRangoMinMATR_Fac").val(tarifa.rmin);
    if(tarifa.rmax ==maxRangoTarifaMATR_Fac){
        $("#chkRangoTarifaMATR_Fac").click();
        $("#txtRangoMaxMATR_Fac").attr("disabled",true);
        saltoSiguiente("#txtRangoMinMATR_Fac", "#chkRangoTarifaMATR_Fac", 'num');
    }
    $("#txtRangoMaxMATR_Fac").val(tarifa.rmax);
    $("#txtRangoTarifaMATR_Fac").val(tarifa.tarifa);
    //$("#txtIdServicioMATR_Fac").attr("readonly",true);
    $("#txtIdServicioMATR_Fac").val(tarifa.idServ);
    $("#txtDescServicioMATR_Fac").val(tarifa.serv);
    $("#btnAgregarRangoMATR_Fac").attr("value","ACTUALIZAR");
    //$("#txtRangoMinMATR_Fac").focus();
    $("#txtIdServicioMATR_Fac").focus();
    agregarTarifaMATR_Fac=false;
}

function getTarifaMATR_Fac(tarifa){
    tarifa.idBtn = "<input type=\u0027button\u0027 id=\u0027btn_Edit_MCTR_FAC_"+tarifa.idAmbitoTarifarioTarifa+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027editarTarifaMATR_Fac("+(tarifa.idAmbitoTarifarioTarifa)+")\u0027 value=\u0027"+ tarifa.idAmbitoTarifarioTarifa+"\u0027/>";
    tarifa.id=tarifa.idAmbitoTarifarioTarifa;
    tarifa.idServ = tarifa.idTipoServicio;
    tarifa.serv = tarifa.descTipoServicio;
    tarifa.rmax = tarifa.rangoMax;
    tarifa.rmin = tarifa.rangoMin;
    tarifa.tarifa = tarifa.tarifa;
    var tmpString = "000000"+tarifa.rmin;
    tarifa.sort=tarifa.idServ+"-"+tmpString.substr(tmpString.length-5,tmpString.length);
    tarifa.del= "<button onclick=\u0027delTarifaMATR_Fac("+(tarifa.idAmbitoTarifarioTarifa)+")\u0027 id=\u0027btnDelTarifaMATR_Fac_"+tarifa.idAmbitoTarifarioTarifa+"\u0027 class=\u0027ui-button\u0027 type=\u0027button\u0027><img src=\u0027resources/imagenes/delete_icon.png\u0027/></button>";
    return tarifa;
}

//Indica cuando el formulario esta considerablemente lleno par no perder los datos al ir atras
function estaLlenoFormulario(){
    var indicador=0;
    var umbral=0;
    var idCat=$("#txtIdCategoriaMATR_Fac").val();
    var volMin=$("#txtVolMinMATR_Fac").val();
    var filasVolAsi=$("#listVolAsigMATR_Fac").jqGrid('getGridParam','reccount');
    var filasTar=$("#listRangosMATR_Fac").jqGrid('getGridParam','reccount');
    ($.trim(idCat)!="")?indicador++:indicador--;
    ($.trim(volMin)!="")?indicador++:indicador--;
    (filasVolAsi>=1)?indicador=indicador+((filasVolAsi>=3)?filasVolAsi+1:filasVolAsi):indicador--;
    (filasTar>=1)?indicador=indicador+((filasTar>=3)?filasTar+1:filasVolAsi):indicador--;

    return (indicador>umbral);    
}