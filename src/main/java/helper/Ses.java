package helper;

import java.math.BigInteger;

public class Ses {

  public static BigInteger rowBigInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof BigInteger) {
        return (BigInteger) rowArray[index];
      }
    }
    return BigInteger.ZERO;
  }

  public static int rowInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Number) {
        return ((Number) rowArray[index]).intValue();
      }
    }
    return Integer.MIN_VALUE;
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
    return BigInteger.ZERO;
  }
}
