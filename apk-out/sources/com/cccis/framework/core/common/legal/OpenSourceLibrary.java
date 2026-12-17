package com.cccis.framework.core.common.legal;

import android.content.res.AssetManager;
import com.cccis.framework.core.common.api.Tracer;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: OpenSourceLibrary.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0002j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u001b"}, d2 = {"Lcom/cccis/framework/core/common/legal/OpenSourceLibrary;", "", "<init>", "(Ljava/lang/String;I)V", "Butterknife", "CircleImageView", "Dagger", "Epoxy", "Glide", "JUnit", "OkHttp", "OkIo", "MonthYearPicker", "Retrofit", "SwipeMaker", "ThreeTenAbp", "Timber", "TouchImageView", "ZXing", "licenseFileName", "", "displayTitle", "license", "assetManager", "Landroid/content/res/AssetManager;", "readFile", "path", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum OpenSourceLibrary {
    Butterknife,
    CircleImageView,
    Dagger,
    Epoxy,
    Glide,
    JUnit,
    OkHttp,
    OkIo,
    MonthYearPicker,
    Retrofit,
    SwipeMaker,
    ThreeTenAbp,
    Timber,
    TouchImageView,
    ZXing;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: OpenSourceLibrary.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OpenSourceLibrary.values().length];
            try {
                iArr[OpenSourceLibrary.Butterknife.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OpenSourceLibrary.CircleImageView.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OpenSourceLibrary.Epoxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OpenSourceLibrary.Glide.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OpenSourceLibrary.Dagger.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OpenSourceLibrary.JUnit.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OpenSourceLibrary.OkHttp.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OpenSourceLibrary.OkIo.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OpenSourceLibrary.MonthYearPicker.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OpenSourceLibrary.Retrofit.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OpenSourceLibrary.SwipeMaker.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[OpenSourceLibrary.ThreeTenAbp.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[OpenSourceLibrary.Timber.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[OpenSourceLibrary.TouchImageView.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[OpenSourceLibrary.ZXing.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<OpenSourceLibrary> getEntries() {
        return $ENTRIES;
    }

    private final String licenseFileName() {
        String str;
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                str = "Butterknife";
                break;
            case 2:
                str = "CircleImageView";
                break;
            case 3:
                str = "Epoxy";
                break;
            case 4:
                str = "Glide";
                break;
            case 5:
                str = "Dagger";
                break;
            case 6:
                str = "JUnit";
                break;
            case 7:
                str = "OkHttp";
                break;
            case 8:
                str = "OkIo";
                break;
            case 9:
                str = "MonthYearPicker";
                break;
            case 10:
                str = "Retrofit";
                break;
            case 11:
                str = "SwipeMaker";
                break;
            case 12:
                str = "ThreeTenAbp";
                break;
            case 13:
                str = "Timber";
                break;
            case 14:
                str = "TouchImageView";
                break;
            case 15:
                str = "Zxing";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return str.concat("_LICENSE");
    }

    public final String displayTitle() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Butter Knife";
            case 2:
                return "CircleImageView";
            case 3:
                return "Epoxy";
            case 4:
                return "Glide";
            case 5:
                return "Dagger";
            case 6:
                return "JUnit";
            case 7:
                return "OkHttp";
            case 8:
                return "OkIo";
            case 9:
                return "Month and Year Picker";
            case 10:
                return "Retrofit";
            case 11:
                return "Easy Swipe Maker";
            case 12:
                return "ThreeTen Android Backport";
            case 13:
                return "Timber";
            case 14:
                return "TouchImageView";
            case 15:
                return "ZXing";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String license(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        return readFile(licenseFileName(), assetManager);
    }

    private final String readFile(String path, AssetManager assetManager) throws IOException {
        String str;
        InputStream inputStreamOpen = assetManager.open(path + ".txt");
        try {
            InputStream inputStream = inputStreamOpen;
            try {
                byte[] bArr = new byte[inputStream.available()];
                if (inputStream.read(bArr) <= 0) {
                    throw new IOException("0 bytes read from " + path + ".txt");
                }
                str = new String(bArr, Charsets.UTF_8);
                CloseableKt.closeFinally(inputStreamOpen, null);
                return str;
            } catch (IOException e) {
                Tracer.traceError(e, "error reading license file " + path, "OpenSourceLibrary");
                str = "";
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }
}
