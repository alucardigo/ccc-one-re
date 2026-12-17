package com.cccis.framework.core.common.strings;

/* JADX INFO: loaded from: classes7.dex */
public final class MaskFormatter {
    private final String mask;

    public static class MaskEntities {
        public static final String DigitMask = "#";
    }

    public MaskFormatter(String str) {
        this.mask = str;
    }

    public String format(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < this.mask.length(); i2++) {
            char cCharAt = this.mask.charAt(i2);
            if (String.valueOf(cCharAt).equalsIgnoreCase(MaskEntities.DigitMask)) {
                if (str.length() <= i) {
                    break;
                }
                sb.append(str.charAt(i));
                i++;
            } else if (!str.isEmpty() && str.length() > i) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }
}
