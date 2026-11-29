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


### To make a class immutable, we have to follow 6 steps.

1. Declare the class as final, so other classes cannot extend it
2. Make all the fields private, so external classes cannot access it directly
3. Make all the mutable fields as final, so it can be accessed by other classes but not mutable by other classes.
4. Do not provided setter methods
5. Initialize all fields via constructor while performing a deep copy
6. always return a clone of the data rather than returning the original reference.

#### Singleton

Songleton is the design pattern which allows creating of only one instance of an object at any given time in one JVM.

* As soon as we make the constructor private.
* create a private static instance of that class itself.

#### Why streams can be used only once, what happens if we reuse the stream

Unlike other data objects, stream does not store data. It is a pipeline, whose data is to be provoded by an external source (such as list, map, other data objects), perform operations and is closed while calling a terminal operation such as forEach, collect, count, etc.

if we try to consume the stream again which has already been consumed, java will throw us an illegalstateexception stating that the stream has already been consumed, operated or closed. So we should initiate a new stream with the same data object to perform operations again.

#### Why stream when without stream is possible?

We can write the code without streams, but streams make the code more readable, simple, shorter and clean for the user. Before stream, we used loops to filter, sort and process data, which requires more lines of codes. But with streams we can do the same work much easier



We can use peek() method for debugging processes without altering the end result. It can be used to print or log the intermediate values while it is being processed in the stream.
