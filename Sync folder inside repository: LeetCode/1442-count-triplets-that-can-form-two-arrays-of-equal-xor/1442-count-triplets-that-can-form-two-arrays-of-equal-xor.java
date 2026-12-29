class Solution {
    public int countTriplets(int[] arr) {
        int n = arr.length;
        int cnt = 0;

        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int xora = 0;

                for (int k = i; k < j; k++) {
                    xora ^= arr[k];
                }

                int xorb = 0;

                for (int k = j; k < n; k++) {
                    xorb ^= arr[k];

                    if (xora == xorb) {
                        cnt++;
                    }
                }
            }
        }

        return cnt;
    }
}