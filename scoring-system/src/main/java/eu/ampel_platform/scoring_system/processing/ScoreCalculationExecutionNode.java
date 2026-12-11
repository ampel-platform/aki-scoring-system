package eu.ampel_platform.scoring_system.processing;

import java.util.UUID;

public abstract class ScoreCalculationExecutionNode {
    private final UUID id;
    private final String name;

    public ScoreCalculationExecutionNode(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }
}
