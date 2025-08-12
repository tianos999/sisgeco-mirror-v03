var mensajeCargando='CARGANDO DATOS ...';
var mensaBAmin='La cantidad m\xEDnima de d\xEDgitos del c\xF3digo del Medidor es 6';
var ajaxloading="<p class='lblinfo2' style='margin-top:100px;width:100%;'>Cargando...</p><p align='center' ><img src='resources/imagenes/loading_ajax.gif'></p>";
var ajaxloadingProceso="<p class='lblinfo2' style='margin-top:100px;width:100%;'>Procesando...</p><p align='center'><img src='resources/imagenes/loading_process.gif'></p>";
var ajaxloadingTabla = "<p align='center' style='margin-top:50px;'><img src='imagenes/loading_grid.gif'></p>";  
var mensajeNoEncontrado ="<p></p><b>ERROR : ENLACE NO ENCONTRADO</b><br/><img src='imagenes/warning.jpg' width='250'>";
var msjErrorJSONData ="<span class='lbExcpErr'>ERROR DE DATA: LOS DATOS OBTENIDOS SON INV&Aacute;LIDOS</span>";
var globalSolicitudAtender;
var globalConvenioBuscar;

//var CROQUIS_VACIO="data:image/png;base64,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";
function permite(elEvento, permitidos) {
    // Variables que definen los caracteres permitidos
    var numeros = "0123456789";
    var caracteres = "abcdefghijklmn\xF1opqrstuvwxyzABCDEFGHIJKLMN\xD1OPQRSTUVWXYZ";
    var numeros_caracteres = numeros + caracteres;
    var teclas_especiales = [8,32,9,35,36,37,39,46,110,190,42,45];
    var aceptado = false;
    // Seleccionar los caracteres a partir del parametro de la funcion
    switch(permitidos) {
        case 'num':
            permitidos = numeros;
            break;
        case 'car':
            permitidos = caracteres; 
            aceptado=true;
            break;
        case 'num_car':
            permitidos = numeros_caracteres;
            aceptado=true;
            break;
    }
    // Obtener la tecla pulsada
    var evento = elEvento || window.event;
    var codigoCaracter = evento.charCode || evento.keyCode;
    var caracter = String.fromCharCode(codigoCaracter);
    // Comprobar si la tecla pulsada es alguna de las teclas especiales
    // (teclas de borrado y flechas horizontales)
    var tecla_especial = false;
    // para ? ?
    
    if((elEvento.which==241 ||elEvento.which==209)&&aceptado){        
        return true;
    }
    
    for(var i in teclas_especiales) {
        if(codigoCaracter == teclas_especiales[i] && evento.shiftKey !=1) {
            tecla_especial = true;
            break;
        }
    }
    return permitidos.indexOf(caracter)  != -1 || tecla_especial;
}

function gotoHead (){
    $('html,body').animate({
        scrollTop:'0px'
    }, 200);
}

function gotoElement(idElemento) {
    $('html,body').animate({
        scrollTop: ($(idElemento).position().top + 105)//110 alto (-5) margen
    }, 200);
}

/*
 *@function ParseId
 *@param id: es el id a parsear
 *@param nd: numero de digitos que se necesita junto a los ceros
 *@description llena de ceros ("0") a la izquierda del id y retorna la cantidad de digitos
 *@return el id parseado
 */
function parseId(id, nd){
    var  c = "";
    for(var i =0; i<nd;i++){
        c= c.concat("0");
    } 
    var cid = c.concat(id);
    cid = cid.substr(cid.length-nd, nd);
    return cid;
}

function cargaDinamicoComercial_nuevoTab(url,accion,numTabi,contenedor, id_objeto,parametros){
    var param = (parametros  !== undefined && parametros  !== "" && parametros  !== null) ? parametros: "";
    param.idObjeto = id_objeto;
    $.ajax({
        type: 'POST',
        async:true,
        data: $.param(param),
        url: url+"&_eventId="+accion,
        beforeSend: function(){
            $(contenedor).css("height", "750px");
            $(contenedor).html(ajaxloading);
        },
        success: function(datar){
            $(contenedor).html("<div align='center'>"+datar+"</div>");
            if(numTabi !==null){ 
                $("#tabs_admin_med").tabs('option', 'selected',numTabi);
            }
        },
        complete:function(){
            desbloqueaContenedor(contenedor);
            $(contenedor).css("height", "auto");
        },
        statusCode: {
            404: function() {
                $(contenedor).html(mensajeNoEncontrado);
            }
        }
    });
}

function cargaDinamicoComercial_conFuncion(url,accion,contenedor,parametros, funcionAntes ,funcionExito,functionComplete ){
    var param = (parametros  !== undefined && parametros  !== null && parametros  !== "") ?  $.param(parametros) : "";
    var rptacdc=$.ajax({
        type: 'POST',
        data: param,
        async:true,
        url: url+"&_eventId="+accion,
        beforeSend: function(){
            $(contenedor).html(ajaxloading);
            $(contenedor).css("height", "750px");
            funcionAntes();
        },
        success: function(datar){
            funcionExito();
            $(contenedor).html("<div align='center'>"+datar+"</div>");
        },
        complete:function(){
            functionComplete ();
            $(contenedor).css("height", "auto");
        },
        statusCode: {
            404: function() {
                $(contenedor).html(mensajeNoEncontrado);
            }
        }
    });
    return rptacdc;
}

