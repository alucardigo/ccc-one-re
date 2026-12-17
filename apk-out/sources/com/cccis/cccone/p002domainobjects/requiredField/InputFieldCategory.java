package com.cccis.cccone.p002domainobjects.requiredField;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputFieldCategory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/cccis/cccone/domainobjects/requiredField/InputFieldCategory;", "Ljava/io/Serializable;", "id", "", "name", "", "action", "description", "modifiedDateTime", "fields", "", "Lcom/cccis/cccone/domainobjects/requiredField/InputField;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getAction", "getDescription", "getModifiedDateTime", "getFields", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InputFieldCategory implements Serializable {
    private final String action;
    private final String description;
    private final Map<String, InputField> fields;
    private final int id;
    private final String modifiedDateTime;
    private final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InputFieldCategory copy$default(InputFieldCategory inputFieldCategory, int i, String str, String str2, String str3, String str4, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = inputFieldCategory.id;
        }
        if ((i2 & 2) != 0) {
            str = inputFieldCategory.name;
        }
        if ((i2 & 4) != 0) {
            str2 = inputFieldCategory.action;
        }
        if ((i2 & 8) != 0) {
            str3 = inputFieldCategory.description;
        }
        if ((i2 & 16) != 0) {
            str4 = inputFieldCategory.modifiedDateTime;
        }
        if ((i2 & 32) != 0) {
            map = inputFieldCategory.fields;
        }
        String str5 = str4;
        Map map2 = map;
        return inputFieldCategory.copy(i, str, str2, str3, str5, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final Map<String, InputField> component6() {
        return this.fields;
    }

    public final InputFieldCategory copy(int id, String name, String action, String description, String modifiedDateTime, Map<String, InputField> fields) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(fields, "fields");
        return new InputFieldCategory(id, name, action, description, modifiedDateTime, fields);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputFieldCategory)) {
            return false;
        }
        InputFieldCategory inputFieldCategory = (InputFieldCategory) other;
        return this.id == inputFieldCategory.id && Intrinsics.areEqual(this.name, inputFieldCategory.name) && Intrinsics.areEqual(this.action, inputFieldCategory.action) && Intrinsics.areEqual(this.description, inputFieldCategory.description) && Intrinsics.areEqual(this.modifiedDateTime, inputFieldCategory.modifiedDateTime) && Intrinsics.areEqual(this.fields, inputFieldCategory.fields);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.action.hashCode()) * 31) + this.description.hashCode()) * 31) + this.modifiedDateTime.hashCode()) * 31) + this.fields.hashCode();
    }

    public String toString() {
        return "InputFieldCategory(id=" + this.id + ", name=" + this.name + ", action=" + this.action + ", description=" + this.description + ", modifiedDateTime=" + this.modifiedDateTime + ", fields=" + this.fields + ")";
    }

    public InputFieldCategory(int i, String name, String action, String description, String modifiedDateTime, Map<String, InputField> fields) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(fields, "fields");
        this.id = i;
        this.name = name;
        this.action = action;
        this.description = description;
        this.modifiedDateTime = modifiedDateTime;
        this.fields = fields;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final Map<String, InputField> getFields() {
        return this.fields;
    }
}
