package com.networkplanner.mapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networkplanner.model.Graph;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
@Component @RequiredArgsConstructor public class GraphMapper {
 private final ObjectMapper objectMapper;
 public String toJson(Object graph) { try { return objectMapper.writeValueAsString(graph); } catch(JsonProcessingException e){ throw new IllegalArgumentException("Graph cannot be serialized", e); } }
 public Graph fromJson(String json) { try { return objectMapper.readValue(json, Graph.class); } catch(JsonProcessingException e){ throw new IllegalArgumentException("Saved graph is invalid", e); } }
 public Object treeFromJson(String json) { try { return objectMapper.readValue(json, Object.class); } catch(JsonProcessingException e){ throw new IllegalArgumentException("Saved graph is invalid", e); } }
}
