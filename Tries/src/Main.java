import java.util.*;

public class Main {
    /*
    Trie Data Structure
        -Prefix Tree
        -Retrieval Tree
        -K-ary Tree
            A
           / \
          L   M
         / \
        L   S
             \
              O


            (root)
            /    \
           t      a
          /        \
         h          n
        /            \
       e              y
      /\ \
     r  i e
    /    \
   e      r

    */
//    static class Node {
//        Node [] children = new Node[26];
//        boolean eow = false;
//
//        Node() {
//            for (int i = 0; i < 26; i++) {
//                children[i] = null;
//            }
//        }
//    }
//
//    public static Node root = new Node();
//
//    //Insert in Trie O(L)
//    public static void insert (String word) { //O(L)
//        Node curr = root;
//        for (int level = 0; level < word.length(); level++) {
//            int idx = word.charAt(level) - 'a';
//            if (curr.children[idx] == null) {
//                curr.children[idx] = new Node();
//            }
//            curr = curr.children[idx];
//        }
//        curr.eow = true;
//    }

    /*
    Search in Trie O(L)
        key = "thee"  key = "thor"
            (root)
            /    \
           t      a
          /        \
         h          n
        /            \
       e               y
      /\ \
     r  i e
    /    \
   e      r

    */

//    public static boolean search(String key) { //O(L)
//        Node curr = root;
//        for (int level = 0; level < key.length(); level++) {
//            int idx = key.charAt(level) - 'a';
//            if(curr.children[idx] == null)
//                return false;`
//            curr = curr.children[idx];
//        }
//
//        return curr.eow;
//    }

    /*
    Word Break Problem
        -Given an input string and a dictionary of words,
        find out if the input string can be broken into a
        space-separated sequence of dictionary words.

        [] words = {"i", "like", "sam", "samsung", "mobile", "ice"}
        key = "ilikesamsung"

        output : true
    */

//    public static boolean wordBreak(String key) { //O(L)
//        if (key.length() == 0)
//            return true;
//
//        for (int i = 1; i <= key.length(); i++)
//            //substring(beg idx, last idx)
//            //substring(0, i)
//            if (search(key.substring(0, i)) && wordBreak(key.substring(i)))
//                return true;
//
//        return false;
//    }

    /*
    Prefix Problem
        -Find shortest unique prefix for every
        word in a given list. Assume no word is
        prefix of another.

        [] arr = {"zebra", "dog", "duck", "dove"}
        ans = {"z", "dog", "du", "dov"}
    */
//    static class Node {
//        Node [] children = new Node[26];
//        boolean eow = false;
//        int freq;
//
//        Node() {
//            for (int i = 0; i < 26; i++)
//                children[i] = null;
//
//            freq = 1;
//        }
//    }
//
//    public static Node root = new Node();
//    public static void insert (String word) { //O(L)
//        Node curr = root;
//        for (int i = 0; i < word.length(); i++) {
//            int idx = word.charAt(i) - 'a';
//            if (curr.children[idx] == null)
//                curr.children[idx] = new Node();
//             else
//                curr.children[idx].freq++;
//
//             curr = curr.children[idx];
//        }
//        curr.eow = true;
//    }

//    public static void findPrefix(Node root, String ans) { //O(L) Levels in my trie or longest words
//        if (root == null)
//            return;
//
//        if (root.freq == 1) {
//            System.out.println(ans);
//            return;
//        }
//
//        for (int i = 0; i < root.children.length; i++) {
//            if (root.children[i] != null)
//                findPrefix(root.children[i], ans+(char)(i+'a'));
//        }
//    }

    static class Node {
        Node [] children = new Node[26];
        boolean eow = false;

        Node() {
            for (int i = 0; i < 26; i++)
                children[i] = null;
        }
    }

