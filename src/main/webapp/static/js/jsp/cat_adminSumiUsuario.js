function inicializar_cat_adminSumiUsuario(){
    $("#btnNuevoSumiUsuario").button();
    estilizaBoton("#btnNuevoSumiUsuario", BTN.NUEVO);
    $("#btnBuscarSuminASU_Cat").button();
    estilizaBoton("#btnBuscarSuminASU_Cat", BTN.BUSCAR);
    saltoSiguiente("#txtNumInscripcionSumiUsuario", "#btnBuscarSuminASU_Cat", "num");
    buscaEscogeSuministro({
        input:'#txtNumInscripcionSumiUsuario',
        btn:'#btnBuscarSuminASU_Cat'
    });
    $("#btnBuscarSuminASU_Cat").click(function (){
        var prueba = [
        {
            id:"#txtNumInscripcionSumiUsuario",
            descripcion:"NUM_INSCRIPCI&Oacute;N"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaSumiUsuario").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtNumInscripcionSumiUsuario").focus();
            return;
        }
        var numInscripcion = $("#txtNumInscripcionSumiUsuario").val();
        obtenerSuministroUsuariosASU_Cat(numInscripcion);
    });
}
function limpiarASU_Cat(){
    $(".dsASU_Cat").val("");
}

function obtenerSuministroUsuariosASU_Cat(numInscripcion){
    var data = new Object();
    data.numInscri = numInscripcion;
    ajaxGeneral("mostrarSuministroUsuarios.htm", data,
        function(){
            $("#btnBuscarSuminASU_Cat").blur();
            setMensaje("#mensaSumiUsuario","BUSCANDO...",1);
            //$("#tabla_SumiUsuarioASU_Cat").html(ajaxloadingTabla);
            $("#btnBuscarSuminASU_Cat").button("option","disabled",true);
            $("#btnNuevoSumiUsuario").button("option","disabled",true);
            limpiarASU_Cat();
        }, function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                var datat = JSON.parse(data);
                $("#txtNombreASU_Cat").val(datat.nombClientUlt);
                $("#txtDirASU_Cat").val(decodificaHtml(datat.dirPredio));
                $("#txtCodCatASU_Cat").val(datat.codCatastral);
                $("#txtNumInscripcionASU_Cat").val(numInscripcion);
                $("#txtIdProvinciaASU_Cat").val(datat.provincia);
                $("#txtIdDistritoASU_Cat").val(datat.distrito);
                $("#txtDescProvinciaASU_Cat").val(datat.nombProvincia);
                $("#txtDescDistritoASU_Cat").val(datat.nombDistrito);
                if(!datat.habilitado || datat.idTipoSumi=="3"){
                    if(datat.idTipoSumi=="3"){
                        if(!datat.habilitado){
                            msg = "<span class='lbFracaso'>"+"SUMINISTRO ES AREA COMUN Y ESTA ANULADO: "+$.trim(msg.split(">")[1])+">";
                        }else{
                            msg = "<span class='lbFracaso'>"+"SUMINISTRO ES AREA COMUN:  "+$.trim(msg.split(">")[1])+">";
                        }
                    }else{
                        msg = "<span class='lbFracaso'>"+"SUMINISTRO ANULADO: "+$.trim(msg.split(">")[1])+">";
                    }

                    $("#btnNuevoSumiUsuario").button("option","disabled",true);
                }else{
                    $("#btnNuevoSumiUsuario").button("option","disabled",false);
                }
                $("#mensaSumiUsuario").html(msg);
                var otherTabla =datat.listaSumiUsu;
                cargarTablaSuministroTitular(otherTabla,datat.numInscripcion,datat.habilitado);
            }, function(msg){
                setMensaje("#mensaSumiUsuario", msg, 0);
                $("#listSumiUsuarios").clearGridData();
                $("#listSumiUsuarios").trigger('reloadGrid');
                $("#txtNumInscripcionSumiUsuario").focus();
            }, function(msg){
                setMensaje("#mensaSumiUsuario", msg, 0);
                $("#listSumiUsuarios").clearGridData();
                $("#listSumiUsuarios").trigger('reloadGrid');
                $("#txtNumInscripcionSumiUsuario").focus();
            });
        }, function(){
        }, function(){
            $("#btnBuscarSuminASU_Cat").button("option","disabled",false);
        });
}
function cargarTablaSuministroTitular(otherTabla,numInscri,habilitado){
    if(otherTabla!=null){
        $("#txtCantidadSumiUsuario").val(otherTabla.length);
        //////////NUEVO
        $("#btnNuevoSumiUsuario").unbind();
        $("#btnNuevoSumiUsuario").click(function(){
            nuevoSuministroUsuarioASU_Cat(numInscri);
        });
        for(var i in otherTabla){
            if(habilitado){
                otherTabla[i].numAuto2="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarSumiUsuarioActualizar("+otherTabla[i].numAuto+")\u0027 value=\u0027"+otherTabla[i].numAuto+"\u0027>";
            }else{
                otherTabla[i].numAuto2="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 value=\u0027"+otherTabla[i].numAuto+"\u0027>";
            }
        }
        $("#listSumiUsuarios").clearGridData();
        $("#listSumiUsuarios").jqGrid('setGridParam',{
            data: otherTabla
        });
        $("#listSumiUsuarios").trigger('reloadGrid');
    }
}
function crearTablaASU_Cat(){
    $("#tabla_SumiUsuarioASU_Cat").html("<table id='listSumiUsuarios'></table><div id='plistSumiUsuarios'></div>");
    jQuery("#listSumiUsuarios").jqGrid({
        /*data: data,*/
        datatype: "local",
        height: 'auto',
        width:720,
        rowNum: 12,
        rowList: [12],
        rownumbers: true,
        colNames:['Num.','T.Doc','Num.Doc','Nombre','Direcci&oacute;n','T.Responsable', 'Num2','Fecha Alta','Fecha Baja'],
        colModel:[
        {
            name:'numAuto2', 
            index:'numAuto2',sorttype:"int",
            width:2
        },

        {
            name:'descTipoDocumento', 
            index:'descTipoDocumento', 
            width:1,
            align:'center'
        },
{
            name:'numDocu',
            index:'numDocu', 
            width:3
        },

        {
            name:'nombreRes', 
            index:'nombreRes', 
            width:5
        },

        {
            name:'dirResp',
            index:'dirResp',
            width:8, 
            align:'center'
        },

        {
            name:'descTipoResponsable', 
            index:'descTipoResponsable', 
            width:3, 
            align:'center'
        },

        {
            name:'numAuto',
            index:'numAuto',
            width:2, 
            hidden:true
        },

        {
            name:'fechaAlta',  
            index:'fechaAlta', 
            hidden:true
        },

        {
            name:'fechaBaja', 
            index:'fechaBaja', 
            hidden:true
        }
        ],
        pager: "#plistSumiUsuarios",
        viewrecords: true,
        sortname: 'numAuto',
        groupingView : {
            groupField : ['numAuto']
        }
    //caption: "RELACION DE RESPONSABLES DEL SUMINISTRO"
    });
    $.addBtnImprimir("#listSumiUsuarios");
}

