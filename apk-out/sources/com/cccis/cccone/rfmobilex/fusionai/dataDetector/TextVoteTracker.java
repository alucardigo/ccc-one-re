package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextVoteTracker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 %*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003#$%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JQ\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u001fH\u0002J\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0013H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker;", "T", "", "<init>", "()V", "reads", "", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Read;", "shownText", "", "shownState", "shownConfidence", "", "shownPayload", "Ljava/lang/Object;", "misses", "", "unbeatenStreak", "update", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Verdict;", "text", RemoteConfigConstants.ResponseFieldKey.STATE, "charProbs", "", "detected", "", "nowMs", "", "payload", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZJLjava/lang/Object;)Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Verdict;", "mergedScores", "", "reset", "", "verdict", "Verdict", "Read", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TextVoteTracker<T> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_READS = 10;

    @Deprecated
    public static final int MISS_TOLERANCE = 3;

    @Deprecated
    public static final int SETTLED_THRESHOLD = 3;

    @Deprecated
    public static final float SWITCH_MARGIN = 1.15f;

    @Deprecated
    public static final float TRUNCATION_MERGE_RATIO = 0.75f;

    @Deprecated
    public static final long WINDOW_MS = 3000;
    private int misses;
    private final List<Read<T>> reads = new ArrayList();
    private float shownConfidence;
    private T shownPayload;
    private String shownState;
    private String shownText;
    private int unbeatenStreak;

    /* JADX INFO: compiled from: TextVoteTracker.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Verdict;", "T", "", "text", "", RemoteConfigConstants.ResponseFieldKey.STATE, "confidence", "", "settled", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;FZLjava/lang/Object;)V", "getText", "()Ljava/lang/String;", "getState", "getConfidence", "()F", "getSettled", "()Z", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Verdict<T> {
        private final float confidence;
        private final T payload;
        private final boolean settled;
        private final String state;
        private final String text;

        public Verdict(String text, String str, float f, boolean z, T t) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.state = str;
            this.confidence = f;
            this.settled = z;
            this.payload = t;
        }

        public final String getText() {
            return this.text;
        }

        public final String getState() {
            return this.state;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        public final boolean getSettled() {
            return this.settled;
        }

        public final T getPayload() {
            return this.payload;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TextVoteTracker.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\n\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Read;", "T", "", "text", "", RemoteConfigConstants.ResponseFieldKey.STATE, "confidence", "", "timeMs", "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;FJLjava/lang/Object;)V", "getText", "()Ljava/lang/String;", "getState", "getConfidence", "()F", "getTimeMs", "()J", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    static final class Read<T> {
        private final float confidence;
        private final T payload;
        private final String state;
        private final String text;
        private final long timeMs;

        public Read(String text, String str, float f, long j, T t) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.state = str;
            this.confidence = f;
            this.timeMs = j;
            this.payload = t;
        }

        public final String getText() {
            return this.text;
        }

        public final String getState() {
            return this.state;
        }

        public final float getConfidence() {
            return this.confidence;
        }

        public final long getTimeMs() {
            return this.timeMs;
        }

        public final T getPayload() {
            return this.payload;
        }
    }

    public final Verdict<T> update(String text, String state, List<Float> charProbs, boolean detected, final long nowMs, T payload) {
        T next;
        Float f;
        Intrinsics.checkNotNullParameter(charProbs, "charProbs");
        if (!detected) {
            int i = this.misses + 1;
            this.misses = i;
            if (i > 3) {
                reset();
            }
            return verdict();
        }
        this.misses = 0;
        CollectionsKt.removeAll((List) this.reads, new Function1() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.TextVoteTracker$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TextVoteTracker.update$lambda$0(nowMs, (TextVoteTracker.Read) obj));
            }
        });
        String str = text;
        if (str == null || str.length() == 0 || Intrinsics.areEqual(text, "--") || charProbs.isEmpty()) {
            return verdict();
        }
        this.reads.add(new Read<>(text, state, CollectionsKt.sumOfFloat(charProbs) / charProbs.size(), nowMs, payload));
        if (this.reads.size() > 10) {
            List<Read<T>> list = this.reads;
            list.subList(0, list.size() - 10).clear();
        }
        Map<String, Float> mapMergedScores = mergedScores();
        String str2 = this.shownText;
        float fFloatValue = (str2 == null || (f = mapMergedScores.get(str2)) == null) ? 0.0f : f.floatValue();
        Iterator<T> it = mapMergedScores.entrySet().iterator();
        Read<T> read = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float fFloatValue2 = ((Number) ((Map.Entry) next).getValue()).floatValue();
                do {
                    T next2 = it.next();
                    float fFloatValue3 = ((Number) ((Map.Entry) next2).getValue()).floatValue();
                    if (Float.compare(fFloatValue2, fFloatValue3) < 0) {
                        next = next2;
                        fFloatValue2 = fFloatValue3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && !Intrinsics.areEqual(entry.getKey(), this.shownText) && (fFloatValue == 0.0f || ((Number) entry.getValue()).floatValue() > fFloatValue * 1.15f)) {
            this.shownText = (String) entry.getKey();
            this.unbeatenStreak = 0;
        } else {
            this.unbeatenStreak++;
        }
        String str3 = this.shownText;
        if (str3 != null) {
            List<Read<T>> list2 = this.reads;
            ListIterator<Read<T>> listIterator = list2.listIterator(list2.size());
            while (listIterator.hasPrevious()) {
                Read<T> readPrevious = listIterator.previous();
                if (Intrinsics.areEqual(readPrevious.getText(), str3)) {
                    read = readPrevious;
                    break;
                }
            }
            Read<T> read2 = read;
            if (read2 != null) {
                this.shownState = read2.getState();
                this.shownPayload = read2.getPayload();
                List<Read<T>> list3 = this.reads;
                ArrayList arrayList = new ArrayList();
                for (T t : list3) {
                    if (Intrinsics.areEqual(((Read) t).getText(), str3)) {
                        arrayList.add(t);
                    }
                }
                Iterator<T> it2 = arrayList.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                float confidence = ((Read) it2.next()).getConfidence();
                while (it2.hasNext()) {
                    confidence = Math.max(confidence, ((Read) it2.next()).getConfidence());
                }
                this.shownConfidence = confidence;
            }
        }
        return verdict();
    }

    static final boolean update$lambda$0(long j, Read it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return j - it.getTimeMs() > 3000;
    }

    private final Map<String, Float> mergedScores() {
        Object next;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator<Read<T>> it = this.reads.iterator();
        while (true) {
            float fFloatValue = 0.0f;
            if (!it.hasNext()) {
                break;
            }
            Read<T> next2 = it.next();
            String text = next2.getText();
            Float f = (Float) linkedHashMap.get(next2.getText());
            linkedHashMap.put(text, Float.valueOf((f != null ? f.floatValue() : 0.0f) + next2.getConfidence()));
            String text2 = next2.getText();
            Float f2 = (Float) linkedHashMap2.get(next2.getText());
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            }
            linkedHashMap2.put(text2, Float.valueOf(Math.max(fFloatValue, next2.getConfidence())));
        }
        Map<String, Float> mutableMap = MapsKt.toMutableMap(linkedHashMap);
        Iterator it2 = CollectionsKt.sortedWith(linkedHashMap.entrySet(), new Comparator() { // from class: com.cccis.cccone.rfmobilex.fusionai.dataDetector.TextVoteTracker$mergedScores$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((String) ((Map.Entry) t).getKey()).length()), Integer.valueOf(((String) ((Map.Entry) t2).getKey()).length()));
            }
        }).iterator();
        while (it2.hasNext()) {
            String str = (String) ((Map.Entry) it2.next()).getKey();
            Set setKeySet = linkedHashMap.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it3 = setKeySet.iterator();
            while (true) {
                next = null;
                if (!it3.hasNext()) {
                    break;
                }
                T next3 = it3.next();
                String str2 = (String) next3;
                int length = str2.length() - str.length();
                if (1 <= length && length < 3 && (StringsKt.startsWith$default(str2, str, false, 2, (Object) null) || StringsKt.endsWith$default(str2, str, false, 2, (Object) null))) {
                    Float f3 = (Float) linkedHashMap2.get(str2);
                    float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
                    Float f4 = (Float) linkedHashMap2.get(str);
                    if (fFloatValue2 >= (f4 != null ? f4.floatValue() : 0.0f) * 0.75f) {
                        arrayList.add(next3);
                    }
                }
            }
            Iterator<T> it4 = arrayList.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    Float f5 = (Float) linkedHashMap.get((String) next);
                    float fFloatValue3 = f5 != null ? f5.floatValue() : 0.0f;
                    do {
                        Object next4 = it4.next();
                        Float f6 = (Float) linkedHashMap.get((String) next4);
                        float fFloatValue4 = f6 != null ? f6.floatValue() : 0.0f;
                        if (Float.compare(fFloatValue3, fFloatValue4) < 0) {
                            next = next4;
                            fFloatValue3 = fFloatValue4;
                        }
                    } while (it4.hasNext());
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                Float f7 = mutableMap.get(str3);
                float fFloatValue5 = f7 != null ? f7.floatValue() : 0.0f;
                Float f8 = mutableMap.get(str);
                mutableMap.put(str3, Float.valueOf(fFloatValue5 + (f8 != null ? f8.floatValue() : 0.0f)));
                mutableMap.remove(str);
            }
        }
        return mutableMap;
    }

    public final void reset() {
        this.reads.clear();
        this.shownText = null;
        this.shownState = null;
        this.shownConfidence = 0.0f;
        this.shownPayload = null;
        this.misses = 0;
        this.unbeatenStreak = 0;
    }

    private final Verdict<T> verdict() {
        String str = this.shownText;
        if (str == null) {
            return null;
        }
        return new Verdict<>(str, this.shownState, this.shownConfidence, this.unbeatenStreak >= 3, this.shownPayload);
    }

    /* JADX INFO: compiled from: TextVoteTracker.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/TextVoteTracker$Companion;", "", "<init>", "()V", "MISS_TOLERANCE", "", "SETTLED_THRESHOLD", "WINDOW_MS", "", "MAX_READS", "SWITCH_MARGIN", "", "TRUNCATION_MERGE_RATIO", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
