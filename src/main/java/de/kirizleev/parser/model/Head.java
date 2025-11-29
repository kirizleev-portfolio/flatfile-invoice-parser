package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Head {
    @JsonProperty("RECID")
    private String recid;

    @JsonProperty("OHTRCP")
    private String ohtrcp;

    @JsonProperty("OHTSND")
    private String ohtsnd;

    @JsonProperty("OHTDOT")
    private String ohtdot;

    @JsonProperty("OHTDOD")
    private LocalDate ohtdod;

    @JsonProperty("OHTDON")
    private String ohtdon;

    @JsonProperty("OHTNRF")
    private Character ohtnrf;

    @JsonProperty("OHTDLD")
    private LocalDate ohtdld;

    @JsonProperty("OHTON")
    private String ohton;

    @JsonProperty("OHTOND")
    private LocalDate ohtond;

    @JsonProperty("OHTDQ")
    private String ohtdq;

    @JsonProperty("OHTDQD")
    private LocalDate ohtdqd;

    @JsonProperty("OHTAKN")
    private String ohtakn;

    @JsonProperty("OHTUSB")
    private String ohtusb;

    @JsonProperty("OHTUSBD")
    private LocalDate ohtusbd;

    @JsonProperty("OHTIBY")
    private String ohtiby;

    @JsonProperty("OHTVABY")
    private String ohtvaby;

    @JsonProperty("OHTIIV")
    private String ohtiiv;

    @JsonProperty("OHTVAIV")
    private String ohtvaiv;

    @JsonProperty("OHTIDP")
    private String ohtidp;

    @JsonProperty("OHTLN1")
    private String ohtln1;

    @JsonProperty("OHTLN2")
    private String ohtln2;

    @JsonProperty("OHTLN3")
    private String ohtln3;

    @JsonProperty("OHTLN4")
    private String ohtln4;

    @JsonProperty("OHTLN5")
    private String ohtln5;

    @JsonProperty("OHTLS1")
    private String ohtls1;

    @JsonProperty("OHTLS2")
    private String ohtls2;

    @JsonProperty("OHTLS3")
    private String ohtls3;

    @JsonProperty("OHTLS4")
    private String ohtls4;

    @JsonProperty("OHTLOR")
    private String ohtlor;

    @JsonProperty("OHTLPL")
    private String ohtlpl;

    @JsonProperty("OHTLLA")
    private String ohtlla;

    @JsonProperty("OHTISU")
    private String ohtisu;

    @JsonProperty("OHTRSU")
    private String ohtrsu;

    @JsonProperty("OHTVASU")
    private String ohtvasu;

    @JsonProperty("OHTIPE")
    private String ohtipe;

    @JsonProperty("OHTVAPE")
    private String ohtvape;

    @JsonProperty("OHTIPR")
    private String ohtipr;

    @JsonProperty("OHTMWS")
    private BigDecimal ohtmws;

    @JsonProperty("OHTRFW")
    private String ohtrfw;

    @JsonProperty("OHTFOA")
    private LocalDate ohtfoa;

    @JsonProperty("OHTGES")
    private BigDecimal ohtges;

    @JsonProperty("OHTZAB")
    private BigDecimal ohtzab;

    @JsonProperty("OHTGPB")
    private BigDecimal ohtgpb;

    @JsonProperty("OHTSPB")
    private BigDecimal ohtspb;

    @JsonProperty("OHTGSB")
    private BigDecimal ohtgsb;

    @JsonProperty("OHTINVTYP")
    private Character ohtinvtyp;

    @JsonProperty("OHTPDF")
    private String ohtpdf;

    public Head() {}

    public String getRecid() {
        return recid;
    }

    public void setRecid(String recid) {
        this.recid = recid;
    }

    public String getOhtrcp() {
        return ohtrcp;
    }

    public void setOhtrcp(String ohtrcp) {
        this.ohtrcp = ohtrcp;
    }

    public String getOhtsnd() {
        return ohtsnd;
    }

    public void setOhtsnd(String ohtsnd) {
        this.ohtsnd = ohtsnd;
    }

    public String getOhtdot() {
        return ohtdot;
    }

    public void setOhtdot(String ohtdot) {
        this.ohtdot = ohtdot;
    }

    public LocalDate getOhtdod() {
        return ohtdod;
    }

    public void setOhtdod(LocalDate ohtdod) {
        this.ohtdod = ohtdod;
    }

    public String getOhtdon() {
        return ohtdon;
    }

    public void setOhtdon(String ohtdon) {
        this.ohtdon = ohtdon;
    }

    public Character getOhtnrf() {
        return ohtnrf;
    }

    public void setOhtnrf(Character ohtnrf) {
        this.ohtnrf = ohtnrf;
    }

    public LocalDate getOhtdld() {
        return ohtdld;
    }

    public void setOhtdld(LocalDate ohtdld) {
        this.ohtdld = ohtdld;
    }

    public String getOhton() {
        return ohton;
    }

    public void setOhton(String ohton) {
        this.ohton = ohton;
    }

    public LocalDate getOhtond() {
        return ohtond;
    }

    public void setOhtond(LocalDate ohtond) {
        this.ohtond = ohtond;
    }

    public String getOhtdq() {
        return ohtdq;
    }

    public void setOhtdq(String ohtdq) {
        this.ohtdq = ohtdq;
    }

    public LocalDate getOhtdqd() {
        return ohtdqd;
    }

    public void setOhtdqd(LocalDate ohtdqd) {
        this.ohtdqd = ohtdqd;
    }

    public String getOhtakn() {
        return ohtakn;
    }

    public void setOhtakn(String ohtakn) {
        this.ohtakn = ohtakn;
    }

    public String getOhtusb() {
        return ohtusb;
    }

    public void setOhtusb(String ohtusb) {
        this.ohtusb = ohtusb;
    }

    public LocalDate getOhtusbd() {
        return ohtusbd;
    }

    public void setOhtusbd(LocalDate ohtusbd) {
        this.ohtusbd = ohtusbd;
    }

    public String getOhtiby() {
        return ohtiby;
    }

    public void setOhtiby(String ohtiby) {
        this.ohtiby = ohtiby;
    }

    public String getOhtvaby() {
        return ohtvaby;
    }

    public void setOhtvaby(String ohtvaby) {
        this.ohtvaby = ohtvaby;
    }

    public String getOhtiiv() {
        return ohtiiv;
    }

    public void setOhtiiv(String ohtiiv) {
        this.ohtiiv = ohtiiv;
    }

    public String getOhtvaiv() {
        return ohtvaiv;
    }

    public void setOhtvaiv(String ohtvaiv) {
        this.ohtvaiv = ohtvaiv;
    }

    public String getOhtidp() {
        return ohtidp;
    }

    public void setOhtidp(String ohtidp) {
        this.ohtidp = ohtidp;
    }

    public String getOhtln1() {
        return ohtln1;
    }

    public void setOhtln1(String ohtln1) {
        this.ohtln1 = ohtln1;
    }

    public String getOhtln2() {
        return ohtln2;
    }

    public void setOhtln2(String ohtln2) {
        this.ohtln2 = ohtln2;
    }

    public String getOhtln3() {
        return ohtln3;
    }

    public void setOhtln3(String ohtln3) {
        this.ohtln3 = ohtln3;
    }

    public String getOhtln4() {
        return ohtln4;
    }

    public void setOhtln4(String ohtln4) {
        this.ohtln4 = ohtln4;
    }

    public String getOhtln5() {
        return ohtln5;
    }

    public void setOhtln5(String ohtln5) {
        this.ohtln5 = ohtln5;
    }

    public String getOhtls1() {
        return ohtls1;
    }

    public void setOhtls1(String ohtls1) {
        this.ohtls1 = ohtls1;
    }

    public String getOhtls2() {
        return ohtls2;
    }

    public void setOhtls2(String ohtls2) {
        this.ohtls2 = ohtls2;
    }

    public String getOhtls3() {
        return ohtls3;
    }

    public void setOhtls3(String ohtls3) {
        this.ohtls3 = ohtls3;
    }

    public String getOhtls4() {
        return ohtls4;
    }

    public void setOhtls4(String ohtls4) {
        this.ohtls4 = ohtls4;
    }

    public String getOhtlor() {
        return ohtlor;
    }

    public void setOhtlor(String ohtlor) {
        this.ohtlor = ohtlor;
    }

    public String getOhtlpl() {
        return ohtlpl;
    }

    public void setOhtlpl(String ohtlpl) {
        this.ohtlpl = ohtlpl;
    }

    public String getOhtlla() {
        return ohtlla;
    }

    public void setOhtlla(String ohtlla) {
        this.ohtlla = ohtlla;
    }

    public String getOhtisu() {
        return ohtisu;
    }

    public void setOhtisu(String ohtisu) {
        this.ohtisu = ohtisu;
    }

    public String getOhtrsu() {
        return ohtrsu;
    }

    public void setOhtrsu(String ohtrsu) {
        this.ohtrsu = ohtrsu;
    }

    public String getOhtvasu() {
        return ohtvasu;
    }

    public void setOhtvasu(String ohtvasu) {
        this.ohtvasu = ohtvasu;
    }

    public String getOhtipe() {
        return ohtipe;
    }

    public void setOhtipe(String ohtipe) {
        this.ohtipe = ohtipe;
    }

    public String getOhtvape() {
        return ohtvape;
    }

    public void setOhtvape(String ohtvape) {
        this.ohtvape = ohtvape;
    }

    public String getOhtipr() {
        return ohtipr;
    }

    public void setOhtipr(String ohtipr) {
        this.ohtipr = ohtipr;
    }

    public BigDecimal getOhtmws() {
        return ohtmws;
    }

    public void setOhtmws(BigDecimal ohtmws) {
        this.ohtmws = ohtmws;
    }

    public String getOhtrfw() {
        return ohtrfw;
    }

    public void setOhtrfw(String ohtrfw) {
        this.ohtrfw = ohtrfw;
    }

    public LocalDate getOhtfoa() {
        return ohtfoa;
    }

    public void setOhtfoa(LocalDate ohtfoa) {
        this.ohtfoa = ohtfoa;
    }

    public BigDecimal getOhtges() {
        return ohtges;
    }

    public void setOhtges(BigDecimal ohtges) {
        this.ohtges = ohtges;
    }

    public BigDecimal getOhtzab() {
        return ohtzab;
    }

    public void setOhtzab(BigDecimal ohtzab) {
        this.ohtzab = ohtzab;
    }

    public BigDecimal getOhtgpb() {
        return ohtgpb;
    }

    public void setOhtgpb(BigDecimal ohtgpb) {
        this.ohtgpb = ohtgpb;
    }

    public BigDecimal getOhtspb() {
        return ohtspb;
    }

    public void setOhtspb(BigDecimal ohtspb) {
        this.ohtspb = ohtspb;
    }

    public BigDecimal getOhtgsb() {
        return ohtgsb;
    }

    public void setOhtgsb(BigDecimal ohtgsb) {
        this.ohtgsb = ohtgsb;
    }

    public Character getOhtinvtyp() {
        return ohtinvtyp;
    }

    public void setOhtinvtyp(Character ohtinvtyp) {
        this.ohtinvtyp = ohtinvtyp;
    }

    public String getOhtpdf() {
        return ohtpdf;
    }

    public void setOhtpdf(String ohtpdf) {
        this.ohtpdf = ohtpdf;
    }
}
