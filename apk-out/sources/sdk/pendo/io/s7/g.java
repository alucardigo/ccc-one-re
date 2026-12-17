package sdk.pendo.io.s7;

import android.app.Activity;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import sdk.pendo.io.l7.y;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0007\u001a\u00020\u0006H&J\n\u0010\t\u001a\u0004\u0018\u00010\bH&¨\u0006\n"}, d2 = {"Lsdk/pendo/io/s7/g;", "", "Landroid/app/Activity;", "activity", "Lsdk/pendo/io/models/SessionData;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "a", "Lsdk/pendo/io/l7/y;", "b", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public interface g {
    void a();

    void a(Activity activity, SessionData data);

    y b();
}