function nuevoSuministroUsuarioASU_Cat(numInscripcion){
    var data= new Object();
    data.numInscripcion= numInscripcion;
    data.cantidadSumiUsu = $("#txtCantidadSumiUsuario").val()!=null?$("#txtCantidadSumiUsuario").val():0;
    data.provincia = $("#txtIdProvinciaASU_Cat").val();
    data.distrito= $("#txtIdDistritoASU_Cat").val();
    data.dprovincia = $("#txtDescProvinciaASU_Cat").val();
    data.ddistrito = $("#txtDescDistritoASU_Cat").val();
    data.nombreCliente=$("#txtNombreASU_Cat").val();
    cargaDinamicoComercial($("#id_flujo_AdminSumiTitular").val(),"accionActualizarSumiUsuario","#adminSumiUsuarioPadre",data);
}

function mostrarSumiUsuarioActualizar(numAuto){
    var dataList= jQuery("#listSumiUsuarios").getGridParam('data');
    var dataSuministro =null;
    var data = new Object();
    for(var i in dataList){
        if(parseInt(dataList[i].numAuto) ==parseInt(numAuto)){
            data= dataList[i];
            data.dirResp = setNoComillasT(data.dirResp);
            data.vigente='true';
            break;
        }
    }
    if(data==null)
        return;

    data.provincia = $("#txtIdProvinciaASU_Cat").val();
    data.distrito= $("#txtIdDistritoASU_Cat").val();
    data.dprovincia = $("#txtDescProvinciaASU_Cat").val();
    data.ddistrito = $("#txtDescDistritoASU_Cat").val();
    data.nombreCliente=$("#txtNombreASU_Cat").val();
    data.numInscripcion=dataList[0].numIncrip;

    cargaDinamicoComercial($("#id_flujo_AdminSumiTitular").val(),"accionActualizarSumiUsuario","#adminSumiUsuarioPadre",data);
}
function after_ready_cat_adminSumiUsuario(numInscripcionPreBuscar){
    crearTablaASU_Cat();
    if(numInscripcionPreBuscar!=''){
        $("#txtNumInscripcionSumiUsuario").val(numInscripcionPreBuscar);
        obtenerSuministroUsuariosASU_Cat($("#txtNumInscripcionSumiUsuario").val());
    }else{
        $("#btnNuevoSumiUsuario").button("option","disabled",true);
    }
    $("#txtNumInscripcionSumiUsuario").focus();
}