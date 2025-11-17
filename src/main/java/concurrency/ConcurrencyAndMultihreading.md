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