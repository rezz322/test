package com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading;

import Ib.C8463c;
import N7.p0;
import N7.u0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.ext.e;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.TransferPreLoaderFragment;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import j8.H;
import kd.C21412T;
import kd.X0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: TransferPreLoaderFragment.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001bR$\u0010#\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010-\u001a\u00020(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/a;", "<init>", "()V", "LIb/c;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/a$a$a;", "res", "", "n3", "(LIb/c;)V", "j3", "c3", "m3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "eventId", "e3", "(Ljava/lang/String;)V", "shortLinkId", "f3", "id", "d3", "Landroidx/lifecycle/LiveData;", "D", "Landroidx/lifecycle/LiveData;", RemoteMessageConst.DATA, "Landroidx/lifecycle/H;", "E", "Landroidx/lifecycle/H;", "observer", "Lkd/T;", "H", "Lkotlin/properties/ReadOnlyProperty;", "g3", "()Lkd/T;", "contentBinding", "Lkd/X0;", "L", "Lkd/X0;", "_contentErrorGroupBinding", "h3", "()Lkd/X0;", "contentErrorGroupBinding", "M", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransferPreLoaderFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferPreLoaderFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n76#2:138\n1#3:139\n*S KotlinDebug\n*F\n+ 1 TransferPreLoaderFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment\n*L\n37#1:138\n*E\n"})
/* loaded from: classes3.dex */
public final class TransferPreLoaderFragment extends BackdropFragment<a> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<a.Companion.EnumC4061a>> data;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<a.Companion.EnumC4061a>> observer = new InterfaceC14434H() { // from class: bR.a
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferPreLoaderFragment.i3(this.f79601a, (C8463c) obj);
        }
    };

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21412T.class));

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public X0 _contentErrorGroupBinding;

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132381Q = {Reflection.property1(new PropertyReference1Impl(TransferPreLoaderFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferPreLoaderBinding;", 0))};

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TransferPreLoaderFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferPreLoading/TransferPreLoaderFragment;", "", "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferPreLoading.TransferPreLoaderFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TransferPreLoaderFragment a() {
            return new TransferPreLoaderFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransferPreLoaderFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.Companion.EnumC4061a.values().length];
            try {
                iArr[a.Companion.EnumC4061a.OWN_CARD_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void c3() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("argument_push_message_id") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("argument_deeplink_short_link_id") : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString("dynamic_action_id") : null;
        if (string != null) {
            e3(string);
            return;
        }
        if (string2 != null) {
            f3(string2);
            return;
        }
        if (string3 != null) {
            d3(string3);
            return;
        }
        H.c("TransferPreLoaderFragment", "event id and shortLinkId is null, did you forget to store it to bundle?", null, 4, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i3(TransferPreLoaderFragment transferPreLoaderFragment, C8463c res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.d()) {
            transferPreLoaderFragment.g3().f159719c.f159846d.setVisibility(0);
            transferPreLoaderFragment.h3().f159759d.setVisibility(8);
        }
        if (res.f()) {
            FragmentActivity activity = transferPreLoaderFragment.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
            ((a) transferPreLoaderFragment.H1()).S();
        }
        if (res.c()) {
            transferPreLoaderFragment.g3().f159719c.f159846d.setVisibility(8);
            com.fuib.android.spot.presentation.common.fragment.a.q1(transferPreLoaderFragment, res.f22009b, null, false, null, null, 30, null);
            transferPreLoaderFragment.n3(res);
        }
    }

    private final void j3() {
        TextView btnClose = h3().f159757b;
        Intrinsics.checkNotNullExpressionValue(btnClose, "btnClose");
        e.b(btnClose, new Function1() { // from class: bR.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferPreLoaderFragment.k3(this.f79602a, (View) obj);
            }
        });
        TextView btnRetry = h3().f159758c;
        Intrinsics.checkNotNullExpressionValue(btnRetry, "btnRetry");
        e.b(btnRetry, new Function1() { // from class: bR.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferPreLoaderFragment.l3(this.f79603a, (View) obj);
            }
        });
    }

    public static final Unit k3(TransferPreLoaderFragment transferPreLoaderFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = transferPreLoaderFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static final Unit l3(TransferPreLoaderFragment transferPreLoaderFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferPreLoaderFragment.c3();
        return Unit.INSTANCE;
    }

    private final void m3() {
        w2().f159829f.setVisibility(L1() ? 8 : 0);
    }

    private final void n3(C8463c<a.Companion.EnumC4061a> res) {
        a.Companion.EnumC4061a enumC4061a = res.f22010c;
        if ((enumC4061a == null ? -1 : b.$EnumSwitchMapping$0[enumC4061a.ordinal()]) != 1) {
            h3().f159759d.setVisibility(0);
            return;
        }
        g3().f159718b.setVisibility(0);
        g3().f159720d.setImageResource(p0.ic_operation_not_available);
        g3().f159722f.setText(getString(u0._128_ninja_data_not_found_title));
        g3().f159721e.setText(getString(u0._129_ninja_data_not_found_message));
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<a> I1() {
        return a.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d3(String id2) {
        String string;
        LiveData<C8463c<a.Companion.EnumC4061a>> liveData = this.data;
        if (liveData != null) {
            liveData.removeObserver(this.observer);
        }
        a aVar = (a) H1();
        Bundle arguments = getArguments();
        String str = null;
        if (arguments != null && (string = arguments.getString("msg_sub_type")) != null && string.length() != 0) {
            str = string;
        }
        LiveData<C8463c<a.Companion.EnumC4061a>> liveDataK = aVar.K(id2, str);
        this.data = liveDataK;
        if (liveDataK != null) {
            liveDataK.observe(D1(), this.observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e3(String eventId) {
        LiveData<C8463c<a.Companion.EnumC4061a>> liveData = this.data;
        if (liveData != null) {
            liveData.removeObserver(this.observer);
        }
        LiveData<C8463c<a.Companion.EnumC4061a>> liveDataM = ((a) H1()).M(eventId);
        this.data = liveDataM;
        if (liveDataM != null) {
            liveDataM.observe(D1(), this.observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f3(String shortLinkId) {
        LiveData<C8463c<a.Companion.EnumC4061a>> liveData = this.data;
        if (liveData != null) {
            liveData.removeObserver(this.observer);
        }
        LiveData<C8463c<a.Companion.EnumC4061a>> liveDataL = ((a) H1()).L(shortLinkId);
        this.data = liveDataL;
        if (liveDataL != null) {
            liveDataL.observe(D1(), this.observer);
        }
    }

    @NotNull
    public C21412T g3() {
        return (C21412T) this.contentBinding.getValue(this, f132381Q[0]);
    }

    public final X0 h3() {
        X0 x02 = this._contentErrorGroupBinding;
        if (x02 != null) {
            return x02;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("argument_push_message_id")) != null) {
            ((a) H1()).R(string);
        }
        this._contentErrorGroupBinding = null;
        super.onDestroyView();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._contentErrorGroupBinding = X0.b(g3().a());
        m3();
        j3();
        c3();
    }
}