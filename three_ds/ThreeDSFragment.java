package com.fuib.android.spot.presentation.tab.three_ds;

import Ha.AbstractC8221b;
import Ha.j;
import Ib.C8463c;
import N7.n0;
import N7.u0;
import NQ.EnumC9800a;
import NQ.EnumC9801b;
import NQ.I;
import NQ.P;
import NQ.ThreeDSPresentation;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC14468p;
import androidx.view.C14476x;
import androidx.view.InterfaceC14434H;
import androidx.view.InterfaceC14475w;
import androidx.view.LiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.fuib.android.spot.core_ui.ext.e;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.PrimaryForm;
import com.fuib.android.spot.presentation.common.util.U;
import com.fuib.android.spot.presentation.tab.three_ds.ThreeDSFragment;
import com.fuib.android.spot.presentation.tab.three_ds.a;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import h70.C19253k;
import h70.E0;
import h70.InterfaceC19229O;
import j8.H;
import java.util.ArrayList;
import java.util.List;
import kd.C21423c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import zP.FormDescriptor;

/* compiled from: ThreeDSFragment.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 X2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R&\u0010F\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010C0B\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER&\u0010H\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010C0B\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER&\u0010J\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010C0B\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER0\u0010P\u001a\u001c\u0012\b\u0012\u00060\u0015j\u0002`L\u0012\b\u0012\u00060\u0015j\u0002`M\u0012\u0004\u0012\u00020\u00050K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Z"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/three_ds/ThreeDSFragment;", "Lcom/fuib/android/spot/presentation/common/form/PrimaryForm;", "LNQ/P;", "<init>", "()V", "", "q3", "", "transferId", "C2", "(Ljava/lang/String;)V", "a3", "j3", "o3", "m3", "k3", "L2", "O2", "M2", "K2", "e3", "", "enable", "d3", "(Z)V", "B2", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LzP/n;", "l1", "()LzP/n;", "Lcom/fuib/android/spot/presentation/tab/three_ds/a;", "w", "Lcom/fuib/android/spot/presentation/tab/three_ds/a;", "G2", "()Lcom/fuib/android/spot/presentation/tab/three_ds/a;", "setDialogsDelegate", "(Lcom/fuib/android/spot/presentation/tab/three_ds/a;)V", "dialogsDelegate", "LNQ/I;", "x", "LNQ/I;", "F2", "()LNQ/I;", "c3", "(LNQ/I;)V", "adapter", "Lkd/c;", "y", "Lkd/c;", "binding", "Landroidx/lifecycle/LiveData;", "LIb/c;", "Ljava/lang/Void;", "z", "Landroidx/lifecycle/LiveData;", "confirmationData", "A", "cancelOperationData", "B", "confirmBySmsOperationData", "Lkotlin/Function2;", "Lcom/fuib/android/spot/presentation/tab/three_ds/isItemsEmpty;", "Lcom/fuib/android/spot/presentation/tab/three_ds/isShowPagerIndicator;", "C", "Lkotlin/jvm/functions/Function2;", "itemRemovedCallback", "D", "Z", "invokedFromBackground", "Lh70/E0;", "E", "Lh70/E0;", "biometricPromptJob", "H", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThreeDSFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreeDSFragment.kt\ncom/fuib/android/spot/presentation/tab/three_ds/ThreeDSFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
/* loaded from: classes3.dex */
public final class ThreeDSFragment extends PrimaryForm<P> {

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: A, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<Void>> cancelOperationData;

