class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];

        // Step 1: Record boundary changes in O(1) per booking
        for (int[] booking : bookings) {
            int l = booking[0];
            int r = booking[1];
            int seats = booking[2];
            arr[l - 1] += seats;
            if (r < n) {
                arr[r] -= seats;
            }
        }
        // Step 2: Build prefix sum to get total seats per flight
        for (int i = 1; i < n; i++) {
            arr[i] += arr[i - 1];
        }

        return arr;
    }
}