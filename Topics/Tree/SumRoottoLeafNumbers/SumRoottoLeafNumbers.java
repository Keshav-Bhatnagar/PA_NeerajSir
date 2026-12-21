class Solution {
    public int sumNumbers(TreeNode root) {
        return sum(root, 0);
    }

    public int sum(TreeNode root, int total) {
        if (root == null)
            return 0;

        total = total * 10 + root.val;

        if (root.left == null && root.right == null)
            return total;

        return sum(root.left, total)
                + sum(root.right, total);
    }
}