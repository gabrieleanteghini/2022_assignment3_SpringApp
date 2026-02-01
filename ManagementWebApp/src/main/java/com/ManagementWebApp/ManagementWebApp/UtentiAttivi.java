package com.ManagementWebApp.ManagementWebApp;

import java.util.ArrayList;
import java.util.List;

public class UtentiAttivi {
	
    private static volatile UtentiAttivi instance = null;
    private static List<Integer> utentiAttivi = new ArrayList<Integer>();

	private UtentiAttivi() {}

    public static UtentiAttivi getInstance() {
        if (instance == null) {
            synchronized(UtentiAttivi.class) {
                if (instance == null) {
                    instance = new UtentiAttivi();
                }
            }
        }

        return instance;
    }

    public static List<Integer> getUtentiAttivi() {
		return utentiAttivi;
	}

	public static void aggiungiUtenteAttivo(Integer idUtenteAttivo) {
		utentiAttivi.add(idUtenteAttivo);
	}

	public static void cancellaUtenteAttivo(Integer idUtenteAttivo) {
		utentiAttivi.remove(idUtenteAttivo);
	}
}
