package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits;

import Ib.C8463c;
import N7.u0;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import com.airbnb.lottie.LottieAnimationView;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.widget.AmountInputView;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsCountFragment;
import dR.C16700b;
import gQ.EnumC18741F;
import gQ.LimitsPresentation;
import gQ.u;
import j8.H;
import kd.C21395B;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;

/* compiled from: LimitsCountFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0014¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u001b\u00108\u001a\u0002038VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LgQ/u;", "<init>", "()V", "", "toCollapse", "", "E3", "(Z)V", "H3", "D3", "F3", "u3", "v3", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "M1", "O1", "", "state", "m1", "(I)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "showProceed", "showSuccess", "y3", "(ZZ)V", "LdR/b;", "E", "LdR/b;", "checkMarkAnimator", "Landroidx/lifecycle/H;", "", "H", "Landroidx/lifecycle/H;", "errorObserver", "LgQ/F;", "L", "stateObserver", "Lkd/B;", "M", "Lkotlin/properties/ReadOnlyProperty;", "x3", "()Lkd/B;", "contentBinding", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitsCountFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitsCountFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n76#2:184\n1#3:185\n*S KotlinDebug\n*F\n+ 1 LimitsCountFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment\n*L\n41#1:184\n*E\n"})
/* loaded from: classes3.dex */
public final class LimitsCountFragment extends OtpMainFragment<EnumC23856h, u> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C16700b checkMarkAnimator;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<String> errorObserver = new InterfaceC14434H() { // from class: gQ.q
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            LimitsCountFragment.w3(this.f149333a, (String) obj);
        }
    };

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<EnumC18741F> stateObserver = new InterfaceC14434H() { // from class: gQ.r
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            LimitsCountFragment.G3(this.f149334a, (EnumC18741F) obj);
        }
    };

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21395B.class));

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132021V = {Reflection.property1(new PropertyReference1Impl(LimitsCountFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentLimitsCountBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LimitsCountFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsCountFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LimitsCountFragment a() {
            return new LimitsCountFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: LimitsCountFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC18741F.values().length];
            try {
                iArr[EnumC18741F.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC18741F.INITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC18741F.PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC18741F.OTP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC18741F.SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: LimitsCountFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsCountFragment$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            try {
                FragmentActivity activity = LimitsCountFragment.this.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
                H.c("LimitsCountFragment", "activity.onBackPressed() after onSaveInstanceState when animationEnd", null, 4, null);
            }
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A3(LimitsCountFragment limitsCountFragment, View view) throws NumberFormatException {
        ((u) limitsCountFragment.H1()).i0(StringsKt.replace$default(String.valueOf(limitsCountFragment.x3().f159363l.getText()), " ", "", false, 4, (Object) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B3(LimitsCountFragment limitsCountFragment, C8463c c8463c) {
        LimitsPresentation limitsPresentation;
        if (c8463c == null || (limitsPresentation = (LimitsPresentation) c8463c.f22010c) == null) {
            return;
        }
        String string = limitsCountFragment.getString(limitsPresentation.getHeaderResId());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        limitsCountFragment.R2(string);
    }

    public static final void C3(LimitsCountFragment limitsCountFragment, View view) {
        limitsCountFragment.x3().f159363l.requestFocus();
        AmountInputView textAmountInput = limitsCountFragment.x3().f159363l;
        Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
        limitsCountFragment.x1(textAmountInput);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void D3() {
        ((u) H1()).g0();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new c());
        objectAnimatorOfFloat.setStartDelay(2500L);
        objectAnimatorOfFloat.start();
    }

    private final void E3(boolean toCollapse) {
        if (toCollapse) {
            x3().f159359h.Q0();
        } else {
            x3().f159359h.S0();
        }
    }

    private final void F3() {
        x3().f159360i.setVisibility(0);
        x3().f159359h.setVisibility(4);
    }

    public static final void G3(LimitsCountFragment limitsCountFragment, EnumC18741F enumC18741F) {
        int i11 = enumC18741F == null ? -1 : b.$EnumSwitchMapping$0[enumC18741F.ordinal()];
        if (i11 == -1 || i11 == 1) {
            return;
        }
        if (i11 == 2) {
            z3(limitsCountFragment, false, false, 3, null);
            limitsCountFragment.v3();
            return;
        }
        if (i11 == 3) {
            limitsCountFragment.F3();
            limitsCountFragment.u3();
        } else if (i11 == 4) {
            limitsCountFragment.o3(Boolean.TRUE);
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            z3(limitsCountFragment, false, false, 2, null);
            limitsCountFragment.H3();
        }
    }

    private final void H3() {
        x3().f159361j.setVisibility(4);
        C16700b c16700b = this.checkMarkAnimator;
        if (c16700b != null) {
            c16700b.i();
        }
        D3();
    }

    private final void u3() {
        x3().f159363l.setEnabled(false);
    }

    private final void v3() {
        x3().f159363l.setEnabled(true);
    }

    public static final void w3(LimitsCountFragment limitsCountFragment, String errorText) {
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        limitsCountFragment.w1(errorText);
    }

    public static /* synthetic */ void z3(LimitsCountFragment limitsCountFragment, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        limitsCountFragment.y3(z11, z12);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<u> I1() {
        return u.class;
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

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            E3(true);
        } else {
            E3(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    @Deprecated(message = "Use androidx.fragment.app.Fragment.onViewCreated() instead")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AmountInputView textAmountInput = x3().f159363l;
        Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
        x1(textAmountInput);
        ((u) H1()).a0().observe(this, this.errorObserver);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        h1();
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onResume() {
        FragmentActivity activity;
        super.onResume();
        if (!((u) H1()).getIsFormReleased() || (activity = getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        String string = getResources().getString(u0.limit_details_pos_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        x3().f159359h.setProceedEnabled(true);
        x3().f159359h.setOnClickListener(new View.OnClickListener() { // from class: gQ.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NumberFormatException {
                LimitsCountFragment.A3(this.f149330a, view2);
            }
        });
        ConstraintLayout limitCountContent = x3().f159358g;
        Intrinsics.checkNotNullExpressionValue(limitCountContent, "limitCountContent");
        MorphingButton fakeProceed = x3().f159355d;
        Intrinsics.checkNotNullExpressionValue(fakeProceed, "fakeProceed");
        ProgressBar progressBar = x3().f159361j;
        LottieAnimationView ivCheck = x3().f159357f;
        Intrinsics.checkNotNullExpressionValue(ivCheck, "ivCheck");
        Space checkMarkAnchor = x3().f159354c;
        Intrinsics.checkNotNullExpressionValue(checkMarkAnchor, "checkMarkAnchor");
        TextView textSaveAsTemplate = x3().f159365n;
        Intrinsics.checkNotNullExpressionValue(textSaveAsTemplate, "textSaveAsTemplate");
        View textRevealMask = x3().f159364m;
        Intrinsics.checkNotNullExpressionValue(textRevealMask, "textRevealMask");
        View borderSaveAsTemplate = x3().f159353b;
        Intrinsics.checkNotNullExpressionValue(borderSaveAsTemplate, "borderSaveAsTemplate");
        this.checkMarkAnimator = new C16700b(limitCountContent, fakeProceed, progressBar, ivCheck, checkMarkAnchor, textSaveAsTemplate, textRevealMask, borderSaveAsTemplate, null, 256, null);
        ((u) H1()).b0().observe(this, this.stateObserver);
        ((u) H1()).e0().observe(this, new InterfaceC14434H() { // from class: gQ.o
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                LimitsCountFragment.B3(this.f149331a, (C8463c) obj);
            }
        });
        x3().f159356e.setOnClickListener(new View.OnClickListener() { // from class: gQ.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LimitsCountFragment.C3(this.f149332a, view2);
            }
        });
    }

    @NotNull
    public C21395B x3() {
        return (C21395B) this.contentBinding.getValue(this, f132021V[0]);
    }

    public final void y3(boolean showProceed, boolean showSuccess) {
        x3().f159360i.setVisibility(4);
        if (showProceed) {
            x3().f159359h.setVisibility(0);
        } else {
            x3().f159359h.setVisibility(4);
        }
    }
}