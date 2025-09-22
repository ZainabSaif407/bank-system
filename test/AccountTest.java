/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import bank.Account;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Zainab
 */
public class AccountTest {
    
    public AccountTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    @Test
    void createAccountWithPositiveBalance() {
        Account acc = new Account("A1", 100);
        assertEquals(100, acc.getBalance());
    }

    @Test
    void depositIncreasesBalance() {
        Account acc = new Account("A1", 50);
        acc.deposit(30);
        assertEquals(80, acc.getBalance());
    }

    @Test
    void withdrawReducesBalance() {
        Account acc = new Account("A1", 100);
        acc.withdraw(40);
        assertEquals(60, acc.getBalance());
    }

    @Test
    void transferMovesFunds() {
        Account a1 = new Account("A1", 100);
        Account a2 = new Account("A2", 0);
        a1.transferTo(a2, 70);
        assertEquals(30, a1.getBalance());
        assertEquals(70, a2.getBalance());
    }
}
