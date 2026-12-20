class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMax(nums) - sumOfMin(nums);
    }

    private long sumOfMax(int[] a) {
        int n = a.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        // previous strictly greater
        for (int i = 0; i < n; i++) {
            while (top >= 0 && a[stack[top]] <= a[i]) top--;
            left[i] = top >= 0 ? stack[top] : -1;
            stack[++top] = i;
        }

        // next greater or equal
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && a[stack[top]] < a[i]) top--;
            right[i] = top >= 0 ? stack[top] : n;
            stack[++top] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) a[i] * (i - left[i]) * (right[i] - i);
        }
        return sum;
    }

    private long sumOfMin(int[] a) {
        int n = a.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] stack = new int[n];
        int top = -1;

        // previous strictly smaller
        for (int i = 0; i < n; i++) {
            while (top >= 0 && a[stack[top]] >= a[i]) top--;
            left[i] = top >= 0 ? stack[top] : -1;
            stack[++top] = i;
        }

        // next smaller or equal
        top = -1;
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && a[stack[top]] > a[i]) top--;
            right[i] = top >= 0 ? stack[top] : n;
            stack[++top] = i;
        }

        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (long) a[i] * (i - left[i]) * (right[i] - i);
        }
        return sum;
    }
}