function cargaDinamicoComercial(url,accion,contenedor,parametros){
    var param = (parametros  !== undefined && parametros  !==null && parametros  !== "") ?  $.param(parametros) : "";
    var acc =(accion  !== undefined && accion  !== "" && accion  !== null) ?  ("&_eventId="+accion):"" ;
    var rptacdc=$.ajax({
        type: 'POST',
        data: param,
        async:true,
        url: url+""+acc,
        beforeSend: function(){
            $(contenedor).css("height", "750px");
            $(contenedor).html(ajaxloading);
        },
        success: function(datar){
            $(contenedor).html("<div align='center'>"+datar+"</div>");
            gotoHead();
        },
        complete:function(){
            $(contenedor).css("height", "auto");
        },
        statusCode: {
            404: function() {
                $(contenedor).html(mensajeNoEncontrado);
            }
        }
    });
    return rptacdc;
}

function evaluarCamposVacios(campos,nopasa,noSubir,esModal){
    var salida ="";
    var faltan = false;
    var compFoco = "";
    if(nopasa===null||nopasa===undefined){
        for(var i in campos){
            salida = salida + evaluarCampoVacio(campos[i]);
            if(faltan ===false &&  $.trim(salida).length>0){
                faltan = true;
                compFoco = campos[i].id;
            }
        }
    }else{
        for(var ii in campos){
            if($.trim($(campos[ii].id).val())===nopasa || $.trim($(campos[ii].id).val()).length===0){
                salida = salida +campos[ii].descripcion+" ";
            }
            salida = salida +"";
        }
    }
    var tamanio = salida.split(" ").length;
    if(tamanio >1){
        salida = $.trim(salida);
        salida = replaceAll(salida, " ", "*");
        salida = replaceAll(salida, "*", ", ");
        salida = replaceAll(salida, "_", " ");
    }
    
    if(salida.length!=0 && (noSubir===null||noSubir===undefined)){
        if(!esModal) gotoHead();        
    }
    if(faltan === true) $(compFoco).focus();    
    return salida;
}
function evaluarChecksMarcados(checks,cadena,mensaje){
    var salida="";
    var tamanio = checks.length;
    var contador = 0;
    if(tamanio > 0){
        for(var i in checks){
            if(!$(checks[i].id).is(":checked")){
                contador++;
            }
        }
        mensaje = $.trim(cadena).length!=0 ? ","+mensaje:mensaje;
        
        salida = contador == tamanio ? mensaje:"";
    }
    
    return salida;
}

function evaluarCampoVacio(campo){
    if($.trim($(campo.id).val()).length ===0){
        return campo.descripcion+" ";
    }
    return "";
}

/*
 *
 *@description usar    var   BTN.*
 *@param tipo : 1 (buscar) -- BTN.BUSCAR
 *@param tipo : 2 (guardar)-- BTN.GUARDAR
 *@param tipo : 3 (editar)-- BTN.EDITAR
 *@param tipo : 4 (eliminar)-- BTN.ELIMINAR
 *@param tipo : 5 (nuevo)-- BTN.NUEVO
 *@param tipo : 6 (cancelar)-- BTN.CANCELAR
 *@param tipo : 7 (imprimir)-- BTN.IMPRIMIR
 *@param tipo : 8 (siguiente)-- BTN.SIGUIENTE
 *@param tipo : 9 (atras, regresar)-- BTN.ATRAS_REGRESAR
 *@param tipo : 10 (agregar)-- BTN.AGREGAR
 *@param tipo : 11 (generar)-- BTN.GENERAR
 *@param tipo : 12 (subir archivo)-- BTN.SUBIR_ARCHIVO
 *@param tipo : 13 (descargar archivo)-- BTN.DESCARGAR_ARCHIVO
 *@param tipo : 14 (aceptar)-- BTN.ACEPTAR
 *@param tipo : 15 (atender, eviar correo)-- BTN.ATENDER_ENVIAR
 *@param tipo : 16 (actualizar, recargar, refrescar)-- BTN.ACTUALIZAR_RECARGAR
 *@param tipo : 17 (inicia sesion, seguridad)-- BTN.INICIAR_SESION_SEGURIDAD
 */
function estilizaBoton (inputBoton,tipo){
    var clase;
    switch(tipo){
        case BTN.BUSCAR:
            clase = 'ui-icon-search';
            break;
        case BTN.GUARDAR:
            clase = 'ui-icon-disk';
            break;   
        case BTN.EDITAR:
            clase = 'ui-icon-pencil';
            break;
        case BTN.ELIMINAR:
            clase ='ui-icon-trash';
            break;  
        case BTN.NUEVO:
            clase = 'ui-icon-document';
            break;   
        case BTN.CANCELAR:
            clase ='ui-icon-close';
            break;
        case BTN.IMPRIMIR:
            clase ='ui-icon-print';
            break;
        case BTN.SIGUIENTE :
            clase ='ui-icon-carat-1-e';
            break;
        case BTN.ATRAS_REGRESAR :
            clase ='ui-icon-carat-1-w';
            break;
        case BTN.AGREGAR :
            clase ='ui-icon-plus';
            break;
        case BTN.GENERAR :
            clase ='ui-icon-gear';
            break;
        case BTN.SUBIR_ARCHIVO :
            clase ='ui-icon-circle-arrow-n';
            break;
        case BTN.DESCARGAR_ARCHIVO :
            clase ='ui-icon-circle-arrow-s';
            break;
        case BTN.ACEPTAR :
            clase ='ui-icon-check';
            break;
        case BTN.ATENDER_ENVIAR :
            clase ='ui-icon-mail-closed';
            break;
        case BTN.ACTUALIZAR_RECARGAR :
            clase ='ui-icon-arrowrefresh-1-s';
            break;
        case BTN.INICIAR_SESION_SEGURIDAD:
            clase='ui-icon-locked';
            break;
    }
    $(inputBoton).button( "option", "icons", {
        primary: clase
    });
}

