package com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferSetup;

import Ib.C8463c;
import N7.q0;
import N7.u0;
import PQ.E;
import am.C14213x;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import cR.AbstractC15482b;
import cR.C15481a;
import cR.EnumC15483c;
import cR.X;
import cR.r;
import com.fuib.android.spot.data.db.entities.payments.ExchangeAmounts;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.data.vo.PaymentFlowErrors;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.common.widget.f;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferSetup.TransferSetupFragment;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import j8.H;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import k8.d;
import kb.C21390a;
import kd.C21413U;
import kd.P0;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vY.PaymentDescriptor;

/* compiled from: TransferSetupFragment.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u0089\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u008a\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\r\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0019\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010\u001aJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010\u0013J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010\u0013J\u000f\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030+H\u0014¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u00010/H\u0017¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000bH\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u000bH\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u000bH\u0016¢\u0006\u0004\b5\u0010\u0005J\u000f\u00106\u001a\u00020\u000bH\u0016¢\u0006\u0004\b6\u0010\u0005J\u000f\u00107\u001a\u00020\u0010H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000bH\u0016¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b:\u0010\u0005J#\u0010?\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u000bH\u0016¢\u0006\u0004\bA\u0010\u0005J\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020=H\u0014¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\bE\u0010*R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0016\u0010M\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010P\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010S\u001a\u00020=8\u0002X\u0082D¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010_\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR$\u0010f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060d\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010^R\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010HR \u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060d0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010bR$\u0010p\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010d0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010bR\u0016\u0010q\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010aR\u001b\u0010w\u001a\u00020r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010vR\u001a\u0010|\u001a\u00020x8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b,\u0010y\u001a\u0004\bz\u0010{R7\u0010\u0082\u0001\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010d\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010^\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R&\u0010\u0084\u0001\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010d0`8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010bR\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018TX\u0094\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008b\u0001"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment;", "LvY/f;", "LcR/X;", "<init>", "()V", "Lcom/fuib/android/spot/data/db/entities/payments/ExchangeAmounts;", "amounts", "LPQ/E$b;", "reason", "Lkotlin/Function0;", "", "onConfirmedClick", "O4", "(Lcom/fuib/android/spot/data/db/entities/payments/ExchangeAmounts;LPQ/E$b;Lkotlin/jvm/functions/Function0;)V", "L4", "", "isFeeRequired", "I4", "(Z)V", "V4", "isOpenDialog", "s4", "LcR/b;", "commission", "S4", "(LcR/b;)V", "U4", "T4", "r4", "", "fee", "Landroid/text/SpannableString;", "o4", "(J)Landroid/text/SpannableString;", "p4", "isEnable", "M4", "toCollapse", "N4", "Landroid/view/View;", "w3", "()Landroid/view/View;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "M1", "O1", "onDestroyView", "I3", "j2", "()Z", "i3", "g3", "", CrashHianalyticsData.MESSAGE, "", "errorCode", "h3", "(Ljava/lang/String;Ljava/lang/Integer;)V", "onPause", "state", "m1", "(I)V", "G1", "Landroid/os/Handler;", "H", "Landroid/os/Handler;", "calculateFeeHandler", "L", "confirmationDialogHandler", "M", "knownFeeHandler", "Q", "J", "delayBeforeFeeBecomeKnown", "V", "I", "maxCommentLength", "LcR/r;", "W", "LcR/r;", "cvvFeeDialogDelegate", "LcR/c;", "X", "LcR/c;", "confirmationState", "Landroidx/lifecycle/LiveData;", "Y", "Landroidx/lifecycle/LiveData;", "feeCalculationPossibilityData", "Landroidx/lifecycle/H;", "Z", "Landroidx/lifecycle/H;", "feeCalcPossibilityObserver", "LIb/c;", "B1", "currencyRateChangeData", "LPQ/E;", "C1", "LPQ/E;", "confirmationFragment", "D1", "dialogConfirmationHandler", "E1", "onCurrencyRateChangeObserver", "F1", "feeObserver", "isTransferInProgress", "Lkd/U;", "H1", "Lkotlin/properties/ReadOnlyProperty;", "n4", "()Lkd/U;", "contentBinding", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "x3", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "commonContentBinding", "J1", "getProceed", "()Landroidx/lifecycle/LiveData;", "setProceed", "(Landroidx/lifecycle/LiveData;)V", "proceed", "K1", "proceedObserver", "Lkd/P0;", "A3", "()Lkd/P0;", "layoutContentBinding", "L1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransferSetupFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferSetupFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,536:1\n76#2:537\n1863#3,2:538\n1863#3,2:543\n1#4:540\n257#5,2:541\n*S KotlinDebug\n*F\n+ 1 TransferSetupFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment\n*L\n117#1:537\n233#1:538,2\n400#1:543,2\n177#1:541,2\n*E\n"})
/* loaded from: classes3.dex */
public class TransferSetupFragment extends AbstractRequisitesFragment<PaymentDescriptor, X> {

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<ExchangeAmounts>> currencyRateChangeData;

