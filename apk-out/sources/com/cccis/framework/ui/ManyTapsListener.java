package com.cccis.framework.ui;

import android.view.View;
import com.cccis.framework.core.common.objectmodel.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManyTapsListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/ui/ManyTapsListener;", "Landroid/view/View$OnClickListener;", "tapsNeededCount", "", "maxTimeAllottedSeconds", "action", "Lcom/cccis/framework/core/common/objectmodel/Action;", "<init>", "(IILcom/cccis/framework/core/common/objectmodel/Action;)V", "maxTimeAllottedMs", "", "count", "startMillis", "onClick", "", "v", "Landroid/view/View;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManyTapsListener implements View.OnClickListener {
    private final Action action;
    private int count;
    private final long maxTimeAllottedMs;
    private long startMillis;
    private final int tapsNeededCount;

    public ManyTapsListener(int i, int i2, Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.tapsNeededCount = i;
        this.action = action;
        this.maxTimeAllottedMs = i2 * 1000;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.startMillis;
        if (j == 0 || jCurrentTimeMillis - j > this.maxTimeAllottedMs) {
            this.startMillis = jCurrentTimeMillis;
            this.count = 1;
        } else {
            this.count++;
        }
        if (this.count == this.tapsNeededCount) {
            this.action.invoke();
        }
    }
}
