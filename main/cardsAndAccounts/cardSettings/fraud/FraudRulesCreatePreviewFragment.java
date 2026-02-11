package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import Ib.C8463c;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreatePreviewFragment;
import dR.C16700b;
import eQ.C17275P;
import fQ.FraudRulePresentation;
import kd.A0;
import kd.C21445n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;
import zP.FormDescriptor;

/* compiled from: FraudRulesCreatePreviewFragment.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0004R\u001b\u0010#\u001a\u00020\u001e8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R&\u0010-\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010)\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\"\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010)028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment;", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment;", "LeQ/P;", "<init>", "()V", "Landroid/view/ViewGroup;", "s3", "()Landroid/view/ViewGroup;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LfQ/a$d;", "target", "LfQ/a;", "rule", "w3", "(LfQ/a$d;LfQ/a;)V", "i3", "L3", "K3", "T3", "Q3", "Lkd/n;", "H", "Lkotlin/properties/ReadOnlyProperty;", "J3", "()Lkd/n;", "contentBinding", "Lkd/A0;", "L", "Lkd/A0;", "_commonContentBinding", "Landroidx/lifecycle/LiveData;", "LIb/c;", "Lob/h;", "M", "Landroidx/lifecycle/LiveData;", "createLiveData", "LdR/b;", "Q", "LdR/b;", "checkMarkAnimator", "Landroidx/lifecycle/H;", "V", "Landroidx/lifecycle/H;", "otpObserver", "t3", "()Lkd/A0;", "commonContentBinding", "W", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFraudRulesCreatePreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesCreatePreviewFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,137:1\n76#2:138\n*S KotlinDebug\n*F\n+ 1 FraudRulesCreatePreviewFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment\n*L\n20#1:138\n*E\n"})
/* loaded from: classes3.dex */
public final class FraudRulesCreatePreviewFragment extends AbstractFraudRulesParamsFragment<C17275P> {

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public A0 _commonContentBinding;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<EnumC23856h>> createLiveData;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public C16700b checkMarkAnimator;

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131986X = {Reflection.property1(new PropertyReference1Impl(FraudRulesCreatePreviewFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentFraudRulesCreatePreviewBinding;", 0))};

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21445n.class));

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<EnumC23856h>> otpObserver = new InterfaceC14434H() { // from class: eQ.I
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            FraudRulesCreatePreviewFragment.P3(this.f144882a, (C8463c) obj);
        }
    };

