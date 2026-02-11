package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits;

import Ib.C8463c;
import N7.n0;
import N7.u0;
import X1.a;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import cY.C15529b;
import com.airbnb.lottie.LottieAnimationView;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.widget.AmountInputView;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsAmountFragment;
import dR.C16700b;
import gQ.C18745d;
import gQ.C18747f;
import gQ.EnumC18741F;
import gQ.LimitsPresentation;
import j8.H;
import kd.C21394A;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;

/* compiled from: LimitsAmountFragment.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00019B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010-R\u001b\u00107\u001a\u0002028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006:"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LgQ/d;", "<init>", "()V", "", "J3", "K3", "M3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "onPause", "M1", "O1", "", "state", "m1", "(I)V", "", "toCollapse", "I3", "(Z)V", "showProceed", "A3", "w3", "x3", "H3", "LdR/b;", "E", "LdR/b;", "checkMarkAnimator", "Landroidx/lifecycle/H;", "", "H", "Landroidx/lifecycle/H;", "errorObserver", "LgQ/F;", "L", "stateObserver", "Lkd/A;", "M", "Lkotlin/properties/ReadOnlyProperty;", "z3", "()Lkd/A;", "contentBinding", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitsAmountFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitsAmountFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n76#2:207\n1#3:208\n*S KotlinDebug\n*F\n+ 1 LimitsAmountFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment\n*L\n42#1:207\n*E\n"})
/* loaded from: classes3.dex */
public final class LimitsAmountFragment extends OtpMainFragment<EnumC23856h, C18745d> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C16700b checkMarkAnimator;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<String> errorObserver = new InterfaceC14434H() { // from class: gQ.l
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            LimitsAmountFragment.y3(this.f149328a, (String) obj);
        }
    };

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<EnumC18741F> stateObserver = new InterfaceC14434H() { // from class: gQ.m
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            LimitsAmountFragment.L3(this.f149329a, (EnumC18741F) obj);
        }
    };

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21394A.class));

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132014V = {Reflection.property1(new PropertyReference1Impl(LimitsAmountFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentLimitsAmountBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LimitsAmountFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.limits.LimitsAmountFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LimitsAmountFragment a() {
            return new LimitsAmountFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: LimitsAmountFragment.kt */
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

    /* compiled from: LimitsAmountFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/limits/LimitsAmountFragment$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                FragmentActivity activity = LimitsAmountFragment.this.getActivity();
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

    public static /* synthetic */ void B3(LimitsAmountFragment limitsAmountFragment, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        limitsAmountFragment.A3(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C3(LimitsAmountFragment limitsAmountFragment, C8463c c8463c) {
        LimitsPresentation limitsPresentation;
        if (c8463c != null) {
            if (!c8463c.f()) {
                c8463c = null;
            }
            if (c8463c == null || (limitsPresentation = (LimitsPresentation) c8463c.f22010c) == null) {
                return;
            }
            new C18747f().a(limitsAmountFragment.z3(), limitsPresentation);
            String string = limitsAmountFragment.getString(limitsPresentation.getHeaderResId());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            limitsAmountFragment.R2(string);
        }
    }

    public static final void D3(LimitsAmountFragment limitsAmountFragment, View view) {
        limitsAmountFragment.z3().f159323k.requestFocus();
        AmountInputView textAmountInput = limitsAmountFragment.z3().f159323k;
        Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
        limitsAmountFragment.x1(textAmountInput);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E3(LimitsAmountFragment limitsAmountFragment, View view, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i11 = n0.default_main_text_color;
        limitsAmountFragment.z3().f159323k.setHint(limitsAmountFragment.getString(u0.transfers_amount_input_hint_short));
        if (it.length() == 0) {
            i11 = C15529b.palette_stas_vertiy_grey_50;
        }
        limitsAmountFragment.z3().f159324l.setTextColor(a.getColor(view.getContext(), i11));
        ((C18745d) limitsAmountFragment.H1()).m0(limitsAmountFragment.z3().f159323k.getAmount());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F3(LimitsAmountFragment limitsAmountFragment, View view) {
        ((C18745d) limitsAmountFragment.H1()).l0(limitsAmountFragment.z3().f159323k.getAmount());
    }

    public static final void G3(LimitsAmountFragment limitsAmountFragment, String str) {
        limitsAmountFragment.z3().f159329q.setText(str);
    }

    private final void J3() {
        String string = getString(u0.limit_details_pos_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    private final void K3() {
        z3().f159321i.setVisibility(0);
        z3().f159320h.setVisibility(4);
    }

    public static final void L3(LimitsAmountFragment limitsAmountFragment, EnumC18741F enumC18741F) {
        int i11 = enumC18741F == null ? -1 : b.$EnumSwitchMapping$0[enumC18741F.ordinal()];
        if (i11 == -1 || i11 == 1) {
            return;
        }
        if (i11 == 2) {
            B3(limitsAmountFragment, false, 1, null);
            limitsAmountFragment.x3();
            return;
        }
        if (i11 == 3) {
            limitsAmountFragment.K3();
            limitsAmountFragment.w3();
        } else if (i11 == 4) {
            limitsAmountFragment.o3(Boolean.TRUE);
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            limitsAmountFragment.A3(false);
            limitsAmountFragment.M3();
        }
    }

    private final void M3() {
        z3().f159322j.setVisibility(4);
        C16700b c16700b = this.checkMarkAnimator;
        if (c16700b != null) {
            c16700b.i();
        }
        H3();
    }

    public static final void y3(LimitsAmountFragment limitsAmountFragment, String errorText) {
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        limitsAmountFragment.w1(errorText);
    }

    public final void A3(boolean showProceed) {
        z3().f159321i.setVisibility(4);
        if (showProceed) {
            z3().f159320h.setVisibility(0);
        } else {
            z3().f159320h.setVisibility(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H3() {
        ((C18745d) H1()).j0();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new c());
        objectAnimatorOfFloat.setStartDelay(2500L);
        objectAnimatorOfFloat.start();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C18745d> I1() {
        return C18745d.class;
    }

    public final void I3(boolean toCollapse) {
        if (toCollapse) {
            z3().f159320h.Q0();
        } else {
            z3().f159320h.S0();
        }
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
            I3(true);
        } else {
            I3(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    @Deprecated(message = "Use androidx.fragment.app.Fragment.onViewCreated() instead")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AmountInputView textAmountInput = z3().f159323k;
        Intrinsics.checkNotNullExpressionValue(textAmountInput, "textAmountInput");
        x1(textAmountInput);
        ((C18745d) H1()).d0().observe(D1(), this.errorObserver);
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
        if (!((C18745d) H1()).getIsFormReleased() || (activity = getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        J3();
        ((C18745d) H1()).h0().observe(D1(), new InterfaceC14434H() { // from class: gQ.g
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                LimitsAmountFragment.C3(this.f149322a, (C8463c) obj);
            }
        });
        z3().f159319g.setOnClickListener(new View.OnClickListener() { // from class: gQ.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LimitsAmountFragment.D3(this.f149323a, view2);
            }
        });
        z3().f159323k.setOnTextChangedListener(new Function1() { // from class: gQ.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LimitsAmountFragment.E3(this.f149324a, view, (String) obj);
            }
        });
        z3().f159320h.setProceedEnabled(true);
        z3().f159320h.setOnClickListener(new View.OnClickListener() { // from class: gQ.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LimitsAmountFragment.F3(this.f149326a, view2);
            }
        });
        ConstraintLayout backdropContainer = w2().f159825b;
        Intrinsics.checkNotNullExpressionValue(backdropContainer, "backdropContainer");
        MorphingButton fakeProceed = z3().f159317e;
        Intrinsics.checkNotNullExpressionValue(fakeProceed, "fakeProceed");
        ProgressBar progressBar = z3().f159322j;
        LottieAnimationView ivCheck = z3().f159318f;
        Intrinsics.checkNotNullExpressionValue(ivCheck, "ivCheck");
        Space checkMarkAnchor = z3().f159316d;
        Intrinsics.checkNotNullExpressionValue(checkMarkAnchor, "checkMarkAnchor");
        TextView textSaveAsTemplate = z3().f159330r;
        Intrinsics.checkNotNullExpressionValue(textSaveAsTemplate, "textSaveAsTemplate");
        View textRevealMask = z3().f159327o;
        Intrinsics.checkNotNullExpressionValue(textRevealMask, "textRevealMask");
        View borderSaveAsTemplate = z3().f159315c;
        Intrinsics.checkNotNullExpressionValue(borderSaveAsTemplate, "borderSaveAsTemplate");
        this.checkMarkAnimator = new C16700b(backdropContainer, fakeProceed, progressBar, ivCheck, checkMarkAnchor, textSaveAsTemplate, textRevealMask, borderSaveAsTemplate, null, 256, null);
        ((C18745d) H1()).e0().observe(D1(), this.stateObserver);
        ((C18745d) H1()).c0().observe(D1(), new InterfaceC14434H() { // from class: gQ.k
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                LimitsAmountFragment.G3(this.f149327a, (String) obj);
            }
        });
    }

    public final void w3() {
        z3().f159323k.setEnabled(false);
    }

    public final void x3() {
        z3().f159323k.setEnabled(true);
    }

    @NotNull
    public C21394A z3() {
        return (C21394A) this.contentBinding.getValue(this, f132014V[0]);
    }
}