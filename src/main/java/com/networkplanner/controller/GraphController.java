package com.networkplanner.controller;
import com.networkplanner.dto.*;
import com.networkplanner.model.*;
import com.networkplanner.service.*;
import lombok.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.*;
@RestController @RequestMapping("/api") @RequiredArgsConstructor public class GraphController {
 private final GraphService graphs; private final MstService mst;
 @GetMapping("/graph") GraphResponse load(Authentication a){return graphs.load(a.getName());}
 @PutMapping("/graph") GraphResponse save(Authentication a,@Valid @RequestBody GraphSaveRequest r){return graphs.save(a.getName(),r);}
 @PostMapping("/algorithms/kruskal") AlgorithmResult kruskal(@RequestBody Graph g){return mst.kruskal(g);}
 @PostMapping("/algorithms/prim") AlgorithmResult prim(@RequestBody PrimRequest r){return mst.prim(r.graph,r.startNode);}
 @Data static class PrimRequest {private Graph graph;private String startNode;}
}
