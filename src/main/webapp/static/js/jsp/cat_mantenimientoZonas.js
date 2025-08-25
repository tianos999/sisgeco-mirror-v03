/* 
 * @autor pk
 */
function inicializar_cat_mantenimientoZonas( listaProvinciasForZonas, usuarioProvincia, usuarioDistrito,usuarioZonal){
    //
	//---------------------
	$("#btnImportarAdminZonasCatastro").button();
	estilizaBoton("#btnImportarAdminZonasCatastro", BTN.NUEVO);
	$("#btnImportarAdminZonasCatastro").click(function (){
		importarZonas();
	});
	
	//---------------------------
	$("#btnNuevoAdminZonasCatastro").button();
    $("#btnMostrarAdminZonasCatastro").button();
    estilizaBoton("#btnMostrarAdminZonasCatastro", BTN.BUSCAR);
    estilizaBoton("#btnNuevoAdminZonasCatastro", BTN.NUEVO);
    $("#btnMostrarAdminZonasCatastro").click(function (){
        var prueba = [
        {
            id:"#txtIdProvinciaAdminZonasCatastro",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoAdminZonasCatastro",
            descripcion:"DISTRITO"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!==0){
            $("#mensaAdminZonasCatastro").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        }else{
            var idProvincia = $("#txtIdProvinciaAdminZonasCatastro").val();
            var idDistrito = $("#txtIdDistritoAdminZonasCatastro").val();
            obtenerZonasByProviDistri_Cat(idProvincia,idDistrito);
        }
    });
    cargaDataAutoComp( listaProvinciasForZonas, "#txtIdProvinciaAdminZonasCatastro", "#txtDescProvinciaAdminZonasCatastro", "#txtIdDistritoAdminZonasCatastro", 
        function(idProvincia){
            obtenerDistritos(idProvincia,usuarioDistrito,"#txtIdDistritoAdminZonasCatastro", "#txtDescDistritoAdminZonasCatastro", "#btnMostrarAdminZonasCatastro");
        });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito:  usuarioDistrito,
        usuarioZonal: usuarioZonal,
        idCompProvincia : "#txtIdProvinciaAdminZonasCatastro",
        descCompProvincia : "#txtDescProvinciaAdminZonasCatastro",
        idCompDistrito : "#txtIdDistritoAdminZonasCatastro",
        descCompDistrito : "#txtDescDistritoAdminZonasCatastro",
        idCompSiguiente : "#btnMostrarAdminZonasCatastro"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    $("#btnNuevoAdminZonasCatastro").click(function(){
        nuevaZonaByProvinciaDistrito();
    });
}

function importarZonas(){
    var data= new Object();
	data.numZonaSend = '';
	data.idTipoZonaSend = '';
	data.descripcionZonaSend = '';
    cargaDinamicoComercial($("#id_flujo_AdminZonasCatastro").val(),"accionAdministrarZonasCatastroImportar","#adminZonasCatastro",data);
}


function after_ready_cat_mantenimientoZonas(idPreProvincia,descPreProvincia,idPreDistrito,descPreDistrito){
    $("#btnNuevoAdminZonasCatastro").hide();
    //$("#txtIdProvinciaAdminZonasCatastro").focus();
    if( idPreProvincia!="" && idPreDistrito!=""){
        $("#txtIdProvinciaAdminZonasCatastro").val( idPreProvincia);
        $("#txtIdDistritoAdminZonasCatastro").val( idPreDistrito);
        $("#txtDescProvinciaAdminZonasCatastro").val( descPreProvincia);
        $("#txtDescDistritoAdminZonasCatastro").val( descPreDistrito);
        obtenerZonasByProviDistri_Cat($("#txtIdProvinciaAdminZonasCatastro").val(),$("#txtIdDistritoAdminZonasCatastro").val());
        //cargarDistritoForZonasCatastro();//para que cargar todos los distritos
        $("#txtIdDistritoAdminZonasCatastro").focus();
    }
}
function nuevaZonaByProvinciaDistrito(){
    var data= new Object();
    data.idProvinciaSend = $("#txtIdProvinciaAdminZonasCatastro_Cat").val();
    data.idDistritoSend = $("#txtIdDistritoAdminZonasCatastro_Cat").val();
    data.descProviSend = $("#txtDescProvinciaAdminZonasCatastro_Cat").val();
    data.descDistriSend = $("#txtDescDistritoAdminZonasCatastro_Cat").val();
    data.neoIdZonaSend = $("#txtIdAdminZonaInsertar").val();
    cargaDinamicoComercial($("#id_flujo_AdminZonasCatastro").val(),"accionAdministrarZonasCatastroDetalle","#adminZonasCatastro",data);
}
function obtenerZonasByProviDistri_Cat(idProvincia,idDistrito){
    var data = new Object();
    data.idProvi = idProvincia;
    data.idDistri = idDistrito;
    ajaxGeneral("mostrarZonasCatastroByProvinciaDistrito.htm", data, function(){
        $("#btnMostrarAdminZonasCatastro").blur();
        $("#btnNuevoAdminZonasCatastro").hide();
        setMensaje("#mensaAdminZonasCatastro","BUSCANDO...", MSG.INFO);
        $("#tabla_AdminZonasCatastro_Cat").html(ajaxloadingTabla);
        $("#btnMostrarAdminZonasCatastro").button("option","disabled",true);
        $("#btnNuevoAdminZonasCatastro").button("option","disabled",true);
        limpiarAdminZonas_Cat();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#mensaAdminZonasCatastro").html(msg);
            if(datat.length>0){
                $("#txtIdAdminZonaInsertar").val(datat[datat.length -1].idZona + 1);
            }else if(datat.length==0){
                $("#txtIdAdminZonaInsertar").val(1);
            }
            cargarTablaZonasByProvinciaDistrito(datat);
        }, function(msg){
            $("#mensaAdminZonasCatastro").html(msg);
            $("#tabla_AdminZonasCatastro_Cat").html("");
        }, function(msg){
            $("#mensaSumiUsuario").html(msg);
            $("#tabla_AdminZonasCatastro_Cat").html("");
        });
    }, function(){
            
        }, function(){
            $("#btnMostrarAdminZonasCatastro").button("option","disabled",false);
            $("#btnNuevoAdminZonasCatastro").show();
            $("#btnNuevoAdminZonasCatastro").button("option","disabled",false);
        });
}
function limpiarAdminZonas_Cat(){
    $(".dsAdminZona_Cat").val("");
}
function cargarTablaZonasByProvinciaDistrito(otherTabla){
    if(otherTabla!==null){
        $("#tabla_AdminZonasCatastro_Cat").html("<table id='listZonasProviDistrito'></table><div id='plistZonasProviDistrito'></div>");
        $("#txtIdProvinciaAdminZonasCatastro_Cat").val($("#txtIdProvinciaAdminZonasCatastro").val());
        $("#txtIdDistritoAdminZonasCatastro_Cat").val($("#txtIdDistritoAdminZonasCatastro").val());
        $("#txtDescProvinciaAdminZonasCatastro_Cat").val($("#txtDescProvinciaAdminZonasCatastro").val());
        $("#txtDescDistritoAdminZonasCatastro_Cat").val($("#txtDescDistritoAdminZonasCatastro").val());
        var fila = 0;
        for(var i in otherTabla){
            if(fila%15==0){
                fila = 0;
            }
            fila = fila + 1;
            otherTabla[i].numZonaAux = otherTabla[i].numZona;
            otherTabla[i].numZona="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarDetalleZonaSeleccionada("+otherTabla[i].numZonaAux+")\u0027 value=\u0027"+otherTabla[i].numZona+"\u0027>";
            otherTabla[i].pkDescDistritoZona = ""+otherTabla[i].descProvincia+"-"+otherTabla[i].descDistrito;
                
        }
        //jQuery("#listZonasProviDistrito").tableDnD({scrollAmount:0}); 
        
        jQuery("#listZonasProviDistrito").jqGrid({
            data: otherTabla,
            datatype: "local",
            height: 'auto',
            width:'700',
            rowNum: 15,
            rowList: [15],
            colNames:['NUM ZONA','ID ZONA','ID TIPO ZONA','TIPO ZONA','DESC. ZONA','ID PROVINCIA','ID DISTRITO','DESC. PROVINCIA', 'DESC. DISTRITO','NUM ZONA AUX','PROVINCIA-DISTRITO','HORARIO ATENCION', 'HORARIO ATENCION 2', 'NUM SECT AGUA', 'ID SECT COMERC','NUM SECTOR CALIDAD AGUA','HORAS','DIAS','PRESION'],
            colModel:[
            {
                name:'numZona',
                index:'numZona',
                width:7,
                search:false
            },

            {
                name:'idZona',
                index:'idZona',
                width:10,
                align:'center',
                sorttype:"int",
                //key:true,
                search:false
            },

            {
                name:'idTipoZona',
                index:'idTipoZona', 
                hidden: true
            },
            
            {
                name:'descTipoZona',
                index:'descTipoZona', 
                width:10,
                align:'center',
                search:true
            },

            {
                name:'descZona',
                index:'descZona',
                width:30,
                search:true
            },

            {
                name:'idProvincia',
                index:'idProvincia',
                sorttype:"int",
                width:2, 
                hidden:true,
                search:false
            },

            {
                name:'idDistrito',
                index:'idDistrito',
                sorttype:"int",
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
                name:'numZonaAux',
                index:'numZonaAux',
                width:2,
                hidden:true
            },

            {
                name:'pkDescDistritoZona',
                index:'pkDescDistritoZona',
                width:20,
                align:'center',
                search:false
            },
            {
                name:'horarioAtencion', 
                index:'horarioAtencion', 
                width:2,
                align:'center',
                hidden:true,
                search:false
            },
            {
                name:'horarioAtencion2', 
                index:'horarioAtencion2', 
                width:2,
                align:'center',
                hidden:true,
                search:false
            },
            {name:'numSectorAgua', index:'numSectorAgua', hidden: true},
            {name:'idSectorComercial', index:'idSectorComercial', hidden: true},
            {name:'numSectorCalidadAgua', index:'numSectorCalidadAgua', hidden: true},
            {name:'horasAbastecimiento', index:'horasAbastecimiento', hidden: true},
            {name:'diasAbastecimiento', index:'diasAbastecimiento', hidden: true},           
            {name:'presionPromedioMca', index:'presionPromedioMca', hidden: true}            
            ],
            pager: "#plistZonasProviDistrito",
            viewrecords: true,
//            sortname: 'numZonaAux',
            groupingView : {
                groupField : ['numZonaAux']
            },
            caption: "RELACI&Oacute;N DE ZONAS POR PROVINCIA-DISTRITO"
        });
        $.addBtnImprimir("#listZonasProviDistrito");
        $.addFuncBuscar("#listZonasProviDistrito");
         
    }
}
function mostrarDetalleZonaSeleccionada(numZonaAux){
    var listaZonas = $("#listZonasProviDistrito").getGridParam('data');
    var sumiDepe;// = jQuery("#listZonasProviDistrito").getRowData(fila);// la funci�n getRowData se ve afectada cuando se filtra por b�squeda.
    for(var i=0;i<=listaZonas.length;i++){
        if(numZonaAux === listaZonas[i].numZonaAux){
            sumiDepe= listaZonas[i];
            break;
        }
    }
    var data = new Object();
    data.numZonaSend = sumiDepe.numZonaAux;
    data.idTipoZonaSend = sumiDepe.idTipoZona;
    data.descripcionZonaSend = sumiDepe.descZona;
    data.idProvinciaSend = sumiDepe.idProvincia;
    data.idDistritoSend = sumiDepe.idDistrito;
    data.idZonaSend = sumiDepe.idZona;
    data.descProviSend = sumiDepe.descProvincia;
    data.descDistriSend = sumiDepe.descDistrito;
    data.neohorarioAtencionZonaSend = sumiDepe.horarioAtencion;
    data.neohorarioAtencionZona2Send = sumiDepe.horarioAtencion2;
    data.idSectorComercial = sumiDepe.idSectorComercial;
    data.numSectorAgua = sumiDepe.numSectorAgua;
    data.numSectorCalidadAgua = sumiDepe.numSectorCalidadAgua;
    data.horasAbastecimiento = sumiDepe.horasAbastecimiento;
    data.diasAbastecimiento = sumiDepe.diasAbastecimiento;
    data.presionPromedioMca = sumiDepe.presionPromedioMca;
    console.log("sumiDepe.presionPromedioMca = " + sumiDepe.presionPromedioMca);
    cargaDinamicoComercial($("#id_flujo_AdminZonasCatastro").val(),"accionAdministrarZonasCatastroDetalle","#adminZonasCatastro",data);
}
function cargarDistritoForZonasCatastro(){
    var idProvincia = $("#txtIdProvinciaAdminZonasCatastro").val();
    var idDistrito = $("#txtIdDistritoAdminZonasCatastro").val();
    var decDistrito=$("#txtDescDistritoAdminZonasCatastro").val();
    obtenerDistritos(idProvincia, idDistrito, "#txtIdDistritoAdminZonasCatastro", "#txtDescDistritoAdminZonasCatastro", "#btnMostrarAdminZonasCatastro", function(){
        $("#txtIdDistritoAdminZonasCatastro").val(idDistrito);
        $("#txtDescDistritoAdminZonasCatastro").val(decDistrito);
    });
        
}