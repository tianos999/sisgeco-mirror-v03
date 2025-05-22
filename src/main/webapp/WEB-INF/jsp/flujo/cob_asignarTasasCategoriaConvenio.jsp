<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divATCC_Cob">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR TASAS A CONVENIOS POR CATEGORIA</p>            
            <hr /><div class="mensaje" id="mensajeATCC_Cob"><span class="lbinfo">SELECCIONE LA CATEGORIA HA ASIGNAR</span></div><hr />
            <div class="w50 center">
                <table>
                    <thead>
                        <tr><th class="w20"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>CATEGORIA</td>
                            <td>                              
                                <input type="text" class="tdCent" size="5" name="idCategoriaATCC_Cob" id="idCategoriaATCC_Cob" value="" />
                                <input type="text" readonly name="descCategoriaATCC_Cob" id="descCategoriaATCC_Cob" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>TIPO CONVENIO</td>
                            <td>
                                <input type="text" class="tdCent" size="5" name="idTipoConvenioATCC_Cob" id="idTipoConvenioATCC_Cob" value=""/>
                                <input type="text" readonly name="descTipoConvenioATCC_Cob" id="descTipoConvenioATCC_Cob" value=""/>                                
                            </td>
                            
                        </tr>                       
                        <tr>
                            <td>TASA ACTUAL</td>
                            <td colspan="2"><input type="text" class="tdCent" readonly name="tasa_actual_ATCC_Cob" id="tasa_actual_ATCC_Cob" class="w40" value="" /> </td>
                        </tr>

                        <tr>
                            <td colspan="2"><hr /></td>
                        </tr>
                        <tr>
                            <td>TASA</td>
                            <td colspan="2">
                                <input type="text" class="tdCent"  name="nuevaTasaATCC_Cob" id="nuevaTasaATCC_Cob" class="w40" onkeydown="return permiteOnkeyDown(event, 'num')" value=""/>

                            </td>
                        </tr>
                        <tr>
                            <td></td>                                
                        </tr>
                        <tr>
                            <td colspan="4" class="tdCent">                                
                                <button type="button" class="tdCent" id="btnGuardarATCC_Cob" name="btnGuardarATCC_Cob" >GUARDAR</button>
                                <button type="button" class="tdCent" id="btnCancelarATCC_Cob" name="btnCancelarATCC_Cob" >CERRAR</button>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoAT_Fac" id="idFlujoAT_Fac" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarATCC_Cob">
</div>
<div id="dialog-ConfirmaModificarATCC_Cob">
</div>
<script type="text/javascript">
    inicializar_cob_asignarTasasCategoriaConvenio();    
    $(document).ready(function(){
        after_ready_cob_asignarTasasCategoriaConvenio(${listaCategorias},${listaTipoConvenio});        
    });
    
    //deberia ser historica la tabla tb_categoria_tasas_convenio 
</script>
