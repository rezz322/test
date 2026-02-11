package com.fuib.android.spot.presentation.tab.transfers.transferConfirmed;

import Ib.C8463c;
import N7.p0;
import N7.q0;
import N7.u0;
import N7.z0;
import aR.InterfaceC13970a;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.util.I;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.TransferConfirmedFragment;
import com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k;
import com.fuib.android.spot.utility_payment_history.FeatureUtilityPaymentHistory;
import dR.C16700b;
import k8.d;
import kd.C21408O;
import kotlin.Metadata;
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
import o8.C23687j;
import o8.InterfaceC23680c;
import org.jetbrains.annotations.NotNull;
import vY.EnumC28504e;

/* compiled from: TransferConfirmedFragment.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001PB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u000f\u0010#\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010!R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00060K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LdR/z;", "", "<init>", "()V", "LvY/e;", "state", "", "P3", "(LvY/e;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;)V", "R3", "", "templateName", "J3", "(Ljava/lang/String;)V", "S3", "O3", "L3", "x3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "Y0", "()Z", "M1", "o1", "LN7/z0;", "D", "LN7/z0;", "w3", "()LN7/z0;", "setTemplateNameValidator", "(LN7/z0;)V", "templateNameValidator", "Lo8/c;", "E", "Lo8/c;", "v3", "()Lo8/c;", "setFeatureConfig", "(Lo8/c;)V", "featureConfig", "Lcom/fuib/android/spot/presentation/common/widget/f;", "H", "Lcom/fuib/android/spot/presentation/common/widget/f;", "saveTemplateDelegate", "L", "Z", "isSaveLoadingInProgress", "M", "Ljava/lang/String;", "Lcom/fuib/android/spot/presentation/common/util/I;", "Q", "Lcom/fuib/android/spot/presentation/common/util/I;", "templateNameDialogWrapper", "LdR/b;", "V", "LdR/b;", "checkMarkAnimator", "Lkd/O;", "W", "Lkotlin/properties/ReadOnlyProperty;", "u3", "()Lkd/O;", "contentBinding", "Landroidx/lifecycle/H;", "X", "Landroidx/lifecycle/H;", "utilitySaveObserver", "Y", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransferConfirmedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferConfirmedFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,289:1\n76#2:290\n257#3,2:291\n257#3,2:293\n*S KotlinDebug\n*F\n+ 1 TransferConfirmedFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment\n*L\n49#1:290\n199#1:291,2\n201#1:293,2\n*E\n"})
/* loaded from: classes3.dex */
public final class TransferConfirmedFragment extends BackdropFragment<dR.z> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public z0 templateNameValidator;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public InterfaceC23680c featureConfig;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public boolean isSaveLoadingInProgress;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public I templateNameDialogWrapper;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public C16700b checkMarkAnimator;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132423Z = {Reflection.property1(new PropertyReference1Impl(TransferConfirmedFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferConfirmedBinding;", 0))};

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final com.fuib.android.spot.presentation.common.widget.f saveTemplateDelegate = new com.fuib.android.spot.presentation.common.widget.f();

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public String templateName = "";

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21408O.class));

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public InterfaceC14434H<EnumC28504e> utilitySaveObserver = new InterfaceC14434H() { // from class: dR.r
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferConfirmedFragment.U3(this.f143328a, (EnumC28504e) obj);
        }
    };

    /* compiled from: TransferConfirmedFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.TransferConfirmedFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TransferConfirmedFragment a() {
            return new TransferConfirmedFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransferConfirmedFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC28504e.values().length];
            try {
                iArr[EnumC28504e.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC28504e.SAVED_WITH_ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC28504e.SAVED_WITHOUT_ADDRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: TransferConfirmedFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfirmed/TransferConfirmedFragment$c", "LaR/a;", "", NetworkFieldNames.NAME, "", "a", "(Ljava/lang/String;)V", "onDismiss", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC13970a {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f132434b;

        public c(View view) {
            this.f132434b = view;
        }

        public static final void d(TransferConfirmedFragment transferConfirmedFragment) {
            transferConfirmedFragment.h1();
        }

        public static final Unit e(TransferConfirmedFragment transferConfirmedFragment) {
            transferConfirmedFragment.u3().f159623u.setVisibility(0);
            transferConfirmedFragment.J3(transferConfirmedFragment.templateName);
            return Unit.INSTANCE;
        }

        @Override // aR.InterfaceC13970a
        public void a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            TransferConfirmedFragment.this.templateName = name;
            I i11 = TransferConfirmedFragment.this.templateNameDialogWrapper;
            if (i11 != null) {
                i11.F();
            }
            if (TransferConfirmedFragment.this.getView() != null) {
                MorphingButton morphingButton = TransferConfirmedFragment.this.u3().f159609g;
                final TransferConfirmedFragment transferConfirmedFragment = TransferConfirmedFragment.this;
                morphingButton.i(new Function0() { // from class: dR.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransferConfirmedFragment.c.e(transferConfirmedFragment);
                    }
                });
            }
        }

        @Override // aR.InterfaceC13970a
        public void onDismiss() {
            View view = this.f132434b;
            final TransferConfirmedFragment transferConfirmedFragment = TransferConfirmedFragment.this;
            view.postDelayed(new Runnable() { // from class: dR.u
                @Override // java.lang.Runnable
                public final void run() {
                    TransferConfirmedFragment.c.d(transferConfirmedFragment);
                }
            }, 50L);
        }
    }

    public static final Unit A3(TransferConfirmedFragment transferConfirmedFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferConfirmedFragment.b1().f(FeatureUtilityPaymentHistory.Input.AllHistory.f133561a);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit B3(TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((dR.z) transferConfirmedFragment.H1()).X();
        return Unit.INSTANCE;
    }

    public static final Unit C3(final TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferConfirmedFragment.u3().f159609g.i(new Function0() { // from class: dR.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransferConfirmedFragment.D3(this.f143317a);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit D3(TransferConfirmedFragment transferConfirmedFragment) {
        transferConfirmedFragment.L3();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E3(TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((dR.z) transferConfirmedFragment.H1()).W();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F3(TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((dR.z) transferConfirmedFragment.H1()).X();
        return Unit.INSTANCE;
    }

    public static final void G3(final TransferConfirmedFragment transferConfirmedFragment, View view) {
        Object tag = transferConfirmedFragment.u3().f159609g.getTag();
        k.Companion companion = k.INSTANCE;
        if (Intrinsics.areEqual(tag, companion.b())) {
            k8.d.INSTANCE.r(d.b.SAVE_AS_TEMPLATE);
            transferConfirmedFragment.templateNameDialogWrapper = C15987s.y(C15987s.f131562a, transferConfirmedFragment.getActivity(), transferConfirmedFragment.templateName, transferConfirmedFragment.w3(), transferConfirmedFragment.new c(view), null, 16, null);
        } else if (Intrinsics.areEqual(tag, companion.a())) {
            transferConfirmedFragment.u3().f159609g.i(new Function0() { // from class: dR.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransferConfirmedFragment.H3(this.f143329a);
                }
            });
        } else if (Intrinsics.areEqual(tag, companion.c())) {
            transferConfirmedFragment.u3().f159609g.i(new Function0() { // from class: dR.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransferConfirmedFragment.I3(this.f143315a);
                }
            });
        }
    }

    public static final Unit H3(TransferConfirmedFragment transferConfirmedFragment) {
        transferConfirmedFragment.u3().f159623u.setVisibility(0);
        transferConfirmedFragment.S3();
        return Unit.INSTANCE;
    }

    public static final Unit I3(TransferConfirmedFragment transferConfirmedFragment) {
        transferConfirmedFragment.u3().f159623u.setVisibility(0);
        transferConfirmedFragment.L3();
        return Unit.INSTANCE;
    }

    public static final void K3(TransferConfirmedFragment transferConfirmedFragment, C8463c c8463c) {
        if (c8463c != null) {
            if (c8463c.e()) {
                transferConfirmedFragment.x3();
            }
            if (c8463c.f()) {
                transferConfirmedFragment.h1();
                C16700b c16700b = transferConfirmedFragment.checkMarkAnimator;
                if (c16700b != null) {
                    c16700b.i();
                }
            }
            if (c8463c.c()) {
                C16700b c16700b2 = transferConfirmedFragment.checkMarkAnimator;
                if (c16700b2 != null) {
                    C16700b.h(c16700b2, false, 1, null);
                }
                transferConfirmedFragment.w1(c8463c.f22009b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N3(TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((dR.z) transferConfirmedFragment.H1()).N();
        return Unit.INSTANCE;
    }

    public static final void Q3(TextView textView) {
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
    }

    public static final void T3(TransferConfirmedFragment transferConfirmedFragment, C8463c c8463c) {
        C16700b c16700b;
        if (c8463c != null) {
            if (c8463c.e()) {
                transferConfirmedFragment.x3();
            }
            if (c8463c.f() && (c16700b = transferConfirmedFragment.checkMarkAnimator) != null) {
                c16700b.i();
            }
            if (c8463c.c()) {
                C16700b c16700b2 = transferConfirmedFragment.checkMarkAnimator;
                if (c16700b2 != null) {
                    c16700b2.g(true);
                }
                transferConfirmedFragment.w1(c8463c.f22009b);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void U3(TransferConfirmedFragment transferConfirmedFragment, EnumC28504e it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i11 = b.$EnumSwitchMapping$0[it.ordinal()];
        if (i11 == 1) {
            MorphingButton.f(transferConfirmedFragment.u3().f159609g, false, 1, null);
            transferConfirmedFragment.u3().f159623u.setVisibility(4);
        } else if (i11 == 2 || i11 == 3) {
            transferConfirmedFragment.R3();
            ((dR.z) transferConfirmedFragment.H1()).O();
            transferConfirmedFragment.h1();
            transferConfirmedFragment.P3(it);
            transferConfirmedFragment.O3(it);
        }
    }

    private final void x3() {
        u3().f159623u.setVisibility(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y3(TransferConfirmedFragment transferConfirmedFragment, k kVar) {
        if (kVar != null) {
            kVar.b(transferConfirmedFragment.u3());
        }
        transferConfirmedFragment.I2();
        if (((Boolean) transferConfirmedFragment.v3().f(C23687j.f168332a.Q2())).booleanValue() && ((dR.z) transferConfirmedFragment.H1()).getIsPaymentForZsu()) {
            transferConfirmedFragment.u3().f159622t.setImageResource(p0.ic_warship);
            transferConfirmedFragment.u3().f159627y.setText(u0._147_fingerprint_auth_alt_pin_header);
            transferConfirmedFragment.u3().f159626x.setText(u0._853_success_screen_successful_status_description);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z3(TransferConfirmedFragment transferConfirmedFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transferConfirmedFragment.u3().f159609g.c();
        ((dR.z) transferConfirmedFragment.H1()).X();
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<dR.z> I1() {
        return dR.z.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J3(String templateName) {
        ((dR.z) H1()).P(templateName).observe(D1(), new InterfaceC14434H() { // from class: dR.j
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransferConfirmedFragment.K3(this.f143320a, (C8463c) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L3() {
        ((dR.z) H1()).Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        LiveData<EnumC28504e> liveDataJ = ((dR.z) H1()).J();
        if (liveDataJ != null) {
            liveDataJ.removeObserver(this.utilitySaveObserver);
        }
        LiveData<EnumC28504e> liveDataJ2 = ((dR.z) H1()).J();
        if (liveDataJ2 != null) {
            liveDataJ2.observe(D1(), this.utilitySaveObserver);
        }
    }

    public final void M3(View view) {
        TextView textView = (TextView) view.findViewById(q0.btn_zsu);
        if (textView != null) {
            com.fuib.android.spot.core_ui.ext.e.b(textView, new Function1() { // from class: dR.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TransferConfirmedFragment.N3(this.f143318a, (View) obj);
                }
            });
        }
    }

    public final void O3(EnumC28504e state) {
        u3().f159611i.setVisibility(8);
        int i11 = b.$EnumSwitchMapping$0[state.ordinal()];
        if (i11 == 2) {
            u3().f159608f.setVisibility(0);
        } else {
            if (i11 != 3) {
                return;
            }
            u3().f159610h.setVisibility(0);
            u3().f159612j.setVisibility(8);
        }
    }

    public final void P3(EnumC28504e state) {
        String string = state == EnumC28504e.SAVED_WITH_ADDRESS ? getString(u0._3693_hh_success_pay_new_hh_save_alert_title) : getString(u0._3692_hh_success_pay_template_save_alert_title);
        Intrinsics.checkNotNull(string);
        final TextView textView = u3().f159599B;
        textView.setText(string);
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(0);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: dR.f
            @Override // java.lang.Runnable
            public final void run() {
                TransferConfirmedFragment.Q3(textView);
            }
        }, 4000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R3() {
        LiveData<EnumC28504e> liveDataJ = ((dR.z) H1()).J();
        if (liveDataJ != null) {
            liveDataJ.removeObserver(this.utilitySaveObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S3() {
        ((dR.z) H1()).Y().observe(D1(), new InterfaceC14434H() { // from class: dR.i
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransferConfirmedFragment.T3(this.f143319a, (C8463c) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        if ((this.saveTemplateDelegate.f() && this.isSaveLoadingInProgress) || this.saveTemplateDelegate.g()) {
            return true;
        }
        return ((dR.z) H1()).M();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public boolean o1() {
        return this.saveTemplateDelegate.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m2();
        ((dR.z) H1()).H().observe(D1(), new InterfaceC14434H() { // from class: dR.d
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransferConfirmedFragment.y3(this.f143314a, (com.fuib.android.spot.presentation.tab.transfers.transferConfirmed.k) obj);
            }
        });
        TextView buttonToTheMoon = u3().f159613k;
        Intrinsics.checkNotNullExpressionValue(buttonToTheMoon, "buttonToTheMoon");
        com.fuib.android.spot.core_ui.ext.e.b(buttonToTheMoon, new Function1() { // from class: dR.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.z3(this.f143321a, (View) obj);
            }
        });
        AppCompatTextView buttonToTheDarkSide = u3().f159612j;
        Intrinsics.checkNotNullExpressionValue(buttonToTheDarkSide, "buttonToTheDarkSide");
        com.fuib.android.spot.core_ui.ext.e.b(buttonToTheDarkSide, new Function1() { // from class: dR.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.B3(this.f143322a, (View) obj);
            }
        });
        AppCompatTextView buttonTemplate = u3().f159611i;
        Intrinsics.checkNotNullExpressionValue(buttonTemplate, "buttonTemplate");
        com.fuib.android.spot.core_ui.ext.e.b(buttonTemplate, new Function1() { // from class: dR.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.C3(this.f143323a, (View) obj);
            }
        });
        AppCompatTextView buttonAddedToAddress = u3().f159608f;
        Intrinsics.checkNotNullExpressionValue(buttonAddedToAddress, "buttonAddedToAddress");
        com.fuib.android.spot.core_ui.ext.e.b(buttonAddedToAddress, new Function1() { // from class: dR.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.E3(this.f143324a, (View) obj);
            }
        });
        AppCompatTextView buttonSavedSeparately = u3().f159610h;
        Intrinsics.checkNotNullExpressionValue(buttonSavedSeparately, "buttonSavedSeparately");
        com.fuib.android.spot.core_ui.ext.e.b(buttonSavedSeparately, new Function1() { // from class: dR.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.F3(this.f143325a, (View) obj);
            }
        });
        M3(view);
        u3().f159609g.setOnClickListener(new View.OnClickListener() { // from class: dR.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransferConfirmedFragment.G3(this.f143326a, view2);
            }
        });
        ConstraintLayout layoutContent = u3().f159619q;
        Intrinsics.checkNotNullExpressionValue(layoutContent, "layoutContent");
        MorphingButton buttonSaveAsTemplate = u3().f159609g;
        Intrinsics.checkNotNullExpressionValue(buttonSaveAsTemplate, "buttonSaveAsTemplate");
        ProgressBar progressBar = u3().f159623u;
        LottieAnimationView ivCheck = u3().f159618p;
        Intrinsics.checkNotNullExpressionValue(ivCheck, "ivCheck");
        Space checkMarkAnchor = u3().f159614l;
        Intrinsics.checkNotNullExpressionValue(checkMarkAnchor, "checkMarkAnchor");
        TextView textSaveAsTemplate = u3().f159625w;
        Intrinsics.checkNotNullExpressionValue(textSaveAsTemplate, "textSaveAsTemplate");
        View textRevealMask = u3().f159624v;
        Intrinsics.checkNotNullExpressionValue(textRevealMask, "textRevealMask");
        View borderSaveAsTemplate = u3().f159605c;
        Intrinsics.checkNotNullExpressionValue(borderSaveAsTemplate, "borderSaveAsTemplate");
        this.checkMarkAnimator = new C16700b(layoutContent, buttonSaveAsTemplate, progressBar, ivCheck, checkMarkAnchor, textSaveAsTemplate, textRevealMask, borderSaveAsTemplate, null, 256, null);
        ((dR.z) H1()).I().b(D1(), new com.fuib.android.spot.data.util.t<>(new Function1() { // from class: dR.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferConfirmedFragment.A3(this.f143327a, (Unit) obj);
            }
        }));
    }

    @NotNull
    public C21408O u3() {
        return (C21408O) this.contentBinding.getValue(this, f132423Z[0]);
    }

    @NotNull
    public final InterfaceC23680c v3() {
        InterfaceC23680c interfaceC23680c = this.featureConfig;
        if (interfaceC23680c != null) {
            return interfaceC23680c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureConfig");
        return null;
    }

    @NotNull
    public final z0 w3() {
        z0 z0Var = this.templateNameValidator;
        if (z0Var != null) {
            return z0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("templateNameValidator");
        return null;
    }
}