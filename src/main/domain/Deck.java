package domain;

import utils.StringUtils;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public class Deck {
    private String deckName;
    private String folderPath;
    //this contains the long user description
    //the cover image
    //each of the cards, labeled properly


    public String getDeckName() {
        return deckName;
    }

    public String getFolderPath() {
        return folderPath;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Deck deck = (Deck) o;
        return Objects.equals(deckName, deck.deckName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(deckName);
    }

    public Deck(String deckName) {
        this.deckName = deckName;
        this.folderPath = "decks/"+ StringUtils.toSlug(deckName);
    }
    public String getDescription() {
        if (folderPath == null) {
            System.out.println("file just got done cooking");
            return "if it got this far something's wrong";
        }

        Path path = Path.of(folderPath, "description.txt");

        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Deck{" + deckName +"}";
    }
}
