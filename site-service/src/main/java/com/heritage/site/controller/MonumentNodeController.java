package com.heritage.site.controller;

import com.heritage.site.dto.NodeScanResponse;
import com.heritage.site.model.MonumentNode;
import com.heritage.site.service.MonumentNodeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nodes")
@CrossOrigin
public class MonumentNodeController {

    private final MonumentNodeService nodeService;

    public MonumentNodeController(MonumentNodeService nodeService) {
        this.nodeService = nodeService;
    }

    @PostMapping
    public MonumentNode addNode(@RequestBody MonumentNode node) {
        return nodeService.addNode(node);
    }

    @GetMapping("/{nodeId}/scan")
    public NodeScanResponse scanNode(@PathVariable Long nodeId) {
        return nodeService.scanNode(nodeId);
    }

    @GetMapping("/monument/{monumentId}")
    public List<MonumentNode> getNodesForMonument(@PathVariable Long monumentId) {
        return nodeService.getNodesForMonument(monumentId);
    }

    @PutMapping("/{id}")
    public MonumentNode updateNode(@PathVariable Long id,
                                   @RequestBody MonumentNode updated) {
        MonumentNode existing = nodeService.getNode(id);
        existing.setPhotoUrls(updated.getPhotoUrls());
        existing.setVideoUrl(updated.getVideoUrl());
        existing.setHistory(updated.getHistory());
        existing.setPrompt(updated.getPrompt());
        existing.setNavigationInfo(updated.getNavigationInfo());
        return nodeService.addNode(existing);
    }


}