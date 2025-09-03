# Static Hash
This project implements a Static Hash structure in Java, using a manually written hashCode function to efficiently organize and retrieve records. The goal is to simulate the behavior of traditional hash tables, but with explicit control over buckets, pages, and indexes.

Features:

Implementation of a custom hash function (not based on the JVM’s native hashCode).

Creation and management of buckets.

Organization of records into pages within each bucket.

Generation of indexes to facilitate searches.

Support for record insertion and retrieval.

Reading data from a .txt file.

Main Concepts:

Hash Function (Used to generate different hash for any given word)

Indexes (Used to locate records inside of pages)

Bucket (Stores indexes that point to pages where certain records are kept, includes colisions and overflows)

Pages (Simulates disk storage)
