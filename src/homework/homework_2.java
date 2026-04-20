package homework;

import java.util.Arrays;

public class homework_2 {

    /**
     * 合并两个有序数组到 nums1 中
     * @param nums1 第一个数组，长度足够容纳合并后的结果
     * @param m nums1 中有效元素的个数
     * @param nums2 第二个数组
     * @param n nums2 中元素的个数
     */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // 初始化三个指针：p1 指向 nums1 有效元素末尾，p2 指向 nums2 末尾，p 指向 nums1 实际末尾
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;

        // 从后向前比较两个数组的元素，将较大者放到 nums1 的末尾
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        // 如果 nums2 还有剩余元素，将其复制到 nums1 中
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }

    public static void main(String[] args) {
        // 示例 1: 两个数组都有元素
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;

        System.out.println("示例 1:");
        System.out.println("合并前 nums1: " + Arrays.toString(nums1));
        System.out.println("合并前 nums2: " + Arrays.toString(nums2));

        merge(nums1, m, nums2, n);

        System.out.println("合并后 nums1: " + Arrays.toString(nums1));
        System.out.println();

        // 示例 2: nums2 为空数组
        int[] nums1_2 = {1};
        int m2 = 1;
        int[] nums2_2 = {};
        int n2 = 0;

        System.out.println("示例 2:");
        System.out.println("合并前 nums1: " + Arrays.toString(nums1_2));
        System.out.println("合并前 nums2: " + Arrays.toString(nums2_2));

        merge(nums1_2, m2, nums2_2, n2);

        System.out.println("合并后 nums1: " + Arrays.toString(nums1_2));
        System.out.println();

        // 示例 3: nums1 为空数组，nums2 有元素
        int[] nums1_3 = {0};
        int m3 = 0;
        int[] nums2_3 = {1};
        int n3 = 1;

        System.out.println("示例 3:");
        System.out.println("合并前 nums1: " + Arrays.toString(nums1_3));
        System.out.println("合并前 nums2: " + Arrays.toString(nums2_3));

        merge(nums1_3, m3, nums2_3, n3);

        System.out.println("合并后 nums1: " + Arrays.toString(nums1_3));
    }
}
