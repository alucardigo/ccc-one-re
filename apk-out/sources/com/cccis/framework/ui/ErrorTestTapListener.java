package com.cccis.framework.ui;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.cccis.framework.core.common.objectmodel.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorTestTapListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/ui/ErrorTestTapListener;", "Landroid/view/View$OnClickListener;", "context", "Landroid/content/Context;", "isQaBuild", "", "tapsCountForError", "", "errorAction", "Lcom/cccis/framework/core/common/objectmodel/Action;", "tapsCountForCrash", "crashAction", "<init>", "(Landroid/content/Context;ZILcom/cccis/framework/core/common/objectmodel/Action;ILcom/cccis/framework/core/common/objectmodel/Action;)V", "maxTimeAllottedMs", "", "count", "startMillis", "toast", "Landroid/widget/Toast;", "onClick", "", "v", "Landroid/view/View;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorTestTapListener implements View.OnClickListener {
    private final Context context;
    private int count;
    private final Action crashAction;
    private final Action errorAction;
    private final boolean isQaBuild;
    private final long maxTimeAllottedMs;
    private long startMillis;
    private final int tapsCountForCrash;
    private final int tapsCountForError;
    private Toast toast;

    public ErrorTestTapListener(Context context, boolean z, int i, Action errorAction, int i2, Action crashAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorAction, "errorAction");
        Intrinsics.checkNotNullParameter(crashAction, "crashAction");
        this.context = context;
        this.isQaBuild = z;
        this.tapsCountForError = i;
        this.errorAction = errorAction;
        this.tapsCountForCrash = i2;
        this.crashAction = crashAction;
        this.maxTimeAllottedMs = i2 * 1000;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Toast toast = this.toast;
        if (toast != null) {
            toast.cancel();
        }
        if (this.tapsCountForError >= this.tapsCountForCrash && this.isQaBuild) {
            Toast toastMakeText = Toast.makeText(this.context, "Require more taps to create a crash than to log an error", 0);
            toastMakeText.show();
            this.toast = toastMakeText;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.startMillis;
        if (j == 0 || jCurrentTimeMillis - j > this.maxTimeAllottedMs) {
            this.startMillis = jCurrentTimeMillis;
            this.count = 1;
        } else {
            this.count++;
        }
        int i = this.count;
        int i2 = this.tapsCountForError;
        if (i < i2) {
            int i3 = i2 - i;
            if (i3 >= i2 / 2 || !this.isQaBuild) {
                return;
            }
            Toast toastMakeText2 = Toast.makeText(this.context, i3 + " taps away to log an ERROR", 0);
            toastMakeText2.show();
            this.toast = toastMakeText2;
            return;
        }
        if (i == i2) {
            this.errorAction.invoke();
            return;
        }
        int i4 = i2 + 1;
        int i5 = this.tapsCountForCrash;
        if (i4 > i || i >= i5) {
            if (i == i5) {
                this.crashAction.invoke();
                return;
            }
            return;
        }
        int i6 = i5 - i;
        if (i6 >= (i5 - i2) / 2 || !this.isQaBuild) {
            return;
        }
        Toast toastMakeText3 = Toast.makeText(this.context, i6 + " taps away to create a CRASH", 0);
        toastMakeText3.show();
        this.toast = toastMakeText3;
    }
}