    /* renamed from: B, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<Void>> confirmBySmsOperationData;

    /* renamed from: C, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Function2<? super Boolean, ? super Boolean, Unit> itemRemovedCallback = new Function2() { // from class: NQ.D
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ThreeDSFragment.H2(this.f32225a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
        }
    };

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public boolean invokedFromBackground;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public E0 biometricPromptJob;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public a dialogsDelegate;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public I adapter;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public C21423c binding;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<Void>> confirmationData;

    /* compiled from: ThreeDSFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/three_ds/ThreeDSFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/three_ds/ThreeDSFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/three_ds/ThreeDSFragment;", "", "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.three_ds.ThreeDSFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ThreeDSFragment a() {
            return new ThreeDSFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: ThreeDSFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[EnumC9801b.values().length];
            try {
                iArr[EnumC9801b.NOT_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9801b.SHOULD_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9801b.BIOMETRY_AUTHENTICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC9801b.SHOULD_CONFIRM_BY_BIOMETRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[a.EnumC4055a.values().length];
            try {
                iArr2[a.EnumC4055a.MAIN_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[a.EnumC4055a.SEND_SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[a.EnumC4055a.CANCEL_OPERATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnumC9800a.values().length];
            try {
                iArr3[EnumC9800a.CONFIRM_AND_CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[EnumC9800a.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC9800a.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* compiled from: ThreeDSFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132243a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132243a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132243a.invoke(obj);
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
            return this.f132243a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: ThreeDSFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.three_ds.ThreeDSFragment$showBiometricPromptForOperation$1", f = "ThreeDSFragment.kt", i = {}, l = {206}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f132244a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f132246c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f132246c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ThreeDSFragment.this.new d(this.f132246c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f132244a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                P p11 = (P) ThreeDSFragment.this.H1();
                ThreeDSFragment threeDSFragment = ThreeDSFragment.this;
                this.f132244a = 1;
                obj = p11.V(threeDSFragment, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AbstractC8221b abstractC8221b = (AbstractC8221b) obj;
            if (abstractC8221b.d()) {
                ThreeDSFragment.this.C2(this.f132246c);
            } else {
                boolean z11 = abstractC8221b instanceof AbstractC8221b.SeriousFailure;
                if (z11 && ((AbstractC8221b.SeriousFailure) abstractC8221b).getState() == j.LOCKOUT) {
                    ThreeDSFragment.this.o3(this.f132246c);
                } else if (z11 && ((AbstractC8221b.SeriousFailure) abstractC8221b).getState() == j.PERMANENT_LOCKOUT) {
                    ThreeDSFragment threeDSFragment2 = ThreeDSFragment.this;
                    com.fuib.android.spot.presentation.common.fragment.a.q1(threeDSFragment2, threeDSFragment2.getString(u0._443_3ds_confirmation_bio_lock_unlock_device_to_confirm), null, false, null, null, 30, null);
                } else if (z11) {
                    ThreeDSFragment.this.k3(this.f132246c);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void B2() {
        ((P) H1()).Q();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final Unit D2(final ThreeDSFragment threeDSFragment, final String str, C8463c c8463c) {
        if (c8463c.d()) {
            threeDSFragment.g1();
            threeDSFragment.F2().Z(str);
        }
        if (c8463c.c()) {
            threeDSFragment.F2().a0(str);
            threeDSFragment.q3();
            com.fuib.android.spot.presentation.common.fragment.a.q1(threeDSFragment, c8463c.f22009b, null, false, null, null, 30, null);
            threeDSFragment.d3(true);
        }
        if (c8463c.f()) {
            I iF2 = threeDSFragment.F2();
            C21423c c21423c = threeDSFragment.binding;
            if (c21423c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21423c = null;
            }
            ViewPager2 viewPager = c21423c.f159814i;
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            iF2.X(str, viewPager, new Function2() { // from class: NQ.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThreeDSFragment.E2(this.f32335a, str, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E2(ThreeDSFragment threeDSFragment, String str, boolean z11, boolean z12) {
        threeDSFragment.itemRemovedCallback.invoke(Boolean.valueOf(z11), Boolean.valueOf(z12));
        ((P) threeDSFragment.H1()).S(str);
        return Unit.INSTANCE;
    }

    public static final Unit H2(final ThreeDSFragment threeDSFragment, final boolean z11, final boolean z12) {
        final View view = threeDSFragment.getView();
        if (view != null) {
            threeDSFragment.getViewLifecycleOwnerLiveData().observe(threeDSFragment.getViewLifecycleOwner(), new c(new Function1() { // from class: NQ.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ThreeDSFragment.I2(this.f32310a, z12, z11, view, (InterfaceC14475w) obj);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    public static final Unit I2(final ThreeDSFragment threeDSFragment, boolean z11, boolean z12, View view, InterfaceC14475w interfaceC14475w) {
        if (interfaceC14475w.getLifecycle().b().isAtLeast(AbstractC14468p.b.STARTED)) {
            C21423c c21423c = threeDSFragment.binding;
            if (c21423c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21423c = null;
            }
            c21423c.f159812g.setVisibility(z11 ? 0 : 8);
            threeDSFragment.d3(true);
            if (!z12) {
                view.post(new Runnable() { // from class: NQ.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThreeDSFragment.J2(this.f32329a);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static final void J2(ThreeDSFragment threeDSFragment) {
        threeDSFragment.B2();
    }

    public static final void N2(C8463c c8463c) {
    }

    public static final void P2(final ThreeDSFragment threeDSFragment, View view, List list) {
        C21423c c21423c = threeDSFragment.binding;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        c21423c.f159812g.setVisibility(list.size() > 1 ? 0 : 8);
        Intrinsics.checkNotNull(list);
        if (list.isEmpty()) {
            list = null;
        }
        if (list == null) {
            view.post(new Runnable() { // from class: NQ.g
                @Override // java.lang.Runnable
                public final void run() {
                    ThreeDSFragment.Q2(this.f32316a);
                }
            });
            return;
        }
        I iF2 = threeDSFragment.F2();
        List arrayList = TypeIntrinsics.isMutableList(list) ? list : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        iF2.f0(arrayList);
        ThreeDSPresentation threeDSPresentation = (ThreeDSPresentation) CollectionsKt.firstOrNull(list);
        threeDSFragment.invokedFromBackground = threeDSPresentation != null ? threeDSPresentation.getInvokedFromBackground() : false;
    }

    public static final void Q2(ThreeDSFragment threeDSFragment) {
        H.c("ThreeDSFragment", "pending operations are empty on UI, but 3ds form is opened. Is mapping ok?", null, 4, null);
        threeDSFragment.B2();
    }

    public static final void R2(ThreeDSFragment threeDSFragment, Long l11) {
        String transferId;
        ThreeDSPresentation currentItem = threeDSFragment.F2().getCurrentItem();
        if (currentItem == null || (transferId = currentItem.getTransferId()) == null) {
            return;
        }
        threeDSFragment.F2().b0(transferId, l11);
    }

    public static final Unit S2(ThreeDSFragment threeDSFragment, View it) {
        String transferId;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreeDSPresentation currentItem = threeDSFragment.F2().getCurrentItem();
        if (currentItem != null && (transferId = currentItem.getTransferId()) != null) {
            threeDSFragment.a3(transferId);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T2(ThreeDSFragment threeDSFragment, View it) {
        String transferId;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreeDSPresentation currentItem = threeDSFragment.F2().getCurrentItem();
        if (currentItem != null && (transferId = currentItem.getTransferId()) != null) {
            int i11 = b.$EnumSwitchMapping$0[((P) threeDSFragment.H1()).getBiometricConfigurationState().ordinal()];
            if (i11 == 1) {
                threeDSFragment.k3(transferId);
                H.c("ThreeDSFragment", "Biometry Not Available on device, but we on 3ds screen. How is that happened?", null, 4, null);
            } else if (i11 == 2) {
                threeDSFragment.m3(transferId);
            } else if (i11 == 3) {
                threeDSFragment.C2(transferId);
            } else if (i11 != 4) {
                H.p("ThreeDSFragment", "Unknown biometry state on 3ds screen", null, 4, null);
            } else {
                threeDSFragment.j3(transferId);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit U2(final ThreeDSFragment threeDSFragment, View it) {
        final String transferId;
        Intrinsics.checkNotNullParameter(it, "it");
        ThreeDSPresentation currentItem = threeDSFragment.F2().getCurrentItem();
        if (currentItem != null && (transferId = currentItem.getTransferId()) != null) {
            I iF2 = threeDSFragment.F2();
            C21423c c21423c = threeDSFragment.binding;
            if (c21423c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21423c = null;
            }
            ViewPager2 viewPager = c21423c.f159814i;
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            iF2.T(viewPager, transferId, new Function2() { // from class: NQ.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThreeDSFragment.V2(this.f32327a, transferId, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit V2(ThreeDSFragment threeDSFragment, String str, boolean z11, boolean z12) {
        threeDSFragment.itemRemovedCallback.invoke(Boolean.valueOf(z11), Boolean.valueOf(z12));
        ((P) threeDSFragment.H1()).S(str);
        return Unit.INSTANCE;
    }

    public static final View W2(ThreeDSFragment threeDSFragment) {
        C21423c c21423c = threeDSFragment.binding;
        C21423c c21423c2 = null;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        ViewPager2 viewPager = c21423c.f159814i;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        C21423c c21423c3 = threeDSFragment.binding;
        if (c21423c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21423c2 = c21423c3;
        }
        return v.d(viewPager, c21423c2.f159814i.getCurrentItem());
    }

    public static final int X2(ThreeDSFragment threeDSFragment) {
        C21423c c21423c = threeDSFragment.binding;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        return c21423c.f159814i.getCurrentItem();
    }

    public static final Unit Y2(ThreeDSFragment threeDSFragment) {
        threeDSFragment.q3();
        return Unit.INSTANCE;
    }

    public static final void Z2(TabLayout.g gVar, int i11) {
        Intrinsics.checkNotNullParameter(gVar, "<unused var>");
    }

    public static final void b3(C8463c c8463c) {
    }

    private final void d3(boolean enable) {
        C21423c c21423c = this.binding;
        C21423c c21423c2 = null;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        c21423c.f159810e.setVisibility(enable ? 8 : 0);
        C21423c c21423c3 = this.binding;
        if (c21423c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c3 = null;
        }
        c21423c3.f159809d.setEnabled(enable);
        C21423c c21423c4 = this.binding;
        if (c21423c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21423c2 = c21423c4;
        }
        c21423c2.f159807b.setEnabled(enable);
    }

    public static final void f3(final ThreeDSFragment threeDSFragment, EnumC9800a enumC9800a) {
        int i11 = enumC9800a == null ? -1 : b.$EnumSwitchMapping$2[enumC9800a.ordinal()];
        C21423c c21423c = null;
        if (i11 == 1) {
            U.Companion companion = U.INSTANCE;
            C21423c c21423c2 = threeDSFragment.binding;
            if (c21423c2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c21423c = c21423c2;
            }
            U.Companion.o(companion, new View[]{c21423c.f159808c}, new Function0() { // from class: NQ.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreeDSFragment.g3(this.f32332a);
                }
            }, 0L, 4, null);
            return;
        }
        if (i11 == 2) {
            U.Companion companion2 = U.INSTANCE;
            C21423c c21423c3 = threeDSFragment.binding;
            if (c21423c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21423c3 = null;
            }
            TextView textView = c21423c3.f159809d;
            C21423c c21423c4 = threeDSFragment.binding;
            if (c21423c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c21423c = c21423c4;
            }
            U.Companion.o(companion2, new View[]{textView, c21423c.f159807b}, new Function0() { // from class: NQ.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreeDSFragment.h3(this.f32333a);
                }
            }, 0L, 4, null);
            return;
        }
        if (i11 == 3) {
            U.Companion companion3 = U.INSTANCE;
            C21423c c21423c5 = threeDSFragment.binding;
            if (c21423c5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21423c5 = null;
            }
            TextView textView2 = c21423c5.f159809d;
            C21423c c21423c6 = threeDSFragment.binding;
            if (c21423c6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c21423c = c21423c6;
            }
            U.Companion.o(companion3, new View[]{textView2, c21423c.f159808c}, new Function0() { // from class: NQ.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThreeDSFragment.i3(this.f32334a);
                }
            }, 0L, 4, null);
            return;
        }
        U.Companion companion4 = U.INSTANCE;
        C21423c c21423c7 = threeDSFragment.binding;
        if (c21423c7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c7 = null;
        }
        TextView textView3 = c21423c7.f159809d;
        C21423c c21423c8 = threeDSFragment.binding;
        if (c21423c8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c8 = null;
        }
        TextView textView4 = c21423c8.f159807b;
        C21423c c21423c9 = threeDSFragment.binding;
        if (c21423c9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21423c = c21423c9;
        }
        U.Companion.m(companion4, new View[]{textView3, textView4, c21423c.f159808c}, 0L, 2, null);
    }

    public static final Unit g3(ThreeDSFragment threeDSFragment) {
        U.Companion companion = U.INSTANCE;
        C21423c c21423c = threeDSFragment.binding;
        C21423c c21423c2 = null;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        TextView textView = c21423c.f159809d;
        C21423c c21423c3 = threeDSFragment.binding;
        if (c21423c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21423c2 = c21423c3;
        }
        U.Companion.k(companion, new View[]{textView, c21423c2.f159807b}, 0L, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit h3(ThreeDSFragment threeDSFragment) {
        U.Companion companion = U.INSTANCE;
        C21423c c21423c = threeDSFragment.binding;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        U.Companion.k(companion, new View[]{c21423c.f159808c}, 0L, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit i3(ThreeDSFragment threeDSFragment) {
        U.Companion companion = U.INSTANCE;
        C21423c c21423c = threeDSFragment.binding;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        U.Companion.k(companion, new View[]{c21423c.f159807b}, 0L, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit l3(ThreeDSFragment threeDSFragment, String str, a.EnumC4055a btnTypePressed) {
        Intrinsics.checkNotNullParameter(btnTypePressed, "btnTypePressed");
        int i11 = b.$EnumSwitchMapping$1[btnTypePressed.ordinal()];
        if (i11 == 2) {
            threeDSFragment.M2(str);
        } else if (i11 == 3) {
            threeDSFragment.K2(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit n3(ThreeDSFragment threeDSFragment, String str, a.EnumC4055a btnTypePressed) {
        Intrinsics.checkNotNullParameter(btnTypePressed, "btnTypePressed");
        int i11 = b.$EnumSwitchMapping$1[btnTypePressed.ordinal()];
        if (i11 == 1) {
            threeDSFragment.L2();
        } else if (i11 == 2) {
            threeDSFragment.M2(str);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            threeDSFragment.K2(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit p3(ThreeDSFragment threeDSFragment, String str, a.EnumC4055a btnTypePressed) {
        Intrinsics.checkNotNullParameter(btnTypePressed, "btnTypePressed");
        int i11 = b.$EnumSwitchMapping$1[btnTypePressed.ordinal()];
        if (i11 == 1) {
            threeDSFragment.O2(str);
        } else if (i11 == 2) {
            threeDSFragment.M2(str);
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            threeDSFragment.K2(str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit r3(final ThreeDSFragment threeDSFragment, final ThreeDSPresentation threeDSPresentation) {
        E0 e02 = threeDSFragment.biometricPromptJob;
        if (e02 != null) {
            E0.a.a(e02, null, 1, null);
        }
        threeDSFragment.G2().i();
        threeDSFragment.F2().U(threeDSPresentation.getTransferId(), new Function0() { // from class: NQ.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreeDSFragment.s3(this.f32330a, threeDSPresentation);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s3(ThreeDSFragment threeDSFragment, ThreeDSPresentation threeDSPresentation) {
        ((P) threeDSFragment.H1()).U(threeDSPresentation.getTransferId());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t3(ThreeDSFragment threeDSFragment, ThreeDSPresentation threeDSPresentation) {
        ((P) threeDSFragment.H1()).U(threeDSPresentation.getTransferId());
        H.c("ThreeDSFragment", "Wrong date parsing for timer, expirationDate = " + threeDSPresentation.getExpirationTime() + ", now = " + DateTime.now(), null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C2(final String transferId) {
        LiveData<C8463c<Void>> liveData = this.confirmationData;
        if (liveData != null) {
            liveData.removeObservers(D1());
        }
        this.confirmationData = ((P) H1()).R(transferId);
        ((P) H1()).a0();
        LiveData<C8463c<Void>> liveData2 = this.confirmationData;
        if (liveData2 != null) {
            liveData2.observe(D1(), new c(new Function1() { // from class: NQ.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ThreeDSFragment.D2(this.f32303a, transferId, (C8463c) obj);
                }
            }));
        }
        d3(false);
    }

    @NotNull
    public final I F2() {
        I i11 = this.adapter;
        if (i11 != null) {
            return i11;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    @NotNull
    public final a G2() {
        a aVar = this.dialogsDelegate;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogsDelegate");
        return null;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<P> I1() {
        return P.class;
    }

    public final void K2(String transferId) {
        a3(transferId);
    }

    public final void L2() {
        Intent intent = new Intent("android.settings.SECURITY_SETTINGS");
        intent.setFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        startActivityForResult(intent, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M2(String transferId) {
        LiveData<C8463c<Void>> liveData = this.confirmBySmsOperationData;
        if (liveData != null) {
            liveData.removeObservers(D1());
        }
        LiveData<C8463c<Void>> liveDataT = ((P) H1()).T(transferId);
        this.confirmBySmsOperationData = liveDataT;
        if (liveDataT != null) {
            liveDataT.observe(D1(), new InterfaceC14434H() { // from class: NQ.q
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    ThreeDSFragment.N2((C8463c) obj);
                }
            });
        }
    }

    public final void O2(String transferId) {
        j3(transferId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a3(String transferId) {
        LiveData<C8463c<Void>> liveData = this.cancelOperationData;
        if (liveData != null) {
            liveData.removeObservers(D1());
        }
        LiveData<C8463c<Void>> liveDataP = ((P) H1()).P(transferId);
        this.cancelOperationData = liveDataP;
        if (liveDataP != null) {
            liveDataP.observe(D1(), new InterfaceC14434H() { // from class: NQ.j
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    ThreeDSFragment.b3((C8463c) obj);
                }
            });
        }
        d3(false);
        I iF2 = F2();
        C21423c c21423c = this.binding;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        ViewPager2 viewPager = c21423c.f159814i;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        iF2.S(viewPager, transferId, this.itemRemovedCallback);
    }

    public final void c3(@NotNull I i11) {
        Intrinsics.checkNotNullParameter(i11, "<set-?>");
        this.adapter = i11;
    }

    public final void e3() {
        F2().N().observe(D1(), new InterfaceC14434H() { // from class: NQ.k
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                ThreeDSFragment.f3(this.f32321a, (EnumC9800a) obj);
            }
        });
    }

    public final void j3(String transferId) {
        this.biometricPromptJob = C19253k.d(C14476x.a(this), null, null, new d(transferId, null), 3, null);
    }

    public final void k3(final String transferId) {
        G2().j(getActivity(), new Function1() { // from class: NQ.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.l3(this.f32322a, transferId, (a.EnumC4055a) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        ((P) H1()).Q();
        return super.l1();
    }

    public final void m3(final String transferId) {
        G2().m(getActivity(), new Function1() { // from class: NQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.n3(this.f32314a, transferId, (a.EnumC4055a) obj);
            }
        });
    }

    public final void o3(final String transferId) {
        G2().q(getActivity(), new Function1() { // from class: NQ.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.p3(this.f32324a, transferId, (a.EnumC4055a) obj);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C21423c c21423cInflate = C21423c.inflate(inflater, container, false);
        this.binding = c21423cInflate;
        if (c21423cInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423cInflate = null;
        }
        return c21423cInflate.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentActivity activity;
        getViewLifecycleOwnerLiveData().removeObservers(getViewLifecycleOwner());
        ((P) H1()).a0();
        super.onDestroyView();
        if (!this.invokedFromBackground || (activity = getActivity()) == null) {
            return;
        }
        activity.finishAndRemoveTask();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        X0(n0._3ds_status_bar);
        C21423c c21423c = this.binding;
        C21423c c21423c2 = null;
        if (c21423c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c = null;
        }
        ViewPager2 viewPager = c21423c.f159814i;
        Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        c3(new I(viewPager, layoutInflater, new Function0() { // from class: NQ.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreeDSFragment.W2(this.f32302a);
            }
        }, new Function0() { // from class: NQ.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(ThreeDSFragment.X2(this.f32326a));
            }
        }, new Function0() { // from class: NQ.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreeDSFragment.Y2(this.f32337a);
            }
        }));
        e3();
        C21423c c21423c3 = this.binding;
        if (c21423c3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c3 = null;
        }
        c21423c3.f159814i.setAdapter(F2());
        C21423c c21423c4 = this.binding;
        if (c21423c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c4 = null;
        }
        TabLayout tabLayout = c21423c4.f159812g;
        C21423c c21423c5 = this.binding;
        if (c21423c5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c5 = null;
        }
        new com.google.android.material.tabs.b(tabLayout, c21423c5.f159814i, new b.InterfaceC4149b() { // from class: NQ.x
            @Override // com.google.android.material.tabs.b.InterfaceC4149b
            public final void a(TabLayout.g gVar, int i11) {
                ThreeDSFragment.Z2(gVar, i11);
            }
        }).a();
        ((P) H1()).L().observe(D1(), new InterfaceC14434H() { // from class: NQ.y
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                ThreeDSFragment.P2(this.f32338a, view, (List) obj);
            }
        });
        ((P) H1()).N().observe(D1(), new InterfaceC14434H() { // from class: NQ.z
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                ThreeDSFragment.R2(this.f32340a, (Long) obj);
            }
        });
        C21423c c21423c6 = this.binding;
        if (c21423c6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c6 = null;
        }
        TextView buttonCancel = c21423c6.f159807b;
        Intrinsics.checkNotNullExpressionValue(buttonCancel, "buttonCancel");
        e.b(buttonCancel, new Function1() { // from class: NQ.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.S2(this.f32222a, (View) obj);
            }
        });
        C21423c c21423c7 = this.binding;
        if (c21423c7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21423c7 = null;
        }
        TextView buttonConfirm = c21423c7.f159809d;
        Intrinsics.checkNotNullExpressionValue(buttonConfirm, "buttonConfirm");
        e.b(buttonConfirm, new Function1() { // from class: NQ.B
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.T2(this.f32223a, (View) obj);
            }
        });
        C21423c c21423c8 = this.binding;
        if (c21423c8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21423c2 = c21423c8;
        }
        TextView buttonClose = c21423c2.f159808c;
        Intrinsics.checkNotNullExpressionValue(buttonClose, "buttonClose");
        e.b(buttonClose, new Function1() { // from class: NQ.C
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ThreeDSFragment.U2(this.f32224a, (View) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q3() {
        final ThreeDSPresentation currentItem = F2().getCurrentItem();
        if (currentItem == null || !currentItem.u()) {
            return;
        }
        ((P) H1()).W(currentItem.getExpirationTime(), new Function0() { // from class: NQ.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreeDSFragment.r3(this.f32317a, currentItem);
            }
        }, new Function0() { // from class: NQ.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ThreeDSFragment.t3(this.f32319a, currentItem);
            }
        });
    }
}