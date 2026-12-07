class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int size = bookings.length;
        int[] arr = new int[n];
        while (size-- > 0) {
            int l = bookings[size][0];
            int r = bookings[size][1];
            for (int i = l - 1; i <= r - 1; i++) {
                arr[i] = arr[i] + bookings[size][2];
            }
        }
        return arr;
    }
}