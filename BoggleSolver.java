package com.demshin.algorithms2;
import java.util.Hashtable;


public class BoggleSolver {
    private HybridTrie trieOfWords;
    private Hashtable<String, Integer> generated;
    private int rows;
    private int cols;

 // Initializes the data structure using the given array of strings as the dictionary.
    // (You can assume each word in the dictionary contains only the uppercase letters A through Z.)
    public BoggleSolver(String[] dictionary) {
        trieOfWords = new HybridTrie();
        for (int i = 0; i < dictionary.length; i++) {
            trieOfWords.put(dictionary[i], i);
        }
        generated = new Hashtable<String, Integer>();
    }

    // Returns the set of all valid words in the given Boggle board, as an Iterable.
    public Iterable<String> getAllValidWords(BoggleBoard board) {
        generated.clear();
        rows = board.rows();
        cols = board.cols();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                StringBuilder word = new StringBuilder();
                boolean[] marked = new boolean[rows*cols];
                Stack<Integer> stack = new Stack<Integer>();
                dfs(i, j, marked, word, board, stack, null);
            }
        }
        return generated.keySet();
    }
    
        private void dfs(int i, int j, boolean[] marked, StringBuilder word1, BoggleBoard board, Stack<Integer> stack, HybridTrie.Node node) {
        if (i < 0 || j < 0 || i >= rows || j >= cols) {
            while (!stack.isEmpty()) marked[stack.pop()] = false;
            return;
        }
        if (marked[cols*i+j]) { 
            while (!stack.isEmpty()) marked[stack.pop()] = false;
            return;
        }
        marked[cols*i+j] = true;
        stack.push(cols*i+j);
        char letter = board.getLetter(i, j);
        StringBuilder word = new StringBuilder(word1);
        if (letter == 'Q') {
            word.append("QU");
            node = trieOfWords.getNextNode(node, 'Q');
            node = trieOfWords.getNextNode(node, 'U');
        }
        else  { 
            word.append(letter);;
            node = trieOfWords.getNextNode(node, letter);
        }
        
        if (node != null) {
        if (word.length() < 3) {
            Stack<Integer> stack1 = new Stack<Integer>();
            dfs(i, j+1, marked, word, board, stack1, node);
            dfs(i, j-1, marked, word, board, stack1, node);
            dfs(i+1, j, marked, word, board, stack1, node);
            dfs(i-1, j, marked, word, board, stack1, node);
            dfs(i-1, j+1, marked, word, board, stack1, node);
            dfs(i+1, j+1, marked, word, board, stack1, node);
            dfs(i-1, j-1, marked, word, board, stack1, node);
            dfs(i+1, j-1, marked, word, board, stack1, node);
        }
        else {
            String wordToString = word.toString();
            if (trieOfWords.contains(wordToString)) generated.put(wordToString, 1);
            Stack<Integer> stack1 = new Stack<Integer>();
            dfs(i, j+1, marked, word, board, stack1, node);
            dfs(i, j-1, marked, word, board, stack1, node);
            dfs(i+1, j, marked, word, board, stack1, node);
            dfs(i-1, j, marked, word, board, stack1, node);
            dfs(i-1, j+1, marked, word, board, stack1, node);
            dfs(i+1, j+1, marked, word, board, stack1, node);
            dfs(i-1, j-1, marked, word, board, stack1, node);
            dfs(i+1, j-1, marked, word, board, stack1, node);
        }
        
        }
        while (!stack.isEmpty()) marked[stack.pop()] = false;
    }

    // Returns the score of the given word if it is in the dictionary, zero otherwise.
    // (You can assume the word contains only the uppercase letters A through Z.)
    public int scoreOf(String word) {
        if (!trieOfWords.contains(word)) return 0;
        int sum = 0;
        if (word.length() == 3 || word.length() == 4) sum += 1;
        else if (word.length() == 5) sum += 2;
        else if (word.length() == 6) sum += 3;
        else if (word.length() == 7) sum += 5;
        else if (word.length() > 7) sum += 11;
        return sum;
    }
    
    public static void main(String[] args)
    {
//        In in = new In(args[0]);
            In in = new In("/Users/alex/Documents/workspace/AlgorithmsII/src/boggle/dictionary-algs4.txt");

        String[] dictionary = in.readAllStrings();
        BoggleSolver solver = new BoggleSolver(dictionary);
        
//        BoggleBoard board = new BoggleBoard(args[1]);
        BoggleBoard board = new BoggleBoard("/Users/alex/Documents/workspace/AlgorithmsII/src/boggle/board4x4.txt");
        int score = 0;
        long begin = System.currentTimeMillis();
        for (String word : solver.getAllValidWords(board))
            
        {
            
            StdOut.println(word);
            score += solver.scoreOf(word);
        }
        
        StdOut.println("Score = " + score);
        long end1 = System.currentTimeMillis();
        System.out.println("Everything took " + (end1-begin)+"ms");
    }
}
