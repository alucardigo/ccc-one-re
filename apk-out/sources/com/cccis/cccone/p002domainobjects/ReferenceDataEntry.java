package com.cccis.cccone.p002domainobjects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public final class ReferenceDataEntry<T> implements Serializable {
    private static final long serialVersionUID = -92345257472053L;
    public final ArrayList<T> items = new ArrayList<>();
    public Date modifiedDateTime;
    public ReferenceDataType type;
}
