package com.cccis.framework.core.android.tools;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class EditTextRequestFocusController_Factory implements Factory<EditTextRequestFocusController> {
    private final Provider<KeyboardManager> keyboardManagerProvider;

    private EditTextRequestFocusController_Factory(Provider<KeyboardManager> provider) {
        this.keyboardManagerProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public EditTextRequestFocusController get() {
        return newInstance(this.keyboardManagerProvider.get());
    }

    public static EditTextRequestFocusController_Factory create(Provider<KeyboardManager> provider) {
        return new EditTextRequestFocusController_Factory(provider);
    }

    public static EditTextRequestFocusController newInstance(KeyboardManager keyboardManager) {
        return new EditTextRequestFocusController(keyboardManager);
    }
}
