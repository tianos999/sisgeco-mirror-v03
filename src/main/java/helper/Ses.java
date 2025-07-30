package helper;

public class Ses {

  public static int rowInt(Object row, int index) {
    if (row instanceof Object[]) {
      Object[] rowArray = (Object[]) row;
      if (index >= 0 && index < rowArray.length && rowArray[index] instanceof Number) {
        return ((Number) rowArray[index]).intValue();
      }
    }
    return 0;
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
}
