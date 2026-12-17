package sdk.pendo.io.l7;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PrivacyAction;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B7\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0017"}, d2 = {"Lsdk/pendo/io/l7/s;", "", "", "isUserInput", "isSafetyRail", "a", "d", "Lsdk/pendo/io/PrivacyAction;", "Lsdk/pendo/io/PrivacyAction;", "action", "Lsdk/pendo/io/l7/t;", "b", "Lsdk/pendo/io/l7/t;", "backendConfig", "c", "Z", "isMedia", "()Z", "isSafetyRailInput", "e", "isEditableInput", "<init>", "(Lsdk/pendo/io/PrivacyAction;Lsdk/pendo/io/l7/t;ZZZ)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PrivacyAction action;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final t backendConfig;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean isMedia;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isSafetyRailInput;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean isEditableInput;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PrivacyAction.values().length];
            try {
                iArr[PrivacyAction.UNMASK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrivacyAction.MASK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrivacyAction.BLOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrivacyAction.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public s(PrivacyAction privacyAction, t backendConfig, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(backendConfig, "backendConfig");
        this.action = privacyAction;
        this.backendConfig = backendConfig;
        this.isMedia = z;
        this.isSafetyRailInput = z2;
        this.isEditableInput = z3;
    }

    public final boolean a() {
        return this.isMedia && d();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsEditableInput() {
        return this.isEditableInput;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsSafetyRailInput() {
        return this.isSafetyRailInput;
    }

    public final boolean d() {
        PrivacyAction privacyAction = this.action;
        int i = privacyAction == null ? -1 : a.a[privacyAction.ordinal()];
        if (i != -1 && i != 1 && i != 2) {
            if (i == 3) {
                return true;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return this.backendConfig.c();
    }

    public /* synthetic */ s(PrivacyAction privacyAction, t tVar, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(privacyAction, tVar, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
    }

    public final boolean a(boolean isUserInput, boolean isSafetyRail) {
        if (isSafetyRail) {
            return true;
        }
        PrivacyAction privacyAction = this.action;
        int i = privacyAction == null ? -1 : a.a[privacyAction.ordinal()];
        if (i == -1) {
            if (isUserInput && this.backendConfig.getPrivacyMode() != o.MAX_PRIVACY) {
                return false;
            }
        } else {
            if (i == 1) {
                return false;
            }
            if (i != 2 && i != 3) {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (isUserInput) {
                }
            }
        }
        return true;
    }
}
