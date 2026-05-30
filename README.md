#  IPL Match Scheduling and Stadium Connectivity System

##  Project Overview

This project demonstrates the implementation of **Breadth First Search (BFS)** and **Depth First Search (DFS)** algorithms using an IPL Match Scheduling scenario.

The system schedules IPL matches at their respective home stadiums and analyzes stadium connectivity using graph traversal techniques.

##  Problem Statement

The IPL management team needs to:

- Schedule matches at home venues.
- Analyze connectivity between stadiums.
- Explore reachable stadiums efficiently.
- Use graph traversal algorithms to study stadium networks.

This project uses:

- BFS (Breadth First Search)
- DFS (Depth First Search)

to solve the problem.

##  Case Study

### Teams and Home Stadiums

| Team                             | Home Stadium |

| MI (Mumbai Indians)              | Wankhede Stadium |

| RCB (Royal Challengers Bangalore)| Chinnaswamy Stadium |

| CSK (Chennai Super Kings)        | Chepauk Stadium |

### Match Schedule

| Match ID|   Match   |    Venue      |

| M1      | MI vs RCB |   Wankhede    |

| M2      | CSK vs MI | Chepauk       |

| M3      | RCB vs CSK| Chinnaswamy   |


##  Algorithms Used

### BFS (Breadth First Search)

- Uses Queue data structure.
- Traverses the graph level by level.
- Finds all reachable stadiums from a source stadium.

### DFS (Depth First Search)

- Uses Recursion.
- Explores one path completely before backtracking.
- Useful for complete network exploration.

##  Technologies Used

- Java
- Graph Data Structure
- BFS Algorithm
- DFS Algorithm
  
=================================
 IPL Match Scheduling System
=================================

Scheduled Matches:
M1 : MI vs RCB  -> Wankhede

M2 : CSK vs MI  -> Chepauk

M3 : RCB vs CSK -> Chinnaswamy

=================================
 Stadium Connectivity Analysis
=================================

BFS Traversal:
Wankhede -> Chinnaswamy -> Chepauk -> END

DFS Traversal:
Wankhede -> Chinnaswamy -> Chepauk -> END


