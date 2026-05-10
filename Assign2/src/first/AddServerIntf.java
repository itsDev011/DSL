package first;

import java.rmi.*;
import java.rmi.RemoteException;


public interface AddServerIntf extends Remote  {
 double add(double num1,double num2) throws RemoteException;
 
}

//first upon delete module-info.java

// after that ,open terminal, cd bin , rmiregistry

//after that run AddServer. 
// go to run-> run configuration->AddClient->Arguments ->program arguments-> 8 9