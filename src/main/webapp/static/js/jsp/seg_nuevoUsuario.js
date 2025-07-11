/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var esNuevoUsuario;
function inicia_adm_administrarUsuarios(){
    $("#btnGuardar_IUS").button();
    $("#btnRegresar_IUS").button();
    estilizaBoton("#btnGuardar_IUS", BTN.GUARDAR);
    estilizaBoton("#btnRegresar_IUS",BTN.ATRAS_REGRESAR);
    accionComponentesUsuario();
    saltoSiguiente("#txtIdTipUsu_IUS", "#txtIdUsuario_IUS");
    saltoSiguiente("#txtIdUsuario_IUS","#txtApePaterno_IUS");
    saltoSiguiente("#txtEntidad_IUS", "#txtEmail_IUS");
    saltoSiguiente("#txtApePaterno_IUS", "#txtApeMaterno_IUS");
    saltoSiguiente("#txtApeMaterno_IUS", "#txtNombres_IUS");
    saltoSiguiente("#txtNombres_IUS", "#txtEmail_IUS");
    saltoSiguiente("#txtEmail_IUS", "#txtTelCel_IUS",null,null,function(){
        if(isNotVacio($("#txtEmail_IUS").val())){
            if(!valida_email($("#txtEmail_IUS").val())){
                $("#lblMsjeEmail_IUS").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmail_IUS").focus();
                return;            
            }else{
                $("#lblMsjeEmail_IUS").html("");
            } 
        }        
    });
    saltoSiguiente("#txtTelCel_IUS", "#txtTelFijo_IUS");
    saltoSiguiente("#txtTelFijo_IUS", "#txtPassw_IUS");
    saltoSiguiente("#txtPassw_IUS", "#txtPassw1_IUS");
    saltoSiguiente("#txtPassw1_IUS", "#cmbProvincia");
    saltoSiguiente("#cmbProvincia", "#txtIpHostPermitido_IUS");
    saltoSiguiente("#txtIpHostPermitido_IUS", "#txtNombreHostPermitido_IUS");
    saltoSiguiente("#txtNombreHostPermitido_IUS", "#chkHabilitado_IUS");
    saltoSiguiente("#chkHabilitado_IUS","#btnGuardar_IUS");
    $(".tdTipoService_IUS").hide();
    crearDialogMensajeConfirmacion("#dialog-Guardar_IUS", null,
        function(){
            registraNvoUsuario(); // verifica para registrar
        },
        null,'\u00BFDESEA GUARDAR ESTE REGISTRO?');
    
}

function after_ready_adm_administrarUsuarios(usuario, esNuevo, listaUsuarios, listaTipoServiceCAS){
    esNuevoUsuario=esNuevo;
    var listaTipUsuario=[{
        id:"1",
        descripcion:"Personal EPS"
    },{
        id:"2",
        descripcion:"Personal Externo"
    },{
        id:"3", 
        descripcion:"Entidad Externa"
    },{
        id:"4", 
        descripcion:"Practicante"
    }];
    cargaDataAutoComp(listaTipUsuario, "#txtIdTipUsu_IUS", "#txtDesTipUsu_IUS","#txtEntidad_IUS",function(){
        habilitaCampos();
    });
    cargaDataAutoComp(listaUsuarios, "#txtIdSupervisor_IUS", "#txtDesSupervisor_IUS","#txtApePaterno_IUS");
    
    cargaDataAutoComp(listaTipoServiceCAS,"#txtIdTipoService_IUS","#txtDescTipoService_IUS","#txtIdUsuario_IUS",null,null,"9011");
    
    if(esNuevo=="false"){//modificar        
        var usuarioM= JSON.parse( usuario);
        $("#txtIdTipUsu_IUS").val(usuarioM.tipoUsuario.id);
        habilitaCampos();
        $("#txtIdUsuario_IUS").val(usuarioM.idUsuario);        
        //        $("#txtDesTipUsu_IUS").val(tipUsuario);
        $("#txtEntidad_IUS").val(usuarioM.entidad);
        $("#txtApePaterno_IUS").val(usuarioM.apellidoPaterno);
        $("#txtApeMaterno_IUS").val(usuarioM.apellidoMaterno);
        $("#txtNombres_IUS").val(usuarioM.nombres);
        $("#txtEmail_IUS").val(usuarioM.email);
        $("#txtPassw_IUS").val(usuarioM.contrasena);
        $("#txtPassw1_IUS").val(usuarioM.contrasena);
        $("#txtTelCel_IUS").val(usuarioM.teleCelular);
        $("#txtTelFijo_IUS").val(usuarioM.teleFijo);
        $("#txtFecCrea_IUS").val(usuarioM.fechaCreacion);
        console.log("txtIdTipUsu_IUS: " + $("#txtIdTipUsu_IUS").val())
        if($("#txtIdTipUsu_IUS").val() == '2') {
            asignarValorAC("#txtIdTipoService_IUS","#txtDescTipoService_IUS",usuarioM.idTipoService);
        }
        asignarValorAC("#txtIdSupervisor_IUS","#txtDesSupervisor_IUS",usuarioM.idSupervisor);
        $("#txtIpHostPermitido_IUS").val(usuarioM.ipHostPermitido);        
        $("#txtNombreHostPermitido_IUS").val(usuarioM.nombreHostPermitido);        
        $("#chkChanguePass_IUS").show();
        $("#lblchkChangue").show();
        adco("#txtPassw_IUS");
        adco("#txtPassw1_IUS");
        //adco("#txtIdTipUsu_IUS",false);
        adco("#txtIdUsuario_IUS",false);
        if (usuarioM.habilitado==true){
            mdch("#chkHabilitado_IUS", true);
        }
        else{
            mdch("#chkHabilitado_IUS", false);
            $("#txtFecBaja_IUS").val(usuarioM.fechaBaja);
        }
        $("#txtIdTipUsu_IUS").focus();
    }
    else{//nuevo        
        adco("#txtIdTipUsu_IUS",true);
        $("#chkChanguePass_IUS").hide();
        $("#lblchkChangue").hide();
        mdch("#chkHabilitado_IUS", true);       
        $("#titulo_IUS").html("NUEVO USUARIO");
        $("#txtIdTipUsu_IUS").focus();
        $("#trHabilitado_IUS").hide();
        
    }
    
    var tipUsu = $("#txtIdTipUsu_IUS").val();        
    asignarValorAC("#txtIdTipUsu_IUS", "#txtDesTipUsu_IUS", tipUsu);
}

