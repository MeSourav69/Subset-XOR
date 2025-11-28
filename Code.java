// Subset XOR 

class Solution {
    public static ArrayList<Integer> subsetXOR(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        int tot;
        switch (n % 4) {
            case 0: tot = n; break;
            case 1: tot = 1; break;
            case 2: tot = n + 1; break;
            default: tot = 0; break;
        }
        if (tot == n) {
            for (int i = 1; i <= n; i++) ans.add(i);
            return ans;
        }
        int x = tot ^ n; // element to remove
        for (int i = 1; i <= n; i++) {
            if (i == x) continue;
            ans.add(i);
        }
        return ans;
    }
}
