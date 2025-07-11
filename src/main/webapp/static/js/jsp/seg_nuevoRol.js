/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function iniciaNvoRol(){
    $("#btnGuarda_IRR").button();
    $("#btnRegresar_IRR").button();
    estilizaBoton("#btnGuarda_IRR",BTN.GUARDAR);
    estilizaBoton("#btnRegresar_IRR",BTN.ATRAS_REGRESAR);
    
    creaComponentes();
    obtieneListaStmas_IRR();
    saltoSiguiente("#txtIdStma_IRR","#txtIdRolPadre_IRR");
    saltoSiguiente("#txtIdRolPadre_IRR","#txtNomRol_IRR");
    saltoSiguiente("#txtNomRol_IRR","#txtNomSpr_IRR");
    saltoSiguiente("#txtNomSpr_IRR","#btnGuarda_IRR");
    

}

function after_ready_cat_iniciaNvoRol(numStma,numRolPadre, desRolPadre){
            
    crearDialogMensajeConfirmacion("#dialog-Guardar_IRR", null,
        function(){
            registraNvoRol();
        },
        null,'\u00BFDESEA GUARDAR ESTE REGISTRO?');
    
    if(numStma!="" && numRolPadre!="-1"){
        $("#txtIdRolPadre_IRR").val(numRolPadre);
        $("#txtNomRolPadre_IRR").val(desRolPadre)
    }
    
    $("#txtIdStma_IRR").focus();
}

function creaComponentes()
{      
    $("#btnGuarda_IRR").click(function(){
        evaluarFormRegistroIRO_SEG();
    })
    
    $("#btnRegresar_IRR").click(function(){
        regresaAdminRol();
    })
}

function  evaluarFormRegistroIRO_SEG(){
    var evaluacion = evaluarPaginaIRR();
    if(evaluacion.length>0){
        setMensaje("#mensaje_IRR",evaluacion, 3 );
        return;
    }
    $( "#dialog-Guardar_IRR").dialog('open');
}
function evaluarPaginaIRR(){
    var mensajeRol;
    var dataRol=[{
        id:"#txtIdStma_IRR",
        descripcion:"CODIGO_SISTEMA"
    },{
        id:"#txtNomRol_IRR",
        descripcion:"DESCRIPCION_ROL"
    },{
        id:"#txtNomSpr_IRR",
        descripcion:"NOMBRE_SPRING"
    }
    ];
    mensajeRol = evaluarCamposVacios(dataRol);
    
    if($.trim(mensajeRol).length !==0){          
        return "CAMPOS FALTANTES EN REGISTRO DE ROL: "+mensajeRol;
    }
    return "";
    
}
function regresaAdminRol(){
    cargaDinamicoComercial($("#idFlujo_nvoRol").val(),"regresa", $("#div_Det_Tabla"));
}

function registraNvoRol(){
    
    var data;
    var url;
    data = new Object();
    
    url = $.trim($("#txtNroRol_IRR").val()).length<=0 ? "registraRol.htm":"actualizaRol.htm";
    data.numRol =$("#txtNroRol_IRR").val();
    data.numStma=$("#txtIdStma_IRR").val();
    data.descripcion=$("#txtNomRol_IRR").val().toUpperCase();
    data.nombreSpring=$("#txtNomSpr_IRR").val().toUpperCase();
    if ($.trim($("#txtIdRolPadre_IRR").val()).length==0){
        data.rolPadre =-1;
    }
    else{
        data.rolPadre=$("#txtIdRolPadre_IRR").val();
    }
    
    ajaxGeneral(url, data, function(){
        adcoui("#btnGuarda_IRR",false);
        setMensaje("#mensaje_IRR", "Registrando...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar,function(mensaje,data){
            setMensaje("#mensaje_IRR",mensaje,2);
            $("#txtNroRol_IRR").val(data);
            adcoui("#btnGuarda_IRR", true);
        },function(mensaje){
            setMensaje("#mensaje_IRR",mensaje,3);
            
        },function(mensaje){
            setMensaje("#mensaje_IRR",mensaje,4);
            adcoui("#btnGuarda_IRR", true);
        });
    },function(a,b, mensaje){
        setMensaje("#mensaje_IRR", mensaje, 1);
        adcoui("#btnGuarda_IRR", true);
    } , function(){} )    
}


function obtieneListaStmas_IRR(){
    ajaxGeneral("listaSistemas.htm", null, function(){
        setMensaje("#mensaje_IRR", "OBTENIENDO LISTA DE SISTEMAS...", 1)
        adcoui($("#btnGuardar_IRR"),false);
    }, function(datar){
        ejecutarSuccessDefault(datar,function(mensaje,data){
            var dataJson = JSON.parse(data);
            if ($.trim($("#txtNroRol_IRR")).length>0){
                setMensaje("#mensaje_IRR", "MODIFIQUE LOS DATOS PARA ACTUALIZAR ROL", 1);        
            }
            else{
                setMensaje("#mensaje_IRR", "INGRESE LOS DATOS PARA REGISTRAR NUEVO ROL", 1);        
            }                      
            cargaDataAutoComp(dataJson, "#txtIdStma_IRR", "#txtNomStma_IRR","#btnGuarda_ADR",obtieneRolesxStma,1,null,function(){
                obtieneListaStmas_IRR();
            });
        },function(mensaje){
            adcoui("#btnGuarda_IRR", false);
            setMensaje("#mensaje_IRR",mensaje,3);
        },function(mensaje){
            setMensaje("#mensaje_IRR",mensaje,4);
        });
    },function(a,b, mensaje){
        setMensaje("#mensaje_IRR", mensaje, 1);
        adcoui("#btnGuarda_IRR", true);
    } , function(){
        obtieneRolesxStma();
    } ,true);
}

    
function obtieneRolesxStma(){
    
    if( $.trim($("#txtIdStma_IRR").val()).length>0)
    {
        var data={
            idSistema:$("#txtIdStma_IRR").val()
        }
        ajaxGeneral("listaRolesxStma.htm", data, function(){}, function(datar){
            ejecutarSuccessDefault(datar, function(mensaje,data){
                var dataJSON= JSON.parse(data);
                adco("#txtIdRolPadre_IRR",true);
                cargaDataAutoComp(dataJSON,"#txtIdRolPadre_IRR","#txtNomRolPadre_IRR", "#txtNomRol_IRR",null,1,null,function(){obtieneRolesxStma()});
            },adco("#txtIdRolPadre_IRR",false));
        }, function(a,b, mensaje){
            setMensaje("#mensaje_IRR", mensaje, 1);
        }, function(){})
    }
}