function limitarCajaTexto(id, max){
    var funcionLimitar = function(){
        if($(id).length<max ){
            $(id).val($(id).val().substr(0, max));
        }
    };
    $(id).keydown(funcionLimitar);
    $(id).blur(funcionLimitar);
}

function quitarBotonCloseDialogo(id_dialog){
    $(id_dialog).parent().children().children('.ui-dialog-titlebar-close').hide();
}
//Funcion que devuelve si un checkbox o radio esta seleccionado o no
function valch(checkbox){
    return $(checkbox).is(':checked');
}
//Funcion para marcar/desmarcar un checkbox
function mdch(componente,op){
    $(componente).attr('checked',op);
}

/*
 *@description Funcion que deshabilita los tabs 
 *@augments
 *@param tab idTab 
 *@param tabsDeshabilitar indices de tabs deshabilitar, si arrray es vacio entonces se habilitan todos
 */
function dhTabs(tab, tabsDeshabilitar){
    $(tab).tabs({
        disabled: tabsDeshabilitar
    });
}

/*
 *@description Funcion que deshabilita los tabs 
 *@augments
 *@param tab idTab 
 *@param indiceTab indice del tab a seleccionar
 */
function selTab(tab, indiceTab){
    $(tab).tabs("option", "selected", indiceTab );
}

/*Funcion que activa o desactiva un componente
 *componente = control a desactivar
 *op = true (activar) o false (desactivar)
 */
function adco (componente,op){
    $(componente).attr('disabled',!op);
}
//Igual que la anterior pero para botones UI
function adcoui (componente,op){
    $(componente).button('option','disabled',!op);
}
function radco (componente,op){
    $(componente).attr('readonly',op);
}
function bch(componente){
    $(componente).bind('click',function(event){
        this.checked= !this.checked;
        return false;
    });
}

function esn(string, noUp){
    if(noUp === true){
        return (string === null || string.length ===0 )? null : $.trim(string);
    }else{
        return (string === null || string.length ===0 )? null : $.trim(string).toUpperCase();
    }
}

function permiteOnkeyDown(elEvento, permitidos, idDiv, text) {
    var teclas_especiales = [8, 13, 32, 9, 35, 36, 37, 39, 38, 40, 46, 110, 113, 114, 115, 190, 54];//Se agrego 115 porque en las cajas autocompletable se requiere el F4 para actualizar
    var letras = [65, 90];
    var numeros = [48, 57, 96, 105];
    var evento = elEvento || window.event;
    var codigoCaracter = evento.charCode || evento.keyCode;
    var tecla_guion = (evento.charCode) ? 173 : 109;    
    var tecla_punto = (evento.charCode) ? 110 : 190;
    var tecla_coma = 188;
    var tecla_especial = false;
    
    if (permitidos == 'all')
        return true;

    if (elEvento.ctrlKey === true && codigoCaracter === 86) return true;
    if (elEvento.ctrlKey === true && codigoCaracter === 67) return true;
    if (codigoCaracter >= letras[0] && codigoCaracter <= letras[1])
        if (permitidos == 'num_car' || permitidos == 'car' || permitidos == 'num_car_guion' || permitidos == 'num_car_coma' || permitidos == 'num_car_guion_coma') return true;
    if (codigoCaracter >= numeros[0] && codigoCaracter <= numeros[1] && elEvento.shiftKey === false)
        if (permitidos == 'num_car' || permitidos == 'num' || permitidos == 'num_car_guion' || permitidos == 'num_car_coma' || permitidos == 'num_car_guion_coma' || permitidos == 'num_punto_coma' || permitidos == 'num_punto_guion') return true;
    if (codigoCaracter >= numeros[2] && codigoCaracter <= numeros[3])
        if (permitidos == 'num_car' || permitidos == 'num' || permitidos == 'num_car_guion' || permitidos == 'num_car_coma' || permitidos == 'num_car_guion_coma' || permitidos == 'num_punto_coma' || permitidos == 'num_punto_guion') return true;
    if (codigoCaracter == tecla_guion || codigoCaracter == tecla_coma || codigoCaracter == tecla_punto) {
        if (permitidos == 'num_car_guion_coma') return true;
        if (codigoCaracter == tecla_guion)
            if (permitidos == 'num_car_guion' || permitidos == 'num_punto_guion') return true;
        if (codigoCaracter == tecla_coma)
            if (permitidos == 'num_punto_coma') return true;        
        if (codigoCaracter == tecla_punto)
            if (permitidos == 'num_punto_coma' || permitidos == 'num_punto_guion') return true;
    }
    
    if (permitidos == 'num') {
        var contenido = $(getTargetEvent(elEvento)).val();
        if (codigoCaracter == 46 || codigoCaracter == 190 || codigoCaracter == 110) {
            if ($.trim(contenido).length == 0 || contenido.indexOf(".") != -1) {
                return false;
            }
        }
    }

    for (var i in teclas_especiales)
        if (codigoCaracter == teclas_especiales[i]) {
            tecla_especial = true;
            break;
        }
    return tecla_especial;
}

