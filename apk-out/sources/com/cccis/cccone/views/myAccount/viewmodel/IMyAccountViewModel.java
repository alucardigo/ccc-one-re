package com.cccis.cccone.views.myAccount.viewmodel;

import android.graphics.Bitmap;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.framework.core.android.objectModel.IDisposable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MyAccountViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010!\u001a\u00020\"H¦@¢\u0006\u0002\u0010#J\u0018\u0010$\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fR\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0012\u0010 \u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001f¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "worker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "getWorker", "()Lcom/cccis/cccone/domainobjects/worker/Worker;", "setWorker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;)V", "jobTitleFlow", "Lkotlinx/coroutines/flow/StateFlow;", "", "getJobTitleFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "displayNameFlow", "getDisplayNameFlow", "contactInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;", "getContactInfoFlow", "emergencyContactInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;", "getEmergencyContactInfoFlow", "workplaceInfoFlow", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyWorkplaceModel;", "getWorkplaceInfoFlow", "repairFacilityNameFlow", "getRepairFacilityNameFlow", "photoFlow", "Landroid/graphics/Bitmap;", "getPhotoFlow", "isEditAllowed", "", "()Z", "isProfileImageSet", "load", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePhoto", "guid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMyAccountViewModel extends IDisposable {
    StateFlow<ContactInfoModel> getContactInfoFlow();

    StateFlow<String> getDisplayNameFlow();

    StateFlow<EmergencyContactInfoModel> getEmergencyContactInfoFlow();

    StateFlow<String> getJobTitleFlow();

    StateFlow<Bitmap> getPhotoFlow();

    StateFlow<String> getRepairFacilityNameFlow();

    Worker getWorker();

    StateFlow<MyWorkplaceModel> getWorkplaceInfoFlow();

    boolean isEditAllowed();

    boolean isProfileImageSet();

    Object load(Continuation<? super Unit> continuation);

    void setWorker(Worker worker);

    Object updatePhoto(String str, Continuation<? super Unit> continuation);
}
