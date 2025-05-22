<%-- 
    Document   : rec_mantenimientoRecaudadores
    Created on : 2012, 12:29:19 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%--<jsp:useBean id="supervisor" scope="request" class="pojo.Supervisor"></jsp:useBean>--%>
<div id="divPadreMS_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SUPERVISORES</p>        
            <hr/>        
            <div id="mensaje" class="mensaje">
                <span class="lbinfo">SELECCIONE UN SUPERVISOR PARA ACTUALIZAR O REGISTRE UN NUEVO SUPERVISOR</span>                                
            </div>
            <hr/>                    
            <br/>
            <div >
                <table id="listMS_Rec" class="w100">
                    <thead>
                        <tr>
                            <th>id</th>
                            <th>dni</th>      
                            <th>nombres</th>
                            <th>descZona</th>
                            <th>descOficina</th>
                            <th>habilitado</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${listaSupervisores}" var="supervisor">
                            <c:set value="${supervisor.idCorrTbSupervisor}" var="idCorrTbSupervisor"></c:set>
                            <tr>
                                <td>${supervisor.idCorrTbSupervisor}</td>
                                <td><input type="button" id="btnSig${supervisor.dniSupervisor}MR_Mac" onclick="cargarDetalleMS_Rec('${supervisor.dniSupervisor}')" class="btnTr" value="${supervisor.dniSupervisor}"></td>
                                <td>${supervisor.nombres}</td>
                                <td>${supervisor.oficinaRecaudacion.descProvincia} - ${supervisor.oficinaRecaudacion.descDistrito}</td>
                                <td>${supervisor.oficinaRecaudacion.descirpcion}</td>
                                <td>${supervisor.flagHabilitado == true? "SI":"NO"}</td>
                            </tr>                    
                        </c:forEach>
                    </tbody>
                </table>
                <div id="plistMS_Rec"></div>
                <br/>
                <div class="tdCent">
                    <button id="btnNuevoMS_Rec" >NUEVO SUPERVISOR</button>
                </div>
            </div>
            
            <input type="hidden" id="idFlujoMS_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_rec_mantenimientoSupervisores();            
    });
</script>