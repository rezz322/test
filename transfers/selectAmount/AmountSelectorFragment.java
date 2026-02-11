package com.fuib.android.spot.presentation.tab.transfers.selectAmount;

import N7.n0;
import N7.u0;
import RQ.ViewPolicy;
import RQ.d;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import cY.C15529b;
import com.fuib.android.spot.core_transport.EnumC15715n;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.AmountInputView;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.transfers.selectAmount.AmountLimitsValidator;
import com.fuib.android.spot.presentation.tab.transfers.selectAmount.AmountSelectorFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import j8.H;
import kb.C21390a;
import kd.C21407N;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import lY.C22177c;
import org.jetbrains.annotations.NotNull;
import zP.FormDescriptor;

/* compiled from: AmountSelectorFragment.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u0019\u0010%\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b3\u00104R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010I\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010\u0019\"\u0004\bH\u0010\rR\u001b\u0010O\u001a\u00020J8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010U\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0016¨\u0006X"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/a;", "<init>", "()V", "", "y3", "s3", "q3", "z3", "", "toCollapse", "o3", "(Z)V", "isOutOfAmount", "isOutOfTopLimit", "isOutOfBottomLimit", "C3", "(ZZZ)V", "", RemoteMessageConst.MessageBody.MSG, "D3", "(Ljava/lang/String;)V", "i3", "m3", "()Z", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "G2", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onStop", "M1", "O1", "onPause", "LzP/n;", "l1", "()LzP/n;", "", "state", "m1", "(I)V", "G1", "()Landroid/view/View;", "LRQ/d;", "D", "LRQ/d;", "j3", "()LRQ/d;", "setChoreograph", "(LRQ/d;)V", "choreograph", "LRQ/q;", "E", "LRQ/q;", "l3", "()LRQ/q;", "p3", "(LRQ/q;)V", "viewPolicy", "H", "Z", "getNeedToSetAmount", "setNeedToSetAmount", "needToSetAmount", "Lkd/N;", "L", "Lkotlin/properties/ReadOnlyProperty;", "k3", "()Lkd/N;", "contentBinding", "M", "Ljava/lang/String;", "getTemporaryAmount", "()Ljava/lang/String;", "setTemporaryAmount", "temporaryAmount", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAmountSelectorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmountSelectorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,315:1\n76#2:316\n1#3:317\n*S KotlinDebug\n*F\n+ 1 AmountSelectorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment\n*L\n30#1:316\n*E\n"})
/* loaded from: classes3.dex */
public final class AmountSelectorFragment extends BackdropFragment<a> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public d choreograph;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public ViewPolicy viewPolicy;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public boolean needToSetAmount;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21407N.class));

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public String temporaryAmount;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132279V = {Reflection.property1(new PropertyReference1Impl(AmountSelectorFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferAmountBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: AmountSelectorFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountSelectorFragment;", "", "SNACKBAR_ERROR_DURATION", "I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectAmount.AmountSelectorFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AmountSelectorFragment a() {
            return new AmountSelectorFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: AmountSelectorFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<String> {
        public b(Object obj) {
            super(0, obj, Class.class, "getSimpleName", "getSimpleName()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((Class) this.receiver).getSimpleName();
        }
    }

    /* compiled from: AmountSelectorFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<String> {
        public c(Object obj) {
            super(0, obj, Class.class, "getCanonicalName", "getCanonicalName()Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((Class) this.receiver).getCanonicalName();
        }
    }

    public static final Unit A3(AmountSelectorFragment amountSelectorFragment) {
        d dVarJ3 = amountSelectorFragment.j3();
        CharSequence text = amountSelectorFragment.k3().f159584n.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        CharSequence charSequenceE = dVarJ3.e(text);
        if (charSequenceE != null) {
            amountSelectorFragment.k3().f159577g.setText(charSequenceE);
        }
        return Unit.INSTANCE;
    }

    public static final Unit B3(AmountSelectorFragment amountSelectorFragment) {
        d dVarJ3 = amountSelectorFragment.j3();
        CharSequence text = amountSelectorFragment.k3().f159587q.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        CharSequence charSequenceE = dVarJ3.e(text);
        if (charSequenceE != null) {
            amountSelectorFragment.k3().f159577g.setText(charSequenceE);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n3(AmountSelectorFragment amountSelectorFragment, boolean z11) {
        amountSelectorFragment.m3();
        return Unit.INSTANCE;
    }

    private final void o3(boolean toCollapse) {
        if (toCollapse) {
            k3().f159573c.Q0();
        } else {
            k3().f159573c.S0();
        }
    }

    public static final void r3(AmountSelectorFragment amountSelectorFragment, Long l11) {
        if (amountSelectorFragment.getView() == null || l11 == null) {
            return;
        }
        if (amountSelectorFragment.k3().f159572b.getVisibility() == 8) {
            amountSelectorFragment.k3().f159572b.setVisibility(0);
        }
        amountSelectorFragment.k3().f159581k.setText(amountSelectorFragment.j3().k(amountSelectorFragment.l3().getCc(), l11.longValue()));
    }

    private final void s3() {
        k3().f159577g.setOnAmountOutOfAvailable(new Function3() { // from class: RQ.f
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AmountSelectorFragment.t3(this.f48093a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
            }
        });
        k3().f159577g.setOnTextChangedListener(new Function1() { // from class: RQ.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AmountSelectorFragment.u3(this.f48094a, (String) obj);
            }
        });
        k3().f159577g.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: RQ.h
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return AmountSelectorFragment.v3(this.f48095a, textView, i11, keyEvent);
            }
        });
        k3().f159574d.setOnClickListener(new View.OnClickListener() { // from class: RQ.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AmountSelectorFragment.w3(this.f48096a, view);
            }
        });
    }

    public static final Unit t3(AmountSelectorFragment amountSelectorFragment, boolean z11, boolean z12, boolean z13) {
        boolean z14 = false;
        amountSelectorFragment.C3(z11, z12, false);
        ExtendableFAB extendableFAB = amountSelectorFragment.k3().f159573c;
        if (!z11 && !z12 && !z13) {
            z14 = true;
        }
        extendableFAB.setProceedEnabled(z14);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit u3(AmountSelectorFragment amountSelectorFragment, String it) {
        Context context;
        Intrinsics.checkNotNullParameter(it, "it");
        int i11 = n0.default_main_text_color;
        amountSelectorFragment.k3().f159577g.setHint(amountSelectorFragment.getString(u0.transfers_amount_input_hint_short));
        if (it.length() == 0) {
            amountSelectorFragment.k3().f159577g.setHint(amountSelectorFragment.getString(u0.transfers_amount_input_hint_full, new C22177c().b()));
            i11 = C15529b.palette_stas_vertiy_grey_50;
        }
        View view = amountSelectorFragment.getView();
        if (view != null && (context = view.getContext()) != null) {
            amountSelectorFragment.k3().f159582l.setTextColor(X1.a.getColor(context, i11));
        }
        ((a) amountSelectorFragment.H1()).J().setValue(Long.valueOf(amountSelectorFragment.k3().f159577g.getAmount()));
        return Unit.INSTANCE;
    }

    public static final boolean v3(AmountSelectorFragment amountSelectorFragment, TextView textView, int i11, KeyEvent keyEvent) {
        if (i11 == 6) {
            return amountSelectorFragment.m3();
        }
        return false;
    }

    public static final void w3(final AmountSelectorFragment amountSelectorFragment, View view) {
        H.h(String.valueOf(new b(amountSelectorFragment.getClass())), new c(AmountSelectorFragment.class) + ": input click", null, 4, null);
        amountSelectorFragment.k3().f159577g.requestFocus();
        view.postDelayed(new Runnable() { // from class: RQ.m
            @Override // java.lang.Runnable
            public final void run() {
                AmountSelectorFragment.x3(this.f48100a);
            }
        }, 100L);
    }

    public static final void x3(AmountSelectorFragment amountSelectorFragment) {
        if (amountSelectorFragment.getView() != null) {
            AmountInputView textAmountInput = amountSelectorFragment.k3().f159577g;
            Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
            amountSelectorFragment.x1(textAmountInput);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C3(boolean isOutOfAmount, boolean isOutOfTopLimit, boolean isOutOfBottomLimit) {
        if (isOutOfAmount) {
            Context context = getContext();
            if (context != null) {
                String string = context.getString(j3().l(((a) H1()).H()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                D3(string);
                return;
            }
            return;
        }
        if (isOutOfTopLimit) {
            D3(j3().q(getContext(), ((a) H1()).M()));
        } else if (isOutOfBottomLimit) {
            D3(j3().p(getContext(), ((a) H1()).M()));
        } else {
            i3();
        }
    }

    public final void D3(String msg) {
        com.fuib.android.spot.presentation.common.fragment.a.q1(this, msg, 10000L, false, null, null, 28, null);
        AmountInputView amountInputView = k3().f159577g;
        if (amountInputView != null) {
            amountInputView.setTextColor(X1.a.getColor(k3().f159577g.getContext(), W.colorPrimary));
        }
        AppCompatTextView appCompatTextView = k3().f159582l;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(X1.a.getColor(k3().f159577g.getContext(), W.colorPrimary));
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return k3().f159573c.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void G2() {
        b1().i(FormDescriptor.MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<a> I1() {
        return a.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        V0();
        if (this.needToSetAmount) {
            if (this.temporaryAmount != null) {
                k3().f159577g.setText(this.temporaryAmount);
            } else {
                k3().f159577g.setText(j3().f(Boolean.FALSE, ((a) H1()).M()));
            }
        }
        super.M1();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    public final void i3() {
        g1();
        AmountInputView amountInputView = k3().f159577g;
        if (amountInputView != null) {
            amountInputView.setTextColor(X1.a.getColor(k3().f159577g.getContext(), n0.default_main_text_color));
        }
        AppCompatTextView appCompatTextView = k3().f159582l;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(X1.a.getColor(k3().f159577g.getContext(), n0.default_main_text_color));
        }
    }

    @NotNull
    public final d j3() {
        d dVar = this.choreograph;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("choreograph");
        return null;
    }

    @NotNull
    public C21407N k3() {
        return (C21407N) this.contentBinding.getValue(this, f132279V[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        ((a) H1()).L();
        return super.l1();
    }

    @NotNull
    public final ViewPolicy l3() {
        ViewPolicy viewPolicy = this.viewPolicy;
        if (viewPolicy != null) {
            return viewPolicy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewPolicy");
        return null;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            o3(true);
        } else {
            o3(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m3() {
        this.temporaryAmount = null;
        this.needToSetAmount = true;
        try {
            ((a) H1()).P();
            ((a) H1()).O();
            h1();
            EnumC15715n enumC15715nG = ((a) H1()).G();
            if (enumC15715nG != null) {
                b1().i(FormDescriptor.INSTANCE.a(enumC15715nG));
            } else {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
            return true;
        } catch (AmountLimitsValidator.OutOfMaxLimit e11) {
            String message = e11.getMessage();
            H.b("AmountSelector", message != null ? message : "", e11);
            C3(false, true, false);
            return false;
        } catch (AmountLimitsValidator.OutOfMinLimit e12) {
            C3(false, false, true);
            String message2 = e12.getMessage();
            H.b("AmountSelector", message2 != null ? message2 : "", e12);
            return false;
        } catch (AmountLimitsValidator.WrongLimits e13) {
            String message3 = e13.getMessage();
            H.b("AmountSelector", message3 != null ? message3 : "", e13);
            return false;
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    @Deprecated(message = "Use androidx.fragment.app.Fragment.onViewCreated() instead")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AmountInputView textAmountInput = k3().f159577g;
        Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
        x1(textAmountInput);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        k3().f159577g.setOnTextChangedListener(null);
        super.onDestroyView();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        h1();
        super.onPause();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.temporaryAmount = null;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.needToSetAmount = true;
        this.temporaryAmount = String.valueOf(k3().f159577g.getText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getContext() == null) {
            return;
        }
        p3(((a) H1()).M());
        y3();
        s3();
        k3().f159573c.setOnProceedClickListener(new Function1() { // from class: RQ.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AmountSelectorFragment.n3(this.f48092a, ((Boolean) obj).booleanValue());
            }
        });
        I2();
        z3();
        q3();
        S2(true, getString(u0.cancel_payment_flow_msg), getString(u0._368_operation_cancel_dialog_body));
        R2(((a) H1()).z(getContext()));
        Bundle arguments = getArguments();
        k3().f159577g.setText(j3().f(arguments != null ? Boolean.valueOf(arguments.getBoolean("argument_clear_amount", false)) : null, ((a) H1()).M()));
        this.needToSetAmount = false;
    }

    public final void p3(@NotNull ViewPolicy viewPolicy) {
        Intrinsics.checkNotNullParameter(viewPolicy, "<set-?>");
        this.viewPolicy = viewPolicy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q3() {
        ((a) H1()).F().observe(D1(), new InterfaceC14434H() { // from class: RQ.j
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                AmountSelectorFragment.r3(this.f48097a, (Long) obj);
            }
        });
    }

    public final void y3() {
        k3().f159578h.setVisibility(j3().j(l3()));
        k3().f159579i.setVisibility(j3().j(l3()));
        k3().f159578h.setText(j3().g(getContext(), l3()));
        k3().f159577g.setAvailableAmount(j3().i(l3()));
        k3().f159577g.setTopAmountLimit(l3().getTopAmountLimit());
        k3().f159577g.setBottomAmountLimit(l3().getBottomAmountLimit());
        k3().f159579i.setText(j3().h(l3()));
        k3().f159582l.setText(C21390a.B(C21390a.INSTANCE.a(l3().getCc()), false, 1, null));
        k3().f159585o.setText(j3().r(getContext(), l3()));
        k3().f159585o.setVisibility(j3().s(l3()));
    }

    public final void z3() {
        k3().f159589s.setVisibility(j3().w(l3()));
        k3().f159583m.setVisibility(j3().o(l3()));
        k3().f159584n.setVisibility(j3().o(l3()));
        k3().f159586p.setVisibility(j3().v(l3()));
        k3().f159587q.setVisibility(j3().v(l3()));
        k3().f159575e.setVisibility(j3().o(l3()));
        k3().f159576f.setVisibility(j3().v(l3()));
        k3().f159583m.setText(j3().m(getContext(), l3()));
        k3().f159584n.setText(j3().n(l3()));
        k3().f159586p.setText(j3().t(getContext(), l3()));
        k3().f159587q.setText(j3().u(l3()));
        k3().f159588r.setText(j3().x(getContext(), l3()));
        d dVarJ3 = j3();
        View leftSuggestionClickCatcher = k3().f159575e;
        Intrinsics.checkNotNullExpressionValue(leftSuggestionClickCatcher, "leftSuggestionClickCatcher");
        dVarJ3.A(leftSuggestionClickCatcher, l3(), new Function0() { // from class: RQ.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AmountSelectorFragment.A3(this.f48098a);
            }
        });
        d dVarJ32 = j3();
        View rightSuggestionClickCatcher = k3().f159576f;
        Intrinsics.checkNotNullExpressionValue(rightSuggestionClickCatcher, "rightSuggestionClickCatcher");
        dVarJ32.C(rightSuggestionClickCatcher, l3(), new Function0() { // from class: RQ.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AmountSelectorFragment.B3(this.f48099a);
            }
        });
    }
}