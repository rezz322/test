package com.fuib.android.spot.presentation.tab.services.households.history.receipt;

import Ib.C8463c;
import N7.u0;
import android.animation.Animator;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import cY.C15532e;
import com.fuib.android.spot.core_ui.ext.e;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.households.history.receipt.HouseholdHistorySendReceiptFragment;
import hY.InterfaceC19442d;
import kd.C21467y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import zP.FormDescriptor;
import zQ.C31387i;

/* compiled from: HouseholdHistorySendReceiptFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\u0004J\u0017\u0010$\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010\u0004R\u001b\u0010-\u001a\u00020(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LzQ/i;", "<init>", "()V", "", "enable", "", "m3", "(Z)V", "toCollapse", "n3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "onPause", "", "state", "m1", "(I)V", "G1", "()Landroid/view/View;", "LzP/n;", "l1", "()LzP/n;", "p3", "", "email", "v3", "(Ljava/lang/String;)Z", "t3", "o3", "Lkd/y;", "D", "Lkotlin/properties/ReadOnlyProperty;", "h3", "()Lkd/y;", "contentBinding", "E", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseholdHistorySendReceiptFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseholdHistorySendReceiptFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,186:1\n76#2:187\n*S KotlinDebug\n*F\n+ 1 HouseholdHistorySendReceiptFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment\n*L\n18#1:187\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseholdHistorySendReceiptFragment extends BackdropFragment<C31387i> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21467y.class));

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132120H = {Reflection.property1(new PropertyReference1Impl(HouseholdHistorySendReceiptFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHouseholdHistoryReceiptBinding;", 0))};

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HouseholdHistorySendReceiptFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.history.receipt.HouseholdHistorySendReceiptFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseholdHistorySendReceiptFragment a() {
            return new HouseholdHistorySendReceiptFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: HouseholdHistorySendReceiptFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/history/receipt/HouseholdHistorySendReceiptFragment$b", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            HouseholdHistorySendReceiptFragment.this.h3().f160263h.setVisibility(0);
            HouseholdHistorySendReceiptFragment.this.h3().f160262g.setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public static final Unit i3(final HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, View view, View it) {
        final String string;
        Intrinsics.checkNotNullParameter(it, "it");
        householdHistorySendReceiptFragment.h3().f160261f.clearFocus();
        householdHistorySendReceiptFragment.h1();
        String text = householdHistorySendReceiptFragment.h3().f160261f.getText();
        final String string2 = text != null ? StringsKt.trim((CharSequence) text).toString() : null;
        if (string2 == null || string2.length() == 0) {
            householdHistorySendReceiptFragment.h3().f160261f.setError(householdHistorySendReceiptFragment.getString(u0._389_hh_history_error_empty_email));
            return Unit.INSTANCE;
        }
        if (householdHistorySendReceiptFragment.v3(string2)) {
            Bundle arguments = householdHistorySendReceiptFragment.getArguments();
            if (arguments != null && (string = arguments.getString("argument_household_history_operation_id")) != null) {
                householdHistorySendReceiptFragment.h1();
                householdHistorySendReceiptFragment.h3().f160262g.x();
                householdHistorySendReceiptFragment.m3(false);
                householdHistorySendReceiptFragment.h3().f160265j.setVisibility(0);
                view.postDelayed(new Runnable() { // from class: zQ.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        HouseholdHistorySendReceiptFragment.j3(this.f201664a, string, string2);
                    }
                }, 500L);
            }
        } else {
            householdHistorySendReceiptFragment.h3().f160261f.setError(householdHistorySendReceiptFragment.getString(u0._390_hh_history_error_incorrect_email));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j3(final HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, String str, String str2) {
        ((C31387i) householdHistorySendReceiptFragment.H1()).F(str, str2).observe(householdHistorySendReceiptFragment.D1(), new InterfaceC14434H() { // from class: zQ.g
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                HouseholdHistorySendReceiptFragment.k3(this.f201671a, (C8463c) obj);
            }
        });
    }

    public static final void k3(HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, C8463c c8463c) {
        if (c8463c.c()) {
            householdHistorySendReceiptFragment.h3().f160262g.setProgress(0.0f);
            householdHistorySendReceiptFragment.h3().f160262g.setVisibility(0);
            householdHistorySendReceiptFragment.h3().f160262g.l();
            householdHistorySendReceiptFragment.h3().f160263h.setVisibility(8);
            householdHistorySendReceiptFragment.h3().f160265j.setVisibility(8);
            householdHistorySendReceiptFragment.m3(true);
            a.q1(householdHistorySendReceiptFragment, householdHistorySendReceiptFragment.getString(u0._392_hh_history_send_receipt_error), null, false, null, null, 30, null);
        }
        if (c8463c.f()) {
            householdHistorySendReceiptFragment.h3().f160265j.setVisibility(8);
            householdHistorySendReceiptFragment.t3();
        }
    }

    public static final void l3(HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, String str) {
        if (str != null && str.length() != 0) {
            InterfaceC19442d.a.c(householdHistorySendReceiptFragment.h3().f160261f, str, null, null, 6, null);
            return;
        }
        View viewFindViewById = householdHistorySendReceiptFragment.h3().f160261f.findViewById(C15532e.text_input_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        householdHistorySendReceiptFragment.x1((EditText) viewFindViewById);
    }

    private final void m3(boolean enable) {
        h3().f160261f.setEnabled(enable);
        h3().f160257b.setProceedEnabled(enable);
    }

    private final void n3(boolean toCollapse) {
        if (toCollapse) {
            h3().f160257b.Q0();
        } else {
            h3().f160257b.S0();
        }
    }

    public static final Unit q3(final HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, boolean z11, final EditText et2) {
        Intrinsics.checkNotNullParameter(et2, "et");
        et2.postDelayed(new Runnable() { // from class: zQ.f
            @Override // java.lang.Runnable
            public final void run() {
                HouseholdHistorySendReceiptFragment.r3(this.f201669a, et2);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void r3(HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, EditText editText) {
        householdHistorySendReceiptFragment.x1(editText);
    }

    public static final Unit s3(HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, String s11) {
        Intrinsics.checkNotNullParameter(s11, "s");
        InterfaceC19442d.a.a(householdHistorySendReceiptFragment.h3().f160261f, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit u3(HouseholdHistorySendReceiptFragment householdHistorySendReceiptFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity activity = householdHistorySendReceiptFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return h3().f160257b.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C31387i> I1() {
        return C31387i.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        V0();
        super.M1();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    @NotNull
    public C21467y h3() {
        return (C21467y) this.contentBinding.getValue(this, f132120H[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        return super.l1();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            n3(true);
        } else {
            n3(false);
        }
    }

    public final void o3() {
        w2().f159829f.setVisibility(L1() ? 8 : 0);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        h1();
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getString(u0._387_hh_history_send_receipt_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        o3();
        h3().f160257b.setProceedEnabled(true);
        h3().f160257b.setText(getString(u0._386_hh_history_send_btn));
        ExtendableFAB btnSend = h3().f160257b;
        Intrinsics.checkNotNullExpressionValue(btnSend, "btnSend");
        e.b(btnSend, new Function1() { // from class: zQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdHistorySendReceiptFragment.i3(this.f201661a, view, (View) obj);
            }
        });
        ((C31387i) H1()).E().observe(D1(), new InterfaceC14434H() { // from class: zQ.b
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                HouseholdHistorySendReceiptFragment.l3(this.f201663a, (String) obj);
            }
        });
        p3();
        h3().f160262g.i(new b());
    }

    public final void p3() {
        InterfaceC19442d.a.c(h3().f160261f, null, getString(u0._385_hh_history_e_mail), null, 5, null);
        h3().f160261f.setClearEnabled(true);
        h3().f160261f.setRequestKeyboard(new Function2() { // from class: zQ.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseholdHistorySendReceiptFragment.q3(this.f201667a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        h3().f160261f.setOnTextChangedListener(new Function1() { // from class: zQ.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdHistorySendReceiptFragment.s3(this.f201668a, (String) obj);
            }
        });
    }

    public final void t3() {
        h3().f160262g.l();
        h3().f160263h.l();
        h3().f160264i.setVisibility(0);
        h3().f160262g.setVisibility(8);
        h3().f160263h.setVisibility(8);
        h3().f160258c.setVisibility(8);
        h3().f160257b.setText(getString(u0.common_done_word));
        h3().f160259d.setVisibility(0);
        ExtendableFAB btnSend = h3().f160257b;
        Intrinsics.checkNotNullExpressionValue(btnSend, "btnSend");
        e.b(btnSend, new Function1() { // from class: zQ.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdHistorySendReceiptFragment.u3(this.f201672a, (View) obj);
            }
        });
        h3().f160257b.setProceedEnabled(true);
    }

    public final boolean v3(String email) {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }
}