function inicializar_ger_mantenimiento_jefeZonalDetalle(listaZonales){
    crearComponentesjefeZonalDetalle(listaZonales);
    eventosJefeZonalDetalle();
    $('#firma_ManJZD_Ger').change(function(e) {
        addImageFirmaJefeZonal(e);
    });
}

function after_ready_ger_mantenimiento_jefeZonalDetalle(objTbZonalJefe){
    if(objTbZonalJefe!=null){        
        setMensaje("#mensajeManJZD_Ger", "ACTUALIZAR JEFE ZONAL N\xb0 "+objTbZonalJefe.idCorrTbZonalJefe,1)
        $("#txtIdJefeZonalManJZD_Ger").val(objTbZonalJefe.idCorrTbZonalJefe);
        $("#txtHidIdJefeZonalManJZD_Ger").val(objTbZonalJefe.idCorrTbZonalJefe);
        $("#txtIdZonal_ManJZD_Ger").val(objTbZonalJefe.idCorrZonal);
        $("#txtIdUsuario_ManJZD_Ger").val(objTbZonalJefe.usuarioDni);
        $("#txtApePaterno_ManJZD_Ger").val(objTbZonalJefe.usuarioApellidoPaterno);
        $("#txtApeMaterno_ManJZD_Ger").val(objTbZonalJefe.usuarioApellidoMaterno);
        $("#txtNombres_ManJZD_Ger").val(objTbZonalJefe.usuarioNombres);
        $("#txtFechaRegistro_ManJZD_Ger").val(objTbZonalJefe.fechaRegistro);
        $("#chkActivado_ManJZD_Ger").attr('checked',(objTbZonalJefe.flagActivo=="true"));
        $('#firmai_ManJZD_Ger').attr("src",objTbZonalJefe.firmaDigital);
        //$("#firma_ManJZD_Ger").val("hola");
        asignarValorAC("#txtIdZonal_ManJZD_Ger", "#txtDesZonal_ManJZD_Ger", objTbZonalJefe.idCorrZonal);
        /*
        $("#txtApePaterno_ManJZD_Ger").attr('readonly',false);
        $("#txtApeMaterno_ManJZD_Ger").attr('readonly',false);
        $("#txtNombres_ManJZD_Ger").attr('readonly',false);
        */
    }else{
        setMensaje("#mensajeManJZD_Ger", "REGISTRAR NUEVO JEFE ZONAL",1)
        $("#txtHidIdJefeZonalManJZD_Ger").val("-1");
        $("#txtIdJefeZonalManJZD_Ger").val("POR GENERAR");
        $("#chkActivado_ManJZD_Ger").attr('checked',true);
        /*
        $("#txtApePaterno_ManJZD_Ger").attr('readonly',true);
        $("#txtApeMaterno_ManJZD_Ger").attr('readonly',true);
        $("#txtNombres_ManJZD_Ger").attr('readonly',true);
        */
    }
    $("#txtIdZonal_ManJZD_Ger").focus();    
}

