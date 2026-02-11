package com.fuib.android.spot.presentation.tab.notifications.multioffer;

import android.text.style.URLSpan;
import android.view.View;
import j8.H;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NuxeoURLSpan.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/NuxeoURLSpan;", "Landroid/text/style/URLSpan;", "", "uid", "Lkotlin/Function1;", "", "Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/NuxeoDocLinkCallback;", "docLinkCallback", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "widget", "onClick", "(Landroid/view/View;)V", "a", "Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function1;", "getDocLinkCallback", "()Lkotlin/jvm/functions/Function1;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NuxeoURLSpan extends URLSpan {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String uid;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> docLinkCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NuxeoURLSpan(@NotNull String uid, @NotNull Function1<? super String, Unit> docLinkCallback) {
        super("");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(docLinkCallback, "docLinkCallback");
        this.uid = uid;
        this.docLinkCallback = docLinkCallback;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(@NotNull View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        H.h("NuxeoURLSpan", "onClick: " + this.uid, null, 4, null);
        this.docLinkCallback.invoke(this.uid);
    }
}