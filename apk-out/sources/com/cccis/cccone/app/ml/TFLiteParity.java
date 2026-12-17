package com.cccis.cccone.app.ml;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.window.reflection.WindowExtensionsConstants;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;
import sdk.pendo.io.x6.j;

/* JADX INFO: compiled from: TFLiteParity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\bÁ\u0002\u0018\u00002\u00020\u0001:\u000bfghijklmnopB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0017\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b#J@\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u00192\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010%J\u0018\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020%2\u0006\u0010-\u001a\u00020%J\u001f\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0002\b2J\u001f\u00103\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u0002042\u0006\u00101\u001a\u000204H\u0000¢\u0006\u0002\b5J\u0010\u00106\u001a\u00020,2\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u000204H\u0002J\u0010\u0010;\u001a\u00020\f2\u0006\u0010:\u001a\u000204H\u0002J\u0010\u0010<\u001a\u0002082\u0006\u0010=\u001a\u00020\fH\u0002J\u0010\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0005H\u0002J?\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 2\u0006\u0010E\u001a\u00020\"2\u0006\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020IH\u0000¢\u0006\u0002\bJJ(\u0010K\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\f2\u0006\u0010M\u001a\u00020\u0005H\u0002J\u0010\u0010N\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0017H\u0002J\u0015\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u0005H\u0000¢\u0006\u0002\bQJ\u0018\u0010R\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0005H\u0002J\u001d\u0010T\u001a\u00020\"2\u0006\u0010P\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\"H\u0000¢\u0006\u0002\bVJ#\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020I\u0018\u00010X2\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\bYJ \u0010Z\u001a\u00020\f2\u0006\u0010[\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010?\u001a\u00020\u0005H\u0002J\u0010\u0010\\\u001a\u00020C2\u0006\u0010B\u001a\u00020CH\u0002J\b\u0010]\u001a\u000200H\u0002J%\u0010^\u001a\u0002002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"H\u0000¢\u0006\u0002\b_J%\u0010`\u001a\u0002002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010*\u001a\u000200H\u0000¢\u0006\u0002\baJ \u0010b\u001a\u00020\"2\u0006\u0010[\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00172\u0006\u0010!\u001a\u000200H\u0002J\u000e\u0010c\u001a\u0002082\u0006\u0010$\u001a\u00020%J\u0010\u0010d\u001a\u0004\u0018\u00010%2\u0006\u0010e\u001a\u000208R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006q"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity;", "", "<init>", "()V", "MAX_SAMPLES", "", "MAX_CHANNELS", "MIN_CHANNEL_ROWS", "TOP_PER_CHANNEL", "TOP_UNCHANNELLED", "MIN_IMAGE_EDGE", "ABS_SCALE_FLOOR", "", "MAX_NORMALIZED_ERROR", "MAX_NORMALIZED_RMSE", "GROSS_NORMALIZED_ERROR", "LOG_EPS", "MAX_LOG_DIFF", "MAX_MEAN_LOG_DIFF", "ARGMAX_MAX_COUNT", "ARGMAX_MIN_MARGIN", "SUPPORTED_INPUTS", "", "Lorg/tensorflow/lite/DataType;", "buildProbes", "Lcom/cccis/cccone/app/ml/TFLiteParity$Probes;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "probeSet", "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "buildProbesUnchecked", "imageShape", "Lcom/cccis/cccone/app/ml/TFLiteParity$ImageShape;", "shape", "", "imageShape$androidApp", "fingerprint", "Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "probes", "outputs", "", "probeCount", TypedValues.Custom.S_REFERENCE, "mismatch", "Lcom/cccis/cccone/app/ml/TFLiteParity$Mismatch;", "candidate", "compareSamples", "ref", "Lcom/cccis/cccone/app/ml/TFLiteParity$OutputSample;", "cand", "compareSamples$androidApp", "compare", "", "compare$androidApp", "moderate", "reason", "", "argMax", "values", "topMargin", "fmt", "value", "pattern", FirebaseAnalytics.Param.INDEX, "fillPhoto", "", "buffer", "Ljava/nio/ByteBuffer;", "dataType", "pixels", "normalizer", "Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "bgr", "", "fillPhoto$androidApp", "fillPattern", "scale", "inputIndex", "elementSize", "samplingStep", "count", "samplingStep$androidApp", "stridedCount", "step", "sampleIndices", "extras", "sampleIndices$androidApp", "channelLayout", "Lkotlin/Pair;", "channelLayout$androidApp", "readElement", Promotion.ACTION_VIEW, "readableView", "emptySample", "referenceSample", "referenceSample$androidApp", "candidateSample", "candidateSample$androidApp", "largestPerChannel", "encode", "decode", "text", "Fingerprint", "OutputSample", "Probes", "ProbeImageSource", "Normalizer", "Normalizers", "ProbeFrame", "ProbeSet", "ImageLayout", "ImageShape", "Mismatch", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteParity {
    private static final float ABS_SCALE_FLOOR = 0.05f;
    private static final int ARGMAX_MAX_COUNT = 64;
    private static final float ARGMAX_MIN_MARGIN = 0.2f;
    private static final float GROSS_NORMALIZED_ERROR = 0.5f;
    private static final float LOG_EPS = 1.0E-4f;
    private static final int MAX_CHANNELS = 64;
    private static final float MAX_LOG_DIFF = 1.0f;
    private static final float MAX_MEAN_LOG_DIFF = 0.35f;
    private static final float MAX_NORMALIZED_ERROR = 0.15f;
    private static final float MAX_NORMALIZED_RMSE = 0.05f;
    public static final int MAX_SAMPLES = 512;
    private static final int MIN_CHANNEL_ROWS = 1000;
    private static final int MIN_IMAGE_EDGE = 8;
    private static final int TOP_PER_CHANNEL = 4;
    private static final int TOP_UNCHANNELLED = 16;
    public static final TFLiteParity INSTANCE = new TFLiteParity();
    private static final Set<DataType> SUPPORTED_INPUTS = SetsKt.setOf((Object[]) new DataType[]{DataType.FLOAT32, DataType.UINT8, DataType.INT8});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$ImageLayout;", "", "<init>", "(Ljava/lang/String;I)V", "NHWC", "NCHW", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum ImageLayout {
        NHWC,
        NCHW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<ImageLayout> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "", "apply", "", "value", "", "channel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Normalizer {
        float apply(int value, int channel);
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeImageSource;", "", "pixels", "", "width", "", "height", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface ProbeImageSource {
        int[] pixels(int width, int height);
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DataType.values().length];
            try {
                iArr[DataType.FLOAT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DataType.UINT8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DataType.INT8.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DataType.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DataType.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DataType.BOOL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ImageLayout.values().length];
            try {
                iArr2[ImageLayout.NHWC.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageLayout.NCHW.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final boolean imageShape$channels(int i) {
        return i == 1 || i == 3;
    }

    private TFLiteParity() {
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "", "values", "", "Lcom/cccis/cccone/app/ml/TFLiteParity$OutputSample;", "<init>", "(Ljava/util/List;)V", "getValues", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Fingerprint {
        public static final int $stable = 8;
        private final List<List<OutputSample>> values;

        /* JADX WARN: Multi-variable type inference failed */
        public Fingerprint(List<? extends List<OutputSample>> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            this.values = values;
        }

        public final List<List<OutputSample>> getValues() {
            return this.values;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$OutputSample;", "", "count", "", "channels", "channelFirst", "", "extras", "", "values", "", "<init>", "(IIZ[I[F)V", "getCount", "()I", "getChannels", "getChannelFirst", "()Z", "getExtras", "()[I", "getValues", "()[F", "indices", "channelOf", FirebaseAnalytics.Param.INDEX, "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OutputSample {
        private final boolean channelFirst;
        private final int channels;
        private final int count;
        private final int[] extras;
        private final float[] values;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        public OutputSample(int i, int i2, boolean z, int[] extras, float[] values) {
            Intrinsics.checkNotNullParameter(extras, "extras");
            Intrinsics.checkNotNullParameter(values, "values");
            this.count = i;
            this.channels = i2;
            this.channelFirst = z;
            this.extras = extras;
            this.values = values;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final boolean getChannelFirst() {
            return this.channelFirst;
        }

        public final int[] getExtras() {
            return this.extras;
        }

        public final float[] getValues() {
            return this.values;
        }

        public final int[] indices() {
            return TFLiteParity.INSTANCE.sampleIndices$androidApp(this.count, this.extras);
        }

        public final int channelOf(int index) {
            int i = this.channels;
            if (i <= 1) {
                return 0;
            }
            return this.channelFirst ? index / (this.count / i) : index % i;
        }

        /* JADX INFO: compiled from: TFLiteParity.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$OutputSample$Companion;", "", "<init>", "()V", "plain", "Lcom/cccis/cccone/app/ml/TFLiteParity$OutputSample;", "values", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final OutputSample plain(float[] values) {
                Intrinsics.checkNotNullParameter(values, "values");
                return new OutputSample(values.length, 1, false, new int[0], values);
            }
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$Probes;", "", "inputs", "", "", "<init>", "(Ljava/util/List;)V", "getInputs", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Probes {
        public static final int $stable = 8;
        private final List<Object[]> inputs;

        public Probes(List<Object[]> inputs) {
            Intrinsics.checkNotNullParameter(inputs, "inputs");
            this.inputs = inputs;
        }

        public final List<Object[]> getInputs() {
            return this.inputs;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizers;", "", "<init>", "()V", "RAW_255", "Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "getRAW_255", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "UNIT", "getUNIT", "MINUS_ONE_TO_ONE", "getMINUS_ONE_TO_ONE", "IMAGENET_MEAN", "", "IMAGENET_STD", "IMAGENET", "getIMAGENET", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Normalizers {
        public static final Normalizers INSTANCE = new Normalizers();
        private static final Normalizer RAW_255 = new Normalizer() { // from class: com.cccis.cccone.app.ml.TFLiteParity$Normalizers$$ExternalSyntheticLambda0
            @Override // com.cccis.cccone.app.ml.TFLiteParity.Normalizer
            public final float apply(int i, int i2) {
                return TFLiteParity.Normalizers.RAW_255$lambda$0(i, i2);
            }
        };
        private static final Normalizer UNIT = new Normalizer() { // from class: com.cccis.cccone.app.ml.TFLiteParity$Normalizers$$ExternalSyntheticLambda1
            @Override // com.cccis.cccone.app.ml.TFLiteParity.Normalizer
            public final float apply(int i, int i2) {
                return TFLiteParity.Normalizers.UNIT$lambda$0(i, i2);
            }
        };
        private static final Normalizer MINUS_ONE_TO_ONE = new Normalizer() { // from class: com.cccis.cccone.app.ml.TFLiteParity$Normalizers$$ExternalSyntheticLambda2
            @Override // com.cccis.cccone.app.ml.TFLiteParity.Normalizer
            public final float apply(int i, int i2) {
                return TFLiteParity.Normalizers.MINUS_ONE_TO_ONE$lambda$0(i, i2);
            }
        };
        private static final float[] IMAGENET_MEAN = {0.485f, 0.456f, 0.406f};
        private static final float[] IMAGENET_STD = {0.229f, 0.224f, 0.225f};
        private static final Normalizer IMAGENET = new Normalizer() { // from class: com.cccis.cccone.app.ml.TFLiteParity$Normalizers$$ExternalSyntheticLambda3
            @Override // com.cccis.cccone.app.ml.TFLiteParity.Normalizer
            public final float apply(int i, int i2) {
                return TFLiteParity.Normalizers.IMAGENET$lambda$0(i, i2);
            }
        };
        public static final int $stable = 8;

        static final float MINUS_ONE_TO_ONE$lambda$0(int i, int i2) {
            return ((i / 255.0f) - 0.5f) / 0.5f;
        }

        static final float RAW_255$lambda$0(int i, int i2) {
            return i;
        }

        static final float UNIT$lambda$0(int i, int i2) {
            return i / 255.0f;
        }

        private Normalizers() {
        }

        public final Normalizer getRAW_255() {
            return RAW_255;
        }

        public final Normalizer getUNIT() {
            return UNIT;
        }

        public final Normalizer getMINUS_ONE_TO_ONE() {
            return MINUS_ONE_TO_ONE;
        }

        static final float IMAGENET$lambda$0(int i, int i2) {
            int i3 = i2 % 3;
            return ((i / 255.0f) - IMAGENET_MEAN[i3]) / IMAGENET_STD[i3];
        }

        public final Normalizer getIMAGENET() {
            return IMAGENET;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeFrame;", "", "normalizer", "Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "pixels", "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeImageSource;", "bgr", "", "<init>", "(Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeImageSource;Z)V", "getNormalizer", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Normalizer;", "getPixels", "()Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeImageSource;", "getBgr", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProbeFrame {
        public static final int $stable = 0;
        private final boolean bgr;
        private final Normalizer normalizer;
        private final ProbeImageSource pixels;

        public ProbeFrame(Normalizer normalizer, ProbeImageSource pixels, boolean z) {
            Intrinsics.checkNotNullParameter(normalizer, "normalizer");
            Intrinsics.checkNotNullParameter(pixels, "pixels");
            this.normalizer = normalizer;
            this.pixels = pixels;
            this.bgr = z;
        }

        public /* synthetic */ ProbeFrame(Normalizer normalizer, ProbeImageSource probeImageSource, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(normalizer, probeImageSource, (i & 4) != 0 ? false : z);
        }

        public final boolean getBgr() {
            return this.bgr;
        }

        public final Normalizer getNormalizer() {
            return this.normalizer;
        }

        public final ProbeImageSource getPixels() {
            return this.pixels;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "", "frames", "", "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeFrame;", "includeSynthetic", "", "<init>", "(Ljava/util/List;Z)V", "getFrames", "()Ljava/util/List;", "getIncludeSynthetic", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ProbeSet {
        public static final int $stable = 8;
        private final List<ProbeFrame> frames;
        private final boolean includeSynthetic;

        public ProbeSet(List<ProbeFrame> frames, boolean z) {
            Intrinsics.checkNotNullParameter(frames, "frames");
            this.frames = frames;
            this.includeSynthetic = z;
        }

        public final List<ProbeFrame> getFrames() {
            return this.frames;
        }

        public final boolean getIncludeSynthetic() {
            return this.includeSynthetic;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$ImageShape;", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/cccis/cccone/app/ml/TFLiteParity$ImageLayout;", "height", "", "width", "channels", "<init>", "(Lcom/cccis/cccone/app/ml/TFLiteParity$ImageLayout;III)V", "getLayout", "()Lcom/cccis/cccone/app/ml/TFLiteParity$ImageLayout;", "getHeight", "()I", "getWidth", "getChannels", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ImageShape {
        public static final int $stable = 0;
        private final int channels;
        private final int height;
        private final ImageLayout layout;
        private final int width;

        public ImageShape(ImageLayout layout, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.layout = layout;
            this.height = i;
            this.width = i2;
            this.channels = i3;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final int getHeight() {
            return this.height;
        }

        public final ImageLayout getLayout() {
            return this.layout;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    /* JADX INFO: compiled from: TFLiteParity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteParity$Mismatch;", "", "reason", "", "retryableInFullPrecision", "", "<init>", "(Ljava/lang/String;Z)V", "getReason", "()Ljava/lang/String;", "getRetryableInFullPrecision", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Mismatch {
        public static final int $stable = 0;
        private final String reason;
        private final boolean retryableInFullPrecision;

        public Mismatch(String reason, boolean z) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
            this.retryableInFullPrecision = z;
        }

        public final String getReason() {
            return this.reason;
        }

        public final boolean getRetryableInFullPrecision() {
            return this.retryableInFullPrecision;
        }
    }

    public final Probes buildProbes(Interpreter interpreter, ProbeSet probeSet) {
        Object objM12054constructorimpl;
        Intrinsics.checkNotNullParameter(interpreter, "interpreter");
        Intrinsics.checkNotNullParameter(probeSet, "probeSet");
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteParity tFLiteParity = this;
            objM12054constructorimpl = Result.m12054constructorimpl(buildProbesUnchecked(interpreter, probeSet));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        return (Probes) objM12054constructorimpl;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
    private final Probes buildProbesUnchecked(Interpreter interpreter, ProbeSet probeSet) {
        boolean z;
        ByteBuffer byteBuffer;
        int i = 0;
        IntRange intRangeUntil = RangesKt.until(0, interpreter.getInputTensorCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(interpreter.getInputTensor(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = arrayList;
        Object obj = null;
        if (!arrayList2.isEmpty()) {
            ArrayList<Tensor> arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    if (!SUPPORTED_INPUTS.contains(((Tensor) it2.next()).dataType())) {
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (Tensor tensor : arrayList3) {
                TFLiteParity tFLiteParity = INSTANCE;
                int[] iArrShape = tensor.shape();
                Intrinsics.checkNotNullExpressionValue(iArrShape, "shape(...)");
                ImageShape imageShapeImageShape$androidApp = tFLiteParity.imageShape$androidApp(iArrShape);
                if (imageShapeImageShape$androidApp != null) {
                    int height = imageShapeImageShape$androidApp.getHeight() * imageShapeImageShape$androidApp.getWidth() * imageShapeImageShape$androidApp.getChannels();
                    DataType dataType = tensor.dataType();
                    Intrinsics.checkNotNullExpressionValue(dataType, "dataType(...)");
                    if (height * tFLiteParity.elementSize(dataType) != tensor.numBytes()) {
                        imageShapeImageShape$androidApp = null;
                    }
                } else {
                    imageShapeImageShape$androidApp = null;
                }
                arrayList4.add(imageShapeImageShape$androidApp);
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = arrayList5;
            if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                Iterator it3 = arrayList6.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((ImageShape) it3.next()) != null) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (z && probeSet.getFrames().isEmpty()) {
                return null;
            }
            ArrayList arrayList7 = new ArrayList();
            if (z) {
                for (ProbeFrame probeFrame : probeSet.getFrames()) {
                    HashMap map = new HashMap();
                    int size = arrayList2.size();
                    Object[] objArr = new Object[size];
                    int i2 = i;
                    while (i2 < size) {
                        Tensor tensor2 = (Tensor) arrayList2.get(i2);
                        ImageShape imageShape = (ImageShape) arrayList5.get(i2);
                        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(tensor2.numBytes()).order(ByteOrder.nativeOrder());
                        if (imageShape != null) {
                            HashMap map2 = map;
                            Pair pair = TuplesKt.to(Integer.valueOf(imageShape.getHeight()), Integer.valueOf(imageShape.getWidth()));
                            Object objPixels = map2.get(pair);
                            if (objPixels == null) {
                                objPixels = probeFrame.getPixels().pixels(imageShape.getWidth(), imageShape.getHeight());
                                map2.put(pair, objPixels);
                            }
                            int[] iArr = (int[]) objPixels;
                            if (iArr == null) {
                                return obj;
                            }
                            TFLiteParity tFLiteParity2 = INSTANCE;
                            Intrinsics.checkNotNull(byteBufferOrder);
                            DataType dataType2 = tensor2.dataType();
                            Intrinsics.checkNotNullExpressionValue(dataType2, "dataType(...)");
                            tFLiteParity2.fillPhoto$androidApp(byteBufferOrder, dataType2, imageShape, iArr, probeFrame.getNormalizer(), probeFrame.getBgr());
                            byteBuffer = byteBufferOrder;
                        } else {
                            obj = obj;
                            byteBuffer = byteBufferOrder;
                            TFLiteParity tFLiteParity3 = INSTANCE;
                            Intrinsics.checkNotNull(byteBuffer);
                            DataType dataType3 = tensor2.dataType();
                            Intrinsics.checkNotNullExpressionValue(dataType3, "dataType(...)");
                            tFLiteParity3.fillPattern(byteBuffer, dataType3, 255.0f, i2);
                        }
                        byteBuffer.rewind();
                        objArr[i2] = byteBuffer;
                        i2++;
                        obj = obj;
                    }
                    arrayList7.add(objArr);
                    i = 0;
                }
            }
            if (probeSet.getIncludeSynthetic() || arrayList7.isEmpty()) {
                int size2 = arrayList2.size();
                Object[] objArr2 = new Object[size2];
                for (int i3 = 0; i3 < size2; i3++) {
                    Tensor tensor3 = (Tensor) arrayList2.get(i3);
                    ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(tensor3.numBytes()).order(ByteOrder.nativeOrder());
                    TFLiteParity tFLiteParity4 = INSTANCE;
                    Intrinsics.checkNotNull(byteBufferOrder2);
                    DataType dataType4 = tensor3.dataType();
                    Intrinsics.checkNotNullExpressionValue(dataType4, "dataType(...)");
                    tFLiteParity4.fillPattern(byteBufferOrder2, dataType4, 255.0f, i3);
                    byteBufferOrder2.rewind();
                    Unit unit = Unit.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(byteBufferOrder2, "also(...)");
                    objArr2[i3] = byteBufferOrder2;
                }
                arrayList7.add(objArr2);
            }
            return new Probes(arrayList7);
        }
        return null;
    }

    public final ImageShape imageShape$androidApp(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        if (shape.length != 4 || shape[0] != 1) {
            return null;
        }
        if (imageShape$channels(shape[3]) && shape[1] >= 8 && shape[2] >= 8) {
            return new ImageShape(ImageLayout.NHWC, shape[1], shape[2], shape[3]);
        }
        if (!imageShape$channels(shape[1]) || shape[2] < 8 || shape[3] < 8) {
            return null;
        }
        return new ImageShape(ImageLayout.NCHW, shape[2], shape[3], shape[1]);
    }

    public static /* synthetic */ Fingerprint fingerprint$default(TFLiteParity tFLiteParity, Interpreter interpreter, Probes probes, Map map, int i, Fingerprint fingerprint, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = Integer.MAX_VALUE;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            fingerprint = null;
        }
        return tFLiteParity.fingerprint(interpreter, probes, map, i3, fingerprint);
    }

    public final Fingerprint fingerprint(Interpreter interpreter, Probes probes, Map<Integer, ? extends Object> outputs, int probeCount, Fingerprint reference) {
        OutputSample outputSampleReferenceSample$androidApp;
        List<List<OutputSample>> values;
        List list;
        Interpreter interpreter2 = interpreter;
        Intrinsics.checkNotNullParameter(interpreter2, "interpreter");
        Intrinsics.checkNotNullParameter(probes, "probes");
        Intrinsics.checkNotNullParameter(outputs, "outputs");
        int i = 0;
        IntRange intRangeUntil = RangesKt.until(0, interpreter2.getOutputTensorCount());
        int i2 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(interpreter2.getOutputTensor(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Tensor) it2.next()).dataType());
        }
        ArrayList arrayList5 = arrayList4;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((Tensor) it3.next()).shape());
        }
        ArrayList arrayList7 = arrayList6;
        List listTake = CollectionsKt.take(probes.getInputs(), probeCount);
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        int i3 = 0;
        for (Object obj : listTake) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            for (int i5 = i; i5 < length; i5++) {
                Object obj2 = objArr[i5];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.nio.ByteBuffer");
                ((ByteBuffer) obj2).rewind();
            }
            for (Object obj3 : outputs.values()) {
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.nio.ByteBuffer");
                ((ByteBuffer) obj3).clear();
            }
            interpreter2.runForMultipleInputsOutputs(objArr, outputs);
            IntRange indices = CollectionsKt.getIndices(arrayList2);
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, i2));
            Iterator<Integer> it4 = indices.iterator();
            while (it4.hasNext()) {
                int iNextInt = ((IntIterator) it4).nextInt();
                Object value = MapsKt.getValue(outputs, Integer.valueOf(iNextInt));
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.nio.ByteBuffer");
                ByteBuffer byteBuffer = (ByteBuffer) value;
                OutputSample outputSample = (reference == null || (values = reference.getValues()) == null || (list = (List) CollectionsKt.getOrNull(values, i3)) == null) ? null : (OutputSample) CollectionsKt.getOrNull(list, iNextInt);
                if (outputSample != null) {
                    TFLiteParity tFLiteParity = INSTANCE;
                    Object obj4 = arrayList5.get(iNextInt);
                    Intrinsics.checkNotNullExpressionValue(obj4, "get(...)");
                    outputSampleReferenceSample$androidApp = tFLiteParity.candidateSample$androidApp(byteBuffer, (DataType) obj4, outputSample);
                } else {
                    TFLiteParity tFLiteParity2 = INSTANCE;
                    Object obj5 = arrayList5.get(iNextInt);
                    Intrinsics.checkNotNullExpressionValue(obj5, "get(...)");
                    Object obj6 = arrayList7.get(iNextInt);
                    Intrinsics.checkNotNullExpressionValue(obj6, "get(...)");
                    outputSampleReferenceSample$androidApp = tFLiteParity2.referenceSample$androidApp(byteBuffer, (DataType) obj5, (int[]) obj6);
                }
                arrayList9.add(outputSampleReferenceSample$androidApp);
            }
            arrayList8.add(arrayList9);
            interpreter2 = interpreter;
            i3 = i4;
            i = 0;
            i2 = 10;
        }
        return new Fingerprint(arrayList8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.StringBuilder] */
    public final Mismatch mismatch(Fingerprint reference, Fingerprint candidate) {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(candidate, "candidate");
        int iMin = Math.min(reference.getValues().size(), candidate.getValues().size());
        boolean z = false;
        if (iMin == 0) {
            return new Mismatch("no probes", false);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        int i = 0;
        while (i < iMin) {
            List<OutputSample> list = reference.getValues().get(i);
            List<OutputSample> list2 = candidate.getValues().get(i);
            if (list.size() != list2.size()) {
                mismatch$record(objectRef, booleanRef, "probe " + i + ": output count " + list.size() + " vs " + list2.size(), z);
            } else {
                int size = list.size();
                for (?? r10 = z; r10 < size; r10++) {
                    Mismatch mismatchCompareSamples$androidApp = compareSamples$androidApp(list.get(r10), list2.get(r10));
                    if (mismatchCompareSamples$androidApp != null) {
                        mismatch$record(objectRef, booleanRef, "probe " + i + " output " + r10 + ": " + mismatchCompareSamples$androidApp.getReason(), mismatchCompareSamples$androidApp.getRetryableInFullPrecision());
                    }
                }
            }
            i++;
            z = false;
        }
        String str = (String) objectRef.element;
        if (str != null) {
            return new Mismatch(str, booleanRef.element);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void mismatch$record(Ref.ObjectRef<String> objectRef, Ref.BooleanRef booleanRef, String str, boolean z) {
        if (objectRef.element == null) {
            objectRef.element = str;
        }
        if (z) {
            return;
        }
        booleanRef.element = false;
    }

    public final Mismatch compareSamples$androidApp(OutputSample ref, OutputSample cand) {
        Mismatch mismatchCompare$androidApp;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(cand, "cand");
        if (ref.getCount() != cand.getCount() || ref.getValues().length != cand.getValues().length) {
            return new Mismatch("size " + ref.getValues().length + " vs " + cand.getValues().length, false);
        }
        if (ref.getValues().length == 0) {
            return null;
        }
        boolean z = true;
        if (ref.getChannels() <= 1) {
            return compare$androidApp(ref.getValues(), cand.getValues());
        }
        int[] iArrIndices = ref.indices();
        int channels = ref.getChannels();
        ArrayList[] arrayListArr = new ArrayList[channels];
        for (int i = 0; i < channels; i++) {
            arrayListArr[i] = new ArrayList();
        }
        int channels2 = ref.getChannels();
        ArrayList[] arrayListArr2 = new ArrayList[channels2];
        for (int i2 = 0; i2 < channels2; i2++) {
            arrayListArr2[i2] = new ArrayList();
        }
        int length = iArrIndices.length;
        for (int i3 = 0; i3 < length; i3++) {
            int iChannelOf = ref.channelOf(iArrIndices[i3]);
            arrayListArr[iChannelOf].add(Float.valueOf(ref.getValues()[i3]));
            arrayListArr2[iChannelOf].add(Float.valueOf(cand.getValues()[i3]));
        }
        int channels3 = ref.getChannels();
        String str = null;
        for (int i4 = 0; i4 < channels3; i4++) {
            if (!arrayListArr[i4].isEmpty() && (mismatchCompare$androidApp = compare$androidApp(CollectionsKt.toFloatArray(arrayListArr[i4]), CollectionsKt.toFloatArray(arrayListArr2[i4]))) != null) {
                if (str == null) {
                    str = "channel " + i4 + ": " + mismatchCompare$androidApp.getReason();
                }
                if (!mismatchCompare$androidApp.getRetryableInFullPrecision()) {
                    z = false;
                }
            }
        }
        if (str != null) {
            return new Mismatch(str, z);
        }
        return null;
    }

    public final Mismatch compare$androidApp(float[] ref, float[] cand) {
        float f;
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(cand, "cand");
        if (ref.length != cand.length) {
            return new Mismatch("size " + ref.length + " vs " + cand.length, false);
        }
        Mismatch mismatch = null;
        if (ref.length == 0) {
            return null;
        }
        boolean z = ref.length >= 2;
        int length = ref.length;
        float f2 = Float.POSITIVE_INFINITY;
        float f3 = Float.NEGATIVE_INFINITY;
        int i = 0;
        int i2 = 0;
        while (true) {
            float f4 = 1.0f;
            float f5 = Float.MAX_VALUE;
            if (i >= length) {
                Mismatch mismatch2 = mismatch;
                if (i2 == 0) {
                    return mismatch2;
                }
                float fMax = Math.max(f3 - f2, 0.05f);
                int length2 = ref.length;
                double d = 0.0d;
                int i3 = 0;
                double d2 = 0.0d;
                float f6 = 0.0f;
                float f7 = 0.0f;
                while (i3 < length2) {
                    if (Math.abs(ref[i3]) <= f5) {
                        float fAbs = Math.abs(cand[i3] - ref[i3]);
                        if (fAbs > f7) {
                            f7 = fAbs;
                        }
                        f = f4;
                        double d3 = fAbs;
                        d += d3 * d3;
                        if (z) {
                            float fAbs2 = Math.abs(((float) Math.log(Math.max(cand[i3], 0.0f) + 1.0E-4f)) - ((float) Math.log(ref[i3] + 1.0E-4f)));
                            if (fAbs2 > f6) {
                                f6 = fAbs2;
                            }
                            d2 += (double) fAbs2;
                        }
                    } else {
                        f = f4;
                    }
                    i3++;
                    f4 = f;
                    f5 = Float.MAX_VALUE;
                }
                float f8 = f4;
                float f9 = f7 / fMax;
                if (f9 > MAX_NORMALIZED_ERROR) {
                    return new Mismatch("max error " + fmt(f9) + " of range", f9 <= 0.5f);
                }
                double d4 = i2;
                float fSqrt = (float) (Math.sqrt(d / d4) / ((double) fMax));
                if (fSqrt > 0.05f) {
                    return moderate("rmse " + fmt(fSqrt) + " of range");
                }
                if (z) {
                    if (f6 > f8) {
                        return moderate("log-probability diff " + fmt(f6));
                    }
                    float f10 = (float) (d2 / d4);
                    if (f10 > MAX_MEAN_LOG_DIFF) {
                        return moderate("mean log-probability diff " + fmt(f10));
                    }
                    if (ref.length <= 64 && topMargin(ref) >= 0.2f && argMax(ref) != argMax(cand)) {
                        return moderate("top class " + argMax(ref) + " vs " + argMax(cand));
                    }
                }
                return mismatch2;
            }
            Mismatch mismatch3 = mismatch;
            float f11 = ref[i];
            if (Math.abs(f11) > Float.MAX_VALUE) {
                return new Mismatch("non-finite reference value at " + i, false);
            }
            if (Math.abs(cand[i]) > Float.MAX_VALUE) {
                return new Mismatch("non-finite value at " + i + " (reference " + f11 + ")", true);
            }
            i2++;
            if (f11 < f2) {
                f2 = f11;
            }
            if (f11 > f3) {
                f3 = f11;
            }
            if (f11 < 0.0f || f11 > 1.0f) {
                z = false;
            }
            i++;
            mismatch = mismatch3;
        }
    }

    private final Mismatch moderate(String reason) {
        return new Mismatch(reason, true);
    }

    private final int argMax(float[] values) {
        int length = values.length;
        int i = 0;
        for (int i2 = 1; i2 < length; i2++) {
            if (values[i2] > values[i]) {
                i = i2;
            }
        }
        return i;
    }

    private final float topMargin(float[] values) {
        float f = Float.NEGATIVE_INFINITY;
        float f2 = Float.NEGATIVE_INFINITY;
        for (float f3 : values) {
            if (f3 > f) {
                f2 = f;
                f = f3;
            } else if (f3 > f2) {
                f2 = f3;
            }
        }
        return f - f2;
    }

    private final String fmt(float value) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(value)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final float pattern(int index) {
        float f = index;
        return RangesKt.coerceIn((((float) Math.sin(7.0E-4f * f)) * 0.3f) + 0.5f + (((float) Math.sin(f * 0.011f)) * MAX_NORMALIZED_ERROR) + (((((((index * 1103515245) + 12345) >>> 16) & 32767) / 32767.0f) - 0.5f) * 0.2f), 0.0f, 1.0f);
    }

    public static /* synthetic */ void fillPhoto$androidApp$default(TFLiteParity tFLiteParity, ByteBuffer byteBuffer, DataType dataType, ImageShape imageShape, int[] iArr, Normalizer normalizer, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        tFLiteParity.fillPhoto$androidApp(byteBuffer, dataType, imageShape, iArr, normalizer, z);
    }

    private static final int fillPhoto$channelValue(int[] iArr, ImageShape imageShape, boolean z, int i, int i2, int i3) {
        int i4 = iArr[(i2 * imageShape.getWidth()) + i];
        int i5 = (i4 >> 16) & 255;
        int i6 = (i4 >> 8) & 255;
        int i7 = i4 & 255;
        if (imageShape.getChannels() == 1) {
            return (int) ((i5 * 0.299f) + (i6 * 0.587f) + (i7 * 0.114f) + 0.5f);
        }
        if (z) {
            i3 = 2 - i3;
        }
        if (i3 != 0) {
            return i3 != 1 ? i7 : i6;
        }
        return i5;
    }

    private static final void fillPhoto$put(DataType dataType, ByteBuffer byteBuffer, Normalizer normalizer, int i, int i2) {
        int i3 = WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
        if (i3 == 1) {
            byteBuffer.putFloat(normalizer.apply(i, i2));
            return;
        }
        if (i3 == 2) {
            byteBuffer.put((byte) i);
        } else if (i3 == 3) {
            byteBuffer.put((byte) (i - 128));
        } else {
            throw new IllegalStateException(("unsupported probe input type " + dataType).toString());
        }
    }

    public final void fillPhoto$androidApp(ByteBuffer buffer, DataType dataType, ImageShape shape, int[] pixels, Normalizer normalizer, boolean bgr) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(shape, "shape");
        int[] pixels2 = pixels;
        Intrinsics.checkNotNullParameter(pixels2, "pixels");
        Intrinsics.checkNotNullParameter(normalizer, "normalizer");
        int i = WhenMappings.$EnumSwitchMapping$1[shape.getLayout().ordinal()];
        if (i == 1) {
            int height = shape.getHeight();
            for (int i2 = 0; i2 < height; i2++) {
                int width = shape.getWidth();
                for (int i3 = 0; i3 < width; i3++) {
                    int channels = shape.getChannels();
                    for (int i4 = 0; i4 < channels; i4++) {
                        fillPhoto$put(dataType, buffer, normalizer, fillPhoto$channelValue(pixels, shape, bgr, i3, i2, i4), i4);
                    }
                }
            }
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int channels2 = shape.getChannels();
        int i5 = 0;
        while (i5 < channels2) {
            int height2 = shape.getHeight();
            int i6 = 0;
            while (i6 < height2) {
                int width2 = shape.getWidth();
                int i7 = 0;
                while (i7 < width2) {
                    fillPhoto$put(dataType, buffer, normalizer, fillPhoto$channelValue(pixels2, shape, bgr, i7, i6, i5), i5);
                    i7++;
                    pixels2 = pixels;
                }
                i6++;
                pixels2 = pixels;
            }
            i5++;
            pixels2 = pixels;
        }
    }

    private final void fillPattern(ByteBuffer buffer, DataType dataType, float scale, int inputIndex) {
        int i = inputIndex * 7919;
        int iCapacity = buffer.capacity();
        int i2 = WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            int i4 = iCapacity / 4;
            while (i3 < i4) {
                buffer.putFloat(pattern(i3 + i) * scale);
                i3++;
            }
            return;
        }
        if (i2 == 2) {
            while (i3 < iCapacity) {
                buffer.put((byte) (pattern(i3 + i) * 255.0f));
                i3++;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unsupported probe input type " + dataType).toString());
            }
            while (i3 < iCapacity) {
                buffer.put((byte) ((pattern(i3 + i) * 255.0f) - 128.0f));
                i3++;
            }
        }
    }

    private final int elementSize(DataType dataType) {
        switch (WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()]) {
            case 1:
            case 4:
                return 4;
            case 2:
            case 3:
            case 6:
                return 1;
            case 5:
                return 8;
            default:
                return 0;
        }
    }

    public final int samplingStep$androidApp(int count) {
        if (count <= 512) {
            return 1;
        }
        int i = (count + FrameMetricsAggregator.EVERY_DURATION) / 512;
        while (true) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0 && i % 7 != 0) {
                return i;
            }
            i++;
        }
    }

    private final int stridedCount(int count, int step) {
        if (count == 0) {
            return 0;
        }
        return step == 1 ? Math.min(count, 512) : Math.min(512, ((count - 1) / step) + 1);
    }

    public final int[] sampleIndices$androidApp(int count, int[] extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        int iSamplingStep$androidApp = samplingStep$androidApp(count);
        int iStridedCount = stridedCount(count, iSamplingStep$androidApp);
        int length = extras.length + iStridedCount;
        int[] iArr = new int[length];
        int i = 0;
        while (i < length) {
            iArr[i] = i < iStridedCount ? i * iSamplingStep$androidApp : extras[i - iStridedCount];
            i++;
        }
        return iArr;
    }

    public final Pair<Integer, Boolean> channelLayout$androidApp(int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        List<Integer> list = (shape.length < 2 || shape[0] != 1) ? ArraysKt.toList(shape) : ArraysKt.drop(shape, 1);
        if (list.size() < 2) {
            return null;
        }
        int iIntValue = ((Number) CollectionsKt.last((List) list)).intValue();
        if (2 <= iIntValue && iIntValue < 65 && channelLayout$product(CollectionsKt.dropLast(list, 1)) >= 1000) {
            return TuplesKt.to(Integer.valueOf(iIntValue), false);
        }
        int iIntValue2 = ((Number) CollectionsKt.first((List) list)).intValue();
        if (2 > iIntValue2 || iIntValue2 >= 65 || channelLayout$product(CollectionsKt.drop(list, 1)) < 1000) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue2), true);
    }

    private static final long channelLayout$product(List<Integer> list) {
        Iterator<T> it = list.iterator();
        long jIntValue = 1;
        while (it.hasNext()) {
            jIntValue *= (long) ((Number) it.next()).intValue();
        }
        return jIntValue;
    }

    private final float readElement(ByteBuffer view, DataType dataType, int index) {
        int iElementSize = index * elementSize(dataType);
        int i = WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
        if (i == 1) {
            return view.getFloat(iElementSize);
        }
        if (i == 2) {
            return view.get(iElementSize) & 255;
        }
        if (i == 4) {
            return view.getInt(iElementSize);
        }
        if (i == 5) {
            return view.getLong(iElementSize);
        }
        return view.get(iElementSize);
    }

    private final ByteBuffer readableView(ByteBuffer buffer) {
        ByteBuffer byteBufferOrder = buffer.duplicate().order(ByteOrder.nativeOrder());
        byteBufferOrder.clear();
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "also(...)");
        return byteBufferOrder;
    }

    private final OutputSample emptySample() {
        return new OutputSample(0, 1, false, new int[0], new float[0]);
    }

    public final OutputSample referenceSample$androidApp(ByteBuffer buffer, DataType dataType, int[] shape) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(shape, "shape");
        int iElementSize = elementSize(dataType);
        if (iElementSize == 0) {
            return emptySample();
        }
        ByteBuffer byteBuffer = readableView(buffer);
        int iCapacity = byteBuffer.capacity() / iElementSize;
        if (iCapacity == 0) {
            return emptySample();
        }
        Pair<Integer, Boolean> pairChannelLayout$androidApp = channelLayout$androidApp(shape);
        if (pairChannelLayout$androidApp == null || iCapacity % pairChannelLayout$androidApp.getFirst().intValue() != 0) {
            pairChannelLayout$androidApp = null;
        }
        int iIntValue = pairChannelLayout$androidApp != null ? pairChannelLayout$androidApp.getFirst().intValue() : 1;
        boolean zBooleanValue = pairChannelLayout$androidApp != null ? pairChannelLayout$androidApp.getSecond().booleanValue() : false;
        int[] iArrLargestPerChannel = iCapacity > 512 ? largestPerChannel(byteBuffer, dataType, new OutputSample(iCapacity, iIntValue, zBooleanValue, new int[0], new float[0])) : new int[0];
        int[] iArrSampleIndices$androidApp = sampleIndices$androidApp(iCapacity, iArrLargestPerChannel);
        int length = iArrSampleIndices$androidApp.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = INSTANCE.readElement(byteBuffer, dataType, iArrSampleIndices$androidApp[i]);
        }
        return new OutputSample(iCapacity, iIntValue, zBooleanValue, iArrLargestPerChannel, fArr);
    }

    public final OutputSample candidateSample$androidApp(ByteBuffer buffer, DataType dataType, OutputSample reference) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(reference, "reference");
        int iElementSize = elementSize(dataType);
        ByteBuffer byteBuffer = readableView(buffer);
        if (iElementSize == 0 || byteBuffer.capacity() / iElementSize != reference.getCount()) {
            return emptySample();
        }
        int[] iArrIndices = reference.indices();
        int count = reference.getCount();
        int channels = reference.getChannels();
        boolean channelFirst = reference.getChannelFirst();
        int[] extras = reference.getExtras();
        int length = iArrIndices.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            fArr[i] = INSTANCE.readElement(byteBuffer, dataType, iArrIndices[i]);
        }
        return new OutputSample(count, channels, channelFirst, extras, fArr);
    }

    private final int[] largestPerChannel(ByteBuffer view, DataType dataType, OutputSample shape) {
        int iMax = Math.max(1, shape.getChannels());
        int i = iMax == 1 ? 16 : 4;
        int i2 = iMax * i;
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = -1;
        }
        float[] fArr = new float[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            fArr[i4] = Float.NEGATIVE_INFINITY;
        }
        int count = shape.getCount();
        for (int i5 = 0; i5 < count; i5++) {
            float element = readElement(view, dataType, i5);
            if (Math.abs(element) <= Float.MAX_VALUE) {
                int iChannelOf = shape.channelOf(i5) * i;
                int i6 = iChannelOf + i;
                for (int i7 = iChannelOf + 1; i7 < i6; i7++) {
                    if (fArr[i7] < fArr[iChannelOf]) {
                        iChannelOf = i7;
                    }
                }
                if (element > fArr[iChannelOf]) {
                    fArr[iChannelOf] = element;
                    iArr[iChannelOf] = i5;
                }
            }
        }
        int iSamplingStep$androidApp = samplingStep$androidApp(shape.getCount());
        int iStridedCount = stridedCount(shape.getCount(), iSamplingStep$androidApp);
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = iArr[i8];
            if (i9 >= 0 && (i9 % iSamplingStep$androidApp != 0 || i9 / iSamplingStep$androidApp >= iStridedCount)) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        return CollectionsKt.toIntArray(CollectionsKt.sorted(CollectionsKt.distinct(arrayList)));
    }

    public final String encode(Fingerprint fingerprint) {
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        return CollectionsKt.joinToString$default(fingerprint.getValues(), ";", null, null, 0, null, new Function1() { // from class: com.cccis.cccone.app.ml.TFLiteParity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TFLiteParity.encode$lambda$0((List) obj);
            }
        }, 30, null);
    }

    static final CharSequence encode$lambda$0(List probe) {
        Intrinsics.checkNotNullParameter(probe, "probe");
        return CollectionsKt.joinToString$default(probe, j.NEW_DELIMITER, null, null, 0, null, new Function1() { // from class: com.cccis.cccone.app.ml.TFLiteParity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TFLiteParity.encode$lambda$0$0((TFLiteParity.OutputSample) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence encode$lambda$0$0(OutputSample sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        StringBuilder sb = new StringBuilder(sample.getExtras().length * 8);
        for (int i : sample.getExtras()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        StringBuilder sb2 = new StringBuilder(sample.getValues().length * 8);
        for (float f : sample.getValues()) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%08x", Arrays.copyOf(new Object[]{Integer.valueOf(Float.floatToRawIntBits(f))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb2.append(str2);
        }
        return sample.getCount() + ServerSentEventKt.COLON + sample.getChannels() + ServerSentEventKt.COLON + (sample.getChannelFirst() ? 'F' : 'L') + ServerSentEventKt.COLON + ((Object) sb) + ServerSentEventKt.COLON + ((Object) sb2);
    }

    public final Fingerprint decode(String text) {
        Object objM12054constructorimpl;
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteParity tFLiteParity = this;
            if (text.length() == 0) {
                return null;
            }
            int i = 1;
            int i2 = 0;
            List<String> listSplit$default = StringsKt.split$default((CharSequence) text, new char[]{';'}, false, 0, 6, (Object) null);
            int i3 = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            for (String str : listSplit$default) {
                char[] cArr = new char[i];
                cArr[i2] = '|';
                List<String> listSplit$default2 = StringsKt.split$default((CharSequence) str, cArr, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, i3));
                for (String str2 : listSplit$default2) {
                    char[] cArr2 = new char[i];
                    cArr2[i2] = AbstractJsonLexerKt.COLON;
                    List listSplit$default3 = StringsKt.split$default((CharSequence) str2, cArr2, false, 0, 6, (Object) null);
                    if (listSplit$default3.size() == 5) {
                        int i4 = 3;
                        if (((String) listSplit$default3.get(3)).length() % 8 == 0) {
                            int i5 = 4;
                            if (((String) listSplit$default3.get(4)).length() % 8 == 0) {
                                int i6 = Integer.parseInt((String) listSplit$default3.get(i2));
                                int i7 = Integer.parseInt((String) listSplit$default3.get(i));
                                boolean zAreEqual = Intrinsics.areEqual(listSplit$default3.get(2), "F");
                                int length = ((String) listSplit$default3.get(3)).length() / 8;
                                int[] iArr = new int[length];
                                int i8 = i2;
                                while (i8 < length) {
                                    int i9 = i8 * 8;
                                    String strSubstring = ((String) listSplit$default3.get(i4)).substring(i9, i9 + 8);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    iArr[i8] = (int) Long.parseLong(strSubstring, CharsKt.checkRadix(16));
                                    i8++;
                                    i4 = 3;
                                }
                                int length2 = ((String) listSplit$default3.get(4)).length() / 8;
                                float[] fArr = new float[length2];
                                int i10 = 0;
                                while (i10 < length2) {
                                    FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                                    int i11 = i10 * 8;
                                    String strSubstring2 = ((String) listSplit$default3.get(i5)).substring(i11, i11 + 8);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    fArr[i10] = Float.intBitsToFloat((int) Long.parseLong(strSubstring2, CharsKt.checkRadix(16)));
                                    i10++;
                                    i5 = 4;
                                }
                                arrayList2.add(new OutputSample(i6, i7, zAreEqual, iArr, fArr));
                                i = 1;
                                i2 = 0;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                arrayList.add(arrayList2);
                i = 1;
                i2 = 0;
                i3 = 10;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(new Fingerprint(arrayList));
            return (Fingerprint) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
    }
}
