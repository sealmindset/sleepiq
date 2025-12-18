package cm.aptoide.pt.abtesting;

/* loaded from: classes.dex */
interface BaseExperiment {

    public enum ExperimentType {
        RAKAM,
        WASABI
    }

    ExperimentType getType();
}
