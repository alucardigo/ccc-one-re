package com.cccis.cccone.views.home.timeclock.content;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockGeofenceErrorContentModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockGeofenceErrorContentViewModel;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessData;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoute;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockLocationErrorContentView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"TimeClockLocationErrorContentView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentViewModel;", "onRefresh", "Lkotlin/Function0;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockGeofenceErrorContentModel;", "route", "Lcom/cccis/cccone/views/home/timeclock/location/LocationAccessRoute;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockLocationErrorContentViewKt {
    static final Unit TimeClockLocationErrorContentView$lambda$6(TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel, Function0 function0, int i, Composer composer, int i2) {
        TimeClockLocationErrorContentView(timeClockGeofenceErrorContentViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TimeClockLocationErrorContentView(TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel, Function0<Unit> onRefresh, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Composer composer2;
        final MutableState mutableState;
        Object obj;
        int i3;
        final Function0<LocationAccessData> function1;
        final IGeoLocationService iGeoLocationService;
        int i4;
        final CoroutineScope coroutineScope;
        String buttonTitle;
        final TimeClockGeofenceErrorContentViewModel viewModel = timeClockGeofenceErrorContentViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Composer composerStartRestartGroup = composer.startRestartGroup(-919332228);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockLocationErrorContentView)N(viewModel,onRefresh)51@2618L29,52@2679L7,53@2716L33,54@2779L28,55@2833L24,56@2875L66,68@3487L185,68@3387L285,75@3678L2065:TimeClockLocationErrorContentView.kt#j2e5ja");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRefresh) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            function0 = onRefresh;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-919332228, i2, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentView (TimeClockLocationErrorContentView.kt:50)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
            Scope scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IGeoLocationService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IGeoLocationService iGeoLocationService2 = (IGeoLocationService) objRememberedValue;
            Function0<LocationAccessData> function0RememberLocationAccessData = LocationAccessRoutingKt.rememberLocationAccessData(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1285005214, "CC(remember):TimeClockLocationErrorContentView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(viewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Object[] objArr = {viewModel, Boolean.valueOf(viewModel.isLocationError()), iGeoLocationService2, function0RememberLocationAccessData};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1285024917, "CC(remember):TimeClockLocationErrorContentView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changed(function0RememberLocationAccessData) | composerStartRestartGroup.changedInstance(iGeoLocationService2);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                i3 = 18;
                function1 = function0RememberLocationAccessData;
                iGeoLocationService = iGeoLocationService2;
                i4 = 1;
                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$lambda$4$0(coroutineScope2, viewModel, function1, iGeoLocationService, mutableState, (LifecycleResumePauseEffectScope) obj2);
                    }
                };
                coroutineScope = coroutineScope2;
                viewModel = viewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                i3 = 18;
                function1 = function0RememberLocationAccessData;
                coroutineScope = coroutineScope2;
                i4 = 1;
                mutableState = mutableState2;
                obj = objRememberedValue4;
                iGeoLocationService = iGeoLocationService2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LifecycleEffectKt.LifecycleResumeEffect(objArr, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) obj, composerStartRestartGroup, 0, 2);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, null), Dp.m9424constructorimpl(13.0f), 0.0f, Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(18.0f), 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1486076857, "C79@3857L617,96@4709L1017,91@4483L1254:TimeClockLocationErrorContentView.kt#j2e5ja");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1668462800, "C81@3956L46,80@3923L187,85@4123L301,89@4437L27:TimeClockLocationErrorContentView.kt#j2e5ja");
            final MutableState mutableState3 = mutableState;
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.geo_location_error, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(110.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -112544689, "C86@4242L91,87@4350L60:TimeClockLocationErrorContentView.kt#j2e5ja");
            TextKt.m3238Text4IGK_g(TimeClockLocationErrorContentView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), (Modifier) null, ColorKt.getErrorRedOrange(), TextUnitKt.getSp(i3), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 200064, 0, 131026);
            TextKt.m3238Text4IGK_g(TimeClockLocationErrorContentView$lambda$0(stateCollectAsStateWithLifecycle).getMessage(), (Modifier) null, ColorKt.getSecondaryText(), TextUnitKt.getSp(i3), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3456, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LocationAccessRoute locationAccessRouteTimeClockLocationErrorContentView$lambda$2 = TimeClockLocationErrorContentView$lambda$2(mutableState3);
            if (locationAccessRouteTimeClockLocationErrorContentView$lambda$2 == null || (buttonTitle = LocationAccessRoutingKt.buttonTitle(locationAccessRouteTimeClockLocationErrorContentView$lambda$2)) == null) {
                buttonTitle = TimeClockLocationErrorContentView$lambda$0(stateCollectAsStateWithLifecycle).getButtonTitle();
            }
            String str = buttonTitle;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long primaryBg = ColorKt.getPrimaryBg();
            boolean z = true;
            long midGrey = ColorKt.getMidGrey();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1060414293, "CC(remember):TimeClockLocationErrorContentView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(function1) | composerStartRestartGroup.changedInstance(iGeoLocationService) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changed(mutableState3);
            if ((i2 & 112) != 32) {
                z = false;
            }
            boolean z2 = zChangedInstance2 | z;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                final IGeoLocationService iGeoLocationService3 = iGeoLocationService;
                final Function0<LocationAccessData> function2 = function1;
                function0 = onRefresh;
                Function0 function3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$lambda$5$1$0(viewModel, coroutineScope, function0, context, iGeoLocationService3, function2, mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue5 = function3;
            } else {
                function0 = onRefresh;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default, str, false, primaryBg, midGrey, 0L, 0L, null, 0.0f, (Function0) objRememberedValue5, composer2, 27654, 484);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$lambda$6(viewModel, function0, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final LocationAccessRoute TimeClockLocationErrorContentView$lambda$2(MutableState<LocationAccessRoute> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object TimeClockLocationErrorContentView$resolveRoute(Function0<LocationAccessData> function0, IGeoLocationService iGeoLocationService, Continuation<? super LocationAccessRoute> continuation) {
        TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1 timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1;
        LocationAccessData locationAccessData;
        boolean z;
        if (continuation instanceof TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1) {
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1 = (TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1) continuation;
            if ((timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.label & Integer.MIN_VALUE) != 0) {
                timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.label -= Integer.MIN_VALUE;
            } else {
                timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1 = new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1(continuation);
            }
        } else {
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1 = new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1(continuation);
        }
        Object obj = timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocationAccessData locationAccessDataInvoke = function0.invoke();
            boolean zIsDeviceLocationEnabled = locationAccessDataInvoke.isDeviceLocationEnabled();
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.L$0 = SpillingKt.nullOutSpilledVariable(function0);
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.L$1 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.L$2 = locationAccessDataInvoke;
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.Z$0 = zIsDeviceLocationEnabled;
            timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.label = 1;
            Object permissionStatus = iGeoLocationService.getPermissionStatus(timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1);
            if (permissionStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            locationAccessData = locationAccessDataInvoke;
            obj = permissionStatus;
            z = zIsDeviceLocationEnabled;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.Z$0;
            locationAccessData = (LocationAccessData) timeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$resolveRoute$1.L$2;
            ResultKt.throwOnFailure(obj);
        }
        return LocationAccessRoutingKt.locationAccessRoute(z, (LocationPermissionStatus) obj, locationAccessData.getShouldShowRationale());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult TimeClockLocationErrorContentView$lambda$4$0(CoroutineScope coroutineScope, TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel, Function0 function0, IGeoLocationService iGeoLocationService, MutableState mutableState, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1(timeClockGeofenceErrorContentViewModel, function0, iGeoLocationService, mutableState, null), 3, null);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$lambda$4$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Job.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockLocationErrorContentView$lambda$5$1$0(TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel, CoroutineScope coroutineScope, Function0 function0, Context context, IGeoLocationService iGeoLocationService, Function0 function1, MutableState mutableState) {
        if (timeClockGeofenceErrorContentViewModel.isLocationError()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1(context, iGeoLocationService, function0, function1, mutableState, null), 3, null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final TimeClockGeofenceErrorContentModel TimeClockLocationErrorContentView$lambda$0(State<TimeClockGeofenceErrorContentModel> state) {
        return state.getValue();
    }
}
