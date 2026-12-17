package com.cccis.cccone.app.ui.compose.component;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFieldProperty.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BY\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010$\u001a\u00020\u0005JA\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010'R\u001c\u0010\u0003\u001a\u00028\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0015\"\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0015\"\u0004\b!\u0010\u0017R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "T", "", "value", "isInvalid", "", "isRequired", "maxLength", "", "invalidErrorText", "", "isInitState", "validator", "Lkotlin/Function1;", "<init>", "(Ljava/lang/Object;ZZILjava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "()Z", "setInvalid", "(Z)V", "setRequired", "getMaxLength", "()I", "setMaxLength", "(I)V", "getInvalidErrorText", "()Ljava/lang/String;", "setInvalidErrorText", "(Ljava/lang/String;)V", "setInitState", "getValidator", "()Lkotlin/jvm/functions/Function1;", "validate", "copy", "isInitial", "(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextFieldProperty<T> {
    public static final int $stable = 8;
    private String invalidErrorText;
    private boolean isInitState;
    private boolean isInvalid;
    private boolean isRequired;
    private int maxLength;
    private final Function1<T, Boolean> validator;
    private T value;

    /* JADX WARN: Multi-variable type inference failed */
    public TextFieldProperty(T t, boolean z, boolean z2, int i, String invalidErrorText, boolean z3, Function1<? super T, Boolean> function1) {
        Intrinsics.checkNotNullParameter(invalidErrorText, "invalidErrorText");
        this.value = t;
        this.isInvalid = z;
        this.isRequired = z2;
        this.maxLength = i;
        this.invalidErrorText = invalidErrorText;
        this.isInitState = z3;
        this.validator = function1;
    }

    public final T getValue() {
        return this.value;
    }

    public final void setValue(T t) {
        this.value = t;
    }

    /* JADX INFO: renamed from: isInvalid, reason: from getter */
    public final boolean getIsInvalid() {
        return this.isInvalid;
    }

    public final void setInvalid(boolean z) {
        this.isInvalid = z;
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    public final void setRequired(boolean z) {
        this.isRequired = z;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final void setMaxLength(int i) {
        this.maxLength = i;
    }

    public /* synthetic */ TextFieldProperty(Object obj, boolean z, boolean z2, int i, String str, boolean z3, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? Integer.MAX_VALUE : i, (i2 & 16) != 0 ? "Required." : str, (i2 & 32) != 0 ? true : z3, (i2 & 64) != 0 ? null : function1);
    }

    public final String getInvalidErrorText() {
        return this.invalidErrorText;
    }

    public final void setInvalidErrorText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.invalidErrorText = str;
    }

    /* JADX INFO: renamed from: isInitState, reason: from getter */
    public final boolean getIsInitState() {
        return this.isInitState;
    }

    public final void setInitState(boolean z) {
        this.isInitState = z;
    }

    public final Function1<T, Boolean> getValidator() {
        return this.validator;
    }

    public final boolean validate() {
        Function1<T, Boolean> function1;
        String string;
        String string2;
        if (this.isRequired) {
            T t = this.value;
            String str = t instanceof String ? (String) t : null;
            if (str != null && (string2 = StringsKt.trim((CharSequence) str).toString()) != null && string2.length() == 0) {
                return false;
            }
        }
        T t2 = this.value;
        String str2 = t2 instanceof String ? (String) t2 : null;
        if ((str2 == null || (string = StringsKt.trim((CharSequence) str2).toString()) == null || string.length() != 0) && (function1 = this.validator) != null) {
            return function1.invoke(this.value).booleanValue();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextFieldProperty copy$default(TextFieldProperty textFieldProperty, Object obj, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) != 0) {
            bool3 = null;
        }
        return textFieldProperty.copy(obj, bool, bool2, bool3);
    }

    public final TextFieldProperty<T> copy(T value, Boolean isInvalid, Boolean isRequired, Boolean isInitial) {
        if (value == null) {
            value = this.value;
        }
        return new TextFieldProperty<>(value, isInvalid != null ? isInvalid.booleanValue() : this.isInvalid, isRequired != null ? isRequired.booleanValue() : this.isRequired, this.maxLength, this.invalidErrorText, isInitial != null ? isInitial.booleanValue() : this.isInitState, this.validator);
    }
}
