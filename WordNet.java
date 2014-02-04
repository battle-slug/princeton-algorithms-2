package com.demshin.algorithms2;
import java.util.ArrayList;
import java.util.Hashtable;


public class WordNet {
 // constructor takes the name of the two input files
    private Digraph G;
    private final SAP sap;
    private Hashtable<Integer, String> synsetByID;
    private Hashtable<String, ArrayList<Integer>> idByNoun;
    public WordNet(String synsets, String hypernyms) {
        synsetByID = new Hashtable<Integer, String>();
        idByNoun = new Hashtable<String, ArrayList<Integer>>();
        In in = new In(synsets);
        while (!in.isEmpty()) {
            String line = in.readLine();
            String[] splitLine = line.split(",");
            synsetByID.put(Integer.parseInt(splitLine[0]), splitLine[1]);
            String[] splitSynset = splitLine[1].split(" ");
            for (String synonim : splitSynset) {
                ArrayList<Integer> itId = new ArrayList<Integer>();
                itId.add(Integer.parseInt(splitLine[0]));
                if (!idByNoun.containsKey(synonim)) idByNoun.put(synonim, itId);
                else {
                    itId.addAll(idByNoun.get(synonim));
                    idByNoun.put(synonim, itId);
                }
            }
            if (!in.hasNextLine()) G = new Digraph(Integer.parseInt(splitLine[0])+1);
        }
        in = new In(hypernyms);
        while (!in.isEmpty()) {
            String line = in.readLine();
            String[] splitLine = line.split(",");
            for (String i : splitLine) {
                if (Integer.parseInt(i) < 0 || Integer.parseInt(i) >= G.V()) throw new IllegalArgumentException();
            }
            for (int i = 1; i < splitLine.length; i++) {
                G.addEdge(Integer.parseInt(splitLine[0]), Integer.parseInt(splitLine[i]));
            }
        }
        int amountOfRoots = 0;
        for (int i = 0; i < G.V(); i++) {
            if (!G.adj(i).iterator().hasNext()) amountOfRoots++;
        }
        if (amountOfRoots != 1) throw new IllegalArgumentException();
        
        DirectedCycle cycle = new DirectedCycle(G);
        if (cycle.hasCycle()) throw new IllegalArgumentException();
        
        sap = new SAP(G);  
    }

    // the set of nouns (no duplicates), returned as an Iterable
    public Iterable<String> nouns() {
        return idByNoun.keySet();
    }
//
    // is the word a WordNet noun?
    public boolean isNoun(String word) {
        return idByNoun.containsKey(word);
    }
//
    // distance between nounA and nounB (defined below)
    public int distance(String nounA, String nounB) {
        if (!isNoun(nounA) || !isNoun(nounB)) throw new IllegalArgumentException();
        return sap.length(idByNoun.get(nounA), idByNoun.get(nounB));
    }

    // a synset (second field of synsets.txt) that is the common ancestor of nounA and nounB
    // in a shortest ancestral path (defined below)
    public String sap(String nounA, String nounB) {
        if (!isNoun(nounA) || !isNoun(nounB)) throw new IllegalArgumentException();
        int ancestorId = sap.ancestor(idByNoun.get(nounA), idByNoun.get(nounB));
        return synsetByID.get(ancestorId);
        
    }

    // for unit testing of this class
//    public static void main(String[] args) {
//        WordNet wn = new WordNet("/Users/alex/Downloads/synsets.txt", "/Users/alex/Downloads/hypernyms.txt");
//    }
    
}
