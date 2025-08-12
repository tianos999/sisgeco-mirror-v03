/* 
 * @autor pk
 */
function inicializar_cat_mantenimientoVias(usuarioProvincia, usuarioDistrito, usuarioZonal, listaProvinciasForVias){
    $("#btnNuevoAdminViasCatastro").button();
    $("#btnMostrarAdminViasCatastro").button();
    estilizaBoton("#btnMostrarAdminViasCatastro", BTN.BUSCAR);
    estilizaBoton("#btnNuevoAdminViasCatastro", BTN.NUEVO);
    $("#btnMostrarAdminViasCatastro").click(function (){
        var prueba = [
        {
            id:"#txtIdProvinciaAdminViasCatastro",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoAdminViasCatastro",
            descripcion:"DISTRITO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaAdminViasCatastro").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var idProvincia = $("#txtIdProvinciaAdminViasCatastro").val();
            var idDistrito = $("#txtIdDistritoAdminViasCatastro").val();
            obtenerViasByProviDistri_Cat(idProvincia,idDistrito);
        }
    });
    cargaDataAutoComp(listaProvinciasForVias, "#txtIdProvinciaAdminViasCatastro", "#txtDescProvinciaAdminViasCatastro", "#txtIdDistritoAdminViasCatastro",
        function(idProvincia){
            obtenerDistritos(idProvincia,usuarioDistrito, "#txtIdDistritoAdminViasCatastro", "#txtDescDistritoAdminViasCatastro", "#btnMostrarAdminViasCatastro");
        });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        usuarioZonal: usuarioZonal,
        idCompProvincia : "#txtIdProvinciaAdminViasCatastro",
        descCompProvincia : "#txtDescProvinciaAdminViasCatastro",
        idCompDistrito : "#txtIdDistritoAdminViasCatastro",
        descCompDistrito : "#txtDescDistritoAdminViasCatastro",
        idCompSiguiente : "#btnMostrarAdminViasCatastro"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnNuevoAdminViasCatastro").click(function(){
        nuevaViaByProvinciaDistrito();
    });
    
}
function after_ready_cat_mantenimientoVias(idPreProvincia,descPreProvincia,idPreDistrito,descPreDistrito){
    $("#btnNuevoAdminViasCatastro").hide();
    if(idPreProvincia!="" && idPreDistrito!=""){
        $("#txtIdProvinciaAdminViasCatastro").val(idPreProvincia);
        $("#txtIdDistritoAdminViasCatastro").val(idPreDistrito);
        $("#txtDescProvinciaAdminViasCatastro").val(descPreProvincia);
        $("#txtDescDistritoAdminViasCatastro").val(descPreDistrito);
        obtenerViasByProviDistri_Cat($("#txtIdProvinciaAdminViasCatastro").val(),$("#txtIdDistritoAdminViasCatastro").val());
    //cargarDistritoForViasCatastro();
    }
}
function nuevaViaByProvinciaDistrito(){
    var data= new Object();
    data.idProvinciaSend = $("#txtIdProvinciaAdminViasCatastro_Cat").val();
    data.idDistritoSend = $("#txtIdDistritoAdminViasCatastro_Cat").val();
    data.descProviSend = $("#txtDescProvinciaAdminViasCatastro_Cat").val();
    data.descDistriSend = $("#txtDescDistritoAdminViasCatastro_Cat").val();
    data.neoIdViaSend = $("#txtIdAdminViaInsertar").val();
    cargaDinamicoComercial($("#id_flujo_AdminViasCatastro").val(),"accionAdministrarViasCatastroDetalle","#adminViasCatastro",data);
}
function obtenerViasByProviDistri_Cat(idProvincia,idDistrito){
    var data = new Object();
    data.idProvi = idProvincia;
    data.idDistri = idDistrito;
    ajaxGeneral("mostrarViasCatastroByProvinciaDistrito.htm", data, function(){
        $("#btnMostrarAdminViasCatastro").blur();
        setMensaje("#mensaAdminViasCatastro","BUSCANDO...",1);
        $("#tabla_AdminViasCatastro_Cat").html(ajaxloadingTabla);
        $("#btnMostrarAdminViasCatastro").button("option","disabled",true);
        $("#btnNuevoAdminViasCatastro").button("option","disabled",true);
        limpiarAdminVias_Cat();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#mensaAdminViasCatastro").html(msg);
            if(datat.length>0){
                $("#txtIdAdminViaInsertar").val(datat[datat.length -1].idVia + 1);
            }else if(datat.length==0){
                $("#txtIdAdminViaInsertar").val(1);
            }
            $("#btnNuevoAdminViasCatastro").show();
            $("#btnNuevoAdminViasCatastro").button("option","disabled",false);
            cargarTablaViasByProvinciaDistrito(datat);
        }, function(msg){
            $("#mensaAdminViasCatastro").html(msg);
            $("#tabla_AdminViasCatastro_Cat").html("");
        }, function(msg){
            $("#mensaSumiUsuario").html(msg);
            $("#tabla_AdminViasCatastro_Cat").html("");
        });
    }, function(){
            
        }, function(){
            $("#btnMostrarAdminViasCatastro").button("option","disabled",false);
        });
}
function limpiarAdminVias_Cat(){
    $(".dsAdminVia_Cat").val("");
}
function cargarTablaViasByProvinciaDistrito(otherTabla){
    if(otherTabla!=null){
        $("#tabla_AdminViasCatastro_Cat").html("<table id='listViasProviDistrito'></table><div id='plistViasProviDistrito'></div>");
        $("#txtIdProvinciaAdminViasCatastro_Cat").val($("#txtIdProvinciaAdminViasCatastro").val());
        $("#txtIdDistritoAdminViasCatastro_Cat").val($("#txtIdDistritoAdminViasCatastro").val());
        $("#txtDescProvinciaAdminViasCatastro_Cat").val($("#txtDescProvinciaAdminViasCatastro").val());
        $("#txtDescDistritoAdminViasCatastro_Cat").val($("#txtDescDistritoAdminViasCatastro").val());
        var fila = 0;
        for(var i in otherTabla){
            if(fila%15==0){
                fila = 0;
            }
            fila = fila + 1;
            otherTabla[i].numViaAux = otherTabla[i].numVia;
            otherTabla[i].numVia="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarDetalleViaSeleccionada("+otherTabla[i].numViaAux+")\u0027 value=\u0027"+otherTabla[i].numVia+"\u0027>";
            otherTabla[i].pkDescDistritoVia = ""+otherTabla[i].descProvincia+"-"+otherTabla[i].descDistrito;
                
        }
        jQuery("#listViasProviDistrito").jqGrid({
            data: otherTabla,
            datatype: "local",
            height: 'auto',
            width:'650',
            rowNum: 15,
            rowList: [15],
            colNames:['NUM V&Iacute;A','ID V&Iacute;A','TIPO V&Iacute;A','DESC. V&Iacute;A','ID PROVINCIA','ID DISTRITO','DESC. PROVINCIA', 'DESC. DISTRITO','NUM V&Iacute;A AUX','PROVINCIA-DISTRITO'],
            colModel:[
            {
                name:'numVia',
                index:'numVia',
                width:5,
                search:false
            },

            {
                name:'idVia',
                index:'idVia',
                width:10,sorttype:"int",
                align:'center',
                search:false
            },

            {
                name:'idTipoVia', 
                index:'idTipoVia',
                width:10,
                align:'center',
                search:true
            },

            {
                name:'descVia', 
                index:'descVia',
                width:30,
                search:true
            },

            {
                name:'idProvincia',
                index:'idProvincia',
                width:2, 
                hidden:true
            },

            {
                name:'idDistrito',
                index:'idDistrito',
                width:2,
                hidden:true,
                search:false
            },
            {
                name:'descProvincia',
                index:'descProvincia', 
                width:2,
                align:'center',
                hidden:true,
                search:false
            },

            {
                name:'descDistrito',
                index:'descDistrito',
                width:2,
                align:'center',
                hidden:true,
                search:false
            },

            {
                name:'numViaAux',
                index:'numViaAux',
                width:2,
                hidden:true,
                search:false
            },

            {
                name:'pkDescDistritoVia',
                index:'pkDescDistritoVia',
                width:15,
                align: 'center',
                search:false
            }
            ],
            pager: "#plistViasProviDistrito",
            viewrecords: true,
            //sortname: 'numViaAux',
            groupingView : {
                groupField : ['numViaAux']
            },
            caption: "RELACI&Oacute;N DE V&Iacute;AS POR PROVINCIA-DISTRITO"
        });
        $.addBtnImprimir("#listViasProviDistrito");
        $.addFuncBuscar("#listViasProviDistrito");
    }
}
function mostrarDetalleViaSeleccionada(numViaAux){
    var listaVias = $("#listViasProviDistrito").getGridParam('data');
    var sumiDepe;// = jQuery("#listViasProviDistrito").getRowData(fila);// la funcion getRowData se ve afectada cuando se filtra por busqueda.
    for(var i=0;i<=listaVias.length;i++){
        if(numViaAux == listaVias[i].numViaAux){
            sumiDepe= listaVias[i];
            break;
        }
    }
    var data = new Object();
    data.numViaSend = sumiDepe.numViaAux;
    data.idTipoViaSend = sumiDepe.idTipoVia;
    data.descripcionViaSend = sumiDepe.descVia;
    data.idProvinciaSend = sumiDepe.idProvincia;
    data.idDistritoSend = sumiDepe.idDistrito;
    data.idViaSend = sumiDepe.idVia;
    data.descProviSend = sumiDepe.descProvincia;
    data.descDistriSend = sumiDepe.descDistrito;
    cargaDinamicoComercial($("#id_flujo_AdminViasCatastro").val(),"accionAdministrarViasCatastroDetalle","#adminViasCatastro",data);
}
function cargarDistritoForViasCatastro(){
    var idProvincia = $("#txtIdProvinciaAdminViasCatastro").val();
    var idDistrito = $("#txtIdDistritoAdminViasCatastro").val();
    var decDistrito=$("#txtDescDistritoAdminViasCatastro").val();
    obtenerDistritos(idProvincia, idDistrito, "#txtIdDistritoAdminViasCatastro", "#txtDescDistritoAdminViasCatastro", "#btnMostrarAdminViasCatastro", function(){
        $("#txtIdDistritoAdminViasCatastro").val(idDistrito);
        $("#txtDescDistritoAdminViasCatastro").val(decDistrito);
    });
}