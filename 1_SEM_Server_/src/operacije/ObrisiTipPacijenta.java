/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije;

import domen.Terapija;
import domen.TipPacijenta;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author milos
 */
public class ObrisiTipPacijenta extends ApstraktnaGenerickaOperacija {

    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof TipPacijenta)) {
            try {
                throw new Exception("BRISANJE TIPA PACIJENTA NIJE USPELO");
            } catch (Exception ex) {
                Logger.getLogger(ObrisiTerapiju.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) {
        try {
            broker.delete(objekat);
        } catch (Exception ex) {
            Logger.getLogger(ObrisiTipPacijenta.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
