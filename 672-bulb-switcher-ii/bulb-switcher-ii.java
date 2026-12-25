class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;
        else if (presses == 1) return Math.min(n + 1, 4);
        else if (presses == 2) return Math.min((int) Math.pow(2, n), 7);
        else return Math.min((int) Math.pow(2, n), 8);
    }
}