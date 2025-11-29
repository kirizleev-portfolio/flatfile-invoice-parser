package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class Pos {

    @JsonProperty("RECID")
    private String recid;

    @JsonProperty("OPOLDF")
    private Integer opoldf;

    @JsonProperty("OPOEAN")
    private String opoean;

    @JsonProperty("OPOSA")
    private String oposa;

    @JsonProperty("OPOZTN")
    private String opoztn;

    @JsonProperty("OPOALT")
    private String opoalt;

    @JsonProperty("OPOBEM")
    private BigDecimal opobem;

    @JsonProperty("OPOBEE")
    private String opobee;

    @JsonProperty("OPOMOB")
    private BigDecimal opomob;

    @JsonProperty("OPOMOE")
    private String opomoe;

    @JsonProperty("OPOPOB")
    private BigDecimal opopob;

    @JsonProperty("OPOGZA")
    private BigDecimal opogza;

    @JsonProperty("OPOEIP")
    private BigDecimal opoeip;

    @JsonProperty("OPOEIPE")
    private String opoeipe;

    @JsonProperty("OPOEIPB")
    private BigDecimal opoeipb;

    @JsonProperty("OPOMWS")
    private BigDecimal opomws;

    public Pos() {}

    public String getRecid() {
        return recid;
    }

    public void setRecid(String recid) {
        this.recid = recid;
    }

    public Integer getOpoldf() {
        return opoldf;
    }

    public void setOpoldf(Integer opoldf) {
        this.opoldf = opoldf;
    }

    public String getOpoean() {
        return opoean;
    }

    public void setOpoean(String opoean) {
        this.opoean = opoean;
    }

    public String getOposa() {
        return oposa;
    }

    public void setOposa(String oposa) {
        this.oposa = oposa;
    }

    public String getOpoztn() {
        return opoztn;
    }

    public void setOpoztn(String opoztn) {
        this.opoztn = opoztn;
    }

    public String getOpoalt() {
        return opoalt;
    }

    public void setOpoalt(String opoalt) {
        this.opoalt = opoalt;
    }

    public BigDecimal getOpobem() {
        return opobem;
    }

    public void setOpobem(BigDecimal opobem) {
        this.opobem = opobem;
    }

    public String getOpobee() {
        return opobee;
    }

    public void setOpobee(String opobee) {
        this.opobee = opobee;
    }

    public BigDecimal getOpomob() {
        return opomob;
    }

    public void setOpomob(BigDecimal opomob) {
        this.opomob = opomob;
    }

    public String getOpomoe() {
        return opomoe;
    }

    public void setOpomoe(String opomoe) {
        this.opomoe = opomoe;
    }

    public BigDecimal getOpopob() {
        return opopob;
    }

    public void setOpopob(BigDecimal opopob) {
        this.opopob = opopob;
    }

    public BigDecimal getOpogza() {
        return opogza;
    }

    public void setOpogza(BigDecimal opogza) {
        this.opogza = opogza;
    }

    public BigDecimal getOpoeip() {
        return opoeip;
    }

    public void setOpoeip(BigDecimal opoeip) {
        this.opoeip = opoeip;
    }

    public String getOpoeipe() {
        return opoeipe;
    }

    public void setOpoeipe(String opoeipe) {
        this.opoeipe = opoeipe;
    }

    public BigDecimal getOpoeipb() {
        return opoeipb;
    }

    public void setOpoeipb(BigDecimal opoeipb) {
        this.opoeipb = opoeipb;
    }

    public BigDecimal getOpomws() {
        return opomws;
    }

    public void setOpomws(BigDecimal opomws) {
        this.opomws = opomws;
    }
}
