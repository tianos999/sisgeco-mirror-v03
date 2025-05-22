<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_AdminHistMed">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DEL RESULTADO DE LA INSPECCI&Oacute;N</p>
            <div class="tdCent">
                Nº DE INSPECCION                
                <input type="text" id="txtNumNotficacionRRI_Med" name="txtNumNotficacionRRI_Med" size="40"  maxlength="9" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/>
                <button  type="button" id="btnBuscarRRI_Med" name="btnBuscarRRI_Med" title="BUSCAR HIST&Oacute;RICO DE MEDIDORES" >BUSCAR</button>
            </div>
            <hr><div id="mensaje_RN_Med" class="mensaje"><span class="lbinfo">Ingrese el N° de Inspecci&oacute;n</span></div><hr>
            <table  class="w90 tdCent" id="tbDatosRRI_Med">
                <thead>
                    <tr>
                        <th class="w15"></th><th class="w15"></th>
                        <th class="w15"></th><th class="w15"></th>
                        <th class="w15"></th><th class="w15"></th>
                    </tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td>
                        <input type="text" class="txtLabel" id="txtNumInscripcionRRI_Med" name="txtNumInscripcionRRI_Med" disabled/>
                    </td>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreRRI_Med" name="txtNombreRRI_Med" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n del predio</td>
                    <td colspan="5"><input type="text" class="txtLabel" id="txtDireccionRRI_Med" name="txtDireccionRRI_Med"  disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Fecha emisi&oacute;n</td>
                    <td ><input type="text" class="txtLabel" id="txtFechaEmisionRRI_Med" name="txtFechaEmisionRRI_Med"  disabled /></td>
                    <td class="tdIzq">Fecha de inspecci&oacute;n</td>
                    <td ><input type="text" class="txtLabel" id="txtFechaInspeccionRRI_Med" name="txtFechaInspeccionRRI_Med"  disabled /></td>
                    <td class="tdIzq">Hora de inspecci&oacute;n</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtHoraInspeccionRRI_Med" name="txtHoraInspeccionRRI_Med"  disabled /></td>
                </tr>                
            </table>
            <br>
            <div class="tdIzq">
                <strong>
                    RESULTADOS ENCONTRADOS EN CAMPO
                </strong>
                <hr/>
            </div>
            <div class="w100">                
                <table id="tbChksRRI_Med" class="w35">
                    <thead>
                        <tr>
                            <th class="w75"></th><th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="chkInspEjecRRI_Med">SE EJECUTO LA INSPECCI&Oacute;N</label></td>
                            <td >
                                <input type="checkbox" name="chkInspEjecRRI_Med" id="chkInspEjecRRI_Med" />&nbsp;
                                <label id="divInspEjecRRI_Med"></label>
                            </td>                            
                        </tr>
                        <tr>
                            <td><label for="chkHayFugasRRI_Med">SE OBSERVARON FUGAS</label></td>
                            <td >
                                <input type="checkbox" name="chkHayFugasRRI_Med" id="chkHayFugasRRI_Med" />&nbsp;
                                <label id="divHayFugasRRI_Med"></label>
                            </td>
                        </tr>
                        <tr>
                            <td><label for="chkEPSCulpableRRI_Med">IMPEDIMENTO ATRIBUIBLE A LA EPS</label></td>
                            <td >
                                <input type="checkbox" name="chkEPSCulpableRRI_Med" id="chkEPSCulpableRRI_Med" />&nbsp;
                                <label id="divEPSCulpableRRI_Med"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div class="tdCent">
                <button  type="button" id="btnGuardarRRI_Med" name="btnGuardarRRI_Med" title="GUARDAR INSPECCION" >GUARDAR INSPECCI&Oacute;N</button>
            </div>
        </div>
        <div id="dialog-guardarRRI_Med">            
        </div>
    </div>
    <input type="hidden"  id="hddNroNotficacion_RM_Med" name="hddNroNotficacion_RM_Med" />
</div>
<script type="text/javascript" >    
    $(document).ready(function(){
        inicializar_med_registrar_resultado_inspeccion();            
    });
</script>