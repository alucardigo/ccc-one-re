package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256Bu\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011Bw\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003Jy\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007HÆ\u0001J\u0014\u0010(\u001a\u00020\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001b¨\u00067"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "", "attachment", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "classification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "isDeleteEnabled", "", "isRetakeEnabled", "isFavoritesEnabled", "isEditPhotoEnabled", "isDeleteVisible", "isRetakeVisible", "isShareItemVisible", "isFavoritesVisible", "isEditPhotoVisible", "<init>", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZZZZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;ZZZZZZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAttachment", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "getClassification", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfilePhotoModel {
    private final AttachmentHeader attachment;
    private final AttachmentClassificationType classification;
    private final boolean isDeleteEnabled;
    private final boolean isDeleteVisible;
    private final boolean isEditPhotoEnabled;
    private final boolean isEditPhotoVisible;
    private final boolean isFavoritesEnabled;
    private final boolean isFavoritesVisible;
    private final boolean isRetakeEnabled;
    private final boolean isRetakeVisible;
    private final boolean isShareItemVisible;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfilePhotoModel._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AttachmentClassificationType.INSTANCE.serializer();
    }

    public static /* synthetic */ WorkfilePhotoModel copy$default(WorkfilePhotoModel workfilePhotoModel, AttachmentHeader attachmentHeader, AttachmentClassificationType attachmentClassificationType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, Object obj) {
        if ((i & 1) != 0) {
            attachmentHeader = workfilePhotoModel.attachment;
        }
        if ((i & 2) != 0) {
            attachmentClassificationType = workfilePhotoModel.classification;
        }
        if ((i & 4) != 0) {
            z = workfilePhotoModel.isDeleteEnabled;
        }
        if ((i & 8) != 0) {
            z2 = workfilePhotoModel.isRetakeEnabled;
        }
        if ((i & 16) != 0) {
            z3 = workfilePhotoModel.isFavoritesEnabled;
        }
        if ((i & 32) != 0) {
            z4 = workfilePhotoModel.isEditPhotoEnabled;
        }
        if ((i & 64) != 0) {
            z5 = workfilePhotoModel.isDeleteVisible;
        }
        if ((i & 128) != 0) {
            z6 = workfilePhotoModel.isRetakeVisible;
        }
        if ((i & 256) != 0) {
            z7 = workfilePhotoModel.isShareItemVisible;
        }
        if ((i & 512) != 0) {
            z8 = workfilePhotoModel.isFavoritesVisible;
        }
        if ((i & 1024) != 0) {
            z9 = workfilePhotoModel.isEditPhotoVisible;
        }
        boolean z10 = z8;
        boolean z11 = z9;
        boolean z12 = z6;
        boolean z13 = z7;
        boolean z14 = z4;
        boolean z15 = z5;
        boolean z16 = z3;
        boolean z17 = z;
        return workfilePhotoModel.copy(attachmentHeader, attachmentClassificationType, z17, z2, z16, z14, z15, z12, z13, z10, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AttachmentHeader getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsFavoritesVisible() {
        return this.isFavoritesVisible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsEditPhotoVisible() {
        return this.isEditPhotoVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDeleteEnabled() {
        return this.isDeleteEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsRetakeEnabled() {
        return this.isRetakeEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsFavoritesEnabled() {
        return this.isFavoritesEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEditPhotoEnabled() {
        return this.isEditPhotoEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsDeleteVisible() {
        return this.isDeleteVisible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsRetakeVisible() {
        return this.isRetakeVisible;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsShareItemVisible() {
        return this.isShareItemVisible;
    }

    public final WorkfilePhotoModel copy(AttachmentHeader attachment, AttachmentClassificationType classification, boolean isDeleteEnabled, boolean isRetakeEnabled, boolean isFavoritesEnabled, boolean isEditPhotoEnabled, boolean isDeleteVisible, boolean isRetakeVisible, boolean isShareItemVisible, boolean isFavoritesVisible, boolean isEditPhotoVisible) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        return new WorkfilePhotoModel(attachment, classification, isDeleteEnabled, isRetakeEnabled, isFavoritesEnabled, isEditPhotoEnabled, isDeleteVisible, isRetakeVisible, isShareItemVisible, isFavoritesVisible, isEditPhotoVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfilePhotoModel)) {
            return false;
        }
        WorkfilePhotoModel workfilePhotoModel = (WorkfilePhotoModel) other;
        return Intrinsics.areEqual(this.attachment, workfilePhotoModel.attachment) && this.classification == workfilePhotoModel.classification && this.isDeleteEnabled == workfilePhotoModel.isDeleteEnabled && this.isRetakeEnabled == workfilePhotoModel.isRetakeEnabled && this.isFavoritesEnabled == workfilePhotoModel.isFavoritesEnabled && this.isEditPhotoEnabled == workfilePhotoModel.isEditPhotoEnabled && this.isDeleteVisible == workfilePhotoModel.isDeleteVisible && this.isRetakeVisible == workfilePhotoModel.isRetakeVisible && this.isShareItemVisible == workfilePhotoModel.isShareItemVisible && this.isFavoritesVisible == workfilePhotoModel.isFavoritesVisible && this.isEditPhotoVisible == workfilePhotoModel.isEditPhotoVisible;
    }

    public int hashCode() {
        AttachmentHeader attachmentHeader = this.attachment;
        return ((((((((((((((((((((attachmentHeader == null ? 0 : attachmentHeader.hashCode()) * 31) + this.classification.hashCode()) * 31) + Boolean.hashCode(this.isDeleteEnabled)) * 31) + Boolean.hashCode(this.isRetakeEnabled)) * 31) + Boolean.hashCode(this.isFavoritesEnabled)) * 31) + Boolean.hashCode(this.isEditPhotoEnabled)) * 31) + Boolean.hashCode(this.isDeleteVisible)) * 31) + Boolean.hashCode(this.isRetakeVisible)) * 31) + Boolean.hashCode(this.isShareItemVisible)) * 31) + Boolean.hashCode(this.isFavoritesVisible)) * 31) + Boolean.hashCode(this.isEditPhotoVisible);
    }

    public String toString() {
        return "WorkfilePhotoModel(attachment=" + this.attachment + ", classification=" + this.classification + ", isDeleteEnabled=" + this.isDeleteEnabled + ", isRetakeEnabled=" + this.isRetakeEnabled + ", isFavoritesEnabled=" + this.isFavoritesEnabled + ", isEditPhotoEnabled=" + this.isEditPhotoEnabled + ", isDeleteVisible=" + this.isDeleteVisible + ", isRetakeVisible=" + this.isRetakeVisible + ", isShareItemVisible=" + this.isShareItemVisible + ", isFavoritesVisible=" + this.isFavoritesVisible + ", isEditPhotoVisible=" + this.isEditPhotoVisible + ")";
    }

    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfilePhotoModel> serializer() {
            return WorkfilePhotoModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfilePhotoModel(int i, AttachmentHeader attachmentHeader, AttachmentClassificationType attachmentClassificationType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, WorkfilePhotoModel$$serializer.INSTANCE.getDescriptor());
        }
        this.attachment = (i & 1) == 0 ? null : attachmentHeader;
        this.classification = attachmentClassificationType;
        if ((i & 4) == 0) {
            this.isDeleteEnabled = true;
        } else {
            this.isDeleteEnabled = z;
        }
        if ((i & 8) == 0) {
            this.isRetakeEnabled = true;
        } else {
            this.isRetakeEnabled = z2;
        }
        if ((i & 16) == 0) {
            this.isFavoritesEnabled = false;
        } else {
            this.isFavoritesEnabled = z3;
        }
        if ((i & 32) == 0) {
            this.isEditPhotoEnabled = false;
        } else {
            this.isEditPhotoEnabled = z4;
        }
        if ((i & 64) == 0) {
            this.isDeleteVisible = true;
        } else {
            this.isDeleteVisible = z5;
        }
        if ((i & 128) == 0) {
            this.isRetakeVisible = true;
        } else {
            this.isRetakeVisible = z6;
        }
        if ((i & 256) == 0) {
            this.isShareItemVisible = true;
        } else {
            this.isShareItemVisible = z7;
        }
        if ((i & 512) == 0) {
            this.isFavoritesVisible = false;
        } else {
            this.isFavoritesVisible = z8;
        }
        if ((i & 1024) == 0) {
            this.isEditPhotoVisible = false;
        } else {
            this.isEditPhotoVisible = z9;
        }
    }

    public WorkfilePhotoModel(AttachmentHeader attachmentHeader, AttachmentClassificationType classification, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(classification, "classification");
        this.attachment = attachmentHeader;
        this.classification = classification;
        this.isDeleteEnabled = z;
        this.isRetakeEnabled = z2;
        this.isFavoritesEnabled = z3;
        this.isEditPhotoEnabled = z4;
        this.isDeleteVisible = z5;
        this.isRetakeVisible = z6;
        this.isShareItemVisible = z7;
        this.isFavoritesVisible = z8;
        this.isEditPhotoVisible = z9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(WorkfilePhotoModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.attachment != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, AttachmentHeader$$serializer.INSTANCE, self.attachment);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.classification);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !self.isDeleteEnabled) {
            output.encodeBooleanElement(serialDesc, 2, self.isDeleteEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.isRetakeEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.isRetakeEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isFavoritesEnabled) {
            output.encodeBooleanElement(serialDesc, 4, self.isFavoritesEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isEditPhotoEnabled) {
            output.encodeBooleanElement(serialDesc, 5, self.isEditPhotoEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.isDeleteVisible) {
            output.encodeBooleanElement(serialDesc, 6, self.isDeleteVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !self.isRetakeVisible) {
            output.encodeBooleanElement(serialDesc, 7, self.isRetakeVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !self.isShareItemVisible) {
            output.encodeBooleanElement(serialDesc, 8, self.isShareItemVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isFavoritesVisible) {
            output.encodeBooleanElement(serialDesc, 9, self.isFavoritesVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isEditPhotoVisible) {
            output.encodeBooleanElement(serialDesc, 10, self.isEditPhotoVisible);
        }
    }

    public /* synthetic */ WorkfilePhotoModel(AttachmentHeader attachmentHeader, AttachmentClassificationType attachmentClassificationType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : attachmentHeader, attachmentClassificationType, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4, (i & 64) != 0 ? true : z5, (i & 128) != 0 ? true : z6, (i & 256) != 0 ? true : z7, (i & 512) != 0 ? false : z8, (i & 1024) != 0 ? false : z9);
    }

    public final AttachmentHeader getAttachment() {
        return this.attachment;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final boolean isDeleteEnabled() {
        return this.isDeleteEnabled;
    }

    public final boolean isRetakeEnabled() {
        return this.isRetakeEnabled;
    }

    public final boolean isFavoritesEnabled() {
        return this.isFavoritesEnabled;
    }

    public final boolean isEditPhotoEnabled() {
        return this.isEditPhotoEnabled;
    }

    public final boolean isDeleteVisible() {
        return this.isDeleteVisible;
    }

    public final boolean isRetakeVisible() {
        return this.isRetakeVisible;
    }

    public final boolean isShareItemVisible() {
        return this.isShareItemVisible;
    }

    public final boolean isFavoritesVisible() {
        return this.isFavoritesVisible;
    }

    public final boolean isEditPhotoVisible() {
        return this.isEditPhotoVisible;
    }
}
