package com.demshin.algorithms2;
import java.util.ArrayList;
import java.util.Hashtable;

public class BaseballElimination {
    private final int numberOfTeams;
    private final ArrayList<String> teams;
    private int[] wins;
    private int[] loss;
    private int[] remains;
    private int[][] against;
    private int maxWin;
    public BaseballElimination(String filename) {                    // create a baseball division from given filename in format specified below
        In sc = new In(filename);
        numberOfTeams = sc.readInt();
        wins = new int[numberOfTeams];
        loss = new int[numberOfTeams];
        remains = new int[numberOfTeams];
        against = new int[numberOfTeams][numberOfTeams];
        maxWin = 0;
        sc.readLine();
        teams = new ArrayList<String>();
        for (int i = 0; i < numberOfTeams; i++) {
            String nameOfTeam = sc.readString();
            teams.add(nameOfTeam);
                wins[i] = sc.readInt();
                if (maxWin < wins[i]) { 
                    maxWin = wins[i];
                }
                loss[i] = sc.readInt();
                remains[i] = sc.readInt();
                for (int j = 0; j < numberOfTeams; j++) {
                    against[i][j] = sc.readInt();
                }
        }     
    }
    
    private void contains(String team) { 
        if (teams.contains(team) == false) throw new IllegalArgumentException();
    }
    public int numberOfTeams() {                       // number of teams
        return numberOfTeams;
    }
    public Iterable<String> teams() {                               // all teams
        return teams;
    }
    public int wins(String team) {                     // number of wins for given team
        contains(team);
        int id = teams.indexOf(team);
        
        return wins[id];
    }
    public int losses(String team) {                    // number of losses for given team
        contains(team);
        int id = teams.indexOf(team);
        return loss[id];
    }
    public int remaining(String team) {                // number of remaining games for given team
        contains(team);
        int id = teams.indexOf(team);
        return remains[id];
    }
    public int against(String team1, String team2) {   // number of remaining games between team1 and team2
        contains(team1);
        contains(team2);
        int id1 = teams.indexOf(team1);
        int id2 = teams.indexOf(team2);
        return (int) against[id1][id2];
    }
    public boolean isEliminated(String team) {             // is given team eliminated?
        contains(team);
        int x = teams.indexOf(team);
        if (wins[x]+remains[x] < maxWin) return true;
        int base = (numberOfTeams - 1) * (numberOfTeams - 2) / 2; // magic formula from the forum
        double maxFlow = 0.0;
        int newVertex = 1;
        int s = 0;
        int t = base + numberOfTeams+1; //+1 because we add start(s) and sink(t), and all is zero-indexed
        FlowNetwork graph = new FlowNetwork(t+1);
        for (int i = 0; i < numberOfTeams; i++) {
            for (int j = i+1; j < numberOfTeams; j++) {
                if (i == j || i == x || j == x) continue;
                maxFlow += against[i][j];
                graph.addEdge(new FlowEdge(s, newVertex, against[i][j]));
                graph.addEdge(new FlowEdge(newVertex, base+i+1, Integer.MAX_VALUE));
                graph.addEdge(new FlowEdge(newVertex, base+j+1, Integer.MAX_VALUE));
                newVertex++;
            }
            if (i == x) continue;
            graph.addEdge(new FlowEdge(base+i+1, t, wins[x] + remains[x] - wins[i]));
        }
        FordFulkerson flow = new FordFulkerson(graph, s, t);
        return maxFlow != flow.value();
    }
    public Iterable<String> certificateOfElimination(String team) {  // subset R of teams that eliminates given team; null if not eliminated
        contains(team);
        if (!isEliminated(team)) return null;
        int x = teams.indexOf(team);
        ArrayList<String> toReturn = new ArrayList<String>();
        Hashtable<Integer, Integer> matches = new Hashtable<Integer, Integer>();
        for (int i = 0; i < numberOfTeams; i++) { // trivial elimination
            if (wins[x]+remains[x] < wins[i]) toReturn.add(teams.get(i));
        }
        if (!toReturn.isEmpty()) return toReturn;

        int base = (numberOfTeams - 1) * (numberOfTeams - 2) / 2;
        int newVertex = 1;
        int s = 0;
        int t = base + numberOfTeams+1; //+1 because we add start(s) and sink(t), and all is zero-indexed
        FlowNetwork graph = new FlowNetwork(t+1);
        for (int i = 0; i < numberOfTeams; i++) {
            for (int j = i+1; j < numberOfTeams; j++) {
                if (i == j || i == x || j == x) continue;
                matches.put(numberOfTeams*i+j, newVertex);
                graph.addEdge(new FlowEdge(s, newVertex, against[i][j]));
                graph.addEdge(new FlowEdge(newVertex, base+i+1, Integer.MAX_VALUE));
                graph.addEdge(new FlowEdge(newVertex, base+j+1, Integer.MAX_VALUE));
                newVertex++;
            }
            if (i == x) continue;
            graph.addEdge(new FlowEdge(base+i+1, t, wins[x] + remains[x] - wins[i]));
        }
        FordFulkerson flow = new FordFulkerson(graph, s, t);
        for (int i = 0; i < numberOfTeams; i++) {
            for (int j = i+1; j < numberOfTeams; j++) {
                if (matches.containsKey(numberOfTeams*i+j) && flow.inCut(matches.get(numberOfTeams*i+j))) {
                    toReturn.add(teams.get(i));
                    toReturn.add(teams.get(j));
                }
            }
        }
        if (!toReturn.isEmpty()) return toReturn;
        return null;
    }
    
    public static void main(String[] args) {
        BaseballElimination division = new BaseballElimination(args[0]);
//        BaseballElimination division = new BaseballElimination("/Users/alex/Documents/workspace/AlgorithmsII/src/baseball/teams8.txt");
        for (String team : division.teams()) {
            if (division.isEliminated(team)) {
                StdOut.print(team + " is eliminated by the subset R = { ");
                for (String t : division.certificateOfElimination(team))
                    StdOut.print(t + " ");
                StdOut.println("}");
            }
            else {
                StdOut.println(team + " is not eliminated");
            }
        }
    }
}
