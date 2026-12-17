package com.cccis.cccone.p002domainobjects;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EstimateDescriptionComponents.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateDescriptionComponent;", "", "stringLiteral", "", "<init>", "(Ljava/lang/String;)V", "id", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "shortName", "getShortName", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EstimateDescriptionComponent {
    private final String displayName;
    private final String id;
    private final String shortName;

    public EstimateDescriptionComponent(String stringLiteral) {
        Intrinsics.checkNotNullParameter(stringLiteral, "stringLiteral");
        List listSplit$default = StringsKt.split$default((CharSequence) stringLiteral, new String[]{","}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3) {
            this.id = (String) listSplit$default.get(0);
            this.displayName = (String) listSplit$default.get(1);
            this.shortName = (String) listSplit$default.get(2);
        } else {
            this.id = "";
            this.displayName = "";
            this.shortName = "";
        }
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getShortName() {
        return this.shortName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if ((other instanceof EstimateDescriptionComponent ? (EstimateDescriptionComponent) other : null) != null) {
            EstimateDescriptionComponent estimateDescriptionComponent = (EstimateDescriptionComponent) other;
            if (Intrinsics.areEqual(this.displayName, estimateDescriptionComponent.displayName) && Intrinsics.areEqual(this.shortName, estimateDescriptionComponent.shortName)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.displayName.hashCode() * 31) + this.shortName.hashCode();
    }

    public String toString() {
        return getClass().getSimpleName() + "(id=" + this.id + ", displayName=" + this.displayName + ", shortName=" + this.shortName + ")";
    }
}
