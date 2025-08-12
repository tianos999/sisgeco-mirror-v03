function inicializar_med_consultarSuministroPorCodLect(){
    $("#btnBuscarCSCL_Med").button();
    estilizaBoton("#btnBuscarCSCL_Med",BTN.BUSCAR);
    saltoSiguiente("#chkRangoCSCL_Med", "#txtAnioIniCSCL_Med");
    $("#radConsulProvDistCSCL_Med").change(function(){
        $("#tituloCSCL_Med").html("CONSULTAR POR PROVINCIA Y DISTRITO");
        $("#hddOpConsultaCSCL_Med").val("1");
        $("#divConsulta1CSCL_Med").show();
        $("#divConsulta2CSCL_Med").hide();
        $(".rstConsultarOp2CSCL_Med").each(function(){
            $(this).val("")
            });
        $(".rstConsultarOp3CSCL_Med").each(function(){
            $(this).val("")
            });
    });

    $("#radConsulPeriodoCSCL_Med").change(function(){
        $("#tituloCSCL_Med").html("CONSULTAR POR PERIODO");
        $("#hddOpConsultaCSCL_Med").val("2");
        $("#chkRangoCSCL_Med").focus();
        $("#divConsulta2CSCL_Med").show();
        $("#divConsulta1CSCL_Med").hide();
        $(".rstConsultarOp1CSCL_Med").each(function(){
            $(this).val("")
            });
    });

    $("#btnBuscarCSCL_Med").click(function(){
        buscarSuministrosPorCodMedastral();
    });

    $("#chkRangoCSCL_Med").change(function(){
        if($("#chkRangoCSCL_Med").is(":checked")){
            $("#hddOpConsultaCSCL_Med").val("3");
            $(".ocul").each(function(){
                $(this).show();
            });
        }else{
            $("#hddOpConsultaCSCL_Med").val("2");
            $(".rstConsultarOp3CSCL_Med").each(function(){
                $(this).val()
                });
            $(".ocul").each(function(){
                $(this).hide();
            });
        }
    });
}
function buscarSuministrosPorCodMedastral(){
    var op = $("#hddOpConsultaCSCL_Med").val();
    var compCodMed = [];
    var anioInicio;
    var mesInicio;
    switch(op){
        case "1":
            compCodMed.push(

            {
            id:"#txt_id_anioPeriodoCSCL_Med" , 
            descripcion : "A&Ntilde;O_PERIODO"
        },

        {
            id:"#txt_id_mesPeriodoCSCL_Med" , 
            descripcion : "MES_PERIODO"
        },

        {
            id:"#txtIdProvinciaCSCL_Med" , 
            descripcion : "PROVINCIA"
        },

        {
            id:"#txtIdDistritoCSCL_Med" , 
            descripcion : "DISTRITO"
        },

        {
            id:"#txtIdCicloCSCL_Med" , 
            descripcion : "CICLO"
        });
        anioInicio=$("#txt_id_anioPeriodoCSCL_Med").val();
            mesInicio= $("#txt_id_mesPeriodoCSCL_Med").val();
            break;
        case "2":
            compCodMed.push({
            id:"#txtAnioIniCSCL_Med" , 
            descripcion : "A&Ntilde;O"
        },

        {
            id:"#txtMesIniCSCL_Med" , 
            descripcion : "MES"
        });
        anioInicio=$("#txtAnioIniCSCL_Med").val();
            mesInicio= $("#txtMesIniCSCL_Med").val();
            break;
        case "3":
            compCodMed.push({
            id:"#txtAnioIniCSCL_Med" , 
            descripcion : "A&Ntilde;O_INICIO"
        },

        {
            id:"#txtMesIniCSCL_Med" , 
            descripcion : "MES_INICIO"
        },

        {
            id:"#txtAnioFinCSCL_Med" , 
            descripcion : "AÑO _FIN"
        },

        {
            id:"#txtMesFinCSCL_Med" , 
            descripcion : "MES_FIN"
        });
        anioInicio=$("#txtAnioIniCSCL_Med").val();
            mesInicio= $("#txtMesIniCSCL_Med").val();
            break;
    }       
    var mensaje = evaluarCamposVacios(compCodMed);
    if($.trim(mensaje).length!=0)            
    {
        $("#msjConsultarSumPorCodLect").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
        return;
    }

    ajaxGeneral("consultarSuministrosPorCodLect.htm", {
        idProvincia:$("#txtIdProvinciaCSCL_Med").val(),
        idDistrito:$("#txtIdDistritoCSCL_Med").val(),
        idCiclo:$("#txtIdCicloCSCL_Med").val(),
        anioInicio :anioInicio,
        mesInicio:mesInicio,
        anioFin:$("#txtAnioFinCSCL_Med").val(),
        mesFin:$("#txtMesFinCSCL_Med").val(),
        opcion: op
    }, function(){
        $("#btnBuscarCSCL_Med").button("option","disabled",true);
        $("#listSuministrosCSCL_Med").clearGridData();
        $("#btnBuscarCSCL_Med").blur();        
        setMensaje("#msjConsultarSumPorCodLect","BUSCANDO...",1);

    }, function(datar){
        ejecutarSuccessDefault(datar,
            function(mensaje, datar){
                var data = JSON.parse(datar);
                $("#msjConsultarSumPorCodLect").html(mensaje);
                $("#listSuministrosCSCL_Med").jqGrid('setGridParam',{
                    data: data
                });
                $("#listSuministrosCSCL_Med").trigger('reloadGrid');
            }, function(mensaje){
                $("#msjConsultarSumPorCodLect").html(mensaje);
            }, function(mensaje){
                $("#msjConsultarSumPorCodLect").html(mensaje);
            });           
    }, function(){
        }, function(){
            $("#btnBuscarCSCL_Med").button("option","disabled",false);
        });
}