function habilitaCampos(){
    //actualiza = false si es nuevo
    var tipoUsu = $("#txtIdTipUsu_IUS").val();
            
    if ($.trim(tipoUsu).length>0){
        
        switch(tipoUsu){
            case '1': //personal eps 
                adco("#txtIdUsuario_IUS",true);
                $("#trEntidad").hide();
                $(".tdTipoService_IUS").hide();
                $("#txtEntidad_IUS").val("");
                $("#trPersonalAp").show();
                $("#trPersonalNom").show();
                $(".tdSupervisor_IUS").show();
                $("#txtIdSupervisor_IUS").attr("readonly", true);
                $("#txtIdSupervisor_IUS").val("");
                $("#txtDesSupervisor_IUS").val("");
                break;
            case '2'://personal eps o personal externo
                adco("#txtIdUsuario_IUS",true);
                $(".tdSupervisor_IUS").hide();
                $("#trEntidad").hide();
                $("#txtEntidad_IUS").val("");
                $(".tdTipoService_IUS").show();
                $("#trPersonalAp").show();
                $("#trPersonalNom").show();
                $("#txtIdSupervisor_IUS").attr("readonly", true);
                $("#txtIdSupervisor_IUS").val("");
                $("#txtDesSupervisor_IUS").val("");
                saltoSiguiente("#txtIdTipUsu_IUS", "#txtIdTipoService_IUS");
                saltoSiguiente("#txtIdTipoService_IUS","#txtIdUsuario_IUS");
                break;
            case '3'://entidad
                adco("#txtIdUsuario_IUS",false);
                
                $("#trEntidad").show();
                $("#trPersonalAp").hide();
                $("#trPersonalNom").hide();
                $(".tdTipoService_IUS").hide();
                $("#txtApePaterno_IUS").val("");
                $("#txtApeMaterno_IUS").val("");
                $("#txtNombres_IUS").val("");
                $(".tdSupervisor_IUS").show();
                $("#txtIdSupervisor_IUS").attr("readonly", true);
                $("#txtIdSupervisor_IUS").val("");
                $("#txtDesSupervisor_IUS").val("");
                break;
                
            case '4': //practicante 
                adco("#txtIdUsuario_IUS",true);
                $("#trEntidad").hide();
                $(".tdTipoService_IUS").hide();
                $("#txtEntidad_IUS").val("");
                $("#trPersonalAp").show();
                $("#trPersonalNom").show();
                $(".tdSupervisor_IUS").show();
                $("#txtIdSupervisor_IUS").attr("readonly", false);
                saltoSiguiente("#txtIdTipUsu_IUS", "#txtIdSupervisor_IUS");
                saltoSiguiente("#txtIdSupervisor_IUS","#txtIdUsuario_IUS");
                break;
        }
    }
}

function accionComponentesUsuario(){
    $("#btnGuardar_IUS").click(function(){
        evaluarFormParaRegistrarIUS();
    });
    
    $("#btnRegresar_IUS").click(function(){
        cargaDinamicoComercial($("#idFlujoIUS").val(), "regresa" , $("#divPadre_IUS"));
    });
    
    $("#chkChanguePass_IUS").click(function(){
        if($("#chkChanguePass_IUS").is(":checked")){
            adco("#txtPassw_IUS",true);
            adco("#txtPassw1_IUS",true);
            $("#txtPassw_IUS").focus();
        }
        else{
            var passDefa="1Rf8z_hW5p7"
            $("#txtPassw_IUS").val(passDefa);
            $("#txtPassw1_IUS").val(passDefa);
            adco("#txtPassw_IUS",false);
            adco("#txtPassw1_IUS",false);
        }
    });
}


