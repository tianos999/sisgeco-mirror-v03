/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var predio;
function inicializar_cat_registrarPredio(parPredio,lista){
    predio=parPredio;    
    var zonaOrPiso;
    mostrarServicioFaltanteRP_Cat(false);
    $("#btnVerificarRP_Cat").button();
    estilizaBoton("#btnVerificarRP_Cat", BTN.BUSCAR);
    $("#btnAceptarDireccionRP_Cat").button();
    estilizaBoton("#btnAceptarDireccionRP_Cat", BTN.ACEPTAR);
    $("#btnGuardarRP_Cat").button();
    estilizaBoton("#btnGuardarRP_Cat", BTN.GUARDAR);
    $("#btnRegresarRP_Cat").button();
    estilizaBoton("#btnRegresarRP_Cat", BTN.ATRAS_REGRESAR);
    $("#btnCancelarRP_Cat").button();
    estilizaBoton("#btnCancelarRP_Cat", BTN.CANCELAR);    
    $("#btnLimpiarRP_Cat").button();
    estilizaBoton("#btnLimpiarRP_Cat", BTN.NUEVO);
    $("#btnBuscarClienteRP_Cat").button();
    estilizaBoton("#btnBuscarClienteRP_Cat", BTN.BUSCAR);
    $("#btnRegresarRP_Cat").click(function(){
        $("#dialog-ConfirmaRegresarRP_Cat" ).dialog('open');
    }); 
    saltoSiguiente("#txtLoteRP_Cat","#txtSubLoteRP_Cat",'num');
    saltoSiguiente("#txtSubLoteRP_Cat","#btnVerificarRP_Cat",'num');     
    saltoSiguiente("#txtPisoDirRP_Cat","#txtDepartamentoDirRP_Cat",'num'); 
    saltoSiguiente("#txtDepartamentoDirRP_Cat","#txtRefDirRP_Cat"); 
    saltoSiguiente("#txtRefDirRP_Cat","#btnAceptarDireccionRP_Cat");
    saltoSiguiente("#txtNumHabitantesRP_Cat","#txtNumPisosRP_Cat",'num');
    saltoSiguiente("#txtNumPisosRP_Cat","#txtAreaRP_Cat",'num');
    saltoSiguiente("#txtAreaRP_Cat","#txtFrenteraRP_Cat");
    saltoSiguiente("#txtFrenteraRP_Cat","#txtAreaConstRP_Cat");
    saltoSiguiente("#txtAreaConstRP_Cat","#txtIdFlagPistaRP_Cat");
    saltoSiguiente("#chckFlagHabitadoRP_Cat","#chkFlagEsConexionMasivaRP_Cat");
    saltoSiguiente("#txtNombresRP_Cat","#txtApePatRP_Cat");
    saltoSiguiente("#txtApePatRP_Cat","#txtApeMatRP_Cat");
    saltoSiguiente("#txtRazSocialRP_Cat","#btnGuardarRP_Cat",'car');
    saltoSiguiente("#txtApeMatRP_Cat","#btnGuardarRP_Cat");
    limitarCajaTexto("#txtRefDirRP_Cat", 100);
    depCompDir("#txtDireccionRP_Cat", [".clDirRP_Cat "]);
    if(predio==""){
        saltoSiguiente("#txtMznDirRP_Cat","#txtLoteDirRP_Cat");
        saltoSiguiente("#txtLoteDirRP_Cat","#txtNumeroDirRP_Cat");
        saltoSiguiente("#txtNumeroDirRP_Cat","#txtPisoDirRP_Cat");        
        cargaDataAutoCompConTipo(lista.listaZonasDirPredio, "#txtNumZonaDirRP_Cat", "#txtDescZonaDirRP_Cat","#txtTipoZonaDirRP_Cat", "#txtNumViaDirRP_Cat",2, null, function(){
            obtenerZonas($("#txtHProvinciaRP_Cat").val(), $("#txtHDistritoRP_Cat").val(), "#txtNumZonaDirRP_Cat", "#txtTipoZonaDirRP_Cat", "#txtDescZonaDirRP_Cat","#txtNumViaDirRP_Cat", false);
        });
        cargaDataAutoCompConTipo(lista.listaViasDirPredio, "#txtNumViaDirRP_Cat", "#txtDescViaDirRP_Cat","#txtTipoViaDirRP_Cat","#txtMznDirRP_Cat",3, null, function(){
            obtenerVias($("#txtHProvinciaRP_Cat").val(), $("#txtHDistritoRP_Cat").val(), "#txtNumViaDirRP_Cat", "#txtTipoViaDirRP_Cat","#txtDescViaDirRP_Cat","#txtMznDirRP_Cat", false);
        });        
        zonaOrPiso="#txtNumZonaDirRP_Cat";
    }else{
        zonaOrPiso="#txtPisoDirRP_Cat";
    }
    cargaDataAutoComp(lista.listaSectorPredio, "#txtSectorRP_Cat", "#txtSectorRP_Cat2", "#txtManzanaRP_Cat", 
        function(idSector){            
            obtenerManzanas($("#txtHProvinciaRP_Cat").val(),$("#txtHDistritoRP_Cat").val(), idSector, "#txtManzanaRP_Cat", "#txtManzanaRP_Cat2", "#txtLoteRP_Cat", null, false, false);
        }, null, null, function(){
            obtenerSectorComercial($("#txtProvinciaRP_Cat").val(), $("#txtDistritoRP_Cat").val(), "#txtSectorRP_Cat", "#txtSectorRP_Cat2", "#txtManzanaRP_Cat", function(idSector){            
                obtenerManzanas($("#txtHProvinciaRP_Cat").val(),$("#txtHDistritoRP_Cat").val(), idSector, "#txtManzanaRP_Cat", "#txtManzanaRP_Cat2", "#txtLoteRP_Cat");
            }, false, false);
        });
    cargaDataAutoComp(lista.listaTipoConstruccionPredio, "#txtIdTipoConstRP_Cat", "#txtDescTipoConstRP_Cat", "#txtNumSuministroElectricoRP_Cat", null,null, "3016");
    saltoSiguiente("#txtNumSuministroElectricoAPD_Cat", zonaOrPiso);
    cargaDataAutoComp(lista.listaTipoPropiedadPredio, "#txtIdTipoPropRP_Cat", "#txtDescTipoPropRP_Cat", "#txtIdTipoResRP_Cat",null, null, "3008");        
    cargaDataAutoComp(lista.listaTipoReservorioPredio, "#txtIdTipoResRP_Cat", "#txtDescTipoResRP_Cat", "#txtIdPiscinaRP_Cat", null,null, "3018");
    cargaDataAutoComp(lista.listaTipoPiscinaPredio, "#txtIdPiscinaRP_Cat", "#txtDescPiscinaRP_Cat", "#txtIdMatConstRP_Cat", null,null, "3017");
    cargaDataAutoComp(lista.listaTipoMaterialConstruccionPredio, "#txtIdMatConstRP_Cat", "#txtDescMatConstRP_Cat", "#txtIdTipoColDesRP_Cat",null,null,"3009");
    cargaDataAutoComp(lista.listaTipoColectorDesaguePredio, "#txtIdTipoColDesRP_Cat", "#txtDescTipoColDesRP_Cat", "#txtIdTipoHuertoJardinRP_Cat",null, null, "3019");
    cargaDataAutoComp($.grep(lista.listaEstadoPredioPredio, function(estPredio){
        return estPredio.id === ESTADO_PREDIO.FACTIBLE || estPredio.id === ESTADO_PREDIO.POTENCIAL;
    }), "#txtIdEstadoPredioRP_Cat", "#txtDescEstadoPredioRP_Cat","#txtIdTipoConstRP_Cat");    
    cargaDataAutoComp(lista.listaTipoHuertoJardin, "#txtIdTipoHuertoJardinRP_Cat", "#txtDescTipoHuertoJardinRP_Cat", "#txtNumHabitantesRP_Cat", null, null, "9059");
    cargaDataAutoComp(lista.listaTipoMaterialPista, "#txtIdMaterialPistaRP_Cat", "#txtDescMaterialPistaRP_Cat", "#txtIdFlagVeredaRP_Cat", null, null, "9064");
    cargaDataAutoComp(lista.listaRespuestaBasica, "#txtIdFlagPistaRP_Cat", "#txtDescFlagPistaRP_Cat", "#txtIdMaterialPistaRP_Cat", function(idSeleccionado){
        if (idSeleccionado === '2') {
            $("#txtIdMaterialPistaRP_Cat").val("");
            $("#txtDescMaterialPistaRP_Cat").val("");
            $("#txtIdFlagVeredaRP_Cat").focus();
        }
        adco("#txtIdMaterialPistaRP_Cat", (idSeleccionado === '1'));
    }, null, "9062");
    cargaDataAutoComp(lista.listaRespuestaBasica, "#txtIdFlagVeredaRP_Cat", "#txtDescFlagVeredaRP_Cat", "#chckFlagHabitadoRP_Cat", null, null, "9062");
    cargaDataListAuto(lista.listaManzanaMunicipal,"#datalistManzanasMuniIRP_Cat","#txtMznDirRP_Cat","#txtLoteDirRP_Cat","8054",function(){
        //verificarCambiosAC("#txtMznReprISS_Mac", ["#txtDirReprISS_Mac"]);
    });    
    cargaDataAutoComp(lista.listaTipoServicio, "#txtIdServicioRP_Cat", "#txtDescServicioRP_Cat","#txtIdOrigenAConexionRP_Cat", null, null, "3006");  
    cargaDataAutoComp(lista.listaTipoServicio, "#txtIdServicioFRP_Cat", "#txtDescServicioFRP_Cat","#txtIdOrigenAConexionFRP_Cat", null, null, "3006");  
    cargaDataAutoComp(lista.listaOrigenConexionFisica, "#txtIdOrigenConexionRP_Cat", "#txtDescOrigenConexionRP_Cat","#txtIdOrigenConexionFRP_Cat", null, null, "3038");
    cargaDataAutoComp(lista.listaOrigenConexionFisica, "#txtIdOrigenConexionFRP_Cat", "#txtDescOrigenConexionFRP_Cat","#txtIdTipoDocRP_Cat", null, null, "3038");
    cargarProyectoConexionesRP_Cat();
    cargaDatosCliente(lista.listaTipoDocSolicitante, "#txtIdTipoDocRP_Cat","#txtDescTipoDocRP_Cat","#txtDocRP_Cat","#btnBuscarClienteRP_Cat","#mensajeRP_Cat",".clDocCliRP_Cat",".clDatCliRP_Cat",
        function(){}, 
        function(cliente,tipoDoc){
            if(tipoDoc === TIPO_DOCUMENTO.RUC){
                $("#txtRazSocialRP_Cat").val(cliente.nombreCliente);
            } 
            else{
                $("#txtNombresRP_Cat").val(cliente.nombreCliente);
                $("#txtApePatRP_Cat").val(cliente.apellidoPaterno);
                $("#txtApeMatRP_Cat").val(cliente.apellidoMaterno);
            }                
        },            
        function(tipoDoc){ 
            var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
            adco("#txtNombresRP_Cat", !estado);
            adco("#txtApeMatRP_Cat", !estado);
            adco("#txtApePatRP_Cat", !estado);
            adco("#txtRazSocialRP_Cat", estado);
            if(estado){
                $("#txtRazSocialRP_Cat").focus();
            }else{
                $("#txtNombresRP_Cat").focus();
            }
            $("#mensajeRP_Cat").append("<span class='lbFracaso'>, REGISTRE LOS DATOS DEL BENEFICIARIO</span>");
        },"#rowPersonaNaturalRP_Cat","#rowPersonaJuridicaRP_Cat"
    );
    $("#btnVerificarRP_Cat").click(function(){
        var exito=false;
        var compCodCat = [{
            id:"#txtProvinciaRP_Cat",
            descripcion:"PROVINCIA"
        },{
            id:"#txtDistritoRP_Cat",
            descripcion:"DISTRITO"
        },{
            id:"#txtSectorRP_Cat",
            descripcion:"SECTOR"
        },

        {
            id:"#txtManzanaRP_Cat",
            descripcion:"MANZANA"
        },{
            id:"#txtLoteRP_Cat",
            descripcion:"LOTE"
        },{
            id:"#txtSubLoteRP_Cat",
            descripcion:"SUBLOTE"
        }];               
        var mensaje = evaluarCamposVacios(compCodCat);
        if($.trim(mensaje).length!=0){  
            $("#mensajeRP_Cat").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+ "</span>");
        }else {  
            var data= {
                provincia : $("#txtHProvinciaRP_Cat").val(),
                distrito : $("#txtHDistritoRP_Cat").val(),
                sector : $("#txtSectorRP_Cat").val(),
                manzana : $("#txtManzanaRP_Cat").val(),
                lote : $("#txtLoteRP_Cat").val(),
                sublote : $("#txtSubLoteRP_Cat").val()
            };            
            ajaxGeneral("existePredioPorCodigoCatastral.htm", data, 
                function(){
                    $("#btnVerificarRP_Cat").button("option","disabled",true);
                    $("#mensajeRP_Cat").html("<span class='lbinfo'>VERIFICANDO...</span>");
                    adcoui("#btnRegresarRP_Cat", false);
                    adcoui("#btnCancelarRP_Cat", false);
                    adcoui("#btnAceptarDireccionRP_Cat", false);
                }, 
                function(datar){                
                    ejecutarSuccessDefault(datar, 
                        function(mensaje,data){
                            exito=true;
                            $("#mensajeRP_Cat").html(mensaje);
                            $(".blockDBP_Cat").attr("disabled",true);
                            $(".blockRP_Cat").attr("disabled",false);
                            $(".blockRP_Cat").button("option","disabled",false);
                            $("#txtIdEstadoPredioRP_Cat").focus();
                        }, function(mensaje){
                            $("#mensajeRP_Cat").html(mensaje);
                            $("#txtLoteRP_Cat").focus();
                        }, function(mensaje){
                            $("#mensajeRP_Cat").html(mensaje);
                        });
                    adcoui("#btnRegresarRP_Cat", true);
                    adcoui("#btnCancelarRP_Cat", true);
                },
                function(a,b,errorThrow){
                    $("#mensajeRP_Cat").html(errorThrow);
                }, 
                function(){
                    $("#btnVerificarRP_Cat").button("option","disabled",exito);
                    $(".blockRP_Cat").button("option","disabled",!exito);
                    if(!exito){
                        $("#txtLoteRP_Cat").focus();
                    }
                }
                );
        } 
    });
    $("#btnCancelarRP_Cat").click(function(){
        $( "#dialog-ConfirmaCancelarRP_Cat" ).dialog('open');
    });
    $("#btnGuardarRP_Cat").click(function(){
        var dirAntes = $("#txtDireccionRP_Cat").val(); 
        //<c:if test="${predio!=null}">
        if(predio!=""){}
        /*var mensaje1 = evaluarCamposVacios([{id:"#txtPisoDirRP_Cat",descripcion:"PISO"}]); 
            if($.trim(mensaje1).length!=0){
                setMensaje("#mensajeRP_Cat", "CAMPOS FALTANTES EN DIRECCI&Oacute;N: "+mensaje1, 3);
                return;
            }*/
        //</c:if>
        var rptaDir = getDireccionRP_Cat();        
        if(dirAntes!=rptaDir.dir){
            setMensaje("#mensajeRP_Cat", "ACTUALICE Y ACEPTE LA DIRECCI&Oacute;N DEL PREDIO", 3);
            $(this).focus();
            return;            
        }        
        var componentesRP_Cat = [{
               id:"#txtIdEstadoPredioRP_Cat",
                descripcion:"ESTADO_PREDIO"
            },{
                id:"#txtIdTipoConstRP_Cat",
                descripcion:"TIPO_CONSTRUCCI&Oacute;N"
            },{
                id:"#txtDireccionRP_Cat",
                descripcion:"DIRECCI&Oacute;N"
            }
        ];
        /*EVALUAR CAMPOS CONEXION MASIVA*/
        if(valch("#chkFlagEsConexionMasivaRP_Cat")){
            componentesRP_Cat = componentesRP_Cat.concat(evaluarCamposDatosConexionMasiva());
        }        
        var mensaje = evaluarCamposVacios(componentesRP_Cat);
        if($.trim(mensaje).length !== 0){
            setMensaje("#mensajeRP_Cat", "CAMPOS FALTANTES: "+mensaje, 3);
            return;
        }
        var areaCons = $("#txtAreaConstRP_Cat").val();
        var areaLote = $("#txtAreaRP_Cat").val();        
        if(parseInt($.trim(areaCons)) > parseInt($.trim(areaLote).length>0?$.trim(areaLote):"0")){
            setMensaje("#mensajeRP_Cat", "&Aacute;REA CONSTRUIDA NO DEBE SER MAYOR AL &Aacute;REA DE LOTE", 3);
            return;
        }        
        $( "#dialog-ConfirmaGuardarRP_Cat" ).dialog('open');        
    });        
    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
    $("#btnAceptarDireccionRP_Cat").click(function(){               
        $("#txtDireccionRP_Cat").val(""); 
        $("#mensajeRP_Cat").html("");
        var rptaDir = getDireccionRP_Cat();
        if(rptaDir.error!=null){                
            setMensaje("#mensajeRP_Cat", "ERROR EN PREDIO: "+rptaDir.error+". RESUELVA Y ACEPTE DIRECCI&Oacute;N", 3);
            if (rptaDir.error.indexOf("ZONA") !== -1) {
                $("#txtNumZonaDirRP_Cat").focus();
            } else if (rptaDir.error.indexOf("VIA") !== -1) {
                $("#txtNumViaDirRP_Cat").focus();
            } else {
                $("#txtMznDirRP_Cat").focus();
            }
        }else{
            if(rptaDir.dir!=null){
                $("#txtDireccionRP_Cat").val(rptaDir.dir);
                $("#txtIdTipoPropRP_Cat").focus();
            }
        }
    });
    $("#btnLimpiarRP_Cat").click(function(){
        if(!$("#chkMasivoRP_Cat").is(":checked")){
            $("#formRP_Cat").get(0).reset();
        }
        resetRP_Cat();
    });
    $("#chkFlagEsConexionMasivaRP_Cat").click(function(){
        habilitarComponentesDatosComplementarios($(this).is(":checked"));
    });
    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaRegresarRP_Cat", null,function(){
        cargaDinamicoComercial($("#txtHFlujoRP_Cat").val(),"accionAtrasRegPredio","#divPadreRPI_Cat");
    },null,"&#191; DESEA REGRESAR A PAGINA INCIAL DE REGISTRO DEL PREDIO ?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRP_Cat", null,function(){
        guardarPredioRP_Cat();
    },null,"&#191; DESEA GUARDAR EL PREDIO ?");    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaCancelarRP_Cat", null,function(){
        cerrarPestania();
    },null,"&#191; DESEA CERRAR REGISTRO DEL PREDIO ?");    
        
}
function after_ready_cat_registrarPredio(){
    resetRP_Cat();    
}
function guardarPredioRP_Cat(){
    
    if(predio!=""){
        var dataSend={
            estPredio:$("#txtIdEstadoPredioRP_Cat").val(),
            lote:$("#txtLoteRP_Cat").val(),
            sublote:$("#txtSubLoteRP_Cat").val(),
            sector:$("#txtSectorRP_Cat").val(),
            mzn:$("#txtManzanaRP_Cat").val(),
            tConst:$("#txtIdTipoConstRP_Cat").val(),
            numSuministroElectrico:$("#txtNumSuministroElectricoRP_Cat").val(),
            dir:$("#txtDireccionRP_Cat").val(),
            nDep:$.trim($("#txtDepartamentoDirRP_Cat").val()),
            piso:$.trim($("#txtPisoDirRP_Cat").val()),
            ref:$("#txtRefDirRP_Cat").val(),        
            tProp:$("#txtIdTipoPropRP_Cat").val(),
            reser:$("#txtIdTipoResRP_Cat").val(),
            pisc:$("#txtIdPiscinaRP_Cat").val(),
            matConst:$("#txtIdMatConstRP_Cat").val(),
            colDesa:$("#txtIdTipoColDesRP_Cat").val(),
            nFact:$("#txtHNumFactRP_Cat").val(),
            nPisos:$("#txtNumPisosRP_Cat").val(),
            aLote:$("#txtAreaRP_Cat").val(),
            frente:$("#txtFrenteraRP_Cat").val(),
            aConst:$("#txtAreaConstRP_Cat").val(),
            flagHabitado: valch("#chckFlagHabitadoRP_Cat"),
            numHabitantes: $("#txtNumHabitantesRP_Cat").val(),
            idTipoHuertoJardinT: $("#txtIdTipoHuertoJardinRP_Cat").val(),
            flagTienePista: ($("#txtIdFlagPistaRP_Cat").val() === "1" ? true : ($("#txtIdFlagPistaRP_Cat").val() === "2" ? false : null)),
            idMaterialPistaT: $("#txtIdMaterialPistaRP_Cat").val(),
            flagTieneVereda: ($("#txtIdFlagVeredaRP_Cat").val() === "1" ? true : ($("#txtIdFlagVeredaRP_Cat").val() === "2" ? false : null))
        };
        var exito=false;
        ajaxGeneral("guardarPredioDesdeFactibilidad.htm", dataSend, 
            function(){
                $("#btnGuardarRP_Cat").button("option","disabled",true);
                $("#mensajeRP_Cat").html("<span class='lbinfo'>GUARDANDO...</span>");              
                adcoui("#btnLimpiarRP_Cat", false);
                adcoui("#btnRegresarRP_Cat", false);
                adcoui("#btnAceptarDireccionRP_Cat", false);
                adcoui("#btnCancelarRP_Cat", false);
                adcoui("#btnCancelarRP_Cat", false);
            }, 
            function(datar){
                var d = JSON.parse(datar);             
                ejecutarSuccessDefault(datar, 
                    function(mensaje, datare){
                        exito=true;
                        setMensaje("#mensajeRP_Cat", mensaje, 2);                    
                    }, 
                    function(mensaje){
                        $("#mensajeRP_Cat").html(mensaje);
                        $("#btnVerificarRP_Cat").button("option","disabled",false)
                    }, 
                    function(mensaje){
                        $("#mensajeRP_Cat").html(mensaje);
                    }
                    );
            },
            function(a,b,errorThrow){
                $("#mensajeRP_Cat").html(errorThrow);
            }, 
            function(){
                $("#btnGuardarRP_Cat").button("option","disabled",exito);
                var masivo = $("#chkMasivoRP_Cat").is(":checked");
                if(masivo===true){
                    $("#btnLimpiarRP_Cat").focus();
                }
                adcoui("#btnLimpiarRP_Cat", true);
                adcoui("#btnRegresarRP_Cat", true);
                adcoui("#btnAceptarDireccionRP_Cat", true);
                adcoui("#btnCancelarRP_Cat", true);
                $("#btnRegresarRP_Cat").focus();
            }
            );
    }else{
        var dataSend={
            idProv:$("#txtHProvinciaRP_Cat").val(),
            idDist:$("#txtHDistritoRP_Cat").val(),
            estPredio:$("#txtIdEstadoPredioRP_Cat").val(),
            lote:$("#txtLoteRP_Cat").val(),
            sublote:$("#txtSubLoteRP_Cat").val(),
            sector:$("#txtSectorRP_Cat").val(),
            mzn:$("#txtManzanaRP_Cat").val(),
            tConst:$("#txtIdTipoConstRP_Cat").val(),
            numSuministroElectrico:$("#txtNumSuministroElectricoRP_Cat").val(),
            dir:$("#txtDireccionRP_Cat").val(),
            numZonaD:$("#txtNumZonaDirRP_Cat").val(),            
            numViaD:$("#txtNumViaDirRP_Cat").val(),
            mznD:$("#txtMznDirRP_Cat").val(),
            loteD:$("#txtLoteDirRP_Cat").val(),
            numD:$("#txtNumeroDirRP_Cat").val(),
            nDep:$("#txtDepartamentoDirRP_Cat").val(),            
            piso:$("#txtPisoDirRP_Cat").val(),
            ref:$("#txtRefDirRP_Cat").val(),
            tProp:$("#txtIdTipoPropRP_Cat").val(),
            reser:$("#txtIdTipoResRP_Cat").val(),
            pisc:$("#txtIdPiscinaRP_Cat").val(),            
            matConst:$("#txtIdMatConstRP_Cat").val(),
            colDesa:$("#txtIdTipoColDesRP_Cat").val(),
            nPisos:$("#txtNumPisosRP_Cat").val(),
            aLote:$("#txtAreaRP_Cat").val(),
            frente:$("#txtFrenteraRP_Cat").val(),
            aConst:$("#txtAreaConstRP_Cat").val(),
            flagHabitado:$("#chckFlagHabitadoRP_Cat").is(":checked"),
            toDatosConexionesPredio: obtenerDatosConexionesPredioRP_Cat(),
            toTitularPredio: getTitularPredioRP_Cat(),
            numHabitantes: $("#txtNumHabitantesRP_Cat").val(),
            idTipoHuertoJardinT: $("#txtIdTipoHuertoJardinRP_Cat").val(),
            flagTienePista: ($("#txtIdFlagPistaRP_Cat").val() === "1" ? true : ($("#txtIdFlagPistaRP_Cat").val() === "2" ? false : null)),
            idMaterialPistaT: $("#txtIdMaterialPistaRP_Cat").val(),
            flagTieneVereda: ($("#txtIdFlagVeredaRP_Cat").val() === "1" ? true : ($("#txtIdFlagVeredaRP_Cat").val() === "2" ? false : null))
        };
        var exito=false;
        ajaxGeneral("guardarPredioPorCatastro.htm", dataSend, 
            function(){
                $("#btnGuardarRP_Cat").button("option","disabled",true);
            }, 
            function(datar){
                ejecutarSuccessDefault(datar, 
                    function(mensaje, datare){
                        exito=true;
                        $("#mensajeRP_Cat").html(mensaje);
                    }, 
                    function(mensaje){
                        $("#mensajeRP_Cat").html(mensaje);
                        $("#btnVerificarRP_Cat").button("option","disabled",true);
                    }, 
                    function(mensaje){
                        $("#mensajeRP_Cat").html(mensaje);
                    }
                    );
            },
            function(a,b,errorThrow){
                $("#mensajeRP_Cat").html(errorThrow);
            }, 
            function(){
                $("#btnGuardarRP_Cat").button("option","disabled",exito);
            }
            );
    }
   

}
    
