package domain;

import utils.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Spread {
    private String spreadName;
    private String folderPath; //from here we will be getting the data for each of the card positions
    private int numOfCards;


    public Spread(String spreadName, String folderPath, int numOfCards) {
        this.spreadName = spreadName;
        this.folderPath = "spreads/"+ StringUtils.toSlug(spreadName);
        this.numOfCards = numOfCards;
    }

    public String getSpreadName() {
        return spreadName;
    }

    public String getFolderPath() {
        return folderPath;
    }

    public int getNumOfCards() {
        return numOfCards;
    }

    public Map<Integer, String> getMeaning() {
        if (folderPath == null) {
            System.out.println("file just got done cooking");
            return null;
        }

        Path path = Path.of(folderPath, "positions.txt");

        try {
            String s = Files.readString(path);
            String[] positionMeanings=s.split("&&&");
            System.out.println(positionMeanings.length+" "+numOfCards);
            var positionMeaningsMap= new HashMap<Integer, String>();

            int k=0;
            for (String meaning:positionMeanings){
                positionMeaningsMap.put(k, meaning);
            }
            return positionMeaningsMap;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Spread spread = (Spread) o;
        return Objects.equals(spreadName, spread.spreadName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(spreadName);
    }
}
