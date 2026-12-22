class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int cnt = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                cnt++;
            }
        }
        if (cnt <= k) {
            return 0;
        }

        Arrays.sort(freq);
        int toRemove = cnt - k;
        int ans = 0;
        for (int i = 0; i < 26 && toRemove > 0; i++) {
            if (freq[i] != 0) {
                ans += freq[i];
                freq[i] = 0;
                toRemove--;
            }
        }
        return ans;
    }
}
