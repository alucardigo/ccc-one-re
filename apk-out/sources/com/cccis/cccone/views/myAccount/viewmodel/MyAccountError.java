package com.cccis.cccone.views.myAccount.viewmodel;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountError;", "", "<init>", "()V", "DownloadPhotoError", "SavePhotoError", "DeletePhotoError", "UpdateEmployeeInfoError", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MyAccountError {
    public static final int $stable = 0;

    public /* synthetic */ MyAccountError(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountError$DownloadPhotoError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DownloadPhotoError extends CCCException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadPhotoError(Throwable cause) {
            super(null, cause, 1, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    private MyAccountError() {
    }

    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountError$SavePhotoError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SavePhotoError extends CCCException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavePhotoError(Throwable cause) {
            super(null, cause, 1, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountError$DeletePhotoError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DeletePhotoError extends CCCException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeletePhotoError(Throwable cause) {
            super(null, cause, 1, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: compiled from: MyAccountViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountError$UpdateEmployeeInfoError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class UpdateEmployeeInfoError extends CCCException {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateEmployeeInfoError(Throwable cause) {
            super(null, cause, 1, null);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }
}
