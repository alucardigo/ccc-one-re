package com.cccis.cccone.p002domainobjects;

import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public class WorkfileDocument {
    public Date createdDateTime;
    public String document;
    public final WorkfileDocumentType documentType;
    public Date modifiedDateTime;

    public WorkfileDocument(String str, WorkfileDocumentType workfileDocumentType) {
        this.document = str;
        this.documentType = workfileDocumentType;
    }
}
