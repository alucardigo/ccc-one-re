package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationQuestion;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyOperation;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.jumpstart.IJumpStartService;
import com.cccis.cccone.services.jumpstart.JumpStartCancelledError;
import com.cccis.cccone.services.jumpstart.JumpStartSaveSessionError;
import com.cccis.cccone.services.jumpstart.JumpStartSettingsService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.SSOError;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GraphicsGroupingUpdateListener;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.viewmodels.DisambiguationViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkGroupViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkOperation;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.okta.webauthenticationui.WebAuthenticationClient;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: JumpStartViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000e\u0010>\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020*H\u0086@¢\u0006\u0002\u0010@J\u000e\u0010B\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010@J\u0010\u0010C\u001a\u0004\u0018\u00010DH\u0082@¢\u0006\u0002\u0010@J\u0010\u0010E\u001a\u0004\u0018\u00010DH\u0082@¢\u0006\u0002\u0010@J\u0016\u0010F\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010GH\u0086@¢\u0006\u0002\u0010@J\u0016\u0010I\u001a\u00020?2\u0006\u0010J\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010KJ\u000e\u0010L\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010@J\u0012\u0010M\u001a\u00020?2\n\u0010N\u001a\u00060Oj\u0002`PJ\u0006\u0010Q\u001a\u00020?J\u0006\u0010R\u001a\u00020?J\u0006\u0010S\u001a\u00020?J\u0006\u0010T\u001a\u00020?J\u0006\u0010U\u001a\u00020?J\u000e\u0010V\u001a\u00020?2\u0006\u0010W\u001a\u00020XJ\u000e\u0010Y\u001a\u00020?2\u0006\u0010W\u001a\u00020ZJ\b\u0010[\u001a\u0004\u0018\u00010\\J\b\u0010]\u001a\u0004\u0018\u00010^R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010\u00030\u00030#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020(06X\u0082\u000e¢\u0006\u0002\n\u0000R \u00107\u001a\b\u0012\u0004\u0012\u00020(08X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u000e\u0010=\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartViewModel;", "Landroidx/lifecycle/ViewModel;", "workfileController", "Lcom/cccis/cccone/views/workFile/WorkfileController;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "jumpStartService", "Lcom/cccis/cccone/services/jumpstart/IJumpStartService;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "groupingUpdateListener", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "assetManager", "Landroid/content/res/AssetManager;", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "<init>", "(Lcom/cccis/cccone/views/workFile/WorkfileController;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/cccis/cccone/services/jumpstart/IJumpStartService;Lcom/cccis/cccone/services/sso/IOktaService;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/views/GraphicsGroupingUpdateListener;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Landroid/content/res/AssetManager;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "canOverrideLock", "", "getCanOverrideLock", "()Z", "weakWorkfileController", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getWorkfileController", "()Lcom/cccis/cccone/views/workFile/WorkfileController;", "partsTitle", "", "partUkListViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;", "getPartUkListViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;", "setPartUkListViewModel", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;)V", "disambiguationViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;", "getDisambiguationViewModel", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;", "setDisambiguationViewModel", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/viewmodels/DisambiguationViewModel;)V", "_loadingTitle", "Lkotlinx/coroutines/flow/MutableStateFlow;", "loadingTitle", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingTitle", "()Lkotlinx/coroutines/flow/StateFlow;", "setLoadingTitle", "(Lkotlinx/coroutines/flow/StateFlow;)V", "currentVin", "closeSession", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beginJumpStart", "onBeforeJumpstartBegin", "startSSOSignInAsync", "Lcom/okta/authfoundation/credential/Token;", "refreshTokenIfNecessaryAsync", "getQuestions", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "saveWorkfile", "overrideLock", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "trackErrorOnGettingPartsEvent", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackCloseLoadingPartsEvent", "trackCloseViewingPartsEvent", "trackCloseLoadingQuestionsEvent", "trackCloseBuildingEstimateEvent", "trackCloseSaveErrorEvent", "restoreUkListViewModel", "response", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "restoreDisambiguationViewModel", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "getDisambiguationGraphicsViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;", "getDisambiguationSelectionViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<String> _loadingTitle;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final AssetManager assetManager;
    private final ClaimOfficeImpactPointRepository claimOfficeImpactPoints;
    private final String currentVin;
    private DisambiguationViewModel disambiguationViewModel;
    private final GraphicsGroupingUpdateListener groupingUpdateListener;
    private final IJumpStartService jumpStartService;
    private StateFlow<String> loadingTitle;
    private final IOktaService oktaService;
    private PartUkListViewModel partUkListViewModel;
    private final String partsTitle;
    private final SVGCache svgCache;
    private final SVGRestApi svgRestApi;
    private final UserSettingsService userSettingsService;
    private final WeakReference<WorkfileController> weakWorkfileController;
    private final WorkFile workfile;
    private final IWorkfileBusinessLogic workfileBusinessLogic;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$beginJumpStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {0, 0}, l = {97}, m = "beginJumpStart", n = {"cancelled", "repairFacilityId"}, nl = {108}, s = {"L$0", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.beginJumpStart(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$closeSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {}, l = {85}, m = "closeSession", n = {}, nl = {86}, s = {}, v = 2)
    static final class C11551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11551(Continuation<? super C11551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.closeSession(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$getQuestions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {0}, l = {250}, m = "getQuestions", n = {"operations"}, nl = {249}, s = {"L$0"}, v = 2)
    static final class C11561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11561(Continuation<? super C11561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.getQuestions(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$onBeforeJumpstartBegin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5}, l = {134, 145, 154, 156, Token.TEMPLATE_LITERAL_SUBST, 174}, m = "onBeforeJumpstartBegin", n = {"workfileSaved", "vehicle", "$i$a$-let-JumpStartViewModel$onBeforeJumpstartBegin$3", "workfileSaved", "vehicle", "$i$a$-let-JumpStartViewModel$onBeforeJumpstartBegin$3", "workfileSaved", "$this$onBeforeJumpstartBegin_u24lambda_u242", "options", "packages", "$i$a$-with-JumpStartViewModel$onBeforeJumpstartBegin$4", "workfileSaved", "$this$onBeforeJumpstartBegin_u24lambda_u242", "options", "packages", "$i$a$-with-JumpStartViewModel$onBeforeJumpstartBegin$4"}, nl = {141, 148, 156, 157, 174, 175}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    static final class C11571 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C11571(Continuation<? super C11571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.onBeforeJumpstartBegin(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$refreshTokenIfNecessaryAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {4}, l = {ComposerKt.providerValuesKey, 205, ComposerKt.reuseKey, 210, 216, BuildConfig.VERSION_CODE}, m = "refreshTokenIfNecessaryAsync", n = {"ssoError"}, nl = {204, ComposerKt.reuseKey, 208, 211, 219, -1}, s = {"L$0"}, v = 2)
    static final class C11581 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11581(Continuation<? super C11581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.refreshTokenIfNecessaryAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$saveWorkfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel", f = "JumpStartViewModel.kt", i = {0}, l = {268}, m = "saveWorkfile", n = {"overrideLock"}, nl = {269}, s = {"Z$0"}, v = 2)
    static final class C11591 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11591(Continuation<? super C11591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JumpStartViewModel.this.saveWorkfile(false, this);
        }
    }

    public JumpStartViewModel(WorkfileController workfileController, WorkFile workfile, IWorkfileBusinessLogic workfileBusinessLogic, IJumpStartService jumpStartService, IOktaService oktaService, GraphicsGroupingUpdateListener groupingUpdateListener, AppViewModel appViewModel, IAnalyticsService analyticsService, UserSettingsService userSettingsService, AssetManager assetManager, ClaimOfficeImpactPointRepository claimOfficeImpactPoints, SVGCache svgCache, SVGRestApi svgRestApi) {
        String str;
        Intrinsics.checkNotNullParameter(workfileController, "workfileController");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(jumpStartService, "jumpStartService");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(groupingUpdateListener, "groupingUpdateListener");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
        Intrinsics.checkNotNullParameter(svgCache, "svgCache");
        Intrinsics.checkNotNullParameter(svgRestApi, "svgRestApi");
        this.workfile = workfile;
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.jumpStartService = jumpStartService;
        this.oktaService = oktaService;
        this.groupingUpdateListener = groupingUpdateListener;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.userSettingsService = userSettingsService;
        this.assetManager = assetManager;
        this.claimOfficeImpactPoints = claimOfficeImpactPoints;
        this.svgCache = svgCache;
        this.svgRestApi = svgRestApi;
        this.weakWorkfileController = new WeakReference<>(workfileController);
        this.partsTitle = "Getting parts data...";
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("Getting parts data...");
        this._loadingTitle = MutableStateFlow;
        this.loadingTitle = FlowKt.asStateFlow(MutableStateFlow);
        Vehicle vehicle = workfile.vehicleInfo;
        this.currentVin = (vehicle == null || (str = vehicle.vin) == null) ? AbstractJsonLexerKt.NULL : str;
    }

    public final boolean getCanOverrideLock() {
        return this.appViewModel.getUser().hasPermission(PermissionCodes.canOverrideWorkfileLock);
    }

    public final WorkfileController getWorkfileController() {
        WorkfileController workfileController = this.weakWorkfileController.get();
        if (workfileController != null) {
            return workfileController;
        }
        throw new CCCException("WorkfileController has been deallocated", null, 2, null);
    }

    public final PartUkListViewModel getPartUkListViewModel() {
        return this.partUkListViewModel;
    }

    public final void setPartUkListViewModel(PartUkListViewModel partUkListViewModel) {
        this.partUkListViewModel = partUkListViewModel;
    }

    public final DisambiguationViewModel getDisambiguationViewModel() {
        return this.disambiguationViewModel;
    }

    public final void setDisambiguationViewModel(DisambiguationViewModel disambiguationViewModel) {
        this.disambiguationViewModel = disambiguationViewModel;
    }

    public final StateFlow<String> getLoadingTitle() {
        return this.loadingTitle;
    }

    public final void setLoadingTitle(StateFlow<String> stateFlow) {
        Intrinsics.checkNotNullParameter(stateFlow, "<set-?>");
        this.loadingTitle = stateFlow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object closeSession(Continuation<? super Unit> continuation) {
        C11551 c11551;
        if (continuation instanceof C11551) {
            c11551 = (C11551) continuation;
            if ((c11551.label & Integer.MIN_VALUE) != 0) {
                c11551.label -= Integer.MIN_VALUE;
            } else {
                c11551 = new C11551(continuation);
            }
        } else {
            c11551 = new C11551(continuation);
        }
        Object obj = c11551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11551.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.jumpStartService.getEstimatingService().getIsSessionOpen()) {
                    IEstimatingService estimatingService = this.jumpStartService.getEstimatingService();
                    c11551.label = 1;
                    if (estimatingService.closeSession(c11551) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } catch (Exception e) {
            Tracer.traceError(new CCCException("Failed to close session from jumpstart", e), "An error occurred while closing the estimating session", new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object beginJumpStart(Continuation<? super PartUkListViewModel> continuation) throws CCCException {
        AnonymousClass1 anonymousClass1;
        Ref.BooleanRef booleanRef;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Tracer.traceInfo("Starting jumpstart...", new Object[0]);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            RepairFacility selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
            Integer numBoxInt = selectedRepairFacility != null ? Boxing.boxInt(selectedRepairFacility.id) : null;
            if (numBoxInt == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            int iIntValue = numBoxInt.intValue();
            IJumpStartService iJumpStartService = this.jumpStartService;
            long userId = this.appViewModel.getUserId();
            int i2 = this.appViewModel.getRepairer().id;
            String str = this.currentVin;
            JumpStartViewModel$beginJumpStart$response$1 jumpStartViewModel$beginJumpStart$response$1 = new JumpStartViewModel$beginJumpStart$response$1(this, booleanRef2, null);
            anonymousClass2.L$0 = booleanRef2;
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.label = 1;
            Object objJumpStartBegin = iJumpStartService.jumpStartBegin(userId, i2, iIntValue, str, jumpStartViewModel$beginJumpStart$response$1, anonymousClass2);
            if (objJumpStartBegin == coroutine_suspended) {
                return coroutine_suspended;
            }
            booleanRef = booleanRef2;
            obj = objJumpStartBegin;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = anonymousClass2.I$0;
            booleanRef = (Ref.BooleanRef) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj);
        }
        JumpStartBeginResponse jumpStartBeginResponse = (JumpStartBeginResponse) obj;
        if (jumpStartBeginResponse != null) {
            PartUkListViewModel partUkListViewModel = new PartUkListViewModel(jumpStartBeginResponse, new JumpStartSettingsService(jumpStartBeginResponse.getSettings(), this.userSettingsService), this.analyticsService);
            this.partUkListViewModel = partUkListViewModel;
            return partUkListViewModel;
        }
        if (!booleanRef.element) {
            throw new CCCException("Begin Jumpstart returned a null response " + this.jumpStartService.workfileIdString(), null, 2, null);
        }
        throw new JumpStartCancelledError("Cancelled due to error saving workfile or discarding during workfile lock " + this.jumpStartService.workfileIdString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to calculate best type for var: r0v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v24 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v26 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v28 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v28 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v34 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v34 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v35 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v35 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v25 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v25 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v41 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v41 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v23 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v23 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object onBeforeJumpstartBegin(kotlin.coroutines.Continuation<? super java.lang.Boolean> r18) {
        /*
            Method dump skipped, instruction units count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel.onBeforeJumpstartBegin(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$startSSOSignInAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: JumpStartViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/okta/authfoundation/credential/Token;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$startSSOSignInAsync$2", f = "JumpStartViewModel.kt", i = {}, l = {188, 191}, m = "invokeSuspend", n = {}, nl = {190, 192}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super com.okta.authfoundation.credential.Token>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JumpStartViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super com.okta.authfoundation.credential.Token> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SSOError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (JumpStartViewModel.this.oktaService.initializeAsync(this) != coroutine_suspended) {
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                IOktaService iOktaService = JumpStartViewModel.this.oktaService;
                Object obj2 = JumpStartViewModel.this.groupingUpdateListener;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.content.Context");
                this.label = 2;
                Object objStartSigninFlowAsync = iOktaService.startSigninFlowAsync((Context) obj2, this);
                return objStartSigninFlowAsync == coroutine_suspended ? coroutine_suspended : objStartSigninFlowAsync;
            } catch (SSOError e) {
                if (e.getError() instanceof WebAuthenticationClient.FlowCancelledException) {
                    Tracer.traceInfo("Sign-in attempt was cancelled by user", new Object[0]);
                    return null;
                }
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object startSSOSignInAsync(Continuation<? super com.okta.authfoundation.credential.Token> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e A[PHI: r7
  0x007e: PHI (r7v12 java.lang.Object) = (r7v9 java.lang.Object), (r7v1 java.lang.Object) binds: [B:33:0x007b, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object refreshTokenIfNecessaryAsync(Continuation<? super com.okta.authfoundation.credential.Token> continuation) throws Exception {
        C11581 c11581;
        Object objStartSSOSignInAsync;
        Object cachedTokenAsync;
        if (continuation instanceof C11581) {
            c11581 = (C11581) continuation;
            if ((c11581.label & Integer.MIN_VALUE) != 0) {
                c11581.label -= Integer.MIN_VALUE;
            } else {
                c11581 = new C11581(continuation);
            }
        } else {
            c11581 = new C11581(continuation);
        }
        Object cachedTokenAsync2 = c11581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11581.label) {
                case 0:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    IOktaService iOktaService = this.oktaService;
                    c11581.label = 1;
                    cachedTokenAsync2 = iOktaService.getCachedTokenAsync(c11581);
                    if (cachedTokenAsync2 != coroutine_suspended) {
                        if (cachedTokenAsync2 == null) {
                            Tracer.traceInfo("Okta access token does not exist.  Will attempt to sign-in...", new Object[0]);
                            c11581.label = 2;
                            objStartSSOSignInAsync = startSSOSignInAsync(c11581);
                            if (objStartSSOSignInAsync == coroutine_suspended) {
                                return objStartSSOSignInAsync;
                            }
                        } else {
                            IOktaService iOktaService2 = this.oktaService;
                            c11581.label = 3;
                            cachedTokenAsync2 = iOktaService2.isTokenExpiredAsync(c11581);
                            if (cachedTokenAsync2 != coroutine_suspended) {
                                if (((Boolean) cachedTokenAsync2).booleanValue()) {
                                    Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                                    IOktaService iOktaService3 = this.oktaService;
                                    c11581.label = 4;
                                    cachedTokenAsync2 = iOktaService3.refreshTokenAsync(c11581);
                                    if (cachedTokenAsync2 == coroutine_suspended) {
                                    }
                                    com.okta.authfoundation.credential.Token token = (com.okta.authfoundation.credential.Token) cachedTokenAsync2;
                                    Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token.getAccessToken(), new Object[0]);
                                    return token;
                                }
                                Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                                IOktaService iOktaService4 = this.oktaService;
                                c11581.label = 6;
                                cachedTokenAsync = iOktaService4.getCachedTokenAsync(c11581);
                                if (cachedTokenAsync != coroutine_suspended) {
                                    return cachedTokenAsync;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    if (cachedTokenAsync2 == null) {
                        Tracer.traceInfo("Okta access token does not exist.  Will attempt to sign-in...", new Object[0]);
                        c11581.label = 2;
                        objStartSSOSignInAsync = startSSOSignInAsync(c11581);
                        if (objStartSSOSignInAsync == coroutine_suspended) {
                            return objStartSSOSignInAsync;
                        }
                    } else {
                        IOktaService iOktaService5 = this.oktaService;
                        c11581.label = 3;
                        cachedTokenAsync2 = iOktaService5.isTokenExpiredAsync(c11581);
                        if (cachedTokenAsync2 != coroutine_suspended) {
                            if (((Boolean) cachedTokenAsync2).booleanValue()) {
                                Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                                IOktaService iOktaService6 = this.oktaService;
                                c11581.label = 4;
                                cachedTokenAsync2 = iOktaService6.refreshTokenAsync(c11581);
                                if (cachedTokenAsync2 == coroutine_suspended) {
                                }
                                com.okta.authfoundation.credential.Token token2 = (com.okta.authfoundation.credential.Token) cachedTokenAsync2;
                                Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token2.getAccessToken(), new Object[0]);
                                return token2;
                            }
                            Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                            IOktaService iOktaService7 = this.oktaService;
                            c11581.label = 6;
                            cachedTokenAsync = iOktaService7.getCachedTokenAsync(c11581);
                            if (cachedTokenAsync != coroutine_suspended) {
                                return cachedTokenAsync;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                case 3:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    if (((Boolean) cachedTokenAsync2).booleanValue()) {
                        Tracer.traceInfo("Okta access token is expired.  Will request a refresh token now...", new Object[0]);
                        IOktaService iOktaService8 = this.oktaService;
                        c11581.label = 4;
                        cachedTokenAsync2 = iOktaService8.refreshTokenAsync(c11581);
                        if (cachedTokenAsync2 == coroutine_suspended) {
                        }
                        com.okta.authfoundation.credential.Token token3 = (com.okta.authfoundation.credential.Token) cachedTokenAsync2;
                        Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token3.getAccessToken(), new Object[0]);
                        return token3;
                    }
                    Tracer.traceInfo("Okta access token is not expired.  Cached token will be used.", new Object[0]);
                    IOktaService iOktaService9 = this.oktaService;
                    c11581.label = 6;
                    cachedTokenAsync = iOktaService9.getCachedTokenAsync(c11581);
                    if (cachedTokenAsync != coroutine_suspended) {
                        return cachedTokenAsync;
                    }
                    return coroutine_suspended;
                case 4:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    com.okta.authfoundation.credential.Token token4 = (com.okta.authfoundation.credential.Token) cachedTokenAsync2;
                    Tracer.traceInfo("Okta token was refreshed successfully.  New AccessToken = " + token4.getAccessToken(), new Object[0]);
                    return token4;
                case 5:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                case 6:
                    ResultKt.throwOnFailure(cachedTokenAsync2);
                    return cachedTokenAsync2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (SSOError e) {
            if (e.isInvalidGrant()) {
                c11581.L$0 = SpillingKt.nullOutSpilledVariable(e);
                c11581.label = 5;
                Object objStartSSOSignInAsync2 = startSSOSignInAsync(c11581);
                if (objStartSSOSignInAsync2 != coroutine_suspended) {
                    return objStartSSOSignInAsync2;
                }
            } else {
                throw e;
            }
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getQuestions(Continuation<? super List<DisambiguationQuestion>> continuation) {
        C11561 c11561;
        if (continuation instanceof C11561) {
            c11561 = (C11561) continuation;
            if ((c11561.label & Integer.MIN_VALUE) != 0) {
                c11561.label -= Integer.MIN_VALUE;
            } else {
                c11561 = new C11561(continuation);
            }
        } else {
            c11561 = new C11561(continuation);
        }
        Object disambiguationQuestions = c11561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(disambiguationQuestions);
            ArrayList arrayList = new ArrayList();
            Tracer.traceInfo("Getting jumpstart questions...", new Object[0]);
            PartUkListViewModel partUkListViewModel = this.partUkListViewModel;
            Intrinsics.checkNotNull(partUkListViewModel);
            Iterator<PartUkGroupViewModel> it = partUkListViewModel.getPartUkGroupsFlow().getValue().iterator();
            while (it.hasNext()) {
                arrayList.addAll(CollectionExtensionsKt.compactMap(it.next().getPartKeys(), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JumpStartViewModel.getQuestions$lambda$0((PartUkViewModel) obj);
                    }
                }));
            }
            IJumpStartService iJumpStartService = this.jumpStartService;
            DisambiguationRequest disambiguationRequest = new DisambiguationRequest(arrayList);
            String str = this.currentVin;
            c11561.L$0 = SpillingKt.nullOutSpilledVariable(arrayList);
            c11561.label = 1;
            disambiguationQuestions = iJumpStartService.getDisambiguationQuestions(disambiguationRequest, str, c11561);
            if (disambiguationQuestions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(disambiguationQuestions);
        }
        DisambiguationResponse disambiguationResponse = (DisambiguationResponse) disambiguationQuestions;
        this.disambiguationViewModel = new DisambiguationViewModel(disambiguationResponse, this.analyticsService, this.svgCache, this.groupingUpdateListener, this.assetManager, this.svgRestApi);
        return disambiguationResponse.getQuestions();
    }

    static final UniversalKeyOperation getQuestions$lambda$0(PartUkViewModel partUkVM) {
        Intrinsics.checkNotNullParameter(partUkVM, "partUkVM");
        PartUkOperation value = partUkVM.getSelectedOperationFlow().getValue();
        if (Intrinsics.areEqual(value.getEstimateOperationType(), "")) {
            return null;
        }
        return new UniversalKeyOperation(value.getUniversalKey(), value.getLocation(), value.getEstimateOperationType(), value.getLaborHours());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object saveWorkfile(boolean z, Continuation<? super Unit> continuation) throws JumpStartSaveSessionError {
        C11591 c11591;
        if (continuation instanceof C11591) {
            c11591 = (C11591) continuation;
            if ((c11591.label & Integer.MIN_VALUE) != 0) {
                c11591.label -= Integer.MIN_VALUE;
            } else {
                c11591 = new C11591(continuation);
            }
        } else {
            c11591 = new C11591(continuation);
        }
        Object objSaveSession = c11591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11591.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSaveSession);
                Tracer.traceInfo("saving workfile...", new Object[0]);
                IEstimatingService estimatingService = this.jumpStartService.getEstimatingService();
                c11591.Z$0 = z;
                c11591.label = 1;
                objSaveSession = estimatingService.saveSession(z, c11591);
                if (objSaveSession == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = c11591.Z$0;
                ResultKt.throwOnFailure(objSaveSession);
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            throw new JumpStartSaveSessionError("Failed to save workfile", e);
        }
    }

    public final Object buildEstimate(Continuation<? super Boolean> continuation) {
        List<String> listEmptyList;
        Tracer.traceInfo("Building jumpstart estimate...", new Object[0]);
        DisambiguationViewModel disambiguationViewModel = this.disambiguationViewModel;
        if (disambiguationViewModel == null || (listEmptyList = disambiguationViewModel.getAnswers()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return this.jumpStartService.buildEstimate(new BuildEstimateRequest(listEmptyList), continuation);
    }

    public final void trackErrorOnGettingPartsEvent(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_ERROR_PARTS, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(ex));
    }

    public final void trackCloseLoadingPartsEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_CLOSE_LOADING_PARTS, null);
    }

    public final void trackCloseViewingPartsEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_CLOSE_VIEWING_PARTS, null);
    }

    public final void trackCloseLoadingQuestionsEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_CLOSE_LOADING_QUESTIONS, null);
    }

    public final void trackCloseBuildingEstimateEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_CLOSE_BUILDING_ESTIMATE, null);
    }

    public final void trackCloseSaveErrorEvent() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_CLOSE_SAVE_ERROR, null);
    }

    public final void restoreUkListViewModel(JumpStartBeginResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.partUkListViewModel = new PartUkListViewModel(response, new JumpStartSettingsService(response.getSettings(), this.userSettingsService), this.analyticsService);
    }

    public final void restoreDisambiguationViewModel(DisambiguationResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.disambiguationViewModel = new DisambiguationViewModel(response, this.analyticsService, this.svgCache, this.groupingUpdateListener, this.assetManager, this.svgRestApi);
    }

    public final DisambiguationGraphicsViewModel getDisambiguationGraphicsViewModel() {
        DisambiguationViewModel disambiguationViewModel = this.disambiguationViewModel;
        if (disambiguationViewModel != null) {
            return disambiguationViewModel.getGraphicsViewModel();
        }
        return null;
    }

    public final GraphicsGroupSelectViewModel getDisambiguationSelectionViewModel() {
        DisambiguationGraphicsViewModel graphicsViewModel;
        DisambiguationViewModel disambiguationViewModel = this.disambiguationViewModel;
        if (disambiguationViewModel == null || (graphicsViewModel = disambiguationViewModel.getGraphicsViewModel()) == null) {
            return null;
        }
        return graphicsViewModel.getSelectionModel();
    }
}
