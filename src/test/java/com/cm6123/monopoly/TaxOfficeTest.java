package com.cm6123.monopoly;

import com.cm6123.monopoly.game.TaxOffice;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaxOfficeTest {
    @Test
    void testGetPlayersMoney() {
        TaxOffice taxOffice = new TaxOffice("Tax Office", 10, 0);
        assertEquals(1000, taxOffice.getPlayersMoney());
    }

    @Test
    void testGetName() {
        TaxOffice taxOffice = new TaxOffice("Tax Office", 10, 0);
        assertEquals("Tax Office", taxOffice.getName());
    }

    @Test
    void testGetTaxFee() {
        TaxOffice taxOffice = new TaxOffice("Tax Office", 10, 0);
        assertEquals(10, taxOffice.getTaxFee());
    }

    @Test
    void testToString() {
        TaxOffice taxOffice = new TaxOffice("Tax Office", 10, 100);
        assertEquals("Tax Office: TaxFee=10%, Please Pay 100$", taxOffice.toString());
    }
}
