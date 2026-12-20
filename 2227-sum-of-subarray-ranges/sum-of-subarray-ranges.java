class Solution {
        public long subArrayRanges(int[] nums) {
                int n = nums.length;
                        long sumMax = 0;
                                long sumMin = 0;
                                        int[] stack = new int[n];
                                                int top = -1;

                                                        for (int i = 0; i <= n; i++) {
                                                                    int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
                                                                                while (top != -1 && nums[stack[top]] <= curr) {
                                                                                                int mid = stack[top--];
                                                                                                                int left = (top == -1) ? -1 : stack[top];
                                                                                                                                sumMax += (long) nums[mid] * (i - mid) * (mid - left);
                                                                                                                                            }
                                                                                                                                                        stack[++top] = i;
                                                                                                                                                                }

                                                                                                                                                                        top = -1;

                                                                                                                                                                                for (int i = 0; i <= n; i++) {
                                                                                                                                                                                            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
                                                                                                                                                                                                        while (top != -1 && nums[stack[top]] >= curr) {
                                                                                                                                                                                                                        int mid = stack[top--];
                                                                                                                                                                                                                                        int left = (top == -1) ? -1 : stack[top];
                                                                                                                                                                                                                                                        sumMin += (long) nums[mid] * (i - mid) * (mid - left);
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                stack[++top] = i;
                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                return sumMax - sumMin;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    }
