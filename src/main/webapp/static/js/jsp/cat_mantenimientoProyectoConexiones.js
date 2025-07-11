function inicializar_cat_mantenimientoProyectoConexiones(){
    crearComponentesMPC_Cat();
    asignarEventosMPC_Cat();
}

function crearComponentesMPC_Cat(){
    $("#btnMostrarMPC_Cat").button();
    $("#btnNuevoProyectoConexionMPC_Cat").button();
    estilizaBoton("#btnMostrarMPC_Cat", BTN.BUSCAR);
    estilizaBoton("#btnNuevoProyectoConexionMPC_Cat", BTN.NUEVO);
    cargaDataAutoComp(datosMPC_Cat.listaProvincias, "#txtIdProvinciaMPC_Cat", "#txtDescProvinciaMPC_Cat", "#txtIdDistritoMPC_Cat",
        function(idProvincia){
            obtenerDistritos(idProvincia,datosMPC_Cat.usuarioDistrito, "#txtIdDistritoMPC_Cat", "#txtDescDistritoMPC_Cat", "#btnMostrarMPC_Cat");
        });
    var dataAutoSeleccionaProvinciaDistrito = {
        usuarioProvincia: datosMPC_Cat.usuarioProvincia,
        usuarioDistrito: datosMPC_Cat.usuarioDistrito,
        usuarioZonal: datosMPC_Cat.usuarioZonal,
        idCompProvincia : "#txtIdProvinciaMPC_Cat",
        descCompProvincia : "#txtDescProvinciaMPC_Cat",
        idCompDistrito : "#txtIdDistritoMPC_Cat",
        descCompDistrito : "#txtDescDistritoMPC_Cat",
        idCompSiguiente : "#btnMostrarMPC_Cat"
    };
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    crearTablaProyectoConexionesMPC_Cat();
}

function asignarEventosMPC_Cat(){
    $("#btnMostrarMPC_Cat").click(function (){
        verificarCamposBuscarMPC_Cat();
    });
    $("#btnNuevoProyectoConexionMPC_Cat").click(function(){
        cargarMantProyectoConexionDetalleMPC_Cat();
    });
}

function verificarCamposBuscarMPC_Cat(){
    var prueba = [
        {
            id:"#txtIdProvinciaMPC_Cat",
            descripcion:"PROVINCIA"
        },

        {
            id:"#txtIdDistritoMPC_Cat",
            descripcion:"DISTRITO"
        }
    ];
    var mensaje = evaluarCamposVacios(prueba);
    if($.trim(mensaje).length !== 0){
        setMensaje("#divMensajeMPC_Cat", "CAMPOS FALTANTES: "+mensaje, MSG.FRACASO);        
    }else{
        var idProvincia = $("#txtIdProvinciaMPC_Cat").val();
        var idDistrito = $("#txtIdDistritoMPC_Cat").val();
        obtenerProyectoConexionesMPC_Cat(idProvincia,idDistrito);
    }
}

function crearTablaProyectoConexionesMPC_Cat(){
    $("#tablaProyectoConexionesMPC_Cat").jqGrid({
        datatype: "local",
        height: 'auto',
        width:'700',
        rowNum: 15,
        rowList: [15],
        colNames:['ID PROY.','NOMBRE PROYECTO','SERVICIOS','ORIG.CONEXI\xD3N', 'PROVINCIA', 'DISTRITO'],
        colModel:[
        {
            name:'idCorrProyecto',
            index:'idCorrProyecto',
            width: 4,
            search: false,
            align: 'center'
        },

        {
            name:'nombreProyecto',
            index:'nombreProyecto',
            width:10,
            align:'left',
            search:true
        },

        {
            name:'descServicio', 
            index:'descServicio',
            width:6,
            align:'center',
            search:true
        },

        {
            name:'descOrigenConexionFisicaT', 
            index:'descOrigenConexionFisicaT',
            width:5,
            align: 'center',
            search:true
        },

        {
            name:'descProvincia',
            index:'descProvincia',
            width: 5,
            align: 'center',
            search:false
        },

        {
            name:'descDistrito',
            index:'descDistrito',
            width:5,
            align:'center',
            search:false
        }
        ],
        pager: "#pTablaProyectoConexionesMPC_Cat",
        viewrecords: true,
        sortname: 'idCorrProyecto',
        caption: "PROYECTO DE CONEXIONES"
    });
    $.addBtnImprimir("#tablaProyectoConexionesMPC_Cat");
    $.addFuncBuscar("#tablaProyectoConexionesMPC_Cat");
}

function obtenerProyectoConexionesMPC_Cat(idProvincia, idDistrito){
    ajaxGeneral("obtenerProyectoConexionesByProvinciaDistrito.htm", 
    {        
        idProvincia: idProvincia,        
        idDistrito: idDistrito
    }, function(){
        $("#btnMostrarMPC_Cat").blur();
        setMensaje("#divMensajeMPC_Cat", "BUSCANDO...", MSG.INFO);
        adcoui("#btnMostrarMPC_Cat", false);
        adcoui("#btnNuevoProyectoConexionMPC_Cat", false);
        $("#tablaProyectoConexionesMPC_Cat").clearGridData();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(msg,data){
            var datat = JSON.parse(data);
            setMensaje("#divMensajeMPC_Cat", msg, MSG.INFO2);
            adcoui("#btnNuevoProyectoConexionMPC_Cat", true);
            llenarTablaProyectoConexionesMPC_Cat(datat);
        }, function(msg){
            setMensaje("#divMensajeMPC_Cat", msg, MSG.FRACASO);
        }, function(msg){
            setMensaje("#divMensajeMPC_Cat", msg, MSG.EXCEPTION);
        });
    }, function(){}, function(){
        adcoui("#btnMostrarMPC_Cat", true);
        adcoui("#btnNuevoProyectoConexionMPC_Cat", true);
    });
}

function llenarTablaProyectoConexionesMPC_Cat(data){    
    for(var i in data){
        data[i].idCorrProyecto = "<input type=\u0027button\u0027 id=\u0027btnIdCorrMPC"+i+"\u0027 class=\u0027btnTr\u0027 "
            +"onclick=\u0027mostrarDetalleProyectoConexionSeleccionado("+data[i].idCorrProyectoConexiones+")\u0027 "
            +"value=\u0027"+data[i].idCorrProyectoConexiones+"\u0027>";
    }        
    $("#tablaProyectoConexionesMPC_Cat").jqGrid('setGridParam', {
        data: data
    });
    $("#tablaProyectoConexionesMPC_Cat").trigger('reloadGrid');
}

function after_ready_cat_mantenimientoProyectoConexiones(){
    var idProvincia = $("#txtIdProvinciaMPC_Cat").val();
    var idDistrito = $("#txtIdDistritoMPC_Cat").val();
    if(idProvincia.trim() !== "" && idDistrito.trim() !== ""){        
        obtenerProyectoConexionesMPC_Cat(idProvincia, idDistrito);
    }
}

function cargarMantProyectoConexionDetalleMPC_Cat(){
    var data= {
        idProyectoConexion: $("#txtHIdProyectoConexionMPC_Cat").val()
    };
    cargaDinamicoComercial($("#idFlujoMantenimientoProyectoConexiones").val(),"accionAdminProyectoConexionesDetalle","#divMantProyectoConexionesCat",data);
}

function mostrarDetalleProyectoConexionSeleccionado(idCorrProyecto){
    $("#txtHIdProyectoConexionMPC_Cat").val(idCorrProyecto);
    cargarMantProyectoConexionDetalleMPC_Cat();
}