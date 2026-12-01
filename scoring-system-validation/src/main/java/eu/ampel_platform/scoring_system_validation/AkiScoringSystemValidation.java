package eu.ampel_platform.scoring_system_validation;

import eu.ampel_platform.messaging_sdk.AmpelEventTypeRegistry;
import eu.ampel_platform.messaging_sdk.AmpelMessageSerde;
import eu.ampel_platform.scoring_system_validation.csv.transform.CsvToBeanFactory;
import eu.ampel_platform.scoring_system_validation.validation.ValidationDataFactory;
import eu.ampel_platform.scoring_system_validation.validation.ValidationDataKafkaPublisher;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AkiScoringSystemValidation {

    private static final String KAFKA_TOPIC = "ampel";

    static void main() {
        var config = Config.fromEnv();
        config.logConfig();

        var eventParsers = AmpelEventTypeRegistry.discoverParsersByEventUrl();
        var eventTypeRegistry = AmpelEventTypeRegistry.withParsersForEventTypeUrls(eventParsers);
        var ampelMessageSerde = new AmpelMessageSerde("aki-validation", eventTypeRegistry);

        var csvToBeanFactory = new CsvToBeanFactory();
        var validationDataFactory = new ValidationDataFactory(csvToBeanFactory, ampelMessageSerde);
        var validationData = validationDataFactory.newValidationDataFrom(config);

        var validationDataKafkaPublisher = ValidationDataKafkaPublisher.newInstance(
                config.getKafkaBootstrapServers(), KAFKA_TOPIC);
        log.info("publishing validation data to Kafka");
        validationDataKafkaPublisher.publishValidationData(validationData);

//        var patientEventTranslator = new PatientEventTransformer(ampelMessageSerde);
//        var medicalCaseEventTranslator = new MedicalCaseEventTransformer(ampelMessageSerde);
//        var laboratoryMeasurementEventTranslator = new LaboratoryMeasurementEventTransformer(ampelMessageSerde);
//        var procedureEventTranslator = new ProcedureEventTransformer(ampelMessageSerde);


//        var labEntriesWithNaNValues = PreProcessingUtil.getLabEntriesWithNaNValues(labEvaluationData);
//        labEvaluationData.removeAll(labEntriesWithNaNValues);
//
//        // Using this as a sort of multimap due to the fact that some timestamps may occur several times
//        var timeBasedUploadFunctions = new HashMap<Instant, List<Callable<Void>>>(); // used for sorting
//
//        // PATIENTS
//        var patientMessageQueue = new LinkedBlockingQueue<Message<String, PatientMessage>>();
//        patients.forEach(patient -> {
//            var potentiallyExistingCallables = timeBasedUploadFunctions.getOrDefault(patient.creationDate(),
//                    new ArrayList<>());
//
//            potentiallyExistingCallables.add(() -> {
//                log.info("uploading patient: {} - {}", patient.getId(), patient.getCreationDate());
//                patientMessageQueue.put(new Message<>(
//                        patient.getId(),
//                        new MessageHeader(
//                                patient.creationDate(),
//                                "v1.0.0-validation",
//                                "validation-test"
//                        ),
//                        patient.convertToPatientMessage()
//                ));
//                return null;
//            });
//
//            timeBasedUploadFunctions.put(patient.creationDate(), potentiallyExistingCallables);
//        });
//
//
//        // MEDICAL CASES
//        var medicalCaseMessageQueue = new LinkedBlockingQueue<Message<String, MedCaseMessage>>();
//        medicalCases.forEach(medicalCase -> {
//            var potentiallyExistingCallables = timeBasedUploadFunctions.getOrDefault(medicalCase.creationDate(),
//                    new ArrayList<>());
//
//            potentiallyExistingCallables.add(() -> {
//                log.info("uploading medical case: {} - {}", medicalCase.getId(), medicalCase.getCreationDate());
//                medicalCaseMessageQueue.put(new Message<>(
//                        medicalCase.getId(),
//                        new MessageHeader(
//                                medicalCase.creationDate(),
//                                "v1.0.0-validation",
//                                "validation-test"
//                        ),
//                        medicalCase.convertToMedicalCaseMessage()
//                ));
//                return null;
//            });
//
//            timeBasedUploadFunctions.put(medicalCase.creationDate(), potentiallyExistingCallables);
//        });
//
//
//        // PROCEDURES
//        var procedureMessageQueue = new LinkedBlockingQueue<Message<String, ProcedureMessage>>();
//        procedures.forEach(procedure -> {
//            var potentiallyExistingCallables = timeBasedUploadFunctions.getOrDefault(procedure.performedOn(),
//                    new ArrayList<>());
//
//            potentiallyExistingCallables.add(() -> {
//                        log.info("uploading procedure: {} - {}", procedure.getId(), procedure.getPerformedOn());
//                        procedureMessageQueue.put(new Message<>(
//                                procedure.getMedicalCaseId(),
//                                new MessageHeader(
//                                        procedure.performedOn(),
//                                        "v1.0.0-validation",
//                                        "validation-test"
//                                ),
//                                procedure.convertToProcedureMessage()
//                        ));
//                        return null;
//                    }
//            );
//
//            timeBasedUploadFunctions.put(procedure.performedOn(), potentiallyExistingCallables);
//        });
//
//
//        // LABORATORY
//        var laboratoryMessageQueue = new LinkedBlockingQueue<Message<String, LaboratoryMessage>>();
//        labEvaluationData.forEach(lab -> {
//            var potentiallyExistingCallables = timeBasedUploadFunctions.getOrDefault(lab.measuredAt(),
//                    new ArrayList<>());
//
//            potentiallyExistingCallables.add(() -> {
//                        log.info("uploading laboratory event: {} - {}", lab.getDocumentId(), lab.getMeasuredAt());
//                        laboratoryMessageQueue.put(new Message<>(
//                                lab.getMedicalCaseId(),
//                                new MessageHeader(
//                                        lab.measuredAt(),
//                                        "v1.0.0-validation",
//                                        "validation-test"
//                                ),
//                                lab.convertToLaboratoryMessage()
//                        ));
//                        return null;
//                    }
//            );
//
//            timeBasedUploadFunctions.put(lab.measuredAt(), potentiallyExistingCallables);
//        });
//
//
//        var patientPublisher = createKafkaWriter(kafkaBootstrapServers, KafkaTopics.PATIENTS, patientMessageQueue,
//                PatientMessage.class);
//
//        var medicalCasePublisher = createKafkaWriter(kafkaBootstrapServers, KafkaTopics.MEDICAL_CASES,
//                medicalCaseMessageQueue, MedCaseMessage.class);
//
//        var procedurePublisher = createKafkaWriter(kafkaBootstrapServers, KafkaTopics.PROCEDURES, procedureMessageQueue,
//                ProcedureMessage.class);
//
//        var laboratoryPublisher = createKafkaWriter(kafkaBootstrapServers, KafkaTopics.LABORATORY,
//                laboratoryMessageQueue, LaboratoryMessage.class);
//
//        log.info("starting patient message publisher");
//        new Thread(patientPublisher).start();
//        log.info("starting medical case message publisher");
//        new Thread(medicalCasePublisher).start();
//        log.info("starting procedure message publisher");
//        new Thread(procedurePublisher).start();
//        log.info("starting laboratory message publisher");
//        new Thread(laboratoryPublisher).start();
//
//        // Sort
//        var eventOccurrencesDesc = timeBasedUploadFunctions.keySet().stream().sorted().toList();
//
//        // Execute
//        for (Instant time : eventOccurrencesDesc) {
//            var uploadFns = timeBasedUploadFunctions.get(time);
//            for (Callable<Void> uploadFn : uploadFns) {
//                try {
//                    uploadFn.call();
//                    // wait until all queues are empty
//                    log.debug("waiting for message queues to get drained");
//                    waitUntilMessageQueueIsDrained(patientMessageQueue);
//                    waitUntilMessageQueueIsDrained(medicalCaseMessageQueue);
//                    waitUntilMessageQueueIsDrained(procedureMessageQueue);
//                    waitUntilMessageQueueIsDrained(laboratoryMessageQueue);
//                } catch (Exception e) {
//                    log.error("could not upload resource for timestamp {}", time, e);
//                }
//            }
//        }
//
//        log.info("waiting for all message queues to be drained");
//        try {
//            waitUntilMessageQueueIsDrained(patientMessageQueue);
//            log.info("patient message queue drained");
//            waitUntilMessageQueueIsDrained(medicalCaseMessageQueue);
//            log.info("medical case message queue drained");
//            waitUntilMessageQueueIsDrained(procedureMessageQueue);
//            log.info("procedure message queue drained");
//            waitUntilMessageQueueIsDrained(laboratoryMessageQueue);
//            log.info("laboratory message queue drained");
//        } catch (Exception e) {
//            log.error("failed waiting for message queues to be drained", e);
//        }
//
//        patientPublisher.shutdown();
//        medicalCasePublisher.shutdown();
//        procedurePublisher.shutdown();
//        laboratoryPublisher.shutdown();
//
//
//        // READING BACK RESULTS
//        var timer = new Timer();
//        var latch = new CountDownLatch(1);
//        TimerTask timerTask = createCountdownTask(latch);
//
//        var resultKafkaConsumer = ThreadSafeKafkaConsumer.<String, ResultMessage>builder()
//                .useBootstrapServers(kafkaBootstrapServers)
//                .forTopic(KafkaTopics.AMPEL_RESULT)
//                .withDeserializationStrategy(
//                        new KafkaDeserializationStrategy<>(
//                                new StringDeserializer(),
//                                KafkaSerde.createKafkaDeserializer(ResultMessage.class)))
//                .withKafkaConsumerConfig(
//                        KafkaConsumerConfig.builder()
//                                .setConfigItem(GROUP_ID, "aki-validation-result")
//                                .setConfigItem(AUTO_OFFSET_RESET, "earliest")
//                                .build())
//                .build();
//
//        List<ResultMessage> resultMessages = new ArrayList<>();
//        var resultReader = KafkaReader.<String, ResultMessage>builder()
//                .forTopic(KafkaTopics.AMPEL_RESULT)
//                .withKafkaConsumer(resultKafkaConsumer)
//                .withMessageHandler(msg -> {
//                    timerTask.cancel();
//                    timer.purge();
//                    resultMessages.add(msg.message().body());
//                    timer.schedule(createCountdownTask(latch), 10000);
//                })
//                .withOffsetCommitStrategy(new ImmediateOffsetCommitStrategy<>(resultKafkaConsumer, 5000L))
//                .build();
//
//        log.info("starting result message reader");
//        new Thread(resultReader).start();
//
//        // wait until there's no more incoming result messages
//        latch.await();
//        timer.cancel();
//
//        log.info("stopping result reader");
//        resultReader.shutdown();
//
//
//        var categories = new HashMap<String, Integer>();
//        for (ResultMessage resultMessage : resultMessages) {
//            var severity = resultMessage.severityRepresentation();
//            var occurrences = categories.getOrDefault(severity, 0);
//
//            categories.put(severity, occurrences + 1);
//        }
//
//        for (Map.Entry<String, Integer> cats : categories.entrySet()) {
//            log.info("category {} - #entries: {}", cats.getKey(), cats.getValue());
//        }
//
//        // categorize expectedResults
//        var relevantExpectedResults = PreProcessingUtil.filterResultsForOrdersOfExistingLabEntries(expectedResults,
//                labEvaluationData);
//        log.info("relevant expected results: #{}", relevantExpectedResults.size());
//        var orderIdResultMapping = relevantExpectedResults.stream()
//                .collect(
//                        Collectors.toMap(OutputData::getOrderId,
//                                r -> r,
//                                (prev, next) -> next,
//                                HashMap::new));
//        log.info("remaining expected results to be checked: #{}", orderIdResultMapping.size());
//
//        for (ResultMessage res : resultMessages) {
//            var resultOrderId = res.orderId();
//            log.info("validating result for orderId: '{}'", resultOrderId);
//
//            var resSeverity = res.severityRepresentation() == null
//                    ? ""
//                    : res.severityRepresentation();
//
//            var expectedResult = orderIdResultMapping.remove(resultOrderId);
//            if (expectedResult == null) {
//                log.error("result for order '{}' is not part of the set of expected results", resultOrderId);
//                System.exit(1);
//                continue;
//            }
//
//            if (!Objects.equals(expectedResult.getMedicalCaseId(), res.medicalCaseId())
//                    || !Objects.equals(expectedResult.getSeverityRepresentation(), resSeverity)) {
//                log.error("results do not match | expected case id: '{}' got '{}' | expected severity '{}' got '{}'",
//                        expectedResult.getMedicalCaseId(), res.medicalCaseId(),
//                        expectedResult.getSeverityRepresentation(), resSeverity);
//                System.exit(1);
//            }
//        }
//
//        // what's left
//        if (!orderIdResultMapping.isEmpty()) {
//            log.warn("there are #{} entries left in the expected results that do not have a matching registered result",
//                    orderIdResultMapping.size());
//
//            for (OutputData remainingExpectedResult : orderIdResultMapping.values()) {
//                log.warn("expected result '{}' for order '{}' but got nothing",
//                        remainingExpectedResult.getSeverityRepresentation(), remainingExpectedResult.getOrderId());
//            }
//            System.exit(1);
//        }
//
//        System.exit(0);
    }

//    private static TimerTask createCountdownTask(CountDownLatch latch) {
//        return new TimerTask() {
//            @Override
//            public void run() {
//                latch.countDown();
//            }
//        };
//    }
//
//    private static <T> KafkaWriter<String, T> createKafkaWriter(String kafkaBootstrapServers,
//                                                                KafkaTopics topic,
//                                                                BlockingQueue<Message<String, T>> messageQueue,
//                                                                Class<T> messageClass) {
//        return KafkaWriter.<String, T>builder()
//                .useBootstrapServers(kafkaBootstrapServers)
//                .useTopic(topic)
//                .withMessagePublishingChannel(messageQueue)
//                .withSerializationStrategy(
//                        new KafkaSerializationStrategy<>(
//                                new StringSerializer(),
//                                KafkaSerde.createKafkaSerializer(messageClass)))
//                .withKafkaWriterConfig(
//                        KafkaWriterConfig.builder()
//                                .setConfigItem(KafkaWriterConfig.KafkaWriterConfigItem.CLIENT_ID, "aki-validation")
//                                .build())
//                .build();
//    }
//
//    private static void waitUntilMessageQueueIsDrained(BlockingQueue<?> messageQueue) throws InterruptedException {
//        while (!messageQueue.isEmpty()) {
//            // hot loop but good enough for validation purposes
//            Thread.sleep(50L);
//        }
//    }
}
