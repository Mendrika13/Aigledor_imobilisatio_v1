package historique;

import bean.ClassMAPTable;
import bean.ErreurDAO;
import javax.ejb.Local;

@Local
public interface HistoriqueLocal {
  MapHistorique[] findHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws Exception;
  
  MapHistorique[] findHistoriquePage(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, int paramInt) throws Exception;
  
  int calculHistoriquePage(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws Exception;
  
  Objet[] findObjet(String paramString1, String paramString2) throws Exception;
  
  MapRoles[] findRole(String paramString);
  
  String createUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7) throws Exception;
  
  String updateUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7, String paramString8) throws Exception;
  
  int deleteUtilisateurs(String paramString1, String paramString2);
  
  MapUtilisateur[] findUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7) throws Exception;
  
  String createHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6);
  
  String updateHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7);
  
  int deleteHistorique(String paramString1, String paramString2);
  
  String createHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4);
  
  String updateHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5);
  
  int deleteHistoriqueEtat(String paramString1, String paramString2);
  
  HistoriqueEtat[] findHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5);
  
  int desactiveUtilisateur(String paramString1, String paramString2) throws Exception;
  
  int activeUtilisateur(String paramString1, String paramString2) throws ErreurDAO;
  
  MapUtilisateur testeValide(String paramString1, String paramString2, String paramString3, String paramString4) throws Exception;
  
  int annulerSortie(String paramString);
  
  int testException() throws ErreurDAO;
  
  int create(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception;
  
  int update(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception;
  
  int delete(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception;
  
  void ejbRemove();
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\HistoriqueLocal.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */