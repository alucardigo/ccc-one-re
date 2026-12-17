package androidx.core.view.autofill;

import android.view.autofill.AutofillId;
import androidx.core.content.ContextCompat$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: loaded from: classes5.dex */
public class AutofillIdCompat {
    private final Object mWrappedObj;

    private AutofillIdCompat(AutofillId autofillId) {
        this.mWrappedObj = autofillId;
    }

    public static AutofillIdCompat toAutofillIdCompat(AutofillId autofillId) {
        return new AutofillIdCompat(autofillId);
    }

    public AutofillId toAutofillId() {
        return ContextCompat$$ExternalSyntheticApiModelOutline0.m9921m(this.mWrappedObj);
    }
}
