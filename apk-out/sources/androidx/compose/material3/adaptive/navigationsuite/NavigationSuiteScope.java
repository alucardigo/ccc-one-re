package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u009a\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0002\u0010\u0014\u0082\u0001\u0001\u0015ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScope;", "", "item", "", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "label", "alwaysShowLabel", "badge", "colors", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScopeImpl;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NavigationSuiteScope {
    void item(boolean selected, Function0<Unit> onClick, Function2<? super Composer, ? super Integer, Unit> icon, Modifier modifier, boolean enabled, Function2<? super Composer, ? super Integer, Unit> label, boolean alwaysShowLabel, Function2<? super Composer, ? super Integer, Unit> badge, NavigationSuiteItemColors colors, MutableInteractionSource interactionSource);

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void item$default(NavigationSuiteScope navigationSuiteScope, boolean z, Function0 function0, Function2 function2, Modifier modifier, boolean z2, Function2 function3, boolean z3, Function2 function4, NavigationSuiteItemColors navigationSuiteItemColors, MutableInteractionSource mutableInteractionSource, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: item");
        }
        navigationSuiteScope.item(z, function0, function2, (i & 8) != 0 ? Modifier.INSTANCE : modifier, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : function3, (i & 64) != 0 ? true : z3, (i & 128) != 0 ? null : function4, (i & 256) != 0 ? null : navigationSuiteItemColors, (i & 512) != 0 ? null : mutableInteractionSource);
    }
}
