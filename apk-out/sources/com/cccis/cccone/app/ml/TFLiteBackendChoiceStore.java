package com.cccis.cccone.app.ml;

import android.content.Context;
import android.os.Build;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Properties;
import java.util.zip.CRC32;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TFLiteBackendChoiceStore.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002!\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J \u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000bJ\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J:\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005J\n\u0010 \u001a\u0004\u0018\u00010\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteBackendChoiceStore;", "", "<init>", "()V", "DIR_NAME", "", "DAY_MS", "", "MAX_AGE_DELEGATE_MS", "MAX_AGE_CPU_MS", "CRC_WINDOW", "", "modelCrc", "modelBuffer", "Ljava/nio/ByteBuffer;", "skip", "", "key", "reason", "load", "Lcom/cccis/cccone/app/ml/TFLiteBackendChoiceStore$SavedChoice;", "numThreads", "deleteStale", "file", "Ljava/io/File;", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "winnerMedianMs", "parity", "Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "clear", "dir", "SavedChoice", "Parsed", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteBackendChoiceStore {
    public static final int $stable = 0;
    private static final int CRC_WINDOW = 65536;
    private static final long DAY_MS = 86400000;
    private static final String DIR_NAME = "tflite_backend_choice";
    public static final TFLiteBackendChoiceStore INSTANCE = new TFLiteBackendChoiceStore();
    private static final long MAX_AGE_CPU_MS = 259200000;
    private static final long MAX_AGE_DELEGATE_MS = 1209600000;

    private TFLiteBackendChoiceStore() {
    }

    /* JADX INFO: compiled from: TFLiteBackendChoiceStore.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteBackendChoiceStore$SavedChoice;", "", "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "winnerMedianMs", "", "parity", "Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "<init>", "(Lcom/cccis/cccone/app/ml/ComputeUnit;JLcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;)V", "getBackend", "()Lcom/cccis/cccone/app/ml/ComputeUnit;", "getWinnerMedianMs", "()J", "getParity", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SavedChoice {
        public static final int $stable = 8;
        private final ComputeUnit backend;
        private final TFLiteParity.Fingerprint parity;
        private final long winnerMedianMs;

        public SavedChoice(ComputeUnit backend, long j, TFLiteParity.Fingerprint fingerprint) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            this.backend = backend;
            this.winnerMedianMs = j;
            this.parity = fingerprint;
        }

        public /* synthetic */ SavedChoice(ComputeUnit computeUnit, long j, TFLiteParity.Fingerprint fingerprint, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(computeUnit, j, (i & 4) != 0 ? null : fingerprint);
        }

        public final ComputeUnit getBackend() {
            return this.backend;
        }

        public final TFLiteParity.Fingerprint getParity() {
            return this.parity;
        }

        public final long getWinnerMedianMs() {
            return this.winnerMedianMs;
        }
    }

    public final long modelCrc(ByteBuffer modelBuffer) {
        Object objM12054constructorimpl;
        Intrinsics.checkNotNullParameter(modelBuffer, "modelBuffer");
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteBackendChoiceStore tFLiteBackendChoiceStore = this;
            ByteBuffer byteBufferDuplicate = modelBuffer.duplicate();
            int iCapacity = byteBufferDuplicate.capacity();
            CRC32 crc32 = new CRC32();
            if (iCapacity <= 131072) {
                byteBufferDuplicate.clear();
                crc32.update(byteBufferDuplicate);
            } else {
                byteBufferDuplicate.clear();
                byteBufferDuplicate.limit(65536);
                crc32.update(byteBufferDuplicate);
                byteBufferDuplicate.clear();
                byteBufferDuplicate.position(iCapacity - 65536);
                crc32.update(byteBufferDuplicate);
            }
            objM12054constructorimpl = Result.m12054constructorimpl(Long.valueOf(crc32.getValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = -1L;
        }
        return ((Number) objM12054constructorimpl).longValue();
    }

    private final void skip(String key, String reason) {
        TracerKt.getTracerX().traceInfo("TFLite saved choice not used for " + key + ": " + reason);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c3 A[Catch: all -> 0x02b2, TRY_ENTER, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d3 A[Catch: all -> 0x02b2, TRY_LEAVE, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd A[Catch: all -> 0x02b2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec A[Catch: all -> 0x02b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01f6 A[Catch: all -> 0x02b0, TRY_ENTER, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01fe A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0208 A[Catch: all -> 0x02b0, TRY_ENTER, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:123:0x020e A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0233 A[Catch: all -> 0x02b0, TRY_ENTER, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0242 A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:131:0x024c A[Catch: all -> 0x02b0, TRY_ENTER, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0254  */
    /* JADX WARN: Code duplicated, block: B:134:0x0258  */
    /* JADX WARN: Code duplicated, block: B:137:0x025f A[Catch: all -> 0x02b0, TRY_LEAVE, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0285 A[Catch: all -> 0x02b0, TRY_ENTER, TryCatch #0 {all -> 0x02b0, blocks: (B:113:0x01ec, B:116:0x01f6, B:118:0x01fe, B:121:0x0208, B:123:0x020e, B:126:0x0233, B:128:0x0242, B:131:0x024c, B:137:0x025f, B:140:0x0285, B:142:0x028d, B:144:0x0293, B:147:0x029d), top: B:163:0x01ea }] */
    /* JADX WARN: Code duplicated, block: B:89:0x019d A[Catch: all -> 0x02b2, TRY_LEAVE, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01a2 A[Catch: all -> 0x02b2, TRY_ENTER, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01aa A[Catch: all -> 0x02b2, TRY_LEAVE, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01b1 A[Catch: all -> 0x02b2, TRY_ENTER, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b9 A[Catch: all -> 0x02b2, TRY_LEAVE, TryCatch #4 {all -> 0x02b2, blocks: (B:6:0x001d, B:8:0x0023, B:11:0x002a, B:13:0x004c, B:16:0x0053, B:18:0x005f, B:89:0x019d, B:92:0x01a2, B:94:0x01aa, B:97:0x01b1, B:99:0x01b9, B:102:0x01c3, B:105:0x01cd, B:107:0x01d3, B:110:0x01dd, B:87:0x0171), top: B:170:0x001d }] */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x020e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x025f, please report this as an issue */
    public final synchronized SavedChoice load(String key, ByteBuffer modelBuffer, int numThreads) {
        SavedChoice savedChoice;
        long j;
        Parsed parsed;
        long jModelCrc;
        String fingerprint;
        String str;
        long jCurrentTimeMillis;
        long j2;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Integer intOrNull;
        Long longOrNull4;
        Long longOrNull5;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelBuffer, "modelBuffer");
        try {
            File fileDir = dir();
            if (fileDir == null) {
                skip(key, "no app context");
                return null;
            }
            File file = new File(fileDir, DelegateCrashGuard.INSTANCE.sanitize$androidApp(key) + ".choice");
            if (!file.exists()) {
                skip(key, "no saved choice file");
                return null;
            }
            long jCurrentVersionCode$androidApp = DelegateCrashGuard.INSTANCE.currentVersionCode$androidApp();
            if (jCurrentVersionCode$androidApp == -1) {
                skip(key, "app version code unavailable");
                return null;
            }
            try {
                try {
                    Properties properties = new Properties();
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        j = -1;
                        try {
                            properties.load(fileInputStream);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileInputStream, null);
                            String property = properties.getProperty("backend");
                            if (property == null) {
                                throw new IllegalArgumentException("backend missing");
                            }
                            ComputeUnit computeUnitValueOf = ComputeUnit.valueOf(property);
                            String property2 = properties.getProperty("appVersionCode");
                            if (property2 == null || (longOrNull = StringsKt.toLongOrNull(property2)) == null) {
                                throw new IllegalArgumentException("appVersionCode");
                            }
                            long jLongValue = longOrNull.longValue();
                            String property3 = properties.getProperty("fingerprint");
                            if (property3 == null) {
                                throw new IllegalArgumentException("fingerprint missing");
                            }
                            String property4 = properties.getProperty("modelBytes");
                            if (property4 == null || (longOrNull2 = StringsKt.toLongOrNull(property4)) == null) {
                                throw new IllegalArgumentException("modelBytes");
                            }
                            long jLongValue2 = longOrNull2.longValue();
                            String property5 = properties.getProperty("modelCrc");
                            if (property5 == null || (longOrNull3 = StringsKt.toLongOrNull(property5)) == null) {
                                throw new IllegalArgumentException("modelCrc");
                            }
                            long jLongValue3 = longOrNull3.longValue();
                            String property6 = properties.getProperty("numThreads");
                            if (property6 == null || (intOrNull = StringsKt.toIntOrNull(property6)) == null) {
                                throw new IllegalArgumentException("numThreads");
                            }
                            int iIntValue = intOrNull.intValue();
                            String property7 = properties.getProperty("savedAtMs");
                            if (property7 == null || (longOrNull4 = StringsKt.toLongOrNull(property7)) == null) {
                                throw new IllegalArgumentException("savedAtMs");
                            }
                            long jLongValue4 = longOrNull4.longValue();
                            String property8 = properties.getProperty("winnerMedianMs");
                            if (property8 == null || (longOrNull5 = StringsKt.toLongOrNull(property8)) == null) {
                                throw new IllegalArgumentException("winnerMedianMs");
                            }
                            long jLongValue5 = longOrNull5.longValue();
                            String property9 = properties.getProperty("parity");
                            parsed = new Parsed(computeUnitValueOf, jLongValue, property3, jLongValue2, jLongValue3, iIntValue, jLongValue4, jLongValue5, property9 != null ? TFLiteParity.INSTANCE.decode(property9) : null);
                            if (parsed == null) {
                                deleteStale(key, file);
                                return null;
                            }
                            jModelCrc = modelCrc(modelBuffer);
                            if (jModelCrc == j) {
                                skip(key, "model CRC unavailable");
                                return null;
                            }
                            if (parsed.getAppVersionCode() != jCurrentVersionCode$androidApp) {
                                skip(key, "app version changed");
                                deleteStale(key, file);
                                return null;
                            }
                            fingerprint = parsed.getFingerprint();
                            str = Build.FINGERPRINT;
                            if (str == null) {
                                str = "";
                            }
                            if (!Intrinsics.areEqual(fingerprint, str)) {
                                skip(key, "fingerprint changed");
                                deleteStale(key, file);
                                return null;
                            }
                            savedChoice = null;
                            try {
                                if (parsed.getModelBytes() != modelBuffer.capacity()) {
                                    skip(key, "model size changed");
                                    deleteStale(key, file);
                                    return null;
                                }
                                if (parsed.getModelCrc() != jModelCrc) {
                                    skip(key, "model CRC changed");
                                    deleteStale(key, file);
                                    return null;
                                }
                                if (parsed.getNumThreads() != numThreads) {
                                    skip(key, "thread count changed (saved " + parsed.getNumThreads() + ", now " + numThreads + ")");
                                    deleteStale(key, file);
                                    return null;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis() - parsed.getSavedAtMs();
                                if (jCurrentTimeMillis < 0) {
                                    skip(key, "clock moved (negative age)");
                                    deleteStale(key, file);
                                    return null;
                                }
                                if (parsed.getBackend() == ComputeUnit.CPU) {
                                    j2 = MAX_AGE_CPU_MS;
                                } else {
                                    j2 = MAX_AGE_DELEGATE_MS;
                                }
                                if (jCurrentTimeMillis > j2) {
                                    skip(key, "expired (age " + (jCurrentTimeMillis / 86400000) + " days, max " + (j2 / 86400000) + " days)");
                                    deleteStale(key, file);
                                    return null;
                                }
                                if (parsed.getBackend() == ComputeUnit.CPU && parsed.getParity() == null) {
                                    skip(key, "no parity reference");
                                    deleteStale(key, file);
                                    return null;
                                }
                                return new SavedChoice(parsed.getBackend(), parsed.getWinnerMedianMs(), parsed.getParity());
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    skip(key, "error reading choice (" + th.getClass().getSimpleName() + ": " + th.getMessage() + ")");
                                    Result.m12054constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th2) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m12054constructorimpl(ResultKt.createFailure(th2));
                                    return savedChoice;
                                }
                                return savedChoice;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            Throwable th4 = th;
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                CloseableKt.closeFinally(fileInputStream, th4);
                                throw th5;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        j = -1;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    skip(key, "file corrupt or unparsable (" + th.getClass().getSimpleName() + ": " + th.getMessage() + ")");
                    parsed = null;
                    if (parsed == null) {
                        deleteStale(key, file);
                        return null;
                    }
                    jModelCrc = modelCrc(modelBuffer);
                    if (jModelCrc == j) {
                        skip(key, "model CRC unavailable");
                        return null;
                    }
                    if (parsed.getAppVersionCode() != jCurrentVersionCode$androidApp) {
                        skip(key, "app version changed");
                        deleteStale(key, file);
                        return null;
                    }
                    fingerprint = parsed.getFingerprint();
                    str = Build.FINGERPRINT;
                    if (str == null) {
                        str = "";
                    }
                    if (!Intrinsics.areEqual(fingerprint, str)) {
                        skip(key, "fingerprint changed");
                        deleteStale(key, file);
                        return null;
                    }
                    savedChoice = null;
                    if (parsed.getModelBytes() != modelBuffer.capacity()) {
                        skip(key, "model size changed");
                        deleteStale(key, file);
                        return null;
                    }
                    if (parsed.getModelCrc() != jModelCrc) {
                        skip(key, "model CRC changed");
                        deleteStale(key, file);
                        return null;
                    }
                    if (parsed.getNumThreads() != numThreads) {
                        skip(key, "thread count changed (saved " + parsed.getNumThreads() + ", now " + numThreads + ")");
                        deleteStale(key, file);
                        return null;
                    }
                    jCurrentTimeMillis = System.currentTimeMillis() - parsed.getSavedAtMs();
                    if (jCurrentTimeMillis < 0) {
                        skip(key, "clock moved (negative age)");
                        deleteStale(key, file);
                        return null;
                    }
                    if (parsed.getBackend() == ComputeUnit.CPU) {
                        j2 = MAX_AGE_CPU_MS;
                    } else {
                        j2 = MAX_AGE_DELEGATE_MS;
                    }
                    if (jCurrentTimeMillis > j2) {
                        skip(key, "expired (age " + (jCurrentTimeMillis / 86400000) + " days, max " + (j2 / 86400000) + " days)");
                        deleteStale(key, file);
                        return null;
                    }
                    if (parsed.getBackend() == ComputeUnit.CPU) {
                    }
                    return new SavedChoice(parsed.getBackend(), parsed.getWinnerMedianMs(), parsed.getParity());
                }
            } catch (Throwable th8) {
                th = th8;
                j = -1;
                skip(key, "file corrupt or unparsable (" + th.getClass().getSimpleName() + ": " + th.getMessage() + ")");
                parsed = null;
            }
        } catch (Throwable th9) {
            th = th9;
            savedChoice = null;
        }
    }

    private final void deleteStale(String key, File file) {
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteBackendChoiceStore tFLiteBackendChoiceStore = this;
            file.delete();
            TracerKt.getTracerX().traceInfo("TFLite stale saved choice file deleted for " + key);
            Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void save(String key, ComputeUnit backend, ByteBuffer modelBuffer, int numThreads, long winnerMedianMs, TFLiteParity.Fingerprint parity) {
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(modelBuffer, "modelBuffer");
            try {
                Result.Companion companion = Result.INSTANCE;
                TFLiteBackendChoiceStore tFLiteBackendChoiceStore = this;
                File fileDir = dir();
                if (fileDir == null) {
                    TracerKt.getTracerX().traceInfo("TFLite save skipped for " + key + ": no app context");
                    return;
                }
                long jCurrentVersionCode$androidApp = DelegateCrashGuard.INSTANCE.currentVersionCode$androidApp();
                if (jCurrentVersionCode$androidApp == -1) {
                    TracerKt.getTracerX().traceInfo("TFLite save skipped for " + key + ": app version code unavailable");
                    return;
                }
                long jModelCrc = modelCrc(modelBuffer);
                if (jModelCrc == -1) {
                    TracerKt.getTracerX().traceInfo("TFLite save skipped for " + key + ": model CRC unavailable");
                    return;
                }
                fileDir.mkdirs();
                File file = new File(fileDir, DelegateCrashGuard.INSTANCE.sanitize$androidApp(key) + ".choice");
                Properties properties = new Properties();
                properties.setProperty("backend", backend.name());
                properties.setProperty("appVersionCode", String.valueOf(jCurrentVersionCode$androidApp));
                String str = Build.FINGERPRINT;
                if (str == null) {
                    str = "";
                }
                properties.setProperty("fingerprint", str);
                properties.setProperty("modelBytes", String.valueOf(modelBuffer.capacity()));
                properties.setProperty("modelCrc", String.valueOf(jModelCrc));
                properties.setProperty("numThreads", String.valueOf(numThreads));
                properties.setProperty("savedAtMs", String.valueOf(System.currentTimeMillis()));
                properties.setProperty("winnerMedianMs", String.valueOf(winnerMedianMs));
                if (parity != null) {
                    properties.setProperty("parity", TFLiteParity.INSTANCE.encode(parity));
                }
                File file2 = new File(fileDir, file.getName() + ".tmp");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        properties.store(fileOutputStream, (String) null);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        if (file2.renameTo(file)) {
                            TracerKt.getTracerX().traceInfo("TFLite saved choice " + backend + " for " + key + " (median " + winnerMedianMs + " ms)");
                        } else {
                            file2.delete();
                            TracerKt.getTracerX().traceInfo("TFLite save failed for " + key + ": rename failed");
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m12054constructorimpl(Boolean.valueOf(file2.delete()));
                    } catch (Throwable th4) {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m12054constructorimpl(ResultKt.createFailure(th4));
                    }
                    TracerKt.getTracerX().traceInfo("TFLite save failed for " + key + ": write failed (" + th3.getClass().getSimpleName() + ": " + th3.getMessage() + ")");
                }
                Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th5) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m12054constructorimpl(ResultKt.createFailure(th5));
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    public final synchronized void clear(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteBackendChoiceStore tFLiteBackendChoiceStore = this;
            File fileDir = dir();
            if (fileDir == null) {
                return;
            }
            new File(fileDir, DelegateCrashGuard.INSTANCE.sanitize$androidApp(key) + ".choice").delete();
            TracerKt.getTracerX().traceInfo("TFLite saved backend choice cleared for " + key);
            Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: TFLiteBackendChoiceStore.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteBackendChoiceStore$Parsed;", "", "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "appVersionCode", "", "fingerprint", "", "modelBytes", "modelCrc", "numThreads", "", "savedAtMs", "winnerMedianMs", "parity", "Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "<init>", "(Lcom/cccis/cccone/app/ml/ComputeUnit;JLjava/lang/String;JJIJJLcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;)V", "getBackend", "()Lcom/cccis/cccone/app/ml/ComputeUnit;", "getAppVersionCode", "()J", "getFingerprint", "()Ljava/lang/String;", "getModelBytes", "getModelCrc", "getNumThreads", "()I", "getSavedAtMs", "getWinnerMedianMs", "getParity", "()Lcom/cccis/cccone/app/ml/TFLiteParity$Fingerprint;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Parsed {
        private final long appVersionCode;
        private final ComputeUnit backend;
        private final String fingerprint;
        private final long modelBytes;
        private final long modelCrc;
        private final int numThreads;
        private final TFLiteParity.Fingerprint parity;
        private final long savedAtMs;
        private final long winnerMedianMs;

        public Parsed(ComputeUnit backend, long j, String fingerprint, long j2, long j3, int i, long j4, long j5, TFLiteParity.Fingerprint fingerprint2) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
            this.backend = backend;
            this.appVersionCode = j;
            this.fingerprint = fingerprint;
            this.modelBytes = j2;
            this.modelCrc = j3;
            this.numThreads = i;
            this.savedAtMs = j4;
            this.winnerMedianMs = j5;
            this.parity = fingerprint2;
        }

        public final ComputeUnit getBackend() {
            return this.backend;
        }

        public final long getAppVersionCode() {
            return this.appVersionCode;
        }

        public final String getFingerprint() {
            return this.fingerprint;
        }

        public final long getModelBytes() {
            return this.modelBytes;
        }

        public final long getModelCrc() {
            return this.modelCrc;
        }

        public final int getNumThreads() {
            return this.numThreads;
        }

        public final long getSavedAtMs() {
            return this.savedAtMs;
        }

        public final long getWinnerMedianMs() {
            return this.winnerMedianMs;
        }

        public final TFLiteParity.Fingerprint getParity() {
            return this.parity;
        }
    }

    private final File dir() {
        Object objM12054constructorimpl;
        File noBackupFilesDir;
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteBackendChoiceStore tFLiteBackendChoiceStore = this;
            Context contextAppContext$androidApp = DelegateCrashGuard.INSTANCE.appContext$androidApp();
            objM12054constructorimpl = Result.m12054constructorimpl((contextAppContext$androidApp == null || (noBackupFilesDir = contextAppContext$androidApp.getNoBackupFilesDir()) == null) ? null : new File(noBackupFilesDir, DIR_NAME));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (File) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }
}
