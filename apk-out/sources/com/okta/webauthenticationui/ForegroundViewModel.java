package com.okta.webauthenticationui;

import android.app.Activity;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.constants.EventNames;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ForegroundViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Landroidx/lifecycle/SavedStateHandle;)V", "stateLiveData", "Landroidx/lifecycle/LiveData;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "getStateLiveData", "()Landroidx/lifecycle/LiveData;", "flowCancelled", "", "launchBrowser", "activity", "Landroid/app/Activity;", "urlString", "", "onRedirect", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/net/Uri;", "onResume", "Companion", "State", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ForegroundViewModel extends ViewModel {
    private static final String LIVE_DATA_KEY = "FOREGROUND_STATE_LIVE_DATA_KEY";
    private final SavedStateHandle savedStateHandle;
    private final LiveData<State> stateLiveData;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static RedirectCoordinator redirectCoordinator = SingletonRedirectCoordinator.INSTANCE;

    /* JADX INFO: compiled from: ForegroundViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$Companion;", "", "()V", "LIVE_DATA_KEY", "", "redirectCoordinator", "Lcom/okta/webauthenticationui/RedirectCoordinator;", "getRedirectCoordinator$annotations", "getRedirectCoordinator", "()Lcom/okta/webauthenticationui/RedirectCoordinator;", "setRedirectCoordinator", "(Lcom/okta/webauthenticationui/RedirectCoordinator;)V", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getRedirectCoordinator$annotations() {
        }

        private Companion() {
        }

        public final RedirectCoordinator getRedirectCoordinator() {
            return ForegroundViewModel.redirectCoordinator;
        }

        public final void setRedirectCoordinator(RedirectCoordinator redirectCoordinator) {
            Intrinsics.checkNotNullParameter(redirectCoordinator, "<set-?>");
            ForegroundViewModel.redirectCoordinator = redirectCoordinator;
        }
    }

    public ForegroundViewModel(SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.stateLiveData = savedStateHandle.getLiveData(LIVE_DATA_KEY, State.AwaitingInitialization.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: compiled from: ForegroundViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "Landroid/os/Parcelable;", "()V", "AwaitingBrowserCallback", "AwaitingInitialization", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "LaunchBrowser", "Lcom/okta/webauthenticationui/ForegroundViewModel$State$AwaitingBrowserCallback;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State$AwaitingInitialization;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State$Error;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State$LaunchBrowser;", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class State implements Parcelable {
        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }

        /* JADX INFO: compiled from: ForegroundViewModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$State$AwaitingInitialization;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AwaitingInitialization extends State {
            public static final AwaitingInitialization INSTANCE = new AwaitingInitialization();
            public static final Parcelable.Creator<AwaitingInitialization> CREATOR = new Creator();

            /* JADX INFO: compiled from: ForegroundViewModel.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<AwaitingInitialization> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AwaitingInitialization createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return AwaitingInitialization.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AwaitingInitialization[] newArray(int i) {
                    return new AwaitingInitialization[i];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeInt(1);
            }

            private AwaitingInitialization() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ForegroundViewModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$State$Error;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Error extends State {
            public static final Error INSTANCE = new Error();
            public static final Parcelable.Creator<Error> CREATOR = new Creator();

            /* JADX INFO: compiled from: ForegroundViewModel.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<Error> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Error createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return Error.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Error[] newArray(int i) {
                    return new Error[i];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeInt(1);
            }

            private Error() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ForegroundViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$State$LaunchBrowser;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "urlString", "", "(Ljava/lang/String;)V", "getUrlString", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class LaunchBrowser extends State {
            public static final Parcelable.Creator<LaunchBrowser> CREATOR = new Creator();
            private final String urlString;

            /* JADX INFO: compiled from: ForegroundViewModel.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<LaunchBrowser> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LaunchBrowser createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new LaunchBrowser(parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final LaunchBrowser[] newArray(int i) {
                    return new LaunchBrowser[i];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeString(this.urlString);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LaunchBrowser(String urlString) {
                super(null);
                Intrinsics.checkNotNullParameter(urlString, "urlString");
                this.urlString = urlString;
            }

            public final String getUrlString() {
                return this.urlString;
            }
        }

        /* JADX INFO: compiled from: ForegroundViewModel.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\t\u0010\u0003\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004HÖ\u0001¨\u0006\n"}, d2 = {"Lcom/okta/webauthenticationui/ForegroundViewModel$State$AwaitingBrowserCallback;", "Lcom/okta/webauthenticationui/ForegroundViewModel$State;", "()V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "web-authentication-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class AwaitingBrowserCallback extends State {
            public static final AwaitingBrowserCallback INSTANCE = new AwaitingBrowserCallback();
            public static final Parcelable.Creator<AwaitingBrowserCallback> CREATOR = new Creator();

            /* JADX INFO: compiled from: ForegroundViewModel.kt */
            @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
            public static final class Creator implements Parcelable.Creator<AwaitingBrowserCallback> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AwaitingBrowserCallback createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return AwaitingBrowserCallback.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final AwaitingBrowserCallback[] newArray(int i) {
                    return new AwaitingBrowserCallback[i];
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.checkNotNullParameter(parcel, "out");
                parcel.writeInt(1);
            }

            private AwaitingBrowserCallback() {
                super(null);
            }
        }
    }

    public final LiveData<State> getStateLiveData() {
        return this.stateLiveData;
    }

    /* JADX INFO: renamed from: com.okta.webauthenticationui.ForegroundViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: ForegroundViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.okta.webauthenticationui.ForegroundViewModel$1", f = "ForegroundViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ForegroundViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(ForegroundViewModel.this.getStateLiveData().getValue(), State.AwaitingInitialization.INSTANCE)) {
                    this.label = 1;
                    obj = ForegroundViewModel.INSTANCE.getRedirectCoordinator().runInitializationFunction(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RedirectInitializationResult redirectInitializationResult = (RedirectInitializationResult) obj;
            if (redirectInitializationResult instanceof RedirectInitializationResult.Error) {
                ForegroundViewModel.this.savedStateHandle.set(ForegroundViewModel.LIVE_DATA_KEY, State.Error.INSTANCE);
            } else if (redirectInitializationResult instanceof RedirectInitializationResult.Success) {
                ForegroundViewModel.this.savedStateHandle.set(ForegroundViewModel.LIVE_DATA_KEY, new State.LaunchBrowser(((RedirectInitializationResult.Success) redirectInitializationResult).getUrl().getUrl()));
            }
            return Unit.INSTANCE;
        }
    }

    public final void launchBrowser(Activity activity, String urlString) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        this.savedStateHandle.set(LIVE_DATA_KEY, State.AwaitingBrowserCallback.INSTANCE);
        if (redirectCoordinator.launchWebAuthenticationProvider(activity, HttpUrl.INSTANCE.get(urlString))) {
            return;
        }
        activity.finish();
    }

    public final void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(this.stateLiveData.getValue(), State.AwaitingBrowserCallback.INSTANCE)) {
            redirectCoordinator.emit(null);
            activity.finish();
        }
    }

    public final void onRedirect(Uri data) {
        redirectCoordinator.emit(data);
    }

    public final void flowCancelled() {
        redirectCoordinator.emit(null);
    }
}
