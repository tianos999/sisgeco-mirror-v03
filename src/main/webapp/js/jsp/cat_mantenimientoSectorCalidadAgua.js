function inicia_cat_mantenimientoSectorCalidadAgua(){
    crearComponentesMSCA_Cat();
    asignarEventosMSCA_Cat();
    crearTablaSectorMSCA_Cat();
}

function crearComponentesMSCA_Cat(){
    $("#btnNuevoSectorMSCA_Cat").button();
    estilizaBoton("#btnNuevoSectorMSCA_Cat", BTN.NUEVO);        
}

function asignarEventosMSCA_Cat(){
    $("#btnNuevoSectorMSCA_Cat").click(function(){
        cargaDinamicoComercial($("#idFlujoMSCA_Cat").val(), "accionRegistrarSector", "#divPadreSectorMSCA_Cat");                    
    }); 
}

function editarSectorMSCA_Cat(numSector){               
    cargaDinamicoComercial($("#idFlujoMSCA_Cat").val(),'accionActualizarSector','#divPadreSectorMSCA_Cat',{
        numSector:numSector
    });
}

function crearTablaSectorMSCA_Cat(){
    var tabla = "#listSectorMSCA_Cat";
    var pie = "#plistSectorMSCA_Cat";    
    var c = ['ID SECTOR','N\xB0 SECTOR','N\xB0 SUNASS', 'PROVINCIA','ID PROVINCIA','DISTRITO','ID DISTRITO','DESCRIPCI&Oacute;N', '\xBFHABIL.?','\xBFHABIL. SUNASS?'];
    var cm = [{
        name:'id',
        index:'id',
        width:0,
        key:true,
        align:'center', 
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:50,
        align:'center'
    }, {
        name: 'numeroSunass',
        index: 'numeroSunass',
        width: 50,
        align: 'center'
    }, {
        name:'provincia',
        index:'provincia',
        width:80,
        align:'center'
    },{
        name:'idProvincia',
        index:'idProvincia',
        width:0,
        align:'center', 
        hidden:true
    },
    {
        name:'distrito',
        index:'distrito',
        width:80,
        align:'center'
    },
    {
        name:'idDistrito',
        index:'idDistrito',
        width:0,
        align:'center', 
        hidden:true
    },{
        name:'desc',
        index:'desc',
        width:200,
        align:'center'
    },{
        name:'habilitado',
        index:'habilitado',
        width:40,
        align:'center'
    },{
        name:'habilitadoSunass',
        index:'habilitadoSunass',
        width:90,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:700,
        caption: 'Sector Calidad Agua',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        sortname: 'acc',
        pager: pie, 
        rownumbers:true
    });
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });
    $.addFuncBuscar(tabla);               
    $(tabla).trigger('reloadGrid');
    $(tabla)[0].triggerToolbar();
    $.addBtnImprimir(tabla);
}

function inicia_cat_mantenimientoSectorCalidadAguaDetalle(esNuevo, listaProvincias,usuarioProvincia,usuarioDistrito){    
    crearComponentesMSCAD_Cat();        
    if(esNuevo){
        asignarEventosNuevoMSCAD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito);
        $("#tituloMSCA_Cat").html("NUEVO SECTOR DE CALIDAD DE AGUA");
    }else{
        asignarEventosNoNuevoMSCAD_Cat();
        $("#txtNumSunassMSCAD_Cat").focusEnd(); 
    }    
}

function asignarEventosNuevoMSCAD_Cat(listaProvincias, usuarioProvincia,usuarioDistrito){
    saltoSiguiente("#txtNumSunassMSCAD_Cat", "#txtDescSectorMSCAD_Cat");
    saltoSiguiente("#txtDescSectorMSCAD_Cat", "#btnGuardarMSCAD_Cat", "num_car");
    $("#btnRegresarMSCAD_Cat").click(function(){
        regresarMSCAD_Cat();           
    });
    
    $("#chkHabilitadoMSCAD_Cat").click(function(){
        if($("#chkHabilitadoMSCAD_Cat").is(":checked")){
            $("#lblHabilitadoMSCAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSCAD_Cat").html("NO");
        }
    });
    
    $("#chkHabilitadoSunassMSCAD_Cat").click(function(){
        if($("#chkHabilitadoSunassMSCAD_Cat").is(":checked")){
            $("#lblHabilitadoSunassMSCAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoSunassMSCAD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSCAD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescProvinciaMSCAD_Cat",
            descripcion:"PROVINCIA"
        },
        {
            id:"#txtDescDistritoMSCAD_Cat",
            descripcion:"DISTRITO"
        },
        {
            id:"#txtDescSectorMSCAD_Cat",
            descripcion:"DESCRIPCION"
        }
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSCAD_Cat","CAMPOS FALTANTES: "+mensaje, 3 );              
            $("#txtIdProvinciaMSCAD_Cat").focus();            
        }
        else{
            $("#dialog-guardarMSCAD_Cat").dialog("open");
        }           
    });     
    
   
    var dataAutoSeleccionaProvinciaDistrito = {
        listaProvincias : listaProvincias,
        usuarioProvincia:usuarioProvincia,
        usuarioDistrito: usuarioDistrito,   
        idCompProvincia : "#txtIdProvinciaMSCAD_Cat",
        descCompProvincia : "#txtDescProvinciaMSCAD_Cat",
        idCompDistrito : "#txtIdDistritoMSCAD_Cat",
        descCompDistrito : "#txtDescDistritoMSCAD_Cat",            
        idCompSiguiente : "#txtNumSunassMSCAD_Cat"
    }
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
    limitarCajaTexto("#txtDescSectorMSCAD_Cat", 100);
}

