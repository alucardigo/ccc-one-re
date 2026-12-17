package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.estimating.CreateSessionRequest;
import com.cccis.cccone.p002domainobjects.estimating.CreateSessionResponse;
import com.cccis.cccone.p002domainobjects.estimating.EstimatingWorkFileAttachment;
import com.cccis.cccone.p002domainobjects.estimating.SaveWorkfileResponse;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.UpdateSelectedVehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.UpdateVehicleInformation;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleOptions;
import com.cccis.cccone.p002domainobjects.vehicleOption.SaveVehicleOptionsRequest;
import com.cccis.cccone.p002domainobjects.workfileEvent.WorkfileEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: EstimatingApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\nJ2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000fJ<\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0013J<\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0016J<\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u0018H§@¢\u0006\u0002\u0010\u0019J6\u0010\u001a\u001a\u00020\u001b2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ8\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000fJ.\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0 0\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u0007H§@¢\u0006\u0002\u0010$J(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u0007H§@¢\u0006\u0002\u0010$¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingApi;", "", "openSession", "Lcom/cccis/cccone/domainobjects/estimating/CreateSessionResponse;", "versionNumber", "", "uuid", "", "request", "Lcom/cccis/cccone/domainobjects/estimating/CreateSessionRequest;", "(ILjava/lang/String;Lcom/cccis/cccone/domainobjects/estimating/CreateSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVehicleOptions", "Lretrofit2/Response;", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "sessionId", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOptions", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/SaveVehicleOptionsRequest;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/vehicleOption/SaveVehicleOptionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInspectedVehicle", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateSelectedVehicle;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateSelectedVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVehicleInfo", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateVehicleInformation;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/estimating/vehicle/UpdateVehicleInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSession", "Lcom/cccis/cccone/domainobjects/estimating/SaveWorkfileResponse;", "overrideLock", "", "(ILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWorkfileAttachments", "", "Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "getWorkfileEvents", "Lcom/cccis/cccone/domainobjects/workfileEvent/WorkfileEvent;", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSession", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EstimatingApi {
    @DELETE("/estimating/v{versionNumber}/{sessionId}/sessions")
    Object closeSession(@Path("versionNumber") int i, @Path("sessionId") String str, Continuation<? super Response<Unit>> continuation);

    @GET("/estimating/v{versionNumber}/{sessionId}/vehicles/inspected/options")
    Object getVehicleOptions(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, Continuation<? super Response<VehicleOptions>> continuation);

    @GET("/estimating/v{versionNumber}/{sessionId}/attachments")
    Object getWorkfileAttachments(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, Continuation<? super Response<List<EstimatingWorkFileAttachment>>> continuation);

    @GET("/estimating/v{versionNumber}/{sessionId}/events")
    Object getWorkfileEvents(@Path("versionNumber") int i, @Path("sessionId") String str, Continuation<? super Response<List<WorkfileEvent>>> continuation);

    @POST("/estimating/v{versionNumber}/sessions")
    Object openSession(@Path("versionNumber") int i, @Query("idempotencyToken") String str, @Body CreateSessionRequest createSessionRequest, Continuation<? super CreateSessionResponse> continuation);

    @PUT("/estimating/v{versionNumber}/{sessionId}/vehicles/inspected/options")
    Object saveOptions(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, @Body SaveVehicleOptionsRequest saveVehicleOptionsRequest, Continuation<? super Response<Unit>> continuation);

    @POST("/estimating/v{versionNumber}/{sessionId}/save")
    Object saveSession(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, @Query("overrideLock") boolean z, Continuation<? super SaveWorkfileResponse> continuation);

    @PUT("/estimating/v{versionNumber}/{sessionId}/vehicles/inspected")
    Object setInspectedVehicle(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, @Body UpdateSelectedVehicle updateSelectedVehicle, Continuation<? super Response<Unit>> continuation);

    @PUT("/estimating/v{versionNumber}/{sessionId}/vehicles/inspected/information")
    Object setVehicleInfo(@Path("versionNumber") int i, @Path("sessionId") String str, @Query("idempotencyToken") String str2, @Body UpdateVehicleInformation updateVehicleInformation, Continuation<? super Response<Unit>> continuation);

    /* JADX INFO: compiled from: EstimatingApi.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object openSession$default(EstimatingApi estimatingApi, int i, String str, CreateSessionRequest createSessionRequest, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openSession");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.openSession(i, str, createSessionRequest, continuation);
    }

    static /* synthetic */ Object getVehicleOptions$default(EstimatingApi estimatingApi, int i, String str, String str2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVehicleOptions");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.getVehicleOptions(i, str, str2, continuation);
    }

    static /* synthetic */ Object saveOptions$default(EstimatingApi estimatingApi, int i, String str, String str2, SaveVehicleOptionsRequest saveVehicleOptionsRequest, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveOptions");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.saveOptions(i, str, str2, saveVehicleOptionsRequest, continuation);
    }

    static /* synthetic */ Object setInspectedVehicle$default(EstimatingApi estimatingApi, int i, String str, String str2, UpdateSelectedVehicle updateSelectedVehicle, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInspectedVehicle");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.setInspectedVehicle(i, str, str2, updateSelectedVehicle, continuation);
    }

    static /* synthetic */ Object setVehicleInfo$default(EstimatingApi estimatingApi, int i, String str, String str2, UpdateVehicleInformation updateVehicleInformation, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVehicleInfo");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.setVehicleInfo(i, str, str2, updateVehicleInformation, continuation);
    }

    static /* synthetic */ Object saveSession$default(EstimatingApi estimatingApi, int i, String str, String str2, boolean z, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveSession");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.saveSession(i, str, str2, z, continuation);
    }

    static /* synthetic */ Object getWorkfileAttachments$default(EstimatingApi estimatingApi, int i, String str, String str2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWorkfileAttachments");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.getWorkfileAttachments(i, str, str2, continuation);
    }

    static /* synthetic */ Object getWorkfileEvents$default(EstimatingApi estimatingApi, int i, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWorkfileEvents");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.getWorkfileEvents(i, str, continuation);
    }

    static /* synthetic */ Object closeSession$default(EstimatingApi estimatingApi, int i, String str, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeSession");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return estimatingApi.closeSession(i, str, continuation);
    }
}
