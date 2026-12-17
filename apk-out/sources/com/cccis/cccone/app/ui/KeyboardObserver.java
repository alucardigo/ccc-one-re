package com.cccis.cccone.app.ui;

import android.R;
import android.app.Activity;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.cccis.framework.core.android.tools.ScreenUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: KeyboardObserver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/app/ui/KeyboardObserver;", "", "context", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "_keyboardHeight", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "keyboardHeight", "Lkotlinx/coroutines/flow/StateFlow;", "getKeyboardHeight", "()Lkotlinx/coroutines/flow/StateFlow;", "setKeyboardHeight", "(Lkotlinx/coroutines/flow/StateFlow;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyboardObserver {
    public static final int $stable = 8;
    private MutableStateFlow<Integer> _keyboardHeight;
    private final Activity context;
    private StateFlow<Integer> keyboardHeight;

    public KeyboardObserver(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._keyboardHeight = MutableStateFlow;
        this.keyboardHeight = FlowKt.asStateFlow(MutableStateFlow);
        View viewFindViewById = context.findViewById(R.id.content);
        if (viewFindViewById != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewFindViewById, new OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.app.ui.KeyboardObserver$$ExternalSyntheticLambda0
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return KeyboardObserver.lambda$0$0(this.f$0, view, windowInsetsCompat);
                }
            });
        }
    }

    public final StateFlow<Integer> getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final void setKeyboardHeight(StateFlow<Integer> stateFlow) {
        Intrinsics.checkNotNullParameter(stateFlow, "<set-?>");
        this.keyboardHeight = stateFlow;
    }

    static final WindowInsetsCompat lambda$0$0(KeyboardObserver keyboardObserver, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (insets.isVisible(WindowInsetsCompat.Type.ime())) {
            keyboardObserver._keyboardHeight.setValue(Integer.valueOf((int) ScreenUtil.convertPxToDip(keyboardObserver.context, insets.getSystemWindowInsetBottom())));
            return insets;
        }
        keyboardObserver._keyboardHeight.setValue(0);
        return insets;
    }
}
