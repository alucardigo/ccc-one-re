package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import com.cccis.cccone.constants.EventNames;
import com.google.common.net.HttpHeaders;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nHÆ\u0003JM\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\nHÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R$\u0010\b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockErrorContentModel;", "id", "", "type", LinkHeader.Parameters.Title, "message", "buttonTitle", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTitle", "getMessage", "getButtonTitle", "getException$annotations", "()V", "getException", "()Ljava/lang/Exception;", "refresh", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockErrorContentModel implements ITimeClockErrorContentModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String buttonTitle;
    private final Exception exception;
    private final String id;
    private final String message;
    private final String title;
    private final String type;

    public static /* synthetic */ TimeClockErrorContentModel copy$default(TimeClockErrorContentModel timeClockErrorContentModel, String str, String str2, String str3, String str4, String str5, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeClockErrorContentModel.id;
        }
        if ((i & 2) != 0) {
            str2 = timeClockErrorContentModel.type;
        }
        if ((i & 4) != 0) {
            str3 = timeClockErrorContentModel.title;
        }
        if ((i & 8) != 0) {
            str4 = timeClockErrorContentModel.message;
        }
        if ((i & 16) != 0) {
            str5 = timeClockErrorContentModel.buttonTitle;
        }
        if ((i & 32) != 0) {
            exc = timeClockErrorContentModel.exception;
        }
        String str6 = str5;
        Exception exc2 = exc;
        return timeClockErrorContentModel.copy(str, str2, str3, str4, str6, exc2);
    }

    @Transient
    public static /* synthetic */ void getException$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    public final TimeClockErrorContentModel copy(String id, String type, String title, String message, String buttonTitle, Exception exception) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        return new TimeClockErrorContentModel(id, type, title, message, buttonTitle, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockErrorContentModel)) {
            return false;
        }
        TimeClockErrorContentModel timeClockErrorContentModel = (TimeClockErrorContentModel) other;
        return Intrinsics.areEqual(this.id, timeClockErrorContentModel.id) && Intrinsics.areEqual(this.type, timeClockErrorContentModel.type) && Intrinsics.areEqual(this.title, timeClockErrorContentModel.title) && Intrinsics.areEqual(this.message, timeClockErrorContentModel.message) && Intrinsics.areEqual(this.buttonTitle, timeClockErrorContentModel.buttonTitle) && Intrinsics.areEqual(this.exception, timeClockErrorContentModel.exception);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.buttonTitle.hashCode()) * 31;
        Exception exc = this.exception;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        return "TimeClockErrorContentModel(id=" + this.id + ", type=" + this.type + ", title=" + this.title + ", message=" + this.message + ", buttonTitle=" + this.buttonTitle + ", exception=" + this.exception + ")";
    }

    /* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockErrorContentModel> serializer() {
            return TimeClockErrorContentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeClockErrorContentModel(int i, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, TimeClockErrorContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        if ((i & 2) == 0) {
            this.type = EventNames.Categories.EVENT_CATEGORY_NAME_ERROR;
        } else {
            this.type = str2;
        }
        if ((i & 4) == 0) {
            this.title = "Unable to Load Time Clock";
        } else {
            this.title = str3;
        }
        if ((i & 8) == 0) {
            this.message = "Please try again.";
        } else {
            this.message = str4;
        }
        if ((i & 16) == 0) {
            this.buttonTitle = HttpHeaders.REFRESH;
        } else {
            this.buttonTitle = str5;
        }
        this.exception = null;
    }

    public TimeClockErrorContentModel(String id, String type, String title, String message, String buttonTitle, Exception exc) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        this.id = id;
        this.type = type;
        this.title = title;
        this.message = message;
        this.buttonTitle = buttonTitle;
        this.exception = exc;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockErrorContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.getId());
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.getType(), EventNames.Categories.EVENT_CATEGORY_NAME_ERROR)) {
            output.encodeStringElement(serialDesc, 1, self.getType());
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.getTitle(), "Unable to Load Time Clock")) {
            output.encodeStringElement(serialDesc, 2, self.getTitle());
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.getMessage(), "Please try again.")) {
            output.encodeStringElement(serialDesc, 3, self.getMessage());
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.getButtonTitle(), HttpHeaders.REFRESH)) {
            return;
        }
        output.encodeStringElement(serialDesc, 4, self.getButtonTitle());
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getId() {
        return this.id;
    }

    public /* synthetic */ TimeClockErrorContentModel(String str, String str2, String str3, String str4, String str5, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? EventNames.Categories.EVENT_CATEGORY_NAME_ERROR : str2, (i & 4) != 0 ? "Unable to Load Time Clock" : str3, (i & 8) != 0 ? "Please try again." : str4, (i & 16) != 0 ? HttpHeaders.REFRESH : str5, (i & 32) != 0 ? null : exc);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getType() {
        return this.type;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
    public String getMessage() {
        return this.message;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
    public String getButtonTitle() {
        return this.buttonTitle;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
    public Exception getException() {
        return this.exception;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        return copy$default(this, null, null, null, null, null, null, 63, null);
    }
}
