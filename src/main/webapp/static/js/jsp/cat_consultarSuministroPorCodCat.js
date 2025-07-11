function inicializar_cat_consultarSuministroPorCodCat(){
    $("#btnBuscarCSCC_Cat").button();
    $("#btnImprimirReporteCSCC_Cat").button();
    $("#btnReiniciarCSCC_Cat").button();
    estilizaBoton("#btnBuscarCSCC_Cat",BTN.BUSCAR);
    estilizaBoton("#btnImprimirReporteCSCC_Cat",BTN.IMPRIMIR);
    estilizaBoton("#btnReiniciarCSCC_Cat",BTN.ACTUALIZAR_RECARGAR);
    saltoSiguiente("txtProvinciaCSCC_Cat", "txtDistritoCSCC_Cat", "");
    saltoSiguiente("txtDistritoCSCC_Cat", "txtSectorCSCC_Cat", "");
    saltoSiguiente("#txtSectorCSCC_Cat", "#txtManzanaCSCC_Cat");
    saltoSiguiente("#txtManzanaCSCC_Cat", "#txtLoteCSCC_Cat");
    saltoSiguiente("#txtLoteCSCC_Cat", "#txtSubLoteCSCC_Cat",null,null, function(){
        if($.trim($("#txtLoteCSCC_Cat").val()).length==0){
            $("#txtLoteCSCC_Cat").val("-1");
        }
    });
    saltoSiguiente("#txtSubLoteCSCC_Cat", "#btnBuscarCSCC_Cat",null,null, function(){
        if($.trim($("#txtSubLoteCSCC_Cat").val()).length==0){
            $("#txtSubLoteCSCC_Cat").val("-1");
        }
    });
    $("#btnBuscarCSCC_Cat").click(function(){
        buscarSuministrosPorCodCatastral();
    });
    $("#btnReiniciarCSCC_Cat").click(function(){
        $("#mensajeCSCC_Cat").html("");
        $(".rstConsultarCSCC_Cat").val("");
        $(".rstConsultarCSCC_Cat").attr("disabled",false);
         
        //        $(".rstConsultarCSCC_Cat").each(function(){
        //            $(this).val("");
        //            $(this).attr("disabled","");
        //        });
        $("#btnBuscarCSCC_Cat").button("option","disabled",false);
        $("#btnImprimirReporteCSCC_Cat").button("option","disabled",true);
        $("#listSuministrosCSCC_Cat").clearGridData();
        $("#listSuministrosCSCC_Cat").trigger('reloadGrid');
        $("#txtProvinciaCSCC_Cat").focus();
    });

    $("#btnImprimirReporteCSCC_Cat").click(function(){
        var parametros = $.trim($("#formCSCC_Cat").serialize());
        $.download('generarReporteConsSumCodCat.htm','filename=reporte&format=pdf&'+parametros,"btnImprimirReporteCSCC_Cat","mensajeCSCC_Cat",
            "GENERANDO REPORTE","REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");
    });    
}
function buscarSuministrosPorCodCatastral(){
    var compCodCat = [
    {
        id:"#txtProvinciaCSCC_Cat" , 
        descripcion : "PROVINCIA"
    },

    {
        id:"#txtDistritoCSCC_Cat" , 
        descripcion : "DISTRITO"
    },

    {
        id:"#txtSectorCSCC_Cat" , 
        descripcion : "SECTOR"
    },

    {
        id:"#txtManzanaCSCC_Cat" , 
        descripcion : "MANZANA"
    },
    ];
    var mensaje = evaluarCamposVacios(compCodCat);
    if($.trim(mensaje).length!=0)            
    {
        setMensaje("#mensajeCSCC_Cat", "CAMPOS FALTANTES: "+mensaje, 3);        
        $("#txtProvinciaCSCC_Cat").focus();
        return;
    }

    ajaxGeneral("buscarSuministros_CodCat.htm", {
        id_provincia:$("#txtProvinciaCSCC_Cat").val(),
        id_distrito:$("#txtDistritoCSCC_Cat").val(),
        id_sector:$("#txtSectorCSCC_Cat").val(),
        id_manzana:$("#txtManzanaCSCC_Cat").val(),
        lote:$("#txtLoteCSCC_Cat").val(),
        sub_lote: $("#txtSubLoteCSCC_Cat").val()

    }, function(){
        $("#hddProvinciaCSCC_Cat").val($("#txtProvinciaCSCC_Cat").val());
        $("#hddDistritoCSCC_Cat").val($("#txtDistritoCSCC_Cat").val());
        $("#hddSectorCSCC_Cat").val($("#txtSectorCSCC_Cat").val());
        $("#hddManzanaCSCC_Cat").val($("#txtManzanaCSCC_Cat").val());
        $("#hddLoteCSCC_Cat").val($("#txtLoteCSCC_Cat").val());
        $("#hddSubLoteCSCC_Cat").val($("#txtSubLoteCSCC_Cat").val());
        $("#btnBuscarCSCC_Cat").button("option","disabled",true);
        $("#btnReiniciarCSCC_Cat").button("option","disabled",true);
        $("#listSuministrosCSCC_Cat").clearGridData();
        $("#btnImprimirReporteCSCC_Cat").button("option","disabled",true);
        $("#btnBuscarCSCC_Cat").blur();
        setMensaje("#mensajeCSCC_Cat","BUSCANDO...",1);             
    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje, datar){
                var data = JSON.parse(datar);
                var isMax = data.isMax;
                var lista = data.lista;
                var msj="";
                if(eval(isMax)){
                    msj = ". EN LA TABLA SOLO SE MUESTRAN LOS 100 PRIMEROS, IMPRIMA EL REPORTE PARA "
                    + "OBTENER EL TOTAL DE SUMINISTROS</span>";
                    $("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                }
                $(".rstConsultarCSCC_Cat").attr("disabled",true);
                $("#btnBuscarCSCC_Cat").button("option","disabled",true);
                $("#btnReiniciarCSCC_Cat").button("option","disabled",false);
                $("#btnImprimirReporteCSCC_Cat").button("option","disabled",false);
                $("#mensajeCSCC_Cat").html(mensaje.split("</span>")[0]+""+msj);
                $("#listSuministrosCSCC_Cat").jqGrid('setGridParam',{
                    data: lista
                });
                $("#listSuministrosCSCC_Cat").trigger('reloadGrid');
            //cargarTablaSuministrosCSCC(lista);
            }, function(mensaje){
                $("#btnBuscarCSCC_Cat").button("option","disabled",false);
                $("#btnReiniciarCSCC_Cat").button("option","disabled",false);              
                $("#mensajeCSCC_Cat").html(mensaje);
            }, function(mensaje){
                $("#divTablaSuministroCSCC_Cat").html("");
                $("#mensajeCSCC_Cat").html(mensaje);
               
            });

    }, function(){
        $("#divTablaSuministroCSCC_Cat").html("");
        $("#txtProvinciaCSCC_Cat").focus();
    }, function(){

        });
}

