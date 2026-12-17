package sdk.pendo.io.b7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsOwner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import sdk.pendo.io.PrivacyAction;
import sdk.pendo.io.l7.g;
import sdk.pendo.io.l7.m;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.n7.h;
import sdk.pendo.io.n7.p;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;
import sdk.pendo.io.w7.i;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001:\u0004\u0005+4\"B\u0007¢\u0006\u0004\bG\u0010HJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002Jx\u0010\u0005\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002J2\u0010\u0005\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J.\u0010\u0005\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J.\u0010\u0005\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J \u0010\u0005\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J(\u0010\u0005\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0%H\u0002J \u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002J\u0018\u0010+\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0002J\u0018\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)H\u0002J\u0010\u0010+\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0005\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002JL\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/2\b\u00101\u001a\u0004\u0018\u00010\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0%2\u0006\u00102\u001a\u00020\u0019H\u0002J\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0010032\u0006\u0010,\u001a\u00020\u0010H\u0002J\u0010\u00104\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J?\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001e062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u00102\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0005\u00107J\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\b06H\u0000¢\u0006\u0004\b\u0005\u00108Jg\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u000e2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0010032\u0006\u0010(\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/2\b\u00101\u001a\u0004\u0018\u00010\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0%2\u0006\u00102\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u0005\u0010;R\u001b\u0010?\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b+\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010@R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010@R\u0016\u0010D\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010CR\u0016\u0010F\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010C¨\u0006I"}, d2 = {"Lsdk/pendo/io/b7/a;", "Lsdk/pendo/io/r7/a;", "Lsdk/pendo/io/b7/b;", "builder", "", "a", "Landroid/view/View;", "composeView", "Landroid/graphics/Rect;", "position", "Lsdk/pendo/io/b7/a$a;", "clipContext", "Lsdk/pendo/io/b7/a$c;", "ctx", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "Lsdk/pendo/io/PrivacyAction;", "resolvedAction", "", "isEditable", "isPassword", "isBlocked", "blockOriginatesHere", "", "blockDepth", "nodeZIndex", "hasClip", "insideDeclinedToggle", "Lsdk/pendo/io/n7/w;", "id", "Lsdk/pendo/io/n7/d;", "emittedNode", "d", "inheritedAction", "node", "", "result", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "b", "root", "Lsdk/pendo/io/l7/m;", "privacyFacade", "Ljava/lang/Class;", "hostClass", "rootInheritedAction", "baseZIndex", "", "c", "isPopup", "", "(Landroid/view/View;Lsdk/pendo/io/l7/m;IZLsdk/pendo/io/PrivacyAction;)Ljava/util/List;", "()Ljava/util/List;", "rootLayoutInfo", "semanticsMap", "(Landroidx/compose/ui/layout/LayoutInfo;Ljava/util/Map;Landroid/content/res/Resources;Lsdk/pendo/io/l7/m;Ljava/lang/Class;Lsdk/pendo/io/PrivacyAction;Ljava/util/List;I)V", "Lsdk/pendo/io/w7/i;", "Lkotlin/Lazy;", "()Lsdk/pendo/io/w7/i;", "composeUtilityHelper", "Ljava/util/List;", "builders", "blockedScreenBounds", "I", "hostScreenLeft", "e", "hostScreenTop", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a implements sdk.pendo.io.r7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy composeUtilityHelper = LazyKt.lazy(sdk.pendo.io.i3.b.a.a(), (Function0) new f(this, null, null));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<sdk.pendo.io.b7.b> builders = new ArrayList();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<Rect> blockedScreenBounds = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int hostScreenLeft;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int hostScreenTop;

    /* JADX INFO: renamed from: sdk.pendo.io.b7.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\n\u0010\u0017¨\u0006\u001b"}, d2 = {"Lsdk/pendo/io/b7/a$a;", "", "", "toString", "", "hashCode", "other", "", "equals", "Lsdk/pendo/io/n7/d;", "a", "Lsdk/pendo/io/n7/d;", "b", "()Lsdk/pendo/io/n7/d;", "container", "I", "c", "()I", "pageLeft", "d", "pageTop", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "clipHostRect", "<init>", "(Lsdk/pendo/io/n7/d;IILandroid/graphics/Rect;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class C0236a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final sdk.pendo.io.n7.d container;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int pageLeft;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int pageTop;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Rect clipHostRect;

        public C0236a(sdk.pendo.io.n7.d container, int i, int i2, Rect clipHostRect) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(clipHostRect, "clipHostRect");
            this.container = container;
            this.pageLeft = i;
            this.pageTop = i2;
            this.clipHostRect = clipHostRect;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Rect getClipHostRect() {
            return this.clipHostRect;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final sdk.pendo.io.n7.d getContainer() {
            return this.container;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getPageLeft() {
            return this.pageLeft;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getPageTop() {
            return this.pageTop;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C0236a)) {
                return false;
            }
            C0236a c0236a = (C0236a) other;
            return Intrinsics.areEqual(this.container, c0236a.container) && this.pageLeft == c0236a.pageLeft && this.pageTop == c0236a.pageTop && Intrinsics.areEqual(this.clipHostRect, c0236a.clipHostRect);
        }

        public int hashCode() {
            return (((((this.container.hashCode() * 31) + Integer.hashCode(this.pageLeft)) * 31) + Integer.hashCode(this.pageTop)) * 31) + this.clipHostRect.hashCode();
        }

        public String toString() {
            return "ClipContext(container=" + this.container + ", pageLeft=" + this.pageLeft + ", pageTop=" + this.pageTop + ", clipHostRect=" + this.clipHostRect + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\n\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lsdk/pendo/io/b7/a$b;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "a", "Lsdk/pendo/io/PrivacyAction;", "b", "", "c", "", "toString", "hashCode", "other", "", "equals", "Landroidx/compose/ui/semantics/SemanticsNode;", "getNode", "()Landroidx/compose/ui/semantics/SemanticsNode;", "node", "Lsdk/pendo/io/PrivacyAction;", "getInheritedAction", "()Lsdk/pendo/io/PrivacyAction;", "inheritedAction", "I", "getBlockDepth", "()I", "blockDepth", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;Lsdk/pendo/io/PrivacyAction;I)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SemanticsNode node;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final PrivacyAction inheritedAction;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int blockDepth;

        public b(SemanticsNode node, PrivacyAction privacyAction, int i) {
            Intrinsics.checkNotNullParameter(node, "node");
            this.node = node;
            this.inheritedAction = privacyAction;
            this.blockDepth = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SemanticsNode getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrivacyAction getInheritedAction() {
            return this.inheritedAction;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getBlockDepth() {
            return this.blockDepth;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.areEqual(this.node, bVar.node) && this.inheritedAction == bVar.inheritedAction && this.blockDepth == bVar.blockDepth;
        }

        public int hashCode() {
            int iHashCode = this.node.hashCode() * 31;
            PrivacyAction privacyAction = this.inheritedAction;
            return ((iHashCode + (privacyAction == null ? 0 : privacyAction.hashCode())) * 31) + Integer.hashCode(this.blockDepth);
        }

        public String toString() {
            return "SemanticFrame(node=" + this.node + ", inheritedAction=" + this.inheritedAction + ", blockDepth=" + this.blockDepth + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001BE\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0014\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001f\u0010 R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001b\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000b\u0010\u0017R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006!"}, d2 = {"Lsdk/pendo/io/b7/a$c;", "", "", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "a", "Ljava/util/Map;", "getSemanticsMap", "()Ljava/util/Map;", "semanticsMap", "Landroid/content/res/Resources;", "b", "Landroid/content/res/Resources;", "()Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/m;", "c", "Lsdk/pendo/io/l7/m;", "()Lsdk/pendo/io/l7/m;", "privacyFacade", "Ljava/lang/Class;", "d", "Ljava/lang/Class;", "()Ljava/lang/Class;", "hostClass", "", "Lsdk/pendo/io/n7/w;", "e", "Ljava/util/List;", "()Ljava/util/List;", "result", "<init>", "(Ljava/util/Map;Landroid/content/res/Resources;Lsdk/pendo/io/l7/m;Ljava/lang/Class;Ljava/util/List;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Map<Integer, SemanticsNode> semanticsMap;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Resources appResources;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final m privacyFacade;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Class<?> hostClass;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final List<w> result;

        public c(Map<Integer, SemanticsNode> semanticsMap, Resources appResources, m privacyFacade, Class<?> hostClass, List<w> result) {
            Intrinsics.checkNotNullParameter(semanticsMap, "semanticsMap");
            Intrinsics.checkNotNullParameter(appResources, "appResources");
            Intrinsics.checkNotNullParameter(privacyFacade, "privacyFacade");
            Intrinsics.checkNotNullParameter(hostClass, "hostClass");
            Intrinsics.checkNotNullParameter(result, "result");
            this.semanticsMap = semanticsMap;
            this.appResources = appResources;
            this.privacyFacade = privacyFacade;
            this.hostClass = hostClass;
            this.result = result;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Resources getAppResources() {
            return this.appResources;
        }

        public final Class<?> b() {
            return this.hostClass;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final m getPrivacyFacade() {
            return this.privacyFacade;
        }

        public final List<w> d() {
            return this.result;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\n\u0010\u0012R\u0017\u0010!\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006$"}, d2 = {"Lsdk/pendo/io/b7/a$d;", "", "", "toString", "", "hashCode", "other", "", "equals", "Landroidx/compose/ui/layout/LayoutInfo;", "a", "Landroidx/compose/ui/layout/LayoutInfo;", "f", "()Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "b", "I", "d", "()I", "inheritedExplicitZIndex", "Lsdk/pendo/io/b7/a$a;", "c", "Lsdk/pendo/io/b7/a$a;", "()Lsdk/pendo/io/b7/a$a;", "clipContext", "Lsdk/pendo/io/PrivacyAction;", "Lsdk/pendo/io/PrivacyAction;", "()Lsdk/pendo/io/PrivacyAction;", "inheritedAction", "e", "blockDepth", "Z", "()Z", "insideDeclinedToggle", "<init>", "(Landroidx/compose/ui/layout/LayoutInfo;ILsdk/pendo/io/b7/a$a;Lsdk/pendo/io/PrivacyAction;IZ)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final /* data */ class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final LayoutInfo layoutInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int inheritedExplicitZIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final C0236a clipContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final PrivacyAction inheritedAction;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final int blockDepth;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final boolean insideDeclinedToggle;

        public d(LayoutInfo layoutInfo, int i, C0236a c0236a, PrivacyAction privacyAction, int i2, boolean z) {
            Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
            this.layoutInfo = layoutInfo;
            this.inheritedExplicitZIndex = i;
            this.clipContext = c0236a;
            this.inheritedAction = privacyAction;
            this.blockDepth = i2;
            this.insideDeclinedToggle = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getBlockDepth() {
            return this.blockDepth;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final C0236a getClipContext() {
            return this.clipContext;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final PrivacyAction getInheritedAction() {
            return this.inheritedAction;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getInheritedExplicitZIndex() {
            return this.inheritedExplicitZIndex;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getInsideDeclinedToggle() {
            return this.insideDeclinedToggle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof d)) {
                return false;
            }
            d dVar = (d) other;
            return Intrinsics.areEqual(this.layoutInfo, dVar.layoutInfo) && this.inheritedExplicitZIndex == dVar.inheritedExplicitZIndex && Intrinsics.areEqual(this.clipContext, dVar.clipContext) && this.inheritedAction == dVar.inheritedAction && this.blockDepth == dVar.blockDepth && this.insideDeclinedToggle == dVar.insideDeclinedToggle;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final LayoutInfo getLayoutInfo() {
            return this.layoutInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            int iHashCode = ((this.layoutInfo.hashCode() * 31) + Integer.hashCode(this.inheritedExplicitZIndex)) * 31;
            C0236a c0236a = this.clipContext;
            int iHashCode2 = (iHashCode + (c0236a == null ? 0 : c0236a.hashCode())) * 31;
            PrivacyAction privacyAction = this.inheritedAction;
            int iHashCode3 = (((iHashCode2 + (privacyAction != null ? privacyAction.hashCode() : 0)) * 31) + Integer.hashCode(this.blockDepth)) * 31;
            boolean z = this.insideDeclinedToggle;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return iHashCode3 + r3;
        }

        public String toString() {
            return "TraversalFrame(layoutInfo=" + this.layoutInfo + ", inheritedExplicitZIndex=" + this.inheritedExplicitZIndex + ", clipContext=" + this.clipContext + ", inheritedAction=" + this.inheritedAction + ", blockDepth=" + this.blockDepth + ", insideDeclinedToggle=" + this.insideDeclinedToggle + ")";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutInfo;", "it", "a", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/layout/LayoutInfo;"}, k = 3, mv = {1, 9, 0})
    static final class e extends Lambda implements Function1<LayoutInfo, LayoutInfo> {
        public static final e a = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LayoutInfo invoke(LayoutInfo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getParentInfo();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function0<i> {
        final /* synthetic */ sdk.pendo.io.v2.a a;
        final /* synthetic */ sdk.pendo.io.d3.a b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(sdk.pendo.io.v2.a aVar, sdk.pendo.io.d3.a aVar2, Function0 function0) {
            super(0);
            this.a = aVar;
            this.b = aVar2;
            this.c = function0;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, sdk.pendo.io.w7.i] */
        @Override // kotlin.jvm.functions.Function0
        public final i invoke() {
            sdk.pendo.io.v2.a aVar = this.a;
            return (aVar instanceof sdk.pendo.io.v2.b ? ((sdk.pendo.io.v2.b) aVar).getScope() : aVar.getKoin().getScopeRegistry().getRootScope()).b(Reflection.getOrCreateKotlinClass(i.class), this.b, this.c);
        }
    }

    public a() {
        a(new sdk.pendo.io.c7.d());
        a(new sdk.pendo.io.c7.a());
        a(new sdk.pendo.io.c7.e());
        a(new sdk.pendo.io.c7.c());
        a(new sdk.pendo.io.c7.b());
    }

    private final void a(w node, C0236a clipContext, List<w> result) {
        if (clipContext == null) {
            result.add(node);
        } else {
            node.a(clipContext.getPageLeft(), clipContext.getPageTop());
            clipContext.getContainer().a(node);
        }
    }

    private final w b(LayoutInfo layoutInfo, s privacy) {
        sdk.pendo.io.l7.b bVarA;
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectA = dVar.a(layoutInfo);
        ContentScale contentScaleJ = dVar.j(layoutInfo);
        Alignment alignmentL = dVar.l(layoutInfo);
        int[] iArrO = dVar.o(layoutInfo);
        if (iArrO != null) {
            rectA = new Rect(rectA.left - iArrO[0], rectA.top - iArrO[1], rectA.right, rectA.bottom);
        }
        sdk.pendo.io.l7.b bVarG = dVar.g(layoutInfo);
        if (iArrO != null) {
            bVarA = dVar.a(layoutInfo, Size.m6385constructorimpl((((long) Float.floatToRawIntBits(RangesKt.coerceAtLeast((layoutInfo.getHeight() - iArrO[1]) - iArrO[3], 0))) & 4294967295L) | (((long) Float.floatToRawIntBits(RangesKt.coerceAtLeast((layoutInfo.getWidth() - iArrO[0]) - iArrO[2], 0))) << 32)));
        } else {
            bVarA = null;
        }
        sdk.pendo.io.l7.b bVarA2 = (bVarA == null && bVarG == null) ? sdk.pendo.io.f7.d.a(dVar, layoutInfo, 0, 2, null) : null;
        if (bVarG == null) {
            bVarG = bVarA2;
        }
        if (bVarA == null) {
            bVarA = bVarG;
        }
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(layoutInfo.getSemanticsId(), 0, "ComposeLayoutImage");
        dVar2.a(rectA);
        if (iArrO != null) {
            dVar2.b(iArrO[0], iArrO[1], iArrO[2], iArrO[3]);
        }
        dVar2.a(bVarG);
        sdk.pendo.io.l7.c cVarH = dVar.h(layoutInfo);
        dVar2.a(cVarH);
        dVar2.a(dVar.e(layoutInfo));
        if (cVarH != null) {
            dVar2.a(sdk.pendo.io.n7.c.SOLID.getCss());
        }
        dVar2.b(dVar.k(layoutInfo));
        Integer numC = dVar.c(layoutInfo);
        if (numC != null) {
            dVar2.a(Integer.valueOf(numC.intValue()));
        }
        if (alignmentL != null) {
            Pair<Integer, Integer> pairA = sdk.pendo.io.c7.a.INSTANCE.a(alignmentL);
            int iIntValue = pairA.component1().intValue();
            int iIntValue2 = pairA.component2().intValue();
            dVar2.b(iIntValue);
            dVar2.c(iIntValue2);
        }
        if (privacy.d()) {
            u.a(dVar2, 0);
            return dVar2;
        }
        Bitmap bitmapA = dVar.a(layoutInfo, dVar.n(layoutInfo), contentScaleJ);
        if (bitmapA == null) {
            dVar2.a((Integer) (-3355444));
            return dVar2;
        }
        p pVarA = sdk.pendo.io.c7.a.INSTANCE.a(contentScaleJ);
        sdk.pendo.io.n7.i iVar = new sdk.pendo.io.n7.i(layoutInfo.getSemanticsId() + 1, 0, bitmapA, "ComposeLayoutImage");
        iVar.a((v) null);
        iVar.a(new z(100, z.a.PERCENT));
        iVar.a(new h(100, h.a.PERCENT));
        iVar.a(pVarA);
        if (bVarA != null) {
            iVar.a(bVarA);
        }
        Float fM = dVar.m(layoutInfo);
        if (fM != null) {
            iVar.a(Float.valueOf(fM.floatValue()));
        }
        dVar2.a(iVar);
        return dVar2;
    }

    private final LayoutInfo c(LayoutInfo layoutInfo) {
        return (LayoutInfo) SequencesKt.last(SequencesKt.generateSequence(layoutInfo, e.a));
    }

    private final boolean d(LayoutInfo layoutInfo) {
        return layoutInfo.getWidth() > 0 && layoutInfo.getHeight() > 0;
    }

    @Override // sdk.pendo.io.v2.a
    public sdk.pendo.io.u2.a getKoin() {
        return sdk.pendo.io.r7.a.C0337a.a(this);
    }

    private final w b(LayoutInfo layoutInfo) {
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectB = dVar.b(layoutInfo);
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(layoutInfo.getSemanticsId(), 0, "ComposeContainerBg");
        dVar2.a(rectB);
        Integer numC = dVar.c(layoutInfo);
        if (numC != null) {
            dVar2.a(Integer.valueOf(numC.intValue()));
        }
        g gVarD = dVar.d(layoutInfo);
        if (gVarD != null) {
            dVar2.a(gVarD);
        }
        dVar2.a(dVar.g(layoutInfo));
        sdk.pendo.io.l7.c cVarH = dVar.h(layoutInfo);
        dVar2.a(cVarH);
        dVar2.a(dVar.e(layoutInfo));
        g gVarF = dVar.f(layoutInfo);
        if (gVarF != null) {
            dVar2.b(gVarF);
        }
        if (cVarH != null) {
            dVar2.a(sdk.pendo.io.n7.c.SOLID.getCss());
        }
        dVar2.b(dVar.k(layoutInfo));
        return dVar2;
    }

    public final List<w> a(View composeView, m privacyFacade, int baseZIndex, boolean isPopup, PrivacyAction inheritedAction) {
        View viewB;
        SemanticsOwner semanticsOwnerC;
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(privacyFacade, "privacyFacade");
        this.blockedScreenBounds.clear();
        a(composeView);
        if (sdk.pendo.io.k7.a.a.a() && (viewB = b(composeView)) != null && (semanticsOwnerC = b().c(viewB)) != null) {
            SemanticsNode unmergedRootSemanticsNode = semanticsOwnerC.getUnmergedRootSemanticsNode();
            Resources resources = composeView.getContext().getResources();
            sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
            if (isPopup) {
                viewB = composeView;
            }
            dVar.a(viewB);
            dVar.a();
            try {
                Map<Integer, SemanticsNode> mapA = a(unmergedRootSemanticsNode);
                LayoutInfo layoutInfoC = c(unmergedRootSemanticsNode.getLayoutInfo());
                ArrayList arrayList = new ArrayList();
                Intrinsics.checkNotNull(resources);
                a(layoutInfoC, mapA, resources, privacyFacade, composeView.getClass(), inheritedAction, arrayList, baseZIndex);
                if (arrayList.isEmpty()) {
                    PendoLogger.d("ComposeSRNodesBuilder", "Layout tree walk yielded no nodes — falling back to semantics tree");
                    a(unmergedRootSemanticsNode, resources, privacyFacade, composeView.getClass(), inheritedAction, arrayList, baseZIndex);
                }
                return arrayList;
            } finally {
                dVar = sdk.pendo.io.f7.d.a;
                dVar.a((View) null);
                dVar.a();
            }
        }
        return CollectionsKt.emptyList();
    }

    private final sdk.pendo.io.n7.d a(int id, Rect position, int blockDepth) {
        sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(id, 0, "ComposeBlocked");
        dVar.a(position);
        u.a(dVar, blockDepth);
        return dVar;
    }

    private final View b(View composeView) {
        ViewGroup viewGroup = composeView instanceof ViewGroup ? (ViewGroup) composeView : null;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            i iVarB = b();
            Intrinsics.checkNotNull(childAt);
            if (iVarB.d(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    private final w a(LayoutInfo layoutInfo, s privacy) {
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectA = dVar.a(layoutInfo);
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(layoutInfo.getSemanticsId(), 0, "ComposeToggleGlyph");
        dVar2.a(rectA);
        if (privacy.d()) {
            u.a(dVar2, 0);
            return dVar2;
        }
        Bitmap bitmapI = dVar.i(layoutInfo);
        if (bitmapI == null) {
            dVar2.a((Integer) (-3355444));
            return dVar2;
        }
        sdk.pendo.io.n7.i iVar = new sdk.pendo.io.n7.i(layoutInfo.getSemanticsId() + 1, 0, bitmapI, "ComposeToggleGlyph");
        iVar.a((v) null);
        iVar.a(new z(100, z.a.PERCENT));
        iVar.a(new h(100, h.a.PERCENT));
        dVar2.a(iVar);
        return dVar2;
    }

    private final i b() {
        return (i) this.composeUtilityHelper.getValue();
    }

    private final sdk.pendo.io.n7.d a(LayoutInfo layoutInfo) {
        Rect rectA = sdk.pendo.io.f7.d.a.a(layoutInfo);
        sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(layoutInfo.getSemanticsId(), 0, "ComposeClipBounds");
        dVar.a(rectA);
        return dVar;
    }

    private final w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        try {
            for (Object obj : this.builders) {
                if (((sdk.pendo.io.b7.b) obj).a(semanticsNode)) {
                    return ((sdk.pendo.io.b7.b) obj).a(semanticsNode, appResources, privacy);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Throwable th) {
            PendoLogger.d("ComposeSRNodesBuilder", "Failed to build SRNode for semantics id=" + semanticsNode.getId() + ": " + th.getMessage());
            return ((sdk.pendo.io.b7.b) CollectionsKt.last((List) this.builders)).a(semanticsNode, appResources, privacy);
        }
    }

    private final Map<Integer, SemanticsNode> a(SemanticsNode root) {
        HashMap map = new HashMap();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(root);
        while (!arrayDeque.isEmpty()) {
            SemanticsNode semanticsNode = (SemanticsNode) arrayDeque.removeLast();
            map.put(Integer.valueOf(semanticsNode.getLayoutInfo().getSemanticsId()), semanticsNode);
            List<SemanticsNode> children = semanticsNode.getChildren();
            for (int lastIndex = CollectionsKt.getLastIndex(children); -1 < lastIndex; lastIndex--) {
                arrayDeque.addLast(children.get(lastIndex));
            }
        }
        return map;
    }

    private final void a(View composeView) {
        int[] iArr = new int[2];
        try {
            composeView.getLocationOnScreen(iArr);
        } catch (Throwable th) {
            PendoLogger.v("ComposeSRNodesBuilder", "Failed to read Compose host location for blocked bounds: " + th.getMessage());
        }
        this.hostScreenLeft = iArr[0];
        this.hostScreenTop = iArr[1];
    }

    private final C0236a a(LayoutInfo layoutInfo, w emittedNode, boolean hasClip, C0236a clipContext) {
        if (!hasClip || !(emittedNode instanceof sdk.pendo.io.n7.d)) {
            return clipContext;
        }
        sdk.pendo.io.n7.d dVar = (sdk.pendo.io.n7.d) emittedNode;
        Rect pageBounds = dVar.getPageBounds();
        if (pageBounds == null) {
            pageBounds = sdk.pendo.io.f7.d.a.a(layoutInfo);
        }
        int i = pageBounds.left;
        int i2 = pageBounds.top;
        Rect rect = new Rect(i, i2, pageBounds.right + i, pageBounds.bottom + i2);
        if (clipContext != null && !rect.intersect(clipContext.getClipHostRect())) {
            rect.setEmpty();
        }
        return new C0236a(dVar, pageBounds.left, pageBounds.top, rect);
    }

    public final void a(LayoutInfo rootLayoutInfo, Map<Integer, SemanticsNode> semanticsMap, Resources appResources, m privacyFacade, Class<?> hostClass, PrivacyAction rootInheritedAction, List<w> result, int baseZIndex) {
        Intrinsics.checkNotNullParameter(rootLayoutInfo, "rootLayoutInfo");
        Intrinsics.checkNotNullParameter(semanticsMap, "semanticsMap");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacyFacade, "privacyFacade");
        Intrinsics.checkNotNullParameter(hostClass, "hostClass");
        Intrinsics.checkNotNullParameter(result, "result");
        c cVar = new c(semanticsMap, appResources, privacyFacade, hostClass, result);
        Map<Integer, SemanticsNode> map = semanticsMap;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(new d(rootLayoutInfo, baseZIndex, null, rootInheritedAction, 0, false));
        while (!arrayDeque.isEmpty()) {
            d dVar = (d) arrayDeque.removeLast();
            LayoutInfo layoutInfo = dVar.getLayoutInfo();
            sdk.pendo.io.f7.d dVar2 = sdk.pendo.io.f7.d.a;
            if (!dVar2.w(layoutInfo)) {
                int inheritedExplicitZIndex = dVar.getInheritedExplicitZIndex() + ((int) dVar2.p(layoutInfo));
                boolean zU = dVar2.u(layoutInfo);
                SemanticsNode semanticsNode = map.get(Integer.valueOf(layoutInfo.getSemanticsId()));
                boolean z = semanticsNode != null && dVar2.v(semanticsNode);
                boolean z2 = semanticsNode != null && dVar2.y(semanticsNode);
                PrivacyAction privacyActionA = a(cVar, semanticsNode, dVar.getInheritedAction(), z2);
                PrivacyAction privacyAction = PrivacyAction.BLOCK;
                boolean z3 = privacyActionA == privacyAction;
                boolean z4 = z3;
                w wVarA = a(cVar, layoutInfo, semanticsNode, privacyActionA, z, z2, z4, z3 && dVar.getInheritedAction() != privacyAction, dVar.getBlockDepth(), inheritedExplicitZIndex, zU, dVar.getClipContext(), dVar.getInsideDeclinedToggle());
                C0236a c0236aA = a(layoutInfo, wVarA, zU, dVar.getClipContext());
                int blockDepth = z4 ? Intrinsics.areEqual(wVarA != null ? wVarA.getElementName() : null, "ComposeBlocked") ? dVar.getBlockDepth() + 1 : dVar.getBlockDepth() : 0;
                boolean z5 = dVar.getInsideDeclinedToggle() || !(z4 || semanticsNode == 0 || !dVar2.w(semanticsNode));
                List<LayoutInfo> listQ = dVar2.q(layoutInfo);
                for (int lastIndex = CollectionsKt.getLastIndex(listQ); -1 < lastIndex; lastIndex--) {
                    int i = inheritedExplicitZIndex;
                    d dVar3 = new d(listQ.get(lastIndex), i, c0236aA, privacyActionA, blockDepth, z5);
                    inheritedExplicitZIndex = i;
                    arrayDeque.addLast(dVar3);
                }
            }
            map = semanticsMap;
        }
    }

    private final void a(SemanticsNode root, Resources appResources, m privacyFacade, Class<?> hostClass, PrivacyAction rootInheritedAction, List<w> result, int baseZIndex) {
        c cVar = new c(MapsKt.emptyMap(), appResources, privacyFacade, hostClass, result);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(new b(root, rootInheritedAction, 0));
        while (!arrayDeque.isEmpty()) {
            b bVar = (b) arrayDeque.removeLast();
            SemanticsNode node = bVar.getNode();
            PrivacyAction inheritedAction = bVar.getInheritedAction();
            int blockDepth = bVar.getBlockDepth();
            sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
            if (!dVar.x(node)) {
                boolean zV = dVar.v(node);
                boolean zY = dVar.y(node);
                PrivacyAction privacyActionA = a(cVar, node, inheritedAction, zY);
                PrivacyAction privacyAction = PrivacyAction.BLOCK;
                boolean z = privacyActionA == privacyAction;
                w wVarA = z ? a(node.getId(), dVar.a(node), blockDepth, inheritedAction != privacyAction, (C0236a) null) : a(node, appResources, new s(privacyActionA, privacyFacade.getBackendConfig(), false, zY, zV, 4, null));
                if (baseZIndex != 0) {
                    wVarA.m(baseZIndex);
                }
                result.add(wVarA);
                int i = z ? blockDepth + 1 : 0;
                List<SemanticsNode> children = node.getChildren();
                for (int lastIndex = CollectionsKt.getLastIndex(children); -1 < lastIndex; lastIndex--) {
                    arrayDeque.addLast(new b(children.get(lastIndex), privacyActionA, i));
                }
            }
        }
    }

    public final List<Rect> a() {
        if (this.blockedScreenBounds.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(this.blockedScreenBounds);
        this.blockedScreenBounds.clear();
        return arrayList;
    }

    private final sdk.pendo.io.n7.d a(int id, Rect position, int blockDepth, boolean blockOriginatesHere, C0236a clipContext) {
        if (blockOriginatesHere) {
            a(position, clipContext);
        }
        return a(id, position, blockDepth);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    private final w a(c ctx, LayoutInfo layoutInfo, SemanticsNode semanticsNode, PrivacyAction resolvedAction, boolean isEditable, boolean isPassword, boolean isBlocked, boolean blockOriginatesHere, int blockDepth, int nodeZIndex, boolean hasClip, C0236a clipContext, boolean insideDeclinedToggle) {
        C0236a c0236a;
        w wVarA;
        w wVarA2 = null;
        if (semanticsNode != null) {
            sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
            if (dVar.x(semanticsNode)) {
                return null;
            }
            if (isBlocked) {
                wVarA = a(semanticsNode.getId(), dVar.a(semanticsNode), blockDepth, blockOriginatesHere, clipContext);
                c0236a = clipContext;
            } else {
                c0236a = clipContext;
                wVarA = a(semanticsNode, ctx.getAppResources(), new s(resolvedAction, ctx.getPrivacyFacade().getBackendConfig(), false, isPassword, isEditable, 4, null));
            }
            if (nodeZIndex != 0) {
                wVarA.m(nodeZIndex);
            }
            a(wVarA, c0236a, ctx.d());
            return wVarA;
        }
        C0236a c0236a2 = clipContext;
        if (!d(layoutInfo)) {
            return null;
        }
        sdk.pendo.io.f7.d dVar2 = sdk.pendo.io.f7.d.a;
        boolean z = false;
        if (dVar2.v(layoutInfo)) {
            if (isBlocked) {
                wVarA2 = a(layoutInfo.getSemanticsId(), dVar2.a(layoutInfo), blockDepth, blockOriginatesHere, c0236a2);
                c0236a2 = clipContext;
            } else {
                wVarA2 = b(layoutInfo, new s(resolvedAction, ctx.getPrivacyFacade().getBackendConfig(), false, false, false, 28, null));
            }
        } else if (dVar2.r(layoutInfo) || dVar2.s(layoutInfo)) {
            if (!isBlocked) {
                wVarA2 = b(layoutInfo);
                z = true;
            } else if (blockOriginatesHere) {
                wVarA2 = a(layoutInfo.getSemanticsId(), dVar2.b(layoutInfo), blockDepth, blockOriginatesHere, clipContext);
                c0236a2 = clipContext;
            }
            c0236a2 = clipContext;
        } else if (!hasClip) {
            if (!insideDeclinedToggle || !dVar2.t(layoutInfo) || !dVar2.q(layoutInfo).isEmpty()) {
                if (blockOriginatesHere) {
                }
                c0236a2 = clipContext;
            } else if (!isBlocked) {
                wVarA2 = a(layoutInfo, new s(resolvedAction, ctx.getPrivacyFacade().getBackendConfig(), false, false, false, 28, null));
            }
            wVarA2 = a(layoutInfo.getSemanticsId(), dVar2.a(layoutInfo), blockDepth, blockOriginatesHere, c0236a2);
            c0236a2 = clipContext;
        } else if (blockOriginatesHere) {
            wVarA2 = a(layoutInfo.getSemanticsId(), dVar2.a(layoutInfo), blockDepth, blockOriginatesHere, c0236a2);
            c0236a2 = clipContext;
        } else {
            wVarA2 = a(layoutInfo);
        }
        if (wVarA2 != null) {
            if (z) {
                wVarA2.m(nodeZIndex - 1);
            } else if (nodeZIndex != 0) {
                wVarA2.m(nodeZIndex);
            }
            a(wVarA2, c0236a2, ctx.d());
        }
        return wVarA2;
    }

    private final void a(Rect position, C0236a clipContext) {
        int iMax = position.left;
        int iMax2 = position.top;
        int iMin = position.right + iMax;
        int iMin2 = position.bottom + iMax2;
        if (clipContext != null) {
            Rect clipHostRect = clipContext.getClipHostRect();
            iMax = Math.max(iMax, clipHostRect.left);
            iMax2 = Math.max(iMax2, clipHostRect.top);
            iMin = Math.min(iMin, clipHostRect.right);
            iMin2 = Math.min(iMin2, clipHostRect.bottom);
        }
        if (iMin <= iMax || iMin2 <= iMax2) {
            return;
        }
        List<Rect> list = this.blockedScreenBounds;
        int i = this.hostScreenLeft;
        int i2 = this.hostScreenTop;
        list.add(new Rect(iMax + i, iMax2 + i2, iMin + i, iMin2 + i2));
    }

    private final void a(sdk.pendo.io.b7.b builder) {
        this.builders.add(builder);
    }

    private final PrivacyAction a(c ctx, SemanticsNode semanticsNode, PrivacyAction inheritedAction, boolean isPassword) {
        return ctx.getPrivacyFacade().a(semanticsNode != null ? sdk.pendo.io.f7.d.a.A(semanticsNode) : null, ctx.b(), inheritedAction, isPassword);
    }
}
