function inicializar_cat_asignarRutaAGrupo(listaProvincias,usuarioProvincia,usuarioDistrito,listaGrupos){    
    crearComponentesARG_Cat(listaProvincias,usuarioProvincia,usuarioDistrito,listaGrupos);    
    asignarEventosARG_Cat();
    iniciarARG_Cat();
}


function asignarEventosARG_Cat(){
    $("#btnAsignarARG_Cat").click(function(){
        $("#dialog-ConfirmaAsignaARG_Cat").dialog("open");
    });   
    
    $("#btnBuscarARG_Cat").click(function(){       
        verificarDatosBusquedaARG_Cat();
    });
      
    saltoSiguiente("#txtIdGrupoARG_Cat", "#btnBuscarARG_Cat", 'num'); 
    saltoSiguiente("#txtIdRutaARG_Cat", "#txtIdGrupoARG_Cat", 'num');   
}

function crearComponentesARG_Cat(listaProvincias,usuarioProvincia,usuarioDistrito,listaGrupos){
    $("#btnAsignarARG_Cat").button();
    estilizaBoton("#btnAsignarARG_Cat", BTN.GUARDAR);
    $("#btnBuscarARG_Cat").button(); 
    estilizaBoton("#btnBuscarARG_Cat", BTN.BUSCAR);
    crearTablaSuministrosARG_Cat();
    crearDialogMensajeConfirmacion("#dialog-ConfirmaAsignaARG_Cat", null,
        function(){
            asignarARG_Cat();
        },
        null,"SE SECUENCIARAN LOS SUMINISTROS, CON LAS NUEVAS SECUENCIAS ASIGNADAS. ESTA SEGURO DE REALIZAR ESTA ACCI&Oacute;N?");
    cargaDataAutoComp(JSON.parse(listaGrupos), "#txtIdGrupoARG_Cat", "#txtDescGrupoARG_Cat", "#txtIdRutaARG_Cat", null, null, null, function(){
        obtenerGrupos("#txtIdGrupoARG_Cat", "#txtDescGrupoARG_Cat", "#btnBuscarARG_Cat", false);        
    });
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaARG_Cat",
        descCompProvincia : "#txtDescProvinciaARG_Cat",
        idCompDistrito : "#txtIdDistritoARG_Cat",
        descCompDistrito : "#txtDescDistritoARG_Cat",            
        idCompSiguiente : "#txtIdGrupoARG_Cat",
        funcionDistrito: funcionAutoCompDistritoARG_Cat
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionAutoCompDistritoARG_Cat(idProvincia){
    return  function(idDistrito){
        obtenerRutasLecturaProvinciaDistrito(idProvincia, idDistrito, "#txtIdRutaARG_Cat", "#txtDescRutaLecturaARG_Cat", "#txtIdGrupoARG_Cat",function(idRuta,IdCorrRuta){        
        $("#txtIdCorrRutaARG_Cat").val(IdCorrRuta);
    },true,null,true);        
    };
}
function iniciarARG_Cat(){
    adcoui("#btnAsignarARG_Cat", false);
    $("#txtIdCorrRutaARG_Cat").val("");
}

function verificarDatosBusquedaARG_Cat(){
    var prueba = [
    {
        id:"#txtIdProvinciaARG_Cat",
        descripcion:"PROVINCIA"
    },

    {
        id:"#txtIdDistritoARG_Cat",
        descripcion:"DISTRITO"
    },

    {
        id:"#txtIdGrupoARG_Cat",
        descripcion:"GRUPO"
    },            

    {
        id:"#txtIdRutaARG_Cat",
        descripcion:"RUTA"
    }
    ];        
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length!=0){
        $("#mensajeARG_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
        return;
    }else{
        buscarSuministrosARG_Cat();
    }    
}

function buscarSuministrosARG_Cat(){
    var data={
        idProvincia:$("#txtIdProvinciaARG_Cat").val(),
        idDistrito:$("#txtIdDistritoARG_Cat").val(),
        idRuta:$("#txtIdCorrRutaARG_Cat").val(),
        numGrupo:$("#txtIdGrupoARG_Cat").val()
    };        
    ajaxGeneral("buscarGrupoSecuenciado_x_Ruta.htm",data, 
        function(){
            $("#mensajeARG_Cat").html("<span class='lbinfo'>BUSCANDO SUMINISTROS</span>");
            $("#btnAsignarARG_Cat").button("option","disabled",true);
            $("#btnBuscarARG_Cat").button("option","disabled",true);
            $("#listARG_Cat").clearGridData();
        }, 
        function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){   
                    $("#mensajeARG_Cat").html(mensaje);
                    var data = JSON.parse(datar);
                
                    for(var i in data){
                        data[i].nueva_num_ruta=$("#txtIdRutaARG_Cat").val();
                        data[i].nueva_corr_num_ruta = $("#txtIdCorrRutaARG_Cat").val();
                        data[i].nueva_secuencia=parseInt(i)+1;
                    }
                    
                    $("#listARG_Cat").trigger('reloadGrid');
                    $("#listARG_Cat").jqGrid('setGridParam',{
                        data: data
                    });
                    $("#listARG_Cat").trigger('reloadGrid');
                                   
                },
                function(mensaje){
                    $("#mensajeARG_Cat").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeARG_Cat").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeARG_Cat").html(errorThrow);
        }, 
        function(){
            $("#btnBuscarARG_Cat").button("option","disabled",false);
            if($("#listARG_Cat").getGridParam('records')!==0)$("#btnAsignarARG_Cat").button("option","disabled",false);
            $("#txtNumInscripcionARG_Cat").focus();            
        }); 
}

