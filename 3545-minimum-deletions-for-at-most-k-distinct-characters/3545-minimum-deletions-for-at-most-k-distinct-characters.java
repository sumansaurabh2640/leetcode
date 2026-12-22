
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count character frequencies
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Collect non-zero frequencies
        List<Integer> list = new ArrayList<>();

        for (int count : freq) {
            if (count > 0) {
                list.add(count);
            }
        }

        // Sort frequencies in ascending order
        Collections.sort(list);

        int deletions = 0;
        int distinct = list.size();

        // Delete characters with smallest frequencies
        for (int i = 0; distinct > k; i++) {
            deletions += list.get(i);
            distinct--;
        }

        return deletions;
    }
}
