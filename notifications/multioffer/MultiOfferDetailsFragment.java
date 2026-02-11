package com.fuib.android.spot.presentation.tab.notifications.multioffer;

import Ib.C8463c;
import N7.q0;
import N7.s0;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.ext.e;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.tab.notifications.multioffer.MultiOfferDetailsFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;
import pQ.C24381L;
import pQ.C24413z;
import pQ.DynamicActionPresentation;
import pQ.InterfaceC24384O;
import pQ.MultiOfferDetailsPresentation;

/* compiled from: MultiOfferDetailsFragment.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\u0005R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00107\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020403\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R&\u00109\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u000103\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000204030:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001030:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<¨\u0006B"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/MultiOfferDetailsFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LpQ/L;", "<init>", "()V", "", "y2", "()I", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "i3", "E2", "M1", "O1", "onPause", "state", "m1", "(I)V", "G1", "()Landroid/view/View;", "onDestroyView", "F3", "w3", "I3", "H3", "LpQ/O;", "E", "LpQ/O;", "y3", "()LpQ/O;", "E3", "(LpQ/O;)V", "userFlow", "LpQ/z;", "H", "LpQ/z;", "x3", "()LpQ/z;", "D3", "(LpQ/z;)V", "choreograph", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LpQ/G;", "L", "Landroidx/lifecycle/LiveData;", "detailsData", "M", "otpFlowData", "Landroidx/lifecycle/H;", "Q", "Landroidx/lifecycle/H;", "detailsResourceObserver", "V", "otpFlowObserver", "W", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MultiOfferDetailsFragment extends OtpMainFragment<EnumC23856h, C24381L> {

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public InterfaceC24384O userFlow;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public C24413z choreograph;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<MultiOfferDetailsPresentation>> detailsData;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<EnumC23856h>> otpFlowData;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<MultiOfferDetailsPresentation>> detailsResourceObserver = new InterfaceC14434H() { // from class: pQ.B
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            MultiOfferDetailsFragment.v3(this.f170941a, (C8463c) obj);
        }
    };

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<EnumC23856h>> otpFlowObserver = new InterfaceC14434H() { // from class: pQ.C
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            MultiOfferDetailsFragment.C3(this.f170942a, (C8463c) obj);
        }
    };

    /* compiled from: MultiOfferDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/MultiOfferDetailsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/MultiOfferDetailsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/notifications/multioffer/MultiOfferDetailsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.notifications.multioffer.MultiOfferDetailsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MultiOfferDetailsFragment a() {
            return new MultiOfferDetailsFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: MultiOfferDetailsFragment.kt */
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
                iArr[EnumC23856h.CONFIRMATION_PROCESSING_FINISHED_WITH_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC23856h.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC23856h.CONFIRMATION_PROCESSING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final List A3(MultiOfferDetailsFragment multiOfferDetailsFragment, MultiOfferDetailsPresentation multiOfferDetailsPresentation) {
        return multiOfferDetailsFragment.x3().j(multiOfferDetailsPresentation);
    }

    public static final Unit B3(MultiOfferDetailsFragment multiOfferDetailsFragment) {
        multiOfferDetailsFragment.H3();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C3(MultiOfferDetailsFragment multiOfferDetailsFragment, C8463c c8463c) {
        EnumC23856h enumC23856h = c8463c != null ? (EnumC23856h) c8463c.f22010c : null;
        switch (enumC23856h == null ? -1 : b.$EnumSwitchMapping$0[enumC23856h.ordinal()]) {
            case -1:
            case 1:
                multiOfferDetailsFragment.x3().x();
                return;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 2:
                multiOfferDetailsFragment.x3().z();
                return;
            case 3:
                multiOfferDetailsFragment.x3().x();
                a.q1(multiOfferDetailsFragment, c8463c.f22009b, null, false, null, null, 30, null);
                return;
            case 4:
                multiOfferDetailsFragment.h1();
                multiOfferDetailsFragment.o3(Boolean.TRUE);
                return;
            case 5:
                multiOfferDetailsFragment.x3().x();
                a.q1(multiOfferDetailsFragment, c8463c.f22009b, null, false, null, null, 30, null);
                return;
            case 6:
                multiOfferDetailsFragment.x3().x();
                return;
            case 7:
                return;
        }
    }

    public static final Unit G3(MultiOfferDetailsFragment multiOfferDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        multiOfferDetailsFragment.w3();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v3(MultiOfferDetailsFragment multiOfferDetailsFragment, C8463c res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.d()) {
            multiOfferDetailsFragment.x3().z();
        }
        if (res.f()) {
            multiOfferDetailsFragment.x3().g((MultiOfferDetailsPresentation) res.f22010c);
        }
        if (res.c()) {
            multiOfferDetailsFragment.x3().y();
        }
    }

    public static final Unit z3(final MultiOfferDetailsFragment multiOfferDetailsFragment, final MultiOfferDetailsPresentation multiOffer, DynamicActionPresentation dynamicAction) {
        Intrinsics.checkNotNullParameter(multiOffer, "multiOffer");
        Intrinsics.checkNotNullParameter(dynamicAction, "dynamicAction");
        multiOfferDetailsFragment.h1();
        if (multiOfferDetailsFragment.x3().A(multiOffer, dynamicAction)) {
            multiOfferDetailsFragment.y3().l(dynamicAction, new Function0() { // from class: pQ.E
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MultiOfferDetailsFragment.A3(this.f170944a, multiOffer);
                }
            }, new Function0() { // from class: pQ.F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MultiOfferDetailsFragment.B3(this.f170946a);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final void D3(@NotNull C24413z c24413z) {
        Intrinsics.checkNotNullParameter(c24413z, "<set-?>");
        this.choreograph = c24413z;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void E2() {
        y3().f();
    }

    public final void E3(@NotNull InterfaceC24384O interfaceC24384O) {
        Intrinsics.checkNotNullParameter(interfaceC24384O, "<set-?>");
        this.userFlow = interfaceC24384O;
    }

    public final void F3() {
        TextView textView;
        View view = getView();
        if (view == null || (textView = (TextView) view.findViewById(q0.btn_retry)) == null) {
            return;
        }
        e.b(textView, new Function1() { // from class: pQ.D
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MultiOfferDetailsFragment.G3(this.f170943a, (View) obj);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public View G1() {
        return x3().l();
    }

    public final void H3() {
        LiveData<C8463c<EnumC23856h>> liveData = this.otpFlowData;
        if (liveData != null) {
            liveData.removeObserver(this.otpFlowObserver);
        }
        LiveData<C8463c<EnumC23856h>> liveDataG = y3().g();
        this.otpFlowData = liveDataG;
        if (liveDataG != null) {
            liveDataG.observe(D1(), this.otpFlowObserver);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C24381L> I1() {
        return C24381L.class;
    }

    public final void I3() {
        LiveData<C8463c<EnumC23856h>> liveData = this.otpFlowData;
        if (liveData != null) {
            liveData.removeObserver(this.otpFlowObserver);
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

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void i3() {
        I3();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            x3().n(true);
        } else {
            x3().n(false);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        x3().o();
        y3().m();
        super.onDestroyView();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        h1();
        super.onPause();
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        E3((InterfaceC24384O) H1());
        D3(new C24413z(view, getAnimationHandler(), new Function2() { // from class: pQ.A
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MultiOfferDetailsFragment.z3(this.f170940a, (MultiOfferDetailsPresentation) obj, (DynamicActionPresentation) obj2);
            }
        }));
        F3();
        w3();
    }

    public final void w3() {
        String string;
        LiveData<C8463c<MultiOfferDetailsPresentation>> liveData = this.detailsData;
        if (liveData != null) {
            liveData.removeObserver(this.detailsResourceObserver);
        }
        InterfaceC24384O interfaceC24384OY3 = y3();
        Bundle arguments = getArguments();
        LiveData<C8463c<MultiOfferDetailsPresentation>> liveDataB = interfaceC24384OY3.b((arguments == null || (string = arguments.getString("argument_push_message_id")) == null) ? null : StringsKt.toLongOrNull(string));
        this.detailsData = liveDataB;
        if (liveDataB != null) {
            liveDataB.observe(D1(), this.detailsResourceObserver);
        }
    }

    @NotNull
    public final C24413z x3() {
        C24413z c24413z = this.choreograph;
        if (c24413z != null) {
            return c24413z;
        }
        Intrinsics.throwUninitializedPropertyAccessException("choreograph");
        return null;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public int y2() {
        return s0.fragment_multioffer_details;
    }

    @NotNull
    public final InterfaceC24384O y3() {
        InterfaceC24384O interfaceC24384O = this.userFlow;
        if (interfaceC24384O != null) {
            return interfaceC24384O;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userFlow");
        return null;
    }
}