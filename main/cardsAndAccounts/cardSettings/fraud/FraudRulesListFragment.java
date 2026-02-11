package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import Ib.C8463c;
import Ib.EnumC8464d;
import N7.o0;
import N7.u0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.transition.TransitionSet;
import androidx.view.C14433G;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesListFragment;
import com.fuib.android.spot.presentation.tab.main.deposits.OpenItemComponent;
import com.transitionseverywhere.Fade;
import eQ.C17288b0;
import eQ.C17312n0;
import eQ.C17313o;
import fQ.FraudRulePresentation;
import fQ.FraudRulesPresentation;
import j8.H;
import java.util.ArrayList;
import java.util.List;
import kd.C21451q;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import mQ.OpenItemPresentation;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;
import pb.C24507f;

/* compiled from: FraudRulesListFragment.kt */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001@\u0018\u0000 J2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002KLB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J!\u0010\u0013\u001a\u00020\u00062\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0005R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010/\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010,\u0018\u00010+\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R&\u00103\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010+\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010<\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010\u000b\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006M"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment;", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "LeQ/n0;", "<init>", "()V", "", "P3", "", "accId", "", "cardId", "M3", "(JLjava/lang/String;)V", "L3", "V3", "X3", "Lkotlin/Function0;", "function", "N3", "(Lkotlin/jvm/functions/Function0;)V", "", "isRefreshing", "O3", "(Z)V", "H3", "U3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "i3", "onDestroyView", "LeQ/b0;", "E", "LeQ/b0;", "rulesAdapter", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LfQ/c;", "H", "Landroidx/lifecycle/LiveData;", "rulesData", "Landroidx/lifecycle/G;", "L", "Landroidx/lifecycle/G;", "removeLD", "Landroid/os/Handler;", "M", "Landroid/os/Handler;", "removedHandler", "Q", "Lkotlin/Lazy;", "I3", "()J", "accountId", "V", "J3", "()Ljava/lang/String;", "com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$c", "W", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$c;", "rulesObserver", "Lkd/q;", "X", "Lkotlin/properties/ReadOnlyProperty;", "K3", "()Lkd/q;", "contentBinding", "Y", "b", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFraudRulesListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesListFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n76#2:244\n1#3:245\n*S KotlinDebug\n*F\n+ 1 FraudRulesListFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment\n*L\n84#1:244\n*E\n"})
/* loaded from: classes3.dex */
public final class FraudRulesListFragment extends OtpMainFragment<EnumC23856h, C17312n0> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C17288b0 rulesAdapter;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<FraudRulesPresentation>> rulesData;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public C14433G<C8463c<EnumC23856h>> removeLD;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Handler removedHandler = new Handler();

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy accountId = LazyKt.lazy(new Function0() { // from class: eQ.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(FraudRulesListFragment.F3(this.f144935a));
        }
    });

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy cardId = LazyKt.lazy(new Function0() { // from class: eQ.d0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FraudRulesListFragment.G3(this.f144937a);
        }
    });

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public c rulesObserver = new c();

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21451q.class));

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131996Z = {Reflection.property1(new PropertyReference1Impl(FraudRulesListFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentFraudRulesListBinding;", 0))};

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FraudRulesListFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesListFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FraudRulesListFragment a() {
            return new FraudRulesListFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: FraudRulesListFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\b&\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$b;", "Landroidx/lifecycle/H;", "LIb/c;", "Lob/h;", "", "ruleId", "<init>", "(J)V", "a", "J", "b", "()J", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b implements InterfaceC14434H<C8463c<EnumC23856h>> {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final long ruleId;

        public b(long j11) {
            this.ruleId = j11;
        }

        /* renamed from: b, reason: from getter */
        public final long getRuleId() {
            return this.ruleId;
        }
    }

    /* compiled from: FraudRulesListFragment.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$c", "Landroidx/lifecycle/H;", "LIb/c;", "LfQ/c;", "resource", "", "c", "(LIb/c;)V", "", "LfQ/a;", "rules", "", "isLoading", "e", "(Ljava/util/List;Z)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFraudRulesListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesListFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$rulesObserver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,243:1\n1#2:244\n*E\n"})
    public static final class c implements InterfaceC14434H<C8463c<FraudRulesPresentation>> {

        /* compiled from: FraudRulesListFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EnumC8464d.values().length];
                try {
                    iArr[EnumC8464d.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC8464d.ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC8464d.LOADING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void d(FraudRulesListFragment fraudRulesListFragment, View view) {
            ((C17312n0) fraudRulesListFragment.H1()).a0(fraudRulesListFragment.I3(), fraudRulesListFragment.J3());
        }

        public static /* synthetic */ void f(c cVar, List list, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            cVar.e(list, z11);
        }

        @Override // androidx.view.InterfaceC14434H
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(C8463c<FraudRulesPresentation> resource) {
            List<FraudRulePresentation> arrayList;
            if (resource != null) {
                final FraudRulesListFragment fraudRulesListFragment = FraudRulesListFragment.this;
                if (resource.d()) {
                    C17288b0 c17288b0 = fraudRulesListFragment.rulesAdapter;
                    if (c17288b0 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                        c17288b0 = null;
                    }
                    c17288b0.o0(false);
                }
                int i11 = a.$EnumSwitchMapping$0[resource.f22008a.ordinal()];
                if (i11 == 1) {
                    fraudRulesListFragment.K3().f160113b.setOnClickListener(new View.OnClickListener() { // from class: eQ.k0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            FraudRulesListFragment.c.d(fraudRulesListFragment, view);
                        }
                    });
                    View view = fraudRulesListFragment.getView();
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        com.transitionseverywhere.a.e(viewGroup, new Fade());
                    }
                    fraudRulesListFragment.K3().f160113b.setAlpha(1.0f);
                    FraudRulesPresentation fraudRulesPresentation = resource.f22010c;
                    if (fraudRulesPresentation == null || (arrayList = fraudRulesPresentation.a()) == null) {
                        arrayList = new ArrayList<>();
                    }
                    f(this, arrayList, false, 2, null);
                } else if (i11 == 2) {
                    fraudRulesListFragment.w1(resource.f22009b);
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FraudRulesPresentation fraudRulesPresentation2 = resource.f22010c;
                    if (fraudRulesPresentation2 != null) {
                        e(fraudRulesPresentation2.a(), true);
                    }
                }
                fraudRulesListFragment.O3(resource.d());
            }
        }

        public final void e(List<FraudRulePresentation> rules, boolean isLoading) {
            Intrinsics.checkNotNullParameter(rules, "rules");
            if (!rules.isEmpty()) {
                FraudRulesListFragment.this.X3();
            } else if (!isLoading) {
                FraudRulesListFragment.this.V3();
            }
            C17288b0 c17288b0 = FraudRulesListFragment.this.rulesAdapter;
            if (c17288b0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                c17288b0 = null;
            }
            c17288b0.p0(rules);
        }
    }

    /* compiled from: FraudRulesListFragment.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$d", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesListFragment$b;", "LIb/c;", "Lob/h;", "res", "", "e", "(LIb/c;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends b {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FraudRulesListFragment f132007b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f132008c;

        /* compiled from: FraudRulesListFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EnumC23856h.values().length];
                try {
                    iArr[EnumC23856h.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC23856h.CONFIRMATION_PROCESSING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC23856h.INITIATING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC23856h.INITIATING_ERROR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC23856h.WAITING_ON_CONFIRMATION.ordinal()] = 5;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j11, FraudRulesListFragment fraudRulesListFragment, int i11) {
            super(j11);
            this.f132007b = fraudRulesListFragment;
            this.f132008c = i11;
        }

        public static final void f(FraudRulesListFragment fraudRulesListFragment, int i11) {
            C17288b0 c17288b0 = fraudRulesListFragment.rulesAdapter;
            if (c17288b0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                c17288b0 = null;
            }
            c17288b0.d0(false, i11);
        }

        public static final void g(FraudRulesListFragment fraudRulesListFragment, d dVar) {
            C14433G c14433g = fraudRulesListFragment.removeLD;
            if (c14433g != null) {
                c14433g.removeObserver(dVar);
            }
            C17288b0 c17288b0 = fraudRulesListFragment.rulesAdapter;
            C17288b0 c17288b02 = null;
            if (c17288b0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                c17288b0 = null;
            }
            c17288b0.n0(dVar.getRuleId());
            C17288b0 c17288b03 = fraudRulesListFragment.rulesAdapter;
            if (c17288b03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
            } else {
                c17288b02 = c17288b03;
            }
            if (c17288b02.h() == 0) {
                fraudRulesListFragment.V3();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.view.InterfaceC14434H
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void a(C8463c<EnumC23856h> res) {
            C17288b0 c17288b0;
            C17288b0 c17288b02 = null;
            EnumC23856h enumC23856h = res != null ? res.f22010c : null;
            switch (enumC23856h == null ? -1 : a.$EnumSwitchMapping$0[enumC23856h.ordinal()]) {
                case -1:
                case 1:
                case 2:
                    ((C17312n0) this.f132007b.H1()).f0();
                    return;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 3:
                    C17288b0 c17288b03 = this.f132007b.rulesAdapter;
                    if (c17288b03 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                    } else {
                        c17288b02 = c17288b03;
                    }
                    c17288b02.d0(true, this.f132008c);
                    return;
                case 4:
                    C14433G c14433g = this.f132007b.removeLD;
                    if (c14433g != null) {
                        c14433g.removeObserver(this);
                    }
                    C17288b0 c17288b04 = this.f132007b.rulesAdapter;
                    if (c17288b04 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                    } else {
                        c17288b02 = c17288b04;
                    }
                    c17288b02.d0(false, this.f132008c);
                    this.f132007b.w1(res.f22009b);
                    return;
                case 5:
                    this.f132007b.o3(Boolean.TRUE);
                    View view = this.f132007b.getView();
                    if (view != null) {
                        final FraudRulesListFragment fraudRulesListFragment = this.f132007b;
                        final int i11 = this.f132008c;
                        view.postDelayed(new Runnable() { // from class: eQ.l0
                            @Override // java.lang.Runnable
                            public final void run() {
                                FraudRulesListFragment.d.f(fraudRulesListFragment, i11);
                            }
                        }, 1000L);
                        return;
                    }
                    return;
                case 6:
                    this.f132007b.w1(res.f22009b);
                    return;
                case 7:
                    C17288b0 c17288b05 = this.f132007b.rulesAdapter;
                    if (c17288b05 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                        c17288b0 = null;
                    } else {
                        c17288b0 = c17288b05;
                    }
                    CP.d.b0(c17288b0, this.f132008c, 400L, null, 4, null);
                    Handler handler = this.f132007b.removedHandler;
                    final FraudRulesListFragment fraudRulesListFragment2 = this.f132007b;
                    handler.postDelayed(new Runnable() { // from class: eQ.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            FraudRulesListFragment.d.g(fraudRulesListFragment2, this);
                        }
                    }, 400L);
                    return;
            }
        }
    }

    public static final long F3(FraudRulesListFragment fraudRulesListFragment) {
        Bundle arguments = fraudRulesListFragment.getArguments();
        if (arguments != null) {
            return arguments.getLong("argument_account_id");
        }
        throw new IllegalArgumentException("Account id missed.");
    }

    public static final String G3(FraudRulesListFragment fraudRulesListFragment) {
        String string;
        Bundle arguments = fraudRulesListFragment.getArguments();
        if (arguments == null || (string = arguments.getString("argument_card_id")) == null) {
            throw new IllegalArgumentException("Card id missed.");
        }
        return string;
    }

    public static final Unit M2(View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Q3(FraudRulesListFragment fraudRulesListFragment, long j11) {
        ((C17312n0) fraudRulesListFragment.H1()).c0(Long.valueOf(j11));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit R3(final FraudRulesListFragment fraudRulesListFragment, final int i11, final FraudRulePresentation rule) {
        Intrinsics.checkNotNullParameter(rule, "rule");
        Long id2 = rule.getId();
        if (id2 != null) {
            final long jLongValue = id2.longValue();
            C14433G<C8463c<EnumC23856h>> c14433g = fraudRulesListFragment.removeLD;
            if (c14433g == null || !c14433g.hasObservers()) {
                ((C17312n0) fraudRulesListFragment.H1()).e0();
                C15987s.f131562a.D(fraudRulesListFragment.getActivity(), new Function1() { // from class: eQ.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FraudRulesListFragment.S3(this.f144946a, rule, i11, jLongValue, ((Boolean) obj).booleanValue());
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit S3(FraudRulesListFragment fraudRulesListFragment, FraudRulePresentation fraudRulePresentation, int i11, long j11, boolean z11) {
        if (z11) {
            C24507f c24507fB0 = ((C17312n0) fraudRulesListFragment.H1()).b0(fraudRulePresentation);
            fraudRulesListFragment.removeLD = c24507fB0;
            if (c24507fB0 != null) {
                c24507fB0.observe(fraudRulesListFragment.D1(), new d(j11, fraudRulesListFragment, i11));
            }
            C17288b0 c17288b0 = fraudRulesListFragment.rulesAdapter;
            if (c17288b0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
                c17288b0 = null;
            }
            c17288b0.P(i11);
        }
        ((C17312n0) fraudRulesListFragment.H1()).d0(z11);
        return Unit.INSTANCE;
    }

    public static final void T3(FraudRulesListFragment fraudRulesListFragment) {
        fraudRulesListFragment.L3();
    }

    public static final Unit W3(FraudRulesListFragment fraudRulesListFragment) {
        fraudRulesListFragment.K3().f160115d.setVisibility(4);
        fraudRulesListFragment.K3().f160114c.setVisibility(0);
        fraudRulesListFragment.K3().f160118g.setVisibility(0);
        return Unit.INSTANCE;
    }

    public final void H3() {
        C17288b0 c17288b0 = this.rulesAdapter;
        if (c17288b0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
            c17288b0 = null;
        }
        c17288b0.o0(!K3().f160116e.o());
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C17312n0> I1() {
        return C17312n0.class;
    }

    public final long I3() {
        return ((Number) this.accountId.getValue()).longValue();
    }

    public final String J3() {
        return (String) this.cardId.getValue();
    }

    @NotNull
    public C21451q K3() {
        return (C21451q) this.contentBinding.getValue(this, f131996Z[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L3() {
        LiveData<C8463c<FraudRulesPresentation>> liveData = this.rulesData;
        if (liveData != null) {
            liveData.removeObservers(D1());
        }
        LiveData<C8463c<FraudRulesPresentation>> liveDataY = ((C17312n0) H1()).Y();
        this.rulesData = liveDataY;
        if (liveDataY != null) {
            liveDataY.observe(D1(), this.rulesObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M3(long accId, String cardId) {
        LiveData<C8463c<FraudRulesPresentation>> liveDataZ = ((C17312n0) H1()).Z(accId, cardId);
        this.rulesData = liveDataZ;
        if (liveDataZ != null) {
            liveDataZ.observe(D1(), this.rulesObserver);
        }
    }

    public final void N3(Function0<Unit> function) {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.M0(new androidx.transition.Fade(2));
        transitionSet.M0(new androidx.transition.Fade(1));
        ConstraintLayout constraintLayout = w2().f159825b;
        Intrinsics.checkNotNull(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        androidx.transition.c.b(constraintLayout, transitionSet);
        if (function != null) {
            function.invoke();
        }
    }

    public final void O3(boolean isRefreshing) {
        H.h(null, "current: " + K3().f160116e.o() + " new: " + isRefreshing, null, 5, null);
        if (K3().f160116e.o() != isRefreshing) {
            K3().f160116e.setRefreshing(isRefreshing);
        }
        H3();
    }

    public final void P3() {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            return;
        }
        K3().f160115d.setLayoutManager(new LinearLayoutManager(context));
        RecyclerView recyclerView = K3().f160115d;
        Context context2 = getContext();
        recyclerView.k(new C17313o((context2 == null || (resources = context2.getResources()) == null) ? 0 : resources.getDimensionPixelSize(o0.card_margin_top)));
        RecyclerView rvFraudRules = K3().f160115d;
        Intrinsics.checkNotNullExpressionValue(rvFraudRules, "rvFraudRules");
        this.rulesAdapter = new C17288b0(context, rvFraudRules, new Function1() { // from class: eQ.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FraudRulesListFragment.Q3(this.f144940a, ((Long) obj).longValue());
            }
        }, new Function2() { // from class: eQ.g0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FraudRulesListFragment.R3(this.f144944a, ((Integer) obj).intValue(), (FraudRulePresentation) obj2);
            }
        });
        RecyclerView recyclerView2 = K3().f160115d;
        i iVar = new i();
        iVar.R(false);
        recyclerView2.setItemAnimator(iVar);
        RecyclerView recyclerView3 = K3().f160115d;
        C17288b0 c17288b0 = this.rulesAdapter;
        if (c17288b0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulesAdapter");
            c17288b0 = null;
        }
        recyclerView3.setAdapter(c17288b0);
        K3().f160116e.setOnRefreshListener(new SwipeRefreshLayout.j() { // from class: eQ.h0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
            public final void c() {
                FraudRulesListFragment.T3(this.f144945a);
            }
        });
        K3().f160116e.setColorSchemeResources(W.colorPrimary);
    }

    public final void U3() {
        String string = getString(u0._956_operations_abroad_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    public final void V3() {
        N3(new Function0() { // from class: eQ.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FraudRulesListFragment.W3(this.f144952a);
            }
        });
    }

    public final void X3() {
        if (K3().f160115d.getVisibility() != 0) {
            K3().f160115d.setVisibility(0);
            K3().f160114c.setVisibility(4);
            K3().f160118g.setVisibility(4);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void i3() {
        super.i3();
        C14433G<C8463c<EnumC23856h>> c14433g = this.removeLD;
        if (c14433g != null) {
            c14433g.removeObservers(D1());
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.removedHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OpenItemComponent openItemComponent = K3().f160113b;
        String string = getString(u0._953_operations_abroad_new_period_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(u0._954_operations_abroad_new_period_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(u0._955_operations_abroad_new_period_button_title);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        openItemComponent.G(new OpenItemPresentation(string, string2, string3, new Function1() { // from class: eQ.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FraudRulesListFragment.M2((View) obj);
            }
        }));
        P3();
        M3(I3(), J3());
        U3();
    }
}