    /* compiled from: FraudRulesCreatePreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreatePreviewFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreatePreviewFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FraudRulesCreatePreviewFragment a() {
            return new FraudRulesCreatePreviewFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: FraudRulesCreatePreviewFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC23856h.values().length];
            try {
                iArr[EnumC23856h.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23856h.INITIATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23856h.INITIATING_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23856h.WAITING_ON_CONFIRMATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23856h.CONFIRMATION_PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23856h.CONFIRMATION_PROCESSING_FINISHED_WITH_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23856h.COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Unit M3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment) {
        fraudRulesCreatePreviewFragment.J3().f160080h.setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void N3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment, FraudRulePresentation fraudRulePresentation, View view) {
        LiveData<C8463c<EnumC23856h>> liveData = fraudRulesCreatePreviewFragment.createLiveData;
        if (liveData != null) {
            liveData.removeObserver(fraudRulesCreatePreviewFragment.otpObserver);
        }
        LiveData<C8463c<EnumC23856h>> liveDataB0 = ((C17275P) fraudRulesCreatePreviewFragment.H1()).b0(fraudRulePresentation);
        if (liveDataB0 != null) {
            liveDataB0.observe(fraudRulesCreatePreviewFragment.D1(), fraudRulesCreatePreviewFragment.otpObserver);
        }
        fraudRulesCreatePreviewFragment.createLiveData = liveDataB0;
    }

    public static final Unit O3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment) {
        fraudRulesCreatePreviewFragment.Q3();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment, C8463c c8463c) {
        EnumC23856h enumC23856h = c8463c != null ? (EnumC23856h) c8463c.f22010c : null;
        switch (enumC23856h == null ? -1 : b.$EnumSwitchMapping$0[enumC23856h.ordinal()]) {
            case -1:
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                fraudRulesCreatePreviewFragment.K3();
                return;
            case 2:
                fraudRulesCreatePreviewFragment.L3();
                return;
            case 3:
                fraudRulesCreatePreviewFragment.K3();
                fraudRulesCreatePreviewFragment.s1(c8463c.f22009b);
                return;
            case 4:
                fraudRulesCreatePreviewFragment.o3(Boolean.TRUE);
                return;
            case 5:
                fraudRulesCreatePreviewFragment.L3();
                ((C17275P) fraudRulesCreatePreviewFragment.H1()).d0();
                return;
            case 6:
                fraudRulesCreatePreviewFragment.L3();
                fraudRulesCreatePreviewFragment.s1(c8463c.f22009b);
                return;
            case 7:
                ((C17275P) fraudRulesCreatePreviewFragment.H1()).a0();
                fraudRulesCreatePreviewFragment.T3();
                ((C17275P) fraudRulesCreatePreviewFragment.H1()).c0();
                return;
        }
    }

    public static final void R3(final FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment) {
        C15987s.f131562a.G(fraudRulesCreatePreviewFragment.getActivity(), new Function0() { // from class: eQ.O
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FraudRulesCreatePreviewFragment.S3(this.f144889a);
            }
        });
    }

    public static final Unit S3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment) {
        fraudRulesCreatePreviewFragment.b1().i(FormDescriptor.FRAUD_RULES_LIST_180);
        return Unit.INSTANCE;
    }

    public static final void U3(FraudRulesCreatePreviewFragment fraudRulesCreatePreviewFragment) {
        fraudRulesCreatePreviewFragment.J3().f160080h.setVisibility(4);
        C16700b c16700b = fraudRulesCreatePreviewFragment.checkMarkAnimator;
        if (c16700b != null) {
            c16700b.i();
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C17275P> I1() {
        return C17275P.class;
    }

    @NotNull
    public C21445n J3() {
        return (C21445n) this.contentBinding.getValue(this, f131986X[0]);
    }

    public void K3() {
        MorphingButton.f(J3().f160075c, false, 1, null);
        J3().f160080h.setVisibility(4);
    }

    public void L3() {
        J3().f160075c.i(new Function0() { // from class: eQ.L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FraudRulesCreatePreviewFragment.M3(this.f144885a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q3() {
        ((C17275P) H1()).Z();
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: eQ.M
                @Override // java.lang.Runnable
                public final void run() {
                    FraudRulesCreatePreviewFragment.R3(this.f144886a);
                }
            }, 500L);
        }
    }

    public final void T3() {
        J3().f160080h.postDelayed(new Runnable() { // from class: eQ.K
            @Override // java.lang.Runnable
            public final void run() {
                FraudRulesCreatePreviewFragment.U3(this.f144884a);
            }
        }, 200L);
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void i3() {
        super.i3();
        K3();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._commonContentBinding = null;
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._commonContentBinding = A0.b(J3().f160078f);
        ConstraintLayout morphingParent = J3().f160079g;
        Intrinsics.checkNotNullExpressionValue(morphingParent, "morphingParent");
        MorphingButton buttonSave = J3().f160075c;
        Intrinsics.checkNotNullExpressionValue(buttonSave, "buttonSave");
        ProgressBar progressBar = J3().f160080h;
        LottieAnimationView ivCheck = J3().f160077e;
        Intrinsics.checkNotNullExpressionValue(ivCheck, "ivCheck");
        Space checkMarkAnchor = J3().f160076d;
        Intrinsics.checkNotNullExpressionValue(checkMarkAnchor, "checkMarkAnchor");
        TextView textSavedSuccessfully = J3().f160082j;
        Intrinsics.checkNotNullExpressionValue(textSavedSuccessfully, "textSavedSuccessfully");
        View textRevealMask = J3().f160081i;
        Intrinsics.checkNotNullExpressionValue(textRevealMask, "textRevealMask");
        View borderSaved = J3().f160074b;
        Intrinsics.checkNotNullExpressionValue(borderSaved, "borderSaved");
        this.checkMarkAnimator = new C16700b(morphingParent, buttonSave, progressBar, ivCheck, checkMarkAnchor, textSavedSuccessfully, textRevealMask, borderSaved, new Function0() { // from class: eQ.J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FraudRulesCreatePreviewFragment.O3(this.f144883a);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.AbstractFraudRulesParamsFragment
    @NotNull
    public ViewGroup s3() {
        LinearLayout layoutFraudRuleCards = J3().f160078f;
        Intrinsics.checkNotNullExpressionValue(layoutFraudRuleCards, "layoutFraudRuleCards");
        return layoutFraudRuleCards;
    }

    @Override // com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.AbstractFraudRulesParamsFragment
    @NotNull
    public A0 t3() {
        A0 a02 = this._commonContentBinding;
        if (a02 != null) {
            return a02;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.AbstractFraudRulesParamsFragment
    public void w3(@NotNull FraudRulePresentation.d target, @NotNull final FraudRulePresentation rule) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(rule, "rule");
        J3().f160075c.setOnClickListener(new View.OnClickListener() { // from class: eQ.N
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreatePreviewFragment.N3(this.f144887a, rule, view);
            }
        });
    }
}