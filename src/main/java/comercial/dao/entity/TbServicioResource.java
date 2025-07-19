package comercial.dao.entity;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.webflow.core.collection.LocalAttributeMap;

import comercial.entity.TbServicio;

@Service
public class TbServicioResource {

	public String getIdClaseActividadT(LocalAttributeMap<?> flowScope) {
		
		String out = "";
		
		if (flowScope == null) {
			return out;
		}
		
		TbServicio tbServicio = (TbServicio) flowScope.get("tbServicio");
		
		if (tbServicio == null) {
			return out;
		}
		
		Integer idClaseActividadT = tbServicio.getIdClaseActividadT();
		
		if (idClaseActividadT != null) {
			out = idClaseActividadT.toString();
		}
		
		return out;
	}
	
	public String getIdAreaReponsableT(LocalAttributeMap<?> flowScope) {
		
		String out = "";
		
		if (flowScope == null) {
			return out;
		}
		
		TbServicio tbServicio = (TbServicio) flowScope.get("tbServicio");
		
		if (tbServicio == null) {
			return out;
		}
		
		String idAreaReponsableT = tbServicio.getIdAreaReponsableT();
		
		if (StringUtils.isNotBlank(idAreaReponsableT)) {
			out = idAreaReponsableT;
		}
		
		return out;
	}
}
