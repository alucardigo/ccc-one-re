package com.cccis.cccone.services.workfile;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateState;", "", "<init>", "()V", "NotLoaded", "Loaded", "LoadedWithError", "Lcom/cccis/cccone/services/workfile/EstimateState$Loaded;", "Lcom/cccis/cccone/services/workfile/EstimateState$LoadedWithError;", "Lcom/cccis/cccone/services/workfile/EstimateState$NotLoaded;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EstimateState {
    public static final int $stable = 0;

    public /* synthetic */ EstimateState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: EstimateController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateState$NotLoaded;", "Lcom/cccis/cccone/services/workfile/EstimateState;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class NotLoaded extends EstimateState {
        public static final int $stable = 0;
        public static final NotLoaded INSTANCE = new NotLoaded();

        private NotLoaded() {
            super(null);
        }
    }

    private EstimateState() {
    }

    /* JADX INFO: compiled from: EstimateController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateState$Loaded;", "Lcom/cccis/cccone/services/workfile/EstimateState;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loaded extends EstimateState {
        public static final int $stable = 0;
        public static final Loaded INSTANCE = new Loaded();

        private Loaded() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: EstimateController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateState$LoadedWithError;", "Lcom/cccis/cccone/services/workfile/EstimateState;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/EstimateError;", "<init>", "(Lcom/cccis/cccone/services/workfile/EstimateError;)V", "getError", "()Lcom/cccis/cccone/services/workfile/EstimateError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LoadedWithError extends EstimateState {
        public static final int $stable = 8;
        private final EstimateError error;

        public static /* synthetic */ LoadedWithError copy$default(LoadedWithError loadedWithError, EstimateError estimateError, int i, Object obj) {
            if ((i & 1) != 0) {
                estimateError = loadedWithError.error;
            }
            return loadedWithError.copy(estimateError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final EstimateError getError() {
            return this.error;
        }

        public final LoadedWithError copy(EstimateError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new LoadedWithError(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LoadedWithError) && Intrinsics.areEqual(this.error, ((LoadedWithError) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "LoadedWithError(error=" + this.error + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadedWithError(EstimateError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final EstimateError getError() {
            return this.error;
        }
    }
}
