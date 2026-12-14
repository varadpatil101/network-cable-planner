package com.networkplanner.model;
import lombok.*;
import java.util.*;
@Data @NoArgsConstructor @AllArgsConstructor @Builder public class AlgorithmResult { private String algorithm; private List<GraphEdge> chosenEdges; private double totalWeight; private int considered; private int rejected; private boolean spanning; private long runtimeNanos; }
