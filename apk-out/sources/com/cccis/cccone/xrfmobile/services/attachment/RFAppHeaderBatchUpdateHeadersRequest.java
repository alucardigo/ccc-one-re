package com.cccis.cccone.xrfmobile.services.attachment;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: RFAppHeaderBatchUpdateHeadersRequest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B!\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0012\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/attachment/RFAppHeaderBatchUpdateHeadersRequest;", "", "workFileID", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "<init>", "(Ljava/lang/Long;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkFileID$annotations", "()V", "getWorkFileID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAttachments$annotations", "getAttachments", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/util/List;)Lcom/cccis/cccone/xrfmobile/services/attachment/RFAppHeaderBatchUpdateHeadersRequest;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RFAppHeaderBatchUpdateHeadersRequest {
    private final List<AttachmentHeader> attachments;
    private final Long workFileID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.xrfmobile.services.attachment.RFAppHeaderBatchUpdateHeadersRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFAppHeaderBatchUpdateHeadersRequest._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(AttachmentHeader$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RFAppHeaderBatchUpdateHeadersRequest copy$default(RFAppHeaderBatchUpdateHeadersRequest rFAppHeaderBatchUpdateHeadersRequest, Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = rFAppHeaderBatchUpdateHeadersRequest.workFileID;
        }
        if ((i & 2) != 0) {
            list = rFAppHeaderBatchUpdateHeadersRequest.attachments;
        }
        return rFAppHeaderBatchUpdateHeadersRequest.copy(l, list);
    }

    @SerialName("Attachments")
    public static /* synthetic */ void getAttachments$annotations() {
    }

    @SerialName("WorkFileID")
    public static /* synthetic */ void getWorkFileID$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getWorkFileID() {
        return this.workFileID;
    }

    public final List<AttachmentHeader> component2() {
        return this.attachments;
    }

    public final RFAppHeaderBatchUpdateHeadersRequest copy(Long workFileID, List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new RFAppHeaderBatchUpdateHeadersRequest(workFileID, attachments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RFAppHeaderBatchUpdateHeadersRequest)) {
            return false;
        }
        RFAppHeaderBatchUpdateHeadersRequest rFAppHeaderBatchUpdateHeadersRequest = (RFAppHeaderBatchUpdateHeadersRequest) other;
        return Intrinsics.areEqual(this.workFileID, rFAppHeaderBatchUpdateHeadersRequest.workFileID) && Intrinsics.areEqual(this.attachments, rFAppHeaderBatchUpdateHeadersRequest.attachments);
    }

    public int hashCode() {
        Long l = this.workFileID;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.attachments.hashCode();
    }

    public String toString() {
        return "RFAppHeaderBatchUpdateHeadersRequest(workFileID=" + this.workFileID + ", attachments=" + this.attachments + ")";
    }

    /* JADX INFO: compiled from: RFAppHeaderBatchUpdateHeadersRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/attachment/RFAppHeaderBatchUpdateHeadersRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/attachment/RFAppHeaderBatchUpdateHeadersRequest;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RFAppHeaderBatchUpdateHeadersRequest> serializer() {
            return RFAppHeaderBatchUpdateHeadersRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RFAppHeaderBatchUpdateHeadersRequest(int i, Long l, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, RFAppHeaderBatchUpdateHeadersRequest$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.workFileID = null;
        } else {
            this.workFileID = l;
        }
        this.attachments = list;
    }

    public RFAppHeaderBatchUpdateHeadersRequest(Long l, List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this.workFileID = l;
        this.attachments = attachments;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(RFAppHeaderBatchUpdateHeadersRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.workFileID != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.workFileID);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.attachments);
    }

    public /* synthetic */ RFAppHeaderBatchUpdateHeadersRequest(Long l, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, list);
    }

    public final Long getWorkFileID() {
        return this.workFileID;
    }

    public final List<AttachmentHeader> getAttachments() {
        return this.attachments;
    }
}
