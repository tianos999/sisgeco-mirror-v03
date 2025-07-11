function inicializar_ger_mantenimiento_coordinadorComercialZonalDetalle(listaZonales){
    crearComponentesCoordinadorComercialZonalDetalle(listaZonales);
    eventosCoordinadorComercialZonalDetalle();
    $('#firma_MCCZD_Ger').change(function(e) {
        addImageFirmaCoordinadorComercialZonal(e);
    });
}

function after_ready_ger_mantenimiento_coordinadorComercialZonalDetalle(objTbZonalCoordinadorComercial){
    if(objTbZonalCoordinadorComercial!=null){        
        setMensaje("#mensaje_MCCZD_Ger", "ACTUALIZAR COORDINADOR COMERCIAL ZONAL N\xb0 "+objTbZonalCoordinadorComercial.idCorrTbZonalCoordinadorComercial,1)
        $("#txtIdCooCom_MCCZD_Ger").val(objTbZonalCoordinadorComercial.idCorrTbZonalCoordinadorComercial);
        $("#txtHidId_MCCZD_Ger").val(objTbZonalCoordinadorComercial.idCorrTbZonalCoordinadorComercial);
        $("#txtIdZonal_MCCZD_Ger").val(objTbZonalCoordinadorComercial.idCorrZonal);
        $("#txtIdUsuario_MCCZD_Ger").val(objTbZonalCoordinadorComercial.usuarioDni);
        $("#txtApePaterno_MCCZD_Ger").val(objTbZonalCoordinadorComercial.usuarioApellidoPaterno);
        $("#txtApeMaterno_MCCZD_Ger").val(objTbZonalCoordinadorComercial.usuarioApellidoMaterno);
        $("#txtNombres_MCCZD_Ger").val(objTbZonalCoordinadorComercial.usuarioNombres);
        $("#txtFechaRegistro_MCCZD_Ger").val(objTbZonalCoordinadorComercial.fechaRegistro);
        $("#chkActivado_MCCZD_Ger").attr('checked',objTbZonalCoordinadorComercial.flagActivo=="true");
        $('#firmai_MCCZD_Ger').attr("src",objTbZonalCoordinadorComercial.firmaDigital);
        asignarValorAC("#txtIdZonal_MCCZD_Ger", "#txtDesZonal_MCCZD_Ger", objTbZonalCoordinadorComercial.idCorrZonal);
        /*
        $("#txtApePaterno_MCCZD_Ger").attr('readonly',false);
        $("#txtApeMaterno_MCCZD_Ger").attr('readonly',false);
        $("#txtNombres_MCCZD_Ger").attr('readonly',false);
        */
    }else{
        setMensaje("#mensaje_MCCZD_Ger", "REGISTRAR NUEVO COORDINADOR COMERCIAL",1)
        $("#txtHidId_MCCZD_Ger").val("-1");
        $("#txtIdCooCom_MCCZD_Ger").val("POR GENERAR");
        $("#chkActivado_MCCZD_Ger").attr('checked',true);
        /*
        $("#txtApePaterno_MCCZD_Ger").attr('readonly',true);
        $("#txtApeMaterno_MCCZD_Ger").attr('readonly',true);
        $("#txtNombres_MCCZD_Ger").attr('readonly',true);
        */
    }
    $("#txtIdZonal_MCCZD_Ger").focus();
}

