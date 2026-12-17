package com.cccis.framework.barcodeScanner;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckDigitUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/barcodeScanner/CheckDigitUtil;", "", "<init>", "()V", "Companion", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckDigitUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CheckDigitUtil.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0002¨\u0006\u0010"}, d2 = {"Lcom/cccis/framework/barcodeScanner/CheckDigitUtil$Companion;", "", "<init>", "()V", "verifyVIN", "", "vin", "", "vinCharValue", "", "c", "", "vinPositionWeight", "position", "checkChar", "remainder", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean verifyVIN(String vin) {
            Intrinsics.checkNotNullParameter(vin, "vin");
            try {
                int length = vin.length();
                int i = 0;
                int iVinPositionWeight = 0;
                while (i < length) {
                    int i2 = i + 1;
                    iVinPositionWeight += vinPositionWeight(i2) * vinCharValue(vin.charAt(i));
                    i = i2;
                }
                return vin.charAt(8) == checkChar(iVinPositionWeight % 11);
            } catch (Throwable unused) {
            }
        }

        private final int vinCharValue(char c) {
            if ('A' <= c && c < 'J') {
                return c - '@';
            }
            if ('J' <= c && c < 'S') {
                return c - 'I';
            }
            if ('S' <= c && c < '[') {
                return c - 'Q';
            }
            if ('0' > c || c >= ':') {
                throw new IllegalArgumentException();
            }
            return c - '0';
        }

        private final int vinPositionWeight(int position) {
            if (1 <= position && position < 8) {
                return 9 - position;
            }
            if (position == 8) {
                return 10;
            }
            if (position == 9) {
                return 0;
            }
            if (10 > position || position >= 18) {
                throw new IllegalArgumentException();
            }
            return 19 - position;
        }

        private final char checkChar(int remainder) {
            if (remainder < 10) {
                return (char) (remainder + 48);
            }
            if (remainder == 10) {
                return 'X';
            }
            throw new IllegalArgumentException();
        }
    }
}
