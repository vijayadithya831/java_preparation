# Java Interview Questions

#### 1. HashMap and Internal working of a hashmap:

* HashMap is a class in java, which implements the Map interface.
* It stores data in key value pairs.
* it allows one null key and multiple null values, keys must be unique, values can be duplicated.
* Hashmap is not thread-safe
* Time complexity for put() and get() methods is O(1).
* Does not maintain insertion order. (because, it stores the data based on the calculated hash value rather than when it was inserted, it helps maintaining the O(1) average lookup speed)

First, the hashcode is calculated for the key entered. And then, the bucket index is calculated. After that, collision check happens. If the index is empty, the key value pair is stored there. If not, then the node as added as a linked list in the same bucket index.

In java 7, the hashmap handles collision as linked list.

In java 8, the hashmap converts the linked list into a red-black tree (self balancing binary search tree which ensures the time complexity to be O(log n) for search, insertion and deletion)

### 6 characteristics to keep in mind while working with hashmap, hashtable, concurrrent hashmap, synchronized hashmap:

1. Synchronization
2. Locking
3. No of threads allowed to access
4. null keys and values
5. type of iterator
6. which environment to use safely
