package historique;

import bean.ClassMAPTable;
import bean.ErreurDAO;
import java.rmi.RemoteException;
import javax.ejb.EJBObject;

public interface Historique extends EJBObject {
  MapHistorique[] findHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws Exception, RemoteException;
  
  MapHistorique[] findHistoriquePage(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, int paramInt) throws Exception, RemoteException;
  
  int calculHistoriquePage(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws Exception, RemoteException;
  
  Objet[] findObjet(String paramString1, String paramString2) throws Exception, RemoteException;
  
  MapRoles[] findRole(String paramString) throws RemoteException;
  
  int deleteUtilisateurs(String paramString1, String paramString2) throws RemoteException;
  
  String createHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) throws RemoteException;
  
  String updateHistorique(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7) throws RemoteException;
  
  int deleteHistorique(String paramString1, String paramString2) throws RemoteException;
  
  String createHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4) throws RemoteException;
  
  String updateHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5) throws RemoteException;
  
  int deleteHistoriqueEtat(String paramString1, String paramString2) throws RemoteException;
  
  HistoriqueEtat[] findHistoriqueEtat(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5) throws RemoteException;
  
  int desactiveUtilisateur(String paramString1, String paramString2) throws Exception, RemoteException;
  
  int activeUtilisateur(String paramString1, String paramString2) throws ErreurDAO, RemoteException;
  
  MapUtilisateur testeValide(String paramString1, String paramString2) throws Exception, RemoteException;
  
  int annulerSortie(String paramString) throws RemoteException;
  
  int testException() throws ErreurDAO, RemoteException;
  
  int create(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception, RemoteException;
  
  int update(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception, RemoteException;
  
  int delete(ClassMAPTable paramClassMAPTable, MapUtilisateur paramMapUtilisateur) throws Exception, RemoteException;
  
  String createUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7) throws Exception, RemoteException;
  
  String updateUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7, String paramString8) throws Exception, RemoteException;
  
  MapUtilisateur[] findUtilisateurs(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7) throws Exception, RemoteException;
}


/* Location:              E:\S5\fitsarana\f10\decompiler\apj-core.jar!\historique\Historique.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */