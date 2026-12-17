package com.cccis.cccone.p002domainobjects.jumpstart;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CentralReviewRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;", "", "source", "Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest$Source;", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest$Source;)V", "getSource", "()Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest$Source;", "Source", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CentralReviewRequest {
    private final Source source;

    /* JADX WARN: Multi-variable type inference failed */
    public CentralReviewRequest() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: compiled from: CentralReviewRequest.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest$Source;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Manual", "Auto", "getId", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Source implements Identifiable<String> {
        Manual("Manual"),
        Auto("Auto");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        Source(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }

        @Override // com.cccis.framework.core.common.objectmodel.Identifiable
        /* JADX INFO: renamed from: getId, reason: avoid collision after fix types in other method and from getter */
        public String getValue() {
            return this.value;
        }
    }

    public CentralReviewRequest(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
    }

    public /* synthetic */ CentralReviewRequest(Source source, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Source.Manual : source);
    }

    public final Source getSource() {
        return this.source;
    }
}