function crearComponentesCoordinadorComercialZonalDetalle(listaZonales){
    $("#btnGuardar_MCCZD_Ger").button();
    $("#btneliminarCoordinadorComercialZonal").button();
    $("#btnCancelar_MCCZD_Ger").button();
    $("#btnBuscarUsuario_MCCZD_Ger").button();
       
    estilizaBoton("#btnGuardar_MCCZD_Ger",BTN.GUARDAR);
    estilizaBoton("#btneliminarCoordinadorComercialZonal",BTN.ELIMINAR);
    estilizaBoton("#btnCancelar_MCCZD_Ger",BTN.ATRAS_REGRESAR );    
    estilizaBoton("#btnBuscarUsuario_MCCZD_Ger",BTN.BUSCAR);    
    cargaDataAutoComp(listaZonales, "#txtIdZonal_MCCZD_Ger", "#txtDesZonal_MCCZD_Ger");
    
    crearDialogMensajeConfirmacion("#dialog-guardarCoordinadorComercialZonal", null,
        function(){
            guardarCoordinadorComercialZonal_Ger();
        },null,"&#191; DESEA GUARDAR EL COORDINADOR COMERCIAL?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminarCoordinadorComercialZonal", null,
        function(){
            eliminarCoordinadorComercialZonal_Ger();
            $("#dialog-eliminarCoordinadorComercialZonal").dialog("close");
        },null,"&#191; Seguro que desea eliminar el Coordinador Comercial?");
}
function eventosCoordinadorComercialZonalDetalle(){
    saltoSiguiente("#txtIdZonal_MCCZD_Ger", "#txtIdUsuario_MCCZD_Ger",'num');
    saltoSiguiente("#txtIdUsuario_MCCZD_Ger", "#btnBuscarUsuario_MCCZD_Ger",'num');
    //saltoSiguiente("#btnBuscarUsuario_MCCZD_Ger", "#txtApePaterno_MCCZD_Ger");
    saltoSiguiente("#txtApePaterno_MCCZD_Ger", "#txtApeMaterno_MCCZD_Ger");
    saltoSiguiente("#txtApeMaterno_MCCZD_Ger", "#txtNombres_MCCZD_Ger");
    saltoSiguiente("#txtNombres_MCCZD_Ger", "#chkActivado_MCCZD_Ger");
    saltoSiguiente("#chkActivado_MCCZD_Ger", "#btnGuardar_MCCZD_Ger");
    
    $("#btnCancelar_MCCZD_Ger").click(function(){
        cargaDinamicoComercial($("#id_flujo_MCCZD").val(),"accionMantenimientoCoordinadorComercialZonal","#div_Mant_Tabla_CoordinadorComercialZonal_Detalle",{});
    });
    
    $("#btnGuardar_MCCZD_Ger").click(function(){
        var prueba = [        
        {
            id:"#txtIdZonal_MCCZD_Ger",
            descripcion:"ID_ZONAL"
        },
        {
            id:"#txtIdUsuario_MCCZD_Ger",
            descripcion:"DNI_USUARIO"
            
        },
        {
            id:"#txtApePaterno_MCCZD_Ger",
            descripcion:"APELLIDO_PATERNO"
        },
        {
            id:"#txtApeMaterno_MCCZD_Ger",
            descripcion:"APELLIDO_MATERNO"
        },
        {
            id:"#txtNombres_MCCZD_Ger",
            descripcion:"NOMBRES"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensaje_MCCZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        }
        else{
            if ($('#firmai_MCCZD_Ger').attr("src").trim().length > 0) {
                $("#dialog-guardarCoordinadorComercialZonal").dialog("open");
            }else{
                $("#mensaje_MCCZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: Firma digital</span>");
            }
        }
        
        /*
        if ($('#firmai_MCCZD_Ger').attr("src").trim().length > 0) {
            if ($.trim(mensaje).length != 0) {
                $("#mensaje_MCCZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            } else {
                $("#dialog-guardarCoordinadorComercialZonal").dialog("open");
            }
        }else{
             $("#mensaje_MCCZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: Firma digital</span>");
        }
        */
    });
    
    $("#btneliminarCoordinadorComercialZonal").click(function(){
        if($("#txtIdCooCom_MCCZD_Ger").val() != ''){
            $("#dialog-eliminarCoordinadorComercialZonal").dialog("open");
        }else
            $("#mensaje_MCCZD_Ger").html("<span class='lbFracaso'>Campo Faltante : ID COORDINADOR COMERCIAL</span>")
    });
    
    $("#btnBuscarUsuario_MCCZD_Ger").click(function(){
        buscarUsuarioSistema_MCCZD_Ger();
    });
}

function buscarUsuarioSistema_MCCZD_Ger(){
    var dni=$.trim($('#txtIdUsuario_MCCZD_Ger').val());
    var solonum=/[^0-9]/;
    if($.trim(dni)=='' || dni.match(solonum) || $.trim(dni)=='-1'){
        $("#txtIdUsuario_MCCZD_Ger").focus();
        return;
    }
    
    buscarUsuarioSistema(dni, '#txtIdUsuario_MCCZD_Ger',  '#mensaje_MCCZD_Ger', false, 
    function(data){
        var usuario = JSON.parse(data);
        $("#txtApePaterno_MCCZD_Ger").val(usuario.apellidoPaterno);
        $("#txtApeMaterno_MCCZD_Ger").val(usuario.apellidoMaterno);
        $("#txtNombres_MCCZD_Ger").val(usuario.nombre);        
        
    },function(){
            $("#txtIdUsuario_MCCZD_Ger").focus();
        });  
}

/*FUNCIONA, PERO POR AHORA INNECESARIO
function eliminarCoordinadorComercialZonal_Ger(){
    var data=new Object();
    data.idCorrTbZonalCoordinadorComercial = $("#txtHidId_MCCZD_Ger").val();
    ajaxGeneral("eliminarCoordinadorComercialZonal.htm", data, function(){
        $("#mensaje_MCCZD_Ger").html("<span class='lbinfo2'>Eliminando ... </span>");
        $("#btnGuardar_MCCZD_Ger").button('option','disabled',true);
        $("#btneliminarCoordinadorComercialZonal").button('option','disabled',true);
        $("#btnCancelar_MCCZD_Ger").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensaje_MCCZD_Ger").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardar_MCCZD_Ger").button('option','disabled',false);
                $("#btneliminarCoordinadorComercialZonal").button('option','disabled',false);
                cargaDinamicoComercial($("#id_flujo_MCCZD").val(),"accionMantenimientoCoordinadorComercialZonal","#div_Mant_Tabla_CoordinadorComercialZonal_Detalle",{});
            },T_NORMAL);
        }, function(msg){
            $("#mensaje_MCCZD_Ger").html(msg);
            $("#btnGuardar_MCCZD_Ger").button('option','disabled',false);
            $("#btneliminarCoordinadorComercialZonal").button('option','disabled',false);
            $("#btnCancelar_MCCZD_Ger").button('option','disabled',false); 
        }, function(msg){
            $("#mensaje_MCCZD_Ger").html(msg);
            $("#btnGuardar_MCCZD_Ger").button('option','disabled',false);
            $("#btneliminarCoordinadorComercialZonal").button('option','disabled',false);
            $("#btnCancelar_MCCZD_Ger").button('option','disabled',false); 
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensaje_MCCZD_Ger").html(errorThrown);
        $("#btnGuardar_MCCZD_Ger").button('option','disabled',false);
        $("#btneliminarCoordinadorComercialZonal").button('option','disabled',false);
        $("#btnCancelar_MCCZD_Ger").button('option','disabled',false);            
    }, function(){            
        });
}
*/
function guardarCoordinadorComercialZonal_Ger(){
    ajaxGeneral("registrarCoordinadorComercialZonal.htm", {
        idCorrTbZonalCoordinadorComercial: $("#txtHidId_MCCZD_Ger").val(),
        idCorrZonal : $("#txtIdZonal_MCCZD_Ger").val(),
        usuarioDni : $("#txtIdUsuario_MCCZD_Ger").val(),
        usuarioApellidoPaterno : $("#txtApePaterno_MCCZD_Ger").val().toUpperCase(),
        usuarioApellidoMaterno : $("#txtApeMaterno_MCCZD_Ger").val().toUpperCase(),
        usuarioNombres : $("#txtNombres_MCCZD_Ger").val().toUpperCase(),
        flagActivo : $("#chkActivado_MCCZD_Ger").is(":checked"),
        firmaDigital: $('#firmai_MCCZD_Ger').attr("src")
    }, function(){
        adcoui("#btnGuardar_MCCZD_Ger", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#txtIdCooCom_MCCZD_Ger").val(datat);
                $("#mensaje_MCCZD_Ger").html(msg);
                setTimeout(function(){
                    $("#btnCancelar_MCCZD_Ger").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensaje_MCCZD_Ger").html(msg);
                adcoui("#btnGuardar_MCCZD_Ger", true);
            },  function(msg){
                $("#mensaje_MCCZD_Ger").html(msg);
                adcoui("#btnGuardar_MCCZD_Ger", true);
            });        
    }, function(){
        adcoui("#btnGuardar_MCCZD_Ger", true);
    }, function(){},false);
}
function addImageFirmaCoordinadorComercialZonal(e) {
    var file = e.target.files[0],imageType = /image.*/;

    if (!file.type.match(imageType))
        return;
        
    if((file.size/1000)>TAMANO_MAXIMO_IMAGEN_FIRMA_DIGITAL){
        setMensaje("#mensaje_MCCZD_Ger", "TAMA\xD1O M\xC1XIMO DE IMAGEN 500 KB. SELECCIONE OTRA IMAGEN",3)                    
        return;
    }
        
    var reader = new FileReader();
    reader.onload = fileOnloadFirmaCoordinadorComercialZonal;
    reader.readAsDataURL(file);
}

function fileOnloadFirmaCoordinadorComercialZonal(e) {
    var result = e.target.result;
    $('#firmai_MCCZD_Ger').attr("src", result);
}