/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
var mensajeMTbCD_Fac  = "#mensajeMTbCD_Fac";
var habilitadoMTbCD_Fac = false;
function inicia_fac_mantenimientoTbConceptos(tabla, pie){
    $("#btnNuevoConceptoMTbC_Fac").button();
    estilizaBoton("#btnNuevoConceptoMTbC_Fac",BTN.NUEVO);
    crearTablaMTbC_Fac(tabla,pie);
    $("#btnNuevoConceptoMTbC_Fac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoMTbC_Fac").val(), "accionRegistrarConcepto", "#divPadreMTbC_Fac", {});
    });
}

function inicia_fac_mantenimientoTbConceptosDetalle(nuevo, habilitado){
    $("#btnRegresarMTbCD_Fac").button();
    estilizaBoton("#btnRegresarMTbCD_Fac",BTN.ATRAS_REGRESAR);
    $("#btnHabilitarMTbCD_Fac").button();
    estilizaBoton("#btnHabilitarMTbCD_Fac",BTN.EDITAR);
    $("#btnGuardarMTbCD_Fac").button();
    estilizaBoton("#btnGuardarMTbCD_Fac",BTN.GUARDAR);
    $("#btnRegresarMTbCD_Fac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoMTbCD_Fac").val(), "accionRegresar", "#divPadreMTbC_Fac", {});
    });
    habilitadoMTbCD_Fac = habilitado;
    saltoSiguiente("#txtDescMTbCD_Fac", "#txtMontoMTbCD_Fac");
    saltoSiguiente("#txtMontoMTbCD_Fac", "#chkImponibleMTbCD_Fac", 'num',2, null, true);
    saltoSiguiente("#chkImponibleMTbCD_Fac", "#chkMontoDepMTbCD_Fac");
    saltoSiguiente("#chkMontoDepMTbCD_Fac", "#chkLiquidableMTbCD_Fac");
    saltoSiguiente("#chkLiquidableMTbCD_Fac", "#btnGuardarMTbCD_Fac");
        
    limitarCajaTexto("#txtDescMTbCD_Fac",100);    
    
    crearDialogMensajeConfirmacion("#dialog-guardarMTbCD_Fac", null,
        function(){
            guardarConceptoMTbCD_Fac(nuevo);
        },
        null,'\u00BFDESEA GUARDAR EL CONCEPTO?');        
    crearDialogMensajeConfirmacion("#dialog-habilitarMTbCD_Fac",function(){
        if(habilitadoMTbCD_Fac!==true){
            $("#mensajeDivhabilitarMTbCD_Fac").html("<strong>\u00BFDESEA HABILITAR EL CONCEPTO?</strong>");
        }else{
            $("#mensajeDivhabilitarMTbCD_Fac").html("<strong>\u00BFDESEA DESHABILITAR EL CONCEPTO?</strong>");
        }        
    },
    function(){
        habilitarConceptoMTbCD_Fac(nuevo, habilitadoMTbCD_Fac);
    },
    null,null);    
    
    $("#chkImponibleMTbCD_Fac").change(function(){
        var chk = $("#chkImponibleMTbCD_Fac").is(":checked");        
        if(chk===true){
            $("#lblImponibleMTbCD_Fac").html("SI");
        }else{            
            $("#lblImponibleMTbCD_Fac").html("NO");
        }
    }
    );
    $("#chkMontoDepMTbCD_Fac").change(function(){
        var chk = $("#chkMontoDepMTbCD_Fac").is(":checked");
        if(chk===true){
            $("#lblMontoDepMTbCD_Fac").html("SI");
        }else{            
            $("#lblMontoDepMTbCD_Fac").html("NO");
        }
    });
    $("#chkLiquidableMTbCD_Fac").change(function(){
        var chk = $("#chkLiquidableMTbCD_Fac").is(":checked");
        if(chk===true){
            $("#lblLiquidableMTbCD_Fac").html("SI");
        }else{            
            $("#lblLiquidableMTbCD_Fac").html("NO");
        }
    });
    
    if(nuevo===true){
        adcoui("#btnHabilitarMTbCD_Fac", false);
        $("#btnHabilitarMTbCD_Fac").unbind();
    }else{
        $("#btnHabilitarMTbCD_Fac").click(function(){
            setMensaje(mensajeMTbCD_Fac, "",3);
            $("#dialog-habilitarMTbCD_Fac").dialog('open');    
        });           
    }
    
    if(habilitado!==true){
        adcoui("#btnGuardarMTbCD_Fac", false);
        $("#btnGuardarMTbCD_Fac").unbind();
    }else{
        $("#btnGuardarMTbCD_Fac").click(function(){
            setMensaje(mensajeMTbCD_Fac, "",3);
            var cad = [{
                id:"#txtDescMTbCD_Fac", 
                descripcion:"Descripcion"
            },{
                id:"#txtMontoMTbCD_Fac", 
                descripcion:"Monto"
            }];
    
            var eval = evaluarCamposVacios(cad);    
            if(eval.length!=0){
                setMensaje(mensajeMTbCD_Fac, "CAMPOS FALTANTES: " +eval,3);
                $("#txtDescMTbCD_Fac").focus();
                return;
            }
            $("#dialog-guardarMTbCD_Fac").dialog('open');     
        });           
    }        
    
    $("#txtDescMTbCD_Fac").focus();
}
  