function crearComponentesjefeZonalDetalle(listaZonales){
    $("#btnGuardarJefeZonal").button();
    $("#btnEliminarJefeZonal").button();
    $("#btnCancelarJefeZonal").button();
    $("#btnBuscarUsuario_ManJZD_Ger").button();
       
    estilizaBoton("#btnGuardarJefeZonal",BTN.GUARDAR);
    estilizaBoton("#btnEliminarJefeZonal",BTN.ELIMINAR);
    estilizaBoton("#btnCancelarJefeZonal",BTN.ATRAS_REGRESAR );    
    estilizaBoton("#btnBuscarUsuario_ManJZD_Ger",BTN.BUSCAR);    
    cargaDataAutoComp(listaZonales, "#txtIdZonal_ManJZD_Ger", "#txtDesZonal_ManJZD_Ger");
    
    crearDialogMensajeConfirmacion("#dialog-guardarJefeZonal", null,
        function(){
            guardarJefeZonal_Ger();
        },null,"&#191; DESEA GUARDAR EL JEFE ZONAL?");
        
    crearDialogMensajeConfirmacion("#dialog-eliminarJefeZonal", null,
        function(){
            eliminarJefeZonal_Ger();
            $("#dialog-eliminarJefeZonal").dialog("close");
        },null,"&#191; Seguro que desea eliminar el Jefe Zonal?");
}
function eventosJefeZonalDetalle(){
    saltoSiguiente("#txtIdZonal_ManJZD_Ger", "#txtIdUsuario_ManJZD_Ger");
    saltoSiguiente("#txtIdUsuario_ManJZD_Ger", "#btnBuscarUsuario_ManJZD_Ger");
    //saltoSiguiente("#btnBuscarUsuario_ManJZD_Ger", "#txtApePaterno_ManJZD_Ger");
    saltoSiguiente("#txtApePaterno_ManJZD_Ger", "#txtApeMaterno_ManJZD_Ger");
    saltoSiguiente("#txtApeMaterno_ManJZD_Ger", "#txtNombres_ManJZD_Ger");
    saltoSiguiente("#txtNombres_ManJZD_Ger", "#chkActivado_ManJZD_Ger");
    saltoSiguiente("#chkActivado_ManJZD_Ger", "#btnGuardarJefeZonal");
    
    $("#btnCancelarJefeZonal").click(function(){
        cargaDinamicoComercial($("#id_flujo_Mant_Jefe_Zonal_Detalle").val(),"accionMantenimientoJefeZonal","#div_Mant_Tabla_JefeZonal",{});
    });
    
    $("#btnGuardarJefeZonal").click(function(){
        var prueba = [        
        {
            id:"#txtIdZonal_ManJZD_Ger",
            descripcion:"ID_ZONAL"
        },
        {
            id:"#txtIdUsuario_ManJZD_Ger",
            descripcion:"DNI_USUARIO"
            
        },
        {
            id:"#txtApePaterno_ManJZD_Ger",
            descripcion:"APELLIDO_PATERNO"
        },
        {
            id:"#txtApeMaterno_ManJZD_Ger",
            descripcion:"APELLIDO_MATERNO"
        },
        {
            id:"#txtNombres_ManJZD_Ger",
            descripcion:"NOMBRES"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeManJZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
        }
        else{
            if ($('#firmai_ManJZD_Ger').attr("src").trim().length > 0) {
                $("#dialog-guardarJefeZonal").dialog("open");
            }else{
                $("#mensajeManJZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: Firma digital</span>");
            }
        }
        /*
        if ($('#firmai_ManJZD_Ger').attr("src").trim().length > 0) {
            if ($.trim(mensaje).length != 0) {
                $("#mensajeManJZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: " + mensaje + "</span>");
            } else {
                $("#dialog-guardarJefeZonal").dialog("open");
            }
        }else{
             $("#mensajeManJZD_Ger").html("<span class='lbFracaso'> CAMPOS FALTANTES: Firma digital</span>");
        }
            */       
    });
    
    $("#btnEliminarJefeZonal").click(function(){
        if($("#txtIdJefeZonalManJZD_Ger").val() != ''){
            $("#dialog-eliminarJefeZonal").dialog("open");
        }else
            $("#mensajeManJZD_Ger").html("<span class='lbFracaso'>Campo Faltante : ID JEFE ZONAL</span>")
    });
    
    $("#btnBuscarUsuario_ManJZD_Ger").click(function(){
        buscarUsuarioSistema_ManJZD_Ger();
    });
}

function buscarUsuarioSistema_ManJZD_Ger(){
    var dni=$.trim($('#txtIdUsuario_ManJZD_Ger').val());
    var solonum=/[^0-9]/;
    if($.trim(dni)=='' || dni.match(solonum) || $.trim(dni)=='-1'){
        $("#txtIdUsuario_ManJZD_Ger").focus();
        return;
    }
    
    buscarUsuarioSistema(dni, '#txtIdUsuario_ManJZD_Ger',  '#mensajeManJZD_Ger', false, 
    function(data){
        var usuario = JSON.parse(data);
        $("#txtApePaterno_ManJZD_Ger").val(usuario.apellidoPaterno);
        $("#txtApeMaterno_ManJZD_Ger").val(usuario.apellidoMaterno);
        $("#txtNombres_ManJZD_Ger").val(usuario.nombre);        
        
    },function(){
            $("#txtIdUsuario_ManJZD_Ger").focus();
        });
}

/*FUNCIONA, PERO POR AHORA INNECESARIO
function eliminarJefeZonal_Ger(){
    var data=new Object();
    data.idCorrTbZonalJefe = $("#txtHidIdJefeZonalManJZD_Ger").val();
    ajaxGeneral("eliminarJefeZonal.htm", data, function(){
        $("#mensajeManJZD_Ger").html("<span class='lbinfo2'>Eliminando ... </span>");
        $("#btnGuardarJefeZonal").button('option','disabled',true);
        $("#btnEliminarJefeZonal").button('option','disabled',true);
        $("#btnCancelarJefeZonal").button('option','disabled',true);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeManJZD_Ger").html(msg+"<span class='lbinfo2'>, REDIRECCIONANDO...</span>");                
            setTimeout(function(){
                $("#btnGuardarJefeZonal").button('option','disabled',false);
                $("#btnEliminarJefeZonal").button('option','disabled',false);
                cargaDinamicoComercial($("#id_flujo_Mant_Jefe_Zonal_Detalle").val(),"accionMantenimientoJefeZonal","#div_Mant_Tabla_JefeZonal",{});
            },T_NORMAL);
        }, function(msg){
            $("#mensajeManJZD_Ger").html(msg);
            $("#btnGuardarJefeZonal").button('option','disabled',false);
            $("#btnEliminarJefeZonal").button('option','disabled',false);
            $("#btnCancelarJefeZonal").button('option','disabled',false); 
        }, function(msg){
            $("#mensajeManJZD_Ger").html(msg);
            $("#btnGuardarJefeZonal").button('option','disabled',false);
            $("#btnEliminarJefeZonal").button('option','disabled',false);
            $("#btnCancelarJefeZonal").button('option','disabled',false); 
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeManJZD_Ger").html(errorThrown);
        $("#btnGuardarJefeZonal").button('option','disabled',false);
        $("#btnEliminarJefeZonal").button('option','disabled',false);
        $("#btnCancelarJefeZonal").button('option','disabled',false);            
    }, function(){            
        });
}
*/
function guardarJefeZonal_Ger(){
    
    ajaxGeneral("registrarJefeZonal.htm", {
        idCorrTbZonalJefe: $("#txtHidIdJefeZonalManJZD_Ger").val(),
        idCorrZonal : $("#txtIdZonal_ManJZD_Ger").val(),
        usuarioDni : $("#txtIdUsuario_ManJZD_Ger").val(),
        usuarioApellidoPaterno : $("#txtApePaterno_ManJZD_Ger").val().toUpperCase(),
        usuarioApellidoMaterno : $("#txtApeMaterno_ManJZD_Ger").val().toUpperCase(),
        usuarioNombres : $("#txtNombres_ManJZD_Ger").val().toUpperCase(),
        flagActivo : $("#chkActivado_ManJZD_Ger").is(":checked"),
        firmaDigital: $('#firmai_ManJZD_Ger').attr("src")
    }, function(){
        adcoui("#btnGuardarJefeZonal", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(msg,datat){
                $("#txtIdJefeZonalManJZD_Ger").val(datat);
                $("#mensajeManJZD_Ger").html(msg);
                setTimeout(function(){
                    $("#btnCancelarJefeZonal").click();   
                },T_NORMAL);
            }, function(msg){
                $("#mensajeManJZD_Ger").html(msg);
                adcoui("#btnGuardarJefeZonal", true);
            },  function(msg){
                $("#mensajeManJZD_Ger").html(msg);
                adcoui("#btnGuardarJefeZonal", true);
            });        
    }, function(){
        adcoui("#btnGuardarJefeZonal", true);
    }, function(){},false);
}
function addImageFirmaJefeZonal(e) {
    var file = e.target.files[0],imageType = /image.*/;

    if (!file.type.match(imageType))
        return;

    if((file.size/1000)>TAMANO_MAXIMO_IMAGEN_FIRMA_DIGITAL){
        setMensaje("#mensajeManJZD_Ger", "TAMA\xD1O M\xC1XIMO DE IMAGEN 500 KB. SELECCIONE OTRA IMAGEN",3)                    
        return;
    }
        
    var reader = new FileReader();
    reader.onload = fileOnloadFirmaJefeZonal;
    reader.readAsDataURL(file);
}

function fileOnloadFirmaJefeZonal(e) {
    var result = e.target.result;
    $('#firmai_ManJZD_Ger').attr("src", result);
}