package importUtils.importable;

import java.sql.Connection;
import java.util.HashMap;

public interface Importable {
  void buildSelf(HashMap<String, String> paramHashMap, Connection paramConnection) throws Exception;
  
  String[] importedFields();
  
  Importable duplicate() throws Exception;
  
  boolean withHeader();
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\importable\Importable.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */