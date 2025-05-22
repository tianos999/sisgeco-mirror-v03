<%-- 
    Document   : rec_mantenimientoRecaudadores
    Created on : 2012, 12:29:19 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<div id="divPadreMN_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE NEGOCIADORES</p>        
            <hr/>        
            <div id="mensaje" class="mensaje">
                <span class="lbinfo">SELECCIONE UN NEGOCIADOR PARA ACTUALIZAR O REGISTRE UN NUEVO NEGOCIADOR</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listMN_Mac" class="w100">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>dniNegociador</th>      
                            <th>nombres</th>                                                                     
                            <th>flagHabilitado</th>
                            <th>fechaAlta</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaNegociadores}" var="Negociador">
                            <c:set value="${Negociador.dniNegociador}" var="dniNegociador"></c:set>
                            <tr>
                                <td>${Negociador.dniNegociador}</td>
                                <td><input type="button" id="btnSig${Negociador.dniNegociador}MN_Mac" onclick="cargarDetalleMN_Mac('${Negociador.dniNegociador}')" class="btnTr" value="${Negociador.dniNegociador}"></td>
                                <td>${Negociador.nombres}</td>
                                <td>${Negociador.flagHabilitado == true? "SI":"NO"}</td>
                                <td>${Negociador.fechaAlta}</td>
                            </tr>                    
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMN_Mac"></div>
                <br/>
                <div class="tdCent">
                    <button id="btnNuevoMN_Mac" >NUEVO NEGOCIADOR</button>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMN_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_rec_mantenimientoNegociadores();            
    });
</script>