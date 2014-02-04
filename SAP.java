package com.demshin.algorithms2;
import java.util.ArrayList;


public class SAP {
 // constructor takes a digraph (not necessarily a DAG)
    private Digraph G;
    private int cacheLength;
    private int cacheAncestor;
    private int cacheV;
    private int cacheW;
    
    public SAP(Digraph G) {
        this.G = new Digraph(G);
    }

    // length of shortest ancestral path between v and w; -1 if no such path
    public int length(int v, int w) {
        if (v < 0 || w < 0) throw new IndexOutOfBoundsException();
        if (v >= G.V() || w >= G.V()) throw new IndexOutOfBoundsException();
        if (v == cacheV && w == cacheW) return cacheLength;
        ArrayList<Integer> ancestors = new ArrayList<Integer>();
        int length = Integer.MAX_VALUE;
        BreadthFirstDirectedPaths fv = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths fw = new BreadthFirstDirectedPaths(G, w);
        for (int i = 0; i < G.V(); i++) {
            if (fv.hasPathTo(i) && fw.hasPathTo(i)) {
                ancestors.add(i);
            }
        }
        for (int element : ancestors) {
            if (fv.distTo(element) + fw.distTo(element) < length) {
                length = fv.distTo(element) + fw.distTo(element);
            }
        }
        if (length == Integer.MAX_VALUE) return -1;
        else return length;
    }

    // a common ancestor of v and w that participates in a shortest ancestral path; -1 if no such path
    public int ancestor(int v, int w) {
        if (v < 0 || w < 0) throw new IndexOutOfBoundsException();
        if (v >= G.V() || w >= G.V()) throw new IndexOutOfBoundsException();
        if (v == cacheV && w == cacheW) return cacheAncestor;
        ArrayList<Integer> ancestors = new ArrayList<Integer>();
        int ancestor = -1;
        int length = Integer.MAX_VALUE;
        BreadthFirstDirectedPaths fv = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths fw = new BreadthFirstDirectedPaths(G, w);
        for (int i = 0; i < G.V(); i++) {
            if (fv.hasPathTo(i) && fw.hasPathTo(i)) {
                ancestors.add(i);
            } 
        }
        for (int element : ancestors) {
            if (fv.distTo(element) + fw.distTo(element) < length) {
                length = fv.distTo(element) + fw.distTo(element);
                ancestor = element;
            }
            if (fv.distTo(element) + fw.distTo(element) < length) {
                cacheLength = fv.distTo(element) + fw.distTo(element);
            }
        }
        return ancestor;
    }

    // length of shortest ancestral path between any vertex in v and any vertex in w; -1 if no such path
    public int length(Iterable<Integer> v, Iterable<Integer> w) {
        for (int i : v) {
            if (i < 0 || i >= G.V()) throw new IndexOutOfBoundsException();
        }
        for (int i : w) {
            if (i < 0 || i >= G.V()) throw new IndexOutOfBoundsException();
        }
        ArrayList<Integer> ancestors = new ArrayList<Integer>();
        int length = Integer.MAX_VALUE;
        BreadthFirstDirectedPaths fv = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths fw = new BreadthFirstDirectedPaths(G, w);
        for (int i = 0; i < G.V(); i++) {
            if (fv.hasPathTo(i) && fw.hasPathTo(i)) {
                ancestors.add(i);
            }
        }
        for (int element : ancestors) {
            if (fv.distTo(element) + fw.distTo(element) < length) {
                length = fv.distTo(element) + fw.distTo(element);
            }
            if (fv.distTo(element) + fw.distTo(element) < length) {
                length = fv.distTo(element) + fw.distTo(element);
                cacheAncestor = element;
            }
        }
        if (length == Integer.MAX_VALUE) return -1;
        else return length;
        
    }

    // a common ancestor that participates in shortest ancestral path; -1 if no such path
    public int ancestor(Iterable<Integer> v, Iterable<Integer> w) {
        for (int i : v) {
            if (i < 0 || i >= G.V()) throw new IndexOutOfBoundsException();
        }
        for (int i : w) {
            if (i < 0 || i >= G.V()) throw new IndexOutOfBoundsException();
        }
        ArrayList<Integer> ancestors = new ArrayList<Integer>();
        int ancestor = -1;
        int length = Integer.MAX_VALUE;
        BreadthFirstDirectedPaths fv = new BreadthFirstDirectedPaths(G, v);
        BreadthFirstDirectedPaths fw = new BreadthFirstDirectedPaths(G, w);
        for (int i = 0; i < G.V(); i++) {
            if (fv.hasPathTo(i) && fw.hasPathTo(i)) {
                ancestors.add(i);
            } 
        }
        for (int element : ancestors) {
            if (fv.distTo(element) + fw.distTo(element) < length) {
                length = fv.distTo(element) + fw.distTo(element);
                ancestor = element;
            }
        }
        return ancestor;
    }
 
    // for unit testing of this class (such as the one below)
    public static void main(String[] args) {
        In in = new In("/Users/alex/Downloads/digraph1.txt");
        Digraph G = new Digraph(in);
        SAP sap = new SAP(G);
        
        in = new In("/Users/alex/Downloads/vw.txt");
        ArrayList<Integer> v = new ArrayList<Integer>();
        String[] line = in.readLine().split(" ");
        for (String i: line) {
            System.out.print(i + " "); 
            v.add(Integer.parseInt(i));
        }
        System.out.println(""); 
        ArrayList<Integer> w = new ArrayList<Integer>();
        String[] line2 = in.readLine().split(" ");
        for (String i: line2) {
        System.out.print(i + " ");    
            w.add(Integer.parseInt(i));
        }
        
        int length   = sap.length(v, w);
        int ancestor = sap.ancestor(v, w);
        StdOut.printf("length = %d, ancestor = %d\n", length, ancestor);
    }
}
