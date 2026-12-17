package com.cccis.cccone.rfmobilx.feature.common.pdf;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PDFModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "", "id", "", LinkHeader.Parameters.Title, "fileName", "pdfDocument", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getFileName", "getPdfDocument", "()Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFDocumentModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$common", "$serializer", "Companion", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PDFModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String fileName;
    private final String id;
    private final PDFDocumentModel pdfDocument;
    private final String title;

    public static /* synthetic */ PDFModel copy$default(PDFModel pDFModel, String str, String str2, String str3, PDFDocumentModel pDFDocumentModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pDFModel.id;
        }
        if ((i & 2) != 0) {
            str2 = pDFModel.title;
        }
        if ((i & 4) != 0) {
            str3 = pDFModel.fileName;
        }
        if ((i & 8) != 0) {
            pDFDocumentModel = pDFModel.pdfDocument;
        }
        return pDFModel.copy(str, str2, str3, pDFDocumentModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PDFDocumentModel getPdfDocument() {
        return this.pdfDocument;
    }

    public final PDFModel copy(String id, String title, String fileName, PDFDocumentModel pdfDocument) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new PDFModel(id, title, fileName, pdfDocument);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PDFModel)) {
            return false;
        }
        PDFModel pDFModel = (PDFModel) other;
        return Intrinsics.areEqual(this.id, pDFModel.id) && Intrinsics.areEqual(this.title, pDFModel.title) && Intrinsics.areEqual(this.fileName, pDFModel.fileName) && Intrinsics.areEqual(this.pdfDocument, pDFModel.pdfDocument);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.fileName.hashCode()) * 31;
        PDFDocumentModel pDFDocumentModel = this.pdfDocument;
        return iHashCode + (pDFDocumentModel == null ? 0 : pDFDocumentModel.hashCode());
    }

    public String toString() {
        return "PDFModel(id=" + this.id + ", title=" + this.title + ", fileName=" + this.fileName + ", pdfDocument=" + this.pdfDocument + ")";
    }

    /* JADX INFO: compiled from: PDFModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PDFModel> serializer() {
            return PDFModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PDFModel(int i, String str, String str2, String str3, PDFDocumentModel pDFDocumentModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (5 != (i & 5)) {
            PluginExceptionsKt.throwMissingFieldException(i, 5, PDFModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        if ((i & 2) == 0) {
            this.title = "PDF";
        } else {
            this.title = str2;
        }
        this.fileName = str3;
        if ((i & 8) == 0) {
            this.pdfDocument = null;
        } else {
            this.pdfDocument = pDFDocumentModel;
        }
    }

    public PDFModel(String id, String title, String fileName, PDFDocumentModel pDFDocumentModel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.id = id;
        this.title = title;
        this.fileName = fileName;
        this.pdfDocument = pDFDocumentModel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$common(PDFModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.title, "PDF")) {
            output.encodeStringElement(serialDesc, 1, self.title);
        }
        output.encodeStringElement(serialDesc, 2, self.fileName);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.pdfDocument == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, PDFDocumentModel$$serializer.INSTANCE, self.pdfDocument);
    }

    public final String getId() {
        return this.id;
    }

    public /* synthetic */ PDFModel(String str, String str2, String str3, PDFDocumentModel pDFDocumentModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "PDF" : str2, str3, (i & 8) != 0 ? null : pDFDocumentModel);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final PDFDocumentModel getPdfDocument() {
        return this.pdfDocument;
    }
}
