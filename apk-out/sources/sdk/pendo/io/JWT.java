package sdk.pendo.io;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\u0007\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\b\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¨\u0006\r"}, d2 = {"Lsdk/pendo/io/JWT;", "", "", "jwt", "signingKeyName", "", "startSession", "setVisitorData", "setAccountData", "<init>", "()V", "Companion", "a", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class JWT {
    private static final a Companion = new a(null);

    @Deprecated
    public static final String TAG = "Pendo";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lsdk/pendo/io/JWT$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setAccountData(String jwt, String signingKeyName) {
        PendoInternal.b(jwt, signingKeyName);
    }

    public final void setVisitorData(String jwt, String signingKeyName) {
        PendoInternal.c(jwt, signingKeyName);
    }

    public final void startSession(String jwt, String signingKeyName) {
        try {
            PendoInternal.e(jwt, signingKeyName);
        } catch (LinkageError e) {
            Log.e(TAG, "Pendo API | jwt.startSession ignored - a Pendo class failed to link at runtime; host app protected.", e);
        }
    }
}
