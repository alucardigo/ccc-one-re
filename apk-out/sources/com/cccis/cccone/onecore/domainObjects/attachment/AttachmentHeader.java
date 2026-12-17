package com.cccis.cccone.onecore.domainObjects.attachment;

import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: compiled from: AttachmentHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 l2\u00020\u0001:\u0002klB\u008f\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"Bû\u0001\b\u0010\u0012\u0006\u0010#\u001a\u00020\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010%¢\u0006\u0004\b!\u0010&J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u00105J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010=J\u0010\u0010T\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bHÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\u0098\u0002\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010 \u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010^J\u0014\u0010_\u001a\u00020\u00032\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010a\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010b\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\u00002\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020iH\u0001¢\u0006\u0002\bjR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010'R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010)R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010)R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010)R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010>\u001a\u0004\b\u0016\u0010=R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u00102\u001a\u0004\b?\u00101R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u0010)R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010)R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010'R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010'R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010'R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010)R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010'R\u0011\u0010E\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bE\u0010'¨\u0006m"}, d2 = {"Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "", "isSentExternally", "", "repairPhaseName", "", "label", "isVisibleCustomer", "classification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "tagType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeaderTagType;", "internalAttachmentTypeCode", "workFileID", "", SessionData.INIT_METADATA, "attachmentSizeKB", "", "extension", "createDateTime", "Lkotlinx/datetime/LocalDateTime;", "guid", "isPrimary", "invoiceID", "notes", "description", "parts", "", "isPhoto", "isPdfDocument", "isDocumentAttachment", "originalFileName", "isDirty", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ZLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeaderTagType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/lang/String;ZLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeaderTagType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "()Z", "getRepairPhaseName", "()Ljava/lang/String;", "getLabel", "getClassification", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getTagType", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeaderTagType;", "getInternalAttachmentTypeCode", "getWorkFileID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMetadata", "getAttachmentSizeKB", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getExtension", "getCreateDateTime$annotations", "()V", "getCreateDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getGuid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInvoiceID", "getNotes", "getDescription", "getParts", "()Ljava/util/List;", "getOriginalFileName", "isChecklistPhoto", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "(ZLjava/lang/String;Ljava/lang/String;ZLcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeaderTagType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZZLjava/lang/String;Z)Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class AttachmentHeader {
    private final Integer attachmentSizeKB;
    private final AttachmentClassificationType classification;
    private final LocalDateTime createDateTime;
    private final String description;
    private final String extension;
    private final String guid;
    private final String internalAttachmentTypeCode;
    private final Long invoiceID;
    private final boolean isDirty;
    private final boolean isDocumentAttachment;
    private final boolean isPdfDocument;
    private final boolean isPhoto;
    private final Boolean isPrimary;
    private final boolean isSentExternally;
    private final boolean isVisibleCustomer;
    private final String label;
    private final String metadata;
    private final String notes;
    private final String originalFileName;
    private final List<String> parts;
    private final String repairPhaseName;
    private final AttachmentHeaderTagType tagType;
    private final Long workFileID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentHeader._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentHeader._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentHeader._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AttachmentHeader._childSerializers$_anonymous_$2();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return AttachmentHeaderTagType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttachmentHeader copy$default(AttachmentHeader attachmentHeader, boolean z, String str, String str2, boolean z2, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str3, Long l, String str4, Integer num, String str5, LocalDateTime localDateTime, String str6, Boolean bool, Long l2, String str7, String str8, List list, boolean z3, boolean z4, boolean z5, String str9, boolean z6, int i, Object obj) {
        boolean z7;
        String str10;
        boolean z8 = (i & 1) != 0 ? attachmentHeader.isSentExternally : z;
        String str11 = (i & 2) != 0 ? attachmentHeader.repairPhaseName : str;
        String str12 = (i & 4) != 0 ? attachmentHeader.label : str2;
        boolean z9 = (i & 8) != 0 ? attachmentHeader.isVisibleCustomer : z2;
        AttachmentClassificationType attachmentClassificationType2 = (i & 16) != 0 ? attachmentHeader.classification : attachmentClassificationType;
        AttachmentHeaderTagType attachmentHeaderTagType2 = (i & 32) != 0 ? attachmentHeader.tagType : attachmentHeaderTagType;
        String str13 = (i & 64) != 0 ? attachmentHeader.internalAttachmentTypeCode : str3;
        Long l3 = (i & 128) != 0 ? attachmentHeader.workFileID : l;
        String str14 = (i & 256) != 0 ? attachmentHeader.metadata : str4;
        Integer num2 = (i & 512) != 0 ? attachmentHeader.attachmentSizeKB : num;
        String str15 = (i & 1024) != 0 ? attachmentHeader.extension : str5;
        LocalDateTime localDateTime2 = (i & 2048) != 0 ? attachmentHeader.createDateTime : localDateTime;
        String str16 = (i & 4096) != 0 ? attachmentHeader.guid : str6;
        Boolean bool2 = (i & 8192) != 0 ? attachmentHeader.isPrimary : bool;
        boolean z10 = z8;
        Long l4 = (i & 16384) != 0 ? attachmentHeader.invoiceID : l2;
        String str17 = (i & 32768) != 0 ? attachmentHeader.notes : str7;
        String str18 = (i & 65536) != 0 ? attachmentHeader.description : str8;
        List list2 = (i & 131072) != 0 ? attachmentHeader.parts : list;
        boolean z11 = (i & 262144) != 0 ? attachmentHeader.isPhoto : z3;
        boolean z12 = (i & 524288) != 0 ? attachmentHeader.isPdfDocument : z4;
        boolean z13 = (i & 1048576) != 0 ? attachmentHeader.isDocumentAttachment : z5;
        String str19 = (i & 2097152) != 0 ? attachmentHeader.originalFileName : str9;
        if ((i & 4194304) != 0) {
            str10 = str19;
            z7 = attachmentHeader.isDirty;
        } else {
            z7 = z6;
            str10 = str19;
        }
        return attachmentHeader.copy(z10, str11, str12, z9, attachmentClassificationType2, attachmentHeaderTagType2, str13, l3, str14, num2, str15, localDateTime2, str16, bool2, l4, str17, str18, list2, z11, z12, z13, str10, z7);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreateDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSentExternally() {
        return this.isSentExternally;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getAttachmentSizeKB() {
        return this.attachmentSizeKB;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final LocalDateTime getCreateDateTime() {
        return this.createDateTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component18() {
        return this.parts;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsPhoto() {
        return this.isPhoto;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsPdfDocument() {
        return this.isPdfDocument;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsDocumentAttachment() {
        return this.isDocumentAttachment;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsDirty() {
        return this.isDirty;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AttachmentHeaderTagType getTagType() {
        return this.tagType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getWorkFileID() {
        return this.workFileID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMetadata() {
        return this.metadata;
    }

    public final AttachmentHeader copy(boolean isSentExternally, String repairPhaseName, String label, boolean isVisibleCustomer, AttachmentClassificationType classification, AttachmentHeaderTagType tagType, String internalAttachmentTypeCode, Long workFileID, String metadata, Integer attachmentSizeKB, String extension, LocalDateTime createDateTime, String guid, Boolean isPrimary, Long invoiceID, String notes, String description, List<String> parts, boolean isPhoto, boolean isPdfDocument, boolean isDocumentAttachment, String originalFileName, boolean isDirty) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(parts, "parts");
        return new AttachmentHeader(isSentExternally, repairPhaseName, label, isVisibleCustomer, classification, tagType, internalAttachmentTypeCode, workFileID, metadata, attachmentSizeKB, extension, createDateTime, guid, isPrimary, invoiceID, notes, description, parts, isPhoto, isPdfDocument, isDocumentAttachment, originalFileName, isDirty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentHeader)) {
            return false;
        }
        AttachmentHeader attachmentHeader = (AttachmentHeader) other;
        return this.isSentExternally == attachmentHeader.isSentExternally && Intrinsics.areEqual(this.repairPhaseName, attachmentHeader.repairPhaseName) && Intrinsics.areEqual(this.label, attachmentHeader.label) && this.isVisibleCustomer == attachmentHeader.isVisibleCustomer && this.classification == attachmentHeader.classification && this.tagType == attachmentHeader.tagType && Intrinsics.areEqual(this.internalAttachmentTypeCode, attachmentHeader.internalAttachmentTypeCode) && Intrinsics.areEqual(this.workFileID, attachmentHeader.workFileID) && Intrinsics.areEqual(this.metadata, attachmentHeader.metadata) && Intrinsics.areEqual(this.attachmentSizeKB, attachmentHeader.attachmentSizeKB) && Intrinsics.areEqual(this.extension, attachmentHeader.extension) && Intrinsics.areEqual(this.createDateTime, attachmentHeader.createDateTime) && Intrinsics.areEqual(this.guid, attachmentHeader.guid) && Intrinsics.areEqual(this.isPrimary, attachmentHeader.isPrimary) && Intrinsics.areEqual(this.invoiceID, attachmentHeader.invoiceID) && Intrinsics.areEqual(this.notes, attachmentHeader.notes) && Intrinsics.areEqual(this.description, attachmentHeader.description) && Intrinsics.areEqual(this.parts, attachmentHeader.parts) && this.isPhoto == attachmentHeader.isPhoto && this.isPdfDocument == attachmentHeader.isPdfDocument && this.isDocumentAttachment == attachmentHeader.isDocumentAttachment && Intrinsics.areEqual(this.originalFileName, attachmentHeader.originalFileName) && this.isDirty == attachmentHeader.isDirty;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSentExternally) * 31;
        String str = this.repairPhaseName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isVisibleCustomer)) * 31;
        AttachmentClassificationType attachmentClassificationType = this.classification;
        int iHashCode4 = (iHashCode3 + (attachmentClassificationType == null ? 0 : attachmentClassificationType.hashCode())) * 31;
        AttachmentHeaderTagType attachmentHeaderTagType = this.tagType;
        int iHashCode5 = (iHashCode4 + (attachmentHeaderTagType == null ? 0 : attachmentHeaderTagType.hashCode())) * 31;
        String str3 = this.internalAttachmentTypeCode;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.workFileID;
        int iHashCode7 = (iHashCode6 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.metadata;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.attachmentSizeKB;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.extension;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LocalDateTime localDateTime = this.createDateTime;
        int iHashCode11 = (((iHashCode10 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + this.guid.hashCode()) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.invoiceID;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.notes;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.description;
        int iHashCode15 = (((((((((iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.parts.hashCode()) * 31) + Boolean.hashCode(this.isPhoto)) * 31) + Boolean.hashCode(this.isPdfDocument)) * 31) + Boolean.hashCode(this.isDocumentAttachment)) * 31;
        String str8 = this.originalFileName;
        return ((iHashCode15 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.hashCode(this.isDirty);
    }

    public String toString() {
        return "AttachmentHeader(isSentExternally=" + this.isSentExternally + ", repairPhaseName=" + this.repairPhaseName + ", label=" + this.label + ", isVisibleCustomer=" + this.isVisibleCustomer + ", classification=" + this.classification + ", tagType=" + this.tagType + ", internalAttachmentTypeCode=" + this.internalAttachmentTypeCode + ", workFileID=" + this.workFileID + ", metadata=" + this.metadata + ", attachmentSizeKB=" + this.attachmentSizeKB + ", extension=" + this.extension + ", createDateTime=" + this.createDateTime + ", guid=" + this.guid + ", isPrimary=" + this.isPrimary + ", invoiceID=" + this.invoiceID + ", notes=" + this.notes + ", description=" + this.description + ", parts=" + this.parts + ", isPhoto=" + this.isPhoto + ", isPdfDocument=" + this.isPdfDocument + ", isDocumentAttachment=" + this.isDocumentAttachment + ", originalFileName=" + this.originalFileName + ", isDirty=" + this.isDirty + ")";
    }

    /* JADX INFO: compiled from: AttachmentHeader.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AttachmentHeader> serializer() {
            return AttachmentHeader$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ AttachmentHeader(int i, boolean z, String str, String str2, boolean z2, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str3, Long l, String str4, Integer num, String str5, LocalDateTime localDateTime, String str6, Boolean bool, Long l2, String str7, String str8, List list, boolean z3, boolean z4, boolean z5, String str9, boolean z6, SerializationConstructorMarker serializationConstructorMarker) {
        if (4096 != (i & 4096)) {
            PluginExceptionsKt.throwMissingFieldException(i, 4096, AttachmentHeader$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.isSentExternally = false;
        } else {
            this.isSentExternally = z;
        }
        if ((i & 2) == 0) {
            this.repairPhaseName = null;
        } else {
            this.repairPhaseName = str;
        }
        if ((i & 4) == 0) {
            this.label = null;
        } else {
            this.label = str2;
        }
        if ((i & 8) == 0) {
            this.isVisibleCustomer = false;
        } else {
            this.isVisibleCustomer = z2;
        }
        if ((i & 16) == 0) {
            this.classification = null;
        } else {
            this.classification = attachmentClassificationType;
        }
        if ((i & 32) == 0) {
            this.tagType = null;
        } else {
            this.tagType = attachmentHeaderTagType;
        }
        if ((i & 64) == 0) {
            this.internalAttachmentTypeCode = null;
        } else {
            this.internalAttachmentTypeCode = str3;
        }
        if ((i & 128) == 0) {
            this.workFileID = null;
        } else {
            this.workFileID = l;
        }
        if ((i & 256) == 0) {
            this.metadata = null;
        } else {
            this.metadata = str4;
        }
        if ((i & 512) == 0) {
            this.attachmentSizeKB = null;
        } else {
            this.attachmentSizeKB = num;
        }
        if ((i & 1024) == 0) {
            this.extension = null;
        } else {
            this.extension = str5;
        }
        if ((i & 2048) == 0) {
            this.createDateTime = null;
        } else {
            this.createDateTime = localDateTime;
        }
        this.guid = str6;
        if ((i & 8192) == 0) {
            this.isPrimary = null;
        } else {
            this.isPrimary = bool;
        }
        if ((i & 16384) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l2;
        }
        if ((32768 & i) == 0) {
            this.notes = null;
        } else {
            this.notes = str7;
        }
        if ((65536 & i) == 0) {
            this.description = null;
        } else {
            this.description = str8;
        }
        this.parts = (131072 & i) == 0 ? CollectionsKt.emptyList() : list;
        if ((262144 & i) == 0) {
            this.isPhoto = false;
        } else {
            this.isPhoto = z3;
        }
        if ((524288 & i) == 0) {
            this.isPdfDocument = false;
        } else {
            this.isPdfDocument = z4;
        }
        if ((1048576 & i) == 0) {
            this.isDocumentAttachment = false;
        } else {
            this.isDocumentAttachment = z5;
        }
        if ((2097152 & i) == 0) {
            this.originalFileName = null;
        } else {
            this.originalFileName = str9;
        }
        if ((i & 4194304) == 0) {
            this.isDirty = false;
        } else {
            this.isDirty = z6;
        }
    }

    public AttachmentHeader(boolean z, String str, String str2, boolean z2, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str3, Long l, String str4, Integer num, String str5, LocalDateTime localDateTime, String guid, Boolean bool, Long l2, String str6, String str7, List<String> parts, boolean z3, boolean z4, boolean z5, String str8, boolean z6) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.isSentExternally = z;
        this.repairPhaseName = str;
        this.label = str2;
        this.isVisibleCustomer = z2;
        this.classification = attachmentClassificationType;
        this.tagType = attachmentHeaderTagType;
        this.internalAttachmentTypeCode = str3;
        this.workFileID = l;
        this.metadata = str4;
        this.attachmentSizeKB = num;
        this.extension = str5;
        this.createDateTime = localDateTime;
        this.guid = guid;
        this.isPrimary = bool;
        this.invoiceID = l2;
        this.notes = str6;
        this.description = str7;
        this.parts = parts;
        this.isPhoto = z3;
        this.isPdfDocument = z4;
        this.isDocumentAttachment = z5;
        this.originalFileName = str8;
        this.isDirty = z6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(AttachmentHeader self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.isSentExternally) {
            output.encodeBooleanElement(serialDesc, 0, self.isSentExternally);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairPhaseName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.repairPhaseName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.label != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.label);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isVisibleCustomer) {
            output.encodeBooleanElement(serialDesc, 3, self.isVisibleCustomer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.classification != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.classification);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.tagType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.tagType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.internalAttachmentTypeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.internalAttachmentTypeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.workFileID != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.workFileID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.metadata != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.metadata);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.attachmentSizeKB != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.attachmentSizeKB);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.extension != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.extension);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.createDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.createDateTime);
        }
        output.encodeStringElement(serialDesc, 12, self.guid);
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.isPrimary != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, BooleanSerializer.INSTANCE, self.isPrimary);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.notes != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.notes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || !Intrinsics.areEqual(self.parts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.parts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.isPhoto) {
            output.encodeBooleanElement(serialDesc, 18, self.isPhoto);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.isPdfDocument) {
            output.encodeBooleanElement(serialDesc, 19, self.isPdfDocument);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.isDocumentAttachment) {
            output.encodeBooleanElement(serialDesc, 20, self.isDocumentAttachment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.originalFileName != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, StringSerializer.INSTANCE, self.originalFileName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.isDirty) {
            output.encodeBooleanElement(serialDesc, 22, self.isDirty);
        }
    }

    public final boolean isSentExternally() {
        return this.isSentExternally;
    }

    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean isVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final AttachmentHeaderTagType getTagType() {
        return this.tagType;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final Long getWorkFileID() {
        return this.workFileID;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final Integer getAttachmentSizeKB() {
        return this.attachmentSizeKB;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final LocalDateTime getCreateDateTime() {
        return this.createDateTime;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getDescription() {
        return this.description;
    }

    public /* synthetic */ AttachmentHeader(boolean z, String str, String str2, boolean z2, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str3, Long l, String str4, Integer num, String str5, LocalDateTime localDateTime, String str6, Boolean bool, Long l2, String str7, String str8, List list, boolean z3, boolean z4, boolean z5, String str9, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : attachmentClassificationType, (i & 32) != 0 ? null : attachmentHeaderTagType, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : num, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : localDateTime, str6, (i & 8192) != 0 ? null : bool, (i & 16384) != 0 ? null : l2, (32768 & i) != 0 ? null : str7, (65536 & i) != 0 ? null : str8, (131072 & i) != 0 ? CollectionsKt.emptyList() : list, (262144 & i) != 0 ? false : z3, (524288 & i) != 0 ? false : z4, (1048576 & i) != 0 ? false : z5, (2097152 & i) != 0 ? null : str9, (i & 4194304) != 0 ? false : z6);
    }

    public final List<String> getParts() {
        return this.parts;
    }

    public final boolean isPhoto() {
        return this.isPhoto;
    }

    public final boolean isPdfDocument() {
        return this.isPdfDocument;
    }

    public final boolean isDocumentAttachment() {
        return this.isDocumentAttachment;
    }

    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    public final boolean isDirty() {
        return this.isDirty;
    }

    public final boolean isChecklistPhoto() {
        String str = this.internalAttachmentTypeCode;
        if (str == null) {
            str = "";
        }
        return Intrinsics.areEqual(str, "S");
    }
}
