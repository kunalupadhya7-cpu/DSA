class Solution {
    public int secondHighest(String s) {

        int n = s.length();
        int ans = -1;
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < n; i++) {

            int alphabet = s.charAt(i) - 'a';

            if (0 <= alphabet && alphabet <= 25)
                continue;

            int digit = s.charAt(i) - '0';

            set.add(digit);

        }

        if (set.size() == 0 || set.size()==1)
            return -1;

        set.pollLast();

        return set.pollLast();

    }
}