package sdk.pendo.io.activities;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import sdk.pendo.io.PendoInternal;
import sdk.pendo.io.actions.ActivationManager;
import sdk.pendo.io.actions.CarouselVisualGuide;
import sdk.pendo.io.actions.GuideTapOnManager;
import sdk.pendo.io.actions.GuidesManager;
import sdk.pendo.io.actions.PendoCommand;
import sdk.pendo.io.actions.PendoCommandAction;
import sdk.pendo.io.actions.PendoCommandDispatcher;
import sdk.pendo.io.actions.PendoCommandEventType;
import sdk.pendo.io.actions.PendoCommandsEventBus;
import sdk.pendo.io.actions.StepSeenManager;
import sdk.pendo.io.actions.StepSeenManagerInterface;
import sdk.pendo.io.actions.VisualAnimationManager;
import sdk.pendo.io.actions.VisualGuide;
import sdk.pendo.io.actions.VisualGuidesManager;
import sdk.pendo.io.actions.VisualGuidesManagerInterface;
import sdk.pendo.io.k3.j;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.GuideModel;
import sdk.pendo.io.o6.a;
import sdk.pendo.io.q3.e;
import sdk.pendo.io.r5.h;
import sdk.pendo.io.t6.d;
import sdk.pendo.io.views.custom.PendoCarouselLayout;
import sdk.pendo.io.views.custom.PendoLinearLayout;
import sdk.pendo.io.w7.s;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 /2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b.\u0010\nJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u000f\u0010\t\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0007\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0006H\u0014J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000bH\u0014J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\"\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u001cH\u0007J\u000f\u0010\u001e\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001e\u0010\nJ\"\u0010\t\u001a\u00020\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0016\u0010&\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%R*\u0010-\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\b\u0010'\u0012\u0004\b,\u0010\n\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u00060"}, d2 = {"Lsdk/pendo/io/activities/PendoGuideVisualActivity;", "Lsdk/pendo/io/activities/BaseRxActivity;", "Landroid/view/View;", "c", "", "guideId", "", "a", "e", "b", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "indicator", "Landroidx/core/graphics/Insets;", "insets", "(Landroid/view/View;Landroidx/core/graphics/Insets;)V", "onDestroy", "outState", "onSaveInstanceState", "", "requestedOrientation", "setRequestedOrientation", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "activatedBy", "", "isPreviewGuide", "d", "Lsdk/pendo/io/o3/b;", "Lsdk/pendo/io/o3/b;", "sAnimationEndedSub", "Lsdk/pendo/io/actions/VisualGuide;", "Lsdk/pendo/io/actions/VisualGuide;", "mVisualGuide", "Z", "mIsCarousel", "Landroidx/core/graphics/Insets;", "getMCarouselIndicatorBasePadding$pendoIO_release", "()Landroidx/core/graphics/Insets;", "setMCarouselIndicatorBasePadding$pendoIO_release", "(Landroidx/core/graphics/Insets;)V", "getMCarouselIndicatorBasePadding$pendoIO_release$annotations", "mCarouselIndicatorBasePadding", "<init>", "f", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class PendoGuideVisualActivity extends BaseRxActivity {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private sdk.pendo.io.o3.b sAnimationEndedSub;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private VisualGuide mVisualGuide;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean mIsCarousel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Insets mCarouselIndicatorBasePadding;

    /* JADX INFO: renamed from: sdk.pendo.io.activities.PendoGuideVisualActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000b¨\u0006\u0015"}, d2 = {"Lsdk/pendo/io/activities/PendoGuideVisualActivity$a;", "", "", "guideId", "Lsdk/pendo/io/actions/ActivationManager$ActivationEvents;", "activationEvent", "", "isPreview", "Landroid/content/Intent;", "a", "EXTRA_ACTIVATED_BY", "Ljava/lang/String;", "EXTRA_GUIDE_ID", "EXTRA_HOST_FLAG_SECURE", "EXTRA_IS_PREVIEW", "", "ID", "I", "TAG", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(String guideId, ActivationManager.ActivationEvents activationEvent, boolean isPreview) {
            Intent intent = new Intent(PendoInternal.o(), (Class<?>) PendoGuideVisualActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("GUIDE_ID", guideId);
            bundle.putString("ACTIVATED_BY", activationEvent != null ? activationEvent.getActivationEvent() : null);
            bundle.putBoolean("IS_PREVIEW", isPreview);
            intent.putExtras(bundle);
            return intent;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0003\u001a\u00020\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "kotlin.jvm.PlatformType", "isAnimationFinished", "a", "(Ljava/lang/Boolean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function1<Boolean, Boolean> {
        public static final b a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Boolean bool) {
            Intrinsics.checkNotNull(bool);
            return bool;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"sdk/pendo/io/activities/PendoGuideVisualActivity$c", "Landroidx/activity/OnBackPressedCallback;", "", "handleOnBackPressed", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class c extends OnBackPressedCallback {
        c() {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            try {
                PendoCommand pendoCommand = PendoCommandDispatcher.PredefinedCommands.BACK_PRESSED;
                VisualGuide visualGuide = PendoGuideVisualActivity.this.mVisualGuide;
                pendoCommand.setParameters(PendoCommandAction.PendoCommandGlobalAction.PendoInfoConsts.createPendoMetadataParams(visualGuide != null ? visualGuide.getGuideId() : null));
                PendoCommandDispatcher.getInstance().dispatchCommand(pendoCommand, false);
            } catch (Exception e) {
                PendoLogger.e("PendoGuideVisualActivity handleOnBackPressed caught error:" + e + " with message: " + e.getMessage(), new Object[0]);
            }
            PendoGuideVisualActivity.this.finishAfterTransition();
        }
    }

    private final View c() {
        ViewGroup container;
        try {
            VisualGuide visualGuide = this.mVisualGuide;
            View childAt = (visualGuide == null || (container = visualGuide.getContainer()) == null) ? null : container.getChildAt(0);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            return ((ViewGroup) childAt).getChildAt(0);
        } catch (Exception e) {
            PendoLogger.w("PendoGuideVisualActivity getGuideContentLayout caught error:" + e + " with message: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    private final void e() {
        sdk.pendo.io.o3.b bVar = this.sAnimationEndedSub;
        if (bVar != null) {
            bVar.dispose();
        }
        this.sAnimationEndedSub = null;
    }

    public final void b() {
        if (getIntent().getBooleanExtra("HOST_FLAG_SECURE", false)) {
            getWindow().setFlags(8192, 8192);
        }
    }

    public final void d() {
        try {
            VisualGuide visualGuide = this.mVisualGuide;
            d dVar = null;
            VisualAnimationManager animationManager = visualGuide != null ? visualGuide.getAnimationManager() : null;
            if (animationManager != null) {
                j<Boolean> finishedAnimationObservable = animationManager.getFinishedAnimationObservable();
                if (finishedAnimationObservable != null) {
                    final b bVar = b.a;
                    j<Boolean> jVarA = finishedAnimationObservable.a(new sdk.pendo.io.q3.j() { // from class: sdk.pendo.io.activities.PendoGuideVisualActivity$$ExternalSyntheticLambda2
                        @Override // sdk.pendo.io.q3.j
                        public final boolean test(Object obj) {
                            return PendoGuideVisualActivity.a(bVar, obj);
                        }
                    });
                    if (jVarA != null) {
                        dVar = (d) jVarA.c(d.a(new e() { // from class: sdk.pendo.io.activities.PendoGuideVisualActivity$$ExternalSyntheticLambda3
                            @Override // sdk.pendo.io.q3.e
                            public final void accept(Object obj) {
                                PendoGuideVisualActivity.a(this.f$0, (Boolean) obj);
                            }
                        }, "PendoGuideVisualActivity FinishedAnimationObservable"));
                    }
                }
                this.sAnimationEndedSub = dVar;
                if (dVar != null) {
                    return;
                }
            }
            finish();
            overridePendingTransition(0, 0);
        } catch (Exception e) {
            PendoLogger.e("PendoGuideVisualActivity", "GuideCloseCommand error with exception:", e);
            finish();
            overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        try {
            super.onConfigurationChanged(newConfig);
            sdk.pendo.io.d6.c.h().k();
        } catch (Exception e) {
            PendoLogger.e("PendoGuideVisualActivity onConfigurationChanged caught with error: " + e + " with message: " + e.getMessage(), new Object[0]);
        }
    }

    @Override // sdk.pendo.io.activities.BaseRxActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        VisualGuide visualGuide;
        final ViewGroup container;
        super.onCreate(savedInstanceState);
        b();
        getOnBackPressedDispatcher().addCallback(this, new c());
        if (!b(getIntent().getStringExtra("GUIDE_ID"), getIntent().getStringExtra("ACTIVATED_BY"), getIntent().getBooleanExtra("IS_PREVIEW", false)) || (visualGuide = this.mVisualGuide) == null || (container = visualGuide.getContainer()) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(container, new OnApplyWindowInsetsListener() { // from class: sdk.pendo.io.activities.PendoGuideVisualActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return PendoGuideVisualActivity.a(this.f$0, container, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(container);
    }

    @Override // sdk.pendo.io.activities.BaseRxActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        GuidesManager.INSTANCE.setCurrentGuideAsNull();
        GuideTapOnManager.resetTapOn();
        VisualGuidesManager.getInstance().setIsAnyGuideDisplayed(false);
        this.mVisualGuide = null;
        this.mCarouselIndicatorBasePadding = null;
        e();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        try {
            super.onSaveInstanceState(outState);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int requestedOrientation) {
        if (Build.VERSION.SDK_INT != 26) {
            super.setRequestedOrientation(requestedOrientation);
        }
    }

    public final void a(View indicator, Insets insets) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsOf = this.mCarouselIndicatorBasePadding;
        if (insetsOf == null) {
            insetsOf = Insets.of(indicator.getPaddingLeft(), indicator.getPaddingTop(), indicator.getPaddingRight(), indicator.getPaddingBottom());
            this.mCarouselIndicatorBasePadding = insetsOf;
            Intrinsics.checkNotNullExpressionValue(insetsOf, "also(...)");
        }
        indicator.setPadding(insetsOf.left + insets.left, insetsOf.top, insetsOf.right + insets.right, insetsOf.bottom + insets.bottom);
    }

    public final boolean b(String guideId, String activatedBy, boolean isPreviewGuide) {
        String str;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                getWindow().setSoftInputMode(16);
            }
            if (guideId != null && guideId.length() != 0) {
                if (activatedBy == null || activatedBy.length() == 0) {
                    PendoLogger.i("PendoGuideVisualActivity Activation method was not received", new Object[0]);
                    str = "";
                } else {
                    str = activatedBy;
                }
                if (a(guideId, str, isPreviewGuide)) {
                    return true;
                }
                finish();
                return false;
            }
            PendoLogger.i("PendoGuideVisualActivity Aborting showing guide, as the guide id received is invalid", new Object[0]);
            finish();
            return false;
        } catch (Exception e) {
            if (activatedBy == null) {
                activatedBy = "missing";
            }
            if (guideId == null) {
                guideId = "no id";
            }
            PendoLogger.e("PendoGuideVisualActivity " + e + " activated by: " + activatedBy + "\n isPreview: " + isPreviewGuide + "\n guideId: " + guideId + " with message: " + e.getMessage(), new Object[0]);
            finish();
            return false;
        }
    }

    public final boolean a(String guideId, String activatedBy, boolean isPreviewGuide) {
        VisualGuide visualGuide;
        Intrinsics.checkNotNullParameter(guideId, "guideId");
        GuideModel guideModelE = isPreviewGuide ? a.d().e() : GuidesManager.INSTANCE.getGuide(guideId);
        String currentStepId = StepSeenManager.getInstance().getCurrentStepId();
        if (guideModelE == null || currentStepId == null) {
            PendoLogger.w("PendoGuideVisualActivity Not showing guide due to guideModel or guideStepId being null", new Object[0]);
            return false;
        }
        a(guideId);
        h hVarA = sdk.pendo.io.r5.j.e().a(guideModelE);
        String guideStepCarouselId = guideModelE.getGuideStepCarouselId(currentStepId);
        if (guideStepCarouselId != null) {
            this.mIsCarousel = true;
            VisualGuidesManagerInterface visualGuidesManager = VisualGuidesManager.getInstance();
            StepSeenManagerInterface stepSeenManager = StepSeenManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(stepSeenManager, "getInstance(...)");
            visualGuide = new CarouselVisualGuide(guideModelE, guideStepCarouselId, visualGuidesManager, stepSeenManager);
        } else {
            visualGuide = new VisualGuide(guideModelE, VisualGuidesManager.getInstance(), StepSeenManager.getInstance());
        }
        this.mVisualGuide = visualGuide;
        return s.a(this, visualGuide, hVarA, activatedBy, currentStepId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(PendoGuideVisualActivity this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
        this$0.overridePendingTransition(0, 0);
        this$0.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat a(PendoGuideVisualActivity this$0, ViewGroup contentView, View view, WindowInsetsCompat insets) {
        PendoLinearLayout indicatorBlockContainer;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(contentView, "$contentView");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (this$0.mIsCarousel) {
            PendoCarouselLayout pendoCarouselLayout = contentView instanceof PendoCarouselLayout ? (PendoCarouselLayout) contentView : null;
            if (pendoCarouselLayout != null && (indicatorBlockContainer = pendoCarouselLayout.getIndicatorBlockContainer()) != null) {
                this$0.a(indicatorBlockContainer, insets2);
                return insets;
            }
        } else {
            View viewC = this$0.c();
            if (viewC != null) {
                viewC.setPadding(insets2.left, insets2.top, insets2.right, insets2.bottom);
            }
        }
        return insets;
    }

    private final void a(String guideId) {
        PendoCommandsEventBus.getInstance().subscribe(a(), PendoCommand.createFilter(guideId, PendoCommand.COMMAND_STRING_ANY, PendoCommandAction.PendoCommandGlobalAction.NOTIFY_CLOSE, PendoCommandEventType.PENDO_COMMAND_EVENT_TYPE_ANY, PendoCommand.PendoCommandScope.PENDO_COMMAND_SCOPE_ANY), new e() { // from class: sdk.pendo.io.activities.PendoGuideVisualActivity$$ExternalSyntheticLambda0
            @Override // sdk.pendo.io.q3.e
            public final void accept(Object obj) {
                PendoGuideVisualActivity.a(this.f$0, (PendoCommand) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(PendoGuideVisualActivity this$0, PendoCommand pendoCommand) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.d();
    }
}
