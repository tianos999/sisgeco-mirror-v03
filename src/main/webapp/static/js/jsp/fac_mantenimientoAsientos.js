/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var arrayComponentes_AsientosContables=[];
function inicializar_fac_mantenimientoAsiento(listaConceptos){
    initMA_Fac(listaConceptos);
    eventosMA_Fac();
}
function initMA_Fac(listaConceptos){
    $("#txtIdConceptoMA_Fac").focus();
    $("#btnRegistrarMA_Fac").button();
    $("#btnNuevoMA_Fac").button();
    $("#btnEditarMA_Fac").button();
    $("#btnLimpiarMA_Fac").button();
    $("#btnBuscarMA_Fac").button();
    estilizaBoton("#btnNuevoMA_Fac", BTN.NUEVO);
    estilizaBoton("#btnRegistrarMA_Fac", BTN.GUARDAR);
    estilizaBoton("#btnEditarMA_Fac", BTN.EDITAR);
    estilizaBoton("#btnLimpiarMA_Fac", BTN.NUEVO);
    estilizaBoton("#btnBuscarMA_Fac", BTN.BUSCAR);
    cargaDataAutoComp(listaConceptos, "#txtIdConceptoMA_Fac", "#txtDescConceptoMA_Fac", "#btnBuscarMA_Fac");
    saltoSiguienteCamposMA_Fac();
    setReadOnlyCamposMA_Fac(true);
    $("#txtIdConceptoMA_Fac").focus();
    $("#txtFacIdMomMA_Fac").val(MOMENTO.FACTURACION);
    $("#txtCobIdMomMA_Fac").val(MOMENTO.COBRANZA);
    $("#txtNotDebIdMomMA_Fac").val(MOMENTO.NOTA_DEBITO);
    $("#txtNotCreIdMomMA_Fac").val(MOMENTO.NOTA_CREDITO);
    $("#txtColIdMomMA_Fac").val(MOMENTO.COLATERAL);
    $("#txtConIdMomMA_Fac").val(MOMENTO.CONVENIO);
    $("#txtAntIdMomMA_Fac").val(MOMENTO.ANTICIPO);
    $("#txtDevIdMomMA_Fac").val(MOMENTO.DEVOLUCION);
    $("#txtFacElectronicaIdMomMA_Fac").val(MOMENTO.FACTURA_ELECTRONICA);
    $("#txtNotDebElectronicaIdMomMA_Fac").val(MOMENTO.NOTA_DEBIDO_ELECTRONICA);
    $("#txtNotCreElectronicaIdMomMA_Fac").val(MOMENTO.NOTA_CREDITO_ELECTRONICA);
    $("#txtBVElectronicaIdMomMA_Fac").val(MOMENTO.BOLETA_VENTA_ELECTRONICA);
    $("#txtFacPerAntIdMomMA_Fac").val(MOMENTO.FACTURACION_PER_ANT);
}
function eventosMA_Fac(){
    $("#btnNuevoMA_Fac").click(function(){
        limpiaCamposMA_Fac(true);
        setReadOnlyCamposMA_Fac(false);
        $("#txtIdConceptoMA_Fac").focus();
    });
    
    $("#btnLimpiarMA_Fac").click(function(){
        limpiaCamposMA_Fac(true);
        $("#txtIdConceptoMA_Fac").focus();
    });
    
    $("#btnBuscarMA_Fac").click(function(){
        completaValoresMA_Fac([0]);
        var mensaje = evaluarCamposVacios(arrayComponentes_AsientosContables);
        if($.trim(mensaje).length!=0){
            $("#mensajeMA_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");        
        }else{
            
            buscarConceptoAsientosMA_Fac();
        }
    })
    
    $("#btnEditarMA_Fac").click(function(){
        setReadOnlyCamposMA_Fac(false);
        $("#txtFacNroCueDebMA_Fac").focus();
        //adcoui("#btnRegistrarMA_Fac",true);
        enmascararCamposMA_Fac();
    });
    
    $("#btnRegistrarMA_Fac").click(function(){
        componentesDeArregloAUsar(0,48);
        var mensaje = evaluarCamposVacios(arrayComponentes_AsientosContables);
        if($.trim(mensaje).length!=0){
            $("#mensajeMA_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");        
        }else{
            $("#dialog-registrarConceptoAsientos").dialog("open");
        //;
        }
    });
    
    crearDialogMensajeConfirmacion("#dialog-registrarConceptoAsientos", null,function(){
        guardarConceptosAsientosMA_Fac();
    },null,"&#191; DESEA REGISTRAR EL ASIENTO ?");
}
function completaValoresMA_Fac(arrComponentes){
    arrayComponentes_AsientosContables=[];
    for(var i in arrComponentes){
        switch(arrComponentes[i]){
            case 0:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtIdConceptoMA_Fac",
                    "descripcion":"CONCEPTO"
                }]);
                break;
            case 1:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_FACTURACION"
                }]);
                break;
            case 2:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_FACTURACION"
                }]);
                break;
            case 3:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtCobNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_COBRANZA"
                }]);
                break;
            case 4:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtCobNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_COBRANZA"
                }]);
                break;
            case 5:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_NOTA_DEBITO"
                }]);
                break;
            case 6:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_NOTA_DEBITO"
                }]);
                break;
            case 7:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_NOTA_CREDITO"
                }]);
                break;
            case 8:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_NOTA_CREDITO"
                }]);
                break;
            case 9:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtColNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_COLATERAL"
                }]);
                break;
            case 10:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtColNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_COLATERAL"
                }]);
                break;
            case 11:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtConNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_CONVENIO"
                }]);
                break;
            case 12:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtConNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_CONVENIO"
                }]);
                break;
            case 13:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtAntNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_ANTICIPO"
                }]);
                break;
            case 14:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtAntNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_ANTICIPO"
                }]);
                break;
            case 15:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtDevNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_DEVOLUCION"
                }]);
                break;
            case 16:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtDevNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_DEVOLUCION"
                }]);
                break;
            case 17:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacElectronicaNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_FACTURA_ELECTRONICA"
                }]);
                break;
            case 18:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacElectronicaNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_FACTURA_ELECTRONICA"
                }]);
                break;
            case 19:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebElectronicaNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_NOTA_DEBITO_ELECTRONICA"
                }]);
                break;
            case 20:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebElectronicaNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_NOTA_DEBITO_ELECTRONICA"
                }]);
                break;
            case 21:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreElectronicaNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_NOTA_CREDITO_ELECTRONICA"
                }]);
                break;
            case 22:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreElectronicaNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_NOTA_CREDITO_ELECTRONICA"
                }]);
                break;
            case 23:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtBVElectronicaNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_BOLETA_VENTA_ELECTRONICA"
                }]);
                break;
            case 24:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtBVElectronicaNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_BOLETA_VENTA_ELECTRONICA"
                }]);
                break;
            case 25:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacPerAntNroCueDebMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_DEBE_FACTURACION_PER_ANT"
                }]);
                break;
            case 26:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacPerAntNroCueHabMA_Fac",
                    "descripcion":"NRO_DE_CUENTA_HABER_FACTURACION_PER_ANT"
                }]);
                break;
            case 27:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_FACTURACION"
                }]);
                break; 
            case 28:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_FACTURACION"
                }]);
                break; 
             case 29:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtCobRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_COBRANZA"
                }]);
                break;
            case 30:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtCobRecNroCueHabMA_Fac",
                    "descripcion":"REC_REC_NRO_DE_CUENTA_HABER_COBRANZA"
                }]);
                break;
            case 31:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_NOTA_DEBITO"
                }]);
                break;
            case 32:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_NOTA_DEBITO"
                }]);
                break;
            case 33:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_NOTA_CREDITO"
                }]);
                break;
            case 34:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_NOTA_CREDITO"
                }]);
                break;
            case 35:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtColRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_COLATERAL"
                }]);
                break;
            case 36:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtColRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_COLATERAL"
                }]);
                break;
            case 37:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtConRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_CONVENIO"
                }]);
                break;
            case 38:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtConRecNroCueHabMA_Fac ",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_CONVENIO"
                }]);
                break;
            case 39:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtAntRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_ANTICIPO"
                }]);
                break;
            case 40:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtAntRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_ANTICIPO"
                }]);
                break;
            case 41:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtDevRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_DEVOLUCION"
                }]);
                break;
            case 42:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtDevRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_DEVOLUCION"
                }]);
                break;
            case 43:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacElectronicaRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_FACTURA_ELECTRONICA"
                }]);
                break;
            case 44:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacElectronicaRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_FACTURA_ELECTRONICA"
                }]);
                break;
            case 45:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebElectronicaRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_NOTA_DEBITO_ELECTRONICA"
                }]);
                break;
            case 46:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebElectronicaRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_NOTA_DEBITO_ELECTRONICA"
                }]);
                break;
            case 47:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreElectronicaRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_NOTA_CREDITO_ELECTRONICA"
                }]);
                break;
            case 48:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreElectronicaRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_NOTA_CREDITO_ELECTRONICA"
                }]);
                break;
            case 49:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtBVElectronicaRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_BOLETA_VENTA_ELECTRONICA"
                }]);
                break;
            case 50:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtBVElectronicaRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_BOLETA_VENTA_ELECTRONICA"
                }]);
                break;
            case 51:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacPerAntRecNroCueDebMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_DEBE_FACTURACION_PER_ANT"
                }]);
                break;
            case 52:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacPerAntRecNroCueHabMA_Fac",
                    "descripcion":"REC_NRO_DE_CUENTA_HABER_FACTURACION_PER_ANT"
                }]);
                break;
            case 53:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_FAC"
                }]);
                break;
            case 54:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtCobIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_COB"
                }]);
                break;
            case 55:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_NOT_DEB"
                }]);
                break;
            case 56:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_NOT_CRE"
                }]);
                break;
            case 57:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtColIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_COL"
                }]);
                break;
            case 58:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtConIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_CON"
                }]);
                break;
            case 59:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtAntIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_ANT"
                }]);
                break;
            case 60:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtDevIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_DEV"
                }]);
                break;
            case 61:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacElectronicaIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_FACT_ELECT"
                }]);
                break;
            case 62:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotDebElectronicaIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_ND_ELECT"
                }]);
                break;
            case 63:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtNotCreElectronicaIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_NC_ELECT"
                }]);
                break;
            case 64:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtBVElectronicaIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_BV_ELECT"
                }]);
                break;
            case 65:
                arrayComponentes_AsientosContables=arrayComponentes_AsientosContables.concat([{
                    "id":"#txtFacPerAntIdMomMA_Fac",
                    "descripcion":"ID_MOMENTO_FACTURACION_PER_ANT"
                }]);
                break;
        }
    }
}
function buscarConceptoAsientosMA_Fac(){
    ajaxGeneral("buscarConceptosAsientos.htm", {
        idConcepto:$("#txtIdConceptoMA_Fac").val()
    }, 
    function(){
        limpiaCamposMA_Fac(false);
        $("#btnBuscarMA_Fac").attr("disabled",true);
        $("#btnNuevoMA_Fac").attr("disabled",true);
        $("#btnRegistrarMA_Fac").attr("disabled",true);
        $("#btnLimpiarMA_Fac").attr("disabled",true);
        $("#btnEditarMA_Fac").attr("disabled",true);
        $("#mensajeMA_Fac").html("<span class='lbinfo'>BUSCANDO CONCEPTOS CON ASIENTOS...</span>");
    }, 
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datat){
                $("#mensajeMA_Fac").html("<span class='lbinfo'>"+mensaje+"</span>");
                var mydata= JSON.parse(datat);
                componentesDeArregloAUsar(1,65);
                var cont=0;
                var k = 0,z=13;
                for(var j=52;j<arrayComponentes_AsientosContables.length;j++){
                    cont=2*k;
                    c=z*2;
                    for(var i in mydata){
                        if($(arrayComponentes_AsientosContables[j].id).val()==mydata[i].id_momento){
                            $(arrayComponentes_AsientosContables[cont].id).val(mydata[i].nro_cuenta_debe);
                            $(arrayComponentes_AsientosContables[cont+1].id).val(mydata[i].nro_cuenta_haber);
                            $(arrayComponentes_AsientosContables[c].id).val(mydata[i].rec_nro_cuenta_debe);
                            $(arrayComponentes_AsientosContables[c+1].id).val(mydata[i].rec_nro_cuenta_haber);
                            $(arrayComponentes_AsientosContables[j].id).val(mydata[i].id_momento);
                        }   
                    }
                    k++;
                    z++;
                }
                
            //$("#btnEditarMA_Fac").attr("disabled",true);
            }, 
            function(mensaje){
                $("#mensajeMA_Fac").html("<span class='lbinfo'>"+mensaje+"</span>");
            }, 
            function(mensaje){
                $("#mensajeMA_Fac").html(mensaje);
            }, true
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeMA_Fac").html(errorThrow);
    }, 
    function(){
        $("#btnBuscarMA_Fac").attr("disabled",false);
        $("#btnNuevoMA_Fac").attr("disabled",false);
        $("#btnRegistrarMA_Fac").attr("disabled",false);
        $("#btnLimpiarMA_Fac").attr("disabled",false);
        $("#btnEditarMA_Fac").attr("disabled",false);
        $("#txtIdConceptoMA_Fac").focus();
        setReadOnlyCamposMA_Fac(true);
    }
    );
}
function guardarConceptosAsientosMA_Fac(){
    var dataPost=cargarDataMA_Fac();
  // /* 
    ajaxGeneral("guardarConceptosAsientos.htm",{
        data:JSON.stringify(dataPost)
    },
    function(){
        //        $("#btnRegistrarMA_Fac").attr("disabled",true);
        //        $("#btnBuscarMA_Fac").attr("disabled",true);
        //        $("#btnEditarMA_Fac").attr("disabled",true);
        //        $("#btnLimpiarMA_Fac").attr("disabled",true);
        $("#mensajeMA_Fac").html("<span class='lbinfo'>REGISTRANDO CONCEPTOS CON ASIENTOS...</span>");
    }, 
    function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, datat){
                $("#mensajeMA_Fac").html("<span class='lbinfo'>"+mensaje+"</span>");
            }, 
            function(mensaje){
                $("#mensajeMA_Fac").html("<span class='lbinfo'>"+mensaje+"</span>");
            }, 
            function(mensaje){
                $("#mensajeMA_Fac").html(mensaje);
            }, true
            );
    }, 
    function(a,b,errorThrow){
        $("#mensajeMA_Fac").html(errorThrow);
    }, 
    function(){}
        );
  //      */
}
function limpiaCamposMA_Fac(limpiaIdDes){
    var ini=limpiaIdDes?0:1;
    if(limpiaIdDes)$("#txtDescConceptoMA_Fac").val("");
    componentesDeArregloAUsar(ini,52);
    for(var i in arrayComponentes_AsientosContables)
        $(arrayComponentes_AsientosContables[i].id).val("");
  
//    if(limpiaIdDes){
//        $("#txtIdConceptoMA_Fac").val("");
//        $("#txtDescConceptoMA_Fac").val("");
//    }
//    $("#txtFacNroCueDebMA_Fac").val("");
//    $("#txtFacNroCueHabMA_Fac").val("");
//    $("#txtCobNroCueDebMA_Fac").val("");
//    $("#txtCobNroCueHabMA_Fac").val("");
//    $("#txtNotDebNroCueDebMA_Fac").val("");
//    $("#txtNotDebNroCueHabMA_Fac").val("");
//    $("#txtNotCreNroCueDebMA_Fac").val("");
//    $("#txtNotCreNroCueHabMA_Fac").val("");
//    $("#txtColNroCueDebMA_Fac").val("");
//    $("#txtColNroCueHabMA_Fac").val("");
//    $("#txtConNroCueDebMA_Fac").val("");
//    $("#txtConNroCueHabMA_Fac").val("");
//    $("#txtAntNroCueDebMA_Fac").val("");
//    $("#txtAntNroCueHabMA_Fac").val("");
//    $("#txtDevNroCueDebMA_Fac").val("");
//    $("#txtDevNroCueHabMA_Fac").val("");
//    $("#txtIdConceptoMA_Fac").focus();
}
function setReadOnlyCamposMA_Fac(b){
    componentesDeArregloAUsar(1,52);
    for(var i in arrayComponentes_AsientosContables)
        $(arrayComponentes_AsientosContables[i].id).attr("readonly",b);      
//    $("#txtFacNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtFacNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtFacNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtCobNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtCobNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtNotDebNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtNotDebNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtNotCreNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtNotCreNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtColNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtColNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtConNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtConNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtAntNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtAntNroCueHabMA_Fac").attr("readonly",b);
//    $("#txtDevNroCueDebMA_Fac").attr("readonly",b);
//    $("#txtDevNroCueHabMA_Fac").attr("readonly",b);
}
function cargarDataMA_Fac(){
    componentesDeArregloAUsar(1,65);
    var data=[];
    var cont=0,j=13;
    for(var i=0;i<13; i++){
        cont=2*i;
        c=j*2;
        var registro={};
        registro.idConcepto=$("#txtIdConceptoMA_Fac").val();
        registro.idMomento=$(arrayComponentes_AsientosContables[52+i].id).val();
        registro.nroCuentaDebe=$(arrayComponentes_AsientosContables[cont].id).val();
        registro.nroCuentaHaber=$(arrayComponentes_AsientosContables[cont+1].id).val();
        registro.recNroCuentaDebe=$(arrayComponentes_AsientosContables[c].id).val();
        registro.recNroCuentaHaber=$(arrayComponentes_AsientosContables[c+1].id).val();
        data.push(registro);
        j++;
    }
    return data;
}
function componentesDeArregloAUsar(indiceIni, IndiceFin){
    var arregloCajas =[];
    for(var j=indiceIni; j<=IndiceFin;j++) arregloCajas[j-1]=j;
    completaValoresMA_Fac(arregloCajas);
}
function enmascararCamposMA_Fac(){
    componentesDeArregloAUsar(1,52);
    for(var i in arrayComponentes_AsientosContables){
        $(arrayComponentes_AsientosContables[i].id).mask("9999999999");
    } 
}
function saltoSiguienteCamposMA_Fac(){
    componentesDeArregloAUsar(1,52);
    for(var i in arrayComponentes_AsientosContables){
        if(i!=arrayComponentes_AsientosContables.length-1)
            saltoSiguiente(arrayComponentes_AsientosContables[i].id,arrayComponentes_AsientosContables[parseInt(i)+1].id);
        else saltoSiguiente(arrayComponentes_AsientosContables[arrayComponentes_AsientosContables.length-1].id,"#btnRegistrarMA_Fac");
    }
    saltoSiguiente("#btnRegistrarMA_Fac","#btnEditarMA_Fac");
    saltoSiguiente("#btnEditarMA_Fac","#btnLimpiarMA_Fac");
    
}