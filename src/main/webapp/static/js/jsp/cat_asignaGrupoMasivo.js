var suministroAGM_Cat=null;
function inicializar_cat_asignaGrupoMasivo(listaGrupos){
    $("#btnAsignarAGM_Cat").button();
    estilizaBoton("#btnAsignarAGM_Cat", BTN.GUARDAR);
    $("#btnAgregarAGM_Cat").button(); 
    estilizaBoton("#btnAgregarAGM_Cat", BTN.AGREGAR);
    buscaEscogeSuministro({
        input:'#txtNumInscripcionAGM_Cat',
        btn:'#btnAgregarAGM_Cat'
    });
    $("#btnAgregarAGM_Cat").click(function(){
        var numInscripcion = $("#txtNumInscripcionAGM_Cat").val();
        var prueba = [        
        {
            id:"#txtIdGrupoAGM_Cat",
            descripcion:"GRUPO"
        },            

        {
            id:"#txtNumInscripcionAGM_Cat",
            descripcion:"NUMERO_INSCRIPCION"
        }
        ];        
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            $("#mensajeAGM_Cat").html("<span class='lbFracaso'> CAMPOS FALTANTES: "+mensaje+"</span>");
            return;
        }
            
        if(!isNumeric(trim(numInscripcion))){
            $("#mensajeAGM_Cat").html("<span class='lbFracaso'>INGRESE N&Uacute;MERO DE INSCRIPICI&Oacute;N</span>");
            $("#txtNumInscripcionAGM_Cat").focus();
            return ;
        }
        var sumi = getItemFromJQGRID("#listAGM_Cat", numInscripcion);        
        if(sumi !==null){
            $("#mensajeAGM_Cat").html("<span class='lbFracaso'>SUMINISTRO REPETIDO: NO SE ADMITE DUPLICIDAD </span>");
            $("#txtNumInscripcionAGM_Cat").focus();
            return;
        }
        ajaxGeneral("verificaSuministroGrupo.htm",{
            numInscripcion:numInscripcion            
        }, 
        function(){
            $("#mensajeAGM_Cat").html("<span class='lbinfo'>BUSCANDO SUMINISTRO</span>");
            $("#btnAsignarAGM_Cat").button("option","disabled",true);
            $("#btnAgregarAGM_Cat").button("option","disabled",true);
            adco("#chkGrupoImpresionRecibosAGM_Cat", false);
        }, 
        function(datare){
            ejecutarSuccessDefault(datare,
                function(mensaje,datar){                
                    var data = JSON.parse(datar);
                    data.id=data.numInscripcion;
                    $("#mensajeAGM_Cat").html(mensaje);                    
                    data.numGrupo=Number($("#txtIdGrupoAGM_Cat").val());
                    data.grupo=$("#txtDescGrupoAGM_Cat").val();                
                    addSuministroAGM_Cat(data);
                    adco("#chkGrupoImpresionRecibosAGM_Cat", true);
                },
                function(mensaje){
                    $("#mensajeAGM_Cat").html(mensaje);
                },
                function(mensaje){
                    $("#mensajeAGM_Cat").html(mensaje);
                });
        },
        function(a,b,errorThrow){
            $("#mensajeAGM_Cat").html(errorThrow);
        }, 
        function(){
            $("#btnAgregarAGM_Cat").button("option","disabled",false);
            if($("#listAGM_Cat").getGridParam('records')!==0)$("#btnAsignarAGM_Cat").button("option","disabled",false);
            $("#txtNumInscripcionAGM_Cat").focus();            
        });    
    });
    $("#btnAsignarAGM_Cat").click(function(){
        $("#dialog-ConfirmaAsignaAGM_Cat").dialog("open");
    });   
    
    $("#txtNumInscripcionAGM_Cat").focus(function(){
        $(this).select()
    }); 
    cargarGrupoAGM_Cat(listaGrupos)
    saltoSiguiente("#txtNumInscripcionAGM_Cat", "#btnAgregarAGM_Cat", 'num');
    adco("#chkGrupoImpresionRecibosAGM_Cat", false);
}

function cargarGrupoAGM_Cat(listaGrupos){
    var miListaGrupoAutoComp = [];
    for(var i in listaGrupos){
        var miGrupoAutoComp = {};
        miGrupoAutoComp.id=listaGrupos[i].numGrupo;
        miGrupoAutoComp.descripcion=listaGrupos[i].descripcion;
        miListaGrupoAutoComp.push(miGrupoAutoComp);
    }
    cargaDataAutoComp(miListaGrupoAutoComp, "#txtIdGrupoAGM_Cat", "#txtDescGrupoAGM_Cat", "#txtNumInscripcionAGM_Cat",function(){
        cambiarGrupoATablaSuministroGrupo();
    },null, null, function(){
        obtenerGrupos("#txtIdGrupoAGM_Cat", "#txtDescGrupoAGM_Cat", "#txtNumInscripcionAGM_Cat", false);
    });
}

