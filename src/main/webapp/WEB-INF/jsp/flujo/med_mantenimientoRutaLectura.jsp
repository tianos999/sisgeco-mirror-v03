<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divPadreMRL_Med" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR RUTAS DE LECTURAS</p>            
            <hr/>
            <div id="mensajeMRL_Med" class="mensaje"><p class="lbinfo">LISTA DE RUTAS</p></div>
            <hr/>
            <table align="center" width="60%">
                <thead>
                    <tr>
                        <th>(*)PROVINCIA</th>
                        <th>(*)DISTRITO</th>
                        <th>&nbsp;</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><input type="text" maxlength="2" size="1" id="txtIdProvinciaMRL_Med" name="txtIdProvinciaMRL_Med" class="tdCent w10" />
                            <input type="text" maxlength="15" size="20" id="txtDescProvinciaMRL_Med" name="txtDescProvinciaMRL_Med" class="tdCent w70" readonly/>
                        </td>
                        <td>
                            <input type="text" maxlength="2" size="1" id="txtIdDistritoMRL_Med" name="txtIdDistritoMRL_Med" class="tdCent w10" />
                            <input type="text" maxlength="15" size="20" id="txtDescDistritoMRL_Med" name="txtDescDistritoMRL_Med" class="tdCent w70" readonly/>
                        </td>
                        <td>
                            <button type="button" title="BUSCAR" id="btnBuscarMRL_Med" name="btnBuscarMRL_Med" >BUSCAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/><br/>
            <table width="100%" id="listaLecMRL_Med" ></table>
            <div style="width:100%;" id="plistaLecMRL_Med" align="center"></div>
            <br/>   
            <div align="center" width="80%" >
                <button type="button" id="btnNuevoMRL_Med" name="btnNuevoMRL_Med" title="NUEVO" >NUEVO</button>                
            </div>
        </div>        
    </div>
    <input type="hidden" id="txtHFlujoMRL_Med" name="txtHFlujoMRL_Med" value="${flowExecutionUrl}" />    
    <input type="hidden" id="txtHIdProvinciaMRL_Med" name="txtHIdProvinciaMRL_Med"/>    
    <input type="hidden" id="txtHIdDistritoMRL_Med" name="txtHIdDistritoMRL_Med"/>    
</div>

<script type="text/javascript">    
    $(document).ready(function() {
        inicializar_med_mantenimientoRutaLectura(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}');
    });
</script>


