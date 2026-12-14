package com.networkplanner.service;
import com.networkplanner.model.*;
import org.springframework.stereotype.Service;
import java.util.*;
@Service public class MstService {
 private Comparator<GraphEdge> edgeOrder=Comparator.comparingDouble(GraphEdge::getWeight).thenComparing(e->key(e.getSource(),e.getTarget()));
 private String key(String a,String b){return a.compareTo(b)<0?a+"|"+b:b+"|"+a;}
 public AlgorithmResult kruskal(Graph g){long start=System.nanoTime();List<String> ids=new ArrayList<>();for(GraphNode n:g.getNodes())ids.add(n.getId()); List<GraphEdge> edges=new ArrayList<>(g.getEdges());edges.sort(edgeOrder);UnionFind uf=new UnionFind(ids);List<GraphEdge> chosen=new ArrayList<>();int rejected=0,considered=0;for(GraphEdge e:edges){considered++;if(uf.union(e.getSource(),e.getTarget()))chosen.add(e);else rejected++;}return result("Kruskal",chosen,considered,rejected,g.getNodes().size(),start);}
 public AlgorithmResult prim(Graph g,String startId){long start=System.nanoTime();if(g.getNodes().isEmpty())return result("Prim",new ArrayList<>(),0,0,0,start);String root=startId==null?g.getNodes().get(0).getId():startId;Set<String> seen=new HashSet<>();seen.add(root);List<GraphEdge> chosen=new ArrayList<>();int considered=0;while(true){GraphEdge best=null;for(GraphEdge e:g.getEdges()){boolean a=seen.contains(e.getSource()),b=seen.contains(e.getTarget());if(a^b&&(best==null||edgeOrder.compare(e,best)<0))best=e;}if(best==null)break;considered++;chosen.add(best);seen.add(seen.contains(best.getSource())?best.getTarget():best.getSource());}return result("Prim",chosen,considered,0,g.getNodes().size(),start);}
 private AlgorithmResult result(String name,List<GraphEdge> chosen,int considered,int rejected,int vertices,long start){double total=chosen.stream().mapToDouble(GraphEdge::getWeight).sum();return AlgorithmResult.builder().algorithm(name).chosenEdges(chosen).totalWeight(total).considered(considered).rejected(rejected).spanning(vertices<=1||chosen.size()==vertices-1).runtimeNanos(System.nanoTime()-start).build();}
}
