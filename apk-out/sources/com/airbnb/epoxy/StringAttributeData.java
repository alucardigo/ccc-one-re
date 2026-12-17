package com.airbnb.epoxy;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class StringAttributeData {
    private final CharSequence defaultString;
    private final int defaultStringRes;
    private Object[] formatArgs;
    private final boolean hasDefault;
    private int pluralRes;
    private int quantity;
    private CharSequence string;
    private int stringRes;

    public StringAttributeData() {
        this.hasDefault = false;
        this.defaultString = null;
        this.defaultStringRes = 0;
    }

    public StringAttributeData(CharSequence charSequence) {
        this.hasDefault = true;
        this.defaultString = charSequence;
        this.string = charSequence;
        this.defaultStringRes = 0;
    }

    public StringAttributeData(int i) {
        this.hasDefault = true;
        this.defaultStringRes = i;
        this.stringRes = i;
        this.defaultString = null;
    }

    public void setValue(CharSequence charSequence) {
        this.string = charSequence;
        this.stringRes = 0;
        this.pluralRes = 0;
    }

    public void setValue(int i) {
        setValue(i, null);
    }

    public void setValue(int i, Object[] objArr) {
        if (i != 0) {
            this.stringRes = i;
            this.formatArgs = objArr;
            this.string = null;
            this.pluralRes = 0;
            return;
        }
        handleInvalidStringRes();
    }

    private void handleInvalidStringRes() {
        if (this.hasDefault) {
            int i = this.defaultStringRes;
            if (i != 0) {
                setValue(i);
                return;
            } else {
                setValue(this.defaultString);
                return;
            }
        }
        throw new IllegalArgumentException("0 is an invalid value for required strings.");
    }

    public void setValue(int i, int i2, Object[] objArr) {
        if (i != 0) {
            this.pluralRes = i;
            this.quantity = i2;
            this.formatArgs = objArr;
            this.string = null;
            this.stringRes = 0;
            return;
        }
        handleInvalidStringRes();
    }

    public CharSequence toString(Context context) {
        if (this.pluralRes != 0) {
            if (this.formatArgs != null) {
                return context.getResources().getQuantityString(this.pluralRes, this.quantity, this.formatArgs);
            }
            return context.getResources().getQuantityString(this.pluralRes, this.quantity);
        }
        if (this.stringRes != 0) {
            if (this.formatArgs != null) {
                return context.getResources().getString(this.stringRes, this.formatArgs);
            }
            return context.getResources().getText(this.stringRes);
        }
        return this.string;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringAttributeData)) {
            return false;
        }
        StringAttributeData stringAttributeData = (StringAttributeData) obj;
        if (this.stringRes != stringAttributeData.stringRes || this.pluralRes != stringAttributeData.pluralRes || this.quantity != stringAttributeData.quantity) {
            return false;
        }
        CharSequence charSequence = this.string;
        if (charSequence == null ? stringAttributeData.string == null : charSequence.equals(stringAttributeData.string)) {
            return Arrays.equals(this.formatArgs, stringAttributeData.formatArgs);
        }
        return false;
    }

    public int hashCode() {
        CharSequence charSequence = this.string;
        return ((((((((charSequence != null ? charSequence.hashCode() : 0) * 31) + this.stringRes) * 31) + this.pluralRes) * 31) + this.quantity) * 31) + Arrays.hashCode(this.formatArgs);
    }
}
