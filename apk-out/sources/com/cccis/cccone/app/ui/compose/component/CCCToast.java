package com.cccis.cccone.app.ui.compose.component;

import android.content.Context;
import androidx.compose.ui.graphics.Color;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: CCCToast.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCToast;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCToast {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CCCToast.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCToast$Companion;", "", "<init>", "()V", "show", "", "context", "Landroid/content/Context;", LinkHeader.Parameters.Title, "", "message", "style", "Lcom/cccis/cccone/app/ui/compose/component/ToastStyle;", "durationMs", "", "textColor", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "show-IhcsPec", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/app/ui/compose/component/ToastStyle;JJJ)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: show-IhcsPec$default, reason: not valid java name */
        public static /* synthetic */ void m10670showIhcsPec$default(Companion companion, Context context, String str, String str2, ToastStyle toastStyle, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                context = CCCOneApplication.INSTANCE.getInstance().getForegroundActivity();
                Intrinsics.checkNotNull(context);
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 8) != 0) {
                toastStyle = ToastStyle.Normal;
            }
            if ((i & 16) != 0) {
                j = 5000;
            }
            if ((i & 32) != 0) {
                j2 = Color.INSTANCE.m6624getWhite0d7_KjU();
            }
            if ((i & 64) != 0) {
                j3 = toastStyle == ToastStyle.Error ? ColorKt.getBadgeColor() : ColorKt.getPrimaryBlue();
            }
            ToastStyle toastStyle2 = toastStyle;
            Context context2 = context;
            String str3 = str;
            companion.m10671showIhcsPec(context2, str3, str2, toastStyle2, j, j2, j3);
        }

        /* JADX INFO: renamed from: show-IhcsPec, reason: not valid java name */
        public final void m10671showIhcsPec(Context context, String title, String message, ToastStyle style, long durationMs, long textColor, long backgroundColor) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(style, "style");
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new CCCToast$Companion$show$1(context, durationMs, title, message, textColor, backgroundColor, null), 3, null);
        }
    }
}
