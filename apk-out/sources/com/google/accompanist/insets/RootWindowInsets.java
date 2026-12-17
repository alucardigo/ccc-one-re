package com.google.accompanist.insets;

import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/google/accompanist/insets/RootWindowInsets;", "Lcom/google/accompanist/insets/WindowInsets;", "()V", "displayCutout", "Lcom/google/accompanist/insets/MutableWindowInsetsType;", "getDisplayCutout", "()Lcom/google/accompanist/insets/MutableWindowInsetsType;", "ime", "getIme", "navigationBars", "getNavigationBars", "statusBars", "getStatusBars", "systemBars", "Lcom/google/accompanist/insets/WindowInsets$Type;", "getSystemBars", "()Lcom/google/accompanist/insets/WindowInsets$Type;", "systemGestures", "getSystemGestures", "insets_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RootWindowInsets implements WindowInsets {
    private final MutableWindowInsetsType systemGestures = new MutableWindowInsetsType();
    private final MutableWindowInsetsType navigationBars = new MutableWindowInsetsType();
    private final MutableWindowInsetsType statusBars = new MutableWindowInsetsType();
    private final MutableWindowInsetsType ime = new MutableWindowInsetsType();
    private final MutableWindowInsetsType displayCutout = new MutableWindowInsetsType();
    private final WindowInsets.Type systemBars = WindowInsetsTypeKt.derivedWindowInsetsTypeOf(getStatusBars(), getNavigationBars());

    @Override // com.google.accompanist.insets.WindowInsets
    public MutableWindowInsetsType getSystemGestures() {
        return this.systemGestures;
    }

    @Override // com.google.accompanist.insets.WindowInsets
    public MutableWindowInsetsType getNavigationBars() {
        return this.navigationBars;
    }

    @Override // com.google.accompanist.insets.WindowInsets
    public MutableWindowInsetsType getStatusBars() {
        return this.statusBars;
    }

    @Override // com.google.accompanist.insets.WindowInsets
    public MutableWindowInsetsType getIme() {
        return this.ime;
    }

    @Override // com.google.accompanist.insets.WindowInsets
    public MutableWindowInsetsType getDisplayCutout() {
        return this.displayCutout;
    }

    @Override // com.google.accompanist.insets.WindowInsets
    public WindowInsets.Type getSystemBars() {
        return this.systemBars;
    }
}
