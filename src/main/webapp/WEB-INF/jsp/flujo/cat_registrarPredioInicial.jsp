<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divPadreRPI_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR PREDIO</p>   
            <br />
            <div>
                <input type="radio" id="rdoPFRPI_Cat" name="rdoRPI_Cat" checked="true"/><label for="rdoPFRPI_Cat" >POR FACTIBILIDAD</label>
                <input type="radio" id="rdoNPRPI_Cat" name="rdoRPI_Cat" /><label for="rdoNPRPI_Cat" >POR CATASTRAR</label>                
            </div> 
            <br/>
            <hr><div id="mensajeRPI_Cat" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE FACTIBILIDAD</span></div><hr>
            <br />

            <div class="w95" id="divNPRPI_Cat">
                <table width="40%" cellspacing="5"  align="center">  
                    <thead>
                        <tr>
                            <th width="20%"></th>
                            <th width="80%"></th>                                   
                        </tr>
                    </thead>
                    <tr >
                        <td><label for="txtIdProvinciaRPI_Cat">PROVINCIA</label>  </td>                        
                        <td > <input type="text" id="txtIdProvinciaRPI_Cat" name="txtIdProvinciaRPI_Cat" maxlength="4" size="5" class="tdCent" />  
                            <input type="text" id="txtDescProvinciaRPI_Cat" name="txtDescProvinciaRPI_Cat" class="w60" maxlength="8" readonly="" /></td> 
                    </tr> 
                    <tr >
                        <td><label for="txtIdDistritoRPI_Cat">DISTRITO</label></td>
                        <td >  <input type="text" id="txtIdDistritoRPI_Cat" name="txtIdDistritoRPI_Cat" size="5" class="tdCent" maxlength="4" />  
                            <input type="text" id="txtDescDistritoRPI_Cat" name="txtDescDistritoRPI_Cat" class="w60" maxlength="10" readonly="" /> </td>
                    </tr>                          
                    </tbody>
                </table>
            </div>
            <div id="divPFRPI_Cat" class="w95" >
                <br/>
                <label for="txtNumFactRPI_Cat">N&deg; FACTIBILIDAD</label>
                <input type="text" id="txtNumFactRPI_Cat" name="txtNumFactRPI_Cat" class="tdCent" size="20" maxlength="9" onkeydown="return permiteOnkeyDown(event, 'num')"/>                 
            </div> 
            <br/>
            <div align="center">
                <button type="button" id="btnSiguienteRPI_Cat" name="btnSiguienteRPI_Cat">SIGUIENTE</button>
            </div>        
        </div>        
        <div>
            <input type="hidden" id="txtHFlujoRPI_Cat" name="txtHFlujoRPI_Cat" value="${flowExecutionUrl}"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_registrarPredioInicial(${listaProvinciasRegSum},${usuarioProvincia},${usuarioDistrito},"${usuarioZonal}");
    $(document).ready(function() {  
        after_ready_cat_registrarPredioInicial();
    });
</script>