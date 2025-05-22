var todosSectores=false;
function inicializar_cat_mantenimientoManzanas(listaProvinciasForMzn,usuarioProvincia,
    usuarioDistrito,usuarioZonal){
    $("#btnNuevaAdminManzanas").button();
    estilizaBoton("#btnNuevaAdminManzanas", BTN.NUEVO);
    $("#btnMostrarAdminManzanas").button();
    estilizaBoton("#btnMostrarAdminManzanas", BTN.BUSCAR);
    $("#btnMostrarAdminManzanas").click(function (){
        todosSectores=($("#txtIdSectorAdminManzanas").val()==0)?true:false;
        var prueba = [            
        {
            id:"#txtIdProvinciaAdminManzanas",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoAdminManzanas",
            descripcion:"DISTRITO"
        },

        {
            id:"#txtIdSectorAdminManzanas",
            descripcion:"SECTOR_COMERCIAL"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensaAdminManzanas").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");            
        }else{
            var idProvincia = $("#txtIdProvinciaAdminManzanas").val();
            var idDistrito = $("#txtIdDistritoAdminManzanas").val();
            var idSectorComercial = $("#txtIdSectorAdminManzanas").val();
            obtenerManzanasByProviDistri_Cat(idProvincia,idDistrito,idSectorComercial);
        }
    });
    $("#btnNuevaAdminManzanas").click(function(){ 
        nuevaManzanaBySector();                        
    });
    
    //    cargaDataAutoComp(listaProvinciasForMzn, "#txtIdProvinciaAdminManzanas", "#txtDescProvinciaAdminManzanas", "#txtIdDistritoAdminManzanas",
    //        function(idProvincia){
    //            obtenerDistritos(idProvincia,usuarioDistrito,"#txtIdDistritoAdminManzanas", "#txtDescDistritoAdminManzanas", "#txtIdSectorAdminManzanas",
    //                function(idDistrito){
    //                    obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorAdminManzanas",  "#txtDescSectorAdminManzanas", "#btnMostrarAdminManzanas",null,true);            
    //                });      
    //        });
    cargaDataAutoProvinciaDistritosMMzn_Cat(listaProvinciasForMzn,usuarioProvincia,usuarioDistrito,usuarioZonal);
    saltoSiguiente("#txtIdDistritoAdminManzanas", "#txtIdSectorAdminManzanas");
}
function cargaDataAutoProvinciaDistritosMMzn_Cat(listaProvincias, usuarioProvincia, usuarioDistrito,usuarioZonal){
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        usuarioZonal: usuarioZonal,
        idCompProvincia : "#txtIdProvinciaAdminManzanas",
        descCompProvincia : "#txtDescProvinciaAdminManzanas",
        idCompDistrito : "#txtIdDistritoAdminManzanas",
        descCompDistrito : "#txtDescDistritoAdminManzanas",            
        idCompSector : "#txtIdSectorAdminManzanas",
        descCompSector : "#txtDescSectorAdminManzanas",            
        idCompSiguiente : "#btnMostrarAdminManzanas",            
        funcionDistrito : funcionDistritoAutoCompMMzn_Cat,
        todosSector:true
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompMMzn_Cat(idProvincia){
    return function(idDistrito){
        //obtenerZonas(idProvincia, idDistrito,"#txtNumZonaGPC_Cob" ,"#txtTipoZonaGPC_Cob", "#txtDescZonaGPC_Cob", "#btn_generarProgCortesGPC_Cob");
        obtenerSectorComercial(idProvincia, idDistrito, "#txtIdSectorAdminManzanas", "#txtDescSectorAdminManzanas", "#btnMostrarAdminManzanas",null,false);
    //obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloGPC_Cob", "#txtDescCicloGPC_Cob", "#txt_idSectorGPC_Cob");
    }
}
function after_ready_cat_mantenimientoManzanas(idPreProvincia,idPreDistrito,
    idPreSector,descPreProvincia,descPreDistrito,desPreSector){
    $("#btnNuevaAdminManzanas").hide();
    if(idPreProvincia!="" && idPreDistrito!="" && idPreSector!=""){// 
        obtenerManzanasByProviDistri_Cat(idPreProvincia,idPreDistrito,(todosSectores)?0:idPreSector);
        //cargarDistritoSectores();// Con el foco en  sector no se carga la lista si no se pasa por id distrito
        obtenerSectorComercial(idPreProvincia, idPreDistrito,"#txtIdSectorAdminManzanas", "#txtDescSectorAdminManzanas", "#btnMostrarAdminManzanas",null,true);
        $("#txtIdProvinciaAdminManzanas").val(idPreProvincia);
        $("#txtIdDistritoAdminManzanas").val(idPreDistrito);
        $("#txtIdSectorAdminManzanas").val((todosSectores)?0:idPreSector);
        $("#txtDescProvinciaAdminManzanas").val(descPreProvincia);
        $("#txtDescDistritoAdminManzanas").val(descPreDistrito);
        $("#txtDescSectorAdminManzanas").val((todosSectores)?'TODOS LOS SECTORES':desPreSector);        
    }
}
function nuevaManzanaBySector(){
    var data= new Object();
    data.idProvincia = $("#txtIdProvinciaAdminManzanas_Cat").val();
    data.idDistrito = $("#txtIdDistritoAdminManzanas_Cat").val();
    data.idSector = (todosSectores)?1:$("#txtIdSectorAdminManzanas_Cat").val();
    data.descProvi = $("#txtDescProvinciaAdminManzanas_Cat").val();
    data.descDistri = $("#txtDescDistritoAdminManzanas_Cat").val();
    data.descSector = (todosSectores)?"SECTOR UNO":$("#txtDescSectorAdminManzanas_Cat").val();
    data.countManzanas = $("#txtCantidadAdminManzanas").val();
    cargaDinamicoComercial($("#id_flujo_AdminManzanas").val(),"accionAdministrarManzanaDetalle","#adminManzanas",data);
}
function obtenerManzanasByProviDistri_Cat(idProvincia,idDistrito,idSectorComercial){
    var data = new Object();
    data.idProvi = idProvincia;
    data.idDistri = idDistrito;
    data.idSector = idSectorComercial;
    ajaxGeneral("mostrarManzanasBySectorComercial.htm", data, function(){
        $("#btnMostrarAdminManzanas").blur();
        setMensaje("#mensaAdminManzanas","BUSCANDO...",1);            
        $("#tabla_AdminManzanas_Cat").html(ajaxloadingTabla);
        $("#btnMostrarAdminManzanas").button("option","disabled",true);
        $("#btnNuevaAdminManzanas").button("option","disabled",true);
        limpiarAdminManzanas_Cat();
    }, function(datar){                    
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            $("#mensaAdminManzanas").html(msg);
            if(datat.length>0){                                    
                $("#txtCantidadAdminManzanas").val(datat[datat.length -1].idManzana + 1);
            }else if(datat.length==0){
                $("#txtCantidadAdminManzanas").val(1);
            }                
            $("#btnNuevaAdminManzanas").show();
            $("#btnNuevaAdminManzanas").button("option","disabled",false);
            cargarTablaManzanasBySectorComercial(datat);
        }, function(msg){
            $("#mensaAdminManzanas").html(msg);
            $("#tabla_AdminManzanas_Cat").html("");
        }, function(msg){
            $("#mensaSumiUsuario").html(msg);
            $("#tabla_AdminManzanas_Cat").html("");
        });            
    }, function(){
        $("#btnNuevaAdminManzanas").button("option","disabled",false);
    }, function(){
        $("#btnMostrarAdminManzanas").button("option","disabled",false);
    });
}
function limpiarAdminManzanas_Cat(){
    $(".dsAdminManza_Cat").val("");
}
function cargarTablaManzanasBySectorComercial(otherTabla){
    
    if(otherTabla!=null){                                    
        $("#tabla_AdminManzanas_Cat").html("<table id='listManzanaProviDistrito'></table><div id='plistManzanaProviDistrito'></div>");            
        $("#txtIdProvinciaAdminManzanas_Cat").val($("#txtIdProvinciaAdminManzanas").val());
        $("#txtIdDistritoAdminManzanas_Cat").val($("#txtIdDistritoAdminManzanas").val());
        $("#txtIdSectorAdminManzanas_Cat").val($("#txtIdSectorAdminManzanas").val());
        $("#txtDescProvinciaAdminManzanas_Cat").val($("#txtDescProvinciaAdminManzanas").val());
        $("#txtDescDistritoAdminManzanas_Cat").val($("#txtDescDistritoAdminManzanas").val());
        $("#txtDescSectorAdminManzanas_Cat").val($("#txtDescSectorAdminManzanas").val());
        var fila = 0;
        for(var i in otherTabla){
            if(fila%15==0){
                fila = 0;
            }
            fila = fila + 1;
            otherTabla[i].idManzanaAux = otherTabla[i].idManzana;                
            otherTabla[i].idManzana="<input type=\u0027button\u0027 id=\u0027btn_tbm_"+i+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027mostrarDetalleManzanaSeleccionada("+otherTabla[i].idManzanaAux+")\u0027 value=\u0027"+otherTabla[i].idManzana+"\u0027>";
            otherTabla[i].pkSectorComercial=""+otherTabla[i].idProvincia+"-"+otherTabla[i].idDistrito+"-"+otherTabla[i].idSectorComercial;
            otherTabla[i].pkDescSectorComercial = ""+otherTabla[i].descProvincia+"-"+otherTabla[i].descDistrito+"-"+otherTabla[i].descSectorComercial;

        }            
        jQuery("#listManzanaProviDistrito").jqGrid({
            data: otherTabla,
            datatype: "local",
            height: 'auto',
            width:'650',
            rowNum: 15,
            rowList: [15],
            colNames:['ID MANZANA','MANZANA','ID PROVINCIA','ID DISTRITO','ID SECTOR','DESC. PROVINCIA', 'DESC. DISTRITO','DESC. SECTOR','ID MANZANA AUX','ID PROV.-ID DISTRI.-ID SECTOR','PROVINCIA-DISTRITO-SECTOR'],
            colModel:[
            {
                name:'idManzana', 
                index:'idManzana', 
                width:5, 
                search:true
            },

            {
                name:'descManzana',
                index:'descManzana',
                width:10,
                align:'center', 
                search:true
            },

            {
                name:'idProvincia',
                index:'idProvincia',
                width:2, 
                hidden:true, 
                search:false
            },

            {
                name:'idDistrito',
                index:'idDistrito', 
                width:2, 
                hidden:true, 
                search:false
            },

            {
                name:'idSectorComercial',
                index:'idSectorComercial',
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
                name:'descSectorComercial',
                index:'descSectorComercial', 
                width:2, 
                hidden:true, 
                search:false
            },

            {
                name:'idManzanaAux',
                index:'idManzanaAux', 
                width:2, 
                hidden:true, 
                search:false
            },

            {
                name:'pkSectorComercial',
                index:'pkSectorComercial',
                width:12,
                align: 'center', 
                search:true
            },

            {
                name:'pkDescSectorComercial',
                index:'pkDescSectorComercial', 
                width:15, 
                align: 'center', 
                search:true
            }
            ],
            pager: "#plistManzanaProviDistrito",
            viewrecords: true,
            //sortname: 'idManzanaAux',
            groupingView : {
                groupField : ['idManzanaAux']
            },
            caption: "RELACI&Oacute;N DE MANZANAS POR SECTOR COMERCIAL"
        });   
        $.addBtnImprimir("#listManzanaProviDistrito");
        $.addFuncBuscar("#listManzanaProviDistrito");
    }
}
function mostrarDetalleManzanaSeleccionada(idManzanaAux){
    var listaManzanas = $("#listManzanaProviDistrito").getGridParam('data');
    var sumiDepe;// = jQuery("#listManzanaProviDistrito").getRowData(fila);// la función getRowData se ve afectada cuando se filtra por búsqueda.
    for(var i=0;i<=listaManzanas.length;i++){
        if(idManzanaAux == listaManzanas[i].idManzanaAux){
            sumiDepe= listaManzanas[i];
            break;
        }
    }
    var data = new Object();
    todosSectores=($("#txtIdSectorAdminManzanas").val()==0)?true:false;
    data.idManzana = sumiDepe.idManzanaAux;
    data.idProvincia = sumiDepe.idProvincia;
    data.idDistrito = sumiDepe.idDistrito;
    data.idSector = sumiDepe.idSectorComercial;
    data.descProvi = sumiDepe.descProvincia;
    data.descDistri = sumiDepe.descDistrito;
    data.descSector = sumiDepe.descSectorComercial;
    data.descManzana = sumiDepe.descManzana;
    cargaDinamicoComercial($("#id_flujo_AdminManzanas").val(),"accionAdministrarManzanaDetalle","#adminManzanas",data);
}
function cargarDistritoSectores(){
    var idProvincia = $("#txtIdProvinciaAdminManzanas").val();
    var idDistrito = $("#txtIdDistritoAdminManzanas").val();
    var decDistrito=$("#txtDescDistritoAdminManzanas").val();
    var idSectorComercial = $("#txtIdSectorAdminManzanas").val();
    var descSector=$("#txtDescSectorAdminManzanas").val();    

    obtenerDistritos(idProvincia, idDistrito, "#txtIdDistritoAdminManzanas", "#txtDescDistritoAdminManzanas", "#txtIdSectorAdminManzanas", 
        function(idDistrito){
            obtenerSectorComercial(idProvincia, idDistrito,"#txtIdSectorAdminManzanas", "#txtDescSectorAdminManzanas", "#btnMostrarAdminManzanas" , function(){
                $("#txtIdDistritoAdminManzanas").val(idDistrito);
                $("#txtDescDistritoAdminManzanas").val(decDistrito);
                $("#txtIdSectorAdminManzanas").val(idSectorComercial);
                $("#txtDescSectorAdminManzanas").val(descSector);
                $("#txtIdDistritoAdminManzanas_Cat").val(idDistrito);
                $("#txtDescDistritoAdminManzanas_Cat").val(decDistrito);
                $("#txtIdSectorAdminManzanas_Cat").val(idSectorComercial);
                $("#txtDescSectorAdminManzanas_Cat").val(descSector);

            },true);
        });
}
