package com.cccis.cccone.views.workFile;

import android.text.InputFilter;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.cccis.framework.core.common.tools.FilterCharacterSets;
import com.cccis.framework.ui.android.InputFilters;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileInputFilters.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"createLicensePlateInputFilters", "", "Landroid/text/InputFilter;", "()[Landroid/text/InputFilter;", "createPhotoLabelInputFilters", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileInputFiltersKt {
    public static final InputFilter[] createLicensePlateInputFilters() {
        return new InputFilter[]{new InputFilters.EmojiFilter(), new InputFilters.InvalidCharacters(FilterCharacterSets.ATTACHMENT_INVALID_CHARACTER_SET), new InputFilter.AllCaps(), new InputFilter.LengthFilter(10)};
    }

    public static final InputFilter[] createPhotoLabelInputFilters() {
        return new InputFilter[]{new InputFilters.EmojiFilter(), new InputFilters.InvalidCharacters(FilterCharacterSets.PHOTO_EDITOR_INVALID_CHARACTER_SET + MaskFormatter.MaskEntities.DigitMask), new InputFilter.LengthFilter(50)};
    }
}
