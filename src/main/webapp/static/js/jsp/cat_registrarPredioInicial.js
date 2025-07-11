/* 
 * @autor pk
 */
function inicializar_cat_registrarPredioInicial(listaProvinciasRegSum,usuarioProvincia,usuarioDistrito,usuarioZonal){
    $("#btnSiguienteRPI_Cat").button();
    estilizaBoton("#btnSiguienteRPI_Cat", BTN.SIGUIENTE);
    saltoSiguiente("#txtNumFactRPI_Cat", "#btnSiguienteRPI_Cat", "num");
    ejecutarAccionEnterComponente("#btnSiguienteRPI_Cat", function(){
        $("#btnSiguienteRPI_Cat").click();
    });    
    verificarCambiosAC("#txtIdProvinciaRPI_Cat", ["#txtIdDistritoRPI_Cat", "#txtDescProvinciaRPI_Cat", "#txtDescDistritoRPI_Cat"]);
    verificarCambiosAC("#txtIdDistritoRPI_Cat", ["#txtDescDistritoRPI_Cat"]);
    $("#btnSiguienteRPI_Cat").click(function(){        
        if($("#rdoPFRPI_Cat").is(":checked")){
            var nf = $("#txtNumFactRPI_Cat").val();
            if(nf.length==0){
                $("#mensajeRPI_Cat").html(" <span class='lbFracaso'>EL CAMPO NUMERO DE FACTIBILIDAD EST&Aacute; VAC&Iacute;O</span>");
                $("#txtNumFactRPI_Cat").val("");
                $("#txtNumFactRPI_Cat").focus();
                return;        
            }   
            if(!isNumeric(nf)){
                $("#mensajeRPI_Cat").html(" <span class='lbFracaso'>EL CAMPO NUMERO DE FACTIBILIDAD DEBE SER UN NUMERO</span>");
                $("#txtNumFactRPI_Cat").val("");
                $("#txtNumFactRPI_Cat").focus();
                return ;
            }
            var exito=false;
            
            ajaxGeneral("obtenerInfoPredioFromFactibilidad.htm", 
            {
                numFactibilidad:nf
            }, 
            function(){
                $("#mensajeRPI_Cat").html("<span class='lbinfo'>BUSCANDO PREDIO DESDE NUMERO DE FACTIBILIDAD...</span>");
                $("#btnSiguienteRPI_Cat").button("option","disabled",true);
            }, 
            function(datar){
                ejecutarSuccessDefault(datar, 
                    function(mensaje, datare){
                        var data= JSON.parse(datare);
                        var numPredios = data.numPredios;                            
                        if(parseInt(numPredios)==0){ 
                            exito=true;
                            $("#mensajeRPI_Cat").html(mensaje+"<span class='lbinfo2'>, UD. SERA REDIRIGIDO PARA REGISTRAR EL PREDIO </span>");
                            setTimeout(function(){
                                cargaDinamicoComercial($("#txtHFlujoRPI_Cat").val(), "accionRegistrarPredioDesdeFactibilidad", "#divPadreRPI_Cat",{
                                    numFactibilidad:nf
                                });
                            },T_SMALL);
                        }else{
                            exito=false;
                            $("#mensajeRPI_Cat").html("<span class='lbFracaso'>EL NUMERO DE FACTIBILIDAD YA TIENE ASIGNADO UN PREDIO </span>");                                
                        }                            
                    }, 
                    function(mensaje){
                        $("#mensajeRPI_Cat").html(mensaje);
                    },
                    function(mensaje){
                        $("#mensajeRPI_Cat").html(mensaje);
                    }
                    );
            }, 
            function(a,b,errorThrow){
                $("#mensajeRPI_Cat").html(errorThrow);
            }, 
            function(){
                $("#txtNumFactRPI_Cat").focus();
                $("#btnSiguienteRPI_Cat").button("option","disabled",exito);
            }
            );
        }else{
            var prueba = [{
                id:"#txtIdProvinciaRPI_Cat",
                descripcion:"PROVINCIA"
            },{
                id:"#txtIdDistritoRPI_Cat",
                descripcion:"DISTRITO"
            }];                    
            var mensaje = evaluarCamposVacios(prueba);
            if($.trim(mensaje).length!=0){
                $("#mensajeRPI_Cat").html(" <span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
                $("#txtIdProvinciaRPI_Cat").focus();
                return;
            }else{            
                cargaDinamicoComercial($("#txtHFlujoRPI_Cat").val(), "accionRegistrarPredio", "#divPadreRPI_Cat", {
                    id_provincia: $("#txtIdProvinciaRPI_Cat").val(), 
                    provincia:$("#txtDescProvinciaRPI_Cat").val(), 
                    id_distrito:$("#txtIdDistritoRPI_Cat").val(), 
                    distrito:$("#txtDescDistritoRPI_Cat").val()
                });            
            }
        }             
    });

    $("#rdoPFRPI_Cat").click(function(){        
        $("#mensajeRPI_Cat").html("<span class='lbinfo'>INGRESE NUMERO DE FACTIBILIDAD</span>");
        $("#divNPRPI_Cat").hide(100, function(){
            $("#divPFRPI_Cat").fadeIn(100);
            $("#txtNumFactRPI_Cat").focus();
        });
    });
    $("#rdoNPRPI_Cat").click(function(){
        $("#mensajeRPI_Cat").html("<span class='lbinfo'>INGRESE PROVINCIA Y DISTRITO</span>");
        $("#divPFRPI_Cat").hide(100, function(){
            $("#divNPRPI_Cat").fadeIn(100);
            //            $("#txtIdProvinciaRPI_Cat").focus();
            
            var dataAutoSeleccionaProvinciaDistrito = {
                listaProvincias:listaProvinciasRegSum,
                usuarioProvincia:usuarioProvincia,
                usuarioDistrito: usuarioDistrito,
                idCompProvincia : "#txtIdProvinciaRPI_Cat",
                descCompProvincia : "#txtDescProvinciaRPI_Cat",
                idCompDistrito : "#txtIdDistritoRPI_Cat",
                descCompDistrito : "#txtDescDistritoRPI_Cat",
                idCompSiguiente : "#btnSiguienteRPI_Cat",
                clickIguales : true
            };
            autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

        });               
        
    }); 
}
function after_ready_cat_registrarPredioInicial(){
    $("#txtNumFactRPI_Cat").focus();
    $("#divNPRPI_Cat").hide();
}