function permiteOnkeyPress(elEvento,permitidos){
    var teclas_especiales = [8,13,32,9,35,36,37,39,46,110,209,241];
    var tildes_windows = [193,201,205,211,218,225,233,237,243,250];
    var letras=[65,90,97,122];
    var numeros=[48,57,96,105];
    var evento = elEvento || window.event;
    var codigoCaracter = evento.charCode || evento.keyCode;
    var miCharCode = evento.charCode; // el . su charCode=46,la tecla suprimir su keyCode=46
    var tecla_especial = false;    
    if(elEvento.ctrlKey===true && (codigoCaracter===86 || codigoCaracter===118))
    {
        return true;
    }
    if(elEvento.ctrlKey===true && (codigoCaracter===67 || codigoCaracter===99))
    {
        return true;
    }
    
    if((codigoCaracter>=letras[0] && codigoCaracter <=letras[1]) || (codigoCaracter>=letras[2] && codigoCaracter <=letras[3])){
        if(permitidos=='num_car' || permitidos=='car'|| permitidos=='num_car_guion')
        {
            return true;
        }
    }
    if(codigoCaracter>=numeros[0] && codigoCaracter <=numeros[1] && elEvento.shiftKey===false)
    {
        if(permitidos=='num_car' || permitidos=='num'|| permitidos=='num_car_guion')

        {
            return true;
        }
    }
    if(codigoCaracter>=numeros[2] && codigoCaracter <=numeros[3]){
        if(permitidos=='num_car' || permitidos=='num'|| permitidos=='num_car_guion')
        {
            return true;
        }
    }
    
    if(codigoCaracter==45){
        if(permitidos=='num_car_guion'){
            return true;
        }
    }
    
    if(permitidos=='num'){
        var contenido = $(getTargetEvent(elEvento)).val();
        if(codigoCaracter == 46 || codigoCaracter == 190 || codigoCaracter == 110){
            if($.trim(contenido).length==0 || contenido.indexOf(".") != -1){
                return false;
            }
        }
    }else{
        for(var i in tildes_windows){
            if(miCharCode==tildes_windows[i]){
                return true;
            }
        }
    }
    for(var i in teclas_especiales) {
        if(codigoCaracter == teclas_especiales[i] && miCharCode!=46) {
            tecla_especial = true;
            break;
        }
    }
    return tecla_especial;
}
function validaHora(text,valor,mensaje){
    //que no existan elementos sin escribir 
    if(valor.indexOf("_") == -1)
    {
        var hora = valor.split(":")[0];
        var mm=valor.split(" ")[1];
        if(parseInt(hora,10) > 12 || ((mm !="am" && mm !="AM" && mm !="Am" && mm !="Am" ) && (mm !="pm" && mm !="PM" && mm !="Pm"  && mm !="pM"  )))
        {
            $(""+mensaje).html("<p class='lbFracaso'>Formato Incorrecto</p>");
            return false;
        }else{
            $(""+mensaje).text("");
            return true;
        }
    }else{
        $(""+mensaje).html("<p class='lbFracaso'>Complete Formato</p>");
        return false;
    }
}

function replaceAll( text, busca, reemplaza ){
    while (text.toString().indexOf(busca)  != -1)
    {
        text = text.toString().replace(busca,reemplaza);
    }
    return text;
}

$.fn.serializeObject = function() {
    var o = {};
    var a = this.serializeArray();
    $.each(a, function() {
        if (o[this.name]) {
            if (!o[this.name].push) {
                o[this.name] = [o[this.name]];
            }
            o[this.name].push(this.value || '');
        } else {
            o[this.name] = this.value || '';
        }
    });
    return o;
};

function imposeMaxLength(Object, MaxLen){
    return (Object.value.length <= MaxLen);
}

function bloqueaContenedor(contenedor){
    $(contenedor).block({
        message:ajaxloadingProceso,
        fadeIn:  0,
        fadeOut:  600,
        css: {
            padding:        0,
            margin:         0,
            width:          '99%',
            height:         '99%',
            top:            '5px',
            left:           '0px',
            right:          '0px',
            cursor:         'wait', 
            backgroundColor:'#fff',
            opacity:         0.6,
            color:          '#2E6E9E'
        }
    });
}

function desbloqueaContenedor(contenedor){
    $(contenedor).unblock();
}

function decodificaHtml(cadenaHTML){
    return $("<div/>").html(cadenaHTML).text();
}
//Para cargar texto de negociaciones que vienen con break y no son reconocidos en componentes html &#x00A; = break
function decodificaTagBreakHtml(cadenaConTagBreak){
    return cadenaConTagBreak.replace(/<br\/>/g, '&#x00A;');
}

function setNoComillasJQ(componente){
    var input= $(componente).val();
    while (input.toString().indexOf("'")  != -1)
    {
        input = input.toString().replace("'","");
    }
    while (input.toString().indexOf("\u0022")  != -1)
    {
        input = input.toString().replace("\u0022","");
    }
    $(componente).val(input);
}

// modificado por kelly  ( no habia ninguna relacion en jsp)
function setNoComillasT(text){
    var text2 = replaceAll(replaceAll(text.toString(),"\u0022","&quot;"),"'","&apos;"); 
    return text2;
}

