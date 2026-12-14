package com.networkplanner.service;
import com.networkplanner.dto.*;
import com.networkplanner.entity.*;
import com.networkplanner.mapper.GraphMapper;
import com.networkplanner.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
@Service @RequiredArgsConstructor public class GraphService {
 private final AppUserRepository users; private final GraphSnapshotRepository snapshots; private final GraphMapper mapper;
 @Transactional public GraphResponse save(String username, GraphSaveRequest request) { AppUser user=users.findByUsername(username).orElseThrow(); GraphSnapshot s=snapshots.findByUser(user).orElse(GraphSnapshot.builder().user(user).build()); s.setGraphJson(mapper.toJson(request.getGraph())); s.setUpdatedAt(LocalDateTime.now()); snapshots.save(s); return new GraphResponse(request.getGraph(), s.getUpdatedAt().toString()); }
 @Transactional(readOnly=true) public GraphResponse load(String username) { return users.findByUsername(username).flatMap(snapshots::findByUser).map(s->new GraphResponse(mapper.treeFromJson(s.getGraphJson()),s.getUpdatedAt().toString())).orElse(new GraphResponse(null,null)); }
}
