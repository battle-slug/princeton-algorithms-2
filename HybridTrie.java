package com.demshin.algorithms2;


public class HybridTrie {
    private static final int R = 256;        // english Alphabet
    private Node[] root = new Node[R];
    
    public class Node {
        public char c;                 // character
        public Node left, mid, right;  // left, middle, and right subtries
        public Object val;              // value associated with string
    }

    public Object get(String key) {
        Node x = get(root[key.charAt(0)], key, 1);
        if (x == null) return null;
        return x.val;
    }
    
    private Node get(Node x, String key, int d) {
        if (key == null) throw new NullPointerException();
        if (key.length() == 0) throw new IllegalArgumentException("key must have length >= 1");
        if (x == null) return null;
        if (d == key.length() ) return x; 
        char c = key.charAt(d);
        if      (c < x.c)              return get(x.left,  key, d);
        else if (c > x.c)              return get(x.right, key, d);
        else if (d < key.length() - 1) return get(x.mid,   key, d+1);
        else                           return x;
    }
    
    public Node getPrefixEnd(String prefix) {
        Node x = getPrefixEnd(root[prefix.charAt(0)], prefix, 1);
        if (x == null) return null;
        return x;
    }
    
    private Node getPrefixEnd(Node x, String key, int d) {
        if (key == null) throw new NullPointerException();
        if (key.length() == 0) throw new IllegalArgumentException("key must have length >= 1");
        if (x == null) return null;
        if (d == key.length() ) return x;
        char c = key.charAt(d);
        if      (c < x.c)              return get(x.left,  key, d);
        else if (c > x.c)              return get(x.right, key, d);
        else if (d < key.length() - 1) return get(x.mid,   key, d+1);
        else                           return x;
    }
    
    public Node getNextNode(Node x, char c) {
        if (x == null) {
            x = root[c];
            return x;
        }
        while (true) {
            if      (c < x.c && x.left != null) x = x.left;
            else if (c > x.c && x.right != null) x = x.right;
            else if (c == x.c) {
                if (x.mid == null) {
                break;
                }
                else {
                x = x.mid;
                break;
                }
            }
            else return null; 
        }
        return x;
        
    }
    
    public boolean contains(String key) {
        return get(key) != null;
    }

    public void put(String key, Object val) {
        root[key.charAt(0)] = put(root[key.charAt(0)], key, val, 1);
    } 
    
    private Node put(Node x, String s, Object val, int d) {
        if (d == s.length() ) return x;
            
        char c = s.charAt(d);
        if (x == null) {
            x = new Node();
            x.c = c;
        }
        if      (c < x.c)             x.left  = put(x.left,  s, val, d);
        else if (c > x.c)             x.right = put(x.right, s, val, d);
        else if (d < s.length() - 1)  x.mid   = put(x.mid,   s, val, d+1);
        else                          x.val   = val;
        return x;
    }
    
    public Iterable<String> prefixMatch(String prefix) {
        Node x = get(root[prefix.charAt(0)], prefix, 1);
        if (x == null) return null;
        Queue<String> queue = new Queue<String>();
        if (x.val != null) queue.enqueue(prefix);
        collect(x.mid, prefix, queue);
        return queue;
    }
    
    private void collect(Node x, String prefix, Queue<String> queue) {
        if (x == null) return;
        collect(x.left,  prefix,       queue);
        if (x.val != null) queue.enqueue(prefix + x.c);
        collect(x.mid,   prefix + x.c, queue);
        collect(x.right, prefix,       queue);
    }
    
    
    
    
}
