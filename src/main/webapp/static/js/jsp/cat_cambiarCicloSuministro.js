function inicializar_cat_cambiarCicloSuministro(){
    asignarEventosCCS_Cat();    
    crearComponentesCCS_Cat();
    cambioEstadosCCS_Cat(true);
    $("#txtNumInscripcionCCS_Cat").focus();
}

function asignarEventosCCS_Cat(){
    $("#btnAsignarCCS_Cat").click(function(){
        $("#dialog-ConfirmaUpdateCCS_Cat").dialog("open");
    });    
    $("#btnBuscarCCS_Cat").click(function (){
        buscarSuministroCCS_Cat();
    });    
    saltoSiguiente("#txtNumInscripcionCCS_Cat", "#btnBuscarCCS_Cat", 'num');
    buscaEscogeSuministro({
        input:'#txtNumInscripcionCCS_Cat',
        btn:'#btnBuscarCCS_Cat'
    });
}

function buscarSuministroCCS_Cat(){
    $("#mensajeCCS_Cat").html("");
    var numInscripcion = $("#txtNumInscripcionCCS_Cat").val();
    var exito=false;        
    if(!isNumeric(numInscripcion)){
        $("#mensajeCCS_Cat").html("<span class='lbFracaso'>INGRESE N&Uacute;MERO DE INSCRIPCI&Oacute;N</span>");
        $("#mensajeCCS_Cat").focus();
        return ;
    }
    ajaxGeneral("cambiarCicloSuministro.htm", {
        numInscripcion:numInscripcion
    },
    function(){
        $("#btnBuscarCCS_Cat").button("option","disabled",true);
        $("#mensajeCCS_Cat").html("<span class=\u0027lbinfo\u0027>BUSCANDO SUMINISTRO</span>");
    },
    function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje,datare){
                var data = JSON.parse(datare); 
                for(var i in data.listaCiclos){
                    data.listaCiclos[i].id=data.listaCiclos[i].idciclo;
                    data.listaCiclos[i].descripcion=data.listaCiclos[i].descripcion;
                }                    
                cargaDataAutoComp(data.listaCiclos, "#txtIdCicloCCS_Cat", "#txtDescCicloCCS_Cat", "#btnAsignarCCS_Cat",null,null,null,
                    function(){
                        obtenerCiclos(data.idProvincia,data.idDistrito, "#txtIdCicloCCS_Cat", "#txtDescCicloCCS_Cat", "#btnAsignarCCS_Cat", null, false);
                    }
                );
                
                cambioEstadosCCS_Cat(false);
                exito=true;
                if(data.listaCiclos!=0){
                    asignarValorAC("#txtIdCicloCCS_Cat", "#txtDescCicloCCS_Cat", data.numCiclo);
                }  
                $("#mensajeCCS_Cat").html(mensaje);
                $("#txtIdCicloCCS_Cat").focus(); 
            },
            function(mensaje){
                $("#mensajeCCS_Cat").html(mensaje);
            },
            function(mensaje){
                $("#mensajeCCS_Cat").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeCCS_Cat").html(errorThrow);
    },
    function(){
        $("#btnBuscarCCS_Cat").button("option","disabled",false);
        if(!exito){
            $("#txtNumInscripcionCCS_Cat").focus();
        }
    }
    );
}
function cambiarCCS_Cat(){
    var numInscripcion = $("#txtNumInscripcionCCS_Cat").val();
    var numCiclo = $("#txtIdCicloCCS_Cat").val();
    var exito=false;
    ajaxGeneral("actualizarCicloSuministro.htm",{
        numInscripcion:numInscripcion, 
        numCiclo:numCiclo
    }, 
    function(){
        $("#mensajeCCS_Cat").html("<span class='lbinfo'>CAMBIANDO CICLO A SUMINISTRO</span>");
        $("#btnBuscarCCS_Cat").button("option","disabled",true);
        $("#btnAsignarCCS_Cat").button("option","disabled",true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){          
                $("#mensajeCCS_Cat").html(mensaje);
                cambioEstadosCCS_Cat(true);
                exito=true;
                $("#txtNumInscripcionCCS_Cat").focus();
            },
            function(mensaje){
                $("#mensajeCCS_Cat").html(mensaje);
            },
            function(mensaje){
                $("#mensajeCCS_Cat").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeCCS_Cat").html(errorThrow);
    }, 
    function(){
        $("#btnBuscarCCS_Cat").button("option","disabled",exito);
        $("#btnBuscarCCS_Cat").button("option","disabled",false);
    });
}

function crearComponentesCCS_Cat(){
    $("#btnBuscarCCS_Cat").button();
    estilizaBoton("#btnBuscarCCS_Cat", BTN.BUSCAR);
    $("#btnAsignarCCS_Cat").button();    
    estilizaBoton("#btnAsignarCCS_Cat", BTN.AGREGAR);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaUpdateCCS_Cat", null,function(){
        cambiarCCS_Cat();
    },
    function(){
        $("#dialog-ConfirmaUpdateCCS_Cat").dialog('close');
        $("#btnAsignarCCS_Cat").focus();
    },"ACTUALIZAR EL CICLO DEL SUMINISTRO");
    
    verificarCambiosAC("#txtNumInscripcionCCS_Cat", [], function(){
        cambioEstadosCCS_Cat(true);
    }); 
}
function cambioEstadosCCS_Cat(modo){
    $("#txtIdCicloCCS_Cat").attr("disabled",modo);
    $("#txtDescCicloCCS_Cat").attr("disabled",modo);
    $("#txtIdCicloCCS_Cat").val("");
    $("#txtDescCicloCCS_Cat").val("");
    $("#txtDescCicloCCS_Cat").attr("readonly",!modo);
    $("#btnAsignarCCS_Cat").button("option","disabled",modo);
}