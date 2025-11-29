package de.kirizleev.parser.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

import java.util.ArrayList;
import java.util.List;

public class HeadBlock {
    @JsonUnwrapped
    private final Head head;

    @JsonProperty("HEAD_TEXT")
    private final List<Text> textsOfHead = new ArrayList<>();

    @JsonProperty("HEAD_ALC")
    private final List<Alc> alcsOfHead = new ArrayList<>();

    @JsonProperty("POS")
    private final List<PosBlock> posBlocksOfHead = new ArrayList<>();

    public HeadBlock(Head head) {
        this.head = head;
    }

    public Head getHead() {
        return head;
    }

    public List<Text> getTextsOfHead() {
        return textsOfHead;
    }

    public void addToTextsOfHead(Text text) {
        textsOfHead.add(text);
    }

    public int getSizeTextsOfHead() {
        return textsOfHead.size();
    }

    public List<Alc> getAlcsOfHead() {
        return alcsOfHead;
    }

    public void addToAlcsOfHead(Alc alc) {
        alcsOfHead.add(alc);
    }

    public int getSizeAlcsOfHead() {
        return alcsOfHead.size();
    }

    public List<PosBlock> getPosBlocksOfHead() {
        return posBlocksOfHead;
    }

    public void addToPosBlocksOfHead(PosBlock posBlock) {
        posBlocksOfHead.add(posBlock);
    }

    public int getSizePosBlocksOfHead() {
        return posBlocksOfHead.size();
    }
}