package com.cccis.cccone.services.calendar;

import com.cccis.cccone.p002domainobjects.CalendarEvent;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;

/* JADX INFO: compiled from: CalendarRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/calendar/CalendarRestApi;", "", "getCalendarAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "", "Lcom/cccis/cccone/domainobjects/CalendarEvent;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CalendarRestApi {
    @GET("api/rfmobile/calendar/{repairFacilityId}")
    Object getCalendarAsync(@Path("repairFacilityId") int i, Continuation<? super ApiResult<List<CalendarEvent>>> continuation);
}