function cargarTablaSuministrosCSCC(datar){
    $("#divTablaSuministroCSCC_Cat").html("<table id='listSuministrosCSCC_Cat'></table><div id='plistSuministrosCSCC_Cat'></div>");
    jQuery("#listSuministrosCSCC_Cat").jqGrid({
        data:datar,
        datatype: "local",
        height: 'auto',
        width:680,
        rowNum: 10,
        rowList: [10],
        colNames:['Suministro','Tipo Suministro','Cod. Catastral','Cliente', 'Direccion'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion',
            width:1,
            sorttype:"int",                   
            align:'center'
        },

        {
            name:'tipo_suministro',
            index:'tipo_suministro',
            width:3,
            align:'center'
        },

        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:3, 
            align:'center'
        },

        {
            name:'nom_completo', 
            index:'nom_completo', 
            width:5, 
            align:'left'
        },

        {
            name:'direccion', 
            index:'direccion', 
            width:5, 
            align:'left'
        },
        ],
        pager: "#plistSuministrosCSCC_Cat",
        viewrecords: true,
        hidegrid: false, 
        sortname: 'cod_catastral',
        caption: "Tabla Suministros"
    });
    $.addBtnImprimir("#listSuministrosCSCC_Cat");
}
function after_ready_cat_consultarSuministroPorCodCat(listaProvincias,usuarioProvincia,usuarioDistrito){
   
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtProvinciaCSCC_Cat",
        descCompProvincia : "#txtDescProvinciaCSCC_Cat",
        idCompDistrito : "#txtDistritoCSCC_Cat",
        descCompDistrito : "#txtDescDistritoCSCC_Cat",
        idCompSiguiente : "#txtSectorCSCC_Cat",
        funcionDistrito : funcionAutoCompDistritoCSCC_Cat
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    cargarTablaSuministrosCSCC();
}
function funcionAutoCompProvinciaCSCC_Cat(){
    return  function(idProvincia){
        obtenerDistritosUsuario(idProvincia,"#txtDistritoCSCC_Cat", "#txtDescDistritoCSCC_Cat", "#txtSectorCSCC_Cat", 
            funcionAutoCompDistritoCSCC_Cat(idProvincia)
            );
    }
}
function funcionAutoCompDistritoCSCC_Cat(idProvincia){
    return function(idDistrito){
        obtenerSectorComercial(idProvincia, idDistrito,"#txtSectorCSCC_Cat", "#txtDescSectorCSCC_Cat", "#txtManzanaCSCC_Cat",
            function(idSectorComercial){
                obtenerManzanas(idProvincia, idDistrito, idSectorComercial, "#txtManzanaCSCC_Cat", "#txtDescManzanaCSCC_Cat", "#txtLoteCSCC_Cat");
            });
    }
}