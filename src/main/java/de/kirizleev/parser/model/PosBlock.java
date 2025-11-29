package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

import java.util.ArrayList;
import java.util.List;

public class PosBlock {
    @JsonUnwrapped
    private final Pos pos;

    @JsonProperty("POS_TEXT")
    private List<Text> textsOfPos = new ArrayList<>();

    @JsonProperty("POS_ALC")
    private List<Alc> alcsOfPos = new ArrayList<>();

    public PosBlock(Pos pos) {
        this.pos = pos;
    }

    public Pos getPos() {
        return pos;
    }

    public List<Text> getTextsOfPos() {
        return textsOfPos;
    }

    public void setTextsOfPos(List<Text> textsOfPos) {
        this.textsOfPos = textsOfPos;
    }

    public void addToTextsOfPos(Text text) {
        textsOfPos.add(text);
    }

    public int getSizeOfTextsOfPos() {
        return textsOfPos.size();
    }

    public List<Alc> getAlcsOfPos() {
        return alcsOfPos;
    }

    public void setAlcsOfPos(List<Alc> alcsOfPos) {
        this.alcsOfPos = alcsOfPos;
    }

    public void addToAlcsOfPos(Alc alc) {
        alcsOfPos.add(alc);
    }

    public int getSizeOfAlcsOfPos() {
        return alcsOfPos.size();
    }
}
