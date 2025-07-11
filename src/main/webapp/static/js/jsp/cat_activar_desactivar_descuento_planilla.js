var numInscripcionACDP_Cat;
var opcionACDP_Cat;
var dataBusquedaACDP_Cat;
function inicializa_cat_activar_desactivar_descuento_planilla(){
    crearComponentesACDP_Cat();
    $("#btnBuscarSuministroTrabajadorACDP_Cat").click(function(){
        buscarSuministroActivarDesactivar_DescuentoPlanillaACDP_Cat(); 
    });
    buscaEscogeSuministro({
        input:"#txtNumInscripcionACDP_Cat",
        btn:"#btnBuscarSuministroTrabajadorACDP_Cat"
    });
}
function buscarSuministroActivarDesactivar_DescuentoPlanillaACDP_Cat(){
      
    var compPredio__BSU;
    if($("#rbtNumInscripcionACDP_Cat").is(":checked")){
        compPredio__BSU = [
        {
            id:"#txtNumInscripcionACDP_Cat",
            descripcion:"NUMERO_DE_INSCRIPCION"
        }];
    }        
    else if($("#rbtDniClienteACDP_Cat").is(":checked")){
        compPredio__BSU = [          
        {
            id:"#txtDNIACDP_Cat",
            descripcion:"DNI_CLIENTE"
        }]; 
    }
    else{
        compPredio__BSU = [          
        {
            id:"#txtNOMBREACDP_Cat",
            descripcion:"NOMBRE_CLIENTE"
        }];
    }
   
               
    var mensaje = evaluarCamposVacios(compPredio__BSU);
    if($.trim(mensaje).length!=0){
        $("#mensajeACDP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");  
    }else{                   
        if($("#rbtDniClienteACDP_Cat").is(":checked")){
            var dni = $("#txtDNIACDP_Cat").val();
            if(dni.length !=8){
                setMensaje("#mensajeACDP_Cat", "EL DNI DEBE TENER 8 DIGITOS", 3);
                $("#txtDNIACDP_Cat").focus();
                return;
            }
        }
        var data={          
            num_inscripcion:$("#txtNumInscripcionACDP_Cat").val(),
            dni_trabajador:$("#txtDNIACDP_Cat").val(),
            nombre_trabajador:$("#txtNOMBREACDP_Cat").val()
        };
        ajaxGeneral("buscarSuministroActivarDesactivar_DescuentoPlanilla.htm",data, function(){
            $("#btnBuscarSuministroTrabajadorACDP_Cat").blur();
            $("#mensajeACDP_Cat").html("<span class='lbinfo2'>BUSCANDO DATOS...</span>");
            $("#btnBuscarSuministroTrabajadorACDP_Cat").button("option","disabled",true);
            $("#listSuministrosACDP_Cat").clearGridData();           
        },function(datar){
            ejecutarSuccessDefault(datar,function(msg,datat){
                bloqueaContenedor("#divAActivaDesactivaDescuentoPlanillaACDP_Cat");
                var miData = JSON.parse(datat);
                dataBusquedaACDP_Cat = miData;
                $("#mensajeACDP_Cat").html(msg);                    
                $("#btnAnularACA_Mac").show();
                for(var i in miData){
                    
                    if(miData[i].habilitado || miData[i].habilitado == undefined){
                        if(miData[i].activado)
                            miData[i].codigo='<button class=\u0027btnactdes\u0027 type=\u0027button\u0027 onclick=\u0027elegirActivarDesactivarACDP_Cat('+i+');\u0027 ><img src=\u0027imagenes/eliminar.png\u0027/></button>';
                        else
                            miData[i].codigo='<button class=\u0027btnactdes\u0027 type=\u0027button\u0027 onclick=\u0027elegirActivarDesactivarACDP_Cat('+i+');\u0027 ><img src=\u0027imagenes/agregar.png\u0027/></button>'; 
                    }                    
                    else{
                        miData[i].codigo="<span class='lbFracaso'>SUMINISTRO ANULADO</span>";
                    }
                }                    
                $("#listSuministrosACDP_Cat").jqGrid('setGridParam',{
                    data: miData
                });
                $("#listSuministrosACDP_Cat").trigger('reloadGrid');                       
            },function(msg){
                $("#mensajeACDP_Cat").html(msg);                    
            },function(msg){
                $("#mensajeACDP_Cat").html(msg);
            });
        }, function(){}, function(){
            $("#btnBuscarSuministroTrabajadorACDP_Cat").button("option","disabled",false);
            desbloqueaContenedor("#divAActivaDesactivaDescuentoPlanillaACDP_Cat");
        }, false); 
    }
    $("#div_buscarTrabajadorAsignar").hide(); 
}
function after_ready_cat_activar_desactivar_descuento_planilla(){
    $("#btnBuscarSuministroTrabajadorACDP_Cat").button();
    $("#btnActivarDescuentoPlanillaACDP_Cat").button();
    $("#btnDesactivarDescuentoPlanillaACDP_Cat").button();
    $("#btnBuscarTrabajadorACDP_Cat").button();
    estilizaBoton("#btnBuscarSuministroTrabajadorACDP_Cat", BTN.BUSCAR);
    estilizaBoton("#btnActivarDescuentoPlanillaACDP_Cat", BTN.GUARDAR);
    estilizaBoton("#btnDesactivarDescuentoPlanillaACDP_Cat", BTN.ELIMINAR);
    estilizaBoton("#btnBuscarTrabajadorACDP_Cat", BTN.BUSCAR);   
    saltoSiguiente("#txtNumInscripcionACDP_Cat","#btnBuscarSuministroTrabajadorACDP_Cat","num");
    saltoSiguiente("#txtDNIACDP_Cat","#btnBuscarSuministroTrabajadorACDP_Cat","car");
    saltoSiguiente("#txtDniTrabajadorACDP_Cat","#btnBuscarTrabajadorACDP_Cat","car");
    saltoSiguiente("#txtNOMBREACDP_Cat","#btnBuscarSuministroTrabajadorACDP_Cat");
    $("#div_buscarTrabajadorAsignar").hide();   
    cargarTablaSuministrosActivaDesactivaACDP_Cat();
    $("#txtNumInscripcionACDP_Cat").focus();
}
function crearComponentesACDP_Cat(){
    crearDialogMensajeConfirmacion("#dialog_confirmaActivacion_Descuento_Planilla", null,function(){
        almacenaActivardesactivarACDP_Cat();
    },
    null,"&#191; CONFIRMA ACTIVACION DE DESCUENTO EN PLANILLA ?");
    crearDialogMensajeConfirmacion("#dialog_confirmaDesactivacion_Descuento_Planilla", null,function(){
        almacenaActivardesactivarACDP_Cat();
    },
    null,"&#191; CONFIRMA DESACTIVACION DE DESCUENTO EN PLANILLA ?");
    $("#txtDNIACDP_Cat").attr("disabled",true);
    $("#txtNOMBREACDP_Cat").attr("disabled",true);
    $("#rbtNumInscripcionACDP_Cat").click(function(){
        if($("#rbtNumInscripcionACDP_Cat").is(":checked")){
            $("#txtNumInscripcionACDP_Cat").attr("disabled",false);
            $("#txtDNIACDP_Cat").attr("disabled",true);
            $("#txtNOMBREACDP_Cat").attr("disabled",true);
            $("#mensajeACDP_Cat").html("<span class='lbinfo'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
            $("#txtDNIACDP_Cat").val('');
            $("#txtNumInscripcionACDP_Cat").val('');
            $("#txtNOMBREACDP_Cat").val('');
            $("#txtNumInscripcionACDP_Cat").focus();
            $("#listSuministrosACDP_Cat").clearGridData();  
            $("#div_buscarTrabajadorAsignar").hide(); 
        }
    });
    $("#rbtDniClienteACDP_Cat").click(function(){
        if($("#rbtDniClienteACDP_Cat").is(":checked")){
            $("#txtDNIACDP_Cat").attr("disabled",false);
            $("#txtNumInscripcionACDP_Cat").attr("disabled",true);
            $("#txtNOMBREACDP_Cat").attr("disabled",true);
            $("#mensajeACDP_Cat").html("<span class='lbinfo'>INGRESE DNI DE TRABAJADOR</span>");
            $("#txtDNIACDP_Cat").val('');
            $("#txtNumInscripcionACDP_Cat").val('');
            $("#txtNOMBREACDP_Cat").val('');
            $("#txtDNIACDP_Cat").focus();
            $("#listSuministrosACDP_Cat").clearGridData(); 
            $("#div_buscarTrabajadorAsignar").hide(); 
        }
    });
    $("#rbtNombreClienteACDP_Cat").click(function(){
        if($("#rbtNombreClienteACDP_Cat").is(":checked")){
            $("#txtNOMBREACDP_Cat").attr("disabled",false);
            $("#txtDNIACDP_Cat").attr("disabled",true);
            $("#txtNumInscripcionACDP_Cat").attr("disabled",true);
            $("#mensajeACDP_Cat").html("<span class='lbinfo'>INGRESE NOMBRE DE TRABAJADOR</span>");
            $("#txtDNIACDP_Cat").val('');
            $("#txtNumInscripcionACDP_Cat").val('');
            $("#txtNOMBREACDP_Cat").val('');
            $("#txtNOMBREACDP_Cat").focus();
            $("#listSuministrosACDP_Cat").clearGridData(); 
            $("#div_buscarTrabajadorAsignar").hide(); 
        }
    });
    $("#btnActivarDescuentoPlanillaACDP_Cat").click(function(){
        if(verificaDatosTrabajadorAsignar()){
            $("#dialog_confirmaActivacion_Descuento_Planilla").dialog("open");
        }
    });
    $("#btnDesactivarDescuentoPlanillaACDP_Cat").click(function(){
        if(verificaDatosTrabajadorAsignar()){
            $("#dialog_confirmaDesactivacion_Descuento_Planilla").dialog("open"); 
        }
    });
    $("#btnBuscarTrabajadorACDP_Cat").click(function(){
        buscarUsuarioACDP_Cat();
    }) ;   
}
function cargarTablaSuministrosActivaDesactivaACDP_Cat(datar){
    
    $("#id_tabla_SuministroActivaDesactivaDescuentoPlanillaACDP_Cat").html("<table id='listSuministrosACDP_Cat'></table><div id='plistSuministrosACDP_Cat'></div>");
    jQuery("#listSuministrosACDP_Cat").jqGrid({
        data:datar,
        datatype: "local",
        height: 'auto',
        width:680,
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Tipo Suministro','Cod. Catastral','Cliente', 'Direccion', 'Activar/Desactivar'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:2,
            sorttype:"int",
            align:'center'
        },
        {
            name:'tipo_suministro',
            index:'tipo_suministro',
            width:3,
            align:'center'
        },
        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:3, 
            align:'center'
        },

        {
            name:'nom_completo', 
            index:'nom_completo', 
            width:5, 
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:5, 
            align:'left'
        },
        {
            name:'codigo',
            index:'codigo',
            width:2,
            align:'center', 
            search:false
        }
        ],
        pager: "#plistSuministrosACDP_Cat",
        viewrecords: true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Suministros"
    });
    $.addBtnImprimir("#listSuministrosACDP_Cat");
}
function elegirActivarDesactivarACDP_Cat(i){        
    numInscripcionACDP_Cat = dataBusquedaACDP_Cat[i].num_inscripcion;
    opcionACDP_Cat = !dataBusquedaACDP_Cat[i].activado;   
    $("#div_buscarTrabajadorAsignar").show();
    if(dataBusquedaACDP_Cat[i].activado){
        $("#txtNombresTrabajadorACDP_Cat").html(dataBusquedaACDP_Cat[i].nombre_trabajador);
        $("#txtDniTrabajadorACDP_Cat").val(dataBusquedaACDP_Cat[i].dni_trabajador);
        $("#btnBuscarTrabajadorACDP_Cat").button("option","disabled",true);
        $("#txtDniTrabajadorACDP_Cat").attr('readonly', true);
    }else{
        $("#txtNombresTrabajadorACDP_Cat").html("");
        $("#txtDniTrabajadorACDP_Cat").val("");
        $("#txtDniTrabajadorACDP_Cat").attr('readonly', false);
        $("#btnBuscarTrabajadorACDP_Cat").button("option","disabled",false);
        $("#txtDniTrabajadorACDP_Cat").focus();
    }    
    $("#txtNumInscripcionTrabajadorACDP_Cat").html(dataBusquedaACDP_Cat[i].num_inscripcion);
    if(!dataBusquedaACDP_Cat[i].activado){
        $("#btnActivarDescuentoPlanillaACDP_Cat").show();
        $("#btnDesactivarDescuentoPlanillaACDP_Cat").hide();
    }         
    else{
        $("#btnDesactivarDescuentoPlanillaACDP_Cat").show();
        $("#btnActivarDescuentoPlanillaACDP_Cat").hide();  
        $("#btnDesactivarDescuentoPlanillaACDP_Cat").focus();
    }
//    if(!opcion)
//        $("#dialog_confirmaActivacion_Descuento_Planilla").dialog("open");
//    else
//        $("#dialog_confirmaDesactivacion_Descuento_Planilla").dialog("open"); 
}
function verificaDatosTrabajadorAsignar(){    

    var  datosTrabajadorACDP_Cat = $("#txtNombresTrabajadorACDP_Cat").html();       
    if($.trim(datosTrabajadorACDP_Cat).length==0){
        $("#mensajeACDP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: DATOS DEL TRABAJADOR</span>");  
        return false;
    }else{
        return true;
    }
}
function almacenaActivardesactivarACDP_Cat(){
    var data={
        num_inscripcion:numInscripcionACDP_Cat,
        activado:opcionACDP_Cat,
        dni_trabajador: $("#txtDniTrabajadorACDP_Cat").val(),
        nombre_trabajador : $("#txtNombresTrabajadorACDP_Cat").html()
    }

    ajaxGeneral("activarDesactivar_DescuentoPlanilla.htm",data, function(){
        $("#btnBuscarSuministroTrabajadorACDP_Cat").blur();
        if(opcionACDP_Cat)
            $("#mensajeACDP_Cat").html("<span class='lbinfo2'>ACTIVANDO DESCUENTO POR PLANILLA...</span>");
        else
            $("#mensajeACDP_Cat").html("<span class='lbinfo2'>DESACTIVANDO DESCUENTO POR PLANILLA...</span>");
        $("#btnBuscarSuministroTrabajadorACDP_Cat").button("option","disabled",true); 
        
        
    },function(datar){
        ejecutarSuccessDefault(datar,function(msg,datat){
            var miData = JSON.parse(datat);
            $("#mensajeACDP_Cat").html(msg);    
            bloqueaContenedor("#divAActivaDesactivaDescuentoPlanillaACDP_Cat");
            //            setTimeout(function(){
            buscarSuministroActivarDesactivar_DescuentoPlanillaACDP_Cat() ;            
        //            },T_NORMAL);
                     
        },function(msg){
            $("#mensajeACDP_Cat").html(msg);                    
        },function(msg){
            $("#mensajeACDP_Cat").html(msg);
        });
    }, function(){}, function(){
        $("#btnBuscarSuministroTrabajadorACDP_Cat").button("option","disabled",false);
        desbloqueaContenedor("#divAActivaDesactivaDescuentoPlanillaACDP_Cat");
    }, false); 
}
function buscarUsuarioACDP_Cat(){    
    var readonly = $("#txtDniTrabajadorACDP_Cat").attr('readonly');    
    if(readonly){
        $("#txtNombresTrabajadorACDP_Cat").html("");
        $("#txtDniTrabajadorACDP_Cat").val("");
        $("#txtDniTrabajadorACDP_Cat").attr('readonly', false);
        $("#txtDniTrabajadorACDP_Cat").focus();
    }else{
        var dni = $("#txtDniTrabajadorACDP_Cat").val();
        if(dni.length !=8){
            setMensaje("#mensajeACDP_Cat", "EL DNI DEBE TENER 8 DIGITOS", 3);
            $("#txtDniTrabajadorACDP_Cat").focus();
            return;
        }
        buscarUsuarioSistema(dni, "#btnBuscarTrabajadorACDP_Cat","#mensajeACDP_Cat", false, function(dataUsuario){
            dataUsuario = JSON.parse(dataUsuario);
            $("#txtNombresTrabajadorACDP_Cat").html(dataUsuario.nombre+" "+dataUsuario.apellidos);
            $("#txtDniTrabajadorACDP_Cat").val(dataUsuario.idUsuario);
            $("#txtDniTrabajadorACDP_Cat").attr('readonly', true);                 
            $("#btnAceptarAAD_Cat").button("option","disabled",true);
            $("#btnActivarDescuentoPlanillaACDP_Cat").focus();
//            if(opcionACDP_Cat){
//                $("#btnDesactivarDescuentoPlanillaACDP_Cat").button("option","disabled",false);
//            }else{
//                $("#btnActivarDescuentoPlanillaACDP_Cat").button("option","disabled",false);
//            }
        }, function(){
            $("#txtDniTrabajadorACDP_Cat").focus();
        });
    }
}