function setSoloNumerosJQ(componente, numDecimales,requiereNegativo){
    var text = $(componente).val();
    var isNegativo = false;
    var numero;
    if(!isNumeric(text)){
        $(componente).val("");
        return;
    }
    if(requiereNegativo !== undefined && requiereNegativo !==null){
        isNegativo = requiereNegativo;
    }
    if(numDecimales !== undefined && numDecimales !==null){
        if(isNegativo){
            numero = Number($(componente).val());
        }else{
            numero = Math.abs(Number($(componente).val()));
        }
        numero = numero.toFixed(numDecimales);
        $(componente).val(numero);
    }else{
        if(isNegativo){
            $(componente).val(parseInt($(componente).val(),10));
        }else{
            $(componente).val(Math.abs(parseInt($(componente).val(),10)));
        }
    }
}

function setSoloNumerosDoc(componente){
    var text = $(componente).val();
    if(!isNumeric(text)){
        $(componente).val("");
        return;
    }
    
    text = replaceAll(text," ","");
    $(componente).val(text);
}

function filtroCarNum(filtro, idActual,numDecimales,requiereNegativo){
    if(filtro !==null){
        switch(filtro){
            case 'car':
                setNoComillasJQ(idActual);
                break;
            case 'num':
                setSoloNumerosJQ(idActual, numDecimales,requiereNegativo);
                break; 
            case 'doc':
                setSoloNumerosDoc(idActual);
                break;
        }
    }
}

/*
 * @function saltoSiguienteDataList
 * @param idActual: componente actual que tiene un datalist
 * @param idSiguiente: componente siguiente
 * 
 * @description Asigna el foco del componente "idActual" al componente "idSiguiente" al soltar la tecla enter o tab
 */ 
function saltoSiguienteDataList(idActual, idSiguiente){
    $(idActual).keyup(
        function(event){
            var key = event.which||event.keyCode;            
            if ($.trim($(idActual).val()).length>0){
                if((key==13 || key==9)&& !event.shiftKey){ 
                    $(idActual).val($.trim($(idActual).val()));
                    $(idActual).blur();
                    $(idSiguiente).focus();
                }               
            }
        });
}
/*
 * @function Salto Siguiente     
 * @param idActual: componente actual
 * @param idSiguiente: componente destino
 * @param filtro: si es 'car' es solo letras, 'num' solo numeros o ambos
 * @param numDecimales: cuantos decimales necesita en caso filtro sea 'num'
 * @param funcion: funcion que se ejecutara despues de pasar el foco
 * 
 * @description Asigna el foco del componente "idActual" al componente "idSiguiente" al presionar la tecla enter, recibe tambien un parametro "filtro" para verificar se requiere de decimales y la variable "numDecimales" para saber cuantos decimales necesita, y tambien dispara una funcion despues de hacer el salto
 */ 

function saltoSiguiente(idActual,idSiguiente,filtro, numDecimales, funcion,requiereNegativo, selText){
    $(idActual).keypress(
        function(event){
            var key = event.which||event.keyCode;
            if((key==13 || key==9)&& !event.shiftKey){
                $(idActual).val($.trim($(idActual).val()));
                filtroCarNum(filtro,idActual,numDecimales,requiereNegativo);
                $(idActual).blur();
                if(selText ===true){
                    $(idSiguiente).focusSelAll();
                }else{
                    $(idSiguiente).focus();
                }
                if(funcion !== undefined && funcion !==null) funcion(idActual);
                return false;
            }
            return true;
        });
    $(idSiguiente).keypress(
        function(event){
            var key = event.which||event.keyCode;
            if(event.shiftKey && key==9){
                $(idSiguiente).val($.trim($(idSiguiente).val()));
                $(idSiguiente).blur();
                if(selText ===true){
                    $(idActual).focusSelAll();
                }else{
                    $(idActual).focus();
                }
                return false;
            }
            return true;
        });
    if(filtro !==null){
        $(idActual).blur(function(){
            $(idActual).val($.trim($(idActual).val()));
            filtroCarNum(filtro,idActual,numDecimales,requiereNegativo);
            if(funcion !== undefined && funcion !==null) funcion(idActual);
        });
    }
}

( function($) {
    $.fn.focusEnd = function (){
        $(this).focus();
        var v= $(this).val();
        $(this).val('');
        $(this).val(v); 
    };
})(jQuery);

( function($) {
    $.fn.focusSelAll = function (){
        $(this).focus();
        $(this).select();        
    };
})(jQuery);

( function($) {
    $.fn.validar12horas = function (){
        var component = this;
        $(component).blur(function(){
            var validTime = $(component).val().match(/^(0?[1-9]|1[012])(:[0-5]\d) [APap][mM]$/);
            if (!validTime) {
                $(component).val('');
            }
        });
        $(component).keypress(
            function(event){
                var key = event.which||event.keyCode;            
                if((key==13 || key==9)&& !event.shiftKey){ 
                    var validTime = $(component).val().match(/^(0?[1-9]|1[012])(:[0-5]\d) [APap][mM]$/);
                    if (!validTime) {
                        $(component).val('');
                        return false;
                    }                    
                    return true;
                }               
                return true;
            });
    };
})(jQuery);




( function($) {
    
    /*
* @augments Ninguno
* @description obtiene el valor de una caja de texto con parse 'Hn:Nn AM|PM' y respeta los husos horarios. La caja de texto se ele tiene que asignar la funcion validar12horas 
* @example 
* $("#cajaTexto1").mask("Hn:Nn xy");
* $("#cajaTexto2").mask("Hn:Nn xy");
* $("#cajaTexto1").validar12horas(); 
* $("#cajaTexto2").validar12horas(); 
* ...
* function haceralgo(){
*   var tiempoMin1 = $("#cajaTexto1");
*   var tiempoMin2 = $("#cajaTexto2");
*   if(tiempoMin1 < tiempoMin2){
*       hacer();
*   }
* }
* @return tiempo en minutos
* 
*/
    $.fn.getTiempoEnMinutos = function (){
        var tiempo = $(this).val();    
        var hora = parseInt(tiempo.substring(0, 2));   
        var tiempoEnMinutos = (tiempo.substring(6, 8).toUpperCase()=="AM"? (hora==12?0:hora):(hora+12))*(60)+parseInt(tiempo.substring(3, 5),10);
        return tiempoEnMinutos;
    };
})(jQuery);


