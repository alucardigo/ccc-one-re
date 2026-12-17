package com.cccis.framework.core.android.tools;

import android.widget.EditText;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UiUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;", "", "keyboardManager", "Lcom/cccis/framework/core/android/tools/KeyboardManager;", "<init>", "(Lcom/cccis/framework/core/android/tools/KeyboardManager;)V", "requestFocus", "", "editText", "Landroid/widget/EditText;", "clearFocus", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditTextRequestFocusController {
    private final KeyboardManager keyboardManager;

    @Inject
    public EditTextRequestFocusController(KeyboardManager keyboardManager) {
        Intrinsics.checkNotNullParameter(keyboardManager, "keyboardManager");
        this.keyboardManager = keyboardManager;
    }

    public final void requestFocus(final EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.core.android.tools.EditTextRequestFocusController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.keyboardManager.showKeyboard(editText);
            }
        }, 300L);
    }

    public final void clearFocus(final EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.framework.core.android.tools.EditTextRequestFocusController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.keyboardManager.hideKeyboard(editText);
            }
        }, 300L);
    }
}
