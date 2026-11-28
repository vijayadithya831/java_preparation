# Java Interview Questions

#### 1. Internal working of a hashmap:

First, the hashcode is calculated for the key entered. And then, the bucket index is calculated. After that, collision check happens. If the index is empty, the key value pair is stored there. If not, then the node as added as a linked list in the same bucket index.

In java 7, the hashmap handles collision as linked list.

In java 8, the hashmap converts the linked list into a red-black tree (self balancing binary search tree which ensures the time complexity to be O(log n) for search, insertion and deletion)
