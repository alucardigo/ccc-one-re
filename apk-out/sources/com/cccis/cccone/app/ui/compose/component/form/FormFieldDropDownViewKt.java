package com.cccis.cccone.app.ui.compose.component.form;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.picker.BottomSheetPickerKt;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetState;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FormFieldDropDownView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\u001a´\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2!\b\u0002\u0010\n\u001a\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b¢\u0006\u0002\b\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\f\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aQ\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\r2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010 \u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\"¨\u0006#²\u0006\u001a\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020%\"\b\b\u0000\u0010\u0002*\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"FormFieldDropDownView", "", "T", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "dropDownBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "itemView", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "Landroidx/compose/runtime/Composable;", "onEmptyMenu", "Lkotlin/Function0;", "renderAsUnderline", "", "uppercaseSheetTitle", "trailingGlyphRes", "", "trailingGlyphRotationDegrees", "", "onItemSelected", "FormFieldDropDownView-yqfXm3s", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;ZZIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "UnderlineFormField", Constants.ENABLE_DISABLE, "isReadOnly", "action", "fieldContent", "rightView", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "PreviewFormFieldDropDownView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "showPicker"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldDropDownViewKt {
    static final Unit FormFieldDropDownView_yqfXm3s$lambda$8(Modifier modifier, DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, Color color, Function3 function3, Function0 function0, boolean z, boolean z2, int i, float f, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m10733FormFieldDropDownViewyqfXm3s(modifier, dropDownFormFieldPropertyViewModel, color, function3, function0, z, z2, i, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit PreviewFormFieldDropDownView$lambda$2(int i, Composer composer, int i2) {
        PreviewFormFieldDropDownView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit UnderlineFormField$lambda$3(boolean z, boolean z2, Function0 function0, Function2 function2, Function2 function3, int i, Composer composer, int i2) {
        UnderlineFormField(z, z2, function0, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x0143  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:108:0x014e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0159  */
    /* JADX WARN: Code duplicated, block: B:117:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0179  */
    /* JADX WARN: Code duplicated, block: B:120:0x0180  */
    /* JADX WARN: Code duplicated, block: B:122:0x0183  */
    /* JADX WARN: Code duplicated, block: B:123:0x0185  */
    /* JADX WARN: Code duplicated, block: B:125:0x0189  */
    /* JADX WARN: Code duplicated, block: B:127:0x018c  */
    /* JADX WARN: Code duplicated, block: B:129:0x018f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0191  */
    /* JADX WARN: Code duplicated, block: B:133:0x0197  */
    /* JADX WARN: Code duplicated, block: B:134:0x019b  */
    /* JADX WARN: Code duplicated, block: B:136:0x019f  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x0211  */
    /* JADX WARN: Code duplicated, block: B:147:0x023a  */
    /* JADX WARN: Code duplicated, block: B:148:0x024a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0277  */
    /* JADX WARN: Code duplicated, block: B:152:0x0279  */
    /* JADX WARN: Code duplicated, block: B:155:0x0286  */
    /* JADX WARN: Code duplicated, block: B:159:0x0298  */
    /* JADX WARN: Code duplicated, block: B:162:0x031e  */
    /* JADX WARN: Code duplicated, block: B:165:0x032a  */
    /* JADX WARN: Code duplicated, block: B:166:0x032e  */
    /* JADX WARN: Code duplicated, block: B:169:0x037c  */
    /* JADX WARN: Code duplicated, block: B:170:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:172:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:173:0x0400  */
    /* JADX WARN: Code duplicated, block: B:176:0x040c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0415  */
    /* JADX WARN: Code duplicated, block: B:180:0x041f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0424  */
    /* JADX WARN: Code duplicated, block: B:185:0x0479  */
    /* JADX WARN: Code duplicated, block: B:187:0x0498  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:191:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:194:0x0520  */
    /* JADX WARN: Code duplicated, block: B:196:0x0530  */
    /* JADX WARN: Code duplicated, block: B:199:0x0546  */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    /* JADX WARN: Code duplicated, block: B:99:0x012d  */
    /* JADX INFO: renamed from: FormFieldDropDownView-yqfXm3s, reason: not valid java name */
    public static final <T> void m10733FormFieldDropDownViewyqfXm3s(Modifier modifier, final DropDownFormFieldPropertyViewModel<T> dropDownFormFieldPropertyViewModel, Color color, Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function3, Function0<Unit> function0, boolean z, boolean z2, int i, float f, final Function1<? super PickerItem<T>, Unit> onItemSelected, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        Color color2;
        int i5;
        int i6;
        int i7;
        Function0<Unit> function1;
        int i8;
        int i9;
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z4;
        Composer composer2;
        final Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function4;
        final int i15;
        final float f2;
        final boolean z5;
        final Modifier modifier3;
        final Color color3;
        final Function0<Unit> function2;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function5;
        boolean z7;
        int i16;
        final float f3;
        Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function6;
        boolean z8;
        int i17;
        boolean z9;
        Color color4;
        int i18;
        Modifier modifier4;
        final Context context;
        final FocusManager focusManager;
        final State stateCollectAsState;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        final Function0<Unit> function7;
        Object objRememberedValue2;
        MutableState mutableState;
        final int i19;
        boolean z10;
        boolean zChangedInstance;
        Object obj;
        final MutableState mutableState2;
        Function0<Unit> function8;
        Function0 function9;
        ComposableLambda composableLambdaRememberComposableLambda;
        final ComposableLambda composableLambdaRememberComposableLambda2;
        Function0<ComposeUiNode> constructor;
        FormFieldValidationError validationError;
        String message;
        long secondaryText;
        int i20;
        int i21;
        boolean z11;
        String str;
        float f4;
        int i22;
        final Function3<? super PickerItem<T>, ? super Composer, ? super Integer, Unit> function10;
        final boolean z12;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        int i23;
        final DropDownFormFieldPropertyViewModel<T> viewModel = dropDownFormFieldPropertyViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(1271066881);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldDropDownView)N(modifier,viewModel,dropDownBackgroundColor:c#ui.graphics.Color,itemView,onEmptyMenu,renderAsUnderline,uppercaseSheetTitle,trailingGlyphRes,trailingGlyphRotationDegrees,onItemSelected)71@3327L7,72@3376L7,73@3417L16,74@3450L24,75@3497L34,77@3562L487,91@4092L491,106@4631L553,126@5190L2031:FormFieldDropDownView.kt#4no5a7");
        int i24 = i3 & 1;
        if (i24 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        int i25 = i3 & 4;
        if (i25 == 0) {
            if ((i2 & 384) == 0) {
                color2 = color;
                i4 |= composerStartRestartGroup.changed(color2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        function1 = function0;
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 32;
                    if (i9 != 0) {
                        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        z3 = z;
                    } else {
                        z3 = z;
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changed(z3)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 64;
                    if (i11 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 12582912) != 0) {
                        i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(f)) {
                                i14 = 67108864;
                            } else {
                                i14 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i4 |= i14;
                        }
                        if ((i2 & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                                i23 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i23 = 268435456;
                            }
                            i4 |= i23;
                        }
                        if ((i4 & 306783379) != 306783378) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i24 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i25 != 0) {
                                    color2 = null;
                                }
                                if (i5 != 0) {
                                    function5 = null;
                                } else {
                                    function5 = function3;
                                }
                                if (i7 != 0) {
                                    function1 = null;
                                }
                                if (i9 != 0) {
                                    z3 = false;
                                }
                                if (i11 != 0) {
                                    z7 = true;
                                } else {
                                    z7 = z2;
                                }
                                if ((i3 & 128) != 0) {
                                    i16 = R.drawable.ic_diagnostic_chevron_right;
                                    i4 &= -29360129;
                                } else {
                                    i16 = i;
                                }
                                if (i13 != 0) {
                                    f3 = 90.0f;
                                } else {
                                    f3 = f;
                                }
                                function6 = function5;
                                z8 = z3;
                                i17 = i4;
                                z9 = z7;
                                color4 = color2;
                                i18 = i16;
                                modifier4 = modifier2;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 128) != 0) {
                                    i4 &= -29360129;
                                }
                                function6 = function3;
                                z9 = z2;
                                i18 = i;
                                f3 = f;
                                z8 = z3;
                                modifier4 = modifier2;
                                i17 = i4;
                                color4 = color2;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                            }
                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume = composerStartRestartGroup.consume(localContext);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            context = (Context) objConsume;
                            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            focusManager = (FocusManager) objConsume2;
                            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            coroutineScope = (CoroutineScope) objRememberedValue;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            function7 = function1;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            mutableState = (MutableState) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                            i19 = i18;
                            if ((i17 & 57344) == 16384) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            zChangedInstance = z10 | zChangedInstance3 | composerStartRestartGroup.changedInstance(viewModel);
                            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                mutableState2 = mutableState;
                                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                    }
                                };
                                function8 = function7;
                                viewModel = viewModel;
                                composerStartRestartGroup.updateRememberedValue(obj);
                            } else {
                                function8 = function7;
                                obj = objRememberedValue4;
                                mutableState2 = mutableState;
                            }
                            function9 = (Function0) obj;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                            composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            }, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                            if (z8) {
                                composerStartRestartGroup.startReplaceGroup(646856691);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                                UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                                composerStartRestartGroup.endReplaceGroup();
                                i21 = i19;
                                f4 = f3;
                                z11 = true;
                                i22 = 0;
                                i20 = 54;
                                composer2 = composerStartRestartGroup;
                                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                            } else {
                                composerStartRestartGroup.startReplaceGroup(647152338);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                                String label = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                                boolean zIsEnabled = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                                boolean zIsReadOnly = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                                boolean zIsFocused = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                                boolean hasRequiredFieldError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                                validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                                if (validationError != null) {
                                    message = validationError.getMessage();
                                } else {
                                    message = null;
                                }
                                if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                                } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                                    secondaryText = ColorsKt.getWarningOrange();
                                } else {
                                    secondaryText = ColorKt.getSecondaryText();
                                }
                                long j = secondaryText;
                                i20 = 54;
                                float f5 = f3;
                                i21 = i19;
                                z11 = true;
                                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                                f4 = f5;
                                i22 = 0;
                                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                                composer2 = composerStartRestartGroup;
                                composer2.endReplaceGroup();
                            }
                            if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                                composer2.startReplaceGroup(647902197);
                                ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                                final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                                zChangedInstance2 = composer2.changedInstance(viewModel);
                                objRememberedValue3 = composer2.rememberedValue();
                                if (!zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                Function0 function11 = (Function0) objRememberedValue3;
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                                String strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                                function10 = function6;
                                z12 = z9;
                                Composer composer3 = composer2;
                                CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function11, null, cCCModalSheetStateRememberCCCModalSheetState, rectangleShape, 0L, 0L, strStringResource, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer2, i20), composer3, 3072, 3072, 8114);
                                composer2 = composer3;
                                composer2.endReplaceGroup();
                            } else {
                                function10 = function6;
                                z12 = z9;
                                composer2.startReplaceGroup(648799771);
                                composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            i15 = i21;
                            function4 = function10;
                            z6 = z12;
                            modifier3 = modifier4;
                            f2 = f4;
                            color3 = color4;
                            z5 = z8;
                            function2 = function8;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function4 = function3;
                            i15 = i;
                            f2 = f;
                            z5 = z3;
                            modifier3 = modifier2;
                            color3 = color2;
                            function2 = function1;
                            z6 = z2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                            i23 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i23 = 268435456;
                        }
                        i4 |= i23;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        } else {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                        }
                        ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume3 = composerStartRestartGroup.consume(localContext2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context = (Context) objConsume3;
                        ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume4 = composerStartRestartGroup.consume(localFocusManager2);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        focusManager = (FocusManager) objConsume4;
                        stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = function1;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                        i19 = i18;
                        if ((i17 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChangedInstance = z10 | zChangedInstance4 | composerStartRestartGroup.changedInstance(viewModel);
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        } else {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        }
                        function9 = (Function0) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                        if (z8) {
                            composerStartRestartGroup.startReplaceGroup(646856691);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                            UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                            composerStartRestartGroup.endReplaceGroup();
                            i21 = i19;
                            f4 = f3;
                            z11 = true;
                            i22 = 0;
                            i20 = 54;
                            composer2 = composerStartRestartGroup;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        } else {
                            composerStartRestartGroup.startReplaceGroup(647152338);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                            String label2 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                            boolean zIsEnabled2 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                            boolean zIsReadOnly2 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                            boolean zIsFocused2 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                            boolean hasRequiredFieldError2 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                            validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                            if (validationError != null) {
                                message = validationError.getMessage();
                            } else {
                                message = null;
                            }
                            if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                            } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                                secondaryText = ColorsKt.getWarningOrange();
                            } else {
                                secondaryText = ColorKt.getSecondaryText();
                            }
                            long j2 = secondaryText;
                            i20 = 54;
                            float f6 = f3;
                            i21 = i19;
                            z11 = true;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                            f4 = f6;
                            i22 = 0;
                            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label2, null, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message, j2, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceGroup();
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                            composer2.startReplaceGroup(647902197);
                            ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                            final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState2 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                            zChangedInstance2 = composer2.changedInstance(viewModel);
                            objRememberedValue3 = composer2.rememberedValue();
                            if (!zChangedInstance2) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function12 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Shape rectangleShape2 = RectangleShapeKt.getRectangleShape();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                            function10 = function6;
                            z12 = z9;
                            Composer composer4 = composer2;
                            CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function12, null, cCCModalSheetStateRememberCCCModalSheetState2, rectangleShape2, 0L, 0L, strStringResource2, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState2, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer2, i20), composer4, 3072, 3072, 8114);
                            composer2 = composer4;
                            composer2.endReplaceGroup();
                        } else {
                            function10 = function6;
                            z12 = z9;
                            composer2.startReplaceGroup(648799771);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i15 = i21;
                        function4 = function10;
                        z6 = z12;
                        modifier3 = modifier4;
                        f2 = f4;
                        color3 = color4;
                        z5 = z8;
                        function2 = function8;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function4 = function3;
                        i15 = i;
                        f2 = f;
                        z5 = z3;
                        modifier3 = modifier2;
                        color3 = color2;
                        function2 = function1;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                function1 = function0;
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                            i23 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i23 = 268435456;
                        }
                        i4 |= i23;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        } else {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                        }
                        ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume5 = composerStartRestartGroup.consume(localContext3);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context = (Context) objConsume5;
                        ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume6 = composerStartRestartGroup.consume(localFocusManager3);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        focusManager = (FocusManager) objConsume6;
                        stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = function1;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                        i19 = i18;
                        if ((i17 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChangedInstance = z10 | zChangedInstance5 | composerStartRestartGroup.changedInstance(viewModel);
                        Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        } else {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        }
                        function9 = (Function0) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                        if (z8) {
                            composerStartRestartGroup.startReplaceGroup(646856691);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                            UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                            composerStartRestartGroup.endReplaceGroup();
                            i21 = i19;
                            f4 = f3;
                            z11 = true;
                            i22 = 0;
                            i20 = 54;
                            composer2 = composerStartRestartGroup;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        } else {
                            composerStartRestartGroup.startReplaceGroup(647152338);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                            String label3 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                            boolean zIsEnabled3 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                            boolean zIsReadOnly3 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                            boolean zIsFocused3 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                            boolean hasRequiredFieldError3 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                            validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                            if (validationError != null) {
                                message = validationError.getMessage();
                            } else {
                                message = null;
                            }
                            if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                            } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                                secondaryText = ColorsKt.getWarningOrange();
                            } else {
                                secondaryText = ColorKt.getSecondaryText();
                            }
                            long j3 = secondaryText;
                            i20 = 54;
                            float f7 = f3;
                            i21 = i19;
                            z11 = true;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                            f4 = f7;
                            i22 = 0;
                            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label3, null, null, zIsEnabled3, zIsReadOnly3, zIsFocused3, hasRequiredFieldError3, message, j3, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceGroup();
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                            composer2.startReplaceGroup(647902197);
                            ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                            final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState3 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                            zChangedInstance2 = composer2.changedInstance(viewModel);
                            objRememberedValue3 = composer2.rememberedValue();
                            if (!zChangedInstance2) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function13 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Shape rectangleShape3 = RectangleShapeKt.getRectangleShape();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                            function10 = function6;
                            z12 = z9;
                            Composer composer5 = composer2;
                            CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function13, null, cCCModalSheetStateRememberCCCModalSheetState3, rectangleShape3, 0L, 0L, strStringResource3, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState3, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer2, i20), composer5, 3072, 3072, 8114);
                            composer2 = composer5;
                            composer2.endReplaceGroup();
                        } else {
                            function10 = function6;
                            z12 = z9;
                            composer2.startReplaceGroup(648799771);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i15 = i21;
                        function4 = function10;
                        z6 = z12;
                        modifier3 = modifier4;
                        f2 = f4;
                        color3 = color4;
                        z5 = z8;
                        function2 = function8;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function4 = function3;
                        i15 = i;
                        f2 = f;
                        z5 = z3;
                        modifier3 = modifier2;
                        color3 = color2;
                        function2 = function1;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume7 = composerStartRestartGroup.consume(localContext4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume7;
                    ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume8 = composerStartRestartGroup.consume(localFocusManager4);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume8;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance6 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label4 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled4 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly4 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused4 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError4 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j4 = secondaryText;
                        i20 = 54;
                        float f8 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f8;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label4, null, null, zIsEnabled4, zIsReadOnly4, zIsFocused4, hasRequiredFieldError4, message, j4, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState4 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function14 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape4 = RectangleShapeKt.getRectangleShape();
                        String strStringResource4 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer6 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function14, null, cCCModalSheetStateRememberCCCModalSheetState4, rectangleShape4, 0L, 0L, strStringResource4, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState4, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer6, 3072, 3072, 8114);
                        composer2 = composer6;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                            i23 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i23 = 268435456;
                        }
                        i4 |= i23;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        } else {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                        }
                        ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume9 = composerStartRestartGroup.consume(localContext5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context = (Context) objConsume9;
                        ProvidableCompositionLocal<FocusManager> localFocusManager5 = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume10 = composerStartRestartGroup.consume(localFocusManager5);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        focusManager = (FocusManager) objConsume10;
                        stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = function1;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                        i19 = i18;
                        if ((i17 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChangedInstance = z10 | zChangedInstance7 | composerStartRestartGroup.changedInstance(viewModel);
                        Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        } else {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        }
                        function9 = (Function0) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                        if (z8) {
                            composerStartRestartGroup.startReplaceGroup(646856691);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                            UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                            composerStartRestartGroup.endReplaceGroup();
                            i21 = i19;
                            f4 = f3;
                            z11 = true;
                            i22 = 0;
                            i20 = 54;
                            composer2 = composerStartRestartGroup;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        } else {
                            composerStartRestartGroup.startReplaceGroup(647152338);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                            String label5 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                            boolean zIsEnabled5 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                            boolean zIsReadOnly5 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                            boolean zIsFocused5 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                            boolean hasRequiredFieldError5 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                            validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                            if (validationError != null) {
                                message = validationError.getMessage();
                            } else {
                                message = null;
                            }
                            if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                            } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                                secondaryText = ColorsKt.getWarningOrange();
                            } else {
                                secondaryText = ColorKt.getSecondaryText();
                            }
                            long j5 = secondaryText;
                            i20 = 54;
                            float f9 = f3;
                            i21 = i19;
                            z11 = true;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                            f4 = f9;
                            i22 = 0;
                            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label5, null, null, zIsEnabled5, zIsReadOnly5, zIsFocused5, hasRequiredFieldError5, message, j5, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceGroup();
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                            composer2.startReplaceGroup(647902197);
                            ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                            final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState5 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                            zChangedInstance2 = composer2.changedInstance(viewModel);
                            objRememberedValue3 = composer2.rememberedValue();
                            if (!zChangedInstance2) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function15 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Shape rectangleShape5 = RectangleShapeKt.getRectangleShape();
                            String strStringResource5 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                            function10 = function6;
                            z12 = z9;
                            Composer composer7 = composer2;
                            CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function15, null, cCCModalSheetStateRememberCCCModalSheetState5, rectangleShape5, 0L, 0L, strStringResource5, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState5, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer2, i20), composer7, 3072, 3072, 8114);
                            composer2 = composer7;
                            composer2.endReplaceGroup();
                        } else {
                            function10 = function6;
                            z12 = z9;
                            composer2.startReplaceGroup(648799771);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i15 = i21;
                        function4 = function10;
                        z6 = z12;
                        modifier3 = modifier4;
                        f2 = f4;
                        color3 = color4;
                        z5 = z8;
                        function2 = function8;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function4 = function3;
                        i15 = i;
                        f2 = f;
                        z5 = z3;
                        modifier3 = modifier2;
                        color3 = color2;
                        function2 = function1;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume11 = composerStartRestartGroup.consume(localContext6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume11;
                    ProvidableCompositionLocal<FocusManager> localFocusManager6 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume12 = composerStartRestartGroup.consume(localFocusManager6);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume12;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance8 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label6 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled6 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly6 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused6 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError6 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j6 = secondaryText;
                        i20 = 54;
                        float f10 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f10;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label6, null, null, zIsEnabled6, zIsReadOnly6, zIsFocused6, hasRequiredFieldError6, message, j6, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState6 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function16 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape6 = RectangleShapeKt.getRectangleShape();
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer8 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function16, null, cCCModalSheetStateRememberCCCModalSheetState6, rectangleShape6, 0L, 0L, strStringResource6, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState6, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer8, 3072, 3072, 8114);
                        composer2 = composer8;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function1 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z3 = z;
            } else {
                z3 = z;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume13 = composerStartRestartGroup.consume(localContext7);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume13;
                    ProvidableCompositionLocal<FocusManager> localFocusManager7 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume14 = composerStartRestartGroup.consume(localFocusManager7);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume14;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance9 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label7 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled7 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly7 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused7 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError7 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j7 = secondaryText;
                        i20 = 54;
                        float f11 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f11;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label7, null, null, zIsEnabled7, zIsReadOnly7, zIsFocused7, hasRequiredFieldError7, message, j7, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState7 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function17 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape7 = RectangleShapeKt.getRectangleShape();
                        String strStringResource7 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer9 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function17, null, cCCModalSheetStateRememberCCCModalSheetState7, rectangleShape7, 0L, 0L, strStringResource7, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState7, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer9, 3072, 3072, 8114);
                        composer2 = composer9;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                    i23 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i23 = 268435456;
                }
                i4 |= i23;
            }
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                } else {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                }
                ProvidableCompositionLocal<Context> localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume15 = composerStartRestartGroup.consume(localContext8);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume15;
                ProvidableCompositionLocal<FocusManager> localFocusManager8 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume16 = composerStartRestartGroup.consume(localFocusManager8);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume16;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                i19 = i18;
                if ((i17 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChangedInstance = z10 | zChangedInstance10 | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                function9 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(646856691);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                    UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                    composerStartRestartGroup.endReplaceGroup();
                    i21 = i19;
                    f4 = f3;
                    z11 = true;
                    i22 = 0;
                    i20 = 54;
                    composer2 = composerStartRestartGroup;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                } else {
                    composerStartRestartGroup.startReplaceGroup(647152338);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                    String label8 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                    boolean zIsEnabled8 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                    boolean zIsReadOnly8 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                    boolean zIsFocused8 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                    boolean hasRequiredFieldError8 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                    validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = null;
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                        secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                    } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j8 = secondaryText;
                    i20 = 54;
                    float f12 = f3;
                    i21 = i19;
                    z11 = true;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    f4 = f12;
                    i22 = 0;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label8, null, null, zIsEnabled8, zIsReadOnly8, zIsFocused8, hasRequiredFieldError8, message, j8, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                    composer2.startReplaceGroup(647902197);
                    ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                    final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState8 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                    zChangedInstance2 = composer2.changedInstance(viewModel);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function18 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Shape rectangleShape8 = RectangleShapeKt.getRectangleShape();
                    String strStringResource8 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                    function10 = function6;
                    z12 = z9;
                    Composer composer10 = composer2;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function18, null, cCCModalSheetStateRememberCCCModalSheetState8, rectangleShape8, 0L, 0L, strStringResource8, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState8, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer2, i20), composer10, 3072, 3072, 8114);
                    composer2 = composer10;
                    composer2.endReplaceGroup();
                } else {
                    function10 = function6;
                    z12 = z9;
                    composer2.startReplaceGroup(648799771);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i15 = i21;
                function4 = function10;
                z6 = z12;
                modifier3 = modifier4;
                f2 = f4;
                color3 = color4;
                z5 = z8;
                function2 = function8;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
                i15 = i;
                f2 = f;
                z5 = z3;
                modifier3 = modifier2;
                color3 = color2;
                function2 = function1;
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        color2 = color;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 32;
                if (i9 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 64;
                if (i11 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i4 |= i12;
                }
                if ((i2 & 12582912) != 0) {
                    i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(f)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                            i23 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i23 = 268435456;
                        }
                        i4 |= i23;
                    }
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        } else {
                            if (i24 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i25 != 0) {
                                color2 = null;
                            }
                            if (i5 != 0) {
                                function5 = null;
                            } else {
                                function5 = function3;
                            }
                            if (i7 != 0) {
                                function1 = null;
                            }
                            if (i9 != 0) {
                                z3 = false;
                            }
                            if (i11 != 0) {
                                z7 = true;
                            } else {
                                z7 = z2;
                            }
                            if ((i3 & 128) != 0) {
                                i16 = R.drawable.ic_diagnostic_chevron_right;
                                i4 &= -29360129;
                            } else {
                                i16 = i;
                            }
                            if (i13 != 0) {
                                f3 = 90.0f;
                            } else {
                                f3 = f;
                            }
                            function6 = function5;
                            z8 = z3;
                            i17 = i4;
                            z9 = z7;
                            color4 = color2;
                            i18 = i16;
                            modifier4 = modifier2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                        }
                        ProvidableCompositionLocal<Context> localContext9 = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume17 = composerStartRestartGroup.consume(localContext9);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        context = (Context) objConsume17;
                        ProvidableCompositionLocal<FocusManager> localFocusManager9 = CompositionLocalsKt.getLocalFocusManager();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume18 = composerStartRestartGroup.consume(localFocusManager9);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        focusManager = (FocusManager) objConsume18;
                        stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        coroutineScope = (CoroutineScope) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = function1;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                        boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                        i19 = i18;
                        if ((i17 & 57344) == 16384) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zChangedInstance = z10 | zChangedInstance11 | composerStartRestartGroup.changedInstance(viewModel);
                        Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance) {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        } else {
                            mutableState2 = mutableState;
                            obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                                }
                            };
                            function8 = function7;
                            viewModel = viewModel;
                            composerStartRestartGroup.updateRememberedValue(obj);
                        }
                        function9 = (Function0) obj;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                        if (z8) {
                            composerStartRestartGroup.startReplaceGroup(646856691);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                            UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                            composerStartRestartGroup.endReplaceGroup();
                            i21 = i19;
                            f4 = f3;
                            z11 = true;
                            i22 = 0;
                            i20 = 54;
                            composer2 = composerStartRestartGroup;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        } else {
                            composerStartRestartGroup.startReplaceGroup(647152338);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                            String label9 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                            boolean zIsEnabled9 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                            boolean zIsReadOnly9 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                            boolean zIsFocused9 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                            boolean hasRequiredFieldError9 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                            validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                            if (validationError != null) {
                                message = validationError.getMessage();
                            } else {
                                message = null;
                            }
                            if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                            } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                                secondaryText = ColorsKt.getWarningOrange();
                            } else {
                                secondaryText = ColorKt.getSecondaryText();
                            }
                            long j9 = secondaryText;
                            i20 = 54;
                            float f13 = f3;
                            i21 = i19;
                            z11 = true;
                            str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                            f4 = f13;
                            i22 = 0;
                            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label9, null, null, zIsEnabled9, zIsReadOnly9, zIsFocused9, hasRequiredFieldError9, message, j9, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                            composer2 = composerStartRestartGroup;
                            composer2.endReplaceGroup();
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                            composer2.startReplaceGroup(647902197);
                            ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                            final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState9 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                            zChangedInstance2 = composer2.changedInstance(viewModel);
                            objRememberedValue3 = composer2.rememberedValue();
                            if (!zChangedInstance2) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            } else {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            Function0 function19 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Shape rectangleShape9 = RectangleShapeKt.getRectangleShape();
                            String strStringResource9 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                            function10 = function6;
                            z12 = z9;
                            Composer composer11 = composer2;
                            CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function19, null, cCCModalSheetStateRememberCCCModalSheetState9, rectangleShape9, 0L, 0L, strStringResource9, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState9, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer2, i20), composer11, 3072, 3072, 8114);
                            composer2 = composer11;
                            composer2.endReplaceGroup();
                        } else {
                            function10 = function6;
                            z12 = z9;
                            composer2.startReplaceGroup(648799771);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i15 = i21;
                        function4 = function10;
                        z6 = z12;
                        modifier3 = modifier4;
                        f2 = f4;
                        color3 = color4;
                        z5 = z8;
                        function2 = function8;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function4 = function3;
                        i15 = i;
                        f2 = f;
                        z5 = z3;
                        modifier3 = modifier2;
                        color3 = color2;
                        function2 = function1;
                        z6 = z2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext10 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume19 = composerStartRestartGroup.consume(localContext10);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume19;
                    ProvidableCompositionLocal<FocusManager> localFocusManager10 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume110 = composerStartRestartGroup.consume(localFocusManager10);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume110;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance12 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label10 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled10 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly10 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused10 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError10 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j10 = secondaryText;
                        i20 = 54;
                        float f14 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f14;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label10, null, null, zIsEnabled10, zIsReadOnly10, zIsFocused10, hasRequiredFieldError10, message, j10, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState10 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function110 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape10 = RectangleShapeKt.getRectangleShape();
                        String strStringResource10 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer12 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function110, null, cCCModalSheetStateRememberCCCModalSheetState10, rectangleShape10, 0L, 0L, strStringResource10, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState10, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer12, 3072, 3072, 8114);
                        composer2 = composer12;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            function1 = function0;
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z3 = z;
            } else {
                z3 = z;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext11 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume111 = composerStartRestartGroup.consume(localContext11);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume111;
                    ProvidableCompositionLocal<FocusManager> localFocusManager11 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume112 = composerStartRestartGroup.consume(localFocusManager11);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume112;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance13 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label11 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled11 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly11 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused11 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError11 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j11 = secondaryText;
                        i20 = 54;
                        float f15 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f15;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label11, null, null, zIsEnabled11, zIsReadOnly11, zIsFocused11, hasRequiredFieldError11, message, j11, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState11 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function111 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape11 = RectangleShapeKt.getRectangleShape();
                        String strStringResource11 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer13 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function111, null, cCCModalSheetStateRememberCCCModalSheetState11, rectangleShape11, 0L, 0L, strStringResource11, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState11, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer13, 3072, 3072, 8114);
                        composer2 = composer13;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                    i23 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i23 = 268435456;
                }
                i4 |= i23;
            }
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                } else {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                }
                ProvidableCompositionLocal<Context> localContext12 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume113 = composerStartRestartGroup.consume(localContext12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume113;
                ProvidableCompositionLocal<FocusManager> localFocusManager12 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume114 = composerStartRestartGroup.consume(localFocusManager12);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume114;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                i19 = i18;
                if ((i17 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChangedInstance = z10 | zChangedInstance14 | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                function9 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(646856691);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                    UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                    composerStartRestartGroup.endReplaceGroup();
                    i21 = i19;
                    f4 = f3;
                    z11 = true;
                    i22 = 0;
                    i20 = 54;
                    composer2 = composerStartRestartGroup;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                } else {
                    composerStartRestartGroup.startReplaceGroup(647152338);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                    String label12 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                    boolean zIsEnabled12 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                    boolean zIsReadOnly12 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                    boolean zIsFocused12 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                    boolean hasRequiredFieldError12 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                    validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = null;
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                        secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                    } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j12 = secondaryText;
                    i20 = 54;
                    float f16 = f3;
                    i21 = i19;
                    z11 = true;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    f4 = f16;
                    i22 = 0;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label12, null, null, zIsEnabled12, zIsReadOnly12, zIsFocused12, hasRequiredFieldError12, message, j12, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                    composer2.startReplaceGroup(647902197);
                    ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                    final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState12 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                    zChangedInstance2 = composer2.changedInstance(viewModel);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function112 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Shape rectangleShape12 = RectangleShapeKt.getRectangleShape();
                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                    function10 = function6;
                    z12 = z9;
                    Composer composer14 = composer2;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function112, null, cCCModalSheetStateRememberCCCModalSheetState12, rectangleShape12, 0L, 0L, strStringResource12, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState12, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer2, i20), composer14, 3072, 3072, 8114);
                    composer2 = composer14;
                    composer2.endReplaceGroup();
                } else {
                    function10 = function6;
                    z12 = z9;
                    composer2.startReplaceGroup(648799771);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i15 = i21;
                function4 = function10;
                z6 = z12;
                modifier3 = modifier4;
                f2 = f4;
                color3 = color4;
                z5 = z8;
                function2 = function8;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
                i15 = i;
                f2 = f;
                z5 = z3;
                modifier3 = modifier2;
                color3 = color2;
                function2 = function1;
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            i9 = i3 & 32;
            if (i9 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z3 = z;
            } else {
                z3 = z;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 64;
            if (i11 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i4 |= i12;
            }
            if ((i2 & 12582912) != 0) {
                i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                        i23 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i23 = 268435456;
                    }
                    i4 |= i23;
                }
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    } else {
                        if (i24 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i25 != 0) {
                            color2 = null;
                        }
                        if (i5 != 0) {
                            function5 = null;
                        } else {
                            function5 = function3;
                        }
                        if (i7 != 0) {
                            function1 = null;
                        }
                        if (i9 != 0) {
                            z3 = false;
                        }
                        if (i11 != 0) {
                            z7 = true;
                        } else {
                            z7 = z2;
                        }
                        if ((i3 & 128) != 0) {
                            i16 = R.drawable.ic_diagnostic_chevron_right;
                            i4 &= -29360129;
                        } else {
                            i16 = i;
                        }
                        if (i13 != 0) {
                            f3 = 90.0f;
                        } else {
                            f3 = f;
                        }
                        function6 = function5;
                        z8 = z3;
                        i17 = i4;
                        z9 = z7;
                        color4 = color2;
                        i18 = i16;
                        modifier4 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext13 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume115 = composerStartRestartGroup.consume(localContext13);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume115;
                    ProvidableCompositionLocal<FocusManager> localFocusManager13 = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume116 = composerStartRestartGroup.consume(localFocusManager13);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume116;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = function1;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                    boolean zChangedInstance15 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                    i19 = i18;
                    if ((i17 & 57344) == 16384) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zChangedInstance = z10 | zChangedInstance15 | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        mutableState2 = mutableState;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                            }
                        };
                        function8 = function7;
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    }
                    function9 = (Function0) obj;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                    if (z8) {
                        composerStartRestartGroup.startReplaceGroup(646856691);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                        UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                        composerStartRestartGroup.endReplaceGroup();
                        i21 = i19;
                        f4 = f3;
                        z11 = true;
                        i22 = 0;
                        i20 = 54;
                        composer2 = composerStartRestartGroup;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    } else {
                        composerStartRestartGroup.startReplaceGroup(647152338);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                        String label13 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                        boolean zIsEnabled13 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                        boolean zIsReadOnly13 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                        boolean zIsFocused13 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                        boolean hasRequiredFieldError13 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                        validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                        if (validationError != null) {
                            message = validationError.getMessage();
                        } else {
                            message = null;
                        }
                        if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                            secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                        } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                            secondaryText = ColorsKt.getWarningOrange();
                        } else {
                            secondaryText = ColorKt.getSecondaryText();
                        }
                        long j13 = secondaryText;
                        i20 = 54;
                        float f17 = f3;
                        i21 = i19;
                        z11 = true;
                        str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                        f4 = f17;
                        i22 = 0;
                        TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label13, null, null, zIsEnabled13, zIsReadOnly13, zIsFocused13, hasRequiredFieldError13, message, j13, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                        composer2.startReplaceGroup(647902197);
                        ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState13 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                        zChangedInstance2 = composer2.changedInstance(viewModel);
                        objRememberedValue3 = composer2.rememberedValue();
                        if (!zChangedInstance2) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function113 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Shape rectangleShape13 = RectangleShapeKt.getRectangleShape();
                        String strStringResource13 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                        function10 = function6;
                        z12 = z9;
                        Composer composer15 = composer2;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function113, null, cCCModalSheetStateRememberCCCModalSheetState13, rectangleShape13, 0L, 0L, strStringResource13, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState13, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer2, i20), composer15, 3072, 3072, 8114);
                        composer2 = composer15;
                        composer2.endReplaceGroup();
                    } else {
                        function10 = function6;
                        z12 = z9;
                        composer2.startReplaceGroup(648799771);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i15 = i21;
                    function4 = function10;
                    z6 = z12;
                    modifier3 = modifier4;
                    f2 = f4;
                    color3 = color4;
                    z5 = z8;
                    function2 = function8;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function3;
                    i15 = i;
                    f2 = f;
                    z5 = z3;
                    modifier3 = modifier2;
                    color3 = color2;
                    function2 = function1;
                    z6 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                    i23 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i23 = 268435456;
                }
                i4 |= i23;
            }
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                } else {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                }
                ProvidableCompositionLocal<Context> localContext14 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume117 = composerStartRestartGroup.consume(localContext14);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume117;
                ProvidableCompositionLocal<FocusManager> localFocusManager14 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume118 = composerStartRestartGroup.consume(localFocusManager14);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume118;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                boolean zChangedInstance16 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                i19 = i18;
                if ((i17 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChangedInstance = z10 | zChangedInstance16 | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                function9 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(646856691);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                    UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                    composerStartRestartGroup.endReplaceGroup();
                    i21 = i19;
                    f4 = f3;
                    z11 = true;
                    i22 = 0;
                    i20 = 54;
                    composer2 = composerStartRestartGroup;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                } else {
                    composerStartRestartGroup.startReplaceGroup(647152338);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                    String label14 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                    boolean zIsEnabled14 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                    boolean zIsReadOnly14 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                    boolean zIsFocused14 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                    boolean hasRequiredFieldError14 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                    validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = null;
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                        secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                    } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j14 = secondaryText;
                    i20 = 54;
                    float f18 = f3;
                    i21 = i19;
                    z11 = true;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    f4 = f18;
                    i22 = 0;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label14, null, null, zIsEnabled14, zIsReadOnly14, zIsFocused14, hasRequiredFieldError14, message, j14, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                    composer2.startReplaceGroup(647902197);
                    ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                    final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState14 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                    zChangedInstance2 = composer2.changedInstance(viewModel);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function114 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Shape rectangleShape14 = RectangleShapeKt.getRectangleShape();
                    String strStringResource14 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                    function10 = function6;
                    z12 = z9;
                    Composer composer16 = composer2;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function114, null, cCCModalSheetStateRememberCCCModalSheetState14, rectangleShape14, 0L, 0L, strStringResource14, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState14, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer2, i20), composer16, 3072, 3072, 8114);
                    composer2 = composer16;
                    composer2.endReplaceGroup();
                } else {
                    function10 = function6;
                    z12 = z9;
                    composer2.startReplaceGroup(648799771);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i15 = i21;
                function4 = function10;
                z6 = z12;
                modifier3 = modifier4;
                f2 = f4;
                color3 = color4;
                z5 = z8;
                function2 = function8;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
                i15 = i;
                f2 = f;
                z5 = z3;
                modifier3 = modifier2;
                color3 = color2;
                function2 = function1;
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function1 = function0;
        i9 = i3 & 32;
        if (i9 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z3 = z;
        } else {
            z3 = z;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 64;
        if (i11 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i4 |= i12;
        }
        if ((i2 & 12582912) != 0) {
            i4 |= ((i3 & 128) == 0 || !composerStartRestartGroup.changed(i)) ? 4194304 : 8388608;
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i14;
            }
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                    i23 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i23 = 268435456;
                }
                i4 |= i23;
            }
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                } else {
                    if (i24 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i25 != 0) {
                        color2 = null;
                    }
                    if (i5 != 0) {
                        function5 = null;
                    } else {
                        function5 = function3;
                    }
                    if (i7 != 0) {
                        function1 = null;
                    }
                    if (i9 != 0) {
                        z3 = false;
                    }
                    if (i11 != 0) {
                        z7 = true;
                    } else {
                        z7 = z2;
                    }
                    if ((i3 & 128) != 0) {
                        i16 = R.drawable.ic_diagnostic_chevron_right;
                        i4 &= -29360129;
                    } else {
                        i16 = i;
                    }
                    if (i13 != 0) {
                        f3 = 90.0f;
                    } else {
                        f3 = f;
                    }
                    function6 = function5;
                    z8 = z3;
                    i17 = i4;
                    z9 = z7;
                    color4 = color2;
                    i18 = i16;
                    modifier4 = modifier2;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
                }
                ProvidableCompositionLocal<Context> localContext15 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume119 = composerStartRestartGroup.consume(localContext15);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume119;
                ProvidableCompositionLocal<FocusManager> localFocusManager15 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume1110 = composerStartRestartGroup.consume(localFocusManager15);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume1110;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = function1;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                boolean zChangedInstance17 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
                i19 = i18;
                if ((i17 & 57344) == 16384) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zChangedInstance = z10 | zChangedInstance17 | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    mutableState2 = mutableState;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                        }
                    };
                    function8 = function7;
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                function9 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
                if (z8) {
                    composerStartRestartGroup.startReplaceGroup(646856691);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                    UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                    composerStartRestartGroup.endReplaceGroup();
                    i21 = i19;
                    f4 = f3;
                    z11 = true;
                    i22 = 0;
                    i20 = 54;
                    composer2 = composerStartRestartGroup;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                } else {
                    composerStartRestartGroup.startReplaceGroup(647152338);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                    String label15 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                    boolean zIsEnabled15 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                    boolean zIsReadOnly15 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                    boolean zIsFocused15 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                    boolean hasRequiredFieldError15 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                    validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = null;
                    }
                    if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                        secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                    } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j15 = secondaryText;
                    i20 = 54;
                    float f19 = f3;
                    i21 = i19;
                    z11 = true;
                    str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                    f4 = f19;
                    i22 = 0;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label15, null, null, zIsEnabled15, zIsReadOnly15, zIsFocused15, hasRequiredFieldError15, message, j15, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                    composer2.startReplaceGroup(647902197);
                    ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                    final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState15 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                    zChangedInstance2 = composer2.changedInstance(viewModel);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function115 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Shape rectangleShape15 = RectangleShapeKt.getRectangleShape();
                    String strStringResource15 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                    function10 = function6;
                    z12 = z9;
                    Composer composer17 = composer2;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function115, null, cCCModalSheetStateRememberCCCModalSheetState15, rectangleShape15, 0L, 0L, strStringResource15, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState15, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer2, i20), composer17, 3072, 3072, 8114);
                    composer2 = composer17;
                    composer2.endReplaceGroup();
                } else {
                    function10 = function6;
                    z12 = z9;
                    composer2.startReplaceGroup(648799771);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i15 = i21;
                function4 = function10;
                z6 = z12;
                modifier3 = modifier4;
                f2 = f4;
                color3 = color4;
                z5 = z8;
                function2 = function8;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function3;
                i15 = i;
                f2 = f;
                z5 = z3;
                modifier3 = modifier2;
                color3 = color2;
                function2 = function1;
                z6 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        if ((i2 & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(onItemSelected)) {
                i23 = GroupFlagsKt.HasMovableContentFlag;
            } else {
                i23 = 268435456;
            }
            i4 |= i23;
        }
        if ((i4 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i24 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i25 != 0) {
                    color2 = null;
                }
                if (i5 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i7 != 0) {
                    function1 = null;
                }
                if (i9 != 0) {
                    z3 = false;
                }
                if (i11 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if ((i3 & 128) != 0) {
                    i16 = R.drawable.ic_diagnostic_chevron_right;
                    i4 &= -29360129;
                } else {
                    i16 = i;
                }
                if (i13 != 0) {
                    f3 = 90.0f;
                } else {
                    f3 = f;
                }
                function6 = function5;
                z8 = z3;
                i17 = i4;
                z9 = z7;
                color4 = color2;
                i18 = i16;
                modifier4 = modifier2;
            } else {
                if (i24 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i25 != 0) {
                    color2 = null;
                }
                if (i5 != 0) {
                    function5 = null;
                } else {
                    function5 = function3;
                }
                if (i7 != 0) {
                    function1 = null;
                }
                if (i9 != 0) {
                    z3 = false;
                }
                if (i11 != 0) {
                    z7 = true;
                } else {
                    z7 = z2;
                }
                if ((i3 & 128) != 0) {
                    i16 = R.drawable.ic_diagnostic_chevron_right;
                    i4 &= -29360129;
                } else {
                    i16 = i;
                }
                if (i13 != 0) {
                    f3 = 90.0f;
                } else {
                    f3 = f;
                }
                function6 = function5;
                z8 = z3;
                i17 = i4;
                z9 = z7;
                color4 = color2;
                i18 = i16;
                modifier4 = modifier2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1271066881, i17, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView (FormFieldDropDownView.kt:70)");
            }
            ProvidableCompositionLocal<Context> localContext16 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume1111 = composerStartRestartGroup.consume(localContext16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume1111;
            ProvidableCompositionLocal<FocusManager> localFocusManager16 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume1112 = composerStartRestartGroup.consume(localFocusManager16);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume1112;
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function7 = function1;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724583523, "CC(remember):FormFieldDropDownView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724586056, "CC(remember):FormFieldDropDownView.kt#9igjgp");
            boolean zChangedInstance18 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changed(stateCollectAsState);
            i19 = i18;
            if ((i17 & 57344) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            zChangedInstance = z10 | zChangedInstance18 | composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                mutableState2 = mutableState;
                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                    }
                };
                function8 = function7;
                viewModel = viewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                mutableState2 = mutableState;
                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$4$0(coroutineScope, context, focusManager, function7, viewModel, stateCollectAsState, mutableState2);
                    }
                };
                function8 = function7;
                viewModel = viewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            function9 = (Function0) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-725720060, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$5(i19, f3, stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(409527962, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$6(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646887382, "C:FormFieldDropDownView.kt#4no5a7");
            if (z8) {
                composerStartRestartGroup.startReplaceGroup(646856691);
                ComposerKt.sourceInformation(composerStartRestartGroup, "128@5262L240");
                UnderlineFormField(FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled(), FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly(), function9, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda, composerStartRestartGroup, 27648);
                composerStartRestartGroup.endReplaceGroup();
                i21 = i19;
                f4 = f3;
                z11 = true;
                i22 = 0;
                i20 = 54;
                composer2 = composerStartRestartGroup;
                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
            } else {
                composerStartRestartGroup.startReplaceGroup(647152338);
                ComposerKt.sourceInformation(composerStartRestartGroup, "150@6212L18,136@5532L713");
                String label16 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getLabel();
                boolean zIsEnabled16 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isEnabled();
                boolean zIsReadOnly16 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isReadOnly();
                boolean zIsFocused16 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).isFocused();
                boolean hasRequiredFieldError16 = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                validationError = FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = null;
                }
                if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                } else if (FormFieldDropDownView_yqfXm3s$lambda$0(stateCollectAsState).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                long j16 = secondaryText;
                i20 = 54;
                float f110 = f3;
                i21 = i19;
                z11 = true;
                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                f4 = f110;
                i22 = 0;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label16, null, null, zIsEnabled16, zIsReadOnly16, zIsFocused16, hasRequiredFieldError16, message, j16, 0L, color4, null, false, ComposableLambdaKt.rememberComposableLambda(-625696966, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$0(composableLambdaRememberComposableLambda2, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composableLambdaRememberComposableLambda, function9, composerStartRestartGroup, 0, ((i17 << 3) & 7168) | 14155776, 53303);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            }
            if (FormFieldDropDownView_yqfXm3s$lambda$2(mutableState2)) {
                composer2.startReplaceGroup(647902197);
                ComposerKt.sourceInformation(composer2, "155@6312L28,158@6404L110,164@6634L36,165@6686L519,157@6354L851");
                final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState16 = CCCModalSheetKt.rememberCCCModalSheetState(composer2, i22);
                ComposerKt.sourceInformationMarkerStart(composer2, -1918759467, str);
                zChangedInstance2 = composer2.changedInstance(viewModel);
                objRememberedValue3 = composer2.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$1$0(viewModel, mutableState2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                Function0 function116 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Shape rectangleShape16 = RectangleShapeKt.getRectangleShape();
                String strStringResource16 = StringResources_androidKt.stringResource(R.string.sheet_close, composer2, i22);
                function10 = function6;
                z12 = z9;
                Composer composer18 = composer2;
                CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function116, null, cCCModalSheetStateRememberCCCModalSheetState16, rectangleShape16, 0L, 0L, strStringResource16, null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(1255777081, z11, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2(cCCModalSheetStateRememberCCCModalSheetState16, function10, z12, viewModel, onItemSelected, stateCollectAsState, mutableState2, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, i20), composer18, 3072, 3072, 8114);
                composer2 = composer18;
                composer2.endReplaceGroup();
            } else {
                function10 = function6;
                z12 = z9;
                composer2.startReplaceGroup(648799771);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i15 = i21;
            function4 = function10;
            z6 = z12;
            modifier3 = modifier4;
            f2 = f4;
            color3 = color4;
            z5 = z8;
            function2 = function8;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function4 = function3;
            i15 = i;
            f2 = f;
            z5 = z3;
            modifier3 = modifier2;
            color3 = color2;
            function2 = function1;
            z6 = z2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$8(modifier3, dropDownFormFieldPropertyViewModel, color3, function4, function2, z5, z6, i15, f2, onItemSelected, i2, i3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean FormFieldDropDownView_yqfXm3s$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FormFieldDropDownView_yqfXm3s$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDropDownView_yqfXm3s$lambda$4$0(CoroutineScope coroutineScope, Context context, FocusManager focusManager, Function0 function0, DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, State state, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FormFieldDropDownViewKt$FormFieldDropDownView$action$1$1$1(context, focusManager, function0, dropDownFormFieldPropertyViewModel, state, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit FormFieldDropDownView_yqfXm3s$lambda$5(int i, float f, State state, Composer composer, int i2) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "C93@4130L38,92@4102L475:FormFieldDropDownView.kt#4no5a7");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-725720060, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView.<anonymous> (FormFieldDropDownView.kt:92)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(i, composer, 0);
            if (FormFieldDropDownView_yqfXm3s$lambda$0(state).isFocused()) {
                jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
            } else {
                jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getMidGrey(), (!FormFieldDropDownView_yqfXm3s$lambda$0(state).isEnabled() || FormFieldDropDownView_yqfXm3s$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
            }
            IconKt.m3744Iconww6aTOc(painterPainterResource, (String) null, RotateKt.rotate(SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(2.0f), 0.0f, 11, null), Dp.m9424constructorimpl(10.0f)), f), jM6586copywmQWz5c$default, composer, Painter.$stable | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FormFieldDropDownView_yqfXm3s$lambda$6(State state, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "C:FormFieldDropDownView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(409527962, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView.<anonymous> (FormFieldDropDownView.kt:107)");
            }
            if (FormFieldDropDownView_yqfXm3s$lambda$0(state).getSelectedItem() != null) {
                composer.startReplaceGroup(-1754512038);
                ComposerKt.sourceInformation(composer, "108@4687L142");
                PickerItem selectedItem = FormFieldDropDownView_yqfXm3s$lambda$0(state).getSelectedItem();
                Intrinsics.checkNotNull(selectedItem);
                TextKt.m4297TextNvy7gAk(selectedItem.getDisplay(), null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1754336237);
                ComposerKt.sourceInformation(composer, "114@4859L309");
                String placeholder = FormFieldDropDownView_yqfXm3s$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldDropDownView_yqfXm3s$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldDropDownView_yqfXm3s$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m4297TextNvy7gAk(placeholder, null, jM6586copywmQWz5c$default, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDropDownView_yqfXm3s$lambda$7$0(Function2 function2, Dp dp, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp)150@6214L14:FormFieldDropDownView.kt#4no5a7");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-625696966, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView.<anonymous>.<anonymous> (FormFieldDropDownView.kt:150)");
            }
            function2.invoke(composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDropDownView_yqfXm3s$lambda$7$1$0(DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, MutableState mutableState) {
        dropDownFormFieldPropertyViewModel.onFocusChanged(false);
        FormFieldDropDownView_yqfXm3s$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDropDownView_yqfXm3s$lambda$7$2(CCCModalSheetState cCCModalSheetState, Function3 function3, boolean z, final DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, final Function1 function1, State state, final MutableState mutableState, ColumnScope CCCModalSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCModalSheet, "$this$CCCModalSheet");
        ComposerKt.sourceInformation(composer, "C173@7032L159,166@6704L487:FormFieldDropDownView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1255777081, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownView.<anonymous>.<anonymous> (FormFieldDropDownView.kt:166)");
            }
            String label = FormFieldDropDownView_yqfXm3s$lambda$0(state).getLabel();
            if (label == null) {
                label = "";
            }
            String str = label;
            List items = FormFieldDropDownView_yqfXm3s$lambda$0(state).getItems();
            PickerItem selectedItem = FormFieldDropDownView_yqfXm3s$lambda$0(state).getSelectedItem();
            ComposerKt.sourceInformationMarkerStart(composer, -84024104, "CC(remember):FormFieldDropDownView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(dropDownFormFieldPropertyViewModel) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldDropDownViewKt.FormFieldDropDownView_yqfXm3s$lambda$7$2$0$0(dropDownFormFieldPropertyViewModel, function1, mutableState, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BottomSheetPickerKt.BottomSheetPickerView(cCCModalSheetState, str, items, function3, selectedItem, z, (Function1) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDropDownView_yqfXm3s$lambda$7$2$0$0(DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, Function1 function1, MutableState mutableState, PickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        dropDownFormFieldPropertyViewModel.onFocusChanged(false);
        FormFieldDropDownView_yqfXm3s$lambda$3(mutableState, false);
        function1.invoke(item);
        return Unit.INSTANCE;
    }

    private static final void UnderlineFormField(final boolean z, final boolean z2, final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Object obj;
        int i3;
        String str;
        Modifier.Companion companionM1486clickableO2vRcR0$default;
        Composer composerStartRestartGroup = composer.startRestartGroup(1465535087);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UnderlineFormField)N(isEnabled,isReadOnly,action,fieldContent,rightView)205@7906L259,191@7431L927:FormFieldDropDownView.kt#4no5a7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1465535087, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.UnderlineFormField (FormFieldDropDownView.kt:190)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (!z || z2) {
                obj = null;
                i3 = 1;
                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                composerStartRestartGroup.startReplaceGroup(1413782883);
                composerStartRestartGroup.endReplaceGroup();
                companionM1486clickableO2vRcR0$default = Modifier.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(1413530388);
                ComposerKt.sourceInformation(composerStartRestartGroup, "197@7643L39");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -370041706, "CC(remember):FormFieldDropDownView.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                str = "CC(remember):FormFieldDropDownView.kt#9igjgp";
                i3 = 1;
                obj = null;
                companionM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(companion, (MutableInteractionSource) objRememberedValue, RippleKt.m3987rippleH2RKhps$default(false, 0.0f, 0L, 7, null), false, null, null, function0, 28, null);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierThen = modifierFillMaxWidth$default.then(companionM1486clickableO2vRcR0$default);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -370033070, str);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FormFieldDropDownViewKt.UnderlineFormField$lambda$1$0((DrawScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(DrawModifierKt.drawBehind(modifierThen, (Function1) objRememberedValue2), 0.0f, Dp.m9424constructorimpl(10.0f), i3, obj);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1522997070, "C216@8278L54,217@8341L11:FormFieldDropDownView.kt#4no5a7");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 183153040, "C216@8316L14:FormFieldDropDownView.kt#4no5a7");
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 9) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            function3.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 12) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldDropDownViewKt.UnderlineFormField$lambda$3(z, z2, function0, function2, function3, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UnderlineFormField$lambda$1$0(DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        long dividerGrey = ColorKt.getDividerGrey();
        long jM6317constructorimpl = Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo7161getSizeNHjbRc() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawBehind.mo7161getSizeNHjbRc() >> 32));
        DrawScope.m7147drawLineNGM6Ib0$default(drawBehind, dividerGrey, jM6317constructorimpl, Offset.m6317constructorimpl((4294967295L & ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo7161getSizeNHjbRc() & 4294967295L))))) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), drawBehind.mo1631toPx0680j_4(Dp.m9424constructorimpl(1.0f)), 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    public static final void PreviewFormFieldDropDownView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1100342855);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewFormFieldDropDownView)249@9148L56,245@9040L164:FormFieldDropDownView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1100342855, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldDropDownView (FormFieldDropDownView.kt:223)");
            }
            List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"Option 1", "Option 2", "Option 3"});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (String str : listListOf) {
                arrayList.add(new PickerItem(str, str, str, Intrinsics.areEqual(str, "Option 1")));
            }
            final DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel = new DropDownFormFieldPropertyViewModel(new DropDownFieldProperty("01", "Select Option", new PickerItem("Option 1", "Option 1", "Option 1", true), (String) null, (List) arrayList, false, false, false, false, false, (FormFieldValidationError) null, 2024, (DefaultConstructorMarker) null), null, 2, null);
            SurfaceKt.m4154SurfaceT9BRK9s(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1271591390, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldDropDownViewKt.PreviewFormFieldDropDownView$lambda$1(dropDownFormFieldPropertyViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldDropDownViewKt.PreviewFormFieldDropDownView$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PreviewFormFieldDropDownView$lambda$1(DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C250@9196L2,250@9158L40:FormFieldDropDownView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1271591390, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldDropDownView.<anonymous> (FormFieldDropDownView.kt:250)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 2066355108, "CC(remember):FormFieldDropDownView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldDropDownViewKt.PreviewFormFieldDropDownView$lambda$1$0$0((PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m10733FormFieldDropDownViewyqfXm3s(null, dropDownFormFieldPropertyViewModel, null, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue, composer, 805306368, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormFieldDropDownView$lambda$1$0$0(PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DropDownFieldProperty<T> FormFieldDropDownView_yqfXm3s$lambda$0(State<DropDownFieldProperty<T>> state) {
        return (DropDownFieldProperty) state.getValue();
    }
}
