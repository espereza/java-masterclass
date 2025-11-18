# Concurrency and Multithreading

## Introduction
**Process**: is a unit of execution, that has its own memory space.\
*The terms process and application are often used interchangeably.*

Each application has its own memory space, also known as **the heap**.\
**The heap isn't shared** between two applications or two processes,
they each have their own.

**Thread**: is a single unit of execution, **within a process**.\
**Each process can have multiple threads**.\
In Java, every application has at least one thread, and that's 
**the main thread** for most programs.

> **In fact**, just about every Java process also has multiple systems 
> threads, that handle every day tasks, like memory management, 
> and input and output. We don't have to explicitly create, 
> and code these kinds of threads, the JVM does this work.

Our code will run on the main thread, but we can also have our code 
run in other threads, which we can explicitly create and start.

### Threads Share Process Memory
Creating a thread doesn't require as many resources as creating a 
process does.\
Every thread created by a process, shares that process's memory
space (the heap).

#### Threads also have Stack Memory
Each thread's got what is called a thread stack.\
This is memory, that only a single thread, will have access to.

* Every Java application runs as a single process, and each process
can then have multiple threads within it.
* Every process has a heap, and every thread has a thread stack.

### Concurrency
Refers to an application doing more than one thing
at a time.

Concurrency allows **different parts of a program to make progress
independently**, often leading to better resource utilization,
and improved performance.

One task doesn't have to complete, before another one can start,
and **multiple threads can make incremental progress**.

## Java's Threads
These are the fundamental building blocks, to support concurrency,
in a Java application.

### The java.util.Thread Class
This class implements the Runnable interface, which has a single
abstract method, the run method, it simply executes some code,
without parameterized input or output.

```java
Thread thread = Thread.currentThread();
```
Returns an instance of the currently running thread.

#### Creating a Thread Instance
- Extend the Thread.class, and create an instance of this new
subclass.
- Create new instance of Thread, and pass it any instance that
implements the Runnable interface. This includes passing a
lambda expression.
- Use a Executor, to create one or more threads for you.

> **Runnable is a Functional interface**\
> It is important to recognize that Runnable is a functional
> interface.\
> Its functional method, or its single access method, is the
> run method.\
> Anywhere you see a Runnable type, it is a target for a
> lambda expression.

#### The difference between executing run and start on a thread
There´s a big difference between calling `run()` and `start()`.\
If you execute the **run** method, it's executed
**synchronously**, by the running thread it's invoked from.\
If you want your code to be run **asynchronously, you must call
the start method**.

### Thread Priority
Is a value from 1 to 10.\
The Thread class has three pre-defined priorities, included
constants.

- `Thread.MIN_PRIORITY` = 1 (low)
- `Thread.NORM_PRIORITY` = 5 (default)
- `Thread.MAX_PRIORITY` = 10 (high)

Higher-priority threads have a better chance of being scheduled,
by a thread scheduler, over the lower-priority threads.

However, priority behavior can vary across different operating
systems and JVM implementations. You can think of this
priority as more of a suggestion, to the thread management process.

### Thread States
Thread states on `Thread.State`
- `NEW` a thread that has not yet started is in this state.
- `RUNNABLE` a thread executing in the JVM is in this state.
- `BLOCKED` a thread that is blocked waiting for a monitor lock\
is in this state.
- `WAITING` a thread that is waiting indefinitely for another\
thread to perform a particular action is in this state.
- `TIMED_WAITING` a thread that is waiting for another thread\
to perform an action for up to a specified waiting time\
is in this state.
- `TERMINATED` a thread that has exited is in this state.
