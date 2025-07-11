function inicializar_cat_asignaGrupoIndividual(){
    $("#btnBuscarAGI_Cat").button();
    estilizaBoton("#btnBuscarAGI_Cat", BTN.BUSCAR);
    $("#btnAsignarAGI_Cat").button();    
    estilizaBoton("#btnAsignarAGI_Cat", BTN.GENERAR);
    verificarCambiosAC("#txtNumInscripcionAGI_Cat", [], function(){
        cambioEstadosAGI_Cat(true);
    });    
    $("#txtNumInscripcionAGI_Cat").focus(function(){
        $(this).select()
    });
    saltoSiguiente("#txtNumInscripcionAGI_Cat", "#btnBuscarAGI_Cat", 'num');
    saltoSiguiente("#txtObservacionesQuitarAGI_Cat", "#btnAsignarAGI_Cat");
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAGI_Cat',
        btn:'#btnBuscarAGI_Cat'
    });
    $("#btnBuscarAGI_Cat").click(function(){
        $("#mensajeAGI_Cat").html("");
        var numInscripcion = $("#txtNumInscripcionAGI_Cat").val();
        var exito=false;        
        if(!isNumeric(numInscripcion)){
            $("#mensajeAGI_Cat").html("<span class='lbFracaso'>INGRESE SUMINISTRO</span>");
            $("#txtNumInscripcionAGI_Cat").focus();
            return ;
        }
        ajaxGeneral("obtenerSuministroConGrupo.htm", {
            numInscripcion:numInscripcion
        },
        function(){
            $("#btnBuscarAGI_Cat").button("option", "disabled", true);
            mdch("#chkQuitarGrupoAGI_Cat", false);
            adco("#chkQuitarGrupoAGI_Cat", false);
            mdch("#chkGrupoImpresionRecibosAGI_Cat", false);
            adco("#chkGrupoImpresionRecibosAGI_Cat", false);
            $("#trMotivoQuitarGrupoAGI_Cat").hide();
            $("#mensajeAGI_Cat").html("<span class=\u0027lbinfo\u0027>BUSCANDO SUMINISTRO</span>");
        },
        function(datar){
            ejecutarSuccessDefault(datar,
                function(mensaje,datare){
                    var data = JSON.parse(datare);                    
                    cambioEstadosAGI_Cat(false);
                    exito=true;
                    adco("#chkGrupoImpresionRecibosAGI_Cat", true);
                    if(data.numGrupo!=0){
                        asignarValorAC("#txtIdGrupoAGI_Cat", "#txtDescGrupoAGI_Cat", data.numGrupo);
                        adco("#chkQuitarGrupoAGI_Cat", true);
                    }else if(data.numGrupoControl!=0){
                        asignarValorAC("#txtIdGrupoAGI_Cat", "#txtDescGrupoAGI_Cat", data.numGrupoControl);
                        mdch("#chkGrupoImpresionRecibosAGI_Cat", true);
                        adco("#chkQuitarGrupoAGI_Cat", true);
                    }
                    $("#mensajeAGI_Cat").html(mensaje);
                    $("#txtIdGrupoAGI_Cat").focus();
                },
                function(mensaje){
                    $("#mensajeAGI_Cat").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeAGI_Cat").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeAGI_Cat").html(errorThrow);
        },
        function(){
            $("#btnBuscarAGI_Cat").button("option","disabled",false);
            if(!exito){
                $("#txtNumInscripcionAGI_Cat").focus();
            }
        }
        );        
    });    
    $("#btnAsignarAGI_Cat").click(function () {
        var campos = [
            {
                id: "#txtIdGrupoAGI_Cat",
                descripcion: "GRUPO"
            }
        ];
        var campoMotivo = {id: "#txtObservacionesQuitarAGI_Cat", descripcion: "MOTIVO"};
        if (valch("#chkQuitarGrupoAGI_Cat")) {
            campos.push(campoMotivo);
        }
        var mensaje = evaluarCamposVacios(campos);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeAGI_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: " + mensaje + "</span>");
        } else {
            $("#dialog-ConfirmaUpdateAGI_Cat").dialog("open");
        }
    }); 
    
    $("#chkQuitarGrupoAGI_Cat").change(function () {
        if (valch("#chkQuitarGrupoAGI_Cat")) {
            $("#trMotivoQuitarGrupoAGI_Cat").show();
            $("#txtObservacionesQuitarAGI_Cat").val("");
            $("#txtObservacionesQuitarAGI_Cat").focus();
            adco("#txtIdGrupoAGI_Cat", false);
        } else {
            $("#trMotivoQuitarGrupoAGI_Cat").hide();
            adco("#txtIdGrupoAGI_Cat", true);
        }
    });
    
    $("#trMotivoQuitarGrupoAGI_Cat").hide();
    adco("#chkQuitarGrupoAGI_Cat", false);
    adco("#chkGrupoImpresionRecibosAGI_Cat", false);
}
function crearComponentesAGI_Cat(listaGrupos){
    crearDialogMensajeConfirmacion("#dialog-ConfirmaUpdateAGI_Cat", null,function(){
            asignarAGI_Cat();
    },
    function(){
        $("#dialog-ConfirmaUpdateAGI_Cat").dialog('close');
        $("#btnAsignarAGI_Cat").focus();
    },"ACTUALIZAR EL GRUPO DEL SUMINISTRO");    
    cargarGrupoAGI_Cat(listaGrupos);    
}

