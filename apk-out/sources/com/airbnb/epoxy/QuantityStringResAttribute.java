package com.airbnb.epoxy;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class QuantityStringResAttribute {
    private final Object[] formatArgs;
    private final int id;
    private final int quantity;

    public QuantityStringResAttribute(int i, int i2, Object[] objArr) {
        this.quantity = i2;
        this.id = i;
        this.formatArgs = objArr;
    }

    public QuantityStringResAttribute(int i, int i2) {
        this(i, i2, null);
    }

    public int getId() {
        return this.id;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public Object[] getFormatArgs() {
        return this.formatArgs;
    }

    public CharSequence toString(Context context) {
        Object[] objArr = this.formatArgs;
        if (objArr == null || objArr.length == 0) {
            return context.getResources().getQuantityString(this.id, this.quantity);
        }
        return context.getResources().getQuantityString(this.id, this.quantity, this.formatArgs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuantityStringResAttribute)) {
            return false;
        }
        QuantityStringResAttribute quantityStringResAttribute = (QuantityStringResAttribute) obj;
        if (this.id == quantityStringResAttribute.id && this.quantity == quantityStringResAttribute.quantity) {
            return Arrays.equals(this.formatArgs, quantityStringResAttribute.formatArgs);
        }
        return false;
    }

    public int hashCode() {
        return (((this.id * 31) + this.quantity) * 31) + Arrays.hashCode(this.formatArgs);
    }
}
