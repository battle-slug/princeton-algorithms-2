package com.demshin.algorithms2;
public class Outcast {
    private WordNet wn;

    public Outcast(WordNet wordnet) {
        wn = wordnet;
    }

    // given an array of WordNet nouns, return an outcast
    public String outcast(String[] nouns) {
        String outc = null;
        int maxDistance = 0;
        for (String noun1 : nouns) {
            int tempDistance = 0;
            for (String noun2 : nouns) {
                if (!noun2.equals(noun1)) tempDistance += wn.distance(noun1, noun2);
            }

            if (maxDistance < tempDistance) { 
                maxDistance = tempDistance;
                outc = noun1;
            }
        }
        return outc;

    }

    // for unit testing of this class (such as the one below)
    public static void main(String[] args) {
        WordNet wn = new WordNet("/Users/alex/Downloads/synsets.txt", "/Users/alex/Downloads/hypernyms.txt");
        Outcast out = new Outcast(wn);
        In in = new In("/Users/alex/Downloads/wordnet/outcast5a.txt");
        String[] nouns = new String[5];
        int i = 0;
        while (in.hasNextLine()) {
            nouns[i] = in.readLine();
            System.out.println(nouns[i]);
            i++;
            
        }
        System.out.println(out.outcast(nouns));
    }
}

