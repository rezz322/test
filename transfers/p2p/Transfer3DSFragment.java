package com.fuib.android.spot.presentation.tab.transfers.p2p;

import Ib.C8463c;
import N7.q0;
import N7.u0;
import QQ.AcsData;
import QQ.r;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C14433G;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.db.entities.P2PAcsResult;
import com.fuib.android.spot.data.db.entities.payments.PaymentAttributes;
import com.fuib.android.spot.data.util.AcsResult;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.LollipopFixedWebView;
import com.fuib.android.spot.presentation.tab.transfers.p2p.Transfer3DSFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import j8.H;
import java.io.IOException;
import kd.C21406M;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;

/* compiled from: Transfer3DSFragment.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000256B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0005R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001b0\u001a0\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010)\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LQQ/r;", "", "<init>", "()V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "D2", "()Z", "Y0", "o3", "Lcom/fuib/android/spot/presentation/common/widget/LollipopFixedWebView;", "D", "Lcom/fuib/android/spot/presentation/common/widget/LollipopFixedWebView;", "view3DS", "Landroidx/lifecycle/G;", "Lkotlin/Pair;", "", "E", "Landroidx/lifecycle/G;", "_3dsCallback", "H", "Z", "isCanceledConfirmed", "L", "isNotify3dsInProgress", "Landroidx/lifecycle/LiveData;", "LIb/c;", "Ljava/lang/Void;", "M", "Landroidx/lifecycle/LiveData;", "notify3dsData", "Landroidx/lifecycle/H;", "Q", "Landroidx/lifecycle/H;", "notify3dsObserver", "Lkd/M;", "V", "Lkotlin/properties/ReadOnlyProperty;", "i3", "()Lkd/M;", "contentBinding", "W", "WebAppInterface", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransfer3DSFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transfer3DSFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n76#2:190\n1#3:191\n*S KotlinDebug\n*F\n+ 1 Transfer3DSFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment\n*L\n53#1:190\n*E\n"})
/* loaded from: classes3.dex */
public final class Transfer3DSFragment extends BackdropFragment<r> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public LollipopFixedWebView view3DS;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C14433G<Pair<Boolean, String>> _3dsCallback;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public boolean isCanceledConfirmed;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public boolean isNotify3dsInProgress;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<Void>> notify3dsData;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<Void>> notify3dsObserver = new InterfaceC14434H() { // from class: QQ.n
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            Transfer3DSFragment.j3(this.f46221a, (C8463c) obj);
        }
    };

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21406M.class));

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132266X = {Reflection.property1(new PropertyReference1Impl(Transfer3DSFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransfer3dsBinding;", 0))};

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: Y, reason: collision with root package name */
    @NotNull
    public static final String f132267Y = "WebView3DS";

    /* compiled from: Transfer3DSFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B#\b\u0000\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment$WebAppInterface;", "", "Landroidx/lifecycle/G;", "Lkotlin/Pair;", "", "", "callback", "<init>", "(Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment;Landroidx/lifecycle/G;)V", "success", RemoteMessageConst.DATA, "", "acsResult", "(ZLjava/lang/String;)V", "a", "Landroidx/lifecycle/G;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class WebAppInterface {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public final C14433G<Pair<Boolean, String>> callback;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Transfer3DSFragment f132276b;

        public WebAppInterface(@NotNull Transfer3DSFragment transfer3DSFragment, C14433G<Pair<Boolean, String>> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f132276b = transfer3DSFragment;
            this.callback = callback;
        }

        @JavascriptInterface
        public final void acsResult(boolean success, @NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Companion companion = Transfer3DSFragment.INSTANCE;
            companion.a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("acsResult: ");
            sb2.append(data);
            H.k(companion.a(), "JSInterface called back: success: " + success + ", acsResult: " + data, null, 4, null);
            this.callback.postValue(TuplesKt.to(Boolean.valueOf(success), data));
        }
    }

    /* compiled from: Transfer3DSFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment;", "b", "()Lcom/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment;", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.p2p.Transfer3DSFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return Transfer3DSFragment.f132267Y;
        }

        @NotNull
        public final Transfer3DSFragment b() {
            return new Transfer3DSFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: Transfer3DSFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment$b", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/ConsoleMessage;", "cm", "", "onConsoleMessage", "(Landroid/webkit/ConsoleMessage;)Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage cm2) {
            Intrinsics.checkNotNullParameter(cm2, "cm");
            H.e(Transfer3DSFragment.INSTANCE.a(), "onConsoleMessage: " + cm2.message() + " -- From line " + cm2.lineNumber() + " of " + cm2.sourceId(), null, 4, null);
            return true;
        }
    }

    /* compiled from: Transfer3DSFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/p2p/Transfer3DSFragment$c", "Landroid/webkit/WebViewClient;", "Landroid/webkit/WebView;", "webView", "", RemoteMessageConst.Notification.URL, "", "onPageFinished", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends WebViewClient {
        public c() {
        }

        public static final void b(Transfer3DSFragment transfer3DSFragment) {
            View view;
            View viewFindViewById;
            if (!transfer3DSFragment.isResumed() || transfer3DSFragment.isNotify3dsInProgress || (view = transfer3DSFragment.getView()) == null || (viewFindViewById = view.findViewById(q0.progress_general)) == null) {
                return;
            }
            viewFindViewById.setVisibility(4);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String url) {
            View viewFindViewById;
            Intrinsics.checkNotNullParameter(webView, "webView");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(webView, url);
            View view = Transfer3DSFragment.this.getView();
            if (view == null || (viewFindViewById = view.findViewById(q0.progress_general)) == null) {
                return;
            }
            final Transfer3DSFragment transfer3DSFragment = Transfer3DSFragment.this;
            viewFindViewById.postDelayed(new Runnable() { // from class: QQ.p
                @Override // java.lang.Runnable
                public final void run() {
                    Transfer3DSFragment.c.b(transfer3DSFragment);
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit h3(Transfer3DSFragment transfer3DSFragment, boolean z11) {
        if (z11) {
            ((r) transfer3DSFragment.H1()).J();
            transfer3DSFragment.o3();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j3(Transfer3DSFragment transfer3DSFragment, C8463c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transfer3DSFragment.isNotify3dsInProgress = it.d();
        transfer3DSFragment.i3().f159565c.setVisibility(v.k(Boolean.valueOf(transfer3DSFragment.isNotify3dsInProgress), 0, 1, null));
        if (it.f()) {
            ((r) transfer3DSFragment.H1()).L();
        } else if (it.c()) {
            a.f1(transfer3DSFragment, it.f22009b, Integer.valueOf(it.f22011d), null, 4, null);
            transfer3DSFragment.o3();
        }
    }

    public static final boolean k3(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if ((action != 0 && action != 1) || view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [QQ.a, T] */
    public static final void l3(Transfer3DSFragment transfer3DSFragment, Ref.ObjectRef objectRef, PaymentDescriptor paymentDescriptor) throws IOException {
        PaymentAttributes attributes;
        ?? data;
        if (paymentDescriptor == null || (attributes = paymentDescriptor.getAttributes()) == null) {
            return;
        }
        Resources resources = transfer3DSFragment.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        String language = ((r) transfer3DSFragment.H1()).A().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        QQ.b bVarA = new QQ.c(resources, attributes, language).a();
        if (bVarA == null || (data = bVarA.getData()) == 0) {
            return;
        }
        H.k(f132267Y, data.getHtml(), null, 4, null);
        objectRef.element = data;
        LollipopFixedWebView lollipopFixedWebView = transfer3DSFragment.view3DS;
        if (lollipopFixedWebView != null) {
            lollipopFixedWebView.loadDataWithBaseURL(null, data.getHtml(), "text/html", "utf-8", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m3(final Transfer3DSFragment transfer3DSFragment, Ref.ObjectRef objectRef, Pair pair) {
        H.k(f132267Y, "3DS result dispatched to the observer", null, 4, null);
        r rVar = (r) transfer3DSFragment.H1();
        Intrinsics.checkNotNull(pair);
        final AcsResult acsResultI = rVar.I(pair);
        AcsData acsData = (AcsData) objectRef.element;
        Boolean boolValueOf = acsData != null ? Boolean.valueOf(acsData.getIsResponseImmediate()) : null;
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (!acsResultI.getIsSuccess()) {
                P2PAcsResult data = acsResultI.getData();
                transfer3DSFragment.w1(data != null ? data.getError() : null);
                transfer3DSFragment.o3();
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: QQ.o
                @Override // java.lang.Runnable
                public final void run() {
                    Transfer3DSFragment.n3(this.f46222a, acsResultI);
                }
            });
            return;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            if (boolValueOf != null) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        LiveData<C8463c<Void>> liveData = transfer3DSFragment.notify3dsData;
        if (liveData != null) {
            liveData.removeObserver(transfer3DSFragment.notify3dsObserver);
        }
        LiveData<C8463c<Void>> liveDataF = ((r) transfer3DSFragment.H1()).F(acsResultI.getData());
        liveDataF.observe(transfer3DSFragment.D1(), transfer3DSFragment.notify3dsObserver);
        transfer3DSFragment.notify3dsData = liveDataF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n3(Transfer3DSFragment transfer3DSFragment, AcsResult acsResult) {
        ((r) transfer3DSFragment.H1()).H(acsResult);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public boolean D2() {
        return false;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<r> I1() {
        return r.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        if (!this.isCanceledConfirmed) {
            C15987s.o(C15987s.f131562a, getActivity(), Integer.valueOf(u0.cancel_payment_flow_msg), Integer.valueOf(u0._368_operation_cancel_dialog_body), null, null, 0, 0, false, new Function1() { // from class: QQ.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Transfer3DSFragment.h3(this.f46216a, ((Boolean) obj).booleanValue());
                }
            }, 248, null);
        }
        return !this.isCanceledConfirmed;
    }

    @NotNull
    public C21406M i3() {
        return (C21406M) this.contentBinding.getValue(this, f132266X[0]);
    }

    public final void o3() {
        this.isCanceledConfirmed = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._3dsCallback = new C14433G<>();
        m2();
        i3().f159565c.setVisibility(0);
        LollipopFixedWebView lollipopFixedWebView = (LollipopFixedWebView) view.findViewById(q0._three_ds);
        this.view3DS = lollipopFixedWebView;
        C14433G<Pair<Boolean, String>> c14433g = null;
        if (lollipopFixedWebView != null) {
            lollipopFixedWebView.getSettings().setJavaScriptEnabled(true);
            lollipopFixedWebView.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/52.0.2743.116 Safari/537.36");
            lollipopFixedWebView.getSettings().setBuiltInZoomControls(true);
            lollipopFixedWebView.getSettings().setDisplayZoomControls(false);
            lollipopFixedWebView.getSettings().setDomStorageEnabled(true);
            lollipopFixedWebView.setWebChromeClient(new b());
            lollipopFixedWebView.setWebViewClient(new c());
            C14433G<Pair<Boolean, String>> c14433g2 = this._3dsCallback;
            if (c14433g2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_3dsCallback");
                c14433g2 = null;
            }
            lollipopFixedWebView.addJavascriptInterface(new WebAppInterface(this, c14433g2), "Android");
            lollipopFixedWebView.setFocusableInTouchMode(true);
            lollipopFixedWebView.requestFocus(130);
            lollipopFixedWebView.setOnTouchListener(new View.OnTouchListener() { // from class: QQ.k
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return Transfer3DSFragment.k3(view2, motionEvent);
                }
            });
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((r) H1()).M().observe(D1(), new InterfaceC14434H() { // from class: QQ.l
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) throws IOException {
                Transfer3DSFragment.l3(this.f46217a, objectRef, (PaymentDescriptor) obj);
            }
        });
        C14433G<Pair<Boolean, String>> c14433g3 = this._3dsCallback;
        if (c14433g3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_3dsCallback");
        } else {
            c14433g = c14433g3;
        }
        c14433g.observe(D1(), new InterfaceC14434H() { // from class: QQ.m
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                Transfer3DSFragment.m3(this.f46219a, objectRef, (Pair) obj);
            }
        });
    }
}