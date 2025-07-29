package servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import catastro.delegate.DelegateCatastro;

/**
 *
 * @author jacostap
 */
@Service
public class ServiciosGenerales {
	
	@Autowired
	private DelegateCatastro myDelegateCatastro;
	
	public DelegateCatastro getMyDelegateCatastro() {
	    return myDelegateCatastro;
	}
	
	public void setMyDelegateCatastro(DelegateCatastro myDelegateCatastro) {
		this.myDelegateCatastro = myDelegateCatastro;
	}
	public void servicioActualizarSecuenciasDependientes() throws Exception {
		myDelegateCatastro.servicioActualizarSecuenciasDependientes();
	}
}