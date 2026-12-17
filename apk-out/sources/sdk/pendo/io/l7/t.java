package sdk.pendo.io.l7;

import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import androidx.core.graphics.drawable.DrawableKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0007B\u001d\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\u0010"}, d2 = {"Lsdk/pendo/io/l7/t;", "", "", "c", "Lsdk/pendo/io/l7/o;", "a", "Lsdk/pendo/io/l7/o;", "b", "()Lsdk/pendo/io/l7/o;", "privacyMode", "", "", "Ljava/util/List;", "blockedSelectors", "<init>", "(Lsdk/pendo/io/l7/o;Ljava/util/List;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class t {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Bitmap> d = LazyKt.lazy(a.a);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final o privacyMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<String> blockedSelectors;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/graphics/Bitmap;", "a", "()Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<Bitmap> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bitmap invoke() {
            return DrawableKt.toBitmap$default(new ColorDrawable(-8355712), 1, 1, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.l7.t$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\t\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0016"}, d2 = {"Lsdk/pendo/io/l7/t$b;", "", "", "blockDepth", "a", "Landroid/graphics/Bitmap;", "blockedBitmap$delegate", "Lkotlin/Lazy;", "()Landroid/graphics/Bitmap;", "blockedBitmap", "BLOCKED_DEPTH_BASE_CHANNEL", "I", "BLOCKED_DEPTH_LIGHTEN_STEP", "BLOCKED_DEPTH_MAX_CHANNEL", "BLOCKED_DEPTH_MAX_LEVEL", "BLOCKED_PLACEHOLDER_BORDER_COLOR", "", "BLOCKED_PLACEHOLDER_BORDER_WIDTH", "F", "BLOCKED_PLACEHOLDER_COLOR", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(int blockDepth) {
            int iCoerceAtMost = RangesKt.coerceAtMost((RangesKt.coerceIn(blockDepth, 0, 4) * 14) + 128, 200);
            return iCoerceAtMost | (iCoerceAtMost << 16) | (-16777216) | (iCoerceAtMost << 8);
        }

        public final Bitmap a() {
            return (Bitmap) t.d.getValue();
        }
    }

    public t(o privacyMode, List<String> blockedSelectors) {
        Intrinsics.checkNotNullParameter(privacyMode, "privacyMode");
        Intrinsics.checkNotNullParameter(blockedSelectors, "blockedSelectors");
        this.privacyMode = privacyMode;
        this.blockedSelectors = blockedSelectors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final o getPrivacyMode() {
        return this.privacyMode;
    }

    public final boolean c() {
        return this.blockedSelectors.contains("img");
    }
}
