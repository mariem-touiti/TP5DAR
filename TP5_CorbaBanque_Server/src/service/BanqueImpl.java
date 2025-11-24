package service;

import java.util.HashMap;
import java.util.Map;
import corbaBanque.*;

public class BanqueImpl extends IBanqueRemotePOA {

	private Map<Integer, Compte> comptes = new HashMap<>();

    @Override
    public void creerCompte(Compte cpte) {
        comptes.put( cpte.code, cpte);
        System.out.println("✅ Compte créé : code=" + cpte.code + " | solde=" + cpte.solde);
    }


    @Override
    public Compte getCompte(int code) {
        return comptes.get(code);
    }

    @Override
    public Compte[] getComptes() {
        corbaBanque.tabComptes liste = new corbaBanque.tabComptes();
        for (Compte c :,comptes) {
            //liste.add(c);
        	return c;
        }
        return null;
    }

    @Override
    public double conversion(float mt) {
        return mt * 3.4; // Exemple : 1 € = 3.4 DT
    }

	@Override
	public void verser(float mt, int code) {
		// TODO Auto-generated method stub
		 Compte c = comptes.get(code);
	        if (c != null) {
	            c.solde += mt;
	            System.out.println("💰 Versement de " + mt + " sur le compte " + code);
	        } else {
	            System.out.println("⚠️ Compte introuvable !");
	        }
		
	}

	@Override
	public void retirer(float mt, int code) {
		// TODO Auto-generated method stub
		Compte c = comptes.get(code);
        if (c != null) {
            if (c.solde >= mt) {
                c.solde -= mt;
                System.out.println("💸 Retrait de " + mt + " du compte " + code);
            } else {
                System.out.println("❌ Solde insuffisant pour le compte " + code);
            }
        } else {
            System.out.println("⚠️ Compte introuvable !");
        }
		
	}
}	