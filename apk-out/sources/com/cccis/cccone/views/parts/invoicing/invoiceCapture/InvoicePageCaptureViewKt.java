package com.cccis.cccone.views.parts.invoicing.invoiceCapture;

import android.content.DialogInterface;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.CameraOverlayType;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalPhotoPickerCompositionKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePageViewModel;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: InvoicePageCaptureView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001a#\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\u0014\u001a<\u0010\u0015\u001a\u00020\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0086@¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"InvoicePageCaptureView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;", "onImageCaptured", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "onAddPage", "Lkotlin/Function0;", "onRetakePage", "onRemovePage", "Lkotlin/Function1;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "onMaxPhotosReached", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "ToolbarButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "onCapturePhoto", "vm", "photoPicker", "Lcom/cccis/cccone/app/photoCapture/PhotoPicker;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;Lcom/cccis/cccone/app/photoCapture/PhotoPicker;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoicePageCaptureViewKt {

    /* JADX INFO: renamed from: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$onCapturePhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicePageCaptureView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt", f = "InvoicePageCaptureView.kt", i = {0, 0, 0}, l = {131}, m = "onCapturePhoto", n = {"vm", "photoPicker", "onImageCaptured"}, nl = {133}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicePageCaptureViewKt.onCapturePhoto(null, null, null, this);
        }
    }

    static final Unit InvoicePageCaptureView$lambda$1(InvoicePageViewModel invoicePageViewModel, Function2 function2, Function0 function0, Function0 function1, Function1 function3, int i, Composer composer, int i2) throws XmlPullParserException {
        InvoicePageCaptureView(invoicePageViewModel, function2, function0, function1, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ToolbarButton$lambda$1(ImageVector imageVector, Function0 function0, int i, Composer composer, int i2) {
        ToolbarButton(imageVector, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvoicePageCaptureView(final InvoicePageViewModel viewModel, final Function2<? super Bitmap, ? super InvoicePageViewModel, Unit> onImageCaptured, final Function0<Unit> onAddPage, final Function0<Unit> onRetakePage, final Function1<? super InvoicePageViewModel, Unit> onRemovePage, Composer composer, final int i) throws XmlPullParserException {
        int i2;
        Composer composer2;
        Object obj;
        final PhotoPicker photoPicker;
        final CoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onImageCaptured, "onImageCaptured");
        Intrinsics.checkNotNullParameter(onAddPage, "onAddPage");
        Intrinsics.checkNotNullParameter(onRetakePage, "onRetakePage");
        Intrinsics.checkNotNullParameter(onRemovePage, "onRemovePage");
        Composer composerStartRestartGroup = composer.startRestartGroup(656178151);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoicePageCaptureView)N(viewModel,onImageCaptured,onAddPage,onRetakePage,onRemovePage)47@2143L7,48@2176L24,49@2240L7,51@2253L1910:InvoicePageCaptureView.kt#uvjdtk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onImageCaptured) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onAddPage) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRetakePage) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRemovePage) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(656178151, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureView (InvoicePageCaptureView.kt:46)");
            }
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<PhotoPicker> localPhotoPicker = LocalPhotoPickerCompositionKt.getLocalPhotoPicker();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localPhotoPicker);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PhotoPicker photoPicker2 = (PhotoPicker) objConsume2;
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(50.0f), 7, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1597809788, "C54@2339L220,63@2615L508,79@3159L998:InvoicePageCaptureView.kt#uvjdtk");
            TextKt.m4297TextNvy7gAk(viewModel.getPageTitle(), boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), Color.INSTANCE.m6617getGray0d7_KjU(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262056);
            Modifier modifierClip = ClipKt.clip(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2092sizeVpY3zN4(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(30.0f), 0.0f, Dp.m9424constructorimpl(60.0f), 5, null), Dp.m9424constructorimpl(308.0f), Dp.m9424constructorimpl(400.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(4.0f)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierClip);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 322783457, "C70@2874L239:InvoicePageCaptureView.kt#uvjdtk");
            Object image = viewModel.getImage();
            Intrinsics.checkNotNull(image, "null cannot be cast to non-null type android.graphics.Bitmap");
            boolean z = true;
            ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) image), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, ContentScale.INSTANCE.getFillBounds(), 0.0f, null, 0, composerStartRestartGroup, 25008, 232);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(32.0f));
            Modifier modifierAlign = boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter());
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierAlign);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1638674926, "C83@3348L41,83@3391L55,83@3315L131,86@3492L41,86@3535L181,86@3459L257,93@3762L38,93@3802L345,93@3729L418:InvoicePageCaptureView.kt#uvjdtk");
            ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_scan_delete, composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1576879480, "CC(remember):InvoicePageCaptureView.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(viewModel) | ((57344 & i2) == 16384);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePageCaptureViewKt.InvoicePageCaptureView$lambda$0$1$0$0(onRemovePage, viewModel);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ToolbarButton(imageVectorVectorResource, (Function0) objRememberedValue2, composer2, 0);
            ImageVector imageVectorVectorResource2 = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_scan_camera, composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1576874746, "CC(remember):InvoicePageCaptureView.kt#9igjgp");
            int i3 = i2 & 112;
            boolean zChangedInstance2 = composer2.changedInstance(coroutineScope2) | ((i2 & 7168) == 2048) | composer2.changedInstance(viewModel) | composer2.changedInstance(photoPicker2) | (i3 == 32);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                photoPicker = photoPicker2;
                obj = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePageCaptureViewKt.InvoicePageCaptureView$lambda$0$1$1$0(onRetakePage, coroutineScope2, viewModel, photoPicker, onImageCaptured);
                    }
                };
                coroutineScope = coroutineScope2;
                composer2.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
                coroutineScope = coroutineScope2;
                photoPicker = photoPicker2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ToolbarButton(imageVectorVectorResource2, (Function0) obj, composer2, 0);
            ImageVector imageVectorVectorResource3 = VectorResources_androidKt.vectorResource(ImageVector.INSTANCE, R.drawable.ic_add_page, composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1576866038, "CC(remember):InvoicePageCaptureView.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(coroutineScope) | ((i2 & 896) == 256) | composer2.changedInstance(viewModel) | composer2.changedInstance(r35) | composer2.changedInstance(photoPicker);
            if (i3 != 32) {
                z = false;
            }
            boolean z2 = zChangedInstance3 | z;
            Object objRememberedValue4 = composer2.rememberedValue();
            if (z2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                final PhotoPicker photoPicker3 = photoPicker;
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoicePageCaptureViewKt.InvoicePageCaptureView$lambda$0$1$2$0(coroutineScope, onAddPage, viewModel, applicationDialog, photoPicker3, onImageCaptured);
                    }
                };
                composer2.updateRememberedValue(function0);
                objRememberedValue4 = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ToolbarButton(imageVectorVectorResource3, (Function0) objRememberedValue4, composer2, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return InvoicePageCaptureViewKt.InvoicePageCaptureView$lambda$1(viewModel, onImageCaptured, onAddPage, onRetakePage, onRemovePage, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePageCaptureView$lambda$0$1$0$0(Function1 function1, InvoicePageViewModel invoicePageViewModel) {
        function1.invoke(invoicePageViewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePageCaptureView$lambda$0$1$1$0(Function0 function0, CoroutineScope coroutineScope, InvoicePageViewModel invoicePageViewModel, PhotoPicker photoPicker, Function2 function2) {
        function0.invoke();
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$2$1$1(invoicePageViewModel, photoPicker, function2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicePageCaptureView$lambda$0$1$2$0(CoroutineScope coroutineScope, Function0 function0, InvoicePageViewModel invoicePageViewModel, ApplicationDialog applicationDialog, PhotoPicker photoPicker, Function2 function2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new InvoicePageCaptureViewKt$InvoicePageCaptureView$1$2$3$1$1(function0, invoicePageViewModel, applicationDialog, photoPicker, function2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMaxPhotosReached(ApplicationDialog applicationDialog) {
        applicationDialog.displayOkAlert(WorkfilePhotoCaptureControllerKt.MAXIMUM_PHOTOS_REACHED_MESSAGE, WorkfilePhotoCaptureControllerKt.UNABLE_TO_ADD_PHOTO_TITLE, (DialogInterface.OnClickListener) null);
    }

    public static final void ToolbarButton(final ImageVector icon, Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(963249890);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ToolbarButton)N(icon,onClick)114@4433L150,114@4403L180:InvoicePageCaptureView.kt#uvjdtk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            function0 = onClick;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(963249890, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.ToolbarButton (InvoicePageCaptureView.kt:113)");
            }
            function0 = onClick;
            IconButtonKt.IconButton(function0, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(37323264, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePageCaptureViewKt.ToolbarButton$lambda$0(icon, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 1572864, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePageCaptureViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicePageCaptureViewKt.ToolbarButton$lambda$1(icon, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ToolbarButton$lambda$0(ImageVector imageVector, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@4443L134:InvoicePageCaptureView.kt#uvjdtk");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(37323264, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceCapture.ToolbarButton.<anonymous> (InvoicePageCaptureView.kt:115)");
            }
            IconKt.m3745Iconww6aTOc(imageVector, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(22.0f)), Color.INSTANCE.m6617getGray0d7_KjU(), composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object onCapturePhoto(InvoicePageViewModel invoicePageViewModel, PhotoPicker photoPicker, Function2<? super Bitmap, ? super InvoicePageViewModel, Unit> function2, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objCaptureImageFromCamera = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCaptureImageFromCamera);
                photoPicker.reset();
                CameraOverlayType cameraOverlayType = CameraOverlayType.Paper;
                anonymousClass1.L$0 = invoicePageViewModel;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(photoPicker);
                anonymousClass1.L$2 = function2;
                anonymousClass1.label = 1;
                objCaptureImageFromCamera = photoPicker.captureImageFromCamera("Scan Invoice", cameraOverlayType, anonymousClass1);
                if (objCaptureImageFromCamera == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function2 = (Function2) anonymousClass1.L$2;
                invoicePageViewModel = (InvoicePageViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objCaptureImageFromCamera);
            }
            function2.invoke((Bitmap) ((Pair) objCaptureImageFromCamera).getSecond(), invoicePageViewModel);
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
