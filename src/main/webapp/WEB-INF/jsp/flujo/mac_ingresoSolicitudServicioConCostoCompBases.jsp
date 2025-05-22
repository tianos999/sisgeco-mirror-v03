<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div>
<div id="mensajeISSCCCB_Mac" class="mensaje ">
    <span class='lbinfo2'>
    <c:if test="${listaBases eq null}">OCURRI&Oacute; UN PROBLEMA AL CARGAR LAS BASES</c:if>
    <c:if test="${listaBases.size() eq 0}">NO SE ENCONTRARON BASES REGISTRADAS O HABILITADAS</c:if>
    <c:if test="${listaBases.size() ne 0}">SELECCIONE LA BASE</c:if>
    </span>    
</div>
<br/>
<table id="listaBasesISSCCCB_Mac">
    <thead>
        <tr>
            <th>id</th>            
            <th>descripcion</th>
            <th>precio</th>            
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${listaBases}" var="base">
            <tr>
                <td>${base.idCorrTbBasesEnVenta}</td>                 
                <td>${base.descripcion}</td>
                <td>${base.precioSinIgv}</td>                                            
            </tr>
        </c:forEach>
    </tbody>
</table>
</div>
<div id="plistaBasesISSCCCB_Mac"></div> 
<script lang="javascript" type="text/javascript">    
function crearTablaBaseISSCCCB_Mac(tabla, pie){
    var c = ['ID','DESCRIPCION','COSTO'];
    var cm = [{
        name:'id',
        index:'id',
        width:3,
        align:'center'
       
    },{
        name:'descripcion',
        index:'descripcion',
        width:8,
        align:'center'
    },
    {
        name:'precio',
        index:'precio',
        width:2,
        align:'center'
    }];
    tableToGrid(tabla, {
        colNames:c, 
        colModel:cm, 
        width:450,
        caption: 'BASES EN VENTA',
        height: 'auto', 
        datatype: 'local', 
        url: 'clientArray',
        cellsubmit:'clientArray', 
        rowNum: 10, 
        rowList: [10,15,20], 
        viewrecords: true, 
        viewGrid:true,
        sortname:'id',
        hidegrid: false,
        pager: pie,
        onSelectRow:function(rowid,status,e){           
            var precio = Number($(tabla).getCell(rowid,2));
            var id = Number($(tabla).getCell(rowid,0));
            $("#txtImporteISSCC_Mac").val(precio);
            $("#txtHCostoISSCC_Mac").val(precio);
            $("#txtHIdBaseISSCC_Mac").val(id);
            setMensaje("#mensajeISSCCCB_Mac","SE HA SELECCIONADO LA BASE "+id+" Y SE HA ASIGNADO EL COSTO "+precio, MSG.INFO2 );
            actualizarMontosISSCC_Mac();                        
        }        
    })
    $(tabla).navGrid(pie, {
        search:true, 
        edit: false, 
        add:false, 
        del:false, 
        searchtext:"Buscar"
    });    
    $(tabla).trigger('reloadGrid');
}

$(document).ready(function (){
    crearTablaBaseISSCCCB_Mac("#listaBasesISSCCCB_Mac","#plistaBasesISSCCCB_Mac");
})
</script>