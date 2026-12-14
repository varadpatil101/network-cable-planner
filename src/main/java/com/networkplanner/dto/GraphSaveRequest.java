package com.networkplanner.dto;
import lombok.Data;
import javax.validation.constraints.NotNull;
@Data public class GraphSaveRequest { @NotNull private Object graph; }
