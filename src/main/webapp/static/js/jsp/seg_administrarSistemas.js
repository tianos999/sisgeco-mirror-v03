/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */


function inicia_adm_administrarSistemas(){
    $("#btnGuardar_IST").button();
    $("#btnActualizar_IST").button();
    $("#btnSalir_IST").button();
    adco("#txtIdSistemaPadre_IST",false);
    $("#btnGuardar_IST").show();
    $("#btnActualizar_IST").hide();
    estilizaBoton("#btnGuardar_IST", BTN.GUARDAR);
    estilizaBoton("#btnActualizar_IST" ,BTN.GUARDAR);
    estilizaBoton("#btnSalir_IST", BTN.CANCELAR);
    saltoSiguiente("#txtNroSistema_IST", "#txtNomSistema_IST",null,null,buscaStma);
    saltoSiguiente("#txtNomSistema_IST", "#chkSubsistema");
    saltoSiguiente("#chkSubsistema", "#txtIdSistemaPadre_IST");
    saltoSiguiente("#txtIdSistemaPadre_IST", "#btnGuardar_IST");
    crearComponentesIST();          
    $("#txtNroSistema_IST").focus();
      
}

function after_ready_adm_administrarSistemas(){
    
    adco("#txtIdSistemaPadre_IST",false);  
    obtieneListaStmas();
    $("#btnGuardar_IST").click(function(){
        $( "#dialog-Guardar_IST" ).dialog('open');
    });
  
    $("#btnActualizar_IST").click(function(){
        $( "#dialog-Guardar_IST" ).dialog('open');
    });
    $("#btnSalir_IST").click(function(){
        cerrarPestania();
    });

    
    $("#chkSubsistema").click(function(){
        if ($("#chkSubsistema").is(':checked') == true) {
            adco("#txtIdSistemaPadre_IST",true);        
        }
        else {
            $("#txtNomSistemaPadre_IST").val("");
            $("#txtIdSistemaPadre_IST").val("");
            adco("#txtIdSistemaPadre_IST",false);
            
        }
    })
    
    
}


function crearComponentesIST(){
    
    crearDialogMensajeConfirmacion("#dialog-Guardar_IST", null,
        function(){
            verificaDatos(); // verifica para registrar
        },
        null,'\u00BFDESEA GUARDAR ESTE REGISTRO?');
}

function verificaDatos(){
    if (dataStmaOK()){
        var data;
        data = new Object();
        data.codigo=$("#txtNroSistema_IST").val();
        data.nombre=$("#txtNomSistema_IST").val().toUpperCase();
        data.stmaPadre=stmaPadre;
        ajaxGeneral("actualizarSistemas.htm", data, function(){
            $("#mensaje_IST").html("<span class='lbinfo'>GUARDANDO...</span>");
             
            adcoui($("#btnGuardar_IST"),false);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                setMensaje("#mensaje_IST", mensaje, 2); 
                if(data=="1"){
                    $("#btnGuardar_IST").hide();
                    $("#btnActualizar_IST").show();
                    setMensaje("#mensaje_IST", "Sistema ha sido actualizado correctamente", 2);

                }
                
                adcoui($("#btnGuardar_IST"),true);
                $("#txtNroSistema_IST").focus();
                obtieneListaStmas();
            }, function(mensaje){
                setMensaje("#mensaje_IST", mensaje, 3);
                adcoui("#btnGuardar_IST", true);
            }, function(mensaje){
                setMensaje("#mensaje_IST", mensaje, 4);
                adcoui("#btnGuardar_IST", true);
            });
        },  function(a,b, mensaje){
            setMensaje("#mensaje_IST", mensaje, 1);
            adcoui("#btnGuardar_IST", true);
        },  function(){        
            });
    }
    else{
        setMensaje("#mensaje_IST","Faltan Datos", 3);
    }

}


function dataStmaOK(){
    var flag = true;
    
    if ($.trim($("#txtNroSistema_IST").val()).length==0){
     
        flag=false;    
    }
    if ($.trim($("#txtNomSistema_IST").val()).length==0){
        flag = false;
    }
    
    if ($("#chkSubsistema").is(':checked') == true ){
        if ($.trim($("#txtIdSistemaPadre_IST").val()).length==0){
            flag = false;
        }   
        else{
            stmaPadre= $("#txtIdSistemaPadre_IST").val();
        }
    }
    else{
        stmaPadre=-1;
    }
    
    return flag;
    
}

function obtieneListaStmas(){
    
    ajaxGeneral("listaSistemas.htm", null, function(){
        setMensaje($("#mensaje_ISI"), "OBTENIENDO LISTA DE SISTEMAS ...",1);
        
    },function(datar){
        ejecutarSuccessDefault(datar,function(mensaje,data){
            var dataJSON = JSON.parse(data);
            setMensaje("#mensaje_ISI", "COMPLETAR DATOS OBLIGATORIOS", 1)         
            cargaDataAutoComp(dataJSON, "#txtIdSistemaPadre_IST", "#txtNomSistemaPadre_IST","#btnGuardar_IST");
           
        },function(mensaje){
            
            setMensaje("#mensaje_ISI",mensaje,3);
        },function(mensaje){
            setMensaje("#mensaje_ISI",mensaje,4);
        });
    },function(a,b, mensaje){
        setMensaje("#mensaje_ISI", mensaje, 1);
        adcoui("#mensaje_ISI", true);
    } , function(){
        obtieneRolesxStma();
    } )    
    
}

function buscaStma(){
    
    if ($.trim($("#txtNroSistema_IST").val()).length>0)
    {
        data = {
            codigo: $("#txtNroSistema_IST").val().toUpperCase()
        };
        ajaxGeneral("buscarSistema.htm", data, function(){
            $("#mensaje_IST").html("<span class='lbinfo'>VERIFICANDO SI CODIGO EXISTE...</span>");
        
        },  function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                setMensaje("#mensaje_IST", mensaje, 2);                
                var dataS= JSON.parse(data);
                $("#txtNomSistema_IST").val(dataS.nomStma);
                if(dataS.numStmaPadre==-1){                       
                    mdch("#chkSubsistema",false);
                    $("#txtIdSistemaPadre_IST").val("");                        
                    $("#txtNomSistemaPadre_IST").val("");
                    adco("#txtIdSistemaPadre_IST",false);
                }else
                {                       
                    mdch("#chkSubsistema",true);
                    $("#txtIdSistemaPadre_IST").val(dataS.numStmaPadre);
                    $("#txtNomSistemaPadre_IST").val(dataS.nomStmaPadre);
                    adco("#txtIdSistemaPadre_IST",true);
                }
                $("#btnGuardar_IST").hide();
                $("#btnActualizar_IST").show();
                
            }, function(mensaje){
          
                mdch("#chkSubsistema",false);
                $("#txtIdSistemaPadre_IST").val("");
                $("#txtNomSistema_IST").val("");
                $("#txtNomSistemaPadre_IST").val("");
                adco("#txtIdSistemaPadre_IST",false);
                setMensaje("#mensaje_IST", "COMPLETAR DATOS OBLIGATORIOS", 1);    
                $("#btnGuardar_IST").show();
                $("#btnActualizar_IST").hide();
            }, function(mensaje){
                setMensaje("#mensaje_IST", mensaje, 1);
                adcoui("#btnGuardar_IST", true);
            });
        },  function(a,b, mensaje){
            setMensaje("#mensaje_IST", mensaje, 1);
            adcoui("#btnGuardar_IST", true);
        },  function(){        
            });
  
    }
    
    
}

