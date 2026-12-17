package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import androidx.webkit.Profile;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.fuel.FuelData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateData;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.licensePlate.LicensePlateExpirationFormat;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.odometer.OdometerData;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.date.DateJvmKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sdk.pendo.io.x6.j;

/* JADX INFO: compiled from: DataDetectorOrchestrator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0002J0\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J,\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J&\u0010\u001b\u001a\u0004\u0018\u00010\u0014*\b\u0012\u0004\u0012\u00020\u00140\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0002J&\u0010\u001d\u001a\u0004\u0018\u00010\u0014*\b\u0012\u0004\u0012\u00020\u00140\u001e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FusionAIDataDetectorOrchestrator;", "", "platformEngines", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;)V", "detect", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;", "context", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;", "previous", "nowMs", "", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionContext;Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/RealTimeDetectionState;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canDetect", "", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "merge", "result", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DataDetectorResult;", "eligibleKinds", "", "stateLogString", "", RemoteConfigConstants.ResponseFieldKey.STATE, "feed", "feedText", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;", "feedFuel", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;", "resultText", "charProbs", "", "resultSignature", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIDataDetectorOrchestrator {
    private final PlatformDataDetectionEngineRegistry platformEngines;

    /* JADX INFO: compiled from: DataDetectorOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetectorKind.values().length];
            try {
                iArr[DetectorKind.ODOMETER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetectorKind.LICENSE_PLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetectorKind.FUEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator$detect$1, reason: invalid class name */
    /* JADX INFO: compiled from: DataDetectorOrchestrator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator", f = "DataDetectorOrchestrator.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {30}, m = "detect", n = {"context", "previous", "eligibleKinds", "$this$mapNotNull$iv", "$this$mapNotNullTo$iv$iv", "destination$iv$iv", "$this$forEach$iv$iv$iv", "element$iv$iv$iv", "element$iv$iv", "kind", "engine", "nowMs", "$i$f$mapNotNull", "$i$f$mapNotNullTo", "$i$f$forEach", "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv", "$i$a$-mapNotNull-FusionAIDataDetectorOrchestrator$detect$detected$1"}, nl = {31}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "L$11", "J$0", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIDataDetectorOrchestrator.this.detect(null, null, 0L, this);
        }
    }

    public FusionAIDataDetectorOrchestrator(PlatformDataDetectionEngineRegistry platformEngines) {
        Intrinsics.checkNotNullParameter(platformEngines, "platformEngines");
        this.platformEngines = platformEngines;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:29:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x025f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x010d -> B:49:0x025d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0184 -> B:37:0x0198). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object detect(com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext r22, com.cccis.cccone.rfmobilex.fusionai.dataDetector.RealTimeDetectionState r23, long r24, kotlin.coroutines.Continuation<? super com.cccis.cccone.rfmobilex.fusionai.dataDetector.RealTimeDetectionState> r26) {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDataDetectorOrchestrator.detect(com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext, com.cccis.cccone.rfmobilex.fusionai.dataDetector.RealTimeDetectionState, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object detect$default(FusionAIDataDetectorOrchestrator fusionAIDataDetectorOrchestrator, DetectionContext detectionContext, RealTimeDetectionState realTimeDetectionState, long j, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = DateJvmKt.getTimeMillis();
        }
        return fusionAIDataDetectorOrchestrator.detect(detectionContext, realTimeDetectionState, j, continuation);
    }

    static final Comparable detect$lambda$2(DataDetectorResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Float.valueOf(it.getConfidence());
    }

    static final Comparable detect$lambda$3(DataDetectorResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getBoundingBox() != null ? 1 : 0);
    }

    private final boolean canDetect(DetectorKind kind, DetectionContext context) {
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (context.getClassification() != AttachmentClassificationType.Fuel) {
                    return false;
                }
            } else if (context.getClassification() != AttachmentClassificationType.LicensePlate) {
                return false;
            }
        } else if (context.getClassification() != AttachmentClassificationType.Odometer) {
            return false;
        }
        return DetectionEligibility.INSTANCE.isEligible(kind, context.getVehicle());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0042  */
    private final RealTimeDetectionState merge(RealTimeDetectionState previous, DataDetectorResult result, List<? extends DetectorKind> eligibleKinds, long nowMs) {
        List<? extends DetectorKind> list;
        String str;
        Tracer tracerX = TracerKt.getTracerX();
        boolean zIsProd = BuildConfigKt.getBuildConfig().isProd();
        String str2 = AbstractJsonLexerKt.NULL;
        if (zIsProd) {
            list = eligibleKinds;
        } else {
            if (result != null) {
                str = result.getKind() + " conf=" + result.getConfidence() + " sig=" + resultSignature(result);
                if (str == null) {
                    str = AbstractJsonLexerKt.NULL;
                }
            } else {
                str = AbstractJsonLexerKt.NULL;
            }
            StringBuilder sb = new StringBuilder("Orchestrator.merge: eligibleKinds=");
            list = eligibleKinds;
            sb.append(list);
            sb.append(", incomingResult=");
            sb.append(str);
            tracerX.traceDebug(sb.toString(), Profile.DEFAULT_PROFILE_NAME);
        }
        Iterator<? extends DetectorKind> it = list.iterator();
        DataDetectorResult dataDetectorResult = null;
        while (it.hasNext()) {
            DetectorKind next = it.next();
            DataDetectorResult dataDetectorResultFeed = feed(next, (result == null || result.getKind() != next) ? null : result, previous, nowMs);
            if (dataDetectorResult == null) {
                dataDetectorResult = dataDetectorResultFeed;
            }
        }
        Tracer tracerX2 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            if (dataDetectorResult != null) {
                String str3 = dataDetectorResult.getKind() + " sig=" + resultSignature(dataDetectorResult) + " conf=" + dataDetectorResult.getConfidence();
                if (str3 != null) {
                    str2 = str3;
                }
            }
            tracerX2.traceDebug("Orchestrator.merge: activeResult=" + str2 + " (chosenBySmoothing=" + ((dataDetectorResult == null || Intrinsics.areEqual(dataDetectorResult, result)) ? false : true) + ")", Profile.DEFAULT_PROFILE_NAME);
        }
        DataDetectorResult dataDetectorResult2 = (result == null || result.isUnread()) ? null : result;
        Object data = (dataDetectorResult2 == null || dataDetectorResult == null) ? null : dataDetectorResult.getData();
        OdometerData lastKnownOdometer = data instanceof OdometerData ? (OdometerData) data : null;
        if (lastKnownOdometer == null) {
            lastKnownOdometer = previous.getLastKnownOdometer();
        }
        OdometerData odometerData = lastKnownOdometer;
        LicensePlateData lastKnownLicensePlate = data instanceof LicensePlateData ? (LicensePlateData) data : null;
        if (lastKnownLicensePlate == null) {
            lastKnownLicensePlate = previous.getLastKnownLicensePlate();
        }
        LicensePlateData licensePlateData = lastKnownLicensePlate;
        FuelData lastKnownFuel = data instanceof FuelData ? (FuelData) data : null;
        if (lastKnownFuel == null) {
            lastKnownFuel = previous.getLastKnownFuel();
        }
        RealTimeDetectionState realTimeDetectionStateCopy$default = RealTimeDetectionState.copy$default(previous, dataDetectorResult2, dataDetectorResult, null, odometerData, licensePlateData, lastKnownFuel, null, null, null, 452, null);
        Tracer tracerX3 = TracerKt.getTracerX();
        if (!BuildConfigKt.getBuildConfig().isProd()) {
            tracerX3.traceDebug("Orchestrator.merge: finalState=" + stateLogString(realTimeDetectionStateCopy$default), Profile.DEFAULT_PROFILE_NAME);
        }
        return realTimeDetectionStateCopy$default;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0024  */
    private final String stateLogString(RealTimeDetectionState state) {
        String str;
        DataDetectorResult activeResult = state.getActiveResult();
        if (activeResult != null) {
            str = activeResult.getKind() + " sig=" + resultSignature(activeResult);
            if (str == null) {
                str = AbstractJsonLexerKt.NULL;
            }
        } else {
            str = AbstractJsonLexerKt.NULL;
        }
        OdometerData lastKnownOdometer = state.getLastKnownOdometer();
        Integer value = lastKnownOdometer != null ? lastKnownOdometer.getValue() : null;
        LicensePlateData lastKnownLicensePlate = state.getLastKnownLicensePlate();
        String licensePlateNumber = lastKnownLicensePlate != null ? lastKnownLicensePlate.getLicensePlateNumber() : null;
        LicensePlateData lastKnownLicensePlate2 = state.getLastKnownLicensePlate();
        String stateCode = lastKnownLicensePlate2 != null ? lastKnownLicensePlate2.getStateCode() : null;
        FuelData lastKnownFuel = state.getLastKnownFuel();
        return "active=" + str + " odometer=" + value + " plate=" + licensePlateNumber + j.NEW_DELIMITER + stateCode + " fuel=" + (lastKnownFuel != null ? lastKnownFuel.getValue() : null);
    }

    private final DataDetectorResult feed(DetectorKind kind, DataDetectorResult result, RealTimeDetectionState state, long nowMs) {
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return feedText(state.getOdometerTracker(), result, nowMs);
        }
        if (i == 2) {
            return feedText(state.getLicensePlateTracker(), result, nowMs);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return feedFuel(state.getFuelReadingHold(), result, nowMs);
    }

    private final DataDetectorResult feedText(TextVoteTracker<DataDetectorResult> textVoteTracker, DataDetectorResult dataDetectorResult, long j) {
        DataDetectorResult payload;
        DataDetectorResult dataDetectorResult2 = (dataDetectorResult == null || dataDetectorResult.isUnread()) ? null : dataDetectorResult;
        String strResultText = dataDetectorResult2 != null ? resultText(dataDetectorResult2) : null;
        Object data = dataDetectorResult2 != null ? dataDetectorResult2.getData() : null;
        LicensePlateData licensePlateData = data instanceof LicensePlateData ? (LicensePlateData) data : null;
        TextVoteTracker.Verdict<DataDetectorResult> verdictUpdate = textVoteTracker.update(strResultText, licensePlateData != null ? licensePlateData.getStateCode() : null, strResultText != null ? charProbs(dataDetectorResult2) : CollectionsKt.emptyList(), dataDetectorResult != null, j, strResultText != null ? dataDetectorResult2 : null);
        if (verdictUpdate == null || (payload = verdictUpdate.getPayload()) == null) {
            return null;
        }
        return DataDetectorResult.copy$default(payload, null, verdictUpdate.getConfidence(), null, null, null, null, 61, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x002c A[RETURN] */
    private final DataDetectorResult feedFuel(FuelReadingHold<DataDetectorResult> fuelReadingHold, DataDetectorResult dataDetectorResult, long j) {
        FuelReadingHold<DataDetectorResult> fuelReadingHold2;
        if (dataDetectorResult == null) {
            fuelReadingHold.recordMiss();
        } else {
            if (dataDetectorResult.isUnread()) {
                fuelReadingHold.recordUnread();
            } else {
                fuelReadingHold2 = fuelReadingHold;
                fuelReadingHold2.update(resultSignature(dataDetectorResult), dataDetectorResult.getConfidence(), j, dataDetectorResult);
            }
            if (fuelReadingHold2.getClassName() != null) {
                return fuelReadingHold2.getPayload();
            }
            return null;
        }
        fuelReadingHold2 = fuelReadingHold;
        if (fuelReadingHold2.getClassName() != null) {
            return fuelReadingHold2.getPayload();
        }
        return null;
    }

    private final String resultText(DataDetectorResult result) {
        String licensePlateNumber;
        String string;
        String string2;
        Object data = result.getData();
        if (!(data instanceof OdometerData)) {
            if (!(data instanceof LicensePlateData) || (licensePlateNumber = ((LicensePlateData) data).getLicensePlateNumber()) == null || (string = StringsKt.trim((CharSequence) licensePlateNumber).toString()) == null) {
                return null;
            }
            String upperCase = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase == null) {
                return null;
            }
            String str = upperCase;
            return str.length() != 0 ? str : null;
        }
        OdometerData odometerData = (OdometerData) data;
        String rawText = odometerData.getRawText();
        if (rawText != null && (string2 = StringsKt.trim((CharSequence) rawText).toString()) != null) {
            String str2 = string2;
            if (str2.length() == 0) {
                str2 = null;
            }
            String str3 = str2;
            if (str3 != null) {
                return str3;
            }
        }
        Integer value = odometerData.getValue();
        if (value != null) {
            return String.valueOf(value.intValue());
        }
        return null;
    }

    private final List<Float> charProbs(DataDetectorResult result) {
        List<CharacterConfidence> characterConfidences = result.getCharacterConfidences();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(characterConfidences, 10));
        Iterator<T> it = characterConfidences.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((CharacterConfidence) it.next()).getProbability()));
        }
        ArrayList arrayListListOf = arrayList;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = CollectionsKt.listOf(Float.valueOf(result.getConfidence()));
        }
        return arrayListListOf;
    }

    private final String resultSignature(DataDetectorResult result) {
        String upperCase;
        String upperCase2;
        String string;
        String string2;
        Object data = result.getData();
        if (data instanceof OdometerData) {
            Integer value = ((OdometerData) data).getValue();
            return "ODOMETER:" + (value != null ? value : "NULL");
        }
        if (data instanceof FuelData) {
            Integer value2 = ((FuelData) data).getValue();
            return "FUEL:" + (value2 != null ? value2 : "NULL");
        }
        String title = null;
        if (data instanceof LicensePlateData) {
            LicensePlateData licensePlateData = (LicensePlateData) data;
            String licensePlateNumber = licensePlateData.getLicensePlateNumber();
            if (licensePlateNumber == null || (string2 = StringsKt.trim((CharSequence) licensePlateNumber).toString()) == null) {
                upperCase = null;
            } else {
                upperCase = string2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
            if (upperCase == null) {
                upperCase = "";
            }
            String stateCode = licensePlateData.getStateCode();
            if (stateCode == null || (string = StringsKt.trim((CharSequence) stateCode).toString()) == null) {
                upperCase2 = null;
            } else {
                upperCase2 = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            }
            if (upperCase2 == null) {
                upperCase2 = "";
            }
            LocalDateTime licensePlateExpirationDate = licensePlateData.getLicensePlateExpirationDate();
            if (licensePlateExpirationDate != null) {
                String strMonthLabel = LicensePlateExpirationFormat.INSTANCE.monthLabel(licensePlateExpirationDate);
                if (strMonthLabel == null) {
                    strMonthLabel = "";
                }
                title = strMonthLabel + "/" + licensePlateExpirationDate.getYear();
            }
            return "LICENSE:" + upperCase + j.NEW_DELIMITER + upperCase2 + j.NEW_DELIMITER + (title != null ? title : "");
        }
        DetectorKind kind = result.getKind();
        OverlayText overlayText = result.getOverlayText();
        title = overlayText != null ? overlayText.getTitle() : null;
        return kind + ServerSentEventKt.COLON + (title != null ? title : "");
    }
}
