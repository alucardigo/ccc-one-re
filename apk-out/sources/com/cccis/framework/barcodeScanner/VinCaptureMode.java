package com.cccis.framework.barcodeScanner;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VinCaptureMode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "BarCode", "QRCode", "Manual", "analyticsLabel", "", "Companion", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VinCaptureMode {
    BarCode(0),
    QRCode(1),
    Manual(2);

    public final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: VinCaptureMode.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinCaptureMode.values().length];
            try {
                iArr[VinCaptureMode.BarCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VinCaptureMode.QRCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VinCaptureMode.Manual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<VinCaptureMode> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final VinCaptureMode valueOf(int i) {
        return INSTANCE.valueOf(i);
    }

    VinCaptureMode(int i) {
        this.value = i;
    }

    public final String analyticsLabel() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Barcode";
        }
        if (i == 2) {
            return "QR Code";
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "Manual VIN";
    }

    /* JADX INFO: compiled from: VinCaptureMode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinCaptureMode$Companion;", "", "<init>", "()V", "valueOf", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "value", "", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VinCaptureMode valueOf(int value) {
            if (value == 0) {
                return VinCaptureMode.BarCode;
            }
            if (value == 1) {
                return VinCaptureMode.QRCode;
            }
            if (value != 2) {
                return null;
            }
            return VinCaptureMode.Manual;
        }
    }
}