    public static Node root = new Node();
    public static void insert (String word) { //O(L)
        int level = 0;
        int len = word.length();
        int idx = 0;

        Node curr = root;
        for (; level < len; level++) {
            idx = word.charAt(level) - 'a';
            if (curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static boolean search(String key) { //O(L)
        int level = 0;
        int len = key.length();
        int idx = 0;

        Node curr = root;
        for (; level < key.length(); level++) {
            idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null)
                return false;
            curr = curr.children[idx];
        }

        return curr.eow;
    }

    //startsWith Problem
    public static boolean startsWith(String preFix) { //O(L)
        Node curr = root;

        for (int i = 0; i < preFix.length(); i++) {
            int idx = preFix.charAt(i) -'a';
            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }

        return true;
    }

    //Count Unique SubStrings
    public static int countNodes(Node root) {
        if (root == null)
            return 0;

        int count = 0;
        for (int i = 0; i < 26; i++)
            if (root.children[i] != null)
                count += countNodes(root.children[i]);

        return count+1;
    }

    //Longest Word with all Prefixes
    public static String ans = "";
    public static void longestWord(Node root, StringBuilder temp) {
        if (root == null)
            return;

        for (int i = 0; i < 26; i++) { //a b c d e
            if (root.children[i] != null && root.children[i].eow == true) {
                char ch = (char) (i+'a');
                temp.append(ch);

                if (temp.length() > ans.length())
                    ans = temp.toString();

                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length()-1); //bactrack
            }
        }

//        for (int i = 25; i >= 0; i--) { //z y x w
//            if (root.children[i] != null && root.children[i].eow == true) {
//                char ch = (char) (i+'a');
//                temp.append(ch);
//
//                if (temp.length() > ans.length())
//                    ans = temp.toString();
//
//                longestWord(root.children[i], temp);
//                temp.deleteCharAt(temp.length()-1); //bactrack
//            }
//        }
    }



    public static void main(String[] args) {
        //insert
//        String [] words = {"the", "a", "there", "their", "any", "thee"};
//        for (String word : words)
//            insert(word);

        //Search
//        System.out.println(search("any"));
//        System.out.println(search("an"));

        //Word Break Problem
//        String [] words = {"i", "like", "sam", "samsung", "mobile", "ice"};
//        for (String w : words)
//            insert(w);
//
//        String key = "ilikesamsung";
//        System.out.println(wordBreak(key));
//        System.out.println(wordBreak("ilikesam"));
//        System.out.println(wordBreak("ilikesung"));

        //Prefix Problem
//        String [] arr = {"zebra", "dog", "duck", "dove"};
//        for (String w : arr)
//            insert(w);
//
//        root.freq = -1;
//        findPrefix(root, "");

        /*
        startsWith Problem
            -Create a function boolean startsWith(String prefix)
            for a trie. Returns true if there is a previously
            inserted string word that has the prefix   , and
            false otherwise.

            []words = {"apple", "app", "mango", "man", "woman"}

            prefix = "app"  output: true
            prefix = "moon"  output: false
            prefix = "man"  output: true

        */

//        String []words = {"apple", "app", "mango", "man", "woman"};
//        String prefix1 = "app"; //true
//        String prefix2 = "moon"; //false
//
//        for (String w : words)
//            insert(w);
//
//        System.out.println(startsWith(prefix1));
//        System.out.println(startsWith(prefix2));


        /*
        Count Unique SubStrings
            -Given a string of length n of lowercase alphabet
            characters, we need to count total number of distinct
            substrings of this string.

           str = "ababa"
           ans = 10
        */

        //suffix -> insert in trie
//        String str = "ababa";
//        String str = "apple";
//
//        for (int i = 0; i < str.length(); i++) {
//            String suffix = str.substring(i);
//            insert(suffix);
//        }
//
//        System.out.println(countNodes(root));

        /*
        Longest Word with all Prefixes
            -Find the longest string in words such
            that every prefix of it is also in words.

            words = {"a", "banana", "app", "appl", "ap", "apply", "apple"}
            ans = "apple"
        */

        String [] words = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        for (String w : words)
            insert(w);

        longestWord(root, new StringBuilder(""));
        System.out.println(ans);

//        ArrayList<Integer> list = new ArrayList<>();
//        for (int i = 0; i <3; i++) {
//            list.add(i);
//        }
//
//        ArrayList<Integer> list2 = list;
//        list2.add(0);
//        System.out.println(list);
//        System.out.println(list2);
//        this commented section is not a part of Tries
    }
}