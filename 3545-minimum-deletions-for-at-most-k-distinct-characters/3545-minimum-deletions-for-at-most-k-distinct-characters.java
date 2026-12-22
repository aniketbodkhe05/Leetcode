class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> s1 = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            s1.put(ch, s1.getOrDefault(ch, 0) + 1);
        }

        if (s1.size() <= k) {
            return 0;
        }

        ArrayList<Integer> freq = new ArrayList<>(s1.values());

        Collections.sort(freq);

        int ans = 0;

        for (int i = 0; i < freq.size() - k; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}