function evaluarFormParaRegistrarIUS(){
    var evaluacion = evaluarPaginaIUS();
    if(evaluacion.length>0){
        setMensaje("#mensaje_IUS",evaluacion, 3 );
        return;
    }
    $( "#dialog-Guardar_IUS").dialog('open');
}

function evaluarPaginaIUS(){
    var dataUsua =[];
    var tipoUsu;
  
    tipoUsu = $("#txtIdTipUsu_IUS").val();
    
    if (tipoUsu=='1' || tipoUsu=='2') {
        dataUsua.push(
        {
            id:"#txtNombres_IUS",
            descripcion:"NOMBRE_USUARIO"
        },

        {
            id:"#txtApePaterno_IUS",
            descripcion:"APELLIDO_PATERNO"
        },
        {
            id:"#txtApeMaterno_IUS",
            descripcion:"APELLIDO_MATERNO"
        },{
            id:"#txtIdUsuario_IUS",
            descripcion:"ID_USUARIO"
        });
        if(tipoUsu=='2') {
            dataUsua.push({
                id:"#txtIdTipoService_IUS" , 
                descripcion : "TIPO_DE_SERVICE"
            });
        }
    } else{
        if(tipoUsu=='4'){
            dataUsua.push(
            {
            id:"#txtIdSupervisor_IUS",
            descripcion:"SUPERVISOR"
            }
            );
        }else{            
            dataUsua.push(
            {
                id:"#txtEntidad_IUS",
                descripcion:"ENTIDAD"
            }
            );
                
        }
    }

    dataUsua.push(
    {
            id:"#txtIdTipUsu_IUS",
            descripcion:"TIPO_USUARIO"
        },
        {
            id:"#txtEmail_IUS",
            descripcion:"EMAIL"
        },
        {
            id:"#txtPassw_IUS",
            descripcion:"CONTRASE\xD1A"
        },
        {
            id:"#cmbProvincia",
            descripcion:"ZONAL"
        }
        );
    var mensajeUsu = evaluarCamposVacios(dataUsua);
    if($.trim(mensajeUsu).length !==0){          
        return "CAMPOS FALTANTES EN INGRESO DE USUARIO: "+mensajeUsu;
    }
    if ($.trim($("#txtPassw_IUS").val())!=$.trim($("#txtPassw1_IUS").val())){
        return "CONTRASE\xD1AS DIFERENTES" ;  
    }
    if($.trim($("#txtEmail_IUS").val())!=""){
        if(!valida_email($("#txtEmail_IUS").val())){
            
                $("#txtEmail_IUS").focus();
                gotoHead();
            
            return "E-MAIL NO V&Aacute;LIDO";
        }
    }
    
    return "";
}

function registraNvoUsuario(){
    
    var data,zonal;
    data= new Object();
    data.idTipoUsuario=$("#txtIdTipUsu_IUS").val();
    data.idUsuario=$("#txtIdUsuario_IUS").val();
    data.entidad=$("#txtEntidad_IUS").val().toUpperCase();
    data.apPaterno=$("#txtApePaterno_IUS").val().toUpperCase();
    data.apMaterno=$("#txtApeMaterno_IUS").val().toUpperCase();
    data.nombres=$("#txtNombres_IUS").val().toUpperCase();
    data.email=$("#txtEmail_IUS").val();
    data.contrasenia= $("#txtPassw_IUS").val();
    data.telefCelu=$("#txtTelCel_IUS").val();
    data.telefFijo=$("#txtTelFijo_IUS").val(); 
    data.ipHostPermitido=$("#txtIpHostPermitido_IUS").val(); 
    data.nombreHostPermitido=$("#txtNombreHostPermitido_IUS").val(); 
    data.flagHabilitado=$("#chkHabilitado_IUS").is(":checked");
    data.isUpdate=  esNuevoUsuario=="true"? false:true;
    zonal = $("#cmbProvincia").val();
    data.provincia=zonal.split("-")[0];
    data.distrito=zonal.split("-")[1];
    data.idSupervisor=$("#txtIdSupervisor_IUS").val();
    data.idTipoService=$("#txtIdTipoService_IUS").val();
    //alert(data.ap)
    //    function ajaxGeneral(url,dataPost, funcionAntes,funcionSuccess, funcionError, funcionComplete, async, noghexception){
    ajaxGeneral("registraUsuario.htm", data, function(){
        $("#mensaje_IUS").html("<span class='lbinfo2'>Guardando...</span>");
        adcoui("#btnGuardar_IUS",false);
        
    }, function(datar){
        var data1 =JSON.parse(datar);        
        if (data1.id==1)
        {
            var dataUsu = JSON.parse(data1.data);
            $("#txtFecCrea_IUS").val(dataUsu.fechaCreacion); 
            $("#txtIdUsuario_IUS").val(dataUsu.idUsuario);
        }
        $("#mensaje_IUS").html("<span class='lbinfo2'>"+data1.mensaje+"</span>");
        
    }, function(){
        $("#mensaje_IUS").html("<span class='lbinfo2'>Error...</span>");
        adcoui("#btnGuardar_IUS",true);
    }, function(){
        adcoui("#btnGuardar_IUS",true)
    });     
}

