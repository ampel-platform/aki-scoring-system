package eu.ampel_platform.scoring_system.processing;

public abstract class ScoreCalculationPlan {
    abstract ScoreCalculationExecution createScoreCalculationExecution();
}
