/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import domen.Fizijatar;
import domen.Fizijatar_specijalista;
import domen.Nalaz;
import domen.Pacijent;
import domen.Specijalizacija;
import domen.StavkaNalaza;
import domen.Terapija;
import domen.TipPacijenta;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;

/**
 *
 * @author milos
 */
public class ObradaKlijentskihZahteva extends Thread {

    boolean kraj=false;
    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;

    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac=new Posiljalac(socket);
        primalac=new Primalac(socket);
    }

    
    
    @Override
    public void run() {
        
        while(!kraj&&socket!=null&&!socket.isClosed() ){
           try{ 
            Zahtev zahtev=(Zahtev) primalac.primi();
            if(zahtev==null){
                
                return;
            }
            Odgovor odgovor=new Odgovor();
            switch (zahtev.getOperacija()) {
                case LOGIN:
                    Fizijatar ulogovani=(Fizijatar) zahtev.getParametar();
                    ulogovani=controller.Controller.getInstance().login(ulogovani);
                    odgovor.setOdgovor(ulogovani);
                    if(ulogovani!=null&&ulogovani.getIme()!=null){
                        controller.Controller.getInstance().getOnlineUseri().add(ulogovani);
                    }
                    
                    break;
                case UCITAJ_TERAPIJE:
                    List<Terapija>terapije=controller.Controller.getInstance().vratiTerapije();
                    odgovor.setOdgovor(terapije);
                    break;
                case OBRISI_TERAPIJU:
                    try{
                        controller.Controller.getInstance().obrisiTerapiju((Terapija)zahtev.getParametar());
                        odgovor.setOdgovor(true);
                    }catch(Exception e){
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_TERAPIJU:
                    controller.Controller.getInstance().dodajTerapiju((Terapija)zahtev.getParametar());
                    odgovor.setOdgovor(true);
                    break;
                case IZMENI_TERAPIJU:
                    controller.Controller.getInstance().izmeniTerapiju((Terapija)zahtev.getParametar());
                    odgovor.setOdgovor(true);
                    break;
                case UCITAJ_TIPOVE_PACIJENATA:
                    List<TipPacijenta>listaTipova=controller.Controller.getInstance().vratiTipovePacijenata();
                    odgovor.setOdgovor(listaTipova);
                    break;
                case OBRISI_TIP_PACIJENTA:
                    try {
                        controller.Controller.getInstance().obrisiTipPacijenta((TipPacijenta)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_TIP_PACIJENTA:
                    try {
                        controller.Controller.getInstance().dodajTipPacijenta((TipPacijenta)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case IZMENI_TIP_PACIJENTA:
                    try {
                        controller.Controller.getInstance().izmeniTipPacijenta((TipPacijenta)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_SPECIJALIZACIJE:
                    List<Specijalizacija>specijalizacije=controller.Controller.getInstance().vratiSpecijalizacije();
                    odgovor.setOdgovor(specijalizacije);
                    break;
                case OBRISI_SPECIJALIZACIJU:
                    try {
                        controller.Controller.getInstance().obrisiSpecijalizaciju((Specijalizacija)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_SPECIJALIZACIJU:
                    try {
                        controller.Controller.getInstance().dodajSpecijalizaciju((Specijalizacija)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case IZMENI_SPECIJALIZACIJU:
                    try {
                        controller.Controller.getInstance().izmeniSpecijalizaciju((Specijalizacija)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_FIZIJATRE:
                    List<Fizijatar>fizijari=controller.Controller.getInstance().vratiFizijatre();
                    odgovor.setOdgovor(fizijari);
                    break;
                case OBRISI_FIZIJATRA:
                    try {
                        controller.Controller.getInstance().obrisiFizijatra((Fizijatar)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_FIZIJATRA:
                    try {
                        Fizijatar dodatiFizijatar=controller.Controller.getInstance().dodajFizijatra((Fizijatar)zahtev.getParametar());
                        odgovor.setOdgovor(dodatiFizijatar);
                    } catch (Exception e) {
                        odgovor.setOdgovor(null);
                    }
                    break;
                case IZMENI_FIZIJATRA:
                    try {
                        controller.Controller.getInstance().izmeniFizijatra((Fizijatar)zahtev.getParametar());
                        odgovor.setOdgovor(null);
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_NALAZE:
                    List<Nalaz>nalazi=controller.Controller.getInstance().vratiNalaze();
                    odgovor.setOdgovor(nalazi);
                    break;
                case UCITAJ_STAVKE_NALAZA:
                    List<StavkaNalaza>stavke=controller.Controller.getInstance().vratiStavkeNalaza((Nalaz)zahtev.getParametar());
                    odgovor.setOdgovor(stavke);
                    break;
                case UCITAJ_SVE_STAVKE_NALAZA:
                    List<StavkaNalaza>sveStavke=controller.Controller.getInstance().vratiSveStavkeNalaza();
                    odgovor.setOdgovor(sveStavke);
                    break;
                case OBRISI_NALAZ:
                    try {
                        boolean uspehObrisiNalaz=controller.Controller.getInstance().obrisiNalaz((Nalaz)zahtev.getParametar());
                        if(uspehObrisiNalaz==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                        
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                
                case DODAJ_NALAZ:
                    try {
                        boolean uspehDodajNalaz=controller.Controller.getInstance().dodajNalaz((Nalaz)zahtev.getParametar());
                        if(uspehDodajNalaz==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                
                
                case IZMENI_NALAZ:
                    try {
                        boolean uspehIzmeniNalaz=controller.Controller.getInstance().izmeniNalaz((Nalaz)zahtev.getParametar());
                        if(uspehIzmeniNalaz==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case AZURIRAJ_CENU_NALAZA:
                    try {
                        boolean uspehAzurirajCenu=controller.Controller.getInstance().izmeniNalaz((Nalaz)zahtev.getParametar());
                        if(uspehAzurirajCenu==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case UCITAJ_PACIJENTE:
                    List<Pacijent>pacijenti=controller.Controller.getInstance().vratiPacijente();
                    odgovor.setOdgovor(pacijenti);
                    break;
                case OBRISI_PACIJENTA:
                    try {
                        boolean uspehObrisiPacijenta=controller.Controller.getInstance().obrisiPacijenta((Pacijent)zahtev.getParametar());
                        if(uspehObrisiPacijenta==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                        
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_PACIJENTA:
                    try {
                        boolean uspehDodajPacijenta=controller.Controller.getInstance().dodajPacijenta((Pacijent)zahtev.getParametar());
                        if(uspehDodajPacijenta==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case IZMENI_PACIJENTA:
                    try {
                        boolean uspehIzmeniPacijent=controller.Controller.getInstance().izmeniPacijent((Pacijent)zahtev.getParametar());
                        if(uspehIzmeniPacijent==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case ODJAVI_FIZIJATRA:
                    try {
                        Fizijatar odjavljen=controller.Controller.getInstance().odjaviFizijatra((Fizijatar)zahtev.getParametar());

                        odgovor.setOdgovor(odjavljen);
                        //zaustaviNit();
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case DODAJ_FIZIJATRA_SPECIJALIZACIJU:
                    try {
                        boolean uspehDodajFS=controller.Controller.getInstance().dodajFizijatarSpecijalizacije((List<Fizijatar_specijalista>)zahtev.getParametar());
                        if(uspehDodajFS==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                case OBRISI_FIZIJATRA_SPECIJALIZACIJU:
                    try {
                        boolean uspehObrisiFS=controller.Controller.getInstance().obrisiFizijatarSpecijalizacije(zahtev.getParametar());
                        if(uspehObrisiFS==true){
                            odgovor.setOdgovor(null);
                        }else{
                            odgovor.setOdgovor(false);
                        }
                    } catch (Exception e) {
                        odgovor.setOdgovor(e);
                    }
                    break;
                
                default:
                    System.out.println("greska, ne postoji operacija");
            }
            
             
            posiljalac.posalji(odgovor);
            
        } catch (Exception ex){
            ex.printStackTrace();
        }  
           
        }
    }

    public void zaustaviNit() {
        
        try {
            kraj=true;
            interrupt();
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
            
        }
        
    }
    
    
    
    
}
