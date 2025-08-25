package servicio;

import java.util.ArrayList;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.webflow.core.collection.LocalAttributeMap;
import net.sf.json.JSONArray;
import comercial.entity.TbServicio;
import net.sf.json.JSONSerializer;

@Service
public class SesCommonResource {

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
	
	public String toJSON(Object items) {
		String out = "";
		boolean condition01 = items instanceof JSONArray;
		boolean condition02 = items instanceof ArrayList;
		
		if (items != null && (condition01 || condition02)) {
			out = JSONSerializer.toJSON(items).toString();
		}
		
		return out;
	}
	
}