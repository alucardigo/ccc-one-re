package com.cccis.cccone.rfmobilex.fusionai.stabilizers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HysteresisVoteStabilizer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ*\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/HysteresisVoteStabilizer;", "", "requiredAgreement", "", "hysteresisMargin", "", "instantFirstPick", "", "<init>", "(IFZ)V", "value", "", "displayedCategory", "getDisplayedCategory", "()Ljava/lang/String;", "vote", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationAnchorVote;", "step", "candidates", "", "Lkotlin/Pair;", "holdOnEmpty", "reset", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HysteresisVoteStabilizer {
    private String displayedCategory;
    private final float hysteresisMargin;
    private final boolean instantFirstPick;
    private final int requiredAgreement;
    private final LocationAnchorVote vote;

    public HysteresisVoteStabilizer() {
        this(0, 0.0f, false, 7, null);
    }

    public HysteresisVoteStabilizer(int i, float f, boolean z) {
        this.requiredAgreement = i;
        this.hysteresisMargin = f;
        this.instantFirstPick = z;
        this.vote = new LocationAnchorVote(i);
    }

    public /* synthetic */ HysteresisVoteStabilizer(int i, float f, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i, (i2 & 2) != 0 ? 0.08f : f, (i2 & 4) != 0 ? true : z);
    }

    public final String getDisplayedCategory() {
        return this.displayedCategory;
    }

    public final String step(List<Pair<String, Float>> candidates, boolean holdOnEmpty) {
        Object next;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Object next2 = null;
        if (candidates.isEmpty()) {
            this.vote.reset();
            if (holdOnEmpty) {
                return this.displayedCategory;
            }
            return null;
        }
        String str = this.displayedCategory;
        if (str == null) {
            Iterator<T> it = candidates.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    float fFloatValue = ((Number) ((Pair) next2).getSecond()).floatValue();
                    do {
                        Object next3 = it.next();
                        float fFloatValue2 = ((Number) ((Pair) next3).getSecond()).floatValue();
                        if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                            next2 = next3;
                            fFloatValue = fFloatValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Intrinsics.checkNotNull(next2);
            String str2 = (String) ((Pair) next2).getFirst();
            if (this.instantFirstPick) {
                this.displayedCategory = str2;
                this.vote.reset();
            } else {
                String strVote = this.vote.vote(str2);
                if (strVote != null) {
                    this.displayedCategory = strVote;
                }
            }
            return this.displayedCategory;
        }
        List<Pair<String, Float>> list = candidates;
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Pair) next).getFirst(), str));
        Pair pair = (Pair) next;
        Float f = pair != null ? (Float) pair.getSecond() : null;
        if (f != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual(((Pair) obj).getFirst(), str)) {
                    arrayList.add(obj);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                next2 = it3.next();
                if (it3.hasNext()) {
                    float fFloatValue3 = ((Number) ((Pair) next2).getSecond()).floatValue();
                    do {
                        Object next4 = it3.next();
                        float fFloatValue4 = ((Number) ((Pair) next4).getSecond()).floatValue();
                        if (Float.compare(fFloatValue3, fFloatValue4) < 0) {
                            next2 = next4;
                            fFloatValue3 = fFloatValue4;
                        }
                    } while (it3.hasNext());
                }
            }
            Pair pair2 = (Pair) next2;
            if (pair2 != null && ((Number) pair2.getSecond()).floatValue() > f.floatValue() + this.hysteresisMargin) {
                str = (String) pair2.getFirst();
            }
        } else {
            Iterator<T> it4 = list.iterator();
            if (it4.hasNext()) {
                next2 = it4.next();
                if (it4.hasNext()) {
                    float fFloatValue5 = ((Number) ((Pair) next2).getSecond()).floatValue();
                    do {
                        Object next5 = it4.next();
                        float fFloatValue6 = ((Number) ((Pair) next5).getSecond()).floatValue();
                        if (Float.compare(fFloatValue5, fFloatValue6) < 0) {
                            next2 = next5;
                            fFloatValue5 = fFloatValue6;
                        }
                    } while (it4.hasNext());
                }
            }
            Intrinsics.checkNotNull(next2);
            str = (String) ((Pair) next2).getFirst();
        }
        String strVote2 = this.vote.vote(str);
        if (strVote2 != null) {
            this.displayedCategory = strVote2;
        }
        return this.displayedCategory;
    }

    public final void reset() {
        this.displayedCategory = null;
        this.vote.reset();
    }
}
