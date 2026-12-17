package com.cccis.cccone.views.repairMethods;

import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u00060\fj\u0002`\r\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"RepairMethodsWebView", "", ImagesContract.URL, "", "onLoadScript", "viewModel", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;", "isMainView", "", "onUrlChanged", "Lkotlin/Function1;", "onError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsWebViewKt {
    static final Unit RepairMethodsWebView$lambda$2(String str, String str2, RepairMethodsViewModel repairMethodsViewModel, boolean z, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        RepairMethodsWebView(str, str2, repairMethodsViewModel, z, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:103:0x015d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0165  */
    /* JADX WARN: Code duplicated, block: B:108:0x0180  */
    /* JADX WARN: Code duplicated, block: B:110:0x0186  */
    /* JADX WARN: Code duplicated, block: B:113:0x0193  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0061  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:84:0x010f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x011b  */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0127  */
    /* JADX WARN: Code duplicated, block: B:96:0x0134  */
    public static final void RepairMethodsWebView(final String url, String str, final RepairMethodsViewModel viewModel, boolean z, Function1<? super String, Unit> function1, final Function1<? super Exception, Unit> onError, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        Function1<? super String, Unit> function2;
        int i7;
        boolean z3;
        Composer composer2;
        final Function1<? super String, Unit> function3;
        final String str3;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function1<? super String, Unit> function4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objRememberedValue;
        String str4;
        boolean z10;
        Object objRememberedValue2;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(-895851973);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RepairMethodsWebView)N(url,onLoadScript,viewModel,isMainView,onUrlChanged,onError)40@1555L1420,82@2986L115,40@1533L1569:RepairMethodsWebView.kt#bj9xpk");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(viewModel)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function2 = function1;
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(onError)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 74899) != 74898) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                        if (i10 != 0) {
                            str2 = null;
                        }
                        if (i4 != 0) {
                            z2 = false;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
                        if ((i3 & 112) == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z11 = zChangedInstance | z5;
                        if ((57344 & i3) == 16384) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean z12 = z11 | z6;
                        if ((458752 & i3) == 131072) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z13 = z12 | z7;
                        if ((i3 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z13 | z8;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z9 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            final String str5 = str2;
                            final boolean z14 = z2;
                            Function1 function5 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str5, function4, onError, z14, (Context) obj);
                                }
                            };
                            str4 = str5;
                            composerStartRestartGroup.updateRememberedValue(function5);
                            objRememberedValue = function5;
                        } else {
                            str4 = str2;
                        }
                        Function1 function6 = (Function1) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                        z10 = (i3 & 14) == 4;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (z10 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        AndroidView_androidKt.AndroidView(function6, null, (Function1) objRememberedValue2, composer2, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function3 = function4;
                        str3 = str4;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function3 = function2;
                        str3 = str2;
                    }
                    z4 = z2;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function2 = function1;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onError)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    if (i10 != 0) {
                        str2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                    if ((i3 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z15 = zChangedInstance2 | z5;
                    if ((57344 & i3) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z16 = z15 | z6;
                    if ((458752 & i3) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z17 = z16 | z7;
                    if ((i3 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z17 | z8;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        final String str6 = str2;
                        final boolean z18 = z2;
                        Function1 function7 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str6, function4, onError, z18, (Context) obj);
                            }
                        };
                        str4 = str6;
                        composerStartRestartGroup.updateRememberedValue(function7);
                        objRememberedValue = function7;
                    } else {
                        final String str7 = str2;
                        final boolean z19 = z2;
                        Function1 function8 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str7, function4, onError, z19, (Context) obj);
                            }
                        };
                        str4 = str7;
                        composerStartRestartGroup.updateRememberedValue(function8);
                        objRememberedValue = function8;
                    }
                    Function1 function9 = (Function1) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    if ((i3 & 14) == 4) {
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    AndroidView_androidKt.AndroidView(function9, null, (Function1) objRememberedValue2, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function4;
                    str3 = str4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    str3 = str2;
                }
                z4 = z2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onError)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    if (i10 != 0) {
                        str2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel);
                    if ((i3 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z110 = zChangedInstance3 | z5;
                    if ((57344 & i3) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z111 = z110 | z6;
                    if ((458752 & i3) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z112 = z111 | z7;
                    if ((i3 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z112 | z8;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        final String str8 = str2;
                        final boolean z113 = z2;
                        Function1 function10 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str8, function4, onError, z113, (Context) obj);
                            }
                        };
                        str4 = str8;
                        composerStartRestartGroup.updateRememberedValue(function10);
                        objRememberedValue = function10;
                    } else {
                        final String str9 = str2;
                        final boolean z114 = z2;
                        Function1 function11 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str9, function4, onError, z114, (Context) obj);
                            }
                        };
                        str4 = str9;
                        composerStartRestartGroup.updateRememberedValue(function11);
                        objRememberedValue = function11;
                    }
                    Function1 function12 = (Function1) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    if ((i3 & 14) == 4) {
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    AndroidView_androidKt.AndroidView(function12, null, (Function1) objRememberedValue2, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function4;
                    str3 = str4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    str3 = str2;
                }
                z4 = z2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i10 != 0) {
                    str2 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel);
                if ((i3 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z115 = zChangedInstance4 | z5;
                if ((57344 & i3) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z116 = z115 | z6;
                if ((458752 & i3) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z117 = z116 | z7;
                if ((i3 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z117 | z8;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    final String str10 = str2;
                    final boolean z118 = z2;
                    Function1 function13 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str10, function4, onError, z118, (Context) obj);
                        }
                    };
                    str4 = str10;
                    composerStartRestartGroup.updateRememberedValue(function13);
                    objRememberedValue = function13;
                } else {
                    final String str11 = str2;
                    final boolean z119 = z2;
                    Function1 function14 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str11, function4, onError, z119, (Context) obj);
                        }
                    };
                    str4 = str11;
                    composerStartRestartGroup.updateRememberedValue(function14);
                    objRememberedValue = function14;
                }
                Function1 function15 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                if ((i3 & 14) == 4) {
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                AndroidView_androidKt.AndroidView(function15, null, (Function1) objRememberedValue2, composer2, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function4;
                str3 = str4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                str3 = str2;
            }
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(viewModel)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(onError)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    if (i10 != 0) {
                        str2 = null;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(viewModel);
                    if ((i3 & 112) == 32) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean z1110 = zChangedInstance5 | z5;
                    if ((57344 & i3) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean z1111 = z1110 | z6;
                    if ((458752 & i3) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1112 = z1111 | z7;
                    if ((i3 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z1112 | z8;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        final String str12 = str2;
                        final boolean z1113 = z2;
                        Function1 function16 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str12, function4, onError, z1113, (Context) obj);
                            }
                        };
                        str4 = str12;
                        composerStartRestartGroup.updateRememberedValue(function16);
                        objRememberedValue = function16;
                    } else {
                        final String str13 = str2;
                        final boolean z1114 = z2;
                        Function1 function17 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str13, function4, onError, z1114, (Context) obj);
                            }
                        };
                        str4 = str13;
                        composerStartRestartGroup.updateRememberedValue(function17);
                        objRememberedValue = function17;
                    }
                    Function1 function18 = (Function1) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                    if ((i3 & 14) == 4) {
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (z10) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    AndroidView_androidKt.AndroidView(function18, null, (Function1) objRememberedValue2, composer2, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function4;
                    str3 = str4;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    str3 = str2;
                }
                z4 = z2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function2 = function1;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i10 != 0) {
                    str2 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(viewModel);
                if ((i3 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z1115 = zChangedInstance6 | z5;
                if ((57344 & i3) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z1116 = z1115 | z6;
                if ((458752 & i3) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z1117 = z1116 | z7;
                if ((i3 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z1117 | z8;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    final String str14 = str2;
                    final boolean z1118 = z2;
                    Function1 function19 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str14, function4, onError, z1118, (Context) obj);
                        }
                    };
                    str4 = str14;
                    composerStartRestartGroup.updateRememberedValue(function19);
                    objRememberedValue = function19;
                } else {
                    final String str15 = str2;
                    final boolean z1119 = z2;
                    Function1 function110 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str15, function4, onError, z1119, (Context) obj);
                        }
                    };
                    str4 = str15;
                    composerStartRestartGroup.updateRememberedValue(function110);
                    objRememberedValue = function110;
                }
                Function1 function111 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                if ((i3 & 14) == 4) {
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                AndroidView_androidKt.AndroidView(function111, null, (Function1) objRememberedValue2, composer2, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function4;
                str3 = str4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                str3 = str2;
            }
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                if (i10 != 0) {
                    str2 = null;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(viewModel);
                if ((i3 & 112) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z11110 = zChangedInstance7 | z5;
                if ((57344 & i3) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11111 = z11110 | z6;
                if ((458752 & i3) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11112 = z11111 | z7;
                if ((i3 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z11112 | z8;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    final String str16 = str2;
                    final boolean z11113 = z2;
                    Function1 function112 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str16, function4, onError, z11113, (Context) obj);
                        }
                    };
                    str4 = str16;
                    composerStartRestartGroup.updateRememberedValue(function112);
                    objRememberedValue = function112;
                } else {
                    final String str17 = str2;
                    final boolean z11114 = z2;
                    Function1 function113 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str17, function4, onError, z11114, (Context) obj);
                        }
                    };
                    str4 = str17;
                    composerStartRestartGroup.updateRememberedValue(function113);
                    objRememberedValue = function113;
                }
                Function1 function114 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
                if ((i3 & 14) == 4) {
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z10) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                AndroidView_androidKt.AndroidView(function114, null, (Function1) objRememberedValue2, composer2, 0, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function3 = function4;
                str3 = str4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                str3 = str2;
            }
            z4 = z2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function2 = function1;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(onError)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i3 |= i8;
        }
        if ((i3 & 74899) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            if (i10 != 0) {
                str2 = null;
            }
            if (i4 != 0) {
                z2 = false;
            }
            if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-895851973, i3, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsWebView (RepairMethodsWebView.kt:38)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920274009, "CC(remember):RepairMethodsWebView.kt#9igjgp");
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(viewModel);
            if ((i3 & 112) == 32) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z11115 = zChangedInstance8 | z5;
            if ((57344 & i3) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z11116 = z11115 | z6;
            if ((458752 & i3) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z11117 = z11116 | z7;
            if ((i3 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z11117 | z8;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z9) {
                final String str18 = str2;
                final boolean z11118 = z2;
                Function1 function115 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str18, function4, onError, z11118, (Context) obj);
                    }
                };
                str4 = str18;
                composerStartRestartGroup.updateRememberedValue(function115);
                objRememberedValue = function115;
            } else {
                final String str19 = str2;
                final boolean z11119 = z2;
                Function1 function116 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0(viewModel, str19, function4, onError, z11119, (Context) obj);
                    }
                };
                str4 = str19;
                composerStartRestartGroup.updateRememberedValue(function116);
                objRememberedValue = function116;
            }
            Function1 function117 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1920229522, "CC(remember):RepairMethodsWebView.kt#9igjgp");
            if ((i3 & 14) == 4) {
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z10) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$1$0(url, (CustomWebView) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            AndroidView_androidKt.AndroidView(function117, null, (Function1) objRememberedValue2, composer2, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function4;
            str3 = str4;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function3 = function2;
            str3 = str2;
        }
        z4 = z2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$2(url, str3, viewModel, z4, function3, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomWebView RepairMethodsWebView$lambda$0$0(RepairMethodsViewModel repairMethodsViewModel, String str, Function1 function1, Function1 function2, boolean z, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final CustomWebView customWebView = new CustomWebView(it);
        customWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        String scriptContents = repairMethodsViewModel.getScriptContents();
        customWebView.getSettings().setJavaScriptEnabled(true);
        customWebView.getSettings().setDomStorageEnabled(true);
        customWebView.getSettings().setUseWideViewPort(true);
        customWebView.getSettings().setLoadWithOverviewMode(true);
        customWebView.setWebChromeClient(new WebChromeClient());
        customWebView.setWebViewClient(new CustomWebViewClient(repairMethodsViewModel, scriptContents, str, function1, function2));
        customWebView.addJavascriptInterface(repairMethodsViewModel, "Android");
        repairMethodsViewModel.setOnPrintHtml(new Function0() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0$0$0(customWebView);
            }
        });
        if (z) {
            repairMethodsViewModel.setOnRunScript(new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0$0$1(customWebView, (String) obj);
                }
            });
        } else {
            repairMethodsViewModel.setOnRunDetailScript(new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0$0$2(customWebView, (String) obj);
                }
            });
        }
        repairMethodsViewModel.setOnReloadPage(new Function1() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0$0$3(customWebView, (String) obj);
            }
        });
        return customWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsWebView$lambda$0$0$0$0(final CustomWebView customWebView) {
        customWebView.post(new Runnable() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                RepairMethodsWebViewKt.RepairMethodsWebView$lambda$0$0$0$0$0(customWebView);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RepairMethodsWebView$lambda$0$0$0$0$0(CustomWebView customWebView) {
        new WebViewPrintManager(customWebView).createWebPrintJob();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsWebView$lambda$0$0$0$1(final CustomWebView customWebView, final String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        customWebView.post(new Runnable() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                customWebView.evaluateJavascript(script, null);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsWebView$lambda$0$0$0$2(final CustomWebView customWebView, final String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        customWebView.post(new Runnable() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsWebViewKt$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                customWebView.evaluateJavascript(script, null);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsWebView$lambda$0$0$0$3(CustomWebView customWebView, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        customWebView.loadUrl(url);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RepairMethodsWebView$lambda$1$0(String str, CustomWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!Intrinsics.areEqual(webView.getUrl(), str) && str.length() > 0) {
            webView.loadUrl(str);
        }
        return Unit.INSTANCE;
    }
}
