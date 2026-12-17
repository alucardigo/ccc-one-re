package sdk.pendo.io.l7;

import android.os.Build;
import android.view.View;
import android.widget.TextView;
import androidx.autofill.HintConstants;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PrivacyAction;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0015"}, d2 = {"Lsdk/pendo/io/l7/m;", "", "Lsdk/pendo/io/PrivacyAction;", "instanceAction", "Ljava/lang/Class;", "targetClass", "inheritedAction", "", "isSafetyRail", "a", "Lsdk/pendo/io/l7/d0;", "Lsdk/pendo/io/l7/d0;", "userPrivacyConfig", "Lsdk/pendo/io/l7/t;", "b", "Lsdk/pendo/io/l7/t;", "()Lsdk/pendo/io/l7/t;", "backendConfig", "<init>", "(Lsdk/pendo/io/l7/d0;Lsdk/pendo/io/l7/t;)V", "c", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class m {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> d = SetsKt.setOf((Object[]) new String[]{HintConstants.AUTOFILL_HINT_PASSWORD, HintConstants.AUTOFILL_HINT_NEW_PASSWORD, HintConstants.AUTOFILL_HINT_CREDIT_CARD_NUMBER, HintConstants.AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE, HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d0 userPrivacyConfig;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final t backendConfig;

    /* JADX INFO: renamed from: sdk.pendo.io.l7.m$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0005\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lsdk/pendo/io/l7/m$a;", "", "", "inputType", "", "a", "Landroid/view/View;", Promotion.ACTION_VIEW, "(Landroid/view/View;)Z", "", "AUTOFILL_HINT_NEW_PASSWORD", "Ljava/lang/String;", "", "SAFETY_RAIL_AUTOFILL_HINTS", "Ljava/util/Set;", "TAG", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean a(int inputType) {
            int i = inputType & 15;
            int i2 = inputType & 4080;
            if (i == 3) {
                return true;
            }
            return (i == 2 && i2 == 16) || i2 == 128 || i2 == 224 || i2 == 144 || i2 == 32 || i2 == 208;
        }

        public final boolean a(View view) {
            String[] autofillHints;
            Intrinsics.checkNotNullParameter(view, "view");
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            if (a(textView.getInputType())) {
                return true;
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillHints = textView.getAutofillHints()) != null) {
                for (String str : autofillHints) {
                    if (m.d.contains(str)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public m(d0 userPrivacyConfig, t backendConfig) {
        Intrinsics.checkNotNullParameter(userPrivacyConfig, "userPrivacyConfig");
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        this.userPrivacyConfig = userPrivacyConfig;
        this.backendConfig = backendConfig;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final t getBackendConfig() {
        return this.backendConfig;
    }

    public final PrivacyAction a(PrivacyAction instanceAction, Class<?> targetClass, PrivacyAction inheritedAction, boolean isSafetyRail) {
        Intrinsics.checkNotNullParameter(targetClass, "targetClass");
        PrivacyAction privacyAction = PrivacyAction.BLOCK;
        if (inheritedAction == privacyAction) {
            return privacyAction;
        }
        if (isSafetyRail && instanceAction == PrivacyAction.UNMASK) {
            PendoLogger.w("PrivacyConfigFacade", "Unmask denied by safety rail on " + targetClass.getSimpleName());
            PrivacyAction privacyActionA = this.userPrivacyConfig.a(targetClass);
            if (privacyActionA != null) {
                return privacyActionA;
            }
        } else {
            if (instanceAction != null) {
                return instanceAction;
            }
            PrivacyAction privacyActionA2 = this.userPrivacyConfig.a(targetClass);
            if (privacyActionA2 != null) {
                return privacyActionA2;
            }
        }
        return inheritedAction;
    }
}
