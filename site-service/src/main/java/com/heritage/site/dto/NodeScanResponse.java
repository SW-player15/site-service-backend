package com.heritage.site.dto;

import com.heritage.site.model.Monument;
import com.heritage.site.model.MonumentNode;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class NodeScanResponse {
    private MonumentNode node;
    private Monument parentMonument;
}