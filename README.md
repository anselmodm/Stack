Stack

A stack is a data structure in which the last element to enter is the first to leave 
(example: the last plate you put on the sink stack is the first to be cleaned).

In this task, you create a class, Stack, that stores a set of objects. The stack will have two methods,
and using the sink example to help understand:

▪ void push(String element) - (Push) - As the plates are washed, they are
placed in the following order:
o First, a deep plate
o Then, a shallow plate
o Finally, a saucer
▪ String pop() - ("Unstack") - Now, the plates will be stored in the cupboard:
o First, you remove the saucer (last plate placed)
o Then, the shallow plate
o Finally, the deep plate

That is, the stack should follow LIFO (Last In, First Out), meaning the last element inserted is the
first to be removed.

The Stack should be created from a constructor that receives the maximum size it can store.

The Stack should store elements of type String.
