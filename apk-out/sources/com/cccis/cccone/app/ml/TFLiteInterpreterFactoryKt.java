package com.cccis.cccone.app.ml;

import kotlin.Metadata;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"INCLUDE_GPU_IN_FACTORY_CHAIN", "", "INCLUDE_NNAPI_IN_FACTORY_CHAIN", "TIMED_RUNS", "", "BASELINE_RUN_CAP_MS", "", "CANDIDATE_RUN_CAP_MS", "WIN_MARGIN", "", "SLOW_CPU_SINGLE_PROBE_NS", "EARLY_ABORT_FACTOR", "SAVED_REGRESSION_FACTOR", "SELECTION_BUDGET_MS", "SELECTION_LOCK", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TFLiteInterpreterFactoryKt {
    private static final long BASELINE_RUN_CAP_MS = 1500;
    private static final long CANDIDATE_RUN_CAP_MS = 1500;
    private static final double EARLY_ABORT_FACTOR = 2.0d;
    private static final boolean INCLUDE_GPU_IN_FACTORY_CHAIN = true;
    private static final boolean INCLUDE_NNAPI_IN_FACTORY_CHAIN = false;
    private static final double SAVED_REGRESSION_FACTOR = 3.0d;
    private static final long SELECTION_BUDGET_MS = 12000;
    private static final Object SELECTION_LOCK = new Object();
    private static final long SLOW_CPU_SINGLE_PROBE_NS = 1000000000;
    private static final int TIMED_RUNS = 3;
    private static final double WIN_MARGIN = 0.85d;
}
