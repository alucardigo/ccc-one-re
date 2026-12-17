package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u008c\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\b\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0002\b\f2\u0006\u0010\u0011\u001a\u00020\b2\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\n¢\u0006\u0002\b\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScopeImpl;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScope;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemProvider;", "<init>", "()V", "item", "", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "label", "alwaysShowLabel", "badge", "colors", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "itemList", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItem;", "getItemList", "()Landroidx/compose/runtime/collection/MutableVector;", "itemsCount", "", "getItemsCount", "()I", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class NavigationSuiteScopeImpl implements NavigationSuiteScope, NavigationSuiteItemProvider {
    private final MutableVector<NavigationSuiteItem> itemList = new MutableVector<>(new NavigationSuiteItem[16], 0);

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
    public void item(boolean selected, Function0<Unit> onClick, Function2<? super Composer, ? super Integer, Unit> icon, Modifier modifier, boolean enabled, Function2<? super Composer, ? super Integer, Unit> label, boolean alwaysShowLabel, Function2<? super Composer, ? super Integer, Unit> badge, NavigationSuiteItemColors colors, MutableInteractionSource interactionSource) {
        getItemList().add(new NavigationSuiteItem(selected, onClick, icon, modifier, enabled, label, alwaysShowLabel, badge, colors, interactionSource));
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemProvider
    public MutableVector<NavigationSuiteItem> getItemList() {
        return this.itemList;
    }

    @Override // androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteItemProvider
    public int getItemsCount() {
        return getItemList().getSize();
    }
}
