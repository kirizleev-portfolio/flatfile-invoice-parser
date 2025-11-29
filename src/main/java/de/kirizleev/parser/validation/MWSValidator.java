package de.kirizleev.parser.validation;

import de.kirizleev.parser.model.Alc;
import de.kirizleev.parser.model.HeadBlock;
import de.kirizleev.parser.model.PosBlock;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;


public class MWSValidator {
    private Set<BigDecimal> posesAndAlcsTaxRates = new HashSet<>();
    private BigDecimal headsTaxRate = null;
    private static final Logger LOG = Logger.getLogger(MWSValidator.class.getName());


    public boolean checkTaxRatesConsistency(HeadBlock headBlock) {
        posesAndAlcsTaxRates.clear();
        headsTaxRate = headBlock.getHead().getOhtmws();

        collectTaxRates(headBlock);
        return checkTaxRatesRules();
    }

    public void collectTaxRates(HeadBlock headBlock) {
        headBlock.getAlcsOfHead().
                stream().
                filter(ah -> ah.getOzamws() != null
                        && ah.getOzamws().compareTo(BigDecimal.ZERO) > 0
                ).
                forEach(ah -> posesAndAlcsTaxRates.add(ah.getOzamws()));

        for (PosBlock posBlock : headBlock.getPosBlocksOfHead()) {
            if (posBlock.getPos().getOpomws() != null
                    && posBlock.getPos().getOpomws().compareTo(BigDecimal.ZERO) > 0)
                posesAndAlcsTaxRates.add(posBlock.getPos().getOpomws());
            if (posBlock.getAlcsOfPos() != null){
                for (Alc alc : posBlock.getAlcsOfPos()) {
                    if (alc.getOzamws() != null
                            && alc.getOzamws().compareTo(BigDecimal.ZERO) > 0)
                        posesAndAlcsTaxRates.add(alc.getOzamws());
                }
            }
        }
    }

    public boolean checkTaxRatesRules() {
        boolean valid = true;

        // Case 1: There is a global VAT in HEAD (OHTMWS)
        if (headsTaxRate != null) {
            // If there is more than one tax rate in POS/ALC → Error
            if (posesAndAlcsTaxRates.size() > 1) {
                LOG.warning("All OZAMWS and OPOMWS tax rates should have the same tax rate as OHTMWS and not being different.");
                valid = false;
            }
            // If there is one tax rate in POS/ALC, but it does not match the global VAT → Error
            if (posesAndAlcsTaxRates.size() == 1 && !(posesAndAlcsTaxRates.contains(headsTaxRate))) {
                LOG.warning("OZAMWS and OPOMWS should have the same tax rate as OHTMWS.");
                valid = false;
            }
        }
        // Case 2: There is neither global VAT in HEAD nor tax rates in POS/ALC → Error (OHTMWS is required)
        if (headsTaxRate == null) {
            if ((posesAndAlcsTaxRates.isEmpty())) {
                LOG.warning("OHTMWS cannot be empty, if there is no OZAMWS or OPOMWS.");
                valid = false;
            }
        }

        return valid;
    }
}
