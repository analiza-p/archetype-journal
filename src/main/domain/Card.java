package domain;


import utils.StringUtils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class Card {
    private String cardName;
    private String folderPath; //path to the folder where the card will have the assigned meanings
    //todo consider https://en.wikipedia.org/wiki/Multiton_pattern

    public Card(String cardName) {
        this.cardName = cardName;
        //this.folderPath = folderPath;
        this.folderPath = "cards/" + StringUtils.toSlug(cardName);
    }

    public String getCardName() {
        return cardName;
    }

    public String getFolderPath() {
        return folderPath;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return Objects.equals(cardName, card.cardName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cardName);
    }

    public String getMeaning() {
        if (folderPath == null) {
            System.out.println("file just got done cooking");
            return "if it got this far something's wrong";
        }

        Path path = Path.of(folderPath, "meanings.txt");

        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Card:" + cardName;
    }
}
