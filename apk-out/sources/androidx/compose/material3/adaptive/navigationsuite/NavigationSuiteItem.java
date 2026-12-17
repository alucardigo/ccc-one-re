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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B\u0086\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\b\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R \u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R \u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b!\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItem;", "", "selected", "", "onClick", "Lkotlin/Function0;", "", "icon", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "label", "alwaysShowLabel", "badge", "colors", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "<init>", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "getSelected", "()Z", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "getIcon", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getModifier", "()Landroidx/compose/ui/Modifier;", "getEnabled", "getLabel", "getAlwaysShowLabel", "getBadge", "getColors", "()Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NavigationSuiteItem {
    private final boolean alwaysShowLabel;
    private final Function2<Composer, Integer, Unit> badge;
    private final NavigationSuiteItemColors colors;
    private final boolean enabled;
    private final Function2<Composer, Integer, Unit> icon;
    private final MutableInteractionSource interactionSource;
    private final Function2<Composer, Integer, Unit> label;
    private final Modifier modifier;
    private final Function0<Unit> onClick;
    private final boolean selected;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationSuiteItem(boolean z, Function0<Unit> function0, Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, boolean z2, Function2<? super Composer, ? super Integer, Unit> function3, boolean z3, Function2<? super Composer, ? super Integer, Unit> function4, NavigationSuiteItemColors navigationSuiteItemColors, MutableInteractionSource mutableInteractionSource) {
        this.selected = z;
        this.onClick = function0;
        this.icon = function2;
        this.modifier = modifier;
        this.enabled = z2;
        this.label = function3;
        this.alwaysShowLabel = z3;
        this.badge = function4;
        this.colors = navigationSuiteItemColors;
        this.interactionSource = mutableInteractionSource;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final Function2<Composer, Integer, Unit> getIcon() {
        return this.icon;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Function2<Composer, Integer, Unit> getLabel() {
        return this.label;
    }

    public final boolean getAlwaysShowLabel() {
        return this.alwaysShowLabel;
    }

    public final Function2<Composer, Integer, Unit> getBadge() {
        return this.badge;
    }

    public final NavigationSuiteItemColors getColors() {
        return this.colors;
    }

    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }
}
