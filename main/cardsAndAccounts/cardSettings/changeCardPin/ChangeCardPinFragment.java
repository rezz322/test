package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.changeCardPin;

import N7.q0;
import N7.u0;
import Wk.e;
import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.cardPinInput.CardPinInputLayout;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.changeCardPin.ChangeCardPinFragment;
import dQ.C16696k;
import dQ.CardTypeData;
import dQ.PinPadData;
import dQ.PinPadError;
import dQ.ProcessingData;
import dQ.ProcessingError;
import dQ.o;
import dQ.r;
import j8.H;
import kd.C21431g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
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
import rb.EnumC25976e;
import wP.C29074a;
import wP.C29079f;

/* compiled from: ChangeCardPinFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0005R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LdQ/k;", "<init>", "()V", "", "H3", "x3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "isVirtual", "I3", "(Z)V", "B3", "(Landroid/view/View;)V", "LdQ/r;", "titleType", "isWithAnimation", "F3", "(LdQ/r;Z)V", "K3", "Lcom/fuib/android/spot/presentation/common/widget/cardPinInput/CardPinInputLayout;", "E", "Lcom/fuib/android/spot/presentation/common/widget/cardPinInput/CardPinInputLayout;", "pinView", "H", "Z", "isCardVirtual", "Lkd/g;", "L", "Lkotlin/properties/ReadOnlyProperty;", "w3", "()Lkd/g;", "contentBinding", "M", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChangeCardPinFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeCardPinFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n76#2:173\n1#3:174\n*S KotlinDebug\n*F\n+ 1 ChangeCardPinFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment\n*L\n26#1:173\n*E\n"})
/* loaded from: classes3.dex */
public final class ChangeCardPinFragment extends OtpMainFragment<EnumC23856h, C16696k> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public CardPinInputLayout pinView;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public boolean isCardVirtual;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21431g.class));

    /* renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131955Q = {Reflection.property1(new PropertyReference1Impl(ChangeCardPinFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentChangeCardPinBinding;", 0))};

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: ChangeCardPinFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/changeCardPin/ChangeCardPinFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.changeCardPin.ChangeCardPinFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChangeCardPinFragment a() {
            return new ChangeCardPinFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: ChangeCardPinFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
                iArr[EnumC23856h.WAITING_ON_CONFIRMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC23856h.CONFIRMATION_PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC23856h.COMPLETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[r.values().length];
            try {
                iArr2[r.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[r.CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final void A3(ChangeCardPinFragment changeCardPinFragment) {
        CardPinInputLayout cardPinInputLayout = changeCardPinFragment.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        changeCardPinFragment.x1(cardPinInputLayout.getViewForKeyboard());
    }

    public static final void C3(final ChangeCardPinFragment changeCardPinFragment, CardTypeData cardTypeData) {
        changeCardPinFragment.isCardVirtual = cardTypeData.getIsVirtual();
        CardPinInputLayout cardPinInputLayout = changeCardPinFragment.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        Intrinsics.checkNotNull(cardTypeData);
        cardPinInputLayout.setBackground(cardTypeData);
        cardPinInputLayout.setTapListener(new Function0() { // from class: dQ.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChangeCardPinFragment.D3(this.f143257a);
            }
        });
        cardPinInputLayout.setInputListener(new Function1() { // from class: dQ.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChangeCardPinFragment.E3(this.f143258a, (String) obj);
            }
        });
        cardPinInputLayout.setLoadingColor(e.white);
        changeCardPinFragment.K3();
    }

    public static final Unit D3(ChangeCardPinFragment changeCardPinFragment) {
        CardPinInputLayout cardPinInputLayout = changeCardPinFragment.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        changeCardPinFragment.x1(cardPinInputLayout.getViewForKeyboard());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E3(ChangeCardPinFragment changeCardPinFragment, String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        ((C16696k) changeCardPinFragment.H1()).b0(pin);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void G3(ChangeCardPinFragment changeCardPinFragment, r rVar, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        changeCardPinFragment.F3(rVar, z11);
    }

    private final void H3() {
        CardPinInputLayout cardPinInputLayout = this.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        cardPinInputLayout.setProgressEnabled(true);
        h1();
    }

    public static final Unit J3(ChangeCardPinFragment changeCardPinFragment) {
        FragmentActivity activity = changeCardPinFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    private final void x3() {
        CardPinInputLayout cardPinInputLayout = this.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        cardPinInputLayout.setProgressEnabled(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y3(final ChangeCardPinFragment changeCardPinFragment, View view, o oVar) {
        CardPinInputLayout cardPinInputLayout = null;
        if (oVar instanceof PinPadData) {
            changeCardPinFragment.F3(((PinPadData) oVar).getTitleType(), true);
            CardPinInputLayout cardPinInputLayout2 = changeCardPinFragment.pinView;
            if (cardPinInputLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinView");
            } else {
                cardPinInputLayout = cardPinInputLayout2;
            }
            cardPinInputLayout.K();
            return;
        }
        if (oVar instanceof PinPadError) {
            PinPadError pinPadError = (PinPadError) oVar;
            G3(changeCardPinFragment, pinPadError.getTitleType(), false, 2, null);
            CardPinInputLayout cardPinInputLayout3 = changeCardPinFragment.pinView;
            if (cardPinInputLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pinView");
            } else {
                cardPinInputLayout = cardPinInputLayout3;
            }
            cardPinInputLayout.L();
            a.q1(changeCardPinFragment, changeCardPinFragment.getString(pinPadError.getMsgResId()), 3000L, false, null, null, 28, null);
            return;
        }
        if (!(oVar instanceof ProcessingData)) {
            if (!(oVar instanceof ProcessingError)) {
                throw new NoWhenBranchMatchedException();
            }
            changeCardPinFragment.x3();
            ProcessingError processingError = (ProcessingError) oVar;
            G3(changeCardPinFragment, processingError.getTitleType(), false, 2, null);
            a.q1(changeCardPinFragment, processingError.getErrMsg(), null, false, null, null, 30, null);
            return;
        }
        ProcessingData processingData = (ProcessingData) oVar;
        int i11 = b.$EnumSwitchMapping$0[processingData.getState().ordinal()];
        if (i11 == 1) {
            changeCardPinFragment.x3();
            return;
        }
        if (i11 == 2) {
            changeCardPinFragment.H3();
            return;
        }
        if (i11 == 3) {
            if (processingData.getConfirmationType() == EnumC25976e.OTP_CONFIRMATION) {
                changeCardPinFragment.o3(Boolean.TRUE);
                return;
            } else {
                ((C16696k) changeCardPinFragment.H1()).c0();
                return;
            }
        }
        if (i11 != 4) {
            if (i11 == 5) {
                changeCardPinFragment.x3();
                view.postDelayed(new Runnable() { // from class: dQ.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ChangeCardPinFragment.z3(this.f143255a);
                    }
                }, 100L);
                return;
            }
            H.e("ChangeCardPinFragment", "else observing stateData, state = " + processingData.getState(), null, 4, null);
        }
    }

    public static final void z3(ChangeCardPinFragment changeCardPinFragment) {
        changeCardPinFragment.I3(changeCardPinFragment.isCardVirtual);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B3(View view) {
        this.pinView = (CardPinInputLayout) view.findViewById(q0.card_pin_input_layout);
        LiveData<CardTypeData> liveDataE0 = ((C16696k) H1()).e0();
        if (liveDataE0 != null) {
            liveDataE0.observe(D1(), new InterfaceC14434H() { // from class: dQ.d
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    ChangeCardPinFragment.C3(this.f143254a, (CardTypeData) obj);
                }
            });
        }
    }

    public final void F3(r titleType, boolean isWithAnimation) {
        boolean z11;
        AnimatorSet animatorSet = new AnimatorSet();
        int i11 = b.$EnumSwitchMapping$1[titleType.ordinal()];
        if (i11 == 1) {
            z11 = true;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            z11 = false;
        }
        C21431g c21431gW3 = w3();
        TextView textView = z11 ? c21431gW3.f159923e : c21431gW3.f159922d;
        Intrinsics.checkNotNull(textView);
        TextView textView2 = z11 ? w3().f159922d : w3().f159923e;
        Intrinsics.checkNotNull(textView2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat2.setAutoCancel(true);
        animatorSet.setDuration(isWithAnimation ? getResources().getInteger(R.integer.config_shortAnimTime) : 0L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C16696k> I1() {
        return C16696k.class;
    }

    public final void I3(boolean isVirtual) {
        C15987s.A(C15987s.f131562a, getActivity(), Integer.valueOf(isVirtual ? u0._692_vc_change_card_pin_success_title : u0.change_card_pin_activation_success_title), Integer.valueOf(isVirtual ? u0._693_vc_change_card_pin_success_info : u0.change_card_pin_activation_success_info), null, null, false, new Function0() { // from class: dQ.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChangeCardPinFragment.J3(this.f143256a);
            }
        }, 24, null);
    }

    public final void K3() {
        C29079f viewsInController = getViewsInController();
        C29074a c29074aB = C29074a.b(w3().f159923e);
        CardPinInputLayout cardPinInputLayout = this.pinView;
        if (cardPinInputLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
            cardPinInputLayout = null;
        }
        viewsInController.i(this, c29074aB.f(cardPinInputLayout));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        CardPinInputLayout cardPinInputLayout = null;
        if (arguments != null && (obj = arguments.get("argument_card_id")) != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            ((C16696k) H1()).i0((String) obj, arguments.getString("argument_account_type"), arguments.containsKey("argument_card_is_virtual") ? Boolean.valueOf(arguments.getBoolean("argument_card_is_virtual")) : null);
            B3(view);
        }
        String string = getString(u0.change_card_pin_toolbar_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        ((C16696k) H1()).f0().observe(D1(), new InterfaceC14434H() { // from class: dQ.b
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj2) {
                ChangeCardPinFragment.y3(this.f143251a, view, (o) obj2);
            }
        });
        CardPinInputLayout cardPinInputLayout2 = this.pinView;
        if (cardPinInputLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pinView");
        } else {
            cardPinInputLayout = cardPinInputLayout2;
        }
        cardPinInputLayout.getViewForKeyboard().postDelayed(new Runnable() { // from class: dQ.c
            @Override // java.lang.Runnable
            public final void run() {
                ChangeCardPinFragment.A3(this.f143253a);
            }
        }, 300L);
    }

    @NotNull
    public C21431g w3() {
        return (C21431g) this.contentBinding.getValue(this, f131955Q[0]);
    }
}