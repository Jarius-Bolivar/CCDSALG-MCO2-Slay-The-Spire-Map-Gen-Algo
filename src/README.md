# Slay the Spire Map Generator

## Project Description

This project implements a graph-based map generator inspired by Slay the Spire. The map consists of different node types, including Enemy, Mystery, Treasure, Rest, and Merchant.

The program uses Depth-First Search (DFS) and Breadth-First Search (BFS) to find routes based on four objectives:

1. Find the route with the most Treasure nodes.
2. Find the route with the most Mystery nodes.
3. Find the safest route with the least Enemy nodes.
4. Find the most dangerous route with the most Enemy nodes.

The program also records the execution time of each algorithm.

## Group Members

| Name | Section |
|---|------|
| [Cyrus Kyle A Jasmin]     |[S40B]|
| [Jarius Anthony Bolivar ] |[S40B]|
| [Lance Draven Dela Paz]   |[S40B}|

## Source Code Files

- `Main.java` - Runs the program and displays the generated map and traversal results.
- `Graph.java` - Generates the map, creates nodes, and establishes connections.
- `Node.java` - Represents individual nodes and their connections.
- `NodeType.java` - Defines the different types of nodes.
- `Traversal.java` - Contains the DFS and BFS algorithms and evaluates the routes.

## How to Run the Program

**Requirements:**
- Java Development Kit (JDK)
- Java IDE such as IntelliJ IDEA, or a terminal

**Using IntelliJ IDEA:**

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Make sure all Java files are in the same source folder.
4. Open `Main.java`.
5. Run the `main()` method.

**Using the Terminal:**

Compile the Java files:

```bash
javac *.java
```

Run the program:

```bash
java Main
```

## Expected Output

When the program runs, it displays:

- The generated map with its corresponding node symbols.
- DFS results for all four objectives.
- BFS results for all four objectives.
- The generated route, node count, and execution time when a complete route is found.

If no complete route is found, the program displays a corresponding message.

## Member Contributions

| Member                    | Contribution                    |
|---------------------------|---------------------------------|
| [Cyrus Kyle A Jasmin]     | [Documentation,Results, README] |
| [Jarius Anthony Bolivar ] | [Graph, Node]                   |
| [Lance Draven Dela Paz]   | [Traversal]                     |

## Course Information

**Course:** CCDSALG/GDDASGO  
**Term:** Term 1, AY 2026–2027

