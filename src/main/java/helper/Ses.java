package helper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import comercial.helper.Parametro;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ses {
  
  @Autowired
  private static ResourceLoader resourceLoader;

  public static BigDecimal rowBigDec(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof BigDecimal) {
        return (BigDecimal) rowArray[index];
      }
    }
    return null;
  }

  public static BigInteger rowBigInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof BigInteger) {
        return (BigInteger) rowArray[index];
      }
    }
    return null;
  }

  public static Integer rowInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Integer) {
        return ((Integer) rowArray[index]).intValue();
      }
    }
    return null;
  }

  public static String rowStr(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof String) {
        return (String) rowArray[index];
      }
    }
    return null;
  }

  public static Boolean rowBool(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Boolean) {
        return (Boolean) rowArray[index];
      }
    }
    return false;
  }

  public static BigInteger rowLongToBigInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Long) {
        return BigInteger.valueOf((Long) rowArray[index]);
      }
    }
    return null;
  }

  public static Date rowDate(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Date) {
        return (Date) rowArray[index];
      }
    }
    return null;
  }

  public static Transaction beginTransaction(Session s) {

    if (s == null) {
      return null;
    }

    Transaction tx = s.getTransaction();

    if (tx == null) {
      tx = s.beginTransaction();
    }

    if (!tx.isActive()) {
      tx.begin();
    }

    return tx;
  }

  public static Integer getParameterInt(HttpServletRequest request, String name) {

    if (request == null || StringUtils.isBlank(name)) {
      return null;
    }

    String idProvinciaStr = request.getParameter(name);

    if (StringUtils.isBlank(idProvinciaStr)) {
      return null;
    }

    return Integer.parseInt(idProvinciaStr);
  }

  public static String getJasperDate(String dateIn) {

    String dateOut = null;

    if (StringUtils.isBlank(dateIn)) {
      return dateOut;
    }

    try {
      SimpleDateFormat inputFormatter = new SimpleDateFormat("dd/MM/yyyy");
      Date date = inputFormatter.parse(dateIn);

      SimpleDateFormat outputFormatter = new SimpleDateFormat("yyyy-MM-dd");
      dateOut = outputFormatter.format(date);
    } catch (ParseException e) {
      e.printStackTrace();
    } catch (Exception e) {
      e.printStackTrace();
    }

    return dateOut;
  }

  public static BigInteger rowLongToBigInt(Object o) {
    if (o instanceof Long) {
      return BigInteger.valueOf((Long) o);
    }
    return null;
  }

  public static boolean isXlsFile(File file) {
    if (file == null || !file.isFile()) {
      return false;
    }

    String fileName = file.getName();
    int dotIndex = fileName.lastIndexOf(".");

    if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
      String extension = fileName.substring(dotIndex + 1);
      return StringUtils.equalsIgnoreCase("xls", extension)
              || StringUtils.equalsIgnoreCase("xlsx", extension);
    }

    return false;
  }

  public static String getAuthUsername() {

    String username = Parametro.idUsuarioSistema_USUARIO_WEB.getVal();

    SecurityContext context = SecurityContextHolder.getContext();

    if (context == null) {
      return username;
    }

    Authentication auth = context.getAuthentication();

    if (auth == null) {
      return username;
    }

    boolean isCurrentUserAnonymous = auth instanceof AnonymousAuthenticationToken;

    if (isCurrentUserAnonymous) {
      return username;
    }

    Object o = auth.getPrincipal();

    if (o == null) {
      return username;
    }

    UserDetails user = (UserDetails) o;

    if (user == null) {
      return username;
    }

    return user.getUsername();
  }
  
  public static Boolean isAnonymousUser() {

    SecurityContext context = SecurityContextHolder.getContext();

    if (context == null) {
      return false;
    }

    Authentication auth = context.getAuthentication();

    if (auth == null) {
      return false;
    }

    return auth instanceof AnonymousAuthenticationToken;
  }

  public static String getCurrentDatetime() {
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm:ss");
    return now.format(formatter);
  }
  
}
