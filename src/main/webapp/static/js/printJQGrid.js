
jQuery.imprimirJQGrid = function(tabla, encabezado){
    var data = $(tabla).getGridParam('data');    
    var colNames = $(tabla).getGridParam('colNames');
    var colModel = $(tabla).getGridParam('colModel');
    var caption = $(tabla).getGridParam('caption');
    var widthT = $(tabla).getGridParam('width');      
    var stabla = "";
    var sthead ="";
    var stbody = "";
    var print ="";
    var sumaWidth = 0;
    for(var i in colModel){
        if(colModel[i].hidden===false){
            sumaWidth+=parseInt(colModel[i].width);
        }
    }
    stabla += "<table style='width:"+widthT+"px; border-collapse:collapse;' border='1' cellspacing='5' >";
    sthead += "<thead><tr>";
    for(var j in colModel){
        if(colModel[j].hidden===false){
            var w = parseInt(100*colModel[j].width/sumaWidth);
            sthead+="<th style='width:"+w+"%; background-color: #ccc'>"+colNames[j]+"</th>";
        }
    }
    //console.log(data);
    //console.log(colModel);
    sthead += "</tr></thead>";
    stbody += "<tbody>";    
    for(var k in data){
        var cont = 0;
        stbody += "<tr>";
        for(var m in colModel){
            if(colModel[m].hidden===false){
                if(cont == 0)
                    stbody+="<td style='text-align: center'>"+data[k][colModel[m].index]+"</td>";
                else
                    stbody+="<td style='padding-left: 20px'>"+data[k][colModel[m].index]+"</td>";
                cont++;
            }          
        }
        stbody += "</tr>";
    }
    stbody += "</tbody>";
    stabla += sthead;
    stabla += stbody;
    stabla += "</table>";
    if(encabezado !== undefined && encabezado!==null){
        $(encabezado+" input").replaceWith(function(){return '<span class="'+this.className+'">'+this.value+'</span>';});
        caption += "<br>"+$(encabezado).html()+"<br>";    
    }    
    print = caption+"<br>"+stabla;
    
    var randomDivImpresion=Math.floor(Math.random());
    var nombreDivImpresion='recibeImpresion'+randomDivImpresion;
    var div_impresion='<div id="'+nombreDivImpresion+'"></div>';
    $(div_impresion).appendTo('body');
    $("#"+nombreDivImpresion).html(print);
    $("#"+nombreDivImpresion).jqprint();
    $("#"+nombreDivImpresion).remove();
}
