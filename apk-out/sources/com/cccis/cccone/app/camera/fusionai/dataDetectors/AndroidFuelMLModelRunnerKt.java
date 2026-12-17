package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidFuelMLModelRunner.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"DETECTOR_THRESHOLD", "", "NMS_IOU_THRESHOLD", "LETTERBOX_SIZE", "", "LETTERBOX_FILL", "CLASSIFIER_SIZE", "EXPAND_RATIO", "CLASSIFIER_MEAN", "", "CLASSIFIER_STD", "FUEL_PERCENT_MAP", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AndroidFuelMLModelRunnerKt {
    private static final int CLASSIFIER_SIZE = 224;
    private static final float DETECTOR_THRESHOLD = 0.25f;
    private static final float EXPAND_RATIO = 0.1f;
    private static final int LETTERBOX_FILL = 114;
    public static final int LETTERBOX_SIZE = 640;
    private static final float NMS_IOU_THRESHOLD = 0.45f;
    private static final float[] CLASSIFIER_MEAN = {0.485f, 0.456f, 0.406f};
    private static final float[] CLASSIFIER_STD = {0.229f, 0.224f, 0.225f};
    private static final int[] FUEL_PERCENT_MAP = {0, 25, 50, 75, 100};
}