function getDireccionRP_Cat(){
    var tzona= $("#txtTipoZonaDirRP_Cat").val();
    var zona= $("#txtDescZonaDirRP_Cat").val();
    var tvia= $("#txtTipoViaDirRP_Cat").val();
    var via= $("#txtDescViaDirRP_Cat").val();
    var mzn= $("#txtMznDirRP_Cat").val();
    var lote= $("#txtLoteDirRP_Cat").val();
    var numero= $("#txtNumeroDirRP_Cat").val();
    var departamento =$("#txtDepartamentoDirRP_Cat").val();
    var piso =$("#txtPisoDirRP_Cat").val();
    var rptaDir = evaluaDireccion(tzona, zona, tvia, via, mzn, lote, numero, departamento, piso);
    return rptaDir;
}    
function resetRP_Cat(){                
    $(".blockDBP_Cat").attr("disabled",false);
    $(".blockRP_Cat").button("option","disabled",true);
    $("#mensajeRP_Cat").html("<span class='lbinfo'>INGRESE EL SUBLOTE DEL PREDIO Y VERIFIQUE DISPONIBILIDAD</span>");
    $("#btnLimpiarRP_Cat").button("option","disabled",true);
    $("#btnVerificarRP_Cat").button("option","disabled",false);                  
    asignarValorAC("#txtIdEstadoPredioRP_Cat", "#txtDescEstadoPredioRP_Cat", "2");
    asignarValorAC("#txtIdTipoPropRP_Cat", "#txtDescTipoPropRP_Cat", "1");
    asignarValorAC("#txtIdTipoResRP_Cat", "#txtDescTipoResRP_Cat", "1");
    asignarValorAC("#txtIdPiscinaRP_Cat", "#txtDescPiscinaRP_Cat", "1");
    habilitarComponentesDatosComplementarios($("#chkMasivoRP_Cat").is(":checked"));
    habilitarComponenetesTitularPredioRP_Cat();
    $("#txtSectorRP_Cat").focus();  
}