function ejecutarAccionEnterComponente(idComponente, funcion, idSiguiente){
    $(idComponente).keypress(
        function(event){
            if(event.which==13){
                $(idComponente).val($.trim($(idComponente).val()));
                funcion();
                if(idSiguiente  !== undefined && idSiguiente  !== null)
                {
                    $(idSiguiente).focus();
                }
                return false;
            }
            return true;
        }
        );
}

function ejecutarAccionChangeComponente(idComponente, funcion,idSiguiente){
    $(idComponente).change(
        function(event){
            funcion();
            $(idSiguiente).focus();
            return false;
        }
    );
}

function ejecutarAccionChangeComponente(idComponente, funcion){
    $(idComponente).change(
        function(event){            
            funcion();
            return false;
        }
    );
}

function trim(myString){
    return myString.replace(/^\s+/g,'').replace(/\s+$/g,'');
}

function getTargetEvent(elEvento){
    return "#"+$(elEvento.target).attr("id");
}

function dataEventsChkJqgrid(idTabla,arrayData, funcion){
    var arrarEvents = {
        type: 'click',
        fn : function(e){
            $(idTabla).jqGrid("addRowData",0,arrayData);
            $("#0").css("display", "none");
            jQuery(idTabla).jqGrid('setSelection',"0");
            $(idTabla).jqGrid('delRowData','0');
            if(funcion != undefined &&  funcion != null){
                funcion(e);
            }
        }
    };
    return arrarEvents;
}
//de funcionesAjaxSeguridad
function  valida_email (valor)
{
    //    var reg=/(^[a-zA-Z0-9._-]{1,30})@([a-zA-Z0-9.-]{1,30}$)/;
    var reg = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    return reg.test(valor);
}

/*
 * @augments dateString: string con formato dd/MM/yyyy
 * @return objeto date 
 */
function parseDate(dateString){
    var arr = dateString.split("/");
    return new Date(arr[2], arr[1], arr[0]);
}

$.event.special.multiclick = {
    setup: function(data, namespaces) {
        var elem = this, $elem = jQuery(elem);
        $elem.bind('click', jQuery.event.special.multiclick.handler);
    },
    teardown: function(namespaces) {
        var elem = this, $elem = jQuery(elem);
        $elem.unbind('click', jQuery.event.special.multiclick.handler);
    },
    handler: function(event) {
        var elem = this, $elem = jQuery(elem), clicks = $elem.data('clicks') || 0 , nclicks = 10;
        clicks += 1;
        setTimeout(function(){
            clicks=0;
            $elem.data('clicks',0);
        },1800);
        if ( clicks === nclicks ) {
            clicks = 0;
            event.type = "multiclick";
            jQuery.event.handle.apply(this, arguments);
        }
        $elem.data('clicks', clicks);
    }
    
};

/*
 *@function checkChangeAutoIncluyentes
* @param check1, check2, visceversa : checks autoexcluyentes, visceversa si desea que el segundo cuando se active tambien active el primerc chk
* @description Desactiva uno con la activacion del otro y visceversa
* @return void
*/
function checkChangeAutoIncluyentes(check1 , check2, visceversa, soloHabilitados){
    if($(check1).click(function(){
        if($(check1).is(":checked")){
            $(check2).attr("checked",true);
        }else{
            $(check2).attr("checked",false);
        }
        if(soloHabilitados === true){ //aunque se haga check true antes, aqui se revierte eso si el componente no esta habilitado
            if($(check1).is(':disabled')) $(check1).attr("checked",false);
            if($(check2).is(':disabled')) $(check2).attr("checked",false);
        }
    }));
    if(visceversa===true || visceversa== undefined || visceversa === null){
        if($(check2).click(function(){
            if($(check2).is(":checked")){
                $(check1).attr("checked",true);
            }else{
                $(check1).attr("checked",false);
            }
        }));
    }
    
}

/*
 *@function checkChangeAutoExcluyentes
* @param check1, check2 : checks autoexcluyentes
* @description Desactiva uno con la activacion del otro y visceversa
* @return void
*/
function checkChangeAutoExcluyentes(check1, check2, autocheck) {//autocheck para cuando al desmarcar el componente se marque automaticamente el otro. 
    $(check1).change(function(){
        if($(check1).is(":checked"))
            $(check2).attr("checked",false);
        else
            if(autocheck === true)
                $(check2).attr("checked",true);
    });
    $(check2).change(function(){
        if($(check2).is(":checked"))
            $(check1).attr("checked",false);
        else
            if(autocheck === true)
                $(check1).attr("checked",true);
    });
}
/* 
 * @function esEntero
 *  @param valor: dato a verificar
 * @description Verifica si un numero es entero o no
 * @return boolean
 */
function esEntero(valor){
    if(isNaN(valor)){
        return false;
    }
    else
    if(valor % 1===0)return true;
    else return false;
}
/*
 * @function insertarColumnaGrupoHeader
 * @param miGrid: id tabla jqGrid
 * @param arrGroupHeaders: arreglo con los grupos cabecera obtenido de la funcion creaArrayGroupHeader()
 * @example
 * insertarColumnaGrupoHeader("#tablaEjemplo",creaArrayGroupHeader[])
 * @description Agrupa Columnas de un jqgrid
 * @return void
 */
