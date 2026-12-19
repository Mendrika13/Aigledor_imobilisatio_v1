package importUtils.inputStreamTranslater;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

public interface InputStreamTranslater {
  List<HashMap<String, String>> translate(InputStream paramInputStream, String[] paramArrayOfString, boolean paramBoolean) throws Exception;
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core2.jar!\importUtils\inputStreamTranslater\InputStreamTranslater.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */