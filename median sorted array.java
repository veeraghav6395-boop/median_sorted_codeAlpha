class Solution {
    public double findMedianSortedArrays(int[] a, int[] b) {

        // hamesha chhote array pe binary search
        if (a.length > b.length) return findMedianSortedArrays(b, a);

        int n1 = a.length, n2 = b.length;
        int start = 0, end = n1;

        while (start <= end) {

            int midA = (start + end) / 2;
            int midB = (n1 + n2 + 1) / 2 - midA;

            int leftA  = (midA == 0) ? Integer.MIN_VALUE : a[midA - 1];
            int rightA = (midA == n1) ? Integer.MAX_VALUE : a[midA];

            int leftB  = (midB == 0) ? Integer.MIN_VALUE : b[midB - 1];
            int rightB = (midB == n2) ? Integer.MAX_VALUE : b[midB];

            // correct partition
            if (leftA <= rightB && leftB <= rightA) {

                if ((n1 + n2) % 2 == 0) {
                    int leftMax  = Math.max(leftA, leftB);
                    int rightMin = Math.min(rightA, rightB);
                    return (leftMax + rightMin) / 2.0;
                } else {
                    return Math.max(leftA, leftB);
                }
            }

            // move binary search
            if (leftA > rightB) {
                end = midA - 1;
            } else {
                start = midA + 1;
            }
        }
        return 0.0;
    }
}
