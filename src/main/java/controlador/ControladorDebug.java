package controlador;


import jakarta.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import javax.sql.DataSource;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.thymeleaf.util.StringUtils;

@Controller
@RequestMapping("/ses-debug")
public class ControladorDebug {

	private static Logger verlog = LoggerFactory.getLogger(ControladorDebug.class);
	
	@Autowired
	@Qualifier("comercialDs")
	private DataSource dsComercial;
	
	@Autowired
	@Qualifier("seguridadDs")
	private DataSource dsSeguridad;

	@RequestMapping(value = "database-credentials.htm")
	public @ResponseBody String databaseCredentials(HttpServletRequest request) {
		JSONArray array = new JSONArray();
		
		try {
			Connection connection01 = dsComercial.getConnection();
			Connection connection02 = dsSeguridad.getConnection();
			
			array.add(fetchDatabaseCredentials(connection01));
			array.add(fetchDatabaseCredentials(connection02));
		} catch (Exception e) {
			verlog.info(e.toString(), e);
		}
		
		return JSONSerializer.toJSON(array).toString();
	}

	private JSONObject fetchDatabaseCredentials(Connection connection) {
		JSONObject o = new JSONObject();
		
		try {
			DatabaseMetaData metaData = connection.getMetaData();
			String username = metaData.getUserName();
			String URL = metaData.getURL();
			String productVersion = metaData.getDatabaseProductVersion();
			String productName = metaData.getDatabaseProductName();
			int majorVersion = metaData.getDatabaseMajorVersion();
			int minorVersion = metaData.getDatabaseMinorVersion();
			
			o.put("productName", productName);
			o.put("productVersion", productVersion);
			o.put("username", username);
			
			String[] urlArray = StringUtils.split(URL, "/");
			
			if (urlArray != null && urlArray.length >= 3) {
				o.put("ip", urlArray[1]);
				
				String[] databaseName = StringUtils.split(urlArray[2], "?");
				
				if (databaseName != null && databaseName.length >= 1) {
					o.put("databaseName", databaseName[0]);
				}
			}
		} catch (SQLException e) {
			verlog.info(e.toString(), e);
		}
		
		return o;
	}
}
