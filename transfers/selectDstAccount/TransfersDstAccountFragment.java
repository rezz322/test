package com.fuib.android.spot.presentation.tab.transfers.selectDstAccount;

import Ib.C8463c;
import N7.q0;
import N7.s0;
import N7.u0;
import OQ.Suggestions;
import OQ.k;
import TQ.h;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.widget.payments.AccountDstInput;
import com.fuib.android.spot.presentation.tab.transfers.selectDstAccount.TransfersDstAccountFragment;
import gR.C18756E;
import iQ.InterfaceC19963m;
import java.lang.ref.WeakReference;
import kd.C21409P;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import v8.C28342b;
import zP.FormDescriptor;

/* compiled from: TransfersDstAccountFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 C2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u000609R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001b\u0010B\u001a\u00020=8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006F"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LTQ/h;", "<init>", "()V", "LOQ/i;", "suggestions", "", "i3", "(LOQ/i;)V", "LOQ/h;", "state", "h3", "(LOQ/h;)V", "LiQ/m;", "item", "e3", "(LiQ/m;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "M1", "O1", "LzP/n;", "l1", "()LzP/n;", "Lcom/fuib/android/spot/presentation/common/widget/h;", "D", "Lcom/fuib/android/spot/presentation/common/widget/h;", "getCardPromptHelper", "()Lcom/fuib/android/spot/presentation/common/widget/h;", "setCardPromptHelper", "(Lcom/fuib/android/spot/presentation/common/widget/h;)V", "cardPromptHelper", "Lv8/b;", "E", "Lv8/b;", "getIbanParser", "()Lv8/b;", "setIbanParser", "(Lv8/b;)V", "ibanParser", "LOQ/d;", "H", "LOQ/d;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", "L", "Landroidx/recyclerview/widget/RecyclerView;", "destinationsList", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment$b;", "M", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment$b;", "accWidgetDelegate", "Lkd/P;", "Q", "Lkotlin/properties/ReadOnlyProperty;", "d3", "()Lkd/P;", "contentBinding", "V", "b", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransfersDstAccountFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransfersDstAccountFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,178:1\n76#2:179\n*S KotlinDebug\n*F\n+ 1 TransfersDstAccountFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment\n*L\n43#1:179\n*E\n"})
/* loaded from: classes3.dex */
public final class TransfersDstAccountFragment extends BackdropFragment<h> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public com.fuib.android.spot.presentation.common.widget.h cardPromptHelper;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C28342b ibanParser;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public OQ.d adapter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public RecyclerView destinationsList;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final b accWidgetDelegate = new b();

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21409P.class));

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132320W = {Reflection.property1(new PropertyReference1Impl(TransfersDstAccountFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferDstAccountBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: TransfersDstAccountFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment;", "", "LAUNCHED_FROM_SCREEN_ACTIVITY_KEY", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectDstAccount.TransfersDstAccountFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TransfersDstAccountFragment a() {
            return new TransfersDstAccountFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransfersDstAccountFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment$b;", "LOQ/k;", "Landroid/widget/LinearLayout;", "Lcom/fuib/android/spot/presentation/common/widget/payments/AccountDstInput;", "<init>", "(Lcom/fuib/android/spot/presentation/tab/transfers/selectDstAccount/TransfersDstAccountFragment;)V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)V", "", "c", "()I", "", "b", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends k<LinearLayout, AccountDstInput> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit m(TransfersDstAccountFragment transfersDstAccountFragment, C18756E it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ((h) transfersDstAccountFragment.H1()).J(it);
            return Unit.INSTANCE;
        }

        public static final Unit n(TransfersDstAccountFragment transfersDstAccountFragment) {
            a.q1(transfersDstAccountFragment, transfersDstAccountFragment.getString(u0.transfers_input_dst_iban_error), 4000L, false, null, null, 28, null);
            return Unit.INSTANCE;
        }

        public static final Unit o(TransfersDstAccountFragment transfersDstAccountFragment) {
            a.q1(transfersDstAccountFragment, transfersDstAccountFragment.getString(u0.transfers_input_dst_acc_error), 4000L, false, null, null, 28, null);
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // OQ.j
        public void a(@NotNull View view) {
            AccountDstInput accountDstInputD;
            Intrinsics.checkNotNullParameter(view, "view");
            AccountDstInput accountDstInput = (AccountDstInput) view.findViewById(q0.layout_acc_input);
            if (accountDstInput != null) {
                g(new WeakReference(accountDstInput));
            }
            OQ.d dVar = null;
            LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
            if (linearLayout != null) {
                h(new WeakReference(linearLayout));
            }
            LinearLayout linearLayoutE = e();
            if (!(linearLayoutE instanceof ViewGroup)) {
                linearLayoutE = null;
            }
            AccountDstInput accountDstInputD2 = d();
            f(linearLayoutE, accountDstInputD2 != null ? Integer.valueOf(accountDstInputD2.getId()) : null);
            AccountDstInput accountDstInputD3 = d();
            if (accountDstInputD3 != null) {
                final TransfersDstAccountFragment transfersDstAccountFragment = TransfersDstAccountFragment.this;
                accountDstInputD3.setConsumerDelegate(new Function1() { // from class: TQ.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TransfersDstAccountFragment.b.m(transfersDstAccountFragment, (C18756E) obj);
                    }
                });
            }
            AccountDstInput accountDstInputD4 = d();
            if (accountDstInputD4 != null) {
                final TransfersDstAccountFragment transfersDstAccountFragment2 = TransfersDstAccountFragment.this;
                accountDstInputD4.setErrorDelegate(new Function0() { // from class: TQ.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransfersDstAccountFragment.b.n(transfersDstAccountFragment2);
                    }
                });
            }
            AccountDstInput accountDstInputD5 = d();
            if (accountDstInputD5 != null) {
                final TransfersDstAccountFragment transfersDstAccountFragment3 = TransfersDstAccountFragment.this;
                accountDstInputD5.setWrongPaymentPurposeDelegate(new Function0() { // from class: TQ.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransfersDstAccountFragment.b.o(transfersDstAccountFragment3);
                    }
                });
            }
            C18756E c18756eK = ((h) TransfersDstAccountFragment.this.H1()).K();
            if (c18756eK != null && c18756eK.i() && (accountDstInputD = d()) != null) {
                accountDstInputD.setData(c18756eK);
            }
            OQ.d dVar2 = TransfersDstAccountFragment.this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            if (dVar2.getData().a().isEmpty()) {
                OQ.d dVar3 = TransfersDstAccountFragment.this.adapter;
                if (dVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    dVar = dVar3;
                }
                if (dVar.getData().getIsSelectionAvailable()) {
                    i(TransfersDstAccountFragment.this.getActivity());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // OQ.j
        public boolean b() {
            return ((h) TransfersDstAccountFragment.this.H1()).M();
        }

        @Override // OQ.j
        public int c() {
            return s0.item_dst_account_input;
        }
    }

    /* compiled from: TransfersDstAccountFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OQ.h.values().length];
            try {
                iArr[OQ.h.AVAILABLE_EXIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OQ.h.AVAILABLE_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OQ.h.NOT_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: TransfersDstAccountFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<OQ.h, Unit> {
        public d(Object obj) {
            super(1, obj, TransfersDstAccountFragment.class, "setSelectableSuggestionsState", "setSelectableSuggestionsState(Lcom/fuib/android/spot/presentation/tab/transfers/SelectionSuggestionsState;)V", 0);
        }

        public final void a(OQ.h p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((TransfersDstAccountFragment) this.receiver).h3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OQ.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e3(InterfaceC19963m item) {
        if (item.a()) {
            ((h) H1()).P(item);
            return;
        }
        InterfaceC19963m.a aVarC = item.C();
        Integer numValueOf = aVarC != null ? Integer.valueOf(aVarC.getMsgId()) : null;
        if (numValueOf != null) {
            a.q1(this, getResources().getString(numValueOf.intValue()), null, false, null, null, 30, null);
        }
    }

    public static final Unit f3(TransfersDstAccountFragment transfersDstAccountFragment, InterfaceC19963m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transfersDstAccountFragment.e3(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g3(TransfersDstAccountFragment transfersDstAccountFragment, C8463c c8463c) {
        Suggestions suggestions;
        if (c8463c == null || (suggestions = (Suggestions) c8463c.f22010c) == null || !c8463c.e()) {
            return;
        }
        transfersDstAccountFragment.i3(suggestions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h3(OQ.h state) {
        int i11 = c.$EnumSwitchMapping$0[state.ordinal()];
        int i12 = 8;
        if (i11 != 1) {
            if (i11 == 2) {
                i12 = 0;
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        d3().f159639e.setText(getString(u0.transfers_internal_to_summary));
        d3().f159636b.setVisibility(i12);
        d3().f159637c.setVisibility(i12);
    }

    private final void i3(Suggestions suggestions) {
        OQ.d dVar = this.adapter;
        OQ.d dVar2 = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dVar = null;
        }
        dVar.T(suggestions);
        OQ.d dVar3 = this.adapter;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dVar3 = null;
        }
        dVar3.n();
        I2();
        OQ.d dVar4 = this.adapter;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            dVar2 = dVar4;
        }
        dVar2.n();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void G2() {
        b1().i(FormDescriptor.MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<h> I1() {
        return h.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    @NotNull
    public C21409P d3() {
        return (C21409P) this.contentBinding.getValue(this, f132320W[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        FragmentActivity activity;
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("LAUNCHED_FROM_SCREEN_ACTIVITY_KEY") && (activity = getActivity()) != null) {
            activity.finish();
        }
        return super.l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        RecyclerView.u recycledViewPool;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OQ.d(contextRequireContext, new Function1() { // from class: TQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransfersDstAccountFragment.f3(this.f52456a, (InterfaceC19963m) obj);
            }
        }, OQ.a.Extended, this.accWidgetDelegate, new d(this));
        ((h) H1()).Q().observe(D1(), new InterfaceC14434H() { // from class: TQ.b
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstAccountFragment.g3(this.f52457a, (C8463c) obj);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(q0.list_destinations);
        this.destinationsList = recyclerView;
        OQ.d dVar = null;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            OQ.d dVar2 = this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            recycledViewPool.m(dVar2.getWIDGET_ITEM_VIEW_TYPE(), 2);
        }
        RecyclerView recyclerView2 = this.destinationsList;
        if (recyclerView2 != null) {
            OQ.d dVar3 = this.adapter;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                dVar = dVar3;
            }
            recyclerView2.setAdapter(dVar);
        }
        S2(true, getString(u0.cancel_payment_flow_msg), getString(u0._368_operation_cancel_dialog_body));
        R2(((h) H1()).z(getContext()));
    }
}