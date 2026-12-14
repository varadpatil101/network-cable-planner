package com.networkplanner.model;
import lombok.*;
import java.util.*;
@Data @NoArgsConstructor @AllArgsConstructor public class Graph { private List<GraphNode> nodes = new ArrayList<>(); private List<GraphEdge> edges = new ArrayList<>(); }