function asignarEventosNoNuevoMSCAD_Cat(){
    saltoSiguiente("#txtNumSunassMSCAD_Cat", "#txtDescSectorMSCAD_Cat");
    saltoSiguiente("#txtDescSectorMSCAD_Cat", "#btnGuardarMSCAD_Cat", "num_car");
    $("#btnRegresarMSCAD_Cat").click(function(){
        regresarMSCAD_Cat();       
    });
    
    $("#chkHabilitadoMSCAD_Cat").click(function(){
        if($("#chkHabilitadoMSCAD_Cat").is(":checked")){
            $("#lblHabilitadoMSCAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoMSCAD_Cat").html("NO");
        }
    });
    
    $("#chkHabilitadoSunassMSCAD_Cat").click(function(){
        if($("#chkHabilitadoSunassMSCAD_Cat").is(":checked")){
            $("#lblHabilitadoSunassMSCAD_Cat").html("SI");
        } else{
            $("#lblHabilitadoSunassMSCAD_Cat").html("NO");
        }
    });
    
    $("#btnGuardarMSCAD_Cat").click(function(){   
        var prueba = [
        {
            id:"#txtDescSectorMSCAD_Cat",
            descripcion:"SECTOR"
        }           
        ];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMSCAD_Cat","CAMPOS FALTANTES: "+mensaje, 3 ); 
            $("#txtDescSectorMSCAD_Cat").focusEnd();             
        }
        else{
            $("#dialog-guardarMSCAD_Cat").dialog("open");
        }           
    });     
    
    limitarCajaTexto("#txtDescSectorMSCAD_Cat", 100);    
}

function crearComponentesMSCAD_Cat(){
    $("#btnRegresarMSCAD_Cat").button();
    $("#btnGuardarMSCAD_Cat").button();
    estilizaBoton("#btnGuardarMSCAD_Cat", BTN.GUARDAR);
    estilizaBoton("#btnRegresarMSCAD_Cat", BTN.ATRAS_REGRESAR);    
  
    crearDialogMensajeConfirmacion("#dialog-guardarMSCAD_Cat", null,
        function(){
            guardarMSCAD_Cat();
        },
        null,"\u00BF Seguro que desea guardar el Sector de Calidad de Agua ?");
}

function regresarMSCAD_Cat(){
    cargaDinamicoComercial($("#idFlujoMSCAD_Cat").val(), "regresar", "#divPadreSectorMSCA_Cat");     
}

function guardarMSCAD_Cat(){
    var dataPost ={
        esNuevo:$("#esNuevoMSCAD_Cat").val(),
        idProvincia:$("#txtIdProvinciaMSCAD_Cat").val(),
        idDistrito:$("#txtIdDistritoMSCAD_Cat").val(),
        descripcion:$("#txtDescSectorMSCAD_Cat").val(),
        numSector:$("#txtNumSectorMSCAD_Cat").val(),
        habilitado:$("#chkHabilitadoMSCAD_Cat").is(":checked"),
        habilitadoSunass:$("#chkHabilitadoSunassMSCAD_Cat").is(":checked"),
        numeroSunass:$("#txtNumSunassMSCAD_Cat").val()
    };    
    var exito = false;
    ajaxGeneral("guardarSectorCalidadAgua.htm", dataPost, function(){
        adcoui("#btnGuardarMSCAD_Cat", false);
        adcoui("#btnRegresarMSCAD_Cat", false);
    }, function(datar){
        ejecutarSuccessDefault(datar,  function(mensaje, data){
            exito = true;
            setMensaje("#mensajeMSCAD_Cat", mensaje,0);
            
            setTimeout(function(){
                regresarMSCAD_Cat();
            }, T_NORMAL);
        },  function(mensaje){
            setMensaje("#mensajeMSCAD_Cat", mensaje,0);
        },  function(mensaje){
            setMensaje("#mensajeMSCAD_Cat", mensaje,0);
        });
    },  function(a,b,errorThrow){
        setMensaje("#mensajeMSCAD_Cat", errorThrow,0);
    }, function(){
        adcoui("#btnRegresarMSCAD_Cat", !exito); 
        adcoui("#btnGuardarMSCAD_Cat", !exito);
    });
}
