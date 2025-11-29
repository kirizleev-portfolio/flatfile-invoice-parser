package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Text {

    @JsonProperty("RECID")
    private String recid;

    @JsonProperty("OTXTXT1")
    private String otxtxt1;

    @JsonProperty("OTXTXT2")
    private String otxtxt2;

    @JsonProperty("OTXTXT3")
    private String otxtxt3;

    @JsonProperty("OTXTXT4")
    private String otxtxt4;

    @JsonProperty("OTXTXT5")
    private String otxtxt5;

    @JsonProperty("OTXLNG")
    private String otxlng;

    public Text() {}

    public String getRecid() {
        return recid;
    }

    public void setRecid(String recid) {
        this.recid = recid;
    }

    public String getOtxtxt1() {
        return otxtxt1;
    }

    public void setOtxtxt1(String otxtxt1) {
        this.otxtxt1 = otxtxt1;
    }

    public String getOtxtxt2() {
        return otxtxt2;
    }

    public void setOtxtxt2(String otxtxt2) {
        this.otxtxt2 = otxtxt2;
    }

    public String getOtxtxt3() {
        return otxtxt3;
    }

    public void setOtxtxt3(String otxtxt3) {
        this.otxtxt3 = otxtxt3;
    }

    public String getOtxtxt4() {
        return otxtxt4;
    }

    public void setOtxtxt4(String otxtxt4) {
        this.otxtxt4 = otxtxt4;
    }

    public String getOtxtxt5() {
        return otxtxt5;
    }

    public void setOtxtxt5(String otxtxt5) {
        this.otxtxt5 = otxtxt5;
    }

    public String getOtxlng() {
        return otxlng;
    }

    public void setOtxlng(String otxlng) {
        this.otxlng = otxlng;
    }
}
