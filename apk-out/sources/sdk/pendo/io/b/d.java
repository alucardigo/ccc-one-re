package sdk.pendo.io.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.cccis.cccone.R;
import external.sdk.pendo.io.gson.Gson;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import sdk.pendo.io.a0.i;
import sdk.pendo.io.a0.l;
import sdk.pendo.io.a0.m;
import sdk.pendo.io.actions.GuideActionConfiguration;
import sdk.pendo.io.actions.PendoCommand;
import sdk.pendo.io.actions.PendoCommandAction;
import sdk.pendo.io.actions.PendoCommandDispatcher;
import sdk.pendo.io.actions.PendoCommandEventType;
import sdk.pendo.io.actions.StepSeenManager;
import sdk.pendo.io.actions.VisualGuideBase;
import sdk.pendo.io.actions.handlers.PendoCommandViewHandlerUtility;
import sdk.pendo.io.k3.o;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.PersonalizationDefVal;
import sdk.pendo.io.utilities.script.JavascriptRunner;
import sdk.pendo.io.views.custom.ActionableBlock;
import sdk.pendo.io.views.custom.IBackgroundRenderView;
import sdk.pendo.io.views.custom.PendoForm;
import sdk.pendo.io.views.custom.PendoRegularRadioButton;
import sdk.pendo.io.views.custom.PendoScrollView;
import sdk.pendo.io.views.custom.VisualActionImage;
import sdk.pendo.io.w7.m0;
import sdk.pendo.io.w7.y;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    private static HashMap<String, Integer> a = new HashMap<>();
    private static Type b = new a().b();
    private static Lazy<m0> c = sdk.pendo.io.w5.b.a(m0.class);

    class a extends sdk.pendo.io.g0.a<HashMap<String, PersonalizationDefVal>> {
        a() {
        }
    }

    class b implements sdk.pendo.io.q3.e<Boolean> {
        final /* synthetic */ List a;

        b(List list) {
            this.a = list;
        }

        @Override // sdk.pendo.io.q3.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) {
            PendoCommandDispatcher.getInstance().dispatchCommands(this.a, PendoCommandEventType.UserEventType.TAP_ON, true);
        }
    }

    class c implements sdk.pendo.io.q3.e<Integer> {
        final /* synthetic */ List a;

        c(List list) {
            this.a = list;
        }

        @Override // sdk.pendo.io.q3.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) {
            PendoCommandDispatcher pendoCommandDispatcher;
            List<PendoCommand> list;
            PendoCommandEventType.FormEventType formEventType;
            if (num.intValue() != -1) {
                PendoCommandDispatcher.getInstance().dispatchCommands(this.a, PendoCommandEventType.FormEventType.ON_SELECTION_CHANGED, true);
                pendoCommandDispatcher = PendoCommandDispatcher.getInstance();
                list = this.a;
                formEventType = PendoCommandEventType.FormEventType.ON_VALID;
            } else {
                pendoCommandDispatcher = PendoCommandDispatcher.getInstance();
                list = this.a;
                formEventType = PendoCommandEventType.FormEventType.ON_INVALID;
            }
            pendoCommandDispatcher.dispatchCommands(list, formEventType, true);
        }
    }

    public static void a(View view, Map<String, sdk.pendo.io.b.c> map) {
        if (view instanceof TextView) {
            a(map, sdk.pendo.io.b.c.b.BACKGROUND.name(), new sdk.pendo.io.b.c((l) new Gson().a("{\"name\": \"background\",\"type\": \"color\",\"value\": \"#FFFFFF00\"}", l.class)));
            a(map, sdk.pendo.io.b.c.b.INCLUDE_FONT_PADDING.name(), new sdk.pendo.io.b.c((l) new Gson().a("{\"name\": \"include_font_padding\",\"type\": \"boolean\",\"value\": \"false\"}", l.class)));
        }
    }

    public static Map<String, PersonalizationDefVal> b(l lVar) {
        i iVarA;
        if (lVar != null && (iVarA = lVar.a(GuideActionConfiguration.GUIDE_SCREEN_PERSONALIZATION)) != null) {
            try {
                return (Map) c.getValue().a().a(iVarA, b);
            } catch (m unused) {
                PendoLogger.d("initDefaultValuesForView - fromJson failed: " + iVarA, new Object[0]);
            }
        }
        return null;
    }

    public static Map<String, sdk.pendo.io.b.c> c(l lVar) {
        HashMap map = new HashMap();
        sdk.pendo.io.a0.f fVarB = lVar.b("properties");
        if (fVarB != null) {
            for (int i = 0; i < fVarB.size(); i++) {
                sdk.pendo.io.b.c cVar = new sdk.pendo.io.b.c(fVarB.a(i).e());
                if (cVar.j()) {
                    map.put(cVar.a.name(), cVar);
                }
            }
        }
        return map;
    }

    private static void a(View view) {
        if (view instanceof PendoScrollView) {
            ((PendoScrollView) view).appliesWindowInsetPadding = false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                a(viewGroup.getChildAt(i));
            }
        }
    }

    private static int a(l lVar, int i) {
        sdk.pendo.io.a0.f fVarB = lVar.b(GuideActionConfiguration.GUIDE_BUILDING_BLOCK_VIEWS);
        if (fVarB != null && fVarB.size() == i) {
            for (int i2 = 0; i2 < fVarB.size(); i2++) {
                if (a(fVarB.a(i2).e())) {
                    return i2;
                }
            }
        }
        return -1;
    }

    private static boolean a(l lVar) {
        if (f.a(y.a(lVar, "widget", (String) null))) {
            return true;
        }
        sdk.pendo.io.a0.f fVarB = lVar.b(GuideActionConfiguration.GUIDE_BUILDING_BLOCK_VIEWS);
        if (fVarB != null) {
            for (int i = 0; i < fVarB.size(); i++) {
                if (a(fVarB.a(i).e())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static View a(Context context, l lVar, ViewGroup viewGroup, Class cls, String str, String str2) {
        HashMap map;
        View viewA;
        if (lVar == null || (viewA = a(context, lVar, viewGroup, (HashMap<String, Integer>) (map = new HashMap()), str, str2, (HashMap<String, WeakReference<View>>) new HashMap())) == null) {
            return null;
        }
        if (viewA.getTag(R.animator.design_appbar_state_list_animator) != null) {
            sdk.pendo.io.b.a.a(viewA, (Map) viewA.getTag(R.animator.design_appbar_state_list_animator), viewGroup, map, str, str2);
        }
        viewA.setTag(null);
        if (cls != null) {
            try {
                Object objNewInstance = cls.getConstructor(null).newInstance(null);
                sdk.pendo.io.b.a.a(objNewInstance, viewA, (HashMap<String, Integer>) map);
                viewA.setTag(objNewInstance);
                return viewA;
            } catch (Exception e) {
                PendoLogger.e(e, e.getMessage(), "holder class:" + cls.getCanonicalName() + "guideId: " + str + " stepId: " + str2);
            }
        }
        return viewA;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dc A[Catch: Exception -> 0x0118, TryCatch #4 {Exception -> 0x0118, blocks: (B:34:0x00b5, B:36:0x00dc, B:37:0x00f6, B:39:0x00fa), top: B:61:0x00b5 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00a1, please report this as an issue */
    private static View a(Context context, l lVar, ViewGroup viewGroup, HashMap<String, Integer> map, String str, String str2, HashMap<String, WeakReference<View>> map2) {
        HashMap<String, WeakReference<View>> map3;
        Map<String, PersonalizationDefVal> mapB;
        String strA;
        View viewA;
        String str3;
        String str4;
        sdk.pendo.io.b.c cVar;
        View view;
        String strA2;
        int iGenerateViewId;
        Map<String, sdk.pendo.io.b.c> map4 = new HashMap<>();
        try {
            String strA3 = y.a(lVar, "widget");
            try {
                if (strA3.equals("Swiper")) {
                    return a(context, lVar.b(GuideActionConfiguration.GUIDE_BUILDING_BLOCK_VIEWS).a(0).e(), viewGroup, map, str, str2, map2);
                }
                map3 = map2;
                map4 = c(lVar);
                a(map4, strA3);
                strA = f.a(map4, strA3);
                try {
                    viewA = a(context, strA, lVar, viewGroup, str, str2);
                    try {
                        mapB = viewA instanceof TextView ? b(lVar) : null;
                        try {
                            cVar = map4.get(sdk.pendo.io.b.c.b.POLLTITLEID.name());
                            str3 = str;
                            str4 = str2;
                        } catch (Exception e) {
                            e = e;
                            String message = e.getMessage();
                            StringBuilder sb = new StringBuilder("createViewInternal guideId: ");
                            str3 = str;
                            sb.append(str3);
                            sb.append(" stepId: ");
                            str4 = str2;
                            sb.append(str4);
                            PendoLogger.e(e, message, sb.toString());
                            cVar = null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        mapB = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    mapB = null;
                    viewA = null;
                }
                if (viewA == null) {
                    PendoLogger.w("View couldn't be created: " + strA, new Object[0]);
                    return null;
                }
                try {
                    a(viewA, map4);
                    viewA.setTag(R.animator.design_appbar_state_list_animator, map4);
                    strA2 = sdk.pendo.io.b.a.a(viewA, map4, mapB);
                    String strC = y.c(lVar, "layoutId");
                    String strC2 = y.c(lVar, "id");
                    iGenerateViewId = View.generateViewId();
                    a(map, strA2, strC, strC2, iGenerateViewId);
                    if (!TextUtils.isEmpty(strA2)) {
                        a.put(strA2, Integer.valueOf(iGenerateViewId));
                        map3.put(strA2, new WeakReference<>(viewA));
                        viewA.setId(iGenerateViewId);
                        PendoCommandViewHandlerUtility.handlePendoCommandsForView(viewA, strA2);
                        a(iGenerateViewId, cVar, map3);
                    }
                    if ((viewA instanceof ViewGroup) || !lVar.d(GuideActionConfiguration.GUIDE_BUILDING_BLOCK_VIEWS)) {
                        view = viewA;
                    } else {
                        view = viewA;
                        try {
                            a(context, view, lVar, map, str3, str4, map3);
                        } catch (Exception e4) {
                            e = e4;
                            PendoLogger.e(e, e.getMessage(), new Object[0]);
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    view = viewA;
                }
                return a(context, view, viewGroup, lVar, map, str, str2);
            } catch (Exception e6) {
                e = e6;
                mapB = null;
                strA = null;
                viewA = null;
            }
        } catch (Exception e7) {
            e = e7;
            map3 = map2;
        }
        mapB = null;
        strA = null;
        viewA = null;
        String message2 = e.getMessage();
        StringBuilder sb2 = new StringBuilder("createViewInternal guideId: ");
        str3 = str;
        sb2.append(str3);
        sb2.append(" stepId: ");
        str4 = str2;
        sb2.append(str4);
        PendoLogger.e(e, message2, sb2.toString());
        cVar = null;
        if (viewA == null) {
            PendoLogger.w("View couldn't be created: " + strA, new Object[0]);
            return null;
        }
        a(viewA, map4);
        viewA.setTag(R.animator.design_appbar_state_list_animator, map4);
        strA2 = sdk.pendo.io.b.a.a(viewA, map4, mapB);
        String strC3 = y.c(lVar, "layoutId");
        String strC4 = y.c(lVar, "id");
        iGenerateViewId = View.generateViewId();
        a(map, strA2, strC3, strC4, iGenerateViewId);
        if (!TextUtils.isEmpty(strA2)) {
            a.put(strA2, Integer.valueOf(iGenerateViewId));
            map3.put(strA2, new WeakReference<>(viewA));
            viewA.setId(iGenerateViewId);
            PendoCommandViewHandlerUtility.handlePendoCommandsForView(viewA, strA2);
            a(iGenerateViewId, cVar, map3);
        }
        if (viewA instanceof ViewGroup) {
        }
        view = viewA;
        return a(context, view, viewGroup, lVar, map, str, str2);
    }

    public static void a(Map<String, sdk.pendo.io.b.c> map, String str) {
        if (str.equals("RowBlock")) {
            sdk.pendo.io.b.c cVar = new sdk.pendo.io.b.c((l) new Gson().a("{\"name\": \"orientation\",\"type\": \"string\",\"value\": \"horizontal\"}", l.class));
            map.put(cVar.a.name(), cVar);
        }
    }

    public static HashMap<String, Integer> a() {
        return a;
    }

    private static void a(ViewGroup viewGroup, ViewGroup viewGroup2, View view) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != view) {
                arrayList.add(childAt);
                arrayList2.add(childAt.getLayoutParams());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            viewGroup.removeView((View) it.next());
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList2.get(i2) != null) {
                viewGroup2.addView((View) arrayList.get(i2), (ViewGroup.LayoutParams) arrayList2.get(i2));
            } else {
                viewGroup2.addView((View) arrayList.get(i2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void a(View view, l lVar, String str) {
        sdk.pendo.io.a0.f fVarB = y.b(lVar, "actions");
        if (fVarB == null || fVarB.size() <= 0) {
            return;
        }
        List<PendoCommand> pendoCommands = PendoCommand.getPendoCommands(fVarB);
        String currentStepId = StepSeenManager.getInstance().getCurrentStepId();
        for (PendoCommand pendoCommand : pendoCommands) {
            pendoCommand.addParameter(PendoCommandAction.PendoCommandGlobalAction.PendoInfoConsts.createPendoMetadataParam(str));
            JavascriptRunner.GuideContext context = pendoCommand.getContext();
            if (context == null) {
                context = new JavascriptRunner.GuideContext(str);
                pendoCommand.setContext(context);
            } else if (context.getGuideId() == null) {
                context.set("guideId", str);
            }
            if (((String) context.get(VisualGuideBase.GUIDE_STEP_ID_PARAMETER_NAME, String.class)) == null && currentStepId != null) {
                context.set(VisualGuideBase.GUIDE_STEP_ID_PARAMETER_NAME, currentStepId);
            }
        }
        if (view instanceof ActionableBlock) {
            ((ActionableBlock) view).setActions(pendoCommands);
        }
        if (view instanceof PendoForm) {
            ((PendoForm) view).processForm(lVar, pendoCommands, str);
        } else if (view instanceof RadioButton) {
            sdk.pendo.io.r4.c.a((CompoundButton) view).a(sdk.pendo.io.t4.g.a(view)).b(1L).a((o) sdk.pendo.io.t6.d.a(new b(pendoCommands), "DynamicView RxCompoundButton isChecked observer"));
        } else if (view instanceof RadioGroup) {
            sdk.pendo.io.r4.e.a((RadioGroup) view).a(sdk.pendo.io.t4.g.a(view)).b(1L).a((o) sdk.pendo.io.t6.d.a(new c(pendoCommands), "DynamicView RxRadioGroup checkedId observer"));
        }
    }

    private static void a(Context context, View view, l lVar, HashMap<String, Integer> map, String str, String str2, HashMap<String, WeakReference<View>> map2) {
        ViewGroup viewGroup = (ViewGroup) view;
        ArrayList<View> arrayList = new ArrayList();
        sdk.pendo.io.a0.f fVarB = lVar.b(GuideActionConfiguration.GUIDE_BUILDING_BLOCK_VIEWS);
        if (fVarB != null) {
            int size = fVarB.size();
            int i = 0;
            while (i < size) {
                ViewGroup viewGroup2 = viewGroup;
                View viewA = a(context, fVarB.a(i).e(), viewGroup2, map, str, str2, map2);
                if (viewA == null || viewA.getParent() != null) {
                    PendoLogger.e("Error: Cannot create view: " + fVarB.a(i).e(), new Object[0]);
                } else {
                    arrayList.add(viewA);
                    viewGroup2.addView(viewA);
                }
                i++;
                viewGroup = viewGroup2;
            }
        }
        ViewGroup viewGroup3 = viewGroup;
        for (View view2 : arrayList) {
            Map map3 = (Map) view2.getTag(R.animator.design_appbar_state_list_animator);
            if (map3 != null) {
                sdk.pendo.io.b.a.a(view2, map3, viewGroup3, map, str, str2);
                view2.setTag(R.animator.design_appbar_state_list_animator, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0046  */
    private static View a(Context context, String str, l lVar, ViewGroup viewGroup, String str2, String str3) {
        View pendoRegularRadioButton;
        View view;
        str.hashCode();
        if (!str.equals("sdk.pendo.io.views.custom.PendoRegularRadioButton")) {
            if (str.equals("sdk.pendo.io.views.custom.VisualActionImage")) {
                pendoRegularRadioButton = str3.isEmpty() ? new VisualActionImage(context, str2, str2) : new VisualActionImage(context, str3, str2);
            } else {
                view = (View) Class.forName(str).getConstructor(Context.class).newInstance(context);
            }
            if (view != null) {
                a(view, lVar, str2);
                view.setLayoutParams(sdk.pendo.io.b.a.a(viewGroup));
            }
            return view;
        }
        pendoRegularRadioButton = new PendoRegularRadioButton(context);
        view = pendoRegularRadioButton;
        if (view != null) {
            a(view, lVar, str2);
            view.setLayoutParams(sdk.pendo.io.b.a.a(viewGroup));
        }
        return view;
    }

    private static void a(Map<String, sdk.pendo.io.b.c> map, String str, sdk.pendo.io.b.c cVar) {
        if (map.get(str) == null) {
            map.put(str, cVar);
        }
    }

    private static void a(int i, sdk.pendo.io.b.c cVar, HashMap<String, WeakReference<View>> map) {
        WeakReference<View> weakReference;
        if (cVar == null || cVar.h() == null) {
            return;
        }
        String strH = cVar.h();
        if (!map.containsKey(strH) || (weakReference = map.get(strH)) == null || weakReference.get() == null) {
            return;
        }
        weakReference.get().setLabelFor(i);
    }

    private static void a(HashMap<String, Integer> map, String str, String str2, String str3, int i) {
        if (!TextUtils.isEmpty(str)) {
            map.put(str, Integer.valueOf(i));
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(str2, Integer.valueOf(i));
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        map.put(str3, Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static View a(Context context, View view, ViewGroup viewGroup, HashMap<String, Integer> map, boolean z, String str, String str2) {
        PendoScrollView pendoScrollView = new PendoScrollView(context);
        pendoScrollView.setLayoutParams(sdk.pendo.io.b.a.a(viewGroup));
        pendoScrollView.setFillViewport(z);
        pendoScrollView.setId(view.getId());
        view.setId(View.generateViewId());
        pendoScrollView.addView(view);
        Map map2 = (Map) view.getTag(R.animator.design_appbar_state_list_animator);
        pendoScrollView.setTag(R.animator.design_appbar_state_list_animator, map2);
        if (map2 != null) {
            sdk.pendo.io.b.a.a(view, map2, pendoScrollView, map, str, str2);
            if (view instanceof IBackgroundRenderView) {
                ((IBackgroundRenderView) view).setImageBackgroundURL(null);
                view.setBackground(null);
                sdk.pendo.io.b.a.a(pendoScrollView, (Map<String, sdk.pendo.io.b.c>) map2);
            }
            view.setTag(R.animator.design_appbar_state_list_animator, null);
        }
        return pendoScrollView;
    }

    static View a(Context context, LinearLayout linearLayout, boolean z, int i) {
        View childAt = (i < 0 || i >= linearLayout.getChildCount()) ? null : linearLayout.getChildAt(i);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(linearLayout.getOrientation());
        linearLayout2.setGravity(16);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        a(linearLayout, linearLayout2, childAt);
        a(linearLayout2);
        PendoScrollView pendoScrollView = new PendoScrollView(context);
        pendoScrollView.setFillViewport(z);
        pendoScrollView.appliesWindowInsetPadding = false;
        pendoScrollView.addView(linearLayout2);
        pendoScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(pendoScrollView);
        return linearLayout;
    }

    static View a(Context context, View view, ViewGroup viewGroup, l lVar, HashMap<String, Integer> map, String str, String str2) {
        if (!y.a(lVar, "scrollable", false)) {
            return view;
        }
        String strA = y.a(lVar, "widget", (String) null);
        boolean zEquals = "fill".equals(y.a(lVar, "scrollMode", "fill"));
        if (!f.b(strA) || !(view instanceof LinearLayout)) {
            return a(context, view, viewGroup, map, zEquals, str, str2);
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return a(context, linearLayout, zEquals, a(lVar, linearLayout.getChildCount()));
    }
}
