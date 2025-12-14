/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package komunikacija;

import domen.Fizijatar;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


/**
 *
 * @author milos
 */
public class KomunikacijaTest {
    
    private static Komunikacija komunikacija;
    private static Posiljalac posiljalacMock;
    private static Primalac primalacMock;
    
    public KomunikacijaTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
        komunikacija = Komunikacija.getInstance();

        posiljalacMock = mock(Posiljalac.class);
        primalacMock = mock(Primalac.class);

        komunikacija.setPosiljalac(posiljalacMock);
        komunikacija.setPrimalac(primalacMock);
    }

    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        reset(posiljalacMock);
        reset(primalacMock);
    }
    
    @After
    public void tearDown() {
    }

    @Test
    public void testLogin_Uspesan() {

        String username = "username_successful";
        String password = "password_successful";

        Fizijatar ocekivaniFizijatar = new Fizijatar();
        ocekivaniFizijatar.setIme("Pera");
        ocekivaniFizijatar.setPrezime("Peric");
        ocekivaniFizijatar.setKorisnickoIme(username);
        ocekivaniFizijatar.setSifra(password);

        Odgovor odgovor = new Odgovor(ocekivaniFizijatar);

        when(primalacMock.primi()).thenReturn(odgovor);

        Fizijatar stvarniFizijatar = null;
        try {
            stvarniFizijatar = komunikacija.login(username, password);
        } catch (Exception ex) {
            Logger.getLogger(KomunikacijaTest.class.getName()).log(Level.SEVERE, null, ex);
            
        }

        assertEquals("Vraćeni fizijatar nije onaj koji smo očekivali.", ocekivaniFizijatar,  stvarniFizijatar);

        verify(posiljalacMock, times(1)).posalji(any(Zahtev.class));
        verify(primalacMock, times(1)).primi();
    }


    @Test
    public void testLogin_Neuspesan() {
        String username = "username_failure";
        String password = "password_failure";

        Odgovor neuspesanOdgovor = new Odgovor(null);

        when(primalacMock.primi()).thenReturn(neuspesanOdgovor);

        assertThrows(Exception.class, 
                () -> {komunikacija.login(username, password);
        });


        verify(posiljalacMock, times(1)).posalji(any(Zahtev.class));

        verify(primalacMock, times(1)).primi();
    }


    
    @Test
    public void testOdjaviFizijatra_Uspesan() {
        Fizijatar ulogovaniFizijatar = new Fizijatar();
        ulogovaniFizijatar.setIdFizijatra(1);
        ulogovaniFizijatar.setKorisnickoIme("testuser");

        Odgovor uspesanOdgovor = new Odgovor(ulogovaniFizijatar);

        when(primalacMock.primi()).thenReturn(uspesanOdgovor);
        Fizijatar stvarniFizijatar=null;
        try {
            stvarniFizijatar=komunikacija.odjaviSe(stvarniFizijatar);
        } catch (Exception ex) {
            Logger.getLogger(KomunikacijaTest.class.getName()).log(Level.SEVERE, null, ex);

        }
        assertEquals(ulogovaniFizijatar, stvarniFizijatar);
        verify(posiljalacMock, times(1)).posalji(any(Zahtev.class));

        verify(primalacMock, times(1)).primi();

    }

    
    @Test
    public void testOdjaviFizijatra_Neuspesan() {
        Fizijatar ulogovaniFizijatar = new Fizijatar();
        ulogovaniFizijatar.setIdFizijatra(1);
        ulogovaniFizijatar.setKorisnickoIme("testuser");

        Odgovor neuspesanOdgovor = new Odgovor(null);

        when(primalacMock.primi()).thenReturn(neuspesanOdgovor);

        assertThrows(Exception.class, () -> {
            komunikacija.odjaviSe(ulogovaniFizijatar);

        });

        verify(posiljalacMock, times(1)).posalji(any(Zahtev.class));
        verify(primalacMock, times(1)).primi();
    }

}