    /* renamed from: G1, reason: collision with root package name and from kotlin metadata */
    public boolean isTransferInProgress;

    /* renamed from: J1, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<PaymentDescriptor>> proceed;

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    public EnumC15483c confirmationState;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public LiveData<Boolean> feeCalculationPossibilityData;

    /* renamed from: M1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132397M1 = {Reflection.property1(new PropertyReference1Impl(TransferSetupFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferSetupBinding;", 0))};

    /* renamed from: L1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Handler calculateFeeHandler = new Handler();

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Handler confirmationDialogHandler = new Handler();

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Handler knownFeeHandler = new Handler();

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public long delayBeforeFeeBecomeKnown = 500;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public final int maxCommentLength = 160;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final r cvvFeeDialogDelegate = new r();

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<Boolean> feeCalcPossibilityObserver = new InterfaceC14434H() { // from class: cR.G
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferSetupFragment.l4(this.f80871a, (Boolean) obj);
        }
    };

    /* renamed from: C1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public E confirmationFragment = new E();

    /* renamed from: D1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Handler dialogConfirmationHandler = new Handler();

    /* renamed from: E1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<ExchangeAmounts>> onCurrencyRateChangeObserver = new InterfaceC14434H() { // from class: cR.H
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferSetupFragment.A4(this.f80872a, (C8463c) obj);
        }
    };

    /* renamed from: F1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<AbstractC15482b>> feeObserver = new InterfaceC14434H() { // from class: cR.I
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferSetupFragment.m4(this.f80873a, (C8463c) obj);
        }
    };

    /* renamed from: H1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21413U.class));

    /* renamed from: I1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractRequisitesFragment.a commonContentBinding = new c();

    /* renamed from: K1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<PaymentDescriptor>> proceedObserver = new InterfaceC14434H() { // from class: cR.J
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TransferSetupFragment.K4(this.f80874a, (C8463c) obj);
        }
    };

    /* compiled from: TransferSetupFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.transferSetup.TransferSetupFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TransferSetupFragment a() {
            return new TransferSetupFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransferSetupFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC15483c.values().length];
            try {
                iArr[EnumC15483c.CVV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15483c.FEE_LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15483c.FEE_CONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC15483c.FEE_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC15483c.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PaymentFlowErrors.values().length];
            try {
                iArr2[PaymentFlowErrors.EMPTY_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PaymentFlowErrors.EMPTY_DESTINATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PaymentFlowErrors.EMPTY_AMOUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PaymentFlowErrors.TOO_BIG_AMOUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PaymentFlowErrors.EMPTY_CVV.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PaymentFlowErrors.EMPTY_COMMISSION.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[PaymentFlowErrors.CURRENCY_RATE_CHANGED.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: TransferSetupFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfiguration/transferSetup/TransferSetupFragment$c", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "a", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "buttonProceed", "Landroid/view/View;", "b", "()Landroid/view/View;", "nameBg", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements AbstractRequisitesFragment.a {
        public c() {
        }

        @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment.a
        public ExtendableFAB a() {
            ExtendableFAB buttonProceed = TransferSetupFragment.this.n4().f159729c;
            Intrinsics.checkNotNullExpressionValue(buttonProceed, "buttonProceed");
            return buttonProceed;
        }

        @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment.a
        public View b() {
            return null;
        }
    }

    /* compiled from: TransferSetupFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132418a;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132418a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132418a.invoke(obj);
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
            return this.f132418a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A4(final TransferSetupFragment transferSetupFragment, C8463c res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (res.e()) {
            transferSetupFragment.M4(true);
            transferSetupFragment.G3();
        }
        if (!res.f() || transferSetupFragment.confirmationFragment.isAdded()) {
            return;
        }
        ((X) transferSetupFragment.H1()).u1().observe(transferSetupFragment.D1(), transferSetupFragment.feeObserver);
        ExchangeAmounts exchangeAmounts = (ExchangeAmounts) res.f22010c;
        if (exchangeAmounts != null) {
            transferSetupFragment.O4(exchangeAmounts, E.Companion.b(E.INSTANCE, true, null, false, 6, null), new Function0() { // from class: cR.K
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransferSetupFragment.B4(this.f80875a);
                }
            });
        }
    }

    public static final Unit B4(TransferSetupFragment transferSetupFragment) {
        J4(transferSetupFragment, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final void C4(TransferSetupFragment transferSetupFragment, EnumC15483c enumC15483c) {
        transferSetupFragment.confirmationState = enumC15483c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D4(TransferSetupFragment transferSetupFragment, C8463c c8463c) {
        ExchangeAmounts exchangeAmounts;
        if (!v.g(c8463c != null ? Boolean.valueOf(c8463c.f()) : null) || c8463c == null || (exchangeAmounts = (ExchangeAmounts) c8463c.f22010c) == null) {
            return;
        }
        ((X) transferSetupFragment.H1()).F1();
        P4(transferSetupFragment, exchangeAmounts, E.INSTANCE.a(false, Boolean.valueOf(((X) transferSetupFragment.H1()).C1()), exchangeAmounts.isLimitExceeded()), null, 4, null);
    }

    public static final void E4(TransferSetupFragment transferSetupFragment, View view) {
        H4(transferSetupFragment);
    }

    public static final void F4(TransferSetupFragment transferSetupFragment, View view) {
        H4(transferSetupFragment);
    }

    public static final Unit G4(TransferSetupFragment transferSetupFragment, Boolean bool) {
        TextView tvTermsDescription = transferSetupFragment.n4().f159731e.f159647H;
        Intrinsics.checkNotNullExpressionValue(tvTermsDescription, "tvTermsDescription");
        tvTermsDescription.setVisibility(bool.booleanValue() ? 0 : 8);
        if (bool.booleanValue()) {
            C14213x.m(tvTermsDescription);
        }
        return Unit.INSTANCE;
    }

    public static final void H4(TransferSetupFragment transferSetupFragment) {
        C15987s.A(C15987s.f131562a, transferSetupFragment.getActivity(), Integer.valueOf(u0.common_attention_word), Integer.valueOf(u0._310_ce_amount_changed_info_button), null, null, false, null, 120, null);
    }

    public static /* synthetic */ void J4(TransferSetupFragment transferSetupFragment, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: proceed");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        transferSetupFragment.I4(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void K4(TransferSetupFragment transferSetupFragment, C8463c c8463c) {
        PaymentDescriptor paymentDescriptor;
        PaymentDescriptor paymentDescriptor2;
        Set<PaymentFlowErrors> setG;
        Set<PaymentFlowErrors> setG2;
        transferSetupFragment.n1();
        if (c8463c != null) {
            boolean z11 = false;
            if (c8463c.d()) {
                transferSetupFragment.H3();
                transferSetupFragment.M4(false);
            }
            if (c8463c.f() || c8463c.c()) {
                transferSetupFragment.V0();
                transferSetupFragment.M4(true);
                transferSetupFragment.G3();
                PaymentDescriptor paymentDescriptor3 = (PaymentDescriptor) c8463c.f22010c;
                if (paymentDescriptor3 == null || (setG = paymentDescriptor3.g()) == null || !(!setG.isEmpty())) {
                    if (c8463c.c()) {
                        ((X) transferSetupFragment.H1()).L1(Integer.valueOf(c8463c.f22011d), c8463c.f22009b);
                        a.f1(transferSetupFragment, c8463c.f22009b, Integer.valueOf(c8463c.f22011d), null, 4, null);
                        transferSetupFragment.M4(true);
                        return;
                    }
                    if (c8463c.f() && (paymentDescriptor2 = (PaymentDescriptor) c8463c.f22010c) != null && paymentDescriptor2.C()) {
                        z11 = true;
                    }
                    if (c8463c.f() && (paymentDescriptor = (PaymentDescriptor) c8463c.f22010c) != null && paymentDescriptor.z()) {
                        ((X) transferSetupFragment.H1()).m1();
                        return;
                    } else if (z11) {
                        transferSetupFragment.o3(Boolean.TRUE);
                        return;
                    } else {
                        ((X) transferSetupFragment.H1()).Y1();
                        return;
                    }
                }
                ((X) transferSetupFragment.H1()).L1(Integer.valueOf(c8463c.f22011d), c8463c.f22009b);
                PaymentDescriptor paymentDescriptor4 = (PaymentDescriptor) c8463c.f22010c;
                if (paymentDescriptor4 == null || (setG2 = paymentDescriptor4.g()) == null) {
                    return;
                }
                Iterator<T> it = setG2.iterator();
                while (it.hasNext()) {
                    switch (b.$EnumSwitchMapping$1[((PaymentFlowErrors) it.next()).ordinal()]) {
                        case 1:
                            TextView btnFrom = transferSetupFragment.A3().f159651d;
                            Intrinsics.checkNotNullExpressionValue(btnFrom, "btnFrom");
                            transferSetupFragment.C3(btnFrom);
                            a.q1(transferSetupFragment, transferSetupFragment.getString(u0.transfer_err_empty_src), null, false, null, null, 30, null);
                            break;
                        case 2:
                            TextView btnToAcc = transferSetupFragment.A3().f159652e;
                            Intrinsics.checkNotNullExpressionValue(btnToAcc, "btnToAcc");
                            transferSetupFragment.C3(btnToAcc);
                            TextView btnToCard = transferSetupFragment.A3().f159653f;
                            Intrinsics.checkNotNullExpressionValue(btnToCard, "btnToCard");
                            transferSetupFragment.C3(btnToCard);
                            a.q1(transferSetupFragment, transferSetupFragment.getString(u0.transfer_err_empty_dst), null, false, null, null, 30, null);
                            break;
                        case 3:
                            transferSetupFragment.D3(transferSetupFragment.v3());
                            a.q1(transferSetupFragment, transferSetupFragment.getString(u0.transfer_err_empty_amount), null, false, null, null, 30, null);
                            break;
                        case 4:
                            transferSetupFragment.D3(transferSetupFragment.v3());
                            a.q1(transferSetupFragment, transferSetupFragment.getString(u0.transfer_err_too_big_amount), null, false, null, null, 30, null);
                            break;
                        case 5:
                            ((X) transferSetupFragment.H1()).H1();
                            t4(transferSetupFragment, false, 1, null);
                            break;
                        case 6:
                            k8.d.INSTANCE.r(d.b.SEND_MONEY_FEE_NOT_CALC);
                            ((X) transferSetupFragment.H1()).O1();
                            if (!((X) transferSetupFragment.H1()).D1()) {
                                break;
                            } else {
                                t4(transferSetupFragment, false, 1, null);
                                break;
                            }
                        case 7:
                            ((X) transferSetupFragment.H1()).u1().removeObserver(transferSetupFragment.feeObserver);
                            transferSetupFragment.H3();
                            transferSetupFragment.M4(false);
                            LiveData<C8463c<ExchangeAmounts>> liveData = transferSetupFragment.currencyRateChangeData;
                            if (liveData != null) {
                                liveData.removeObservers(transferSetupFragment.D1());
                            }
                            LiveData<C8463c<ExchangeAmounts>> liveDataM1 = ((X) transferSetupFragment.H1()).M1();
                            transferSetupFragment.currencyRateChangeData = liveDataM1;
                            if (liveDataM1 == null) {
                                break;
                            } else {
                                liveDataM1.observe(transferSetupFragment.D1(), transferSetupFragment.onCurrencyRateChangeObserver);
                                break;
                            }
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
        }
    }

    private final void M4(boolean isEnable) {
        this.isTransferInProgress = !isEnable;
        if (getView() != null) {
            n4().f159732f.setVisibility(isEnable ? 8 : 0);
        }
    }

    private final void N4(boolean toCollapse) {
        if (toCollapse) {
            n4().f159729c.Q0();
        } else {
            n4().f159729c.S0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void P4(TransferSetupFragment transferSetupFragment, ExchangeAmounts exchangeAmounts, E.b bVar, Function0 function0, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showConfirmationDialog");
        }
        if ((i11 & 4) != 0) {
            function0 = null;
        }
        transferSetupFragment.O4(exchangeAmounts, bVar, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q4(final TransferSetupFragment transferSetupFragment, ExchangeAmounts exchangeAmounts, E.b bVar, Function0 function0) {
        transferSetupFragment.confirmationFragment.t1(exchangeAmounts);
        if (transferSetupFragment.confirmationFragment.isAdded()) {
            H.c("TransferSetupFragment", "Fragment already added: " + exchangeAmounts, null, 4, null);
            return;
        }
        if (bVar != null) {
            transferSetupFragment.confirmationFragment.w1(bVar);
            transferSetupFragment.confirmationFragment.u1(function0);
            transferSetupFragment.confirmationFragment.v1(new Function0() { // from class: cR.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransferSetupFragment.R4(this.f80950a);
                }
            });
            transferSetupFragment.confirmationFragment.h1(transferSetupFragment.getChildFragmentManager(), "New Currency Info");
        }
        ((X) transferSetupFragment.H1()).Q1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit R4(TransferSetupFragment transferSetupFragment) {
        ((X) transferSetupFragment.H1()).L0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l4(TransferSetupFragment transferSetupFragment, Boolean bool) {
        if (bool != null) {
            if (!bool.booleanValue()) {
                bool = null;
            }
            if (bool != null) {
                ((X) transferSetupFragment.H1()).i1();
                transferSetupFragment.T4();
                return;
            }
        }
        transferSetupFragment.r4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m4(TransferSetupFragment transferSetupFragment, C8463c c8463c) {
        if (c8463c != null) {
            if (c8463c.d()) {
                transferSetupFragment.U4();
            }
            if (c8463c.f()) {
                transferSetupFragment.calculateFeeHandler.removeCallbacksAndMessages(null);
                AbstractC15482b abstractC15482b = (AbstractC15482b) c8463c.f22010c;
                if (abstractC15482b != null) {
                    transferSetupFragment.p4(abstractC15482b);
                }
            } else {
                ((X) transferSetupFragment.H1()).O1();
            }
            if (c8463c.c()) {
                transferSetupFragment.calculateFeeHandler.removeCallbacksAndMessages(null);
                t4(transferSetupFragment, false, 1, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q4(TransferSetupFragment transferSetupFragment) {
        if (!transferSetupFragment.cvvFeeDialogDelegate.f()) {
            ((X) transferSetupFragment.H1()).P1();
        }
        transferSetupFragment.V4();
    }

    public static /* synthetic */ void t4(TransferSetupFragment transferSetupFragment, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invalidateConfirmationDialog");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        transferSetupFragment.s4(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u4(boolean z11, final TransferSetupFragment transferSetupFragment) {
        AbstractC15482b abstractC15482b;
        if (z11 || transferSetupFragment.cvvFeeDialogDelegate.f()) {
            transferSetupFragment.confirmationDialogHandler.removeCallbacksAndMessages(null);
            EnumC15483c enumC15483c = transferSetupFragment.confirmationState;
            if (enumC15483c != null) {
                int i11 = b.$EnumSwitchMapping$0[enumC15483c.ordinal()];
                if (i11 == 1) {
                    if (transferSetupFragment.cvvFeeDialogDelegate.f()) {
                        return;
                    }
                    transferSetupFragment.cvvFeeDialogDelegate.F(new Function1() { // from class: cR.x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TransferSetupFragment.v4(this.f80951a, (String) obj);
                        }
                    }, new Function0() { // from class: cR.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TransferSetupFragment.w4(this.f80952a);
                        }
                    });
                    return;
                }
                if (i11 == 2) {
                    k8.d.INSTANCE.r(d.b.SEND_MONEY_FEE_SKIP);
                    transferSetupFragment.cvvFeeDialogDelegate.Q(new Function0() { // from class: cR.z
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TransferSetupFragment.x4(this.f80953a);
                        }
                    });
                    return;
                }
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return;
                    } else {
                        transferSetupFragment.r4();
                        transferSetupFragment.cvvFeeDialogDelegate.N(new Function0() { // from class: cR.B
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TransferSetupFragment.z4(this.f80866a);
                            }
                        });
                        return;
                    }
                }
                C8463c<AbstractC15482b> value = ((X) transferSetupFragment.H1()).u1().getValue();
                if (value == null || (abstractC15482b = value.f22010c) == null) {
                    return;
                }
                ((X) transferSetupFragment.H1()).P1();
                transferSetupFragment.cvvFeeDialogDelegate.K(transferSetupFragment.o4(abstractC15482b.getAmount()), abstractC15482b, new Function0() { // from class: cR.A
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransferSetupFragment.y4(this.f80865a);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v4(TransferSetupFragment transferSetupFragment, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((X) transferSetupFragment.H1()).G1(value);
        if (((X) transferSetupFragment.H1()).E1()) {
            transferSetupFragment.I4(true);
            transferSetupFragment.cvvFeeDialogDelegate.e();
        } else {
            t4(transferSetupFragment, false, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit w4(TransferSetupFragment transferSetupFragment) {
        transferSetupFragment.cvvFeeDialogDelegate.e();
        return Unit.INSTANCE;
    }

    public static final Unit x4(TransferSetupFragment transferSetupFragment) {
        transferSetupFragment.I4(false);
        transferSetupFragment.cvvFeeDialogDelegate.e();
        return Unit.INSTANCE;
    }

    public static final Unit y4(TransferSetupFragment transferSetupFragment) {
        transferSetupFragment.I4(true);
        transferSetupFragment.cvvFeeDialogDelegate.e();
        return Unit.INSTANCE;
    }

    public static final Unit z4(TransferSetupFragment transferSetupFragment) {
        transferSetupFragment.I4(false);
        transferSetupFragment.cvvFeeDialogDelegate.e();
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    public P0 A3() {
        P0 layoutContent = n4().f159731e;
        Intrinsics.checkNotNullExpressionValue(layoutContent, "layoutContent");
        return layoutContent;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return n4().f159729c.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<X> I1() {
        return X.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    public void I3() {
        J4(this, false, 1, null);
        ((X) H1()).J1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I4(boolean isFeeRequired) {
        String text = A3().f159654g.getText();
        if (text != null) {
            if (text.length() > this.maxCommentLength) {
                return;
            } else {
                ((X) H1()).U0(text);
            }
        }
        Pair<Integer, Integer> pairO0 = ((X) H1()).o0();
        if (pairO0 != null) {
            C15987s.A(C15987s.f131562a, getActivity(), pairO0.getFirst(), pairO0.getSecond(), null, null, false, null, 120, null);
            return;
        }
        Pair<Integer, Integer> pairT0 = ((X) H1()).t0();
        if (pairT0 != null) {
            C15987s.A(C15987s.f131562a, getActivity(), pairT0.getFirst(), pairT0.getSecond(), null, null, false, null, 120, null);
            return;
        }
        A3().f159654g.clearFocus();
        h1();
        LiveData<C8463c<PaymentDescriptor>> liveData = this.proceed;
        if (liveData != null) {
            liveData.removeObserver(this.proceedObserver);
        }
        LiveData<C8463c<PaymentDescriptor>> liveDataR1 = isFeeRequired ? ((X) H1()).R1() : ((X) H1()).S1();
        this.proceed = liveDataR1;
        if (liveDataR1 != null) {
            try {
                liveDataR1.observe(D1(), this.proceedObserver);
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
            }
        }
    }

    public final void L4() {
        View viewFindViewById;
        this.confirmationDialogHandler.removeCallbacksAndMessages(null);
        Iterator it = CollectionsKt.listOf(Integer.valueOf(q0.container_transfer_confirm_action)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (viewFindViewById = activity.findViewById(iIntValue)) != null) {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        if (!this.isTransferInProgress) {
            V0();
        }
        LiveData<Boolean> liveData = this.feeCalculationPossibilityData;
        if (liveData == null) {
            if (liveData != null) {
                liveData.removeObserver(this.feeCalcPossibilityObserver);
            }
            LiveData<Boolean> liveDataX1 = ((X) H1()).x1();
            this.feeCalculationPossibilityData = liveDataX1;
            if (liveDataX1 != null) {
                liveDataX1.observe(D1(), this.feeCalcPossibilityObserver);
            }
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        LiveData<Boolean> liveData = this.feeCalculationPossibilityData;
        if (liveData != null) {
            liveData.removeObservers(D1());
        }
        this.feeCalculationPossibilityData = null;
        this.calculateFeeHandler.removeCallbacksAndMessages(null);
        LiveData<C8463c<ExchangeAmounts>> liveData2 = this.currencyRateChangeData;
        if (liveData2 != null) {
            liveData2.removeObservers(D1());
        }
        n1();
        super.O1();
    }

    public final void O4(final ExchangeAmounts amounts, final E.b reason, final Function0<Unit> onConfirmedClick) {
        this.dialogConfirmationHandler.removeCallbacksAndMessages(null);
        this.dialogConfirmationHandler.post(new Runnable() { // from class: cR.v
            @Override // java.lang.Runnable
            public final void run() {
                TransferSetupFragment.Q4(this.f80946a, amounts, reason, onConfirmedClick);
            }
        });
    }

    public final void S4(AbstractC15482b commission) {
        AppCompatTextView appCompatTextView = A3().f159667t;
        AP.a currencyFormatter = getCurrencyFormatter();
        C21390a.Companion companion = C21390a.INSTANCE;
        appCompatTextView.setText(currencyFormatter.b(companion.t().getCode(), String.valueOf(commission.getAmount())));
        if (commission instanceof C15481a) {
            AppCompatTextView appCompatTextView2 = A3().f159666s;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(u0._1930_cashback_withdrawal_taxes);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(((C15481a) commission).getFeePercent())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appCompatTextView2.setText(str);
        }
        A3().f159669v.setText(getCurrencyFormatter().b(companion.t().getCode(), String.valueOf(commission.getAmount())));
        A3().f159663p.a(0.0f);
        A3().f159664q.a(0.0f);
    }

    public final void T4() {
        A3().f159655h.E0();
        A3().f159656i.E0();
    }

    public final void U4() {
        A3().f159667t.setText("");
        A3().f159669v.setText("");
        A3().f159663p.a(1.0f);
        A3().f159664q.a(1.0f);
    }

    public final void V4() {
        s4(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void g3() {
        super.g3();
        ((X) H1()).Y1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void h3(String message, Integer errorCode) {
        super.h3(message, errorCode);
        ((X) H1()).I1(message, errorCode);
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void i3() {
        M4(true);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public boolean j2() {
        return !this.isTransferInProgress;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state != 1) {
            N4(false);
        } else {
            n4().f159728b.fullScroll(130);
            N4(true);
        }
    }

    @NotNull
    public C21413U n4() {
        return (C21413U) this.contentBinding.getValue(this, f132397M1[0]);
    }

    public final SpannableString o4(long fee) {
        return AP.a.i(getCurrencyFormatter(), C21390a.INSTANCE.t().getCode(), fee, false, 4, null);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        L4();
        super.onDestroyView();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        h1();
        super.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment, com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((X) H1()).u1().observe(D1(), this.feeObserver);
        ((X) H1()).n1().observe(D1(), new InterfaceC14434H() { // from class: cR.s
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransferSetupFragment.C4(this.f80942a, (EnumC15483c) obj);
            }
        });
        LiveData<C8463c<ExchangeAmounts>> liveDataV1 = ((X) H1()).v1();
        if (liveDataV1 != null) {
            liveDataV1.observe(D1(), new InterfaceC14434H() { // from class: cR.C
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    TransferSetupFragment.D4(this.f80867a, (C8463c) obj);
                }
            });
        }
        ((X) H1()).W1();
        ((X) H1()).X1();
        A3().f159661n.setOnClickListener(new View.OnClickListener() { // from class: cR.D
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransferSetupFragment.E4(this.f80868a, view2);
            }
        });
        A3().f159660m.setOnClickListener(new View.OnClickListener() { // from class: cR.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransferSetupFragment.F4(this.f80869a, view2);
            }
        });
        ((X) H1()).z1().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: cR.F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransferSetupFragment.G4(this.f80870a, (Boolean) obj);
            }
        }));
        FragmentActivity activity = getActivity();
        if (activity != null && (viewFindViewById = activity.findViewById(q0.container_transfer_confirm_action)) != null) {
            f.k(this.cvvFeeDialogDelegate, viewFindViewById, 0, 2, null);
            viewFindViewById.setVisibility(0);
            this.cvvFeeDialogDelegate.e();
        }
        R2(((X) H1()).z(getContext()));
    }

    public final void p4(AbstractC15482b commission) {
        this.knownFeeHandler.postDelayed(new Runnable() { // from class: cR.t
            @Override // java.lang.Runnable
            public final void run() {
                TransferSetupFragment.q4(this.f80943a);
            }
        }, this.delayBeforeFeeBecomeKnown);
        S4(commission);
        V4();
    }

    public final void r4() {
        A3().f159667t.setText("");
        A3().f159669v.setText("");
        A3().f159663p.b();
        A3().f159664q.b();
        A3().f159655h.G0();
        A3().f159656i.G0();
    }

    public final void s4(final boolean isOpenDialog) {
        this.confirmationDialogHandler.post(new Runnable() { // from class: cR.u
            @Override // java.lang.Runnable
            public final void run() {
                TransferSetupFragment.u4(isOpenDialog, this);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    public View w3() {
        ConstraintLayout contentWrapper = n4().f159730d;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        return contentWrapper;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    /* renamed from: x3, reason: from getter */
    public AbstractRequisitesFragment.a getCommonContentBinding() {
        return this.commonContentBinding;
    }
}