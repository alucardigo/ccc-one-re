package com.cccis.framework.ui.android.appDialog;

import com.cccis.framework.core.common.objectmodel.Action;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppDialogDelegates.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "", "dismiss", "", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "animated", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IDismissable {
    void dismiss();

    void dismiss(Action completion);

    void dismiss(boolean animated, Action completion);
}