function habilitarComponentesDatosComplementarios(modo){
    var msje = modo ? "ES BENEFICIARIO DE UNA CONEXI\xD3N MASIVA, SELECCIONE EL PROYECTO":"";
    adco("#txtIdCorrProyectoConexionRP_Cat", modo);
    radco("#txtIdCorrProyectoConexionRP_Cat", !modo);
    $("#lblInfoConexionMasivaRP_Cat").html(msje);
    if(modo){
        $("#txtIdCorrProyectoConexionRP_Cat").focus();
    }else{
        asignarValorAC("#txtIdCorrProyectoConexionRP_Cat", "#txtDescCorrProyectoConexionRP_Cat", '');
        asignarValorAC("#txtIdServicioRP_Cat", "#txtDescServicioRP_Cat", '');
        asignarValorAC("#txtIdOrigenConexionRP_Cat", "#txtDescOrigenConexionRP_Cat", '');
        $(".tdServicioFaltanteRP_Cat").hide();
        $("label[for=txtIdOrigenConexionRP_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
    }
}    

function seleccionarProyectoConexionRP_Cat(idProyecto){
    var listProyectos = datosRP_Cat.listProyectoConexiones;
    for(var i in listProyectos){
        if(idProyecto.toString() === listProyectos[i].idCorrProyectoConexiones.toString()){
            var idServicio = listProyectos[i].idTipoServicioT.toString();
            var servicio = "", servicioFaltante = "";
            asignarValorAC("#txtIdServicioRP_Cat", "#txtDescServicioRP_Cat", idServicio);
            asignarValorAC("#txtIdOrigenConexionRP_Cat", "#txtDescOrigenConexionRP_Cat", listProyectos[i].idOrigenConexionFisicaT);
            if(idServicio !== TIPOSERVICIO.AGUA_DESAGUE){
                servicio = idServicio === TIPOSERVICIO.AGUA ? 'AGUA' : 'DESAG\xDCE';
                servicioFaltante = idServicio === TIPOSERVICIO.AGUA ? 'DESAG\xDCE' : 'AGUA';
                mostrarServicioFaltanteRP_Cat(true, servicio, servicioFaltante);
            }else{
                $(".tdServicioFaltanteRP_Cat").hide();
                $("label[for=txtIdOrigenConexionRP_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
            }
            break;
        }
    }
}

function seleccionarProyectoConexionSFRP_Cat(idProyecto){
    var listProyectos = datosRP_Cat.listProyectoConexiones;
    for(var i in listProyectos){
        if(idProyecto.toString() === listProyectos[i].idCorrProyectoConexiones.toString()){
            var idProyectoMasivo = $("#txtIdCorrProyectoConexionRP_Cat").val();
            var idServicioFaltante = $("#txtIdServicioRP_Cat").val() === TIPOSERVICIO.AGUA ? TIPOSERVICIO.DESAGUE : TIPOSERVICIO.AGUA;
            if(idProyectoMasivo !== null && idProyectoMasivo !== undefined){
                if(idProyectoMasivo !== idProyecto){
                    if(idServicioFaltante.toString() === listProyectos[i].idTipoServicioT.toString()){
                        asignarValorAC("#txtIdServicioFRP_Cat", "#txtDescServicioFRP_Cat", listProyectos[i].idTipoServicioT);
                        asignarValorAC("#txtIdOrigenConexionFRP_Cat", "#txtDescOrigenConexionFRP_Cat", listProyectos[i].idOrigenConexionFisicaT);
                    }else{
                        setMensaje("#mensajeRP_Cat", "ERROR: EL PROYECTO NO OTORGA EL SERVICIO FALTANTE", MSG.FRACASO);
                        limpiarComponentesServicioFaltanteRP_Cat();
                    }                    
                }else{
                    setMensaje("#mensajeRP_Cat", "ERROR: NO PUEDE ESCOGER EL MISMO PROYECTO", MSG.FRACASO);
                    limpiarComponentesServicioFaltanteRP_Cat();
                }
            }else{
                $(".tdServicioFaltanteRP_Cat").hide();
                $("label[for=txtIdOrigenConexionRP_Cat]").html("(*) ORIG. CONEX. F\xCDSICA");
            }
            break;
        }
    }
}

function evaluarCamposDatosConexionMasiva(){    
    var compCM = [
        {
            id: "#txtIdCorrProyectoConexionRP_Cat",
            descripcion: "PROYECTO_DE_CONEXI\xD3N"
        },
        {
            id: "#txtIdServicioRP_Cat",
            descripcion: "SERVICIO"
        },
        {
            id: "#txtIdOrigenConexionRP_Cat",
            descripcion: "ORIGEN_CONEXI\xD3N_F\xCDSICA"
        }
    ];
    if ($("#txtIdTipoDocRP_Cat").val() !== TIPO_DOCUMENTO.RUC) {
        compCM.push({
            id: "#txtNombresRP_Cat",
            descripcion: "NOMBRES"
        }, {
            id: "#txtApePatRP_Cat",
            descripcion: "APELLIDO_PATERNO"
        }, {
            id: "#txtApeMatRP_Cat",
            descripcion: "APELLIDO_MATERNO"
        });
    } else {
        compCM.push({
            id: "#txtRazSocialRP_Cat",
            descripcion: "RAZON_SOCIAL"
        });
    }
    return compCM;
}

function getTitularPredioRP_Cat(){
    var toTitular = {
        idTipoDocumentoT: $("#txtIdTipoDocRP_Cat").val(),
        numDocumento: $("#txtDocRP_Cat").val(),
        nombres: $("#txtNombresRP_Cat").val(),
        apellidoPaterno: $("#txtApePatRP_Cat").val(),
        apellidoMaterno: $("#txtApeMatRP_Cat").val(),
        razonSocial: $("#txtRazSocialRP_Cat").val()
    };
    return JSON.stringify(toTitular);
}

function cargarProyectoConexionesRP_Cat(){
    cargaDataAutoComp(datosRP_Cat.listTOProyectoConexiones, "#txtIdCorrProyectoConexionRP_Cat", "#txtDescCorrProyectoConexionRP_Cat","#txtIdTipoDocRP_Cat", function(idProyecto){
        limpiarComponentesServicioFaltanteRP_Cat();
        seleccionarProyectoConexionRP_Cat(idProyecto);
    },null, null, function(){
        obtenerProyectoConexionesRP_Cat();
        cargarProyectoConexionesRP_Cat();
    });    
    cargaDataAutoComp(datosRP_Cat.listTOProyectoConexiones, "#txtIdCorrProyectoConexionFRP_Cat", "#txtDescCorrProyectoConexionFRP_Cat","#txtIdTipoDocRP_Cat", function(idProyecto){
        seleccionarProyectoConexionSFRP_Cat(idProyecto);
    },null, null, function(){
        obtenerProyectoConexionesRP_Cat();
        cargarProyectoConexionesRP_Cat();
    });    
}

function obtenerProyectoConexionesRP_Cat() {
    ajaxGeneral("obtenerProyectoConexionesByProvinciaDistrito.htm", {
        idProvincia: $("#txtHProvinciaRP_Cat").val(),
        idDistrito:  $("#txtHDistritoRP_Cat").val()
    }, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    datosRP_Cat.listTOProyectoConexiones = getListaTOProyectoConexiones(eval(data));
                    datosRP_Cat.listProyectoConexiones = eval(data);
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, false);    
}

function mostrarServicioFaltanteRP_Cat(modo, servicio, servicioFaltante){
    servicio = (servicio !== null && servicio !== undefined)?servicio:"";
    $("label[for=txtIdOrigenConexionRP_Cat]").html("(*) ORIG. CONEX. "+servicio);
    if(modo){
        $("#lblServicioFaltanteRP_Cat").html("DATOS DEL SERVICIO FALTANTE: "+servicioFaltante);
        $("label[for=txtIdOrigenConexionFRP_Cat]").html("(*) ORIG. CONEX. "+servicioFaltante);
        adco("#txtIdCorrProyectoConexionFRP_Cat", true);
        radco("#txtIdCorrProyectoConexionFRP_Cat", false);
        $("#txtIdCorrProyectoConexionFRP_Cat").focus();
        $(".tdServicioFaltanteRP_Cat").show();
    }else{
        $(".tdServicioFaltanteRP_Cat").hide();
    }
}

function obtenerDatosConexionesPredioRP_Cat(){
    var toDatosComplementariosPredio = {};
    if(valch("#chkFlagEsConexionMasivaRP_Cat")){
        var idServicio1 = $("#txtIdServicioRP_Cat").val();
        switch (idServicio1){
            case TIPOSERVICIO.AGUA_DESAGUE:
                toDatosComplementariosPredio.flagConexionAgua = true;
                toDatosComplementariosPredio.flagConexionDesague = true;
                toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionRP_Cat").val();
                toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionRP_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionRP_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionRP_Cat").val();
                break;
            case TIPOSERVICIO.AGUA:
                var idProyectoCodesa = $("#txtIdCorrProyectoConexionFRP_Cat").val().trim();
                toDatosComplementariosPredio.flagConexionAgua = true;
                toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionRP_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionRP_Cat").val();
                toDatosComplementariosPredio.flagConexionDesague = false;                
                if(idProyectoCodesa !== null && idProyectoCodesa !== undefined && isNotVacio(idProyectoCodesa)){
                    toDatosComplementariosPredio.flagConexionDesague = true;                
                    toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionFRP_Cat").val();                
                    toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionFRP_Cat").val();
                }                
                break;
            case TIPOSERVICIO.DESAGUE:
                var idProyectoCoagua = $("#txtIdCorrProyectoConexionFRP_Cat").val().trim();
                toDatosComplementariosPredio.flagConexionDesague = true;
                toDatosComplementariosPredio.idOrigenCodesaFisicaT = $("#txtIdOrigenConexionRP_Cat").val();
                toDatosComplementariosPredio.idCorrProyectoCodesa = $("#txtIdCorrProyectoConexionRP_Cat").val();
                toDatosComplementariosPredio.flagConexionAgua = false;                
                if(idProyectoCoagua !== null && idProyectoCoagua !== undefined && isNotVacio(idProyectoCoagua)){
                    toDatosComplementariosPredio.flagConexionAgua = true;                
                    toDatosComplementariosPredio.idOrigenCoaguaFisicaT = $("#txtIdOrigenConexionFRP_Cat").val();                
                    toDatosComplementariosPredio.idCorrProyectoCoagua = $("#txtIdCorrProyectoConexionFRP_Cat").val();
                }
                break;
        }
    }
    return JSON.stringify(toDatosComplementariosPredio);
}

function habilitarComponenetesTitularPredioRP_Cat(){
    if($("#btnBuscarClienteRP_Cat").attr("value") !==null && $("#btnBuscarClienteRP_Cat").attr("value") !==undefined && $("#btnBuscarClienteRP_Cat").attr("value").trim()==="NUEVO"){
        adcoui("#btnBuscarClienteRP_Cat",true);
        $("#btnBuscarClienteRP_Cat").click();
        $("#txtDocRP_Cat").val("");
    }
}

function limpiarComponentesServicioFaltanteRP_Cat(){
    asignarValorAC("#txtIdCorrProyectoConexionFRP_Cat", "#txtDescCorrProyectoConexionFRP_Cat", '');
    asignarValorAC("#txtIdServicioFRP_Cat", "#txtDescServicioFRP_Cat", "");
    asignarValorAC("#txtIdOrigenConexionFRP_Cat", "#txtDescOrigenConexionFRP_Cat", "");
}