function crearTablaSuministrosARG_Cat(){
    var lastSel;
    var boo=false;
    $("#tablaARG_Cat").html("<table id='listARG_Cat'></table><div id='plistARG_Cat'></div>");
    jQuery("#listARG_Cat").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        editurl: 'clientArray',
        height: "auto",
        width:670, 
        rowNum: 5,
        rowList: [5,10,20],
        onSelectRow: function(id){            
            if(id && id!==lastSel){ 
                jQuery("#listARG_Cat").saveRow(lastSel,true,'clientArray'); 
                lastSel=id;
            }
            jQuery('#listARG_Cat').editRow(id, true); 
        },
        colNames:['N&deg; Inscripci&oacute;n','Cod Catastral','Cliente-Direcci&oacute;n','Ruta','Secuencia','Nva. Ruta','Nva.Cod.Ruta','Nva Secuencia'],
        colModel:[
        {
            name:'num_inscripcion',
            index:'num_inscripcion', 
            width:16,
            sorttype:"int",
            align:'center'
        },

        {
            name:'cod_catastral',
            index:'cod_catastral', 
            width:35,
            align:'center'
        },

        {
            name:'nombre_direccion',
            index:'nombre_direccion', 
            width:100
        },

        {
            name:'num_ruta',
            index:'num_ruta', 
            width:10,
            sorttype:"int",
            align:'center'
        },

        {
            name:'secuencia',
            index:'secuencia', 
            width:17,
            sorttype:"int",
            align:'center'
        },

        {
            name:'nueva_num_ruta',
            index:'nueva_num_ruta', 
            width:10,
            sorttype:"int",
            align:'center'
        },
        {
                name:'nueva_corr_num_ruta',
                index:'nueva_corr_num_ruta', 
                width:10,
                sorttype:"int",
                hidden: true,
                align:'center'
            },
        {
            name:'nueva_secuencia',
            index:'nueva_secuencia', 
            width:17,
            sorttype:"int",
            align:'center',
            editable:true,
            editrules:{
                number: true,
                maxValue:100, 
                required:true,
                integer:true,
                minValue:0
            },            
            formatter:'integer'
        }
        ],            
        pager: "#plistARG_Cat",
        viewrecords: true,
        modal: false,
        caption: "ASIGNACI\xd3N DE SUMINISTROS A GRUPOS"
    });
    $.addBtnImprimir("#listARG_Cat");
}

function asignarARG_Cat(){
    var dataToSend= [];
    var dataTmp= [];        
    dataTmp= eval($("#listARG_Cat").getGridParam('data'));        
    for(var i in dataTmp){
        dataToSend.push(
        {
            numInscripcion:dataTmp[i].num_inscripcion,
            numRuta:dataTmp[i].nueva_corr_num_ruta,
            secuencia:dataTmp[i].nueva_secuencia
        });
    }
    ajaxGeneral("secuenciarSuministros_x_Grupo.htm",{
        data: JSON.stringify(dataToSend)
    }, 
    function(){
        setMensaje("#mensajeARG_Cat", "ASIGNANDO GRUPOS A SUMINISTROS", 1);
        adcoui("#btnAsignarARG_Cat", false);
        adcoui("#btnBuscarARG_Cat", false);        
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){
                mensaje = replaceAll(mensaje, "lbinfo2", "lbFracaso");
                $("#mensajeARG_Cat").html(mensaje); 
                var data = JSON.parse(datar);
                $("#mensajeARG_Cat").html("<span class=\u0027lbFracaso\u0027>SUMINISTRO QUEE CAUSARON ERRORES :\u000A "+data+"</span>");
            },
            function(mensaje){
                mensaje = replaceAll(mensaje, "lbFracaso", "lbinfo2");
                $("#mensajeARG_Cat").html(mensaje);
                $("#listARG_Cat").clearGridData();
                adcoui("#btnAsignarARG_Cat", false);
                $("#listARG_Cat").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeARG_Cat").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeARG_Cat").html(errorThrow);
    }, 
    function(){
        //        adcoui("#btnAsignarARG_Cat", true);
        adcoui("#btnBuscarARG_Cat", true); 
    });
}

function addSuministroARG_Cat(suministro){
    suministro.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btnDelAGM_Mac'"+suministro.id+" onclick='delSuministroARG_Cat("+suministro.id+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listARG_Cat").addRowData(0,suministro,"first");
    $("#listARG_Cat").trigger('reloadGrid');
    $("#btnAsignarARG_Cat").button("option","disabled",false);                     
}

function delSuministroARG_Cat(id){
    $("#listARG_Cat").delRowData(id);
    $("#listARG_Cat").trigger('reloadGrid');
    if($("#listARG_Cat").getGridParam('records')===0){
        $("#btnAsignarARG_Cat").button("option","disabled",true);
    } 
}

