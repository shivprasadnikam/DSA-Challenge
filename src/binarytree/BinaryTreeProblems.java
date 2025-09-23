package binarytree;

import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode next; // For connecting nodes at same level
    
    TreeNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
        this.next = null;
    }
}

public class BinaryTreeProblems {
    
    // 1. Inorder Traversal (Left -> Root -> Right)
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }
    
    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }
    
    // 2. Preorder Traversal (Root -> Left -> Right)
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorder(root, result);
        return result;
    }
    
    private void preorder(TreeNode node, List<Integer> result) {
        if (node == null) return;
        result.add(node.val);
        preorder(node.left, result);
        preorder(node.right, result);
    }
    
    // 3. Postorder Traversal (Left -> Right -> Root)
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorder(root, result);
        return result;
    }
    
    private void postorder(TreeNode node, List<Integer> result) {
        if (node == null) return;
        postorder(node.left, result);
        postorder(node.right, result);
        result.add(node.val);
    }
    
    // 4. Level Order Traversal (BFS)
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                currentLevel.add(node.val);
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            
            result.add(currentLevel);
        }
        
        return result;
    }
    
    // 5. All traversals in one
    public void allTraversals(TreeNode root) {
        List<Integer> pre = new ArrayList<>();
        List<Integer> in = new ArrayList<>();
        List<Integer> post = new ArrayList<>();
        
        Stack<Pair> stack = new Stack<>();
        stack.push(new Pair(root, 1));
        
        while (!stack.isEmpty()) {
            Pair it = stack.pop();
            
            if (it.num == 1) {
                pre.add(it.node.val);
                it.num++;
                stack.push(it);
                if (it.node.left != null) {
                    stack.push(new Pair(it.node.left, 1));
                }
            } else if (it.num == 2) {
                in.add(it.node.val);
                it.num++;
                stack.push(it);
                if (it.node.right != null) {
                    stack.push(new Pair(it.node.right, 1));
                }
            } else {
                post.add(it.node.val);
            }
        }
        
        System.out.println("Preorder: " + pre);
        System.out.println("Inorder: " + in);
        System.out.println("Postorder: " + post);
    }
    
    class Pair {
        TreeNode node;
        int num;
        Pair(TreeNode node, int num) {
            this.node = node;
            this.num = num;
        }
    }
    
    // 6. Maximum Depth of Binary Tree
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }
    
    // 7. Check if two trees are identical
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
    
    // 8. Check for balanced binary tree
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }
    
    private int height(TreeNode node) {
        if (node == null) return 0;
        
        int leftHeight = height(node.left);
        if (leftHeight == -1) return -1;
        
        int rightHeight = height(node.right);
        if (rightHeight == -1) return -1;
        
        if (Math.abs(leftHeight - rightHeight) > 1) return -1;
        
        return 1 + Math.max(leftHeight, rightHeight);
    }
    
    // 9. Diameter of Binary Tree
    private int diameter = 0;
    
    public int diameterOfBinaryTree(TreeNode root) {
        maxDepthForDiameter(root);
        return diameter;
    }
    
    private int maxDepthForDiameter(TreeNode node) {
        if (node == null) return 0;
        
        int left = maxDepthForDiameter(node.left);
        int right = maxDepthForDiameter(node.right);
        
        diameter = Math.max(diameter, left + right);
        
        return 1 + Math.max(left, right);
    }
    
    // 10. Maximum Path Sum
    private int maxSum = Integer.MIN_VALUE;
    
    public int maxPathSum(TreeNode root) {
        maxGain(root);
        return maxSum;
    }
    
    private int maxGain(TreeNode node) {
        if (node == null) return 0;
        
        int leftGain = Math.max(maxGain(node.left), 0);
        int rightGain = Math.max(maxGain(node.right), 0);
        
        int priceNewPath = node.val + leftGain + rightGain;
        
        maxSum = Math.max(maxSum, priceNewPath);
        
        return node.val + Math.max(leftGain, rightGain);
    }
    
    // 11. Check for Symmetrical Binary Trees
    public boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null || right == null) return left == right;
        if (left.val != right.val) return false;
        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
    
    // 12. Zig Zag / Spiral Traversal
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        boolean leftToRight = true;
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> currentLevel = new ArrayList<>();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                
                if (leftToRight) {
                    currentLevel.add(node.val);
                } else {
                    currentLevel.add(0, node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            
            result.add(currentLevel);
            leftToRight = !leftToRight;
        }
        
        return result;
    }
    
    // 13. Boundary Traversal
    public List<Integer> boundaryTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        if (!isLeaf(root)) result.add(root.val);
        
        addLeftBoundary(root.left, result);
        addLeaves(root, result);
        addRightBoundary(root.right, result);
        
        return result;
    }
    
    private boolean isLeaf(TreeNode node) {
        return node.left == null && node.right == null;
    }
    
    private void addLeftBoundary(TreeNode node, List<Integer> result) {
        TreeNode curr = node;
        while (curr != null) {
            if (!isLeaf(curr)) result.add(curr.val);
            if (curr.left != null) curr = curr.left;
            else curr = curr.right;
        }
    }
    
    private void addRightBoundary(TreeNode node, List<Integer> result) {
        List<Integer> temp = new ArrayList<>();
        TreeNode curr = node;
        while (curr != null) {
            if (!isLeaf(curr)) temp.add(curr.val);
            if (curr.right != null) curr = curr.right;
            else curr = curr.left;
        }
        
        for (int i = temp.size() - 1; i >= 0; i--) {
            result.add(temp.get(i));
        }
    }
    
    private void addLeaves(TreeNode node, List<Integer> result) {
        if (isLeaf(node)) {
            result.add(node.val);
            return;
        }
        
        if (node.left != null) addLeaves(node.left, result);
        if (node.right != null) addLeaves(node.right, result);
    }
    
    // 14. Vertical Order Traversal
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map = new TreeMap<>();
        verticalTraversalHelper(root, 0, 0, map);
        
        List<List<Integer>> result = new ArrayList<>();
        
        for (TreeMap<Integer, PriorityQueue<Integer>> ys : map.values()) {
            result.add(new ArrayList<>());
            for (PriorityQueue<Integer> nodes : ys.values()) {
                while (!nodes.isEmpty()) {
                    result.get(result.size() - 1).add(nodes.poll());
                }
            }
        }
        
        return result;
    }
    
    private void verticalTraversalHelper(TreeNode node, int x, int y, 
                                       TreeMap<Integer, TreeMap<Integer, PriorityQueue<Integer>>> map) {
        if (node == null) return;
        
        if (!map.containsKey(x)) {
            map.put(x, new TreeMap<>());
        }
        
        if (!map.get(x).containsKey(y)) {
            map.get(x).put(y, new PriorityQueue<>());
        }
        
        map.get(x).get(y).offer(node.val);
        
        verticalTraversalHelper(node.left, x - 1, y + 1, map);
        verticalTraversalHelper(node.right, x + 1, y + 1, map);
    }
    
    // 15. Top View of Binary Tree
    public List<Integer> topView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair2> queue = new LinkedList<>();
        queue.offer(new Pair2(root, 0));
        
        while (!queue.isEmpty()) {
            Pair2 temp = queue.poll();
            TreeNode node = temp.node;
            int hd = temp.hd;
            
            if (!map.containsKey(hd)) {
                map.put(hd, node.val);
            }
            
            if (node.left != null) {
                queue.offer(new Pair2(node.left, hd - 1));
            }
            
            if (node.right != null) {
                queue.offer(new Pair2(node.right, hd + 1));
            }
        }
        
        result.addAll(map.values());
        return result;
    }
    
    class Pair2 {
        TreeNode node;
        int hd; // horizontal distance
        
        Pair2(TreeNode node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }
    
    // 16. Bottom View of Binary Tree
    public List<Integer> bottomView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Map<Integer, Integer> map = new TreeMap<>();
        Queue<Pair2> queue = new LinkedList<>();
        queue.offer(new Pair2(root, 0));
        
        while (!queue.isEmpty()) {
            Pair2 temp = queue.poll();
            TreeNode node = temp.node;
            int hd = temp.hd;
            
            // Always update to get the bottom-most node
            map.put(hd, node.val);
            
            if (node.left != null) {
                queue.offer(new Pair2(node.left, hd - 1));
            }
            
            if (node.right != null) {
                queue.offer(new Pair2(node.right, hd + 1));
            }
        }
        
        result.addAll(map.values());
        return result;
    }
    
    // 17. Right/Left View of Binary Tree
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                
                if (i == levelSize - 1) { // Last node in the current level
                    result.add(node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        
        return result;
    }
    
    public List<Integer> leftSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                
                if (i == 0) { // First node in the current level
                    result.add(node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        
        return result;
    }
    
    // 18. Print root to node path in BT
    public List<Integer> getPath(TreeNode root, int target) {
        List<Integer> path = new ArrayList<>();
        if (root == null) return path;
        
        getPathHelper(root, target, path);
        return path;
    }
    
    private boolean getPathHelper(TreeNode node, int target, List<Integer> path) {
        if (node == null) return false;
        
        path.add(node.val);
        
        if (node.val == target) return true;
        
        if (getPathHelper(node.left, target, path) || getPathHelper(node.right, target, path)) {
            return true;
        }
        
        path.remove(path.size() - 1);
        return false;
    }
    
    // 19. LCA in BT
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        
        if (left != null && right != null) return root;
        
        return left != null ? left : right;
    }
    
    // 20. Maximum Width of BT
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        
        Queue<Pair3> queue = new LinkedList<>();
        queue.offer(new Pair3(root, 0));
        int maxWidth = 0;
        
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            int minIndex = queue.peek().index; // To make the index starting from 0 at each level
            int first = 0, last = 0;
            
            for (int i = 0; i < levelSize; i++) {
                Pair3 pair = queue.poll();
                TreeNode node = pair.node;
                int currentIndex = pair.index - minIndex;
                
                if (i == 0) first = currentIndex;
                if (i == levelSize - 1) last = currentIndex;
                
                if (node.left != null) {
                    queue.offer(new Pair3(node.left, 2 * currentIndex + 1));
                }
                
                if (node.right != null) {
                    queue.offer(new Pair3(node.right, 2 * currentIndex + 2));
                }
            }
            
            maxWidth = Math.max(maxWidth, last - first + 1);
        }
        
        return maxWidth;
    }
    
    class Pair3 {
        TreeNode node;
        int index;
        
        Pair3(TreeNode node, int index) {
            this.node = node;
            this.index = index;
        }
    }
    
    // 21. Print all nodes at a distance of K in BT
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        markParents(root, parentMap);
        
        Map<TreeNode, Boolean> visited = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(target);
        visited.put(target, true);
        int currentLevel = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            
            if (currentLevel == k) break;
            currentLevel++;
            
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                // Left child
                if (node.left != null && visited.get(node.left) == null) {
                    queue.offer(node.left);
                    visited.put(node.left, true);
                }
                
                // Right child
                if (node.right != null && visited.get(node.right) == null) {
                    queue.offer(node.right);
                    visited.put(node.right, true);
                }
                
                // Parent
                TreeNode parent = parentMap.get(node);
                if (parent != null && visited.get(parent) == null) {
                    queue.offer(parent);
                    visited.put(parent, true);
                }
            }
        }
        
        List<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            result.add(queue.poll().val);
        }
        
        return result;
    }
    
    private void markParents(TreeNode root, Map<TreeNode, TreeNode> parentMap) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            
            if (node.left != null) {
                parentMap.put(node.left, node);
                queue.offer(node.left);
            }
            
            if (node.right != null) {
                parentMap.put(node.right, node);
                queue.offer(node.right);
            }
        }
    }
    
    // 22. Minimum time to burn the BT from a given Node
    public int timeToBurnTree(TreeNode root, TreeNode target) {
        Map<TreeNode, TreeNode> parentMap = new HashMap<>();
        markParents(root, parentMap);
        
        Map<TreeNode, Boolean> visited = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(target);
        visited.put(target, true);
        int time = 0;
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            boolean flag = false;
            
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                // Left child
                if (node.left != null && visited.get(node.left) == null) {
                    flag = true;
                    queue.offer(node.left);
                    visited.put(node.left, true);
                }
                
                // Right child
                if (node.right != null && visited.get(node.right) == null) {
                    flag = true;
                    queue.offer(node.right);
                    visited.put(node.right, true);
                }
                
                // Parent
                TreeNode parent = parentMap.get(node);
                if (parent != null && visited.get(parent) == null) {
                    flag = true;
                    queue.offer(parent);
                    visited.put(parent, true);
                }
            }
            
            if (flag) time++;
        }
        
        return time;
    }
    
    // 23. Count total nodes in a complete BT
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        
        int leftHeight = leftHeight(root);
        int rightHeight = rightHeight(root);
        
        if (leftHeight == rightHeight) {
            // Perfect binary tree
            return (1 << leftHeight) - 1;
        } else {
            return 1 + countNodes(root.left) + countNodes(root.right);
        }
    }
    
    private int leftHeight(TreeNode node) {
        int height = 0;
        while (node != null) {
            height++;
            node = node.left;
        }
        return height;
    }
    
    private int rightHeight(TreeNode node) {
        int height = 0;
        while (node != null) {
            height++;
            node = node.right;
        }
        return height;
    }
    
    // Utility method to create a binary tree from array (for testing)
    public TreeNode createTree(Integer[] arr, int i) {
        if (i >= arr.length || arr[i] == null) return null;
        
        TreeNode root = new TreeNode(arr[i]);
        root.left = createTree(arr, 2 * i + 1);
        root.right = createTree(arr, 2 * i + 2);
        
        return root;
    }
    
    // 24. Flatten Binary Tree to Linked List (In-place)
    public void flatten(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode prev = curr.left;
                while (prev.right != null) prev = prev.right;
                
                prev.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }
    
    // 25. Construct Binary Tree from Inorder and Preorder Traversal
    public TreeNode buildTreeFromInPre(int[] preorder, int[] inorder) {
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return buildTreePreIn(0, 0, inorder.length - 1, preorder, inMap);
    }
    
    private TreeNode buildTreePreIn(int preStart, int inStart, int inEnd, int[] preorder, Map<Integer, Integer> inMap) {
        if (preStart > preorder.length - 1 || inStart > inEnd) return null;
        
        TreeNode root = new TreeNode(preorder[preStart]);
        int inIndex = inMap.get(root.val);
        int numsLeft = inIndex - inStart;
        
        root.left = buildTreePreIn(preStart + 1, inStart, inIndex - 1, preorder, inMap);
        root.right = buildTreePreIn(preStart + numsLeft + 1, inIndex + 1, inEnd, preorder, inMap);
        
        return root;
    }
    
    // 26. Construct Binary Tree from Inorder and Postorder Traversal
    public TreeNode buildTreeFromInPost(int[] inorder, int[] postorder) {
        Map<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return buildTreePostIn(postorder.length - 1, 0, inorder.length - 1, postorder, inMap);
    }
    
    private TreeNode buildTreePostIn(int postEnd, int inStart, int inEnd, int[] postorder, Map<Integer, Integer> inMap) {
        if (postEnd < 0 || inStart > inEnd) return null;
        
        TreeNode root = new TreeNode(postorder[postEnd]);
        int inIndex = inMap.get(root.val);
        int rightTreeSize = inEnd - inIndex;
        
        root.left = buildTreePostIn(postEnd - rightTreeSize - 1, inStart, inIndex - 1, postorder, inMap);
        root.right = buildTreePostIn(postEnd - 1, inIndex + 1, inEnd, postorder, inMap);
        
        return root;
    }
    
    // 27. Serialize and Deserialize Binary Tree
    public String serialize(TreeNode root) {
        if (root == null) return "#";
        return root.val + "," + serialize(root.left) + "," + serialize(root.right);
    }
    
    public TreeNode deserialize(String data) {
        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));
        return deserializeHelper(queue);
    }
    
    private TreeNode deserializeHelper(Queue<String> queue) {
        String s = queue.poll();
        if (s.equals("#")) return null;
        TreeNode root = new TreeNode(Integer.parseInt(s));
        root.left = deserializeHelper(queue);
        root.right = deserializeHelper(queue);
        return root;
    }
    
    // 28. Binary Tree Maximum Path Sum (with negative values)
    private int maxSum = Integer.MIN_VALUE;
    
    public int maxPathSumWithNegatives(TreeNode root) {
        maxGain(root);
        return maxSum;
    }
    
    private int maxGain(TreeNode node) {
        if (node == null) return 0;
        
        int leftGain = Math.max(maxGain(node.left), 0);
        int rightGain = Math.max(maxGain(node.right), 0);
        
        int priceNewPath = node.val + leftGain + rightGain;
        maxSum = Math.max(maxSum, priceNewPath);
        
        return node.val + Math.max(leftGain, rightGain);
    }
    
    // 29. Connect Nodes at Same Level (Perfect Binary Tree)
    public TreeNode connect(TreeNode root) {
        if (root == null) return null;
        
        TreeNode leftmost = root;
        while (leftmost.left != null) {
            TreeNode head = leftmost;
            
            while (head != null) {
                // Connection 1: Left child to right child
                head.left.next = head.right;
                
                // Connection 2: Right child to next node's left child
                if (head.next != null) {
                    head.right.next = head.next.left;
                }
                
                head = head.next;
            }
            
            leftmost = leftmost.left;
        }
        
        return root;
    }
    
    // 30. Check if a Binary Tree is BST or not
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    private boolean isValidBST(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        
        return isValidBST(node.left, min, node.val) && 
               isValidBST(node.right, node.val, max);
    }
    
    // 31. Kth Smallest Element in a BST (O(n) time)
    private int count = 0;
    private int result = 0;
    
    public int kthSmallest(TreeNode root, int k) {
        inorderKth(root, k);
        return result;
    }
    
    private void inorderKth(TreeNode node, int k) {
        if (node == null) return;
        
        inorderKth(node.left, k);
        
        count++;
        if (count == k) {
            result = node.val;
            return;
        }
        
        inorderKth(node.right, k);
    }
    
    // 32. Inorder Successor in BST
    public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
        TreeNode successor = null;
        
        while (root != null) {
            if (p.val >= root.val) {
                root = root.right;
            } else {
                successor = root;
                root = root.left;
            }
        }
        
        return successor;
    }
    
    // 33. Binary Search Tree Iterator
    class BSTIterator {
        private Stack<TreeNode> stack = new Stack<>();
        
        public BSTIterator(TreeNode root) {
            pushAll(root);
        }
        
        public int next() {
            TreeNode node = stack.pop();
            pushAll(node.right);
            return node.val;
        }
        
        public boolean hasNext() {
            return !stack.isEmpty();
        }
        
        private void pushAll(TreeNode node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }
    }
    
    // 34. Convert Sorted Array to Binary Search Tree
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) return null;
        return constructBST(nums, 0, nums.length - 1);
    }
    
    private TreeNode constructBST(int[] nums, int left, int right) {
        if (left > right) return null;
        
        int mid = left + (right - left) / 2;
        TreeNode node = new TreeNode(nums[mid]);
        
        node.left = constructBST(nums, left, mid - 1);
        node.right = constructBST(nums, mid + 1, right);
        
        return node;
    }
    
    // 35. Binary Tree Right Side View (BFS approach)
    public List<Integer> rightSideViewBFS(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        while (!queue.isEmpty()) {
            int size = queue.size();
            
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                
                if (i == size - 1) {
                    result.add(node.val);
                }
                
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }
        
        return result;
    }
    
    // 36. Binary Tree Maximum Path Sum (with negative values)
    public int maxPathSumWithNegatives(TreeNode root) {
        int[] maxSum = new int[1];
        maxSum[0] = Integer.MIN_VALUE;
        maxPathDown(root, maxSum);
        return maxSum[0];
    }
    
    private int maxPathDown(TreeNode node, int[] maxSum) {
        if (node == null) return 0;
        
        int left = Math.max(0, maxPathDown(node.left, maxSum));
        int right = Math.max(0, maxPathDown(node.right, maxSum));
        
        maxSum[0] = Math.max(maxSum[0], left + right + node.val);
        
        return Math.max(left, right) + node.val;
    }
    
    // 37. Binary Tree Maximum Path Sum (any node to any node)
    public int maxPathSumAnyToAny(TreeNode root) {
        int[] max = new int[]{Integer.MIN_VALUE};
        maxPathSumHelper(root, max);
        return max[0];
    }
    
    private int maxPathSumHelper(TreeNode node, int[] max) {
        if (node == null) return 0;
        
        int left = maxPathSumHelper(node.left, max);
        int right = maxPathSumHelper(node.right, max);
        
        // Current node is the root of the max path
        int currentMax = Math.max(node.val, Math.max(node.val + left, node.val + right));
        
        // Update global max
        max[0] = Math.max(max[0], Math.max(currentMax, node.val + left + right));
        
        return currentMax;
    }
    
    // 38. Check if a binary tree is subtree of another binary tree
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (root == null) return false;
        if (isSameTree(root, subRoot)) return true;
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
    
    // 39. Find all root-to-leaf paths with sum equal to target
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        pathSumHelper(root, targetSum, current, result);
        return result;
    }
    
    private void pathSumHelper(TreeNode node, int sum, List<Integer> current, List<List<Integer>> result) {
        if (node == null) return;
        
        current.add(node.val);
        
        if (node.left == null && node.right == null && node.val == sum) {
            result.add(new ArrayList<>(current));
        } else {
            pathSumHelper(node.left, sum - node.val, current, result);
            pathSumHelper(node.right, sum - node.val, current, result);
        }
        
        current.remove(current.size() - 1);
    }
    
    // 40. Populating Next Right Pointers in Each Node II (Any binary tree)
    public TreeNode connectII(TreeNode root) {
        if (root == null) return null;
        
        TreeNode dummy = new TreeNode(0);
        TreeNode curr = root;
        TreeNode prev = dummy;
        
        while (curr != null) {
            if (curr.left != null) {
                prev.next = curr.left;
                prev = prev.next;
            }
            
            if (curr.right != null) {
                prev.next = curr.right;
                prev = prev.next;
            }
            
            curr = curr.next;
            
            if (curr == null) {
                curr = dummy.next;
                dummy.next = null;
                prev = dummy;
            }
        }
        
        return root;
    }
    
    // 41. Find distance between two nodes in a binary tree
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lca = findLCA(root, p, q);
        return distance(lca, p) + distance(lca, q);
    }
    
    private int distance(TreeNode src, int target) {
        if (src == null) return -1;
        if (src.val == target) return 0;
        
        int left = distance(src.left, target);
        int right = distance(src.right, target);
        
        if (left == -1 && right == -1) return -1;
        
        return 1 + (left != -1 ? left : right);
    }
    
    private TreeNode findLCA(TreeNode root, int p, int q) {
        if (root == null || root.val == p || root.val == q) return root;
        
        TreeNode left = findLCA(root.left, p, q);
        TreeNode right = findLCA(root.right, p, q);
        
        if (left != null && right != null) return root;
        
        return left != null ? left : right;
    }
    
    // 42. Find largest BST in a binary tree
    class NodeValue {
        int maxNode, minNode, maxSize;
        
        NodeValue(int min, int max, int size) {
            this.maxNode = max;
            this.minNode = min;
            this.maxSize = size;
        }
    }
    
    public int largestBSTSubtree(TreeNode root) {
        return largestBSTHelper(root).maxSize;
    }
    
    private NodeValue largestBSTHelper(TreeNode root) {
        // An empty tree is a BST of size 0
        if (root == null) {
            return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        }
        
        // Get values from left and right subtree
        NodeValue left = largestBSTHelper(root.left);
        NodeValue right = largestBSTHelper(root.right);
        
        // Current node is greater than max in left AND smaller than min in right, it is a BST
        if (left.maxNode < root.val && root.val < right.minNode) {
            return new NodeValue(
                Math.min(root.val, left.minNode),
                Math.max(root.val, right.maxNode),
                left.maxSize + right.maxSize + 1);
        }
        
        // Otherwise, return [-inf, +inf] so that parent can't be valid BST
        return new NodeValue(
            Integer.MIN_VALUE,
            Integer.MAX_VALUE,
            Math.max(left.maxSize, right.maxSize));
    }
}
