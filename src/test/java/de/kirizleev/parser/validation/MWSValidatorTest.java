package de.kirizleev.parser.validation;

import de.kirizleev.parser.model.Alc;
import de.kirizleev.parser.model.Head;
import de.kirizleev.parser.model.HeadBlock;
import de.kirizleev.parser.model.Pos;
import de.kirizleev.parser.model.PosBlock;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MWSValidatorTest {

    @Test
    void globalMWSAndAllRatesMatch_returnsTrue() {
        Head head = new Head();
        head.setOhtmws(new BigDecimal("19.00"));
        HeadBlock headBlock = new HeadBlock(head);

        Pos pos = new Pos();
        pos.setOpomws(new BigDecimal("19.00"));
        PosBlock posBlock = new PosBlock(pos);
        headBlock.addToPosBlocksOfHead(posBlock);

        Alc headAlc = new Alc();
        headAlc.setOzamws(new BigDecimal("19.00"));
        headBlock.addToAlcsOfHead(headAlc);

        MWSValidator validator = new MWSValidator();
        boolean valid = validator.checkTaxRatesConsistency(headBlock);

        assertTrue(valid, "All tax rates are 19.00");
    }

    @Test
    void globalVatAndDifferentRates_returnsFalse() {
        Head head = new Head();
        head.setOhtmws(new BigDecimal("19.00"));
        HeadBlock headBlock = new HeadBlock(head);

        Pos pos1 = new Pos();
        pos1.setOpomws(new BigDecimal("19.00"));
        PosBlock posBlock1 = new PosBlock(pos1);
        headBlock.addToPosBlocksOfHead(posBlock1);

        // POS 7.00 → different tax rate
        Pos pos2 = new Pos();
        pos2.setOpomws(new BigDecimal("7.00"));
        PosBlock posBlock2 = new PosBlock(pos2);
        headBlock.addToPosBlocksOfHead(posBlock2);

        MWSValidator validator = new MWSValidator();
        boolean valid = validator.checkTaxRatesConsistency(headBlock);

        assertFalse(valid, "Different tax rate despite existing OHTMWS - not valid");
    }

    @Test
    void globalVatAndSingleDifferentRate_returnsFalse() {
        Head head = new Head();
        head.setOhtmws(new BigDecimal("19.00"));
        HeadBlock headBlock = new HeadBlock(head);

        Pos pos = new Pos();
        pos.setOpomws(new BigDecimal("7.00"));
        PosBlock posBlock = new PosBlock(pos);
        headBlock.addToPosBlocksOfHead(posBlock);

        MWSValidator validator = new MWSValidator();
        boolean valid = validator.checkTaxRatesConsistency(headBlock);

        assertFalse(valid, "Only one tax rate more, but it is not equal OHTMWS - not valid");
    }

    @Test
    void noGlobalVatAndNoLocalRates_returnsFalse() {
        Head head = new Head();
        head.setOhtmws(null);
        HeadBlock headBlock = new HeadBlock(head);

        // No POS/ALC with VAT - set is empty

        MWSValidator validator = new MWSValidator();
        boolean valid = validator.checkTaxRatesConsistency(headBlock);

        assertFalse(valid, "Neither OHTMWS nor OZAMWS/OPOMWS → not valid (OHTMWS required)");
    }

    @Test
    void noGlobalVatAndLocalRates_returnsTrue() {
        Head head = new Head();
        head.setOhtmws(null);
        HeadBlock headBlock = new HeadBlock(head);

        Pos pos = new Pos();
        pos.setOpomws(new BigDecimal("19.00"));
        PosBlock posBlock = new PosBlock(pos);
        headBlock.addToPosBlocksOfHead(posBlock);

        MWSValidator validator = new MWSValidator();
        boolean valid = validator.checkTaxRatesConsistency(headBlock);

        assertTrue(valid, "There is no OHTMWS, but there is a local tax rate - valid according to the spec");
    }
}