function cargarTablaSuministrosCSCL(datar){
    $("#divTablaSuministroCSCL_Med").html("<table id='listSuministrosCSCL_Med'></table><div id='plistSuministrosCSCL_Med'></div>");
    
    jQuery("#listSuministrosCSCL_Med").jqGrid({
        data:datar,
        datatype: "local",
        height: 'auto',
        width:680,
        rowNum: 15,
        rowList: [10],
        colNames:['Suministro','Periodo A&ntilde;o','Periodo Mes','Tipo Lect','Distrito', 'Provincia'],
        colModel:[ 
        {
            name:'numInscripcion',
            index:'numInscripcion',
            width:2,sorttype:"int",
            align:'center'
        },
{
            name:'periodoAnio',
            index:'periodoAnio',
            width:3,sorttype:"int",
            align:'center'
        },
{
            name:'periodoMes',
            index:'periodoMes', 
            width:3, sorttype:"int",
            align:'center'
        },
{
            name:'idTipoLectura', 
            index:'idTipoLectura', 
            width:5, 
            align:'center'
        },
{
            name:'descDistrito', 
            index:'descDistrito', 
            width:5, 
            align:'center'
        },

        {
            name:'descProvincia', 
            index:'descProvincia', 
            width:5, 
            align:'center'
        },
        ],
        pager: "#plistSuministrosCSCL_Med",
        viewrecords: true,
        hidegrid: false, 
        sortname: 'cod_Medastral',
        caption: "Tabla Suministros"
    });
    $.addBtnImprimir("#listSuministrosCSCL_Med");
}
function after_ready_med_consultarSuministroPorCodLect(listaAnio,listaMes,listaProvincias,
    usuarioProvincia,usuarioDistrito,usuarioZonal){
    cargaDataAutoComp(listaProvincias, "#txtIdProvinciaCSCL_Med", "#txtDescProvinciaCSCL_Med", "#txtIdDistritoCSCL_Med", 
        function(idProvincia){
            obtenerDistritos(idProvincia,usuarioDistrito,"#txtIdDistritoCSCL_Med", "#txtDescDistritoCSCL_Med", "#txtIdCicloCSCL_Med", function(idDistrito){
                obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCSCL_Med", "#txtDescCicloCSCL_Med", "#btnBuscarCSCL_Med");
            });
        });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        usuarioZonal: usuarioZonal,
        idCompProvincia : "#txtIdProvinciaCSCL_Med",
        descCompProvincia : "#txtDescProvinciaCSCL_Med",
        idCompDistrito : "#txtIdDistritoCSCL_Med",
        descCompDistrito : "#txtDescDistritoCSCL_Med",
        idCompCiclo : "#txtIdCicloCSCL_Med",
        descCompCiclo : "#txtDescCicloCSCL_Med"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);

    cargaDataAutoComp(listaAnio, "#txtAnioIniCSCL_Med", "#txtAnioIniCSCL_Med", "#txtMesIniCSCL_Med",null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtMesIniCSCL_Med", "#txtMesIniCSCL_Med", "#txtAnioFinCSCL_Med", null,null, "20002");
    cargaDataAutoComp(listaAnio, "#txtAnioFinCSCL_Med", "#txtAnioFinCSCL_Med", "#txtMesFinCSCL_Med",null, null, "20001");
    cargaDataAutoComp(listaMes, "#txtMesFinCSCL_Med", "#txtMesFinCSCL_Med", "#btnBuscarCSCL_Med",null, null, "20002");
    cargaDataAutoComp(listaMes,"#txt_id_mesPeriodoCSCL_Med" ,"#txt_desc_mesPeriodoCSCL_Med","#txt_id_anioPeriodoCSCL_Med",null, null, "20002");
    cargaDataAutoComp(listaAnio,"#txt_id_anioPeriodoCSCL_Med" ,"#txt_desc_anioPeriodoCSCL_Med","#txtIdProvinciaCSCL_Med",null, null, "20001");
    cargarTablaSuministrosCSCL();
    $("#chkRangoCSCL_Med").change();
    $("#radConsulProvDistCSCL_Med").change();
}