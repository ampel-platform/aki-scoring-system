package eu.ampel_platform.scoring_system.ingestion.handler;

import eu.ampel_platform.messaging_sdk.AmpelEventHandler;
import eu.ampel_platform.messaging_sdk.generated.events.influx.AmpelProcedureCreatedEvent;
import eu.ampel_platform.scoring_system.persistence.ProcedurePersistenceMapper;
import eu.ampel_platform.scoring_system.persistence.repository.ProcedureRepository;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Component;

import static java.util.Objects.requireNonNull;

@Slf4j
@Component
public final class ProcedureCreatedEventHandler implements AmpelEventHandler<AmpelProcedureCreatedEvent> {

    private final ProcedureRepository procedureRepository;
    private final ProcedureEventFilter procedureEventFilter;

    public ProcedureCreatedEventHandler(@NotNull ProcedureRepository procedureRepository,
                                        @NotNull ProcedureEventFilter procedureEventFilter) {
        this.procedureRepository = requireNonNull(procedureRepository, "procedure repository must not be null");
        this.procedureEventFilter = requireNonNull(procedureEventFilter, "procedure event filter must not be null");
    }

    @Override
    public Class<AmpelProcedureCreatedEvent> getHandledEventType() {
        return AmpelProcedureCreatedEvent.class;
    }

    @Override
    public void handleEvent(AmpelProcedureCreatedEvent event) {
        log.debug("handling creation event for procedure with ID '{}'",
                event.getProcedureId());

        if (!procedureEventFilter.isUsableProcedure(event)) {
            log.info("dropping unusable creation event for procedure with ID '{}'",
                    event.getProcedureId());
            return;
        }

        var procedureDto = ProcedurePersistenceMapper.toProcedureDto(event);
        procedureRepository.save(procedureDto);
    }
}
