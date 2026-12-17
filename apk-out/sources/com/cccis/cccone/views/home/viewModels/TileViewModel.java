package com.cccis.cccone.views.home.viewModels;

import androidx.lifecycle.ViewModel;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "<init>", "()V", "tileIdentifier", "", "getTileIdentifier", "()Ljava/lang/String;", "setTileIdentifier", "(Ljava/lang/String;)V", "isDisposed", "", "dispose", "", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TileViewModel extends ViewModel implements IDisposable {
    public static final int $stable = 8;
    private boolean isDisposed;
    private String tileIdentifier;

    public TileViewModel() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.tileIdentifier = name;
    }

    protected final String getTileIdentifier() {
        return this.tileIdentifier;
    }

    protected final void setTileIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tileIdentifier = str;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getIsDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        onDispose();
        this.isDisposed = true;
    }

    protected void onDispose() {
        Tracer.traceInfo("%s disposed.", getClass().getSimpleName());
    }
}
