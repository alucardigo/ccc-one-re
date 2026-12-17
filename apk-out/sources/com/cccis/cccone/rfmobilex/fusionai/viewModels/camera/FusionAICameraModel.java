package com.cccis.cccone.rfmobilex.fusionai.viewModels.camera;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.EmptyPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAICameraModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 z2\u00020\u0001:\u0002yzB\u0089\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u001a\u001a\u00020\n\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\n\u0012\b\b\u0002\u0010\u001d\u001a\u00020\n\u0012\b\b\u0002\u0010\u001e\u001a\u00020\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"Bó\u0001\b\u0010\u0012\u0006\u0010#\u001a\u00020$\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u001a\u001a\u00020\n\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u001c\u001a\u00020\n\u0012\u0006\u0010\u001d\u001a\u00020\n\u0012\u0006\u0010\u001e\u001a\u00020\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b!\u0010'J\u0010\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010\u0013\u001a\u00020\u0014J\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u00052\b\u0010P\u001a\u0004\u0018\u00010M2\u0006\u0010\u0013\u001a\u00020\u0014J\u0012\u0010Q\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010OH\u0002J\u0014\u0010S\u001a\u0004\u0018\u00010O2\b\u0010T\u001a\u0004\u0018\u00010MH\u0002J\u0014\u0010U\u001a\u00020\n2\b\u0010V\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010W\u001a\u00020$H\u0096\u0080\u0004J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u000f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\t\u0010[\u001a\u00020\u0007HÆ\u0003J\t\u0010\\\u001a\u00020\nHÆ\u0003J\t\u0010]\u001a\u00020\nHÆ\u0003J\t\u0010^\u001a\u00020\nHÆ\u0003J\t\u0010_\u001a\u00020\nHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010d\u001a\u00020\u0014HÆ\u0003J\u000f\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010i\u001a\u00020\nHÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010k\u001a\u00020\nHÆ\u0003J\t\u0010l\u001a\u00020\nHÆ\u0003J\t\u0010m\u001a\u00020\nHÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010 HÆ\u0003J\u008d\u0002\u0010o\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001a\u001a\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u001e\u001a\u00020\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 HÆ\u0001J\n\u0010p\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020\u00002\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020wH\u0001¢\u0006\u0002\bxR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010/R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010/R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010/R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010/R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u0010-R\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010/R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b>\u0010-R\u0011\u0010\u001c\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010/R\u0011\u0010\u001d\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0011\u0010\u001e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b@\u0010/R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR$\u0010C\u001a\u00020D8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010:\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0011\u0010J\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bK\u0010-¨\u0006{"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "", "mode", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "availableModes", "", "missingPhotosText", "", "initializingAutoModeText", "isRecording", "", "isPreviewing", "isDetecting", "isRecordEnabled", "recordStartTime", "Lkotlinx/datetime/LocalDateTime;", "recordStopTime", "timeElapsed", "outputURL", "hudModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "sessionCapturedImageGuids", "lastThumbnailImageGuid", "lastCapturedImageThumbnail", "", "latestSessionCapturedImageGuid", "isRetakeMode", "retakeLabelOverride", "isModeSwitchVisible", "didAIModelLoadFail", "areDetectorEnginesReady", "pendingDetectorPhotoClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "<init>", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZZZLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;Ljava/util/List;Ljava/lang/String;[BLjava/lang/String;ZLjava/lang/String;ZZZLcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZZZLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZLcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMode", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraMode;", "getAvailableModes", "()Ljava/util/List;", "getMissingPhotosText", "()Ljava/lang/String;", "getInitializingAutoModeText", "()Z", "getRecordStartTime", "()Lkotlinx/datetime/LocalDateTime;", "getRecordStopTime", "getTimeElapsed", "getOutputURL", "getHudModel", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "getSessionCapturedImageGuids", "getLastThumbnailImageGuid", "getLastCapturedImageThumbnail$annotations", "()V", "getLastCapturedImageThumbnail", "()[B", "getLatestSessionCapturedImageGuid", "getRetakeLabelOverride", "getDidAIModelLoadFail", "getAreDetectorEnginesReady", "getPendingDetectorPhotoClassification", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;", "platformDataDetectionEngineRegistry", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "getPlatformDataDetectionEngineRegistry$fusionai$annotations", "getPlatformDataDetectionEngineRegistry$fusionai", "()Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "setPlatformDataDetectionEngineRegistry$fusionai", "(Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;)V", "retakeDisplayLabel", "getRetakeDisplayLabel", "detectorTriggerClassification", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/PhotoPredictionClassification;", "resolveDataDetectorClassifications", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "photoPredictionClassification", "isDataDetectorClassification", "classification", "preferredAIDetectorClassification", "prediction", "equals", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAICameraModel {
    private final boolean areDetectorEnginesReady;
    private final List<FusionAICameraMode> availableModes;
    private final boolean didAIModelLoadFail;
    private final FusionAICameraHUDModel hudModel;
    private final String initializingAutoModeText;
    private final boolean isDetecting;
    private final boolean isModeSwitchVisible;
    private final boolean isPreviewing;
    private final boolean isRecordEnabled;
    private final boolean isRecording;
    private final boolean isRetakeMode;
    private final byte[] lastCapturedImageThumbnail;
    private final String lastThumbnailImageGuid;
    private final String latestSessionCapturedImageGuid;
    private final String missingPhotosText;
    private final FusionAICameraMode mode;
    private final String outputURL;
    private final PhotoClassificationResult pendingDetectorPhotoClassification;
    private PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry;
    private final LocalDateTime recordStartTime;
    private final LocalDateTime recordStopTime;
    private final String retakeLabelOverride;
    private final List<String> sessionCapturedImageGuids;
    private final String timeElapsed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAICameraModel._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, null, null, null};

    /* JADX INFO: compiled from: FusionAICameraModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FusionAICameraMode.values().length];
            try {
                iArr[FusionAICameraMode.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FusionAICameraMode.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FusionAICameraMode.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FusionAICameraMode.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(FusionAICameraMode.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAICameraModel copy$default(FusionAICameraModel fusionAICameraModel, FusionAICameraMode fusionAICameraMode, List list, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, String str4, FusionAICameraHUDModel fusionAICameraHUDModel, List list2, String str5, byte[] bArr, String str6, boolean z5, String str7, boolean z6, boolean z7, boolean z8, PhotoClassificationResult photoClassificationResult, int i, Object obj) {
        PhotoClassificationResult photoClassificationResult2;
        boolean z9;
        FusionAICameraMode fusionAICameraMode2 = (i & 1) != 0 ? fusionAICameraModel.mode : fusionAICameraMode;
        List list3 = (i & 2) != 0 ? fusionAICameraModel.availableModes : list;
        String str8 = (i & 4) != 0 ? fusionAICameraModel.missingPhotosText : str;
        String str9 = (i & 8) != 0 ? fusionAICameraModel.initializingAutoModeText : str2;
        boolean z10 = (i & 16) != 0 ? fusionAICameraModel.isRecording : z;
        boolean z11 = (i & 32) != 0 ? fusionAICameraModel.isPreviewing : z2;
        boolean z12 = (i & 64) != 0 ? fusionAICameraModel.isDetecting : z3;
        boolean z13 = (i & 128) != 0 ? fusionAICameraModel.isRecordEnabled : z4;
        LocalDateTime localDateTime3 = (i & 256) != 0 ? fusionAICameraModel.recordStartTime : localDateTime;
        LocalDateTime localDateTime4 = (i & 512) != 0 ? fusionAICameraModel.recordStopTime : localDateTime2;
        String str10 = (i & 1024) != 0 ? fusionAICameraModel.timeElapsed : str3;
        String str11 = (i & 2048) != 0 ? fusionAICameraModel.outputURL : str4;
        FusionAICameraHUDModel fusionAICameraHUDModel2 = (i & 4096) != 0 ? fusionAICameraModel.hudModel : fusionAICameraHUDModel;
        List list4 = (i & 8192) != 0 ? fusionAICameraModel.sessionCapturedImageGuids : list2;
        FusionAICameraMode fusionAICameraMode3 = fusionAICameraMode2;
        String str12 = (i & 16384) != 0 ? fusionAICameraModel.lastThumbnailImageGuid : str5;
        byte[] bArr2 = (i & 32768) != 0 ? fusionAICameraModel.lastCapturedImageThumbnail : bArr;
        String str13 = (i & 65536) != 0 ? fusionAICameraModel.latestSessionCapturedImageGuid : str6;
        boolean z14 = (i & 131072) != 0 ? fusionAICameraModel.isRetakeMode : z5;
        String str14 = (i & 262144) != 0 ? fusionAICameraModel.retakeLabelOverride : str7;
        boolean z15 = (i & 524288) != 0 ? fusionAICameraModel.isModeSwitchVisible : z6;
        boolean z16 = (i & 1048576) != 0 ? fusionAICameraModel.didAIModelLoadFail : z7;
        boolean z17 = (i & 2097152) != 0 ? fusionAICameraModel.areDetectorEnginesReady : z8;
        if ((i & 4194304) != 0) {
            z9 = z17;
            photoClassificationResult2 = fusionAICameraModel.pendingDetectorPhotoClassification;
        } else {
            photoClassificationResult2 = photoClassificationResult;
            z9 = z17;
        }
        return fusionAICameraModel.copy(fusionAICameraMode3, list3, str8, str9, z10, z11, z12, z13, localDateTime3, localDateTime4, str10, str11, fusionAICameraHUDModel2, list4, str12, bArr2, str13, z14, str14, z15, z16, z9, photoClassificationResult2);
    }

    @Transient
    public static /* synthetic */ void getLastCapturedImageThumbnail$annotations() {
    }

    @Transient
    public static /* synthetic */ void getPlatformDataDetectionEngineRegistry$fusionai$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FusionAICameraMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LocalDateTime getRecordStopTime() {
        return this.recordStopTime;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTimeElapsed() {
        return this.timeElapsed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOutputURL() {
        return this.outputURL;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FusionAICameraHUDModel getHudModel() {
        return this.hudModel;
    }

    public final List<String> component14() {
        return this.sessionCapturedImageGuids;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getLastThumbnailImageGuid() {
        return this.lastThumbnailImageGuid;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final byte[] getLastCapturedImageThumbnail() {
        return this.lastCapturedImageThumbnail;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getLatestSessionCapturedImageGuid() {
        return this.latestSessionCapturedImageGuid;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsRetakeMode() {
        return this.isRetakeMode;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRetakeLabelOverride() {
        return this.retakeLabelOverride;
    }

    public final List<FusionAICameraMode> component2() {
        return this.availableModes;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsModeSwitchVisible() {
        return this.isModeSwitchVisible;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getDidAIModelLoadFail() {
        return this.didAIModelLoadFail;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getAreDetectorEnginesReady() {
        return this.areDetectorEnginesReady;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final PhotoClassificationResult getPendingDetectorPhotoClassification() {
        return this.pendingDetectorPhotoClassification;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMissingPhotosText() {
        return this.missingPhotosText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInitializingAutoModeText() {
        return this.initializingAutoModeText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsPreviewing() {
        return this.isPreviewing;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsDetecting() {
        return this.isDetecting;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsRecordEnabled() {
        return this.isRecordEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LocalDateTime getRecordStartTime() {
        return this.recordStartTime;
    }

    public final FusionAICameraModel copy(FusionAICameraMode mode, List<? extends FusionAICameraMode> availableModes, String missingPhotosText, String initializingAutoModeText, boolean isRecording, boolean isPreviewing, boolean isDetecting, boolean isRecordEnabled, LocalDateTime recordStartTime, LocalDateTime recordStopTime, String timeElapsed, String outputURL, FusionAICameraHUDModel hudModel, List<String> sessionCapturedImageGuids, String lastThumbnailImageGuid, byte[] lastCapturedImageThumbnail, String latestSessionCapturedImageGuid, boolean isRetakeMode, String retakeLabelOverride, boolean isModeSwitchVisible, boolean didAIModelLoadFail, boolean areDetectorEnginesReady, PhotoClassificationResult pendingDetectorPhotoClassification) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(availableModes, "availableModes");
        Intrinsics.checkNotNullParameter(missingPhotosText, "missingPhotosText");
        Intrinsics.checkNotNullParameter(initializingAutoModeText, "initializingAutoModeText");
        Intrinsics.checkNotNullParameter(hudModel, "hudModel");
        Intrinsics.checkNotNullParameter(sessionCapturedImageGuids, "sessionCapturedImageGuids");
        return new FusionAICameraModel(mode, availableModes, missingPhotosText, initializingAutoModeText, isRecording, isPreviewing, isDetecting, isRecordEnabled, recordStartTime, recordStopTime, timeElapsed, outputURL, hudModel, sessionCapturedImageGuids, lastThumbnailImageGuid, lastCapturedImageThumbnail, latestSessionCapturedImageGuid, isRetakeMode, retakeLabelOverride, isModeSwitchVisible, didAIModelLoadFail, areDetectorEnginesReady, pendingDetectorPhotoClassification);
    }

    public String toString() {
        return "FusionAICameraModel(mode=" + this.mode + ", availableModes=" + this.availableModes + ", missingPhotosText=" + this.missingPhotosText + ", initializingAutoModeText=" + this.initializingAutoModeText + ", isRecording=" + this.isRecording + ", isPreviewing=" + this.isPreviewing + ", isDetecting=" + this.isDetecting + ", isRecordEnabled=" + this.isRecordEnabled + ", recordStartTime=" + this.recordStartTime + ", recordStopTime=" + this.recordStopTime + ", timeElapsed=" + this.timeElapsed + ", outputURL=" + this.outputURL + ", hudModel=" + this.hudModel + ", sessionCapturedImageGuids=" + this.sessionCapturedImageGuids + ", lastThumbnailImageGuid=" + this.lastThumbnailImageGuid + ", lastCapturedImageThumbnail=" + Arrays.toString(this.lastCapturedImageThumbnail) + ", latestSessionCapturedImageGuid=" + this.latestSessionCapturedImageGuid + ", isRetakeMode=" + this.isRetakeMode + ", retakeLabelOverride=" + this.retakeLabelOverride + ", isModeSwitchVisible=" + this.isModeSwitchVisible + ", didAIModelLoadFail=" + this.didAIModelLoadFail + ", areDetectorEnginesReady=" + this.areDetectorEnginesReady + ", pendingDetectorPhotoClassification=" + this.pendingDetectorPhotoClassification + ")";
    }

    /* JADX INFO: compiled from: FusionAICameraModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAICameraModel> serializer() {
            return FusionAICameraModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAICameraModel(int i, FusionAICameraMode fusionAICameraMode, List list, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, String str4, FusionAICameraHUDModel fusionAICameraHUDModel, List list2, String str5, String str6, boolean z5, String str7, boolean z6, boolean z7, boolean z8, PhotoClassificationResult photoClassificationResult, SerializationConstructorMarker serializationConstructorMarker) {
        if (4096 != (i & 4096)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4096, FusionAICameraModel$$serializer.INSTANCE.getDescriptor());
        }
        this.mode = (i & 1) == 0 ? FusionAICameraMode.AI : fusionAICameraMode;
        if ((i & 2) == 0) {
            this.availableModes = CollectionsKt.listOf((Object[]) new FusionAICameraMode[]{FusionAICameraMode.AI, FusionAICameraMode.MANUAL});
        } else {
            this.availableModes = list;
        }
        if ((i & 4) == 0) {
            this.missingPhotosText = "Swipe to capture next photo.";
        } else {
            this.missingPhotosText = str;
        }
        if ((i & 8) == 0) {
            this.initializingAutoModeText = "Getting auto camera ready...";
        } else {
            this.initializingAutoModeText = str2;
        }
        if ((i & 16) == 0) {
            this.isRecording = false;
        } else {
            this.isRecording = z;
        }
        if ((i & 32) == 0) {
            this.isPreviewing = true;
        } else {
            this.isPreviewing = z2;
        }
        if ((i & 64) == 0) {
            this.isDetecting = false;
        } else {
            this.isDetecting = z3;
        }
        if ((i & 128) == 0) {
            this.isRecordEnabled = true;
        } else {
            this.isRecordEnabled = z4;
        }
        if ((i & 256) == 0) {
            this.recordStartTime = null;
        } else {
            this.recordStartTime = localDateTime;
        }
        if ((i & 512) == 0) {
            this.recordStopTime = null;
        } else {
            this.recordStopTime = localDateTime2;
        }
        if ((i & 1024) == 0) {
            this.timeElapsed = null;
        } else {
            this.timeElapsed = str3;
        }
        if ((i & 2048) == 0) {
            this.outputURL = null;
        } else {
            this.outputURL = str4;
        }
        this.hudModel = fusionAICameraHUDModel;
        this.sessionCapturedImageGuids = (i & 8192) == 0 ? CollectionsKt.emptyList() : list2;
        if ((i & 16384) == 0) {
            this.lastThumbnailImageGuid = null;
        } else {
            this.lastThumbnailImageGuid = str5;
        }
        this.lastCapturedImageThumbnail = null;
        if ((32768 & i) == 0) {
            this.latestSessionCapturedImageGuid = null;
        } else {
            this.latestSessionCapturedImageGuid = str6;
        }
        if ((65536 & i) == 0) {
            this.isRetakeMode = false;
        } else {
            this.isRetakeMode = z5;
        }
        if ((131072 & i) == 0) {
            this.retakeLabelOverride = null;
        } else {
            this.retakeLabelOverride = str7;
        }
        if ((262144 & i) == 0) {
            this.isModeSwitchVisible = true;
        } else {
            this.isModeSwitchVisible = z6;
        }
        if ((524288 & i) == 0) {
            this.didAIModelLoadFail = false;
        } else {
            this.didAIModelLoadFail = z7;
        }
        if ((1048576 & i) == 0) {
            this.areDetectorEnginesReady = false;
        } else {
            this.areDetectorEnginesReady = z8;
        }
        if ((i & 2097152) == 0) {
            this.pendingDetectorPhotoClassification = null;
        } else {
            this.pendingDetectorPhotoClassification = photoClassificationResult;
        }
        this.platformDataDetectionEngineRegistry = EmptyPlatformDataDetectionEngineRegistry.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAICameraModel(FusionAICameraMode mode, List<? extends FusionAICameraMode> availableModes, String missingPhotosText, String initializingAutoModeText, boolean z, boolean z2, boolean z3, boolean z4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str, String str2, FusionAICameraHUDModel hudModel, List<String> sessionCapturedImageGuids, String str3, byte[] bArr, String str4, boolean z5, String str5, boolean z6, boolean z7, boolean z8, PhotoClassificationResult photoClassificationResult) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(availableModes, "availableModes");
        Intrinsics.checkNotNullParameter(missingPhotosText, "missingPhotosText");
        Intrinsics.checkNotNullParameter(initializingAutoModeText, "initializingAutoModeText");
        Intrinsics.checkNotNullParameter(hudModel, "hudModel");
        Intrinsics.checkNotNullParameter(sessionCapturedImageGuids, "sessionCapturedImageGuids");
        this.mode = mode;
        this.availableModes = availableModes;
        this.missingPhotosText = missingPhotosText;
        this.initializingAutoModeText = initializingAutoModeText;
        this.isRecording = z;
        this.isPreviewing = z2;
        this.isDetecting = z3;
        this.isRecordEnabled = z4;
        this.recordStartTime = localDateTime;
        this.recordStopTime = localDateTime2;
        this.timeElapsed = str;
        this.outputURL = str2;
        this.hudModel = hudModel;
        this.sessionCapturedImageGuids = sessionCapturedImageGuids;
        this.lastThumbnailImageGuid = str3;
        this.lastCapturedImageThumbnail = bArr;
        this.latestSessionCapturedImageGuid = str4;
        this.isRetakeMode = z5;
        this.retakeLabelOverride = str5;
        this.isModeSwitchVisible = z6;
        this.didAIModelLoadFail = z7;
        this.areDetectorEnginesReady = z8;
        this.pendingDetectorPhotoClassification = photoClassificationResult;
        this.platformDataDetectionEngineRegistry = EmptyPlatformDataDetectionEngineRegistry.INSTANCE;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAICameraModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.mode != FusionAICameraMode.AI) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.mode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.availableModes, CollectionsKt.listOf((Object[]) new FusionAICameraMode[]{FusionAICameraMode.AI, FusionAICameraMode.MANUAL}))) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.availableModes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.missingPhotosText, "Swipe to capture next photo.")) {
            output.encodeStringElement(serialDesc, 2, self.missingPhotosText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.initializingAutoModeText, "Getting auto camera ready...")) {
            output.encodeStringElement(serialDesc, 3, self.initializingAutoModeText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isRecording) {
            output.encodeBooleanElement(serialDesc, 4, self.isRecording);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !self.isPreviewing) {
            output.encodeBooleanElement(serialDesc, 5, self.isPreviewing);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isDetecting) {
            output.encodeBooleanElement(serialDesc, 6, self.isDetecting);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !self.isRecordEnabled) {
            output.encodeBooleanElement(serialDesc, 7, self.isRecordEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.recordStartTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, LocalDateTimeSerializer.INSTANCE, self.recordStartTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.recordStopTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, LocalDateTimeSerializer.INSTANCE, self.recordStopTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.timeElapsed != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.timeElapsed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.outputURL != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.outputURL);
        }
        output.encodeSerializableElement(serialDesc, 12, FusionAICameraHUDModel$$serializer.INSTANCE, self.hudModel);
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.sessionCapturedImageGuids, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.sessionCapturedImageGuids);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.lastThumbnailImageGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.lastThumbnailImageGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.latestSessionCapturedImageGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.latestSessionCapturedImageGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.isRetakeMode) {
            output.encodeBooleanElement(serialDesc, 16, self.isRetakeMode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.retakeLabelOverride != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.retakeLabelOverride);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || !self.isModeSwitchVisible) {
            output.encodeBooleanElement(serialDesc, 18, self.isModeSwitchVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.didAIModelLoadFail) {
            output.encodeBooleanElement(serialDesc, 19, self.didAIModelLoadFail);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.areDetectorEnginesReady) {
            output.encodeBooleanElement(serialDesc, 20, self.areDetectorEnginesReady);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 21) && self.pendingDetectorPhotoClassification == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 21, PhotoClassificationResult$$serializer.INSTANCE, self.pendingDetectorPhotoClassification);
    }

    public /* synthetic */ FusionAICameraModel(FusionAICameraMode fusionAICameraMode, List list, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, String str4, FusionAICameraHUDModel fusionAICameraHUDModel, List list2, String str5, byte[] bArr, String str6, boolean z5, String str7, boolean z6, boolean z7, boolean z8, PhotoClassificationResult photoClassificationResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FusionAICameraMode.AI : fusionAICameraMode, (i & 2) != 0 ? CollectionsKt.listOf((Object[]) new FusionAICameraMode[]{FusionAICameraMode.AI, FusionAICameraMode.MANUAL}) : list, (i & 4) != 0 ? "Swipe to capture next photo." : str, (i & 8) != 0 ? "Getting auto camera ready..." : str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? true : z4, (i & 256) != 0 ? null : localDateTime, (i & 512) != 0 ? null : localDateTime2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, fusionAICameraHUDModel, (i & 8192) != 0 ? CollectionsKt.emptyList() : list2, (i & 16384) != 0 ? null : str5, (32768 & i) != 0 ? null : bArr, (65536 & i) != 0 ? null : str6, (131072 & i) != 0 ? false : z5, (262144 & i) != 0 ? null : str7, (524288 & i) != 0 ? true : z6, (1048576 & i) != 0 ? false : z7, (2097152 & i) != 0 ? false : z8, (i & 4194304) != 0 ? null : photoClassificationResult);
    }

    public final FusionAICameraMode getMode() {
        return this.mode;
    }

    public final List<FusionAICameraMode> getAvailableModes() {
        return this.availableModes;
    }

    public final String getMissingPhotosText() {
        return this.missingPhotosText;
    }

    public final String getInitializingAutoModeText() {
        return this.initializingAutoModeText;
    }

    public final boolean isRecording() {
        return this.isRecording;
    }

    public final boolean isPreviewing() {
        return this.isPreviewing;
    }

    public final boolean isDetecting() {
        return this.isDetecting;
    }

    public final boolean isRecordEnabled() {
        return this.isRecordEnabled;
    }

    public final LocalDateTime getRecordStartTime() {
        return this.recordStartTime;
    }

    public final LocalDateTime getRecordStopTime() {
        return this.recordStopTime;
    }

    public final String getTimeElapsed() {
        return this.timeElapsed;
    }

    public final String getOutputURL() {
        return this.outputURL;
    }

    public final FusionAICameraHUDModel getHudModel() {
        return this.hudModel;
    }

    public final List<String> getSessionCapturedImageGuids() {
        return this.sessionCapturedImageGuids;
    }

    public final String getLastThumbnailImageGuid() {
        return this.lastThumbnailImageGuid;
    }

    public final byte[] getLastCapturedImageThumbnail() {
        return this.lastCapturedImageThumbnail;
    }

    public final String getLatestSessionCapturedImageGuid() {
        return this.latestSessionCapturedImageGuid;
    }

    public final boolean isRetakeMode() {
        return this.isRetakeMode;
    }

    public final String getRetakeLabelOverride() {
        return this.retakeLabelOverride;
    }

    public final boolean isModeSwitchVisible() {
        return this.isModeSwitchVisible;
    }

    public final boolean getDidAIModelLoadFail() {
        return this.didAIModelLoadFail;
    }

    public final boolean getAreDetectorEnginesReady() {
        return this.areDetectorEnginesReady;
    }

    public final PhotoClassificationResult getPendingDetectorPhotoClassification() {
        return this.pendingDetectorPhotoClassification;
    }

    /* JADX INFO: renamed from: getPlatformDataDetectionEngineRegistry$fusionai, reason: from getter */
    public final PlatformDataDetectionEngineRegistry getPlatformDataDetectionEngineRegistry() {
        return this.platformDataDetectionEngineRegistry;
    }

    public final void setPlatformDataDetectionEngineRegistry$fusionai(PlatformDataDetectionEngineRegistry platformDataDetectionEngineRegistry) {
        Intrinsics.checkNotNullParameter(platformDataDetectionEngineRegistry, "<set-?>");
        this.platformDataDetectionEngineRegistry = platformDataDetectionEngineRegistry;
    }

    public final String getRetakeDisplayLabel() {
        String displayLabel;
        AttachmentClassificationType classificationType;
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = this.hudModel.getActiveClassifiedPhotoCaptureItem();
        if (activeClassifiedPhotoCaptureItem == null || (classificationType = activeClassifiedPhotoCaptureItem.getClassificationType()) == null || (displayLabel = classificationType.getDisplayLabel()) == null) {
            displayLabel = "";
        }
        String str = this.retakeLabelOverride;
        if (str != null) {
            displayLabel = str;
        }
        String lowerCase = displayLabel.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final PhotoPredictionClassification detectorTriggerClassification(FusionAICameraHUDModel hudModel) {
        Intrinsics.checkNotNullParameter(hudModel, "hudModel");
        PhotoPredictionClassification[] photoPredictionClassificationArr = new PhotoPredictionClassification[4];
        PhotoClassificationResult photoClassificationResult = this.pendingDetectorPhotoClassification;
        Object obj = null;
        photoPredictionClassificationArr[0] = photoClassificationResult != null ? photoClassificationResult.getClassification() : null;
        photoPredictionClassificationArr[1] = hudModel.getDetectorHintClassification();
        photoPredictionClassificationArr[2] = hudModel.getLatestPredictionClassification();
        photoPredictionClassificationArr[3] = hudModel.getActivePredictionClassification();
        for (Object obj2 : CollectionsKt.listOf((Object[]) photoPredictionClassificationArr)) {
            PhotoPredictionClassification photoPredictionClassification = (PhotoPredictionClassification) obj2;
            if (photoPredictionClassification != null && !resolveDataDetectorClassifications(photoPredictionClassification, hudModel).isEmpty()) {
                obj = obj2;
                break;
            }
        }
        PhotoPredictionClassification photoPredictionClassification2 = (PhotoPredictionClassification) obj;
        return photoPredictionClassification2 == null ? hudModel.getActivePredictionClassification() : photoPredictionClassification2;
    }

    public final List<AttachmentClassificationType> resolveDataDetectorClassifications(PhotoPredictionClassification photoPredictionClassification, FusionAICameraHUDModel hudModel) {
        Intrinsics.checkNotNullParameter(hudModel, "hudModel");
        int i = WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            List<PhotoPredictionClassification> multiPrediction = photoPredictionClassification != null ? photoPredictionClassification.getMultiPrediction() : null;
            if (multiPrediction != null) {
                List<PhotoPredictionClassification> list = multiPrediction;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((PhotoPredictionClassification) it.next()).getAttachmentClassificationType());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (isDataDetectorClassification((AttachmentClassificationType) obj)) {
                        arrayList2.add(obj);
                    }
                }
                return arrayList2;
            }
            AttachmentClassificationType attachmentClassificationTypePreferredAIDetectorClassification = preferredAIDetectorClassification(photoPredictionClassification);
            return attachmentClassificationTypePreferredAIDetectorClassification != null ? CollectionsKt.listOf(attachmentClassificationTypePreferredAIDetectorClassification) : CollectionsKt.emptyList();
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return CollectionsKt.emptyList();
        }
        ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = hudModel.getActiveClassifiedPhotoCaptureItem();
        AttachmentClassificationType classificationType = activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getClassificationType() : null;
        if (isDataDetectorClassification(classificationType)) {
            List listListOfNotNull = CollectionsKt.listOfNotNull(classificationType);
            EnumEntries<DetectorKind> entries = DetectorKind.getEntries();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<DetectorKind> it2 = entries.iterator();
            while (it2.hasNext()) {
                arrayList3.add(it2.next().getAttachmentClassification());
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((AttachmentClassificationType) obj2) != classificationType) {
                    arrayList4.add(obj2);
                }
            }
            return CollectionsKt.plus((Collection) listListOfNotNull, (Iterable) arrayList4);
        }
        return CollectionsKt.emptyList();
    }

    private final boolean isDataDetectorClassification(AttachmentClassificationType classification) {
        if (classification == null) {
            return false;
        }
        EnumEntries<DetectorKind> entries = DetectorKind.getEntries();
        if ((entries instanceof Collection) && entries.isEmpty()) {
            return false;
        }
        Iterator<DetectorKind> it = entries.iterator();
        while (it.hasNext()) {
            if (it.next().getAttachmentClassification() == classification) {
                return true;
            }
        }
        return false;
    }

    private final AttachmentClassificationType preferredAIDetectorClassification(PhotoPredictionClassification prediction) {
        if (prediction == null) {
            return null;
        }
        AttachmentClassificationType attachmentClassificationType = prediction.getAttachmentClassificationType();
        if (isDataDetectorClassification(attachmentClassificationType)) {
            return attachmentClassificationType;
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        FusionAICameraModel fusionAICameraModel = (FusionAICameraModel) other;
        return this.isRecording == fusionAICameraModel.isRecording && this.isPreviewing == fusionAICameraModel.isPreviewing && this.isDetecting == fusionAICameraModel.isDetecting && this.isRecordEnabled == fusionAICameraModel.isRecordEnabled && this.isRetakeMode == fusionAICameraModel.isRetakeMode && Intrinsics.areEqual(this.retakeLabelOverride, fusionAICameraModel.retakeLabelOverride) && this.isModeSwitchVisible == fusionAICameraModel.isModeSwitchVisible && this.didAIModelLoadFail == fusionAICameraModel.didAIModelLoadFail && this.areDetectorEnginesReady == fusionAICameraModel.areDetectorEnginesReady && this.mode == fusionAICameraModel.mode && Intrinsics.areEqual(this.availableModes, fusionAICameraModel.availableModes) && Intrinsics.areEqual(this.missingPhotosText, fusionAICameraModel.missingPhotosText) && Intrinsics.areEqual(this.recordStartTime, fusionAICameraModel.recordStartTime) && Intrinsics.areEqual(this.recordStopTime, fusionAICameraModel.recordStopTime) && Intrinsics.areEqual(this.timeElapsed, fusionAICameraModel.timeElapsed) && Intrinsics.areEqual(this.outputURL, fusionAICameraModel.outputURL) && Intrinsics.areEqual(this.hudModel, fusionAICameraModel.hudModel) && Intrinsics.areEqual(this.sessionCapturedImageGuids, fusionAICameraModel.sessionCapturedImageGuids) && Intrinsics.areEqual(this.lastThumbnailImageGuid, fusionAICameraModel.lastThumbnailImageGuid) && Arrays.equals(this.lastCapturedImageThumbnail, fusionAICameraModel.lastCapturedImageThumbnail) && Intrinsics.areEqual(this.latestSessionCapturedImageGuid, fusionAICameraModel.latestSessionCapturedImageGuid) && Intrinsics.areEqual(this.pendingDetectorPhotoClassification, fusionAICameraModel.pendingDetectorPhotoClassification);
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.isRecording) * 31) + Boolean.hashCode(this.isPreviewing)) * 31) + Boolean.hashCode(this.isDetecting)) * 31) + Boolean.hashCode(this.isRecordEnabled)) * 31) + Boolean.hashCode(this.isRetakeMode)) * 31;
        String str = this.retakeLabelOverride;
        int iHashCode2 = (((((((((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isModeSwitchVisible)) * 31) + Boolean.hashCode(this.didAIModelLoadFail)) * 31) + Boolean.hashCode(this.areDetectorEnginesReady)) * 31) + this.mode.hashCode()) * 31) + this.availableModes.hashCode()) * 31) + this.missingPhotosText.hashCode()) * 31;
        LocalDateTime localDateTime = this.recordStartTime;
        int iHashCode3 = (iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31;
        LocalDateTime localDateTime2 = this.recordStopTime;
        int iHashCode4 = (iHashCode3 + (localDateTime2 != null ? localDateTime2.hashCode() : 0)) * 31;
        String str2 = this.timeElapsed;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.outputURL;
        int iHashCode6 = (((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.hudModel.hashCode()) * 31) + this.sessionCapturedImageGuids.hashCode()) * 31;
        String str4 = this.lastThumbnailImageGuid;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        byte[] bArr = this.lastCapturedImageThumbnail;
        int iHashCode8 = (iHashCode7 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str5 = this.latestSessionCapturedImageGuid;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        PhotoClassificationResult photoClassificationResult = this.pendingDetectorPhotoClassification;
        return iHashCode9 + (photoClassificationResult != null ? photoClassificationResult.hashCode() : 0);
    }
}