function cargarGrupoAGI_Cat(listaGrupos){
    var miListaGrupoAutoComp = [];
    for(var i in listaGrupos){
        var miGrupoAutoComp = {};
        miGrupoAutoComp.id=listaGrupos[i].numGrupo;
        miGrupoAutoComp.descripcion=listaGrupos[i].descripcion;
        miListaGrupoAutoComp.push(miGrupoAutoComp);
    }
    cargaDataAutoComp(miListaGrupoAutoComp, "#txtIdGrupoAGI_Cat", "#txtDescGrupoAGI_Cat", "#btnAsignarAGI_Cat",null,null, null, function(){
        obtenerGrupos("#txtIdGrupoAGI_Cat", "#txtDescGrupoAGI_Cat", "#txtNumInscripcionAGI_Cat", false);
    });
}
    
function asignarAGI_Cat(){
    var numInscripcion = $("#txtNumInscripcionAGI_Cat").val();
    var numGrupo = $("#txtIdGrupoAGI_Cat").val();
    var exito=false;
    ajaxGeneral("asignarGrupoASuministro.htm",{
        numInscripcion: numInscripcion,
        numGrupo: numGrupo,
        retirarDeGrupo: valch("#chkQuitarGrupoAGI_Cat"),
        grupoParaImpresionRecibos: valch("#chkGrupoImpresionRecibosAGI_Cat"),
        motivo: $("#txtObservacionesQuitarAGI_Cat").val().toUpperCase()
    }, 
    function(){
        $("#mensajeAGI_Cat").html("<span class='lbinfo'>ASIGNANDO GRUPO A SUMINISTRO</span>");
        $("#btnBuscarAGI_Cat").button("option","disabled",true);
        $("#btnAsignarAGI_Cat").button("option","disabled",true);
        adco("#chkQuitarGrupoAGI_Cat",false);
        adco("#chkGrupoImpresionRecibosAGI_Cat",false);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){          
                $("#mensajeAGI_Cat").html(mensaje);
                cambioEstadosAGI_Cat(true);
                exito=true;
                $("#txtNumInscripcionAGI_Cat").focus();
            },
            function(mensaje){
                $("#mensajeAGI_Cat").html(mensaje);
            },
            function(mensaje){
                $("#mensajeAGI_Cat").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeAGI_Cat").html(errorThrow);
    }, 
    function(){
        $("#btnAsignarAGI_Cat").button("option","disabled",exito);
        adco("#chkQuitarGrupoAGI_Cat",!exito);
        adco("#chkGrupoImpresionRecibosAGI_Cat",!exito);
        $("#btnBuscarAGI_Cat").button("option","disabled",false);
    });
}

function cambioEstadosAGI_Cat(modo){
    $("#txtIdGrupoAGI_Cat").attr("disabled",modo);
    $("#txtDescGrupoAGI_Cat").attr("disabled",modo);
    $("#txtIdGrupoAGI_Cat").val("");
    $("#txtDescGrupoAGI_Cat").val("");
    $("#txtDescGrupoAGI_Cat").attr("readonly",!modo);
    $("#btnAsignarAGI_Cat").button("option","disabled",modo);
}
function after_ready_cat_asignaGrupoIndividual(listaGrupos){
    crearComponentesAGI_Cat(listaGrupos);
    cambioEstadosAGI_Cat(true);
    $("#txtNumInscripcionAGI_Cat").focus();
}