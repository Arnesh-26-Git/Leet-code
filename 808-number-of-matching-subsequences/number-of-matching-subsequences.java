import java.util.*;

class Solution {
    private static class Node {
        final int wordIdx;
        final int charIdx;

        Node(int wordIdx, int charIdx) {
            this.wordIdx = wordIdx;
            this.charIdx = charIdx;
        }
    }

    public int numMatchingSubseq(String s, String[] words) {
        @SuppressWarnings("unchecked")
        Queue<Node>[] buckets = new ArrayDeque[26];
        for (int i = 0; i < 26; i++) {
            buckets[i] = new ArrayDeque<>();
        }

        for (int i = 0; i < words.length; i++) {
            char first = words[i].charAt(0);
            buckets[first - 'a'].offer(new Node(i, 0));
        }

        int matched = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            Queue<Node> bucket = buckets[ch - 'a'];
            int size = bucket.size();

            for (int k = 0; k < size; k++) {
                Node cur = bucket.poll();
                int nextIdx = cur.charIdx + 1;
                String w = words[cur.wordIdx];

                if (nextIdx == w.length()) {
                    matched++;
                } else {
                    char nextChar = w.charAt(nextIdx);
                    buckets[nextChar - 'a'].offer(new Node(cur.wordIdx, nextIdx));
                }
            }
        }

        return matched;
    }
}