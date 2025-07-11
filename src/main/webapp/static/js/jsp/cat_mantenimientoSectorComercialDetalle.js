/* 
 * @autor pk
 */
var sector;
function inicializar_cat_mantenimientoSectorComercialDetalle(sector,usuarioProvincia,usuarioDistrito, usuarioZonal,listaProvincias){    
    this.sector=sector;
    
    $("#btnGuardarSectorMSCD_Cat").button();
    $("#btnEliminarSectorMSCD_Cat").button();
    $("#btnCancelarSectorMSCD_Cat").button();
    estilizaBoton("#btnGuardarSectorMSCD_Cat",BTN.GUARDAR);
    estilizaBoton("#btnCancelarSectorMSCD_Cat",BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnEliminarSectorMSCD_Cat",BTN.ELIMINAR);
    if(sector == ""){
        $("#tituloMSC_CAT").html("NUEVO SECTOR COMERCIAL");
        $("#btnEliminarSectorMSCD_Cat").button("option","disabled",true);
        cargaDataAutoComp(listaProvincias, "#txtIdProvinciaMSCD_Cat", "#txtDescProvinciaMSCD_Cat", "#txtIdDistritoMSCD_Cat",
        function(idProvincia){
            obtenerDistritos(idProvincia, usuarioDistrito, "#txtIdDistritoMSCD_Cat", "#txtDescDistritoMSCD_Cat", "#txtDescripcionMSCD_Cat");
        }
    );
        var dataAutoSeleccionaProvinciaDistrito = {
            usuarioProvincia:usuarioProvincia,
            usuarioDistrito:usuarioDistrito,
            usuarioZonal: usuarioZonal,
            idCompProvincia : "#txtIdProvinciaMSCD_Cat",
            descCompProvincia : "#txtDescProvinciaMSCD_Cat",
            idCompDistrito : "#txtIdDistritoMSCD_Cat",
            descCompDistrito : "#txtDescDistritoMSCD_Cat",
            idCompSiguiente : "#txtDescripcionMSCD_Cat"
        };
        autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
        verificarCambiosAC("#txtIdProvinciaMSCD_Cat", ["#txtDescProvinciaMSCD_Cat", "#txtIdDistritoMSCD_Cat", "#txtDescDistritoMSCD_Cat"]);
        verificarCambiosAC("#txtIdDistritoMSCD_Cat", ["#txtDescDistritoMSCD_Cat"]);
    }
    saltoSiguiente("#txtDescripcionMSCD_Cat", "#btnGuardarSectorMSCD_Cat");
    $("#btnEliminarSectorMSCD_Cat").click(function(){
        if(sector != ""){
            $("#dialog-ConfirmaEliminarSectorMSCD_Cat").dialog("open");
        }
    });          
    $("#btnCancelarSectorMSCD_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");
    });    
    $("#btnGuardarSectorMSCD_Cat").click(function(){
        var data=[];
        if (sector == ""){
            data.push({
                id:"#txtIdProvinciaMSCD_Cat", 
                descripcion:"PROVINCIA"
            });
            data.push({
                id:"#txtIdDistritoMSCD_Cat", 
                descripcion:"DISTRITO"
            });
        }
        data.push({
            id:"#txtDescripcionMSCD_Cat", 
            descripcion:"DESCRIPCI&Oacute;N_SECTOR"
        });
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!==0){
            $("#mensajeMSCD_Cat").html("<span class='lbFracaso'>"+ "CAMPOS FALTANTES: "+mensaje +"</span>");
            $("#txtIdProvinciaMSCD_Cat").focus();
        }
        else{
            $("#dialog-ConfirmaGuardarSectorMSCD_Cat").dialog("open");
        }                           
    });           
}
function after_ready_cat_mantenimientoSectorComercialDetalle(){
    crearComponentesMSCD_Cat();
}
function guardarSector_Cat(){
    var data = new Object();
    data.idProvincia=(sector == "")? $("#txtIdProvinciaMSCD_Cat").val():sector.idProvincia;
    data.idDistrito=(sector == "")? $("#txtIdDistritoMSCD_Cat").val():sector.idDistrito;
    data.descripcion=$("#txtDescripcionMSCD_Cat").val();
    data.idSector=(sector == "")? sector.idSector : "";
    ajaxGeneral("guardarSectorComercial.htm", data,function(){
        $("#mensajeMSCD_Cat").html("<span class='lbinfo2'>Guardando...</span>");
        $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
        adcoui("#btnCancelarSectorMSCD_Cat",false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            $("#mensajeMSCD_Cat").html(msg);
            setTimeout(function(){                    
                cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");
            }, 1000);
        }, function(msg){
            $("#mensajeMSCD_Cat").html(msg); 
            $("#txtDescripcionMSCD_Cat").focus();
            $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
        }, function(msg){
            $("#mensajeMSCD_Cat").html(msg);                
            $("#btnGuardarSectorMSCD_Cat").button("option","disabled",false);
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeMSCD_Cat").html(errorThrown);            
        $("#btnGuardarSectorMSCD_Cat").button('option','disabled',false);
    }, function(){
        $("#btnEliminarSectorMSCD_Cat").button('option','disabled',true);
        $("#btnGuardarSectorMSCD_Cat").button('option','disabled',true);
    });
}
function eliminarSector_Cat(){
    var data = new Object();
    data.idProvincia = sector.idProvincia;
    data.idDistrito = sector.idDistrito;
    data.idSector=  sector.idSector;
    var exito = false;
    ajaxGeneral("eliminarSectorComercial.htm", data,
    function(){
        $("#mensajeMSCD_Cat").html("<span class='lbinfo'>Eliminando...</span>");
        $("#btnEliminarSectorMSCD_Cat").button('option','disabled',!exito);$("#btnGuardarSectorMSCD_Cat").button('option','disabled',!exito);$("#btnCancelarSectorMSCD_Cat").button('option','disabled',!exito);
    },function(datar){
        ejecutarSuccessDefault(datar, 
        function(mensaje,data){
            $("#mensajeMSCD_Cat").html(mensaje);exito=true;
            setTimeout(function(){cargaDinamicoComercial($("#idFlujoMSCD_Cat").val(), "accionAdministrarSectorComercial", "#divPadreSectorMSC_Cat");}, T_NORMAL);
        },function(mensaje){$("#mensajeMSCD_Cat").html(mensaje);
        },function(mensaje){$("#mensajeMSCD_Cat").html(mensaje);}
    );
    },function(jqXHR, textStatus, errorThrown){
        $("#mensajeMSCD_Cat").html(errorThrown);
    },function(){
        $("#btnEliminarSectorMSCD_Cat").button('option','disabled',exito);$("#btnGuardarSectorMSCD_Cat").button('option','disabled',exito);$("#btnCancelarSectorMSCD_Cat").button('option','disabled',exito);
        if(!exito){$("#txtDescripcionMSCD_Cat").focus();}
    }
);
}
function crearComponentesMSCD_Cat(){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarSectorMSCD_Cat", null,
    function(){ guardarSector_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR EL SECTOR COMERCIAL?");        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaModificarSectorMSCD_Cat", null,
    function(){ modificarSector_Cat(); },null,"&#191; ESTA SEGURO QUE DESEA MODIFICAR EL SECTOR COMERCIAL?");
    if(sector != ""){
        crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarSectorMSCD_Cat", null,
        function(){ 
            eliminarSector_Cat(); 
        },null,"&#191; ESTA SEGURO QUE DESEA ELIMINAR EL SECTOR COMERCIAL?");}
}
