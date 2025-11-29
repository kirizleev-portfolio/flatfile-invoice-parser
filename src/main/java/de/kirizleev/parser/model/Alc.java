package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;


public class Alc {
    @JsonProperty("RECID")
    private String recid;

    @JsonProperty("OZAKZA")
    private String ozakza;

    @JsonProperty("OZAART")
    private String ozaart;

    @JsonProperty("OZAPRO")
    private BigDecimal ozapro;

    @JsonProperty("OZAPROB")
    private BigDecimal ozaprob;

    @JsonProperty("OZAPROR")
    private BigDecimal ozapror;

    @JsonProperty("OZAMWS")
    private BigDecimal ozamws;

    public Alc() {}

    public String getRecid() {
        return recid;
    }

    public void setRecid(String recid) {
        this.recid = recid;
    }

    public String getOzakza() {
        return ozakza;
    }

    public void setOzakza(String ozakza) {
        this.ozakza = ozakza;
    }

    public String getOzaart() {
        return ozaart;
    }

    public void setOzaart(String ozaart) {
        this.ozaart = ozaart;
    }

    public BigDecimal getOzapro() {
        return ozapro;
    }

    public void setOzapro(BigDecimal ozapro) {
        this.ozapro = ozapro;
    }

    public BigDecimal getOzaprob() {
        return ozaprob;
    }

    public void setOzaprob(BigDecimal ozaprob) {
        this.ozaprob = ozaprob;
    }

    public BigDecimal getOzapror() {
        return ozapror;
    }

    public void setOzapror(BigDecimal ozapror) {
        this.ozapror = ozapror;
    }

    public BigDecimal getOzamws() {
        return ozamws;
    }

    public void setOzamws(BigDecimal ozamws) {
        this.ozamws = ozamws;
    }
}
