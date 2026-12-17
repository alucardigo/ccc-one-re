package external.sdk.pendo.io.mozilla.javascript;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.squareup.otto.Bus;
import io.ktor.client.utils.CacheControl;
import java.io.IOException;
import java.io.Reader;
import java.math.BigInteger;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes9.dex */
class TokenStream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final char BYTE_ORDER_MARK = 65279;
    private static final int EOF_CHAR = -1;
    private static final char NUMERIC_SEPARATOR = '_';
    private static final int REPORT_NUMBER_FORMAT_ERROR = -2;
    private BigInteger bigInt;
    Token.CommentType commentType;
    int cursor;
    private boolean dirtyLine;
    private boolean isBinary;
    private boolean isHex;
    private boolean isOctal;
    private boolean isOldOctal;
    int lineno;
    private double number;
    private Parser parser;
    private int quoteChar;
    String regExpFlags;
    private char[] sourceBuffer;
    int sourceCursor;
    private int sourceEnd;
    private Reader sourceReader;
    private String sourceString;
    private int stringBufferTop;
    int tokenBeg;
    int tokenEnd;
    private int ungetCursor;
    private boolean xmlIsAttribute;
    private boolean xmlIsTagContent;
    private int xmlOpenTagsCount;
    private StringBuilder rawString = new StringBuilder();
    private String string = "";
    private char[] stringBuffer = new char[128];
    private ObjToIntMap allStrings = new ObjToIntMap(50);
    private final int[] ungetBuffer = new int[3];
    private boolean hitEOF = false;
    private int lineStart = 0;
    private int lineEndChar = -1;
    private String commentPrefix = "";
    private int commentCursor = -1;

    TokenStream(Parser parser, Reader reader, String str, int i) {
        this.parser = parser;
        this.lineno = i;
        if (reader != null) {
            if (str != null) {
                Kit.codeBug();
            }
            this.sourceReader = reader;
            this.sourceBuffer = new char[512];
            this.sourceEnd = 0;
        } else {
            if (str == null) {
                Kit.codeBug();
            }
            this.sourceString = str;
            this.sourceEnd = str.length();
        }
        this.cursor = 0;
        this.sourceCursor = 0;
    }

    private void addToString(int i) {
        int i2 = this.stringBufferTop;
        int iCharCount = Character.charCount(i);
        int i3 = i2 + iCharCount;
        char[] cArr = this.stringBuffer;
        if (i3 >= cArr.length) {
            char[] cArr2 = new char[cArr.length * 2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            this.stringBuffer = cArr2;
        }
        char[] cArr3 = this.stringBuffer;
        if (iCharCount == 1) {
            cArr3[i2] = (char) i;
        } else {
            cArr3[i2] = Character.highSurrogate(i);
            this.stringBuffer[i2 + 1] = Character.lowSurrogate(i);
        }
        this.stringBufferTop = i3;
    }

    private boolean canUngetChar() {
        int i = this.ungetCursor;
        return i == 0 || this.ungetBuffer[i - 1] != 10;
    }

    private final int charAt(int i) {
        if (i < 0) {
            return -1;
        }
        String str = this.sourceString;
        int i2 = this.sourceEnd;
        if (str != null) {
            if (i >= i2) {
                return -1;
            }
            return str.charAt(i);
        }
        if (i >= i2) {
            int i3 = this.sourceCursor;
            try {
                if (!fillSourceBuffer()) {
                    return -1;
                }
                i -= i3 - this.sourceCursor;
            } catch (IOException unused) {
                return -1;
            }
        }
        return this.sourceBuffer[i];
    }

    private static String convertLastCharToHex(String str) {
        int length = str.length() - 1;
        StringBuilder sb = new StringBuilder(str.substring(0, length));
        sb.append("\\u");
        String hexString = Integer.toHexString(str.charAt(length));
        for (int i = 0; i < 4 - hexString.length(); i++) {
            sb.append('0');
        }
        sb.append(hexString);
        return sb.toString();
    }

    private boolean fillSourceBuffer() throws IOException {
        if (this.sourceString != null) {
            Kit.codeBug();
        }
        if (this.sourceEnd == this.sourceBuffer.length) {
            if (this.lineStart == 0 || isMarkingComment()) {
                char[] cArr = this.sourceBuffer;
                char[] cArr2 = new char[cArr.length * 2];
                System.arraycopy(cArr, 0, cArr2, 0, this.sourceEnd);
                this.sourceBuffer = cArr2;
            } else {
                char[] cArr3 = this.sourceBuffer;
                int i = this.lineStart;
                System.arraycopy(cArr3, i, cArr3, 0, this.sourceEnd - i);
                int i2 = this.sourceEnd;
                int i3 = this.lineStart;
                this.sourceEnd = i2 - i3;
                this.sourceCursor -= i3;
                this.lineStart = 0;
            }
        }
        Reader reader = this.sourceReader;
        char[] cArr4 = this.sourceBuffer;
        int i4 = this.sourceEnd;
        int i5 = reader.read(cArr4, i4, cArr4.length - i4);
        if (i5 < 0) {
            return false;
        }
        this.sourceEnd += i5;
        return true;
    }

    private int getChar() {
        return getChar(true, false);
    }

    private int getCharIgnoreLineEnd() {
        return getChar(true, true);
    }

    private String getStringFromBuffer() {
        this.tokenEnd = this.cursor;
        return new String(this.stringBuffer, 0, this.stringBufferTop);
    }

    private int getTemplateLiteralChar() {
        int charIgnoreLineEnd = getCharIgnoreLineEnd(false);
        if (charIgnoreLineEnd == 10) {
            int i = this.lineEndChar;
            if (i != 13) {
                if (i == 8232 || i == 8233) {
                    charIgnoreLineEnd = i;
                }
            } else if (charAt(this.cursor) == 10) {
                getCharIgnoreLineEnd(false);
            }
            this.lineEndChar = -1;
            this.lineStart = this.sourceCursor - 1;
            this.lineno++;
        }
        this.rawString.append((char) charIgnoreLineEnd);
        return charIgnoreLineEnd;
    }

    private static boolean isAlpha(int i) {
        if (i <= 90) {
            return 65 <= i;
        }
        return 97 <= i && i <= 122;
    }

    private static boolean isDigit(int i) {
        return 48 <= i && i <= 57;
    }

    private static boolean isDualDigit(int i) {
        return 48 == i || i == 49;
    }

    private static boolean isHexDigit(int i) {
        if (48 <= i && i <= 57) {
            return true;
        }
        if (97 > i || i > 102) {
            return 65 <= i && i <= 70;
        }
        return true;
    }

    private static boolean isJSFormatChar(int i) {
        return i > 127 && Character.getType((char) i) == 16;
    }

    private static boolean isJSSpace(int i) {
        if (i <= 127) {
            return i == 32 || i == 9 || i == 12 || i == 11;
        }
        return i == 160 || i == 65279 || Character.getType((char) i) == 12;
    }

    static boolean isKeyword(String str, int i, boolean z) {
        return stringToKeyword(str, i, z) != 0;
    }

    private boolean isMarkingComment() {
        return this.commentCursor != -1;
    }

    private static boolean isOctalDigit(int i) {
        return 48 <= i && i <= 55;
    }

    private static boolean isValidIdentifierName(String str) {
        int[] array = str.codePoints().toArray();
        int length = array.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = array[i];
            int i4 = i2 + 1;
            if (i2 == 0) {
                if (i3 != 36 && i3 != 95 && !Character.isUnicodeIdentifierStart(i3)) {
                    return false;
                }
            } else if (i3 != 36 && i3 != 8204 && i3 != 8205 && !Character.isUnicodeIdentifierPart(i3)) {
                return false;
            }
            i++;
            i2 = i4;
        }
        return true;
    }

    private void markCommentStart() {
        markCommentStart("");
    }

    private boolean matchChar(int i) {
        int charIgnoreLineEnd = getCharIgnoreLineEnd();
        if (charIgnoreLineEnd == i) {
            this.tokenEnd = this.cursor;
            return true;
        }
        ungetCharIgnoreLineEnd(charIgnoreLineEnd);
        return false;
    }

    private boolean matchTemplateLiteralChar(int i) {
        int templateLiteralChar = getTemplateLiteralChar();
        if (templateLiteralChar == i) {
            return true;
        }
        ungetTemplateLiteralChar(templateLiteralChar);
        return false;
    }

    private int peekChar() {
        int i = getChar();
        ungetChar(i);
        return i;
    }

    private int peekTemplateLiteralChar() {
        int templateLiteralChar = getTemplateLiteralChar();
        ungetTemplateLiteralChar(templateLiteralChar);
        return templateLiteralChar;
    }

    private boolean readCDATA() {
        while (true) {
            int i = getChar();
            while (i != -1) {
                addToString(i);
                if (i == 93 && peekChar() == 93) {
                    i = getChar();
                    addToString(i);
                    if (peekChar() == 62) {
                        addToString(getChar());
                        return true;
                    }
                }
            }
            this.stringBufferTop = 0;
            this.string = null;
            this.parser.addError("msg.XML.bad.form");
            return false;
        }
    }

    private int readDigits(int i, int i2) {
        if (isDigit(i, i2)) {
            addToString(i2);
            i2 = getChar();
            if (i2 == -1) {
                return -1;
            }
            while (true) {
                if (i2 == 95) {
                    i2 = getChar();
                    if (i2 == 10 || i2 == -1) {
                        return -2;
                    }
                    if (!isDigit(i, i2)) {
                        ungetChar(i2);
                        return 95;
                    }
                    addToString(95);
                } else if (isDigit(i, i2)) {
                    addToString(i2);
                    i2 = getChar();
                    if (i2 == -1) {
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    private boolean readEntity() {
        int i = getChar();
        int i2 = 1;
        while (i != -1) {
            addToString(i);
            if (i == 60) {
                i2++;
            } else if (i == 62 && (i2 = i2 - 1) == 0) {
                return true;
            }
            i = getChar();
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return false;
    }

    private boolean readPI() {
        while (true) {
            int i = getChar();
            if (i == -1) {
                this.stringBufferTop = 0;
                this.string = null;
                this.parser.addError("msg.XML.bad.form");
                return false;
            }
            addToString(i);
            if (i == 63 && peekChar() == 62) {
                addToString(getChar());
                return true;
            }
        }
    }

    private boolean readQuotedString(int i) {
        int i2;
        do {
            i2 = getChar();
            if (i2 == -1) {
                this.stringBufferTop = 0;
                this.string = null;
                this.parser.addError("msg.XML.bad.form");
                return false;
            }
            addToString(i2);
        } while (i2 != i);
        return true;
    }

    private boolean readXmlComment() {
        while (true) {
            int i = getChar();
            while (i != -1) {
                addToString(i);
                if (i == 45 && peekChar() == 45) {
                    i = getChar();
                    addToString(i);
                    if (peekChar() == 62) {
                        addToString(getChar());
                        return true;
                    }
                }
            }
            this.stringBufferTop = 0;
            this.string = null;
            this.parser.addError("msg.XML.bad.form");
            return false;
        }
    }

    private void skipLine() {
        int i;
        do {
            i = getChar();
            if (i == -1) {
                break;
            }
        } while (i != 10);
        ungetChar(i);
        this.tokenEnd = this.cursor;
    }

    private static int stringToKeyword(String str, int i, boolean z) {
        return i < 200 ? stringToKeywordForJS(str) : stringToKeywordForES(str, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:236:0x0304  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int stringToKeywordForES(String str, boolean z) {
        str.hashCode();
        str.hashCode();
        int i = 45;
        byte b = -1;
        switch (str.hashCode()) {
            case -1335458389:
                if (str.equals("delete")) {
                    b = 0;
                }
                break;
            case -1305664359:
                if (str.equals("extends")) {
                    b = 1;
                }
                break;
            case -1289153612:
                if (str.equals("export")) {
                    b = 2;
                }
                break;
            case -1184795739:
                if (str.equals("import")) {
                    b = 3;
                }
                break;
            case -977423767:
                if (str.equals(CacheControl.PUBLIC)) {
                    b = 4;
                }
                break;
            case -934396624:
                if (str.equals("return")) {
                    b = 5;
                }
                break;
            case -915384400:
                if (str.equals("implements")) {
                    b = 6;
                }
                break;
            case -892481938:
                if (str.equals("static")) {
                    b = 7;
                }
                break;
            case -889473228:
                if (str.equals("switch")) {
                    b = 8;
                }
                break;
            case -858802543:
                if (str.equals("typeof")) {
                    b = 9;
                }
                break;
            case -853259901:
                if (str.equals("finally")) {
                    b = 10;
                }
                break;
            case -807062458:
                if (str.equals("package")) {
                    b = 11;
                }
                break;
            case -608539730:
                if (str.equals("protected")) {
                    b = 12;
                }
                break;
            case -567202649:
                if (str.equals("continue")) {
                    b = 13;
                }
                break;
            case -314497661:
                if (str.equals(CacheControl.PRIVATE)) {
                    b = 14;
                }
                break;
            case 3211:
                if (str.equals("do")) {
                    b = 15;
                }
                break;
            case 3357:
                if (str.equals("if")) {
                    b = 16;
                }
                break;
            case 3365:
                if (str.equals("in")) {
                    b = 17;
                }
                break;
            case 101577:
                if (str.equals("for")) {
                    b = 18;
                }
                break;
            case 107035:
                if (str.equals("let")) {
                    b = 19;
                }
                break;
            case 108960:
                if (str.equals("new")) {
                    b = 20;
                }
                break;
            case 115131:
                if (str.equals("try")) {
                    b = 21;
                }
                break;
            case 116519:
                if (str.equals("var")) {
                    b = 22;
                }
                break;
            case 3046192:
                if (str.equals("case")) {
                    b = 23;
                }
                break;
            case 3116345:
                if (str.equals("else")) {
                    b = 24;
                }
                break;
            case 3118337:
                if (str.equals("enum")) {
                    b = 25;
                }
                break;
            case 3392903:
                if (str.equals(AbstractJsonLexerKt.NULL)) {
                    b = 26;
                }
                break;
            case 3559070:
                if (str.equals("this")) {
                    b = 27;
                }
                break;
            case 3569038:
                if (str.equals("true")) {
                    b = 28;
                }
                break;
            case 3625364:
                if (str.equals("void")) {
                    b = 29;
                }
                break;
            case 3649734:
                if (str.equals("with")) {
                    b = 30;
                }
                break;
            case 93223254:
                if (str.equals("await")) {
                    b = 31;
                }
                break;
            case 94001407:
                if (str.equals("break")) {
                    b = 32;
                }
                break;
            case 94432955:
                if (str.equals("catch")) {
                    b = BuiltinOptions.ExpOptions;
                }
                break;
            case 94742904:
                if (str.equals("class")) {
                    b = BuiltinOptions.TopKV2Options;
                }
                break;
            case 94844771:
                if (str.equals("const")) {
                    b = BuiltinOptions.SplitOptions;
                }
                break;
            case 97196323:
                if (str.equals("false")) {
                    b = BuiltinOptions.LogSoftmaxOptions;
                }
                break;
            case 109801339:
                if (str.equals("super")) {
                    b = BuiltinOptions.CastOptions;
                }
                break;
            case 110339814:
                if (str.equals("throw")) {
                    b = BuiltinOptions.DequantizeOptions;
                }
                break;
            case 113101617:
                if (str.equals("while")) {
                    b = BuiltinOptions.MaximumMinimumOptions;
                }
                break;
            case 114974605:
                if (str.equals("yield")) {
                    b = BuiltinOptions.ArgMaxOptions;
                }
                break;
            case 502623545:
                if (str.equals("interface")) {
                    b = BuiltinOptions.LessOptions;
                }
                break;
            case 547812385:
                if (str.equals("debugger")) {
                    b = 42;
                }
                break;
            case 902025516:
                if (str.equals("instanceof")) {
                    b = 43;
                }
                break;
            case 1380938712:
                if (str.equals("function")) {
                    b = 44;
                }
                break;
            case 1544803905:
                if (str.equals(Bus.DEFAULT_IDENTIFIER)) {
                    b = 45;
                }
                break;
        }
        switch (b) {
            case 0:
                i = 31;
                break;
            case 1:
            case 2:
            case 3:
            case 25:
            case 31:
            case 34:
            case 37:
                i = 131;
                break;
            case 4:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 5:
                i = 4;
                break;
            case 6:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 7:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 8:
                i = 118;
                break;
            case 9:
                i = 32;
                break;
            case 10:
                i = 129;
                break;
            case 11:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 12:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 13:
                i = 125;
                break;
            case 14:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 15:
                i = 122;
                break;
            case 16:
                i = 116;
                break;
            case 17:
                i = 52;
                break;
            case 18:
                i = 123;
                break;
            case 19:
                i = 157;
                break;
            case 20:
                i = 30;
                break;
            case 21:
                i = 84;
                break;
            case 22:
                i = 126;
                break;
            case 23:
                i = 119;
                break;
            case 24:
                i = 117;
                break;
            case 26:
                i = 42;
                break;
            case 27:
                i = 43;
                break;
            case 28:
                break;
            case 29:
                i = 130;
                break;
            case 30:
                i = 127;
                break;
            case 32:
                i = 124;
                break;
            case 33:
                i = 128;
                break;
            case 35:
                i = 158;
                break;
            case 36:
                i = 44;
                break;
            case 38:
                i = 50;
                break;
            case 39:
                i = 121;
                break;
            case 40:
                i = 73;
                break;
            case 41:
                if (!z) {
                    i = 0;
                } else {
                    i = 131;
                }
                break;
            case 42:
                i = Token.DEBUGGER;
                break;
            case 43:
                i = 53;
                break;
            case 44:
                i = 113;
                break;
            case 45:
                i = 120;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 0;
        }
        return i & 255;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static int stringToKeywordForJS(String str) {
        str.hashCode();
        str.hashCode();
        int i = 53;
        byte b = -1;
        switch (str.hashCode()) {
            case -1888027236:
                if (str.equals("volatile")) {
                    b = 0;
                }
                break;
            case -1466596076:
                if (str.equals("synchronized")) {
                    b = 1;
                }
                break;
            case -1335458389:
                if (str.equals("delete")) {
                    b = 2;
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    b = 3;
                }
                break;
            case -1305664359:
                if (str.equals("extends")) {
                    b = 4;
                }
                break;
            case -1289153612:
                if (str.equals("export")) {
                    b = 5;
                }
                break;
            case -1184795739:
                if (str.equals("import")) {
                    b = 6;
                }
                break;
            case -1052618729:
                if (str.equals("native")) {
                    b = 7;
                }
                break;
            case -977423767:
                if (str.equals(CacheControl.PUBLIC)) {
                    b = 8;
                }
                break;
            case -934396624:
                if (str.equals("return")) {
                    b = 9;
                }
                break;
            case -915384400:
                if (str.equals("implements")) {
                    b = 10;
                }
                break;
            case -892481938:
                if (str.equals("static")) {
                    b = 11;
                }
                break;
            case -889473228:
                if (str.equals("switch")) {
                    b = 12;
                }
                break;
            case -874432947:
                if (str.equals("throws")) {
                    b = 13;
                }
                break;
            case -858802543:
                if (str.equals("typeof")) {
                    b = 14;
                }
                break;
            case -853259901:
                if (str.equals("finally")) {
                    b = 15;
                }
                break;
            case -807062458:
                if (str.equals("package")) {
                    b = 16;
                }
                break;
            case -608539730:
                if (str.equals("protected")) {
                    b = 17;
                }
                break;
            case -567202649:
                if (str.equals("continue")) {
                    b = 18;
                }
                break;
            case -314497661:
                if (str.equals(CacheControl.PRIVATE)) {
                    b = 19;
                }
                break;
            case 3211:
                if (str.equals("do")) {
                    b = 20;
                }
                break;
            case 3357:
                if (str.equals("if")) {
                    b = 21;
                }
                break;
            case 3365:
                if (str.equals("in")) {
                    b = 22;
                }
                break;
            case 101577:
                if (str.equals("for")) {
                    b = 23;
                }
                break;
            case 104431:
                if (str.equals("int")) {
                    b = 24;
                }
                break;
            case 107035:
                if (str.equals("let")) {
                    b = 25;
                }
                break;
            case 108960:
                if (str.equals("new")) {
                    b = 26;
                }
                break;
            case 115131:
                if (str.equals("try")) {
                    b = 27;
                }
                break;
            case 116519:
                if (str.equals("var")) {
                    b = 28;
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    b = 29;
                }
                break;
            case 3046192:
                if (str.equals("case")) {
                    b = 30;
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    b = 31;
                }
                break;
            case 3116345:
                if (str.equals("else")) {
                    b = 32;
                }
                break;
            case 3118337:
                if (str.equals("enum")) {
                    b = BuiltinOptions.ExpOptions;
                }
                break;
            case 3178851:
                if (str.equals("goto")) {
                    b = BuiltinOptions.TopKV2Options;
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    b = BuiltinOptions.SplitOptions;
                }
                break;
            case 3392903:
                if (str.equals(AbstractJsonLexerKt.NULL)) {
                    b = BuiltinOptions.LogSoftmaxOptions;
                }
                break;
            case 3559070:
                if (str.equals("this")) {
                    b = BuiltinOptions.CastOptions;
                }
                break;
            case 3569038:
                if (str.equals("true")) {
                    b = BuiltinOptions.DequantizeOptions;
                }
                break;
            case 3625364:
                if (str.equals("void")) {
                    b = BuiltinOptions.MaximumMinimumOptions;
                }
                break;
            case 3649734:
                if (str.equals("with")) {
                    b = BuiltinOptions.ArgMaxOptions;
                }
                break;
            case 64711720:
                if (str.equals(TypedValues.Custom.S_BOOLEAN)) {
                    b = BuiltinOptions.LessOptions;
                }
                break;
            case 94001407:
                if (str.equals("break")) {
                    b = 42;
                }
                break;
            case 94432955:
                if (str.equals("catch")) {
                    b = 43;
                }
                break;
            case 94742904:
                if (str.equals("class")) {
                    b = 44;
                }
                break;
            case 94844771:
                if (str.equals("const")) {
                    b = 45;
                }
                break;
            case 97196323:
                if (str.equals("false")) {
                    b = BuiltinOptions.LessEqualOptions;
                }
                break;
            case 97436022:
                if (str.equals("final")) {
                    b = BuiltinOptions.SelectOptions;
                }
                break;
            case 97526364:
                if (str.equals(TypedValues.Custom.S_FLOAT)) {
                    b = BuiltinOptions.SliceOptions;
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    b = BuiltinOptions.TransposeConvOptions;
                }
                break;
            case 109801339:
                if (str.equals("super")) {
                    b = 50;
                }
                break;
            case 110339814:
                if (str.equals("throw")) {
                    b = BuiltinOptions.TileOptions;
                }
                break;
            case 113101617:
                if (str.equals("while")) {
                    b = 52;
                }
                break;
            case 114974605:
                if (str.equals("yield")) {
                    b = 53;
                }
                break;
            case 502623545:
                if (str.equals("interface")) {
                    b = BuiltinOptions.NotEqualOptions;
                }
                break;
            case 547812385:
                if (str.equals("debugger")) {
                    b = BuiltinOptions.ShapeOptions;
                }
                break;
            case 902025516:
                if (str.equals("instanceof")) {
                    b = BuiltinOptions.PowOptions;
                }
                break;
            case 1052746378:
                if (str.equals("transient")) {
                    b = BuiltinOptions.ArgMinOptions;
                }
                break;
            case 1380938712:
                if (str.equals("function")) {
                    b = BuiltinOptions.FakeQuantOptions;
                }
                break;
            case 1544803905:
                if (str.equals(Bus.DEFAULT_IDENTIFIER)) {
                    b = BuiltinOptions.PackOptions;
                }
                break;
            case 1732898850:
                if (str.equals("abstract")) {
                    b = BuiltinOptions.LogicalOrOptions;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 16:
            case 17:
            case 19:
            case 24:
            case 29:
            case 31:
            case 33:
            case 34:
            case 35:
            case 41:
            case 44:
            case 47:
            case 48:
            case 49:
            case 50:
            case 54:
            case 57:
            case 60:
                i = 131;
                break;
            case 2:
                i = 31;
                break;
            case 9:
                i = 4;
                break;
            case 12:
                i = 118;
                break;
            case 14:
                i = 32;
                break;
            case 15:
                i = 129;
                break;
            case 18:
                i = 125;
                break;
            case 20:
                i = 122;
                break;
            case 21:
                i = 116;
                break;
            case 22:
                i = 52;
                break;
            case 23:
                i = 123;
                break;
            case 25:
                i = 157;
                break;
            case 26:
                i = 30;
                break;
            case 27:
                i = 84;
                break;
            case 28:
                i = 126;
                break;
            case 30:
                i = 119;
                break;
            case 32:
                i = 117;
                break;
            case 36:
                i = 42;
                break;
            case 37:
                i = 43;
                break;
            case 38:
                i = 45;
                break;
            case 39:
                i = 130;
                break;
            case 40:
                i = 127;
                break;
            case 42:
                i = 124;
                break;
            case 43:
                i = 128;
                break;
            case 45:
                i = 158;
                break;
            case 46:
                i = 44;
                break;
            case 51:
                i = 50;
                break;
            case 52:
                i = 121;
                break;
            case 53:
                i = 73;
                break;
            case 55:
                i = Token.DEBUGGER;
                break;
            case 56:
                break;
            case 58:
                i = 113;
                break;
            case 59:
                i = 120;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 0;
        }
        return i & 255;
    }

    private final String substring(int i, int i2) {
        String str = this.sourceString;
        if (str != null) {
            return str.substring(i, i2);
        }
        return new String(this.sourceBuffer, i, i2 - i);
    }

    private void ungetChar(int i) {
        int i2 = this.ungetCursor;
        if (i2 != 0 && this.ungetBuffer[i2 - 1] == 10) {
            Kit.codeBug();
        }
        int[] iArr = this.ungetBuffer;
        int i3 = this.ungetCursor;
        this.ungetCursor = i3 + 1;
        iArr[i3] = i;
        this.cursor--;
    }

    private void ungetCharIgnoreLineEnd(int i) {
        int[] iArr = this.ungetBuffer;
        int i2 = this.ungetCursor;
        this.ungetCursor = i2 + 1;
        iArr[i2] = i;
        this.cursor--;
    }

    private void ungetTemplateLiteralChar(int i) {
        ungetCharIgnoreLineEnd(i);
        StringBuilder sb = this.rawString;
        sb.setLength(sb.length() - 1);
    }

    final boolean eof() {
        return this.hitEOF;
    }

    final String getAndResetCurrentComment() {
        if (this.sourceString != null) {
            if (isMarkingComment()) {
                Kit.codeBug();
            }
            return this.sourceString.substring(this.tokenBeg, this.tokenEnd);
        }
        if (!isMarkingComment()) {
            Kit.codeBug();
        }
        StringBuilder sb = new StringBuilder(this.commentPrefix);
        sb.append(this.sourceBuffer, this.commentCursor, getTokenLength() - this.commentPrefix.length());
        this.commentCursor = -1;
        return sb.toString();
    }

    final BigInteger getBigInt() {
        return this.bigInt;
    }

    public Token.CommentType getCommentType() {
        return this.commentType;
    }

    public int getCursor() {
        return this.cursor;
    }

    int getFirstXMLToken() {
        this.xmlOpenTagsCount = 0;
        this.xmlIsAttribute = false;
        this.xmlIsTagContent = false;
        if (!canUngetChar()) {
            return -1;
        }
        ungetChar(60);
        return getNextXMLToken();
    }

    final String getLine() {
        int i;
        int i2 = this.sourceCursor;
        int i3 = this.lineEndChar;
        if (i3 >= 0) {
            i = i2 - 1;
            if (i3 == 10 && charAt(i2 - 2) == 13) {
                i = i2 - 2;
            }
        } else {
            int i4 = i2 - this.lineStart;
            while (true) {
                int iCharAt = charAt(this.lineStart + i4);
                if (iCharAt == -1 || ScriptRuntime.isJSLineTerminator(iCharAt)) {
                    break;
                }
                i4++;
            }
            i = this.lineStart + i4;
        }
        return substring(this.lineStart, i);
    }

    final int getLineno() {
        return this.lineno;
    }

    int getNextXMLToken() {
        int i;
        this.tokenBeg = this.cursor;
        this.stringBufferTop = 0;
        while (true) {
            int i2 = getChar();
            if (i2 == -1) {
                this.tokenEnd = this.cursor;
                break;
            }
            if (!this.xmlIsTagContent) {
                if (i2 == 60) {
                    addToString(i2);
                    int iPeekChar = peekChar();
                    if (iPeekChar == 33) {
                        addToString(getChar());
                        int iPeekChar2 = peekChar();
                        if (iPeekChar2 == 45) {
                            addToString(getChar());
                            int i3 = getChar();
                            if (i3 != 45) {
                                break;
                            }
                            addToString(i3);
                            if (!readXmlComment()) {
                                return -1;
                            }
                        } else if (iPeekChar2 == 91) {
                            addToString(getChar());
                            if (getChar() != 67 || getChar() != 68 || getChar() != 65 || getChar() != 84 || getChar() != 65 || getChar() != 91) {
                                break;
                            }
                            addToString(67);
                            addToString(68);
                            addToString(65);
                            addToString(84);
                            addToString(65);
                            addToString(91);
                            if (!readCDATA()) {
                                return -1;
                            }
                        } else if (!readEntity()) {
                            return -1;
                        }
                    } else {
                        if (iPeekChar == 47) {
                            addToString(getChar());
                            int i4 = this.xmlOpenTagsCount;
                            if (i4 == 0) {
                                break;
                            }
                            this.xmlIsTagContent = true;
                            i = i4 - 1;
                        } else if (iPeekChar != 63) {
                            this.xmlIsTagContent = true;
                            i = this.xmlOpenTagsCount + 1;
                        } else {
                            addToString(getChar());
                            if (!readPI()) {
                                return -1;
                            }
                        }
                        this.xmlOpenTagsCount = i;
                    }
                } else {
                    if (i2 == 123) {
                        ungetChar(i2);
                        this.string = getStringFromBuffer();
                        return 149;
                    }
                    addToString(i2);
                }
            } else {
                if (i2 == 9 || i2 == 10 || i2 == 13 || i2 == 32) {
                    addToString(i2);
                } else if (i2 == 34 || i2 == 39) {
                    addToString(i2);
                    if (!readQuotedString(i2)) {
                        return -1;
                    }
                } else if (i2 == 47) {
                    addToString(i2);
                    if (peekChar() == 62) {
                        addToString(getChar());
                        this.xmlIsTagContent = false;
                        this.xmlOpenTagsCount--;
                    }
                } else {
                    if (i2 == 123) {
                        ungetChar(i2);
                        this.string = getStringFromBuffer();
                        return 149;
                    }
                    addToString(i2);
                    if (i2 != 61) {
                        if (i2 == 62) {
                            this.xmlIsTagContent = false;
                        }
                        this.xmlIsAttribute = false;
                    } else {
                        this.xmlIsAttribute = true;
                    }
                }
                if (!this.xmlIsTagContent && this.xmlOpenTagsCount == 0) {
                    this.string = getStringFromBuffer();
                    return 152;
                }
            }
        }
        this.stringBufferTop = 0;
        this.string = null;
        this.parser.addError("msg.XML.bad.form");
        return -1;
    }

    final double getNumber() {
        return this.number;
    }

    final int getOffset() {
        int i = this.sourceCursor - this.lineStart;
        return this.lineEndChar >= 0 ? i - 1 : i;
    }

    final char getQuoteChar() {
        return (char) this.quoteChar;
    }

    String getRawString() {
        return this.rawString.length() == 0 ? "" : this.rawString.toString();
    }

    final String getSourceString() {
        return this.sourceString;
    }

    final String getString() {
        return this.string;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0263  */
    /* JADX WARN: Code duplicated, block: B:385:0x044a  */
    /* JADX WARN: Code duplicated, block: B:561:0x0695  */
    /* JADX WARN: Code duplicated, block: B:564:0x069e  */
    /* JADX WARN: Code duplicated, block: B:566:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:570:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:572:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:578:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:608:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x024d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:176:0x0260 -> B:169:0x0246). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    final int getToken() {
        /*
            Method dump skipped, instruction units count: 1806
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: external.sdk.pendo.io.mozilla.javascript.TokenStream.getToken():int");
    }

    public int getTokenBeg() {
        return this.tokenBeg;
    }

    public int getTokenEnd() {
        return this.tokenEnd;
    }

    public int getTokenLength() {
        return this.tokenEnd - this.tokenBeg;
    }

    final boolean isNumericBinary() {
        return this.isBinary;
    }

    final boolean isNumericHex() {
        return this.isHex;
    }

    final boolean isNumericOctal() {
        return this.isOctal;
    }

    final boolean isNumericOldOctal() {
        return this.isOldOctal;
    }

    boolean isXMLAttribute() {
        return this.xmlIsAttribute;
    }

    String readAndClearRegExpFlags() {
        String str = this.regExpFlags;
        this.regExpFlags = null;
        return str;
    }

    void readRegExp(int i) {
        int i2;
        int i3 = this.tokenBeg;
        this.stringBufferTop = 0;
        if (i == 103) {
            addToString(61);
        } else {
            if (i != 24) {
                Kit.codeBug();
            }
            if (peekChar() == 42) {
                this.tokenEnd = this.cursor - 1;
                this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
                this.parser.reportError("msg.unterminated.re.lit");
                return;
            }
        }
        boolean z = false;
        while (true) {
            i2 = getChar();
            if (i2 == 47 && !z) {
                int i4 = this.stringBufferTop;
                while (true) {
                    if (matchChar(103)) {
                        addToString(103);
                    } else {
                        int i5 = 105;
                        if (!matchChar(105)) {
                            i5 = 109;
                            if (!matchChar(109)) {
                                i5 = 115;
                                if (!matchChar(115)) {
                                    i5 = 121;
                                    if (!matchChar(121)) {
                                        break;
                                    }
                                }
                            }
                        }
                        addToString(i5);
                    }
                }
                this.tokenEnd = i3 + this.stringBufferTop + 2;
                if (isAlpha(peekChar())) {
                    this.parser.reportError("msg.invalid.re.flag", String.valueOf(Character.toChars(peekChar())));
                }
                this.string = new String(this.stringBuffer, 0, i4);
                this.regExpFlags = new String(this.stringBuffer, i4, this.stringBufferTop - i4);
                return;
            }
            if (i2 == 10 || i2 == -1) {
                break;
            }
            if (i2 == 92) {
                addToString(i2);
                i2 = getChar();
                if (i2 == 10 || i2 == -1) {
                    ungetChar(i2);
                    this.tokenEnd = this.cursor - 1;
                    this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
                    this.parser.reportError("msg.unterminated.re.lit");
                    return;
                }
            } else if (i2 == 91) {
                z = true;
            } else if (i2 == 93) {
                z = false;
            }
            addToString(i2);
        }
        ungetChar(i2);
        this.tokenEnd = this.cursor - 1;
        this.string = new String(this.stringBuffer, 0, this.stringBufferTop);
        this.parser.reportError("msg.unterminated.re.lit");
    }

    int readTemplateLiteral(boolean z) {
        this.rawString.setLength(0);
        this.stringBufferTop = 0;
        boolean z2 = false;
        while (true) {
            int templateLiteralChar = getTemplateLiteralChar();
            if (templateLiteralChar == -1) {
                this.string = z2 ? null : getStringFromBuffer();
                this.tokenEnd = this.cursor - 1;
                this.parser.reportError("msg.unexpected.eof");
                return -1;
            }
            if (templateLiteralChar != 36) {
                if (templateLiteralChar == 92) {
                    templateLiteralChar = getTemplateLiteralChar();
                    if (templateLiteralChar == 10) {
                        continue;
                    } else if (templateLiteralChar == 98) {
                        templateLiteralChar = 8;
                    } else if (templateLiteralChar == 102) {
                        templateLiteralChar = 12;
                    } else if (templateLiteralChar == 110) {
                        templateLiteralChar = 10;
                    } else if (templateLiteralChar == 114) {
                        templateLiteralChar = 13;
                    } else if (templateLiteralChar == 120) {
                        int i = 0;
                        int iXDigitToInt = 0;
                        while (true) {
                            if (i >= 2) {
                                templateLiteralChar = iXDigitToInt;
                            } else if (peekTemplateLiteralChar() == 96) {
                                templateLiteralChar = -1;
                            } else {
                                iXDigitToInt = Kit.xDigitToInt(getTemplateLiteralChar(), iXDigitToInt);
                                i++;
                            }
                        }
                        if (templateLiteralChar < 0) {
                            if (!z) {
                                this.parser.reportError("msg.syntax");
                                return -1;
                            }
                            z2 = true;
                        }
                    } else if (templateLiteralChar != 8232 && templateLiteralChar != 8233) {
                        switch (templateLiteralChar) {
                            case 48:
                                int iPeekTemplateLiteralChar = peekTemplateLiteralChar();
                                if (iPeekTemplateLiteralChar >= 48 && iPeekTemplateLiteralChar <= 57) {
                                    if (!z) {
                                        this.parser.reportError("msg.syntax");
                                        return -1;
                                    }
                                    z2 = true;
                                } else {
                                    templateLiteralChar = 0;
                                }
                                break;
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
                                if (!z) {
                                    this.parser.reportError("msg.syntax");
                                    return -1;
                                }
                                z2 = true;
                                break;
                            default:
                                switch (templateLiteralChar) {
                                    case 116:
                                        templateLiteralChar = 9;
                                        break;
                                    case 117:
                                        if (!matchTemplateLiteralChar(123)) {
                                            int i2 = 0;
                                            int iXDigitToInt2 = 0;
                                            while (true) {
                                                if (i2 >= 4) {
                                                    templateLiteralChar = iXDigitToInt2;
                                                } else if (peekTemplateLiteralChar() == 96) {
                                                    templateLiteralChar = -1;
                                                } else {
                                                    iXDigitToInt2 = Kit.xDigitToInt(getTemplateLiteralChar(), iXDigitToInt2);
                                                    i2++;
                                                }
                                            }
                                            if (templateLiteralChar < 0) {
                                                if (!z) {
                                                    this.parser.reportError("msg.syntax");
                                                    return -1;
                                                }
                                                z2 = true;
                                            }
                                        } else {
                                            templateLiteralChar = 0;
                                            while (true) {
                                                if (peekTemplateLiteralChar() == 96) {
                                                    templateLiteralChar = -1;
                                                } else {
                                                    int templateLiteralChar2 = getTemplateLiteralChar();
                                                    if (templateLiteralChar2 == -1) {
                                                        this.parser.reportError("msg.syntax");
                                                        return -1;
                                                    }
                                                    if (templateLiteralChar2 != 125) {
                                                        templateLiteralChar = Kit.xDigitToInt(templateLiteralChar2, templateLiteralChar);
                                                    }
                                                }
                                            }
                                            if (templateLiteralChar < 0 || templateLiteralChar > 1114111) {
                                                if (!z) {
                                                    this.parser.reportError("msg.syntax");
                                                    return -1;
                                                }
                                                z2 = true;
                                            } else if (templateLiteralChar > 65535) {
                                                addToString(Character.highSurrogate(templateLiteralChar));
                                                templateLiteralChar = Character.lowSurrogate(templateLiteralChar);
                                            }
                                        }
                                        break;
                                    case 118:
                                        templateLiteralChar = 11;
                                        break;
                                    default:
                                        break;
                                }
                                break;
                        }
                    }
                } else if (templateLiteralChar == 96) {
                    StringBuilder sb = this.rawString;
                    sb.setLength(sb.length() - 1);
                    this.string = z2 ? null : getStringFromBuffer();
                    return 170;
                }
            } else if (matchTemplateLiteralChar(123)) {
                StringBuilder sb2 = this.rawString;
                sb2.setLength(sb2.length() - 2);
                this.string = z2 ? null : getStringFromBuffer();
                this.tokenEnd = this.cursor - 1;
                return Token.TEMPLATE_LITERAL_SUBST;
            }
            addToString(templateLiteralChar);
        }
    }

    String tokenToString(int i) {
        return "";
    }

    private int getChar(boolean z) {
        return getChar(z, false);
    }

    private int getCharIgnoreLineEnd(boolean z) {
        return getChar(z, true);
    }

    private static boolean isDigit(int i, int i2) {
        if (i == 10 && isDigit(i2)) {
            return true;
        }
        if (i == 16 && isHexDigit(i2)) {
            return true;
        }
        if (i == 8 && isOctalDigit(i2)) {
            return true;
        }
        return i == 2 && isDualDigit(i2);
    }

    private void markCommentStart(String str) {
        if (!this.parser.compilerEnv.isRecordingComments() || this.sourceReader == null) {
            return;
        }
        this.commentPrefix = str;
        this.commentCursor = this.sourceCursor - 1;
    }

    final String getLine(int i, int[] iArr) {
        int i2 = (this.cursor + this.ungetCursor) - i;
        int i3 = this.sourceCursor;
        if (i2 > i3) {
            return null;
        }
        int i4 = 0;
        int i5 = 0;
        while (i2 > 0) {
            int iCharAt = charAt(i3 - 1);
            if (ScriptRuntime.isJSLineTerminator(iCharAt)) {
                if (iCharAt == 10 && charAt(i3 - 2) == 13) {
                    i2--;
                    i3--;
                }
                i4++;
                i5 = i3 - 1;
            }
            i2--;
            i3--;
        }
        int i6 = 0;
        while (true) {
            if (i3 <= 0) {
                i3 = 0;
                break;
            }
            if (ScriptRuntime.isJSLineTerminator(charAt(i3 - 1))) {
                break;
            }
            i3--;
            i6++;
        }
        iArr[0] = (this.lineno - i4) + (this.lineEndChar >= 0 ? 1 : 0);
        iArr[1] = i6;
        return i4 == 0 ? getLine() : substring(i3, i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r0 != 13) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (external.sdk.pendo.io.mozilla.javascript.ScriptRuntime.isJSLineTerminator(r0) != false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getChar(boolean r7, boolean r8) {
        /*
            r6 = this;
            int r0 = r6.ungetCursor
            r1 = 1
            if (r0 == 0) goto L12
            int r7 = r6.cursor
            int r7 = r7 + r1
            r6.cursor = r7
            int[] r7 = r6.ungetBuffer
            int r0 = r0 - r1
            r6.ungetCursor = r0
            r6 = r7[r0]
            return r6
        L12:
            java.lang.String r0 = r6.sourceString
            int r2 = r6.sourceCursor
            r3 = -1
            if (r0 == 0) goto L33
            int r4 = r6.sourceEnd
            if (r2 != r4) goto L20
            r6.hitEOF = r1
            return r3
        L20:
            int r4 = r6.cursor
            int r4 = r4 + r1
            r6.cursor = r4
            int r0 = r0.codePointAt(r2)
            int r2 = r6.sourceCursor
            int r4 = java.lang.Character.charCount(r0)
            int r2 = r2 + r4
            r6.sourceCursor = r2
            goto L4f
        L33:
            int r0 = r6.sourceEnd
            if (r2 != r0) goto L40
            boolean r0 = r6.fillSourceBuffer()
            if (r0 != 0) goto L40
            r6.hitEOF = r1
            return r3
        L40:
            int r0 = r6.cursor
            int r0 = r0 + r1
            r6.cursor = r0
            char[] r0 = r6.sourceBuffer
            int r2 = r6.sourceCursor
            int r4 = r2 + 1
            r6.sourceCursor = r4
            char r0 = r0[r2]
        L4f:
            r2 = 13
            r4 = 10
            if (r8 != 0) goto L6c
            int r5 = r6.lineEndChar
            if (r5 < 0) goto L6c
            if (r5 != r2) goto L60
            if (r0 != r4) goto L60
            r6.lineEndChar = r4
            goto L12
        L60:
            r6.lineEndChar = r3
            int r3 = r6.sourceCursor
            int r3 = r3 - r1
            r6.lineStart = r3
            int r3 = r6.lineno
            int r3 = r3 + r1
            r6.lineno = r3
        L6c:
            r3 = 127(0x7f, float:1.78E-43)
            if (r0 > r3) goto L75
            if (r0 == r4) goto L8a
            if (r0 != r2) goto L8d
            goto L8a
        L75:
            r2 = 65279(0xfeff, float:9.1475E-41)
            if (r0 != r2) goto L7b
            goto L8d
        L7b:
            if (r7 == 0) goto L84
            boolean r2 = isJSFormatChar(r0)
            if (r2 == 0) goto L84
            goto L12
        L84:
            boolean r7 = external.sdk.pendo.io.mozilla.javascript.ScriptRuntime.isJSLineTerminator(r0)
            if (r7 == 0) goto L8d
        L8a:
            r6.lineEndChar = r0
            return r4
        L8d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: external.sdk.pendo.io.mozilla.javascript.TokenStream.getChar(boolean, boolean):int");
    }
}
