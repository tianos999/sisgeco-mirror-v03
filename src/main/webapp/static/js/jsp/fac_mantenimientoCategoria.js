/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function inicia_fac_mantenimientoCategoria(){
    $("#btnNuevaCategoriaMC_Fac").button();   
    estilizaBoton("#btnNuevaCategoriaMC_Fac", BTN.NUEVO);
    
    $("#btnNuevaCategoriaMC_Fac").click(function(){
        cargaDinamicoComercial($("#idFlujoMC_Fac").val(), "accionNuevaCategoria", "#divMC_FAC");                    
    });
    
    crearTablaCategoriasMC_Fac("#listCategoriasMC_Fac", "#plistCategoriasMC_Fac");
    $("#btnNuevaCategoriaMC_Fac").focus();        
}

function editarCategoriaMC_Fac(idCategoria){        
    cargaDinamicoComercial($("#idFlujoMC_Fac").val(),'accionEditarCategoria','#divMC_FAC',{
        idCategoria: idCategoria
    });
}  

function crearTablaCategoriasMC_Fac(tabla, pie){
    var c = ['ID','CATEGOR&Iacute;A','DESCRIPCI&Oacute;N','CLASE','ABRV'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center',  
        sorttype:'int',
        hidden:true
    },{
        name:'acc',
        index:'acc',
        width:3,
        align:'center'
    },{
        name:'desc',
        index:'desc',
        width:4,
        align:'center'
    },{
        name:'descClase',
        index:'descClase',
        width:3,
        align:'center'
    },
    {
        name:'abrev',
        index:'abrev',
        width:2,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:650,
        sortname:'id',
        caption: 'Lista de Categorias',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        hidegrid: false,
        pager: pie
    });
    $(tabla).trigger('reloadGrid');      
    $.addBtnImprimir(tabla);
}


function crearComponentesMCD_Cat(listaClaseUU){
    $("#btnGuardarCategoriaMCD_Fac").button();    
    $("#btnCancelarCategoriaMCD_Fac").button(); 
    estilizaBoton("#btnGuardarCategoriaMCD_Fac", BTN.GUARDAR);
    estilizaBoton("#btnCancelarCategoriaMCD_Fac", BTN.ATRAS_REGRESAR);
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarCategoriaMCD_Fac", null,
        function(){
            guardarCategoriaMCD_Fac();
        },null,"&#191; ESTA SEGURO QUE DESEA GUARDAR LA CATEGOR&Iacute;A?");        
    crearDialogMensajeConfirmacion("#dialog-ConfirmaEliminarCategoriaMCD_Fac", null,
        function(){
            eliminarCategoriaMCD_Fac();
        },null,"&#191; ESTA SEGURO QUE DESEA ELIMINAR LA CATEGOR&Iacute;A ?");
    cargaDataAutoComp(listaClaseUU, "#txtIdClaseMCD_Fac", "#txtDescClaseMCD_Fac", "#btnGuardarCategoriaMCD_Fac", null,null, "4005");    
}

function asignarEventosMCD_Cat(){
    saltoSiguiente("#txtDescripcionMCD_Fac", "#txtAbreviaturaMCD_Fac");
    saltoSiguiente("#txtAbreviaturaMCD_Fac", "#txtIdClaseMCD_Fac");      
         
    $("#btnCancelarCategoriaMCD_Fac").click(function(){        
        cargaDinamicoComercial($("#idFlujoMCD_Fac").val(), "accionCancelarCategoria", "#divMC_FAC");                    
    });
    
    $("#btnGuardarCategoriaMCD_Fac").click(function(){        
        var prueba = [{
            id:"#txtDescripcionMCD_Fac", 
            descripcion:"DESCRIPCI&Oacute;N_DE_CATEGOR&Iacute;A"
        },{
            id:"#txtAbreviaturaMCD_Fac", 
            descripcion:"ABREVIATURA"
        },
        {
            id:"#txtDescClaseMCD_Fac", 
            descripcion:"CLASE"
        }];
        var mensaje = evaluarCamposVacios(prueba);
        if($.trim(mensaje).length!=0){
            setMensaje("#mensajeMCD_Fac", "CAMPOS FALTANTES: "+mensaje , 3);
            return;
        }                
        $("#dialog-ConfirmaGuardarCategoriaMCD_Fac").dialog("open");
    });        
}

function inicia_fac_mantenimientoCategoriaDetalle(listaClaseUU, esNuevo){
    crearComponentesMCD_Cat(listaClaseUU)
    asignarEventosMCD_Cat();    
    $("#txtDescripcionMCD_Fac").focus();
}

function guardarCategoriaMCD_Fac(){ 
    var esNuevo = ($("#txtHIdCategoriaMCD_Fac").val().length==0);
    var url = "registrarCategoria.htm"
    if(esNuevo !== true){
        url = "actualizarCategoria.htm"
    }
    var dataToSend={        
        idCategoria:$("#txtHIdCategoriaMCD_Fac").val(),
        descripcion:$("#txtDescripcionMCD_Fac").val(),
        idClaseUnidUso:$("#txtIdClaseMCD_Fac").val(),
        abreviatura:$("#txtAbreviaturaMCD_Fac").val()
    };         
    ajaxGeneral(url, dataToSend,function(){
        $("#btnGuardarCategoriaMCD_Fac").button("option","disabled",true);        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,data){
            $("#txtHIdCategoriaMCD_Fac").val(data);
            $("#txtIdCategoriaMCD_Fac").val(data);             
            $("#mensajeMCD_Fac").html(mensaje);
        }, function(mensaje){
            $("#mensajeMCD_Fac").html(mensaje);                
        }, function(mensaje){
            $("#mensajeMCD_Fac").html(mensaje);               
        });            
    }, function(jqXHR, textStatus, errorThrown){
        $("#mensajeMCD_Fac").html(errorThrown);  
    }, function(){
        $("#btnGuardarCategoriaMCD_Fac").button("option","disabled",false);      
    });
}