function habilitarConceptoMTbCD_Fac(nuevo , habilitado){    
    var exito = false;
    ajaxGeneral("habilitarConcepto.htm", {                
        idConcepto:$("#txtIdConceptoMTbCD_Fac").val(),
        habilitar:!habilitado
    }, 
    function(){
        adcoui("#btnGuardarMTbCD_Fac", false);
        adcoui("#btnHabilitarMTbCD_Fac", false);
        adcoui("#btnRegresarMTbCD_Fac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;            
            $("#txtIdConceptoMTbCD_Fac").val(data);
            setMensaje(mensajeMTbCD_Fac, mensaje, 0); 
            setTimeout(function(){
                $("#btnRegresarMTbCD_Fac").click();
                }, T_NORMAL);
        }, function(mensaje){
            setMensaje(mensajeMTbCD_Fac, mensaje, 0);
        },  function(mensaje){
            setMensaje(mensajeMTbCD_Fac, mensaje, 0);
        });
    }, function(a,b,errorThrow){
        setMensaje(mensajeMTbCD_Fac, errorThrow, 0);
    }, function(){ 
        adcoui("#btnGuardarMTbCD_Fac", !exito);
        if(nuevo !== true){
            adcoui("#btnHabilitarMTbCD_Fac", !exito);
        }
        adcoui("#btnRegresarMTbCD_Fac", true);
    }
    );
}

function guardarConceptoMTbCD_Fac(nuevo){    
    var dataPost = {                
        idConcepto:$("#txtIdConceptoMTbCD_Fac").val(),
        descripcion:$("#txtDescMTbCD_Fac").val(),
        monto:$("#txtMontoMTbCD_Fac").val(),
        imponible:$("#chkImponibleMTbCD_Fac").is(":checked"),
        montoDep:$("#chkMontoDepMTbCD_Fac").is(":checked"),
        liquidable:$("#chkLiquidableMTbCD_Fac").is(":checked")
    };
    
    ajaxGeneral("guardarConcepto.htm", dataPost, 
        function(){
            adcoui("#btnGuardarMTbCD_Fac", false);
            adcoui("#btnHabilitarMTbCD_Fac", false);
            adcoui("#btnRegresarMTbCD_Fac", false);
        }, function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){
                $("#txtIdConceptoMTbCD_Fac").val(data);
                //var link="<a><input type='button' class='txtLabel' onclick=\"crearTabNuevo('accionMantenimientoAsientos','MANT. DE ASIENTOS');return false;\" value='AQUI'></a>";
                var link="<a><label class='btnLink' onclick=\"crearTabNuevo('accionMantenimientoAsientos','MANT. DE ASIENTOS');return false;\" >Aqui</label></a>"
                mensaje=mensaje+"AGREGAR ASIENTOS "+ link;
                
                
                setMensaje(mensajeMTbCD_Fac, mensaje, 2);
                
            }, function(mensaje){
                setMensaje(mensajeMTbCD_Fac, mensaje, 0);
            },  function(mensaje){
                setMensaje(mensajeMTbCD_Fac, mensaje, 0);
            });
        }, function(a,b,errorThrow){
            setMensaje(mensajeMTbCD_Fac, errorThrow, 0);
        }, function(exito){ 
            adcoui("#btnGuardarMTbCD_Fac", !exito);
            if(nuevo !== true){
                adcoui("#btnHabilitarMTbCD_Fac", !exito);
            }
            adcoui("#btnRegresarMTbCD_Fac", true);
        }
        );
}

function editarConceptoMTbC_Fac(idConcepto){
    cargaDinamicoComercial($("#txtHFlujoMTbC_Fac").val(), "accionEditarConcepto", "#divPadreMTbC_Fac", {
        idConcepto:idConcepto
    });
}

function registrarConceptoMTbC_Fac(){
    cargaDinamicoComercial($("#txtHFlujoMTbC_Fac").val(), "accionRegistrarConcepto", "#divPadreMTbC_Fac", {});
}

function crearTablaMTbC_Fac(tabla, pie){    
    var c = ['N\u00B0 Concepto','N\u00B0 Concepto','Descripcion','Imponible','Monto Depend','Liquidable', 'Habilitado'];
    var cm =[ {
        name:'id',
        index:'id',
        width:2,
        align:'center', 
        hidden:true, 
        search:false
    },{
        name:'acc',
        index:'acc',
        width:2,
        align:'center'
    },{
        name:'descripcion',
        index:'descripcion',
        width:6,
        align:'left'
    },{
        name:'imponible',
        index:'imponible',
        width:2,
        align:'center',
        search:false
    },{
        name:'montoDep',
        index:'montoDep',
        width:2, 
        align:'center',
        search:false
    },{
        name:'liquidable', 
        index:'liquidable',
        width:2,
        align:'center', 
        search:false
    },{
        name:'habilitado', 
        index:'habilitado',
        width:2,
        align:'center', 
        search:false
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:600,
        caption: 'Conceptos',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 15, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        
        hidegrid: false,
        sortname:'acc',        
        pager: pie
    });
    $.addFuncBuscar(tabla);           
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();    
    $.addBtnImprimir(tabla);
}