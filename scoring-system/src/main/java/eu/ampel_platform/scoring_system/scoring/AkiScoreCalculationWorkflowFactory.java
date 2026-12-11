package eu.ampel_platform.scoring_system.scoring;

import eu.ampel_platform.scoring_system.scoring.workflow_nodes.*;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflow;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNoOpNode;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNode;
import eu.ampel_platform.scoring_system.scoring_lib.ScoreCalculationWorkflowNodeTransition;

import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public final class AkiScoreCalculationWorkflowFactory {

    private AkiScoreCalculationWorkflowFactory() {
    }

    public static ScoreCalculationWorkflow<AkiScoreCalculationWorkflowContext> createReusableWorkflow() {
        var patientIsOfFullAgeNode = namedNoOpNode(
                "check-patient-is-of-full-age");
        var previousCreatinineMeasurementInLast7dNode = namedNoOpNode(
                "check-previous-creatinine-measurement-exists-last-7-days");
        var minimumCreatinineMeasurementInLast2dNode = namedNoOpNode(
                "check-minimum-creatinine-measurement-exists-in-last-2-days");
        var creatinineIncreaseInLast2dExceedsThresholdNode = namedNoOpNode(
                "check-creatinine-increase-in-last-2-days-exceeds-threshold");
        var creatinineIncreaseInLast7dExceedsThresholdNode = namedNoOpNode(
                "check-creatinine-increase-in-last-7-days-exceeds-threshold");
        var dialysisConductedInLast7dNode = namedNoOpNode(
                "check-dialysis-conducted-in-last-7-days");
        var creatinineThreefoldIncreaseInLast7dOrExceedsThresholdNode = namedNoOpNode(
                "check-creatinine-increased-threefold-in-last-7-days-or-exceeds-threshold");
        var creatinineTwofoldIncreaseInLast7dNode = namedNoOpNode(
                "check-creatinine-increased-twofold-in-last-7-days");
        var vancomycinRequestInLast7dAkin3Node = namedNoOpNode(
                "check-if-vancomycin-was-requested-in-last-7-days-akin3");
        var vancomycinRequestInLast7dAkin2Node = namedNoOpNode(
                "check-if-vancomycin-was-requested-in-last-7-days-akin2");
        var vancomycinRequestInLast7dAkin1Node = namedNoOpNode(
                "check-if-vancomycin-was-requested-in-last-7-days-akin1");
        var calculateMinimumPreviousCreatinineMeasurements = new CalculateMinimumPreviousCreatinineMeasurements();
        var emitGreenScoreNode = new EmitGreenScoreNode();
        var emitGreenScoreAkinDialyNode = new EmitGreenScoreAkinDialyNode();
        var emitYellowScoreAkin3Node = new EmitYellowScoreAkin3Node();
        var emitYellowScoreAkin2Node = new EmitYellowScoreAkin2Node();
        var emitYellowScoreAkin1Node = new EmitYellowScoreAkin1Node();
        var emitRedScoreAkin3Node = new EmitRedScoreAkin3Node();
        var emitRedScoreAkin2Node = new EmitRedScoreAkin2Node();
        var emitRedScoreAkin1Node = new EmitRedScoreAkin1Node();

        var nodes = Set.of(
                patientIsOfFullAgeNode,
                previousCreatinineMeasurementInLast7dNode,
                minimumCreatinineMeasurementInLast2dNode,
                creatinineIncreaseInLast2dExceedsThresholdNode,
                creatinineIncreaseInLast7dExceedsThresholdNode,
                dialysisConductedInLast7dNode,
                creatinineThreefoldIncreaseInLast7dOrExceedsThresholdNode,
                creatinineTwofoldIncreaseInLast7dNode,
                vancomycinRequestInLast7dAkin3Node,
                vancomycinRequestInLast7dAkin2Node,
                vancomycinRequestInLast7dAkin1Node,
                calculateMinimumPreviousCreatinineMeasurements,
                emitGreenScoreNode,
                emitGreenScoreAkinDialyNode,
                emitYellowScoreAkin3Node,
                emitYellowScoreAkin2Node,
                emitYellowScoreAkin1Node,
                emitRedScoreAkin3Node,
                emitRedScoreAkin2Node,
                emitRedScoreAkin1Node
        );

        var transitions = List.of(
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        patientIsOfFullAgeNode,
                        emitGreenScoreNode,
                        () -> TransitionPredicateFactory.isPatientMinor()
                                .negate()),
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        patientIsOfFullAgeNode,
                        previousCreatinineMeasurementInLast7dNode,
                        TransitionPredicateFactory::isPatientMinor),
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        previousCreatinineMeasurementInLast7dNode,
                        emitGreenScoreNode,
                        () -> TransitionPredicateFactory.hasPreviousCreatinineMeasurementInLast7Days()
                                .negate()),
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        previousCreatinineMeasurementInLast7dNode,
                        calculateMinimumPreviousCreatinineMeasurements,
                        TransitionPredicateFactory::hasPreviousCreatinineMeasurementInLast7Days),
                ScoreCalculationWorkflowNodeTransition.unconditionally(
                        calculateMinimumPreviousCreatinineMeasurements,
                        minimumCreatinineMeasurementInLast2dNode),
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        minimumCreatinineMeasurementInLast2dNode,
                        ),
                ScoreCalculationWorkflowNodeTransition.conditionally(
                        minimumCreatinineMeasurementInLast2dNode,
                        )
        );

        return new ScoreCalculationWorkflow<>(nodes, transitions, patientIsOfFullAgeNode);
    }

    private static ScoreCalculationWorkflowNode<AkiScoreCalculationWorkflowContext> namedNoOpNode(String name) {
        return new ScoreCalculationWorkflowNoOpNode<>(name);
    }

    // TODO: think about moving this to the context itself...
    private static class TransitionPredicateFactory {
        private TransitionPredicateFactory() {
        }

        static Predicate<AkiScoreCalculationWorkflowContext> isPatientMinor() {
            return ctx -> {
                var referenceTime = ctx.getWorkflowInboundData().getScoreCalculationTrigger().measuringTime();
                var patientDateOfBirth = ctx.getWorkflowInboundData().getPatientInformation().dateOfBirth();

                return Math.abs(ChronoUnit.YEARS.between(referenceTime.atOffset(ZoneOffset.UTC),
                        patientDateOfBirth.atStartOfDay().atOffset(ZoneOffset.UTC)))
                        >= 18;
            };
        }

        static Predicate<AkiScoreCalculationWorkflowContext> hasPreviousCreatinineMeasurementInLast7Days() {
            return ctx -> {
                var triggerCreatinineMeasurement = ctx.getWorkflowInboundData()
                        .getScoreCalculationTrigger();
                var otherCreatinineMeasurements = ctx.getWorkflowInboundData()
                        .getCreatinineMeasurementsWithoutTriggerMeasurement();


                return otherCreatinineMeasurements.stream()
                        .anyMatch(cm -> cm.measuringTime()
                                .isAfter(triggerCreatinineMeasurement.measuringTime()
                                        .minus(168, ChronoUnit.HOURS))
                                && cm.measuringTime()
                                .isBefore(triggerCreatinineMeasurement.measuringTime()));
            };
        }

        static Predicate<AkiScoreCalculationWorkflowContext> hasMinimumCreatinineMeasurementInLast2Days() {
            return ctx -> ctx.getMinimumCreatinineMeasuredInLast2Days() == null;
        }
    }
}
