package corbaServer;

import service.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import javax.naming.*;
import javax.naming.Context;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // Initialisation de l’ORB
            ORB orb = ORB.init(args, null);

            // Récupération du POA et activation
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // Création du servant
            BanqueImpl banqueImpl = new BanqueImpl();

            // Enregistrement dans l'annuaire JNDI
            Context ctx = new InitialContext();
            ctx.rebind("BanqueService", rootpoa.servant_to_reference(banqueImpl));

            System.out.println("Serveur Banque CORBA prêt !");
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
