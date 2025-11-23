package rmiClient;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IConversion;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            System.out.println("Demarrage du client RMI...");
            
            Thread.sleep(2000);
            
            System.out.println("Connexion au registry sur localhost:1099...");
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            
            System.out.println("Recherche du service 'ConversionService'...");
            IConversion conversionService = (IConversion) registry.lookup("ConversionService");
            
            System.out.println("Service trouve ! Appel de la methode distante...");
            double montantEuro = 500.0;
            double montantDinar = conversionService.convertirMontant(montantEuro);
            
            System.out.println("Resultat : " + montantEuro + " EUR = " + montantDinar + " TND");
            System.out.println("Succes !");
            
        } catch (Exception e) {
            System.err.println("Erreur client: " + e.toString());
            e.printStackTrace();
        }
    }
}