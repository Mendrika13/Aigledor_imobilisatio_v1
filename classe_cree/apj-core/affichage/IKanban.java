package affichage;

import java.sql.Connection;

public interface IKanban {
  String getKanbanCardDataContent(Connection paramConnection) throws Exception;
  
  String getConditionDateFilter(String paramString1, String paramString2) throws Exception;
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\affichage\IKanban.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */