<h1 align="center">🚌 Path Optimization using Java and Graphics</h1>

---

## 🌟 Project Highlights

- 📍 **Graph-Based Route Planning** – Represents cities as nodes and routes as weighted edges.  
- ⚡ **Shortest Path Algorithms** – Implements **Dijkstra's Algorithm** to compute optimized routes.  
- 🛣️ **Multiple Path Options** – Users can choose:
  - Minimum **distance/time**  
  - Minimum **cost**  
- 🎨 **Graphical Visualization** – Interactive graphics simulate a bus moving along the selected path.  
- 🖥️ **User-Friendly Interface** – Provides an intuitive way to select source, destination, and optimization criteria.  
- 📊 **Educational Value** – Demonstrates graph algorithms and data structures in real-world transportation scenarios.  

---

## 🖼️ Project Screenshots

### Main Interface
<p align="center">
  <img src="images/Main.png" alt="Demo App" width="700"/>
</p>

### Route Visualization
<p align="center">
  <img src="images/Graph.png" alt="Demo App" width="700"/>
</p>

### User Choice
<p align="center">
  <img src="images/User.jpeg" alt="Demo App" width="700"/>
</p>

---

## 🎯 Objectives

- Minimize **travel time** and **travel cost** through optimized bus routes.  
- Provide an **interactive graphical interface** to visualize pathfinding.  
- Apply **graph data structures** and **algorithms** (Dijkstra's, Traversal).  
- Serve as an **educational tool** to demonstrate real-world applications of graph theory.  

---

## 🛠️ Tech Stack

| Category           | Tools/Technologies |
|--------------------|---------------------|
| **Programming**   | ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white) |
| **Algorithms**    | Graph Representation (Adjacency Matrix), Dijkstra's Algorithm |
| **Graphics**      | Java Swing (javax.swing, java.awt) |
| **IDE/Compiler**  | VS Code, IntelliJ IDEA, Eclipse, JDK 8+ |
| **OS Support**    | Windows / Linux / macOS |

---

## ⚙️ Methodology

1. **Graph Representation** – Cities as nodes, routes as edges with distance/cost weights.  
2. **Algorithm Design** –  
   - **Dijkstra's Algorithm** → shortest path for non-negative weights (time/distance).  
   - **Bellman-Ford Algorithm** → supports negative-weight edges.  
3. **Implementation** – User inputs source, destination, and preference; system computes optimized route.  
4. **Graphics Visualization** – Displays city map, nodes, and highlights the shortest path in blue.  
5. **Testing** – Validates correctness with different routes and edge cases.  

---

## 📈 SWOT Analysis

**Strengths**  
- Multiple optimization modes (distance, time).  
- Real-time graphical path visualization.  
- Strong use of graph data structures and algorithms.  

**Weaknesses**  
- Scalability issues with very large datasets.  
- Fixed city graph (not dynamically loaded).  

**Opportunities**  
- Extend into **real-world GPS navigation systems**.  
- Enhance with advanced algorithms (Floyd-Warshall, A*).  

**Threats**  
- Competition with AI/ML-powered routing systems.  
- Privacy/security concerns if integrated with real-time user data.  

---

## 💻 System Requirements

### Software
- **OS**: Windows 7 or higher / Linux / macOS  
- **JDK**: Java 8 or higher  
- **IDE**: VS Code / IntelliJ IDEA / Eclipse  

### Hardware
- RAM: **4GB+**  
- Storage: **500MB+**  
- Resolution: **1280×720** (minimum for graphics window)  

---

## ▶️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/deepanshuaggarr907/route-optimization-java.git
   cd route-optimization-java
   ```

2. Compile the project:
   ```bash
   javac RouteOptimization.java
   ```

3. Run the executable:
   ```bash
   java RouteOptimization
   ```

---

## 👨‍💻 Author

**Deepanshu Kumar Jindal**