function insertarColumnaGrupoHeader(miGrid, arrGroupHeaders){
    jQuery(miGrid).jqGrid('setGroupHeaders', {
        useColSpanStyle: true, 
        groupHeaders:arrGroupHeaders
    });
}


/*
 * @function creaArrayGroupHeader
 * @param objeto: Arreglo que contine los datos necesarios para agrupar columnas. El arreglo contendra:
 * [nombreColumnaDondeEmpiezaGroup,numeroColumnas,tituloGroup]
 * @example 
 * Para hacer 2 groupHeader a la tabla localidadParametrsos. El objeto debe ser 
 * creaArrayGroupHeader(["horarioNegociacion01Inicio",4,"Horarios de negociaci\xf3n","horarioInspeccion01Inicio",4])
 * Los tres primeros valores crean un groupHeader, los siguientes crean otro
 * @return arreglo que contiene objetos para ser agregados al metodo insertarColumnaGrupoHeader() 
 * 
 */
function creaArrayGroupHeader(objeto){
    var size=objeto.length;
    var nroLoop=size/3;
    if(!esEntero(nroLoop)||nroLoop==0)console.warn("Datos incompletos para grupar columnas");
    var arrAux=[];
    var k=0;
    for(var i=0;i<nroLoop;i++){ 
        var objAux={};
        objAux.startColumnName=objeto[k];
        objAux.numberOfColumns=objeto[k+1];
        objAux.titleText=objeto[k+2];
        k=k+3;
        arrAux.push(objAux);
    }
    return arrAux;
}

/*
 * @function toNum
 * @param val: valor a convertir en numero 
 * @param numDecimal: numero de decimales
 * @example 
 * var x = toNum("5.7",2);
 * x --> tendra el valor de "5.70" 
 */
function toNum(val, numDecimal){
    var n = Number(val.toString());
    if(numDecimal== undefined || numDecimal == null || esEntero(numDecimal)===false){
        numDecimal = 0;
    }
    return n.toFixed(numDecimal);
}

//No del lienzo
function tamVen(){
    console.log("ancho: "+window.innerWidth);
    console.log("alto: "+window.innerHeight);
}
function convierteCadenaToFecha(string,formato){
    var fechaFormateada;
    if(formato==="dd/mm/yyyy"){
        var fechaString = string.split("/");
        fechaFormateada = new Date(fechaString[2], fechaString[1] - 1, fechaString[0]);
    }
    return fechaFormateada;
}

function convierteFormatoFecha(date,formato){
    var fechaFormateada;
    var dia1 = "0"+(date.getDate());
    var dia2 = dia1.substr(dia1.length-2,2);
    var mes1 = "0"+(date.getMonth()+1);
    var mes2 = mes1.substr(mes1.length-2,2);
    var anio = date.getFullYear();
    
    if(formato==="dd/mm/yyyy"){
        fechaFormateada = dia2 + "/" + mes2 + "/" + anio;
    }
    if(formato==="yyyy/mm/dd"){
        fechaFormateada = anio + "/" + mes2 + "/" + dia2;
    }
    return fechaFormateada;
}

function convierteFormatoTimestamp(date) {
    //2017-06-13 17:47:10.387
    var formatoDia = "";
    if (date != "") {
        var dia = new Date(date);
        var dia1 = "0" + (dia.getDate());
        var dia2 = dia1.substr(dia1.length - 2, 2);
        var mes1 = "0" + (dia.getMonth() + 1);
        var mes2 = mes1.substr(mes1.length - 2, 2);
        var hora = dia.getHours();
        var periodo = "am";
        if (hora == 12) {
            periodo = "pm";
        } else if (hora > 12) {
            hora = (hora - 12);
            periodo = "pm";
        }
        hora = "0" + hora;
        hora = hora.substr(hora.length - 2, 2);
        var minutos = "0" + dia.getMinutes();
        minutos = minutos.substr(minutos.length - 2, 2);
        formatoDia = dia2 + "/" + mes2 + "/" + dia.getFullYear() + " " + hora + ":" + minutos + " " + periodo;
    }
    return formatoDia;
}
//Para desarrolar 
function numeroDiasTranscurridosLaborables(fechaMayor, fechaMenor){
        
}

function verificarAccesoUsuarioHost(txt, btn, msj) {
    ajaxGeneral("verificarAccesoUsuarioHost.htm", null, function(){},
        function (datar) {
            ejecutarSuccessDefault(datar, 
                function (mensaje, data) {
                    var datare = JSON.parse(data);
                }, 
                function (mensaje) {
                    //$(txt).attr("disabled", true);
                    txt.forEach(function(campo){
                        $(campo).attr("disabled", true);
                    });
                    $(btn).button("option", "disabled", true);
                    $(msj).html(mensaje); 
                }, 
                function (mensaje) {
                }
            );
        }, 
        function (a, b, error) {
        }, 
        function () {
        }
    );
}

function imprimirConsolaElementosListaTipoOT(lista){
    for(var i in lista) console.log(lista[i].id + " - " + lista[i].descripcion);
}

function ponerTextBoton(btn, texto){
    $("#"+btn).attr("value", texto);
    $("#"+btn).button({label: texto});
}

