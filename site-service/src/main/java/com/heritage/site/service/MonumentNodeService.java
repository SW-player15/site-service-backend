package com.heritage.site.service;

import com.heritage.site.dto.NodeScanResponse;
import com.heritage.site.model.Monument;
import com.heritage.site.model.MonumentNode;
import com.heritage.site.repository.MonumentNodeRepository;
import com.heritage.site.repository.MonumentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MonumentNodeService {

    private final MonumentNodeRepository nodeRepository;
    private final MonumentRepository monumentRepository;

    public MonumentNodeService(MonumentNodeRepository nodeRepository,
                               MonumentRepository monumentRepository) {
        this.nodeRepository = nodeRepository;
        this.monumentRepository = monumentRepository;
    }

    public MonumentNode addNode(MonumentNode node) {
        return nodeRepository.save(node);
    }

    public NodeScanResponse scanNode(Long nodeId) {
        MonumentNode node = nodeRepository.findById(nodeId)
                .orElseThrow(() -> new RuntimeException("Node not found"));

        Monument parent = monumentRepository.findById(node.getMonumentId())
                .orElseThrow(() -> new RuntimeException("Parent monument not found"));

        return new NodeScanResponse(node, parent);
    }

    public MonumentNode getNode(Long id) {
        return nodeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Node not found"));
    }

    public List<MonumentNode> getNodesForMonument(Long monumentId) {
        return nodeRepository.findByMonumentId(monumentId);
    }
}