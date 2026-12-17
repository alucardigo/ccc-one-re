package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints;

import com.cccis.cccone.p002domainobjects.DamagePanel;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeTitleUtil;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePointModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bJ\"\u0010\u000f\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointsUtil;", "", "<init>", "()V", "deserializeUPDDocument", "", "Lcom/cccis/cccone/domainobjects/DamagePoint;", "json", "", "serializeUPDDocument", "damagePoints", "serializeDamagePanel", "damagePanel", "Lcom/cccis/cccone/domainobjects/DamagePanel;", "deserializeDamagePanel", "generateNotesForDamagePanels", "damagePanels", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePointsUtil {
    public static final int $stable = 0;
    public static final DamagePointsUtil INSTANCE = new DamagePointsUtil();

    private DamagePointsUtil() {
    }

    public final List<DamagePoint> deserializeUPDDocument(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objDeserialize = new JsonSerializer().deserialize(json, new TypeToken<List<? extends DamagePoint>>() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointsUtil.deserializeUPDDocument.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
        return (List) objDeserialize;
    }

    public final String serializeUPDDocument(List<? extends DamagePoint> damagePoints) {
        Intrinsics.checkNotNullParameter(damagePoints, "damagePoints");
        String strSerialize = new JsonSerializer().serialize(damagePoints);
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serialize(...)");
        return strSerialize;
    }

    public final String serializeDamagePanel(DamagePanel damagePanel) {
        Intrinsics.checkNotNullParameter(damagePanel, "damagePanel");
        String strSerialize = new JsonSerializer().serialize(damagePanel);
        Intrinsics.checkNotNullExpressionValue(strSerialize, "serialize(...)");
        return strSerialize;
    }

    public final DamagePanel deserializeDamagePanel(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Object objDeserialize = new JsonSerializer().deserialize(json, new TypeToken<DamagePanel>() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointsUtil.deserializeDamagePanel.1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
        return (DamagePanel) objDeserialize;
    }

    public final String generateNotesForDamagePanels(List<DamagePanelViewModel> damagePanels, List<? extends DamagePoint> damagePoints) {
        Intrinsics.checkNotNullParameter(damagePanels, "damagePanels");
        Intrinsics.checkNotNullParameter(damagePoints, "damagePoints");
        StringBuilder sb = new StringBuilder();
        int size = damagePanels.size();
        for (int i = 0; i < size; i++) {
            DamagePanel damagePanel = damagePanels.get(i).getDamagePanel();
            ArrayList arrayList = new ArrayList();
            for (Object obj : damagePoints) {
                if (((DamagePoint) obj).damagePanel == damagePanel) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj2 : arrayList) {
                DamageType damageType = ((DamagePoint) obj2).damageType;
                Object obj3 = linkedHashMap.get(damageType);
                if (obj3 == null) {
                    obj3 = (List) new ArrayList();
                    linkedHashMap.put(damageType, obj3);
                }
                ((List) obj3).add(obj2);
            }
            if (!linkedHashMap.isEmpty()) {
                sb.append(damagePanel + ": ");
                int i2 = 0;
                for (DamageType damageType2 : linkedHashMap.keySet()) {
                    int i3 = i2 + 1;
                    List list = (List) MapsKt.getValue(linkedHashMap, damageType2);
                    DamageTypeTitleUtil damageTypeTitleUtil = DamageTypeTitleUtil.INSTANCE;
                    Intrinsics.checkNotNull(damageType2);
                    String damageTypeString = damageTypeTitleUtil.getDamageTypeString(damageType2, false);
                    String str = i2 == linkedHashMap.size() + (-1) ? "; " : ", ";
                    sb.append(damageTypeString + " (" + list.size() + ")" + str);
                    i2 = i3;
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            sb.deleteCharAt(sb.toString().length() - 2);
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
