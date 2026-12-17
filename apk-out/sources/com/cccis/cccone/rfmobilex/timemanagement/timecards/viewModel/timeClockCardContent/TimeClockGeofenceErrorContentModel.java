package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import io.ktor.http.LinkHeader;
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
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 92\u00020\u0001:\u000289BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f¢\u0006\u0004\b\r\u0010\u000eBW\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\b\u0010 \u001a\u00020!H\u0016J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\u0011\u0010(\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fHÆ\u0003JW\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fHÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J%\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\b7R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR$\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006:"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockErrorContentModel;", "id", "", "type", LinkHeader.Parameters.Title, "message", "buttonTitle", "errorType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;Ljava/lang/Exception;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getType", "getTitle", "getMessage", "getButtonTitle", "getErrorType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentModelErrorType;", "getException$annotations", "()V", "getException", "()Ljava/lang/Exception;", "refresh", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockGeofenceErrorContentModel implements ITimeClockErrorContentModel {
    private final String buttonTitle;
    private final TimeClockContentModelErrorType errorType;
    private final Exception exception;
    private final String id;
    private final String message;
    private final String title;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockGeofenceErrorContentModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockGeofenceErrorContentModel._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TimeClockContentModelErrorType.INSTANCE.serializer();
    }

    public static /* synthetic */ TimeClockGeofenceErrorContentModel copy$default(TimeClockGeofenceErrorContentModel timeClockGeofenceErrorContentModel, String str, String str2, String str3, String str4, String str5, TimeClockContentModelErrorType timeClockContentModelErrorType, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeClockGeofenceErrorContentModel.id;
        }
        if ((i & 2) != 0) {
            str2 = timeClockGeofenceErrorContentModel.type;
        }
        if ((i & 4) != 0) {
            str3 = timeClockGeofenceErrorContentModel.title;
        }
        if ((i & 8) != 0) {
            str4 = timeClockGeofenceErrorContentModel.message;
        }
        if ((i & 16) != 0) {
            str5 = timeClockGeofenceErrorContentModel.buttonTitle;
        }
        if ((i & 32) != 0) {
            timeClockContentModelErrorType = timeClockGeofenceErrorContentModel.errorType;
        }
        if ((i & 64) != 0) {
            exc = timeClockGeofenceErrorContentModel.exception;
        }
        TimeClockContentModelErrorType timeClockContentModelErrorType2 = timeClockContentModelErrorType;
        Exception exc2 = exc;
        String str6 = str5;
        String str7 = str3;
        return timeClockGeofenceErrorContentModel.copy(str, str2, str7, str4, str6, timeClockContentModelErrorType2, exc2);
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
    public final TimeClockContentModelErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    public final TimeClockGeofenceErrorContentModel copy(String id, String type, String title, String message, String buttonTitle, TimeClockContentModelErrorType errorType, Exception exception) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new TimeClockGeofenceErrorContentModel(id, type, title, message, buttonTitle, errorType, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockGeofenceErrorContentModel)) {
            return false;
        }
        TimeClockGeofenceErrorContentModel timeClockGeofenceErrorContentModel = (TimeClockGeofenceErrorContentModel) other;
        return Intrinsics.areEqual(this.id, timeClockGeofenceErrorContentModel.id) && Intrinsics.areEqual(this.type, timeClockGeofenceErrorContentModel.type) && Intrinsics.areEqual(this.title, timeClockGeofenceErrorContentModel.title) && Intrinsics.areEqual(this.message, timeClockGeofenceErrorContentModel.message) && Intrinsics.areEqual(this.buttonTitle, timeClockGeofenceErrorContentModel.buttonTitle) && this.errorType == timeClockGeofenceErrorContentModel.errorType && Intrinsics.areEqual(this.exception, timeClockGeofenceErrorContentModel.exception);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.buttonTitle.hashCode()) * 31) + this.errorType.hashCode()) * 31;
        Exception exc = this.exception;
        return iHashCode + (exc == null ? 0 : exc.hashCode());
    }

    public String toString() {
        return "TimeClockGeofenceErrorContentModel(id=" + this.id + ", type=" + this.type + ", title=" + this.title + ", message=" + this.message + ", buttonTitle=" + this.buttonTitle + ", errorType=" + this.errorType + ", exception=" + this.exception + ")";
    }

    /* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockGeofenceErrorContentModel> serializer() {
            return TimeClockGeofenceErrorContentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeClockGeofenceErrorContentModel(int i, String str, String str2, String str3, String str4, String str5, TimeClockContentModelErrorType timeClockContentModelErrorType, SerializationConstructorMarker serializationConstructorMarker) {
        if (61 != (i & 61)) {
            PluginExceptionsKt.throwMissingFieldException(i, 61, TimeClockGeofenceErrorContentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        if ((i & 2) == 0) {
            this.type = "GeofenceError";
        } else {
            this.type = str2;
        }
        this.title = str3;
        this.message = str4;
        this.buttonTitle = str5;
        this.errorType = timeClockContentModelErrorType;
        this.exception = null;
    }

    public TimeClockGeofenceErrorContentModel(String id, String type, String title, String message, String buttonTitle, TimeClockContentModelErrorType errorType, Exception exc) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.id = id;
        this.type = type;
        this.title = title;
        this.message = message;
        this.buttonTitle = buttonTitle;
        this.errorType = errorType;
        this.exception = exc;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockGeofenceErrorContentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.getId());
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.getType(), "GeofenceError")) {
            output.encodeStringElement(serialDesc, 1, self.getType());
        }
        output.encodeStringElement(serialDesc, 2, self.getTitle());
        output.encodeStringElement(serialDesc, 3, self.getMessage());
        output.encodeStringElement(serialDesc, 4, self.getButtonTitle());
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.errorType);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public String getId() {
        return this.id;
    }

    public /* synthetic */ TimeClockGeofenceErrorContentModel(String str, String str2, String str3, String str4, String str5, TimeClockContentModelErrorType timeClockContentModelErrorType, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "GeofenceError" : str2, str3, str4, str5, timeClockContentModelErrorType, (i & 64) != 0 ? null : exc);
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

    public final TimeClockContentModelErrorType getErrorType() {
        return this.errorType;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockErrorContentModel
    public Exception getException() {
        return this.exception;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ITimeClockContentBaseModel
    public ITimeClockContentBaseModel refresh() {
        return copy$default(this, null, null, null, null, null, null, null, 127, null);
    }
}
