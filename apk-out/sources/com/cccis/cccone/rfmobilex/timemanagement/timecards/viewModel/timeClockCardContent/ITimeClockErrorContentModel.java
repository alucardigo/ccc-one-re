package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: TimeClockErrorContentViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u001a\u0010\n\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockErrorContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/ITimeClockContentBaseModel;", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "buttonTitle", "getButtonTitle", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getException", "()Ljava/lang/Exception;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockErrorContentModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITimeClockErrorContentModel extends ITimeClockContentBaseModel {
    String getButtonTitle();

    Exception getException();

    String getMessage();

    String getTitle();
}
