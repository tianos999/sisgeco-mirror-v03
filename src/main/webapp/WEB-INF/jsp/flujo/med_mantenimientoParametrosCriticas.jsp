<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">Mantenimiento de Parametros de Cr&iacute;tica</p>


        <div>
            <table width="100%" align="center">

                <tbody>                                                          
                    <tr>
                        <td>(*)PROVINCIA</td>
                        <td>
                            <input type="text" name="txtIdProvinciaMPC_Med" id="txtIdProvinciaMPC_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaMPC_Med" id="txtDescProvinciaMPC_Med" maxlength="15" size="10" class="textUpper" readonly />
                        </td>
                        
                        <td>(*)DISTRITO</td>                            
                        <td>
                            <input type="text" name="txtIdDistritoMPC_Med" id="txtIdDistritoMPC_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoMPC_Med" id="txtDescDistritoMPC_Med" maxlength="15" size="10" class="textUpper" readonly/>
                        </td>
                        <td>(*)CICLO</td>
                        <td>
                            <input type="text" name="txtIdCicloMPC_Med" id="txtIdCicloMPC_Med" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCicloMPC_Med" id="txtDescCicloMPC_Med"  class="tdCent" size="10"  readonly />                                        
                        </td>
                        <td>
                            <button type="button" name="btn_BuscarMPC_Med" id="btn_BuscarMPC_Med" align="right"  tabindex="5">BUSCAR Par&aacute;metros</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <br>       
        <hr />
        <div id="mensajeMPC_Med" class="mensaje">
            <span class="lbinfo">Seleccione Provincia, Distrito y Ciclo</span>
        </div>
        <hr>
        <br>

          
            <table class="w25">
                <thead>
                    <tr>
                        <th class="w10"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>DOMESTICA I</td>
                        <td><input type="text" name="txtPorcD1_MPC_Med" id="txtPorcD1_MPC_Med" class="tdCent w65 autocomp ui-autocomplete-input" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled />%</td>
                    </tr>
                    <tr>
                        <td>DOMESTICA II </td>
                        <td><input type="text" name="txtPorcD2_MPC_Med" id="txtPorcD2_MPC_Med" class="tdCent w65 autocomp ui-autocomplete-input"   maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled />%</td>
                    </tr>
                    <tr>
                        <td>COMERCIAL </td>
                        <td><input type="text" name="txtPorcCOM_MPC_Med" id="txtPorcCOM_MPC_Med" class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled  />%</td>
                    </tr>
                    <tr>
                        <td>INDUSTRIAL </td>
                        <td><input type="text" name="txtPorcIN_MPC_Med" id="txtPorcIN_MPC_Med"  class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled  />%</td>
                    </tr>
                    <tr>
                        <td>ESTATAL</td>
                        <td><input type="text" name="txtPorcES_MPC_Med" id="txtPorcES_MPC_Med"  class="tdCent w65 autocomp ui-autocomplete-input"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled  />%</td>
                    </tr>
                    <tr>
                        <td>SOCIAL</td>
                        <td><input type="text" name="txtPorcSOC_MPC_Med" id="txtPorcSOC_MPC_Med"  class="tdCent w65 autocomp ui-autocomplete-input" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" disabled  />%</td>
                    </tr>
                </tbody>
            </table>            
<br />

        <div>
            <button type="button" id="btn_GenerarCriticaMPC_Med" name="btn_GenerarCriticaMPC_Med" disabled="" >GUARDAR</button>
            <button type="button" id="btn_EliminarCriticaMPC_Med" name="btn_EliminarCriticaMPC_Med" disabled="" >ELIMINAR</button>          
        </div>
    </div>
    <input type="hidden" id="txtHFlujoMPC_Med" name="txtHFlujoMPC_Med" value="<c:out value="${flowExecutionUrl}"></c:out>"/>

</div>

<div id="dialog-ConfirmaGuardarMPC_Med">
</div>
<div id="dialog-ConfirmaEliminarMPC_Med">
</div>
<script type="text/javascript">     
    $(document).ready(function(){  

        inicializar_parametros_criticas_MPC_Med(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito});        
    });
</script>
