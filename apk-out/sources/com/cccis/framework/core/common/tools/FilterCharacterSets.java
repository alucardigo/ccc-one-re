package com.cccis.framework.core.common.tools;

import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.Typography;
import kotlinx.io.files.FileSystemKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes7.dex */
public final class FilterCharacterSets {
    public static final String ATTACHMENT_INVALID_CHARACTER_SET = Initializer.generateAttachmentInvalidCharacterSetString();
    public static final String PHOTO_EDITOR_INVALID_CHARACTER_SET = Initializer.generateEditorInvalidCharacterSetString();

    private static final class Initializer {
        static final char[] printableInvalidAttachmentsCharacters = {'\"', Typography.less, Typography.greater, AbstractJsonLexerKt.COLON, '?', 0, '\n', GMTDateParser.ANY, '|', '\\', FileSystemKt.UnixPathSeparator};
        static final char[] printableInvalidEditorCharacters = {'\"', Typography.less, Typography.greater, AbstractJsonLexerKt.COLON, '?', 0, '\n', GMTDateParser.ANY, '\'', FileSystemKt.UnixPathSeparator, 10003};

        private Initializer() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String generateAttachmentInvalidCharacterSetString() {
            return generateInvalidCharacterSetString(printableInvalidAttachmentsCharacters);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String generateEditorInvalidCharacterSetString() {
            return generateInvalidCharacterSetString(printableInvalidEditorCharacters);
        }

        private static String generateInvalidCharacterSetString(char[] cArr) {
            ArrayList arrayList = new ArrayList(cArr.length + 30);
            for (char c : cArr) {
                arrayList.add(Character.valueOf(c));
            }
            for (int i = 1; i < 31; i++) {
                arrayList.add(Character.valueOf((char) i));
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(((Character) it.next()).charValue());
            }
            return sb.toString();
        }
    }
}
