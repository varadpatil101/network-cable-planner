package com.networkplanner.entity;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "graph_snapshots") @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class GraphSnapshot {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(optional = false) @JoinColumn(name = "user_id", unique = true) private AppUser user;
    @Lob @Column(nullable = false) private String graphJson;
    @Column(nullable = false) private LocalDateTime updatedAt;
}
