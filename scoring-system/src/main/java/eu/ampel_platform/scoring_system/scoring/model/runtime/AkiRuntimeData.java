package eu.ampel_platform.scoring_system.scoring.model.runtime;

public final class AkiRuntimeData {
    private final boolean patientOfFullAge;
    private final boolean previousCreatinineValueInLast7Days;

    public AkiRuntimeData(boolean patientOfFullAge, boolean previousCreatinineValueInLast7Days) {
        this.patientOfFullAge = patientOfFullAge;
        this.previousCreatinineValueInLast7Days = previousCreatinineValueInLast7Days;
    }


    public static AkiRuntimeData blank() {
        return new AkiRuntimeData(false, false);
    }

    public AkiRuntimeData markPatientAsFullAged() {
//        return new AkiRuntimeData(true, );
        return null;
    }

    public AkiRuntimeData markPatientAsMinor() {
//        return new AkiRuntimeData(false, );
        return null;
    }

    public boolean isPatientOfFullAge() {
        return patientOfFullAge;
    }
}
