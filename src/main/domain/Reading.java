package domain;

import utils.StringUtils;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class Reading {
    private String keyword;
    private Spread spread;
    private Deck deck;
    private List<Card> cards;
    private String date;
    private String folderPath; //for assigned interpretation

    public Reading(String keyword, Spread spread, Deck deck, List<Card> cards, String date) {
        this.keyword=keyword;
    this.spread = spread;
        this.deck = deck;
        this.cards = cards;
        this.date = date;
        this.folderPath = "readings"+ StringUtils.toSlug(keyword+date);
    }
    public String getInterpretation() {
        if (folderPath == null) {
            System.out.println("file just got done cooking");
            return "if it got this far something's wrong";
        }

        Path path = Path.of(folderPath, "interpretation.txt");

        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public String getKeyword() {
        return keyword;
    }

    public Spread getSpread() {
        return spread;
    }

    public Deck getDeck() {
        return deck;
    }

    public List<Card> getCards() {
        return cards;
    }

    public String getDate() {
        return date;
    }

    public String getFolderPath() {
        return folderPath;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Reading reading = (Reading) o;
        return Objects.equals(keyword, reading.keyword) && Objects.equals(date, reading.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keyword, date);
    }

    @Override
    public String toString() {
        return "Reading{" +
                "keyword='" + keyword + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