function limpiarFormulatioConClase(clase, componenteFocus, componenteReadOnly, componenteMensaje, componenteEtiquetaBtn, componenteIgnorar){
    var elementos = document.getElementsByClassName(clase); 
    for(var i=0;i<elementos.length;i++){
//        console.log("id: " + elementos[i].id + " - value: " + elementos[i].value + " - type: " + elementos[i].type + " - tag: " + elementos[i].tag);                 
        if($("#"+elementos[i].id).is("label")) $("#"+elementos[i].id).html("");                
        if($("#"+elementos[i].id).is("input")){            
            $("#"+elementos[i].id).attr("value", "");          
            if(componenteReadOnly != null || componenteReadOnly != undefined){            
                var arrComponenteReadOnly = componenteReadOnly;
                for(var j=0;j<arrComponenteReadOnly.length;j++)                    
                    if(arrComponenteReadOnly[j] == elementos[i].id) $("#"+arrComponenteReadOnly[j]).attr('readonly', false);                                    
            }
        }
        if($("#"+elementos[i].id).is("button")){            
            if($("#"+elementos[i].id).text() == "ELIMINAR"){
                // console.log("ELIMINAR");
                $("#"+elementos[i].id).button('option','disabled', true);        
            }                
        }
    }    
    if(componenteMensaje != null || componenteMensaje != undefined) setMensaje("#"+componenteMensaje[0], componenteMensaje[1], 1);
    if(componenteEtiquetaBtn != null || componenteEtiquetaBtn != undefined) ponerTextBoton(componenteEtiquetaBtn[0], componenteEtiquetaBtn[1]);
    $("#"+componenteFocus).focus();
    //
    var compFiles = document.querySelector('.file');
    if(compFiles != null) compFiles.value = '';
}    

function convierteCeldaABoton(sufijo, idBtn, nombreFuncion, idCorr){
    return "<input type=\u0027button\u0027 id=\u0027btn_"+sufijo+"_"+idBtn+"\u0027 class=\u0027btnTr\u0027 onclick=\u0027"+nombreFuncion+"("+idCorr+")\u0027 value=\u0027"+idCorr+"\u0027>";
}

function cargarArchivoConBase64(idFile, lblMsj, url, funcionExito, funcionFracaso){
    var archivos = document.getElementById(idFile).files;
    if (!archivos.length) { setMensaje('#'+lblMsj, 'CARGUE ARCHIVO', MSG.FRACASO); return;}
    var archivo = archivos[0];
    var reader = new FileReader();
    reader.onload = function(event){
        var archivoBase64 = event.target.result;
        var nombreArchivo = archivo.name;
        var extension = nombreArchivo.split('.').pop();
        var contentType = archivo.type; 
        $.ajax({
            type: 'POST',
            url: 'seguridadComercial/'+url,
            data: {
                archivoBase64 : archivoBase64,
                nombreArchivo : nombreArchivo,
                extension : extension,
                contentType: contentType
            },
            success: function(response) {                
                res = JSON.parse(response);
                funcionExito(res.data, res.mensaje);
            },
            error: function(error) {                
                console.log("error: " + error);
                funcionFracaso(error);
            }
        });
    };
    reader.readAsDataURL(archivo);
}
//function cargarSoloArchivoConFormData(idFile, lblMsj, url, tablaParaLlenar, funcionAntes, funcionExito, funcionFracaso, funcionErrorException){
function cargarSoloArchivoConFormData(lblMsj, clsBtn, tablaParaLlenar, url, idFile, funcionAntes, funcionExito, funcionFracaso, funcionErrorException){
    var arcvhivos = document.getElementById(idFile).files;
    if (!arcvhivos.length) { setMensaje('#'+lblMsj, 'SUBA ARCHIVO', MSG.FRACASO); return; }
    var arcvhivo = arcvhivos[0];
    var formData = new FormData();
    formData.append('archivo', arcvhivo);
    
    ajaxGeneralMejorado([lblMsj, "CARGANDO..."], clsBtn, tablaParaLlenar, url, formData, function(){ if(funcionAntes!=null) funcionAntes(); }, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ if(funcionExito!=null) funcionExito(mensaje, data); }, function(mensaje, data){ if(funcionFracaso!=null) funcionFracaso(mensaje, data); }, function(mensaje){ if(funcionErrorException!=null) funcionErrorException(mensaje); });});  
}
// FALTA PROBAR
function cargarSoloArchivoYCamposConFormData(lblMsj, clsBtn, tablaParaLlenar, url, idFile, data, funcionAntes, funcionExito, funcionFracaso, funcionErrorException){
    var arcvhivos = document.getElementById(idFile).files;
    if (!arcvhivos.length) { setMensaje('#'+lblMsj, 'SUBA ARCHIVO...', MSG.FRACASO); return; }
    var arcvhivo = arcvhivos[0];
    var formData = new FormData();
    formData.append('archivo', arcvhivo);
    for (var clave in data) formData.append(clave, data[clave]);    
    
    ajaxGeneralMejorado([lblMsj, "REGISTRANDO..."], clsBtn, tablaParaLlenar, url, formData, function(){ if(funcionAntes!=null) funcionAntes(); }, 
    function(datar, lblMje){ ejecutarSuccessDefaultMejorado(lblMje, datar, function(mensaje, data){ if(funcionExito!=null) funcionExito(mensaje, data); }, function(mensaje, data){ if(funcionFracaso!=null) funcionFracaso(mensaje, data); }, function(mensaje){ if(funcionErrorException!=null) funcionErrorException(mensaje); });});  
}