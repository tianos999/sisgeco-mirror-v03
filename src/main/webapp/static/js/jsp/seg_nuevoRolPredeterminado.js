/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function after_ready_nuevoRolPredeterminado(esNuevo){
    if (esNuevo=="true"){
        $("#agregaRolNRP_SEG").hide();
    }
    //    ajaxListaAutoComplete("listaRoles.htm", null, "#txtIdRolNRP_SEG",  "#txtNomRolNRP_SEG", "#btnAddRolesNRP_SEG",null,false,null );
    obtieneListaRoles();
    
    
}

function obtieneListaRoles(){
    ajaxGeneral("listaRoles.htm", null, function(){        
        },function(datar){
            ejecutarSuccessDefault(datar,function(mensaje,data){
                var dataJSON = JSON.parse(data);      
                cargaDataAutoComp(dataJSON, "#txtIdRolNRP_SEG", "#txtNomRolNRP_SEG","#btnAddRolesNRP_SEG",null,1,null,function(){obtieneListaRoles();});
           
            },function(){            
            
                },function(){
            
                });
        },function(a,b, mensaje){
            setMensaje("#mensaje_ISI", mensaje, 1);
        } , function(){
            obtieneRolesxStma();
        } )    
    
    
}
function inicializaNvoRolPredeterminado(){
    inicializaComponentesNRP_SEG();
    creaTableRoldRolPre($("#tab_rolesNRP_SEG"), $("#pListRolesdeRolPre"));
}

function creaTableRoldRolPre(tabla,pie){
    var c = ['Nro Rol','Descripcion','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'];
    var cn = [   
       
    {    
        name:'id',
        index:'id',
        width:1,
        align:'center', 
        sorttype:'int',
        key:true
    },
    {    
        name:'descripcionRol',
        index:'descripcionRol',
        width:3,
        align:'center', 
        sorttype:'int'
    },
    {
        name:'btnEliminar',
        index:'btnEliminar', 
        width:1,
        align:'center'
    }
    ];

    tableToGrid(tabla, {
        colNames:c, 
        colModel:cn, 
        width:400,
        caption: 'Lista de Roles del Rol Predeterminado',
        height: 'auto', 
        sortname:'idRol',
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,        
        pager: pie
    }); 
    $(tabla).trigger('reloadGrid');
}
function inicializaComponentesNRP_SEG(){
    $("#btnGuardaNRP_SEG").button();
    $("#btnRegresaNRP_SEG").button();
    $("#btnAddRolesNRP_SEG").button();
    estilizaBoton("#btnGuardaNRP_SEG", BTN.GUARDAR);
    estilizaBoton("#btnRegresaNRP_SEG", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnAddRolesNRP_SEG",BTN.AGREGAR);
    $("#btnGuardaNRP_SEG").click(function(){
        evaluarFormRegistroNRP_SEG();
    });
    $("#btnRegresaNRP_SEG").click(function(){
        cargaDinamicoComercial($("#idFlujoNRP_SEG").val(),"regresar", $("#divNRP_SEG"));    
    });
    
    $("#btnAddRolesNRP_SEG").click(function(){
        agregaRolesdRolPredet();        
    })
   
    crearDialogMensajeConfirmacion("#dialog-GuardarNRP_SEG", null,
        function(){
            registraRolPredeterminado(); 
        },
        null,'\u00BFDESEA GUARDAR ESTE REGISTRO?');
    $("#desRolPreNRP_SEG").focus();
}

function agregaRolesdRolPredet(){
    var selected = $("#txtIdRolNRP_SEG").val();
    if(selected.length==0){
        $("#txtIdRolNRP_SEG").focus();
        return;
    }
    var tbRoldRolPre = getItemFromJQGRID("#tab_rolesNRP_SEG", selected);
    
    if(tbRoldRolPre !==null){
        
        setMensaje("#mensajeNRP_SEG", "NO SE ADMITE DUPLICIDAD DE ROLES", 3)
        return;
    }else{
        setMensaje("#mensajeNRP_SEG", "MODIFIQUE LOS DATOS PARA ACTUALIZAR ROL", 1);
    }
        
    var tbRoles ={
        id:$("#txtIdRolNRP_SEG").val(), 
        descripcionRol:$("#txtNomRolNRP_SEG").val(),
        btnEliminar:"<button class=\u0027btnRol\u0027 type=\u0027button\u0027 id='btnDelNRP_SEG'"+$("#txtIdRolNRP_SEG").val()+" onclick='eliminarFilaNRPSEG("+$("#txtIdRolNRP_SEG").val()+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>"
        
    };
    $("#tab_rolesNRP_SEG").addRowData($("#tab_rolesNRP_SEG").getGridParam('records'),tbRoles,"last");
    $("#tab_rolesNRP_SEG").trigger('reloadGrid');            
    
}
function evaluarFormRegistroNRP_SEG(){
    var evaluacion="";
    if ($.trim($("#desRolPreNRP_SEG").val()).length<=0){
        evaluacion="Faltan datos: Descripcion de Rol Predeteminado";
    }
    
    if(evaluacion.length>0){
        $("#mensajeNRP_SEG").html("<span class='lbinfo2'>"+evaluacion+"</span>");
        return;
    }
    $( "#dialog-GuardarNRP_SEG").dialog('open');
}


function registraRolPredeterminado(){
    var data;
    var arrayRoles=[];
    arrayRoles = getDataFromListaRolesNRP();
    data = new Object();
    var url;
    
    url = $.trim($("#idRolPreNRP_SEG").val().length<=0? "guardaRolPredeterminado.htm":"actualizaRolPrederminado.htm"); 
    data.idRolPre = $("#idRolPreNRP_SEG").val();
    data.descripcionRolPre=$("#desRolPreNRP_SEG").val().toUpperCase();
    data.lstaRoles =JSON.stringify(arrayRoles);
    //asignaLista
    ajaxGeneral(url, data, 
        function(){
            adcoui($("#btnGuardaNRP_SEG"),false);
            setMensaje("#mensajeNRP_SEG", "REGISTRANDO...", 1);
        },
        function(datar){
            ejecutarSuccessDefault(datar, function(mensaje, data){                
                setMensaje("#mensajeNRP_SEG", mensaje, 2);
                $("#idRolPreNRP_SEG").val(data);
                adcoui($("#btnGuardaNRP_SEG"),true);
                if($("#idRolPreNRP_SEG").val().length>0){
                    $("#txtIdRolNRP_SEG").focus();
                    $("#agregaRolNRP_SEG").show();
                }          
            }, function(mensaje){
                setMensaje("#mensajeNRP_SEG", mensaje, 1);
                adcoui("#btnGuardaNRP_SEG", true);
            }, function(mensaje){
                setMensaje("#mensajeNRP_SEG", mensaje, 1);
                adcoui("#btnGuardaNRP_SEG", true);
            });
        },  function(a,b, mensaje){
            setMensaje("#mensajeNRP_SEG", mensaje, 1);
            adcoui("#btnGuardaNRP_SEG", true);
        },  function(){        
        });
}
   
function getDataFromListaRolesNRP(){
    var listTmp= [];
    listTmp = eval($("#tab_rolesNRP_SEG").getGridParam('data'));
    var list = [];
    for(var i in listTmp){
        var srv = {};
        srv.idRol = listTmp[i].id;
        srv.desRol = listTmp[i].descripcionRol;
        list.push(srv);
    }
    return list;
}

function eliminarFilaNRPSEG(rolEsc){
    $("#tab_rolesNRP_SEG").delRowData(rolEsc);
    $("#tab_rolesNRP_SEG").trigger('reloadGrid');         
}