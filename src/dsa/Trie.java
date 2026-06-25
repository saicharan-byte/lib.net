package dsa;

import java.util.ArrayList;

public class Trie {

    class TrieNode {
        TrieNode[] children = new TrieNode[128]; // support ASCII characters
        boolean isEnd;
        String fullWord; // store original word with original casing
    }

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insertWord(String word) {
        if (word == null || word.isEmpty()) return;
        TrieNode current = root;
        String lower = word.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            int index = lower.charAt(i);
            if (index >= 128) continue;
            if (current.children[index] == null)
                current.children[index] = new TrieNode();
            current = current.children[index];
        }
        current.isEnd = true;
        current.fullWord = word;
    }

    public boolean searchWord(String word) {
        if (word == null || word.isEmpty()) return false;
        TrieNode current = root;
        String lower = word.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            int index = lower.charAt(i);
            if (index >= 128) return false;
            if (current.children[index] == null) return false;
            current = current.children[index];
        }
        return current.isEnd;
    }

    public ArrayList<String> suggestions(String prefix) {
        ArrayList<String> result = new ArrayList<>();
        if (prefix == null || prefix.isEmpty()) return result;

        TrieNode current = root;
        String lower = prefix.toLowerCase();

        for (int i = 0; i < lower.length(); i++) {
            int index = lower.charAt(i);
            if (index >= 128) return result;
            if (current.children[index] == null) return result;
            current = current.children[index];
        }

        collectWords(current, result);
        return result;
    }

    private void collectWords(TrieNode node, ArrayList<String> result) {
        if (node == null) return;
        if (node.isEnd) result.add(node.fullWord);

        for (int i = 0; i < 128; i++) {
            if (node.children[i] != null)
                collectWords(node.children[i], result);
        }
    }
}