function asignarAGM_Cat(){
    var dataToSend= [];
    var dataTmp= [];        
    dataTmp= eval($("#listAGM_Cat").getGridParam('data'));        
    for(var i in dataTmp){
        dataToSend.push({
            numInscripcion:dataTmp[i].id,
            numGrupo:dataTmp[i].numGrupo,
            nombre:""
        });
    }
    ajaxGeneral("asignarGruposASuministros.htm",{
        data: JSON.stringify(dataToSend),
        grupoParaImpresionRecibos: valch("#chkGrupoImpresionRecibosAGM_Cat")
    }, 
    function(){
        $("#mensajeAGM_Cat").html("<span class='lbinfo'>ASIGNANDO GRUPOS A SUMINISTROS</span>");
        $("#btnAsignarAGM_Cat").button("option","disabled",true);
        $("#btnAgregarAGM_Cat").button("option","disabled",true);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare,
            function(mensaje,datar){          
                mensaje = replaceAll(mensaje, "lbinfo2", "lbFracaso");
                $("#mensajeAGM_Cat").html(mensaje); 
                var data = JSON.parse(datar);
                $("#mensaje2AGI_Cat").html("<span class=\u0027lbFracaso\u0027>SUMINISTROS NO ASIGNADOS:\u000A "+data+"</span>");
            },
            function(mensaje){
                mensaje = replaceAll(mensaje, "lbFracaso", "lbinfo2");
                $("#mensajeAGM_Cat").html(mensaje);
                $("#txtIdGrupoAGM_Cat").val("");
                $("#txtDescGrupoAGM_Cat").val("");
                $("#txtNumInscripcionAGM_Cat").val("");                
                $("#listAGM_Cat").clearGridData();
                $("#btnAsignarAGM_Cat").button("option","disabled",true);
                $("#listAGM_Cat").trigger('reloadGrid');
            },
            function(mensaje){
                $("#mensajeAGM_Cat").html(mensaje);
            });
    },
    function(a,b,errorThrow){
        $("#mensajeAGM_Cat").html(errorThrow);
    }, 
    function(){
        $("#btnAsignarAGM_Cat").button("option","disabled",true);
        $("#btnAgregarAGM_Cat").button("option","disabled",false);
        $("#txtIdGrupoAGM_Cat").focus();
    });
}

function addSuministroAGM_Cat(suministro){
    suministro.btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 id='btnDelAGM_Mac'"+suministro.id+" onclick='delSuministroAGM_Cat("+suministro.id+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    $("#listAGM_Cat").addRowData(0,suministro,"first");
    $("#listAGM_Cat").trigger('reloadGrid');
    $("#btnAsignarAGM_Cat").button("option","disabled",false);                     
}

function delSuministroAGM_Cat(id){    
    $("#listAGM_Cat").delRowData(id);
    $("#listAGM_Cat").trigger('reloadGrid');
    if($("#listAGM_Cat").getGridParam('records')===0){
        $("#btnAsignarAGM_Cat").button("option","disabled",true);
    } 
}
    
function crearComponentesAGM_Cat(){        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaAsignaAGM_Cat", null,
        function(){
            asignarAGM_Cat();
        },
        null,"&iquest;ESTA SEGURO DE ASIGNAR LOS SUMINISTROS AL GRUPOS?<br /> PARA ACTUALIZAR EL GRUPO DE UN SUMINISTRO VAYA A &lsquo;ASIGNAR GRUPO INDIVIDUAL&lsquo;");
    $("#tablaAGM_Cat").html("<table id='listAGM_Cat'></table><div id='plistAGM_Cat'></div>");
    jQuery("#listAGM_Cat").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',
        height: "auto",
        width:470, 
        heigth:125,
        rowNum: 10,
        rowList: [5,10],
        colNames:['N&deg; Inscripci&oacute;n','Cliente','N&deg;Grupo','Grupo','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel:[
        {
            name:'id',
            index:'id', 
            width:6,sorttype:"int",
            align:'center'
        },

        {
            name:'nombre',
            index:'nombre', 
            width:25
        },

        {
            name:'numGrupo',
            index:'numGrupo', 
            width:4,sorttype:"int",
            align:'center'
        },

        {
            name:'grupo',
            index:'grupo', 
            width:10,
            align:'center'
        },

        {
            name:'btnEliminar',
            index:'btnEliminar', 
            width:3,
            align:'center'
        }
        ],
        pager: "#plistAGM_Cat",
        viewrecords: true,

        caption: "ASIGNACI\xd3N DE SUMINISTROS A GRUPOS"
    });   
    $("#btnAsignarAGM_Cat").button("option","disabled",true);
}
function cambiarGrupoATablaSuministroGrupo(){     
     var data= [];        
    data= eval($("#listAGM_Cat").getGridParam('data'));
    if(data.length>0){
        var numGrupo=$("#txtIdGrupoAGM_Cat").val();
        var grupo= $("#txtDescGrupoAGM_Cat").val();
        for(var i in data){
             data[i].numGrupo=numGrupo;
             data[i].grupo=grupo;
        }
        $("#listAGM_Cat").clearGridData();
        $("#listAGM_Cat").jqGrid('setGridParam',{
                data:data
        });
        $("#listAGM_Cat").trigger('reloadGrid');
    }    
}
function after_ready_cat_asignaGrupoMasivo(){
    crearComponentesAGM_Cat();
    $("#txtIdGrupoAGM_Cat").focus();
}