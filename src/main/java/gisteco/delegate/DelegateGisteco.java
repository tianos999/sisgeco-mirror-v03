package gisteco.delegate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gisteco.facade.FacadeGistecoLocal;
import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;

/**
 *
 * @author papu
 */
@Service
public class DelegateGisteco {
	
	@Autowired
	private FacadeGistecoLocal facadeGistecoLocal;
	
	public FacadeGistecoLocal getFacadeGistecoLocal() {
		return facadeGistecoLocal;
	}
	
	public void setFacadeGistecoLocal(FacadeGistecoLocal facadeGistecoLocal) {
		this.facadeGistecoLocal = facadeGistecoLocal;
	}
	
	public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception{
		return this.facadeGistecoLocal.registrarCalculoPurga(pdp);
	}
	 
	public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception{
		return this.facadeGistecoLocal.registrarDespachoCisternaHidrojetNoMonetario(pdodcnm);
	}

}