package com.cccis.cccone.services.workfile;

import com.cccis.framework.core.common.tools.FilterCharacterSets;
import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkfileTextFiltering.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u001c\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileTextFiltering;", "", "<init>", "()V", "invalidCharSet", "", "", "filterSopItemName", "", "sopItemName", "filterString", "inputString", "forbiddenChars", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTextFiltering {
    public static final int $stable;
    public static final WorkfileTextFiltering INSTANCE = new WorkfileTextFiltering();
    private static final Set<Character> invalidCharSet;

    private WorkfileTextFiltering() {
    }

    static {
        String ATTACHMENT_INVALID_CHARACTER_SET = FilterCharacterSets.ATTACHMENT_INVALID_CHARACTER_SET;
        Intrinsics.checkNotNullExpressionValue(ATTACHMENT_INVALID_CHARACTER_SET, "ATTACHMENT_INVALID_CHARACTER_SET");
        invalidCharSet = StringsKt.toSet(ATTACHMENT_INVALID_CHARACTER_SET);
        $stable = 8;
    }

    public final String filterSopItemName(String sopItemName) {
        Intrinsics.checkNotNullParameter(sopItemName, "sopItemName");
        return filterString(sopItemName, invalidCharSet);
    }

    public final String filterString(String inputString, Set<Character> forbiddenChars) throws IOException {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        Intrinsics.checkNotNullParameter(forbiddenChars, "forbiddenChars");
        String str = inputString;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!forbiddenChars.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
