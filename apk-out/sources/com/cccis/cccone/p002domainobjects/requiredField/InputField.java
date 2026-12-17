package com.cccis.cccone.p002domainobjects.requiredField;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputField.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010!R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010!R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010!R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010)\u001a\u0004\b*\u0010(R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001d¨\u0006-"}, d2 = {"Lcom/cccis/cccone/domainobjects/requiredField/InputField;", "Ljava/io/Serializable;", "id", "", "categoryID", "key", "", "name", "path", "description", "isRequired", "", "isSystemRequired", "isCompanyRequired", "dataType", "validationRegex", "minimumValue", "", "maximumValue", "maximumLength", "minimumLength", "validationErrorMessage", "modifiedDateTime", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZILjava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getCategoryID", "getKey", "()Ljava/lang/String;", "getName", "getPath", "getDescription", "()Z", "getDataType", "getValidationRegex", "getMinimumValue", "()Ljava/lang/Number;", "getMaximumValue", "getMaximumLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinimumLength", "getValidationErrorMessage", "getModifiedDateTime", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InputField implements Serializable {
    private final int categoryID;
    private final int dataType;
    private final String description;
    private final int id;
    private final boolean isCompanyRequired;
    private final boolean isRequired;
    private final boolean isSystemRequired;
    private final String key;
    private final Integer maximumLength;
    private final Number maximumValue;
    private final Integer minimumLength;
    private final Number minimumValue;
    private final String modifiedDateTime;
    private final String name;
    private final String path;
    private final String validationErrorMessage;
    private final String validationRegex;

    public InputField(int i, int i2, String key, String name, String path, String str, boolean z, boolean z2, boolean z3, int i3, String str2, Number number, Number number2, Integer num, Integer num2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        this.id = i;
        this.categoryID = i2;
        this.key = key;
        this.name = name;
        this.path = path;
        this.description = str;
        this.isRequired = z;
        this.isSystemRequired = z2;
        this.isCompanyRequired = z3;
        this.dataType = i3;
        this.validationRegex = str2;
        this.minimumValue = number;
        this.maximumValue = number2;
        this.maximumLength = num;
        this.minimumLength = num2;
        this.validationErrorMessage = str3;
        this.modifiedDateTime = str4;
    }

    public final int getId() {
        return this.id;
    }

    public final int getCategoryID() {
        return this.categoryID;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* JADX INFO: renamed from: isSystemRequired, reason: from getter */
    public final boolean getIsSystemRequired() {
        return this.isSystemRequired;
    }

    /* JADX INFO: renamed from: isCompanyRequired, reason: from getter */
    public final boolean getIsCompanyRequired() {
        return this.isCompanyRequired;
    }

    public final int getDataType() {
        return this.dataType;
    }

    public final String getValidationRegex() {
        return this.validationRegex;
    }

    public final Number getMinimumValue() {
        return this.minimumValue;
    }

    public final Number getMaximumValue() {
        return this.maximumValue;
    }

    public final Integer getMaximumLength() {
        return this.maximumLength;
    }

    public final Integer getMinimumLength() {
        return this.minimumLength;
    }

    public final String getValidationErrorMessage() {
        return this.validationErrorMessage;
    }

    public final String getModifiedDateTime() {
        return this.modifiedDateTime;
    }
}
