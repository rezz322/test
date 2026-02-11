package com.fuib.android.spot.presentation.tab.transfers.currencyExchange;

import Ib.C8463c;
import N7.n0;
import N7.u0;
import PQ.A;
import PQ.F;
import PQ.LimitPresentationData;
import PQ.RatePresentationData;
import Wk.l;
import YQ.t;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.InterfaceC14434H;
import cY.C15529b;
import com.fuib.android.spot.core_ui.ext.e;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.U;
import com.fuib.android.spot.presentation.common.widget.AmountInputView;
import com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kb.C21390a;
import kd.C21435i;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import lY.C22177c;
import org.jetbrains.annotations.NotNull;
import ub.C28029a;

/* compiled from: CurrencyCalculatorFragment.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J!\u0010\u0015\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001aJ\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0014¢\u0006\u0004\b$\u0010%J!\u0010)\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010H\u001a\u00020C8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010Q¨\u0006W"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LPQ/A;", "<init>", "()V", "LPQ/M;", RemoteMessageConst.DATA, "", "i4", "(LPQ/M;)V", "a4", "g4", "T3", "b4", "O3", "B3", "C3", "Landroid/widget/TextView;", "inputView", "", "text", "I3", "(Landroid/widget/TextView;Ljava/lang/String;)V", "", "enabled", "N3", "(Z)V", "Landroid/view/View;", "v", "hasFocus", "darkDivider", "K3", "(Landroid/view/View;ZZ)V", "toCollapse", "M3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "", "state", "m1", "(I)V", "Y0", "()Z", "G1", "()Landroid/view/View;", "D", "Z", "isHardcodedLimit", "LlY/c;", "E", "LlY/c;", "amountFormatter", "LAP/a;", "H", "LAP/a;", "currencyFormatter", "L", "Ljava/lang/String;", "localDecimalSeparator", "Lkd/i;", "M", "Lkotlin/properties/ReadOnlyProperty;", "A3", "()Lkd/i;", "contentBinding", "Landroidx/lifecycle/H;", "LIb/c;", "Lub/a;", "Q", "Landroidx/lifecycle/H;", "dataObserver", "Lkotlin/Function1;", "V", "Lkotlin/jvm/functions/Function1;", "buyTextChangedListener", "W", "sellTextChangedListener", "X", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurrencyCalculatorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurrencyCalculatorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n76#2:376\n257#3,2:377\n257#3,2:379\n257#3,2:381\n257#3,2:383\n257#3,2:385\n1#4:387\n*S KotlinDebug\n*F\n+ 1 CurrencyCalculatorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment\n*L\n32#1:376\n66#1:377,2\n50#1:379,2\n54#1:381,2\n58#1:383,2\n62#1:385,2\n*E\n"})
/* loaded from: classes3.dex */
public final class CurrencyCalculatorFragment extends BackdropFragment<A> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public boolean isHardcodedLimit;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C22177c amountFormatter;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AP.a currencyFormatter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String localDecimalSeparator;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<C28029a>> dataObserver;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> buyTextChangedListener;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> sellTextChangedListener;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132250Y = {Reflection.property1(new PropertyReference1Impl(CurrencyCalculatorFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentCurrencyCalculatorBinding;", 0))};

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CurrencyCalculatorFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencyCalculatorFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CurrencyCalculatorFragment a() {
            return new CurrencyCalculatorFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: CurrencyCalculatorFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[F.values().length];
            try {
                iArr[F.SELL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[F.BUY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: CurrencyCalculatorFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132259a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132259a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132259a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC14434H) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f132259a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public CurrencyCalculatorFragment() {
        C22177c c22177c = new C22177c();
        this.amountFormatter = c22177c;
        this.currencyFormatter = new AP.a();
        this.localDecimalSeparator = c22177c.b();
        this.contentBinding = l2(Reflection.getOrCreateKotlinClass(C21435i.class));
        this.dataObserver = new InterfaceC14434H() { // from class: PQ.t
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CurrencyCalculatorFragment.y3(this.f44196a, (C8463c) obj);
            }
        };
        this.buyTextChangedListener = new Function1() { // from class: PQ.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.x3(this.f44197a, (String) obj);
            }
        };
        this.sellTextChangedListener = new Function1() { // from class: PQ.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.J3(this.f44198a, (String) obj);
            }
        };
    }

    public static final void D3(CurrencyCalculatorFragment currencyCalculatorFragment, LimitPresentationData limitPresentationData) {
        int i11 = n0.default_main_text_color;
        if (limitPresentationData != null) {
            if (limitPresentationData.getIsExceeded()) {
                i11 = n0.colorAccent;
            }
            Context context = currencyCalculatorFragment.getContext();
            if (context != null) {
                currencyCalculatorFragment.A3().f159975B.setTextColor(X1.a.getColor(context, i11));
            }
            currencyCalculatorFragment.A3().f159975B.setVisibility(0);
            currencyCalculatorFragment.A3().f159975B.setText(currencyCalculatorFragment.isHardcodedLimit ? currencyCalculatorFragment.getString(l._260_1_ce_calc_limit) : currencyCalculatorFragment.getString(u0._260_ce_calc_limit, new C22177c().a(limitPresentationData.getLimit())));
        } else {
            currencyCalculatorFragment.A3().f159975B.setVisibility(8);
        }
        currencyCalculatorFragment.i4(limitPresentationData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void E3(CurrencyCalculatorFragment currencyCalculatorFragment, View view) {
        int i11;
        currencyCalculatorFragment.h1();
        LimitPresentationData value = ((A) currencyCalculatorFragment.H1()).L().getValue();
        if (value == null || !value.getIsExceeded()) {
            if (((A) currencyCalculatorFragment.H1()).d0(currencyCalculatorFragment.getArguments())) {
                return;
            }
            currencyCalculatorFragment.K2();
            return;
        }
        int i12 = b.$EnumSwitchMapping$0[value.getPeerTypeToHighLight().ordinal()];
        if (i12 == 1) {
            i11 = u0._405_ce_calc_sale_overlimit_error_body;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = u0._278_ce_calc_overlimit_error_body;
        }
        com.fuib.android.spot.presentation.common.fragment.a.q1(currencyCalculatorFragment, currencyCalculatorFragment.getString(i11), null, false, null, null, 30, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F3(CurrencyCalculatorFragment currencyCalculatorFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((A) currencyCalculatorFragment.H1()).H();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void G3(CurrencyCalculatorFragment currencyCalculatorFragment, View view) {
        ((A) currencyCalculatorFragment.H1()).b0();
    }

    public static final void H3(CurrencyCalculatorFragment currencyCalculatorFragment, RatePresentationData ratePresentationData) {
        String strC;
        AppCompatTextView appCompatTextView = currencyCalculatorFragment.A3().f159976C;
        if (ratePresentationData == null || (strC = currencyCalculatorFragment.currencyFormatter.c(ratePresentationData.getBase(), ratePresentationData.getSell(), ratePresentationData.getBuy(), ratePresentationData.getSellToBuyRate())) == null) {
            strC = "";
        }
        appCompatTextView.setText(strC);
    }

    public static final Unit J3(CurrencyCalculatorFragment currencyCalculatorFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        currencyCalculatorFragment.I3(currencyCalculatorFragment.A3().f159998v, it);
        currencyCalculatorFragment.C3();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void L3(CurrencyCalculatorFragment currencyCalculatorFragment, View view, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        currencyCalculatorFragment.K3(view, z11, z12);
    }

    private final void M3(boolean toCollapse) {
        if (toCollapse) {
            A3().f159990n.Q0();
        } else {
            A3().f159990n.S0();
        }
    }

    private final void N3(boolean enabled) {
        A3().f160002z.setVisibility(enabled ? 0 : 8);
        if (enabled) {
            A3().f159979c.setVisibility(8);
        }
    }

    public static final void P3(final CurrencyCalculatorFragment currencyCalculatorFragment, View view) {
        currencyCalculatorFragment.A3().f159981e.requestFocus();
        view.postDelayed(new Runnable() { // from class: PQ.m
            @Override // java.lang.Runnable
            public final void run() {
                CurrencyCalculatorFragment.Q3(this.f44189a);
            }
        }, 100L);
    }

    public static final void Q3(CurrencyCalculatorFragment currencyCalculatorFragment) {
        AmountInputView buyAmountInput = currencyCalculatorFragment.A3().f159981e;
        Intrinsics.checkNotNullExpressionValue(buyAmountInput, "buyAmountInput");
        currencyCalculatorFragment.x1(buyAmountInput);
    }

    public static final void R3(CurrencyCalculatorFragment currencyCalculatorFragment, View view, boolean z11) {
        View buyDivider = currencyCalculatorFragment.A3().f159983g;
        Intrinsics.checkNotNullExpressionValue(buyDivider, "buyDivider");
        currencyCalculatorFragment.K3(buyDivider, z11, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void S3(com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment r5, java.lang.Long r6) {
        /*
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159981e
            long r0 = r0.getAmount()
            if (r6 != 0) goto Ld
            goto L15
        Ld:
            long r2 = r6.longValue()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L4c
        L15:
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159981e
            r1 = 0
            r0.setOnTextChangedListener(r1)
            if (r6 == 0) goto L2d
            long r0 = r6.longValue()
            lY.c r6 = r5.amountFormatter
            java.lang.String r6 = r6.h(r0)
            if (r6 != 0) goto L2f
        L2d:
            java.lang.String r6 = ""
        L2f:
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159981e
            r0.setText(r6)
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159981e
            r5.I3(r0, r6)
            kd.i r6 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r6 = r6.f159981e
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r5.buyTextChangedListener
            r6.setOnTextChangedListener(r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment.S3(com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment, java.lang.Long):void");
    }

    public static final Unit U3(CurrencyCalculatorFragment currencyCalculatorFragment, C21390a c21390a) {
        currencyCalculatorFragment.isHardcodedLimit = Intrinsics.areEqual(c21390a, C21390a.INSTANCE.t());
        currencyCalculatorFragment.A3().f159999w.setText(c21390a != null ? c21390a.w() : null);
        return Unit.INSTANCE;
    }

    public static final Unit V3(CurrencyCalculatorFragment currencyCalculatorFragment, C21390a c21390a) {
        currencyCalculatorFragment.A3().f159982f.setText(c21390a != null ? c21390a.w() : null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit W3(final CurrencyCalculatorFragment currencyCalculatorFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        a aVarA = a.INSTANCE.a(((A) currencyCalculatorFragment.H1()).P());
        aVarA.t1(new Function1() { // from class: PQ.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.X3(this.f44191a, (C21390a) obj);
            }
        });
        aVarA.h1(currencyCalculatorFragment.getChildFragmentManager(), currencyCalculatorFragment.getTag());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit X3(CurrencyCalculatorFragment currencyCalculatorFragment, C21390a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (A.Z((A) currencyCalculatorFragment.H1(), null, it, 1, null)) {
            ((A) currencyCalculatorFragment.H1()).c0(it);
        } else {
            com.fuib.android.spot.presentation.common.fragment.a.q1(currencyCalculatorFragment, currencyCalculatorFragment.getString(u0._283_ce_calc_pairrate_error_body), null, false, null, null, 30, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Y3(final CurrencyCalculatorFragment currencyCalculatorFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        a aVarA = a.INSTANCE.a(((A) currencyCalculatorFragment.H1()).O());
        aVarA.t1(new Function1() { // from class: PQ.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.Z3(this.f44192a, (C21390a) obj);
            }
        });
        aVarA.h1(currencyCalculatorFragment.getChildFragmentManager(), currencyCalculatorFragment.getTag());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Z3(CurrencyCalculatorFragment currencyCalculatorFragment, C21390a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (A.Z((A) currencyCalculatorFragment.H1(), it, null, 2, null)) {
            ((A) currencyCalculatorFragment.H1()).a0(it);
        } else {
            com.fuib.android.spot.presentation.common.fragment.a.q1(currencyCalculatorFragment, currencyCalculatorFragment.getString(u0._283_ce_calc_pairrate_error_body), null, false, null, null, 30, null);
        }
        return Unit.INSTANCE;
    }

    public static final void c4(final CurrencyCalculatorFragment currencyCalculatorFragment, View view) {
        currencyCalculatorFragment.A3().f159998v.requestFocus();
        view.postDelayed(new Runnable() { // from class: PQ.n
            @Override // java.lang.Runnable
            public final void run() {
                CurrencyCalculatorFragment.d4(this.f44190a);
            }
        }, 100L);
    }

    public static final void d4(CurrencyCalculatorFragment currencyCalculatorFragment) {
        AmountInputView sellAmountInput = currencyCalculatorFragment.A3().f159998v;
        Intrinsics.checkNotNullExpressionValue(sellAmountInput, "sellAmountInput");
        currencyCalculatorFragment.x1(sellAmountInput);
    }

    public static final void e4(CurrencyCalculatorFragment currencyCalculatorFragment, View view, boolean z11) {
        View sellDivider = currencyCalculatorFragment.A3().f160000x;
        Intrinsics.checkNotNullExpressionValue(sellDivider, "sellDivider");
        L3(currencyCalculatorFragment, sellDivider, z11, false, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void f4(com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment r5, java.lang.Long r6) {
        /*
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159998v
            long r0 = r0.getAmount()
            if (r6 != 0) goto Ld
            goto L15
        Ld:
            long r2 = r6.longValue()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L4c
        L15:
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159998v
            r1 = 0
            r0.setOnTextChangedListener(r1)
            if (r6 == 0) goto L2d
            long r0 = r6.longValue()
            lY.c r6 = r5.amountFormatter
            java.lang.String r6 = r6.h(r0)
            if (r6 != 0) goto L2f
        L2d:
            java.lang.String r6 = ""
        L2f:
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159998v
            r0.setText(r6)
            kd.i r0 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r0 = r0.f159998v
            r5.I3(r0, r6)
            kd.i r6 = r5.A3()
            com.fuib.android.spot.presentation.common.widget.AmountInputView r6 = r6.f159998v
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r5.sellTextChangedListener
            r6.setOnTextChangedListener(r5)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment.f4(com.fuib.android.spot.presentation.tab.transfers.currencyExchange.CurrencyCalculatorFragment, java.lang.Long):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h4(CurrencyCalculatorFragment currencyCalculatorFragment, View view) {
        ((A) currencyCalculatorFragment.H1()).j0();
    }

    public static final void j4(Ref.IntRef intRef, int i11, Ref.IntRef intRef2) {
        intRef.element = i11;
        intRef2.element = i11;
    }

    public static final Unit x3(CurrencyCalculatorFragment currencyCalculatorFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        currencyCalculatorFragment.I3(currencyCalculatorFragment.A3().f159981e, it);
        currencyCalculatorFragment.B3();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y3(final CurrencyCalculatorFragment currencyCalculatorFragment, C8463c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.d()) {
            currencyCalculatorFragment.N3(true);
        }
        if (it.e()) {
            currencyCalculatorFragment.A3().f159993q.setVisibility(v.j(Boolean.valueOf(!it.f()), 8));
            currencyCalculatorFragment.A3().f159992p.setVisibility(v.j(Boolean.valueOf(it.f()), 8));
            currencyCalculatorFragment.A3().f159979c.setVisibility(v.j(Boolean.valueOf(!it.f()), 8));
            currencyCalculatorFragment.N3(false);
        }
        if (it.f()) {
            AP.a aVar = currencyCalculatorFragment.currencyFormatter;
            C21390a.Companion companion = C21390a.INSTANCE;
            Pair<String, String> pairD = aVar.d(companion.v(), companion.t(), (C28029a) it.f22010c);
            if (pairD != null) {
                AppCompatTextView currencyRateUsd = currencyCalculatorFragment.A3().f159989m;
                Intrinsics.checkNotNullExpressionValue(currencyRateUsd, "currencyRateUsd");
                currencyRateUsd.setVisibility(0);
                currencyCalculatorFragment.A3().f159989m.setText(currencyCalculatorFragment.getString(u0.rates_usd, System.getProperty("line.separator") + ((Object) pairD.getFirst()), pairD.getSecond()));
            }
            Pair<String, String> pairD2 = currencyCalculatorFragment.currencyFormatter.d(companion.j(), companion.t(), (C28029a) it.f22010c);
            if (pairD2 != null) {
                AppCompatTextView currencyRateEuro = currencyCalculatorFragment.A3().f159986j;
                Intrinsics.checkNotNullExpressionValue(currencyRateEuro, "currencyRateEuro");
                currencyRateEuro.setVisibility(0);
                currencyCalculatorFragment.A3().f159986j.setText(currencyCalculatorFragment.getString(u0.rates_eur, System.getProperty("line.separator") + ((Object) pairD2.getFirst()), pairD2.getSecond()));
            }
            Pair<String, String> pairD3 = currencyCalculatorFragment.currencyFormatter.d(companion.k(), companion.t(), (C28029a) it.f22010c);
            if (pairD3 != null) {
                AppCompatTextView currencyRateGbp = currencyCalculatorFragment.A3().f159987k;
                Intrinsics.checkNotNullExpressionValue(currencyRateGbp, "currencyRateGbp");
                currencyRateGbp.setVisibility(0);
                currencyCalculatorFragment.A3().f159987k.setText(currencyCalculatorFragment.getString(u0.rates_gbp, System.getProperty("line.separator") + ((Object) pairD3.getFirst()), pairD3.getSecond()));
            }
            Pair<String, String> pairD4 = currencyCalculatorFragment.currencyFormatter.d(companion.p(), companion.t(), (C28029a) it.f22010c);
            if (pairD4 != null) {
                AppCompatTextView currencyRatePln = currencyCalculatorFragment.A3().f159988l;
                Intrinsics.checkNotNullExpressionValue(currencyRatePln, "currencyRatePln");
                currencyRatePln.setVisibility(0);
                currencyCalculatorFragment.A3().f159988l.setText(currencyCalculatorFragment.getString(u0.rates_pln, System.getProperty("line.separator") + ((Object) pairD4.getFirst()), pairD4.getSecond()));
            }
            ((A) currencyCalculatorFragment.H1()).S().observe(currencyCalculatorFragment.getViewLifecycleOwner(), new c(new Function1() { // from class: PQ.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CurrencyCalculatorFragment.z3(this.f44180a, (Boolean) obj);
                }
            }));
        }
    }

    public static final Unit z3(CurrencyCalculatorFragment currencyCalculatorFragment, Boolean bool) {
        LinearLayout currencyDepositExchange = currencyCalculatorFragment.A3().f159985i;
        Intrinsics.checkNotNullExpressionValue(currencyDepositExchange, "currencyDepositExchange");
        currencyDepositExchange.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    @NotNull
    public C21435i A3() {
        return (C21435i) this.contentBinding.getValue(this, f132250Y[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B3() {
        A3().f159981e.setOnTextChangedListener(null);
        ((A) H1()).g0(Long.valueOf(A3().f159981e.getAmount()));
        A3().f159981e.setOnTextChangedListener(this.buyTextChangedListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C3() {
        A3().f159998v.setOnTextChangedListener(null);
        ((A) H1()).i0(Long.valueOf(A3().f159998v.getAmount()));
        A3().f159998v.setOnTextChangedListener(this.sellTextChangedListener);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return A3().f159990n.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<A> I1() {
        return A.class;
    }

    public final void I3(TextView inputView, String text) {
        if (inputView != null) {
            inputView.setHint(getString(u0.transfers_amount_input_hint_short));
        }
        if (text.length() != 0 || inputView == null) {
            return;
        }
        inputView.setHint(getString(u0.transfers_amount_input_hint_full, this.localDecimalSeparator));
    }

    public final void K3(View v11, boolean hasFocus, boolean darkDivider) {
        Context context = getContext();
        if (context != null) {
            ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) U.INSTANCE.i(context, hasFocus ? 2.0f : 1.0f);
            v11.setLayoutParams(layoutParams2);
            v11.setBackgroundColor(X1.a.getColor(context, hasFocus ? n0.default_main_text_color : darkDivider ? C15529b.palette_stas_vertiy_grey_30 : n0.divider_color));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        V0();
        ((A) H1()).e0();
        super.M1();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O3() {
        A3().f159995s.setOnClickListener(new View.OnClickListener() { // from class: PQ.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurrencyCalculatorFragment.P3(this.f44185a, view);
            }
        });
        A3().f159981e.setHint(getString(u0.transfers_amount_input_hint_full, this.localDecimalSeparator));
        A3().f159981e.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: PQ.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                CurrencyCalculatorFragment.R3(this.f44186a, view, z11);
            }
        });
        A3().f159981e.setOnTextChangedListener(this.buyTextChangedListener);
        ((A) H1()).J().observe(D1(), new InterfaceC14434H() { // from class: PQ.k
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CurrencyCalculatorFragment.S3(this.f44187a, (Long) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T3() {
        ((A) H1()).R().observe(D1(), new c(new Function1() { // from class: PQ.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.U3(this.f44181a, (C21390a) obj);
            }
        }));
        ((A) H1()).K().observe(D1(), new c(new Function1() { // from class: PQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.V3(this.f44182a, (C21390a) obj);
            }
        }));
        if (!t.INSTANCE.a(getArguments())) {
            A3().f159999w.setOnClickListener(null);
            A3().f159982f.setOnClickListener(null);
            A3().f159999w.setCompoundDrawables(null, null, null, null);
            A3().f159982f.setCompoundDrawables(null, null, null, null);
            return;
        }
        TextView sellCurrency = A3().f159999w;
        Intrinsics.checkNotNullExpressionValue(sellCurrency, "sellCurrency");
        e.b(sellCurrency, new Function1() { // from class: PQ.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.W3(this.f44183a, (View) obj);
            }
        });
        TextView buyCurrency = A3().f159982f;
        Intrinsics.checkNotNullExpressionValue(buyCurrency, "buyCurrency");
        e.b(buyCurrency, new Function1() { // from class: PQ.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.Y3(this.f44184a, (View) obj);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        return false;
    }

    public final void a4() {
        b4();
        O3();
        T3();
        g4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b4() {
        A3().f159996t.setOnClickListener(new View.OnClickListener() { // from class: PQ.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurrencyCalculatorFragment.c4(this.f44200a, view);
            }
        });
        A3().f159998v.setHint(getString(u0.transfers_amount_input_hint_full, this.localDecimalSeparator));
        A3().f159998v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: PQ.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z11) {
                CurrencyCalculatorFragment.e4(this.f44178a, view, z11);
            }
        });
        A3().f159998v.setOnTextChangedListener(this.sellTextChangedListener);
        ((A) H1()).Q().observe(D1(), new InterfaceC14434H() { // from class: PQ.c
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CurrencyCalculatorFragment.f4(this.f44179a, (Long) obj);
            }
        });
    }

    public final void g4() {
        A3().f159980d.setOnClickListener(new View.OnClickListener() { // from class: PQ.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurrencyCalculatorFragment.h4(this.f44199a, view);
            }
        });
    }

    public final void i4(LimitPresentationData data) {
        Context context;
        int i11 = n0.default_main_text_color;
        int i12 = n0.colorAccent;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i11;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = i11;
        if (data != null && data.getIsExceeded()) {
            F peerTypeToHighLight = data.getPeerTypeToHighLight();
            F f11 = F.SELL;
            intRef.element = peerTypeToHighLight == f11 ? i11 : i12;
            if (data.getPeerTypeToHighLight() == f11) {
                i11 = i12;
            }
            intRef2.element = i11;
        } else {
            j4(intRef, i11, intRef2);
        }
        View view = getView();
        if (view == null || (context = view.getContext()) == null) {
            return;
        }
        A3().f159981e.setTextColor(X1.a.getColor(context, intRef.element));
        A3().f159998v.setTextColor(X1.a.getColor(context, intRef2.element));
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            M3(true);
        } else {
            M3(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getString(u0._257_ce_calc_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        ((A) H1()).T(getArguments());
        ((A) H1()).N().observe(D1(), this.dataObserver);
        ((A) H1()).M().observe(D1(), new InterfaceC14434H() { // from class: PQ.a
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CurrencyCalculatorFragment.H3(this.f44177a, (RatePresentationData) obj);
            }
        });
        ((A) H1()).L().observe(D1(), new InterfaceC14434H() { // from class: PQ.l
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                CurrencyCalculatorFragment.D3(this.f44188a, (LimitPresentationData) obj);
            }
        });
        ((A) H1()).H();
        a4();
        A3().f159990n.setProceedEnabled(true);
        A3().f159990n.setOnClickListener(new View.OnClickListener() { // from class: PQ.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CurrencyCalculatorFragment.E3(this.f44193a, view2);
            }
        });
        TextView btnRetry = A3().f159979c;
        Intrinsics.checkNotNullExpressionValue(btnRetry, "btnRetry");
        e.b(btnRetry, new Function1() { // from class: PQ.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CurrencyCalculatorFragment.F3(this.f44194a, (View) obj);
            }
        });
        A3().f159997u.setOnClickListener(new View.OnClickListener() { // from class: PQ.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CurrencyCalculatorFragment.G3(this.f44195a, view2);
            }
        });
    }
}