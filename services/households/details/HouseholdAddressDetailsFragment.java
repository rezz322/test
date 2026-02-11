package com.fuib.android.spot.presentation.tab.services.households.details;

import BQ.ReminderData;
import Dc.C7158k;
import Dc.o;
import IQ.t;
import Ma.C9606b;
import N7.n0;
import N7.o0;
import N7.u0;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.feature_household_reminder.FeatureHouseholdReminder;
import com.fuib.android.spot.feature_utility_cart.FeatureUtilityCart;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.util.swipeAction.VScrolledControlledLayoutManager;
import com.fuib.android.spot.presentation.common.widget.Dimensions;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.common.widget.w;
import com.fuib.android.spot.presentation.tab.services.households.details.HouseholdAddressDetailsFragment;
import com.fuib.android.spot.utility_payment_history.FeatureUtilityPaymentHistory;
import com.google.android.material.card.MaterialCardView;
import j8.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import kd.C21455s;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import o8.C23687j;
import o8.InterfaceC23680c;
import org.jetbrains.annotations.NotNull;
import wP.AbstractC29078e;
import wQ.HouseHoldPresentation;
import wb.UtilityInvoiceVO;
import xQ.g0;
import xQ.l0;
import xQ.q0;
import yQ.AbstractC30497c;
import yQ.C30501g;
import yQ.EnumC30498d;
import zP.FormDescriptor;

/* compiled from: HouseholdAddressDetailsFragment.kt */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001oB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00072\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J'\u0010 \u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u00020\u0007*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'H\u0014¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0007H\u0016¢\u0006\u0004\b/\u0010\u0004R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010P\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001b\u0010Z\u001a\u00020U8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010\\R\u001b\u0010c\u001a\u00020^8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\"\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00100h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010j¨\u0006p"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LxQ/g0;", "<init>", "()V", "", "positionWithError", "", "R4", "(I)V", "", "LyQ/c;", "allItems", "R3", "(Ljava/util/List;)V", "p4", "", "isActive", "S4", "(Z)V", "Lwb/W;", "selectedInvoices", "allInvoicesCount", "X4", "(Ljava/util/List;I)V", "W4", "T4", "Z3", "T3", "e4", "isShown", "isActiveState", "m4", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Landroid/view/View;", "Lcom/fuib/android/spot/presentation/tab/services/households/details/a;", "tooltipConfig", "U4", "(Landroid/view/View;Lcom/fuib/android/spot/presentation/tab/services/households/details/a;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lo8/c;", "D", "Lo8/c;", "c4", "()Lo8/c;", "setFeatureConfig", "(Lo8/c;)V", "featureConfig", "LIQ/t;", "E", "LIQ/t;", "listPaginationDelegate", "LKP/f;", "H", "LKP/f;", "listControlsDelegate", "LxQ/l0;", "L", "LxQ/l0;", "adapter", "Lcom/fuib/android/spot/presentation/common/util/swipeAction/VScrolledControlledLayoutManager;", "M", "Lcom/fuib/android/spot/presentation/common/util/swipeAction/VScrolledControlledLayoutManager;", "layoutManager", "", "Q", "Ljava/lang/String;", "btnCaption", "V", "btnProcessInvoicesText", "W", "Z", "isDeleteIconActiveState", "LMa/b;", "X", "LMa/b;", "currencyFormatter", "Lkd/s;", "Y", "Lkotlin/properties/ReadOnlyProperty;", "b4", "()Lkd/s;", "contentBinding", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "checkboxSelectAllCheckListener", "LDc/o;", "B1", "Lkotlin/Lazy;", "d4", "()LDc/o;", "tooltipManager", "Landroidx/recyclerview/widget/n;", "C1", "Landroidx/recyclerview/widget/n;", "itemTouchHelper", "Landroidx/lifecycle/H;", "D1", "Landroidx/lifecycle/H;", "invoicesObserver", "E1", "loadingObserver", "F1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseholdAddressDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseholdAddressDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Currency.kt\ncom/fuib/android/spot/common_types/Currency$Companion\n+ 6 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,468:1\n440#1,2:499\n443#1:503\n440#1,4:508\n440#1,4:514\n440#1,4:518\n440#1,4:522\n76#2:469\n774#3:470\n865#3,2:471\n1863#3,2:473\n774#3:475\n865#3,2:476\n774#3:478\n865#3,2:479\n1557#3:481\n1628#3,3:482\n774#3:486\n865#3,2:487\n1#4:485\n66#5:489\n65#5:490\n257#6,2:491\n257#6,2:493\n257#6,2:495\n257#6,2:497\n257#6,2:501\n257#6,2:504\n257#6,2:506\n257#6,2:512\n*S KotlinDebug\n*F\n+ 1 HouseholdAddressDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment\n*L\n83#1:499,2\n83#1:503\n167#1:508,4\n341#1:514,4\n369#1:518,4\n365#1:522,4\n59#1:469\n125#1:470\n125#1:471,2\n125#1:473,2\n128#1:475\n128#1:476,2\n129#1:478\n129#1:479,2\n129#1:481\n129#1:482,3\n296#1:486\n296#1:487,2\n301#1:489\n301#1:490\n310#1:491,2\n311#1:493,2\n318#1:495,2\n417#1:497,2\n112#1:501,2\n79#1:504,2\n80#1:506,2\n260#1:512,2\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseholdAddressDetailsFragment extends BackdropFragment<g0> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public InterfaceC23680c featureConfig;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public t listPaginationDelegate;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public KP.f listControlsDelegate;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public l0 adapter;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public VScrolledControlledLayoutManager layoutManager;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public String btnCaption;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public String btnProcessInvoicesText;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public boolean isDeleteIconActiveState;

    /* renamed from: G1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132095G1 = {Reflection.property1(new PropertyReference1Impl(HouseholdAddressDetailsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhAddressDetailsBinding;", 0))};

    /* renamed from: F1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C9606b currencyFormatter = C9606b.f30650a;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21455s.class));

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final CompoundButton.OnCheckedChangeListener checkboxSelectAllCheckListener = new CompoundButton.OnCheckedChangeListener() { // from class: xQ.A
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            HouseholdAddressDetailsFragment.S3(this.f194468a, compoundButton, z11);
        }
    };

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy tooltipManager = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: xQ.B
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HouseholdAddressDetailsFragment.V4(this.f194469a);
        }
    });

    /* renamed from: C1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final n itemTouchHelper = new n(new q0(new Function0() { // from class: xQ.C
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HouseholdAddressDetailsFragment.k4(this.f194470a);
        }
    }));

    /* renamed from: D1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public InterfaceC14434H<List<AbstractC30497c>> invoicesObserver = new InterfaceC14434H() { // from class: xQ.D
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseholdAddressDetailsFragment.f4(this.f194471a, (List) obj);
        }
    };

    /* renamed from: E1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<Boolean> loadingObserver = new InterfaceC14434H() { // from class: xQ.E
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseholdAddressDetailsFragment.l4(this.f194472a, ((Boolean) obj).booleanValue());
        }
    };

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.details.HouseholdAddressDetailsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseholdAddressDetailsFragment a() {
            return new HouseholdAddressDetailsFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment$b", "LwP/e;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC29078e {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            if (HouseholdAddressDetailsFragment.this.isAdded()) {
                HouseholdAddressDetailsFragment.V3(HouseholdAddressDetailsFragment.this);
            }
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment$c", "LwP/e;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHouseholdAddressDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseholdAddressDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment$fadeInInitialView$1$1$1\n+ 2 HouseholdAddressDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment\n*L\n1#1,468:1\n440#2,4:469\n*S KotlinDebug\n*F\n+ 1 HouseholdAddressDetailsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/details/HouseholdAddressDetailsFragment$fadeInInitialView$1$1$1\n*L\n350#1:469,4\n*E\n"})
    public static final class c extends AbstractC29078e {
        public c() {
        }

        public static final void b(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
            if (householdAddressDetailsFragment.getView() != null) {
                householdAddressDetailsFragment.T3();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Handler animationHandler = HouseholdAddressDetailsFragment.this.getAnimationHandler();
            final HouseholdAddressDetailsFragment householdAddressDetailsFragment = HouseholdAddressDetailsFragment.this;
            animationHandler.post(new Runnable() { // from class: xQ.Z
                @Override // java.lang.Runnable
                public final void run() {
                    HouseholdAddressDetailsFragment.c.b(householdAddressDetailsFragment);
                }
            });
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, l0.class, "openAllEditActions", "openAllEditActions()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((l0) this.receiver).k0();
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, l0.class, "openAllDeleteActions", "openAllDeleteActions()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((l0) this.receiver).i0();
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        public f(Object obj) {
            super(0, obj, l0.class, "hideAllActions", "hideAllActions()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((l0) this.receiver).U();
        }
    }

    /* compiled from: HouseholdAddressDetailsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132113a;

        public g(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132113a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132113a.invoke(obj);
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
            return this.f132113a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A4(DQ.a aVar, HouseholdAddressDetailsFragment householdAddressDetailsFragment, Boolean bool) {
        if (bool.booleanValue()) {
            aVar.m();
            ((g0) householdAddressDetailsFragment.H1()).Q(0);
        }
    }

    public static final int B4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        VScrolledControlledLayoutManager vScrolledControlledLayoutManager = householdAddressDetailsFragment.layoutManager;
        if (vScrolledControlledLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            vScrolledControlledLayoutManager = null;
        }
        return vScrolledControlledLayoutManager.p2();
    }

    public static final int C4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        return l0Var.B0();
    }

    public static final boolean D4() {
        return true;
    }

    public static final boolean E4() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, int i11) {
        g0 g0Var = (g0) householdAddressDetailsFragment.H1();
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        g0Var.Q(l0Var.B0());
        return Unit.INSTANCE;
    }

    public static final Unit G4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        l0Var.o0(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit H4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        ((g0) householdAddressDetailsFragment.H1()).h0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit I4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        g0 g0Var = (g0) householdAddressDetailsFragment.H1();
        Context contextRequireContext = householdAddressDetailsFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        g0Var.n0(contextRequireContext);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void J4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View view) {
        ((g0) householdAddressDetailsFragment.H1()).l0();
    }

    public static final Unit K4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        householdAddressDetailsFragment.b1().i(FormDescriptor.HOUSEHOLD_RECOMMENDATIONS);
        return Unit.INSTANCE;
    }

    public static final Unit L4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, FeatureUtilityCart.Input it) {
        Intrinsics.checkNotNullParameter(it, "it");
        householdAddressDetailsFragment.b1().f(it);
        return Unit.INSTANCE;
    }

    public static final Unit M4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String str) {
        Group groupNoTemplates = householdAddressDetailsFragment.b4().f160139e;
        Intrinsics.checkNotNullExpressionValue(groupNoTemplates, "groupNoTemplates");
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        groupNoTemplates.setVisibility(l0Var.B0() == 0 ? 0 : 8);
        householdAddressDetailsFragment.s1(str);
        return Unit.INSTANCE;
    }

    public static final Unit N4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, ReminderData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        householdAddressDetailsFragment.b1().f(new FeatureHouseholdReminder.Input(it.getHouseholdId(), it.getReminderMode()));
        return Unit.INSTANCE;
    }

    public static final Unit O4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String str) {
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        Intrinsics.checkNotNull(str);
        l0Var.d0(str, false);
        return Unit.INSTANCE;
    }

    public static final Unit P4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String str) {
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        Intrinsics.checkNotNull(str);
        l0Var.g0(str);
        householdAddressDetailsFragment.W4();
        return Unit.INSTANCE;
    }

    public static final Unit Q4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        householdAddressDetailsFragment.b1().f(new FeatureUtilityPaymentHistory.Input.HouseholdHistory(it));
        return Unit.INSTANCE;
    }

    private final void R4(int positionWithError) {
        b4().f160150p.G1(positionWithError);
    }

    public static final void S3(HouseholdAddressDetailsFragment householdAddressDetailsFragment, CompoundButton compoundButton, boolean z11) {
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        l0Var.I0(z11);
        householdAddressDetailsFragment.W4();
    }

    public static final void U3(HouseholdAddressDetailsFragment householdAddressDetailsFragment, Dimensions dimensions) {
        if (!dimensions.b()) {
            dimensions = null;
        }
        if (dimensions != null) {
            LinearLayout layoutAddressInfo = householdAddressDetailsFragment.b4().f160144j;
            Intrinsics.checkNotNullExpressionValue(layoutAddressInfo, "layoutAddressInfo");
            w.b(layoutAddressInfo);
            Y3(householdAddressDetailsFragment, dimensions.getMeasuredH() + householdAddressDetailsFragment.getResources().getDimensionPixelOffset(o0._16dp));
        }
    }

    public static final void V3(final HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        householdAddressDetailsFragment.getAnimationHandler().post(new Runnable() { // from class: xQ.P
            @Override // java.lang.Runnable
            public final void run() {
                HouseholdAddressDetailsFragment.W3(this.f194485a);
            }
        });
    }

    public static final o V4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        return new o(householdAddressDetailsFragment);
    }

    public static final void W3(final HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        if (householdAddressDetailsFragment.getView() != null) {
            com.transitionseverywhere.a.d(householdAddressDetailsFragment.b4().f160145k);
            householdAddressDetailsFragment.b4().f160144j.setVisibility(0);
            householdAddressDetailsFragment.getAnimationHandler().postDelayed(new Runnable() { // from class: xQ.S
                @Override // java.lang.Runnable
                public final void run() {
                    HouseholdAddressDetailsFragment.X3(this.f194486a);
                }
            }, 200L);
        }
    }

    public static final void X3(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        if (householdAddressDetailsFragment.getView() != null) {
            com.transitionseverywhere.a.d(householdAddressDetailsFragment.b4().f160146l);
            householdAddressDetailsFragment.b4().f160156v.setVisibility(0);
            householdAddressDetailsFragment.b4().f160150p.setVisibility(0);
        }
    }

    public static final void Y3(HouseholdAddressDetailsFragment householdAddressDetailsFragment, float f11) {
        householdAddressDetailsFragment.b4().f160148n.animate().translationY(f11).setDuration(300L).setStartDelay(100L).setInterpolator(new DecelerateInterpolator()).setListener(householdAddressDetailsFragment.new b()).start();
    }

    public static final void a4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        if (householdAddressDetailsFragment.getView() != null) {
            householdAddressDetailsFragment.b4().a().animate().alpha(1.0f).setDuration(400L).setStartDelay(50L).setInterpolator(new DecelerateInterpolator()).setListener(householdAddressDetailsFragment.new c()).start();
        }
    }

    private final o d4() {
        return (o) this.tooltipManager.getValue();
    }

    public static final void f4(final HouseholdAddressDetailsFragment householdAddressDetailsFragment, final List invoices) {
        Intrinsics.checkNotNullParameter(invoices, "invoices");
        householdAddressDetailsFragment.R3(invoices);
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        l0Var.J0(invoices);
        l0 l0Var2 = householdAddressDetailsFragment.adapter;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var2 = null;
        }
        List<UtilityInvoiceVO> listC0 = l0Var2.C0();
        l0 l0Var3 = householdAddressDetailsFragment.adapter;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var3 = null;
        }
        householdAddressDetailsFragment.X4(listC0, l0Var3.B0());
        Group groupNoTemplates = householdAddressDetailsFragment.b4().f160139e;
        Intrinsics.checkNotNullExpressionValue(groupNoTemplates, "groupNoTemplates");
        groupNoTemplates.setVisibility(invoices.isEmpty() ? 0 : 8);
        AppCompatTextView textTemplatesHeader = householdAddressDetailsFragment.b4().f160156v;
        Intrinsics.checkNotNullExpressionValue(textTemplatesHeader, "textTemplatesHeader");
        textTemplatesHeader.setVisibility(invoices.isEmpty() ? 8 : 0);
        n4(householdAddressDetailsFragment, Boolean.valueOf(!r1.isEmpty()), null, 2, null);
        householdAddressDetailsFragment.getAnimationHandler().post(new Runnable() { // from class: xQ.H
            @Override // java.lang.Runnable
            public final void run() {
                HouseholdAddressDetailsFragment.g4(this.f194475a, invoices);
            }
        });
        householdAddressDetailsFragment.T4();
    }

    public static final void g4(final HouseholdAddressDetailsFragment householdAddressDetailsFragment, List list) {
        View view;
        if (householdAddressDetailsFragment.getView() != null) {
            List list2 = list;
            String str = null;
            l0 l0Var = null;
            if (list2.isEmpty()) {
                ConstraintLayout layoutListContainer = householdAddressDetailsFragment.b4().f160146l;
                Intrinsics.checkNotNullExpressionValue(layoutListContainer, "layoutListContainer");
                w.g(layoutListContainer, null, null, null, Integer.valueOf(householdAddressDetailsFragment.b4().f160146l.getPaddingBottom() + householdAddressDetailsFragment.b4().f160156v.getMeasuredHeight()), 7, null);
                ExtendableFAB extendableFAB = householdAddressDetailsFragment.b4().f160136b;
                String str2 = householdAddressDetailsFragment.btnProcessInvoicesText;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnProcessInvoicesText");
                } else {
                    str = str2;
                }
                extendableFAB.setText(str);
                Intrinsics.checkNotNull(extendableFAB);
                com.fuib.android.spot.core_ui.ext.e.b(extendableFAB, new Function1() { // from class: xQ.M
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HouseholdAddressDetailsFragment.j4(this.f194482a, (View) obj);
                    }
                });
                extendableFAB.setProceedEnabled(true);
            } else {
                ConstraintLayout layoutListContainer2 = householdAddressDetailsFragment.b4().f160146l;
                Intrinsics.checkNotNullExpressionValue(layoutListContainer2, "layoutListContainer");
                w.g(layoutListContainer2, null, null, null, 0, 7, null);
                ExtendableFAB extendableFAB2 = householdAddressDetailsFragment.b4().f160136b;
                String str3 = householdAddressDetailsFragment.btnCaption;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnCaption");
                    str3 = null;
                }
                extendableFAB2.setText(str3);
                l0 l0Var2 = householdAddressDetailsFragment.adapter;
                if (l0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    l0Var = l0Var2;
                }
                extendableFAB2.setProceedEnabled(l0Var.A0() > 0);
                Intrinsics.checkNotNull(extendableFAB2);
                com.fuib.android.spot.core_ui.ext.e.b(extendableFAB2, new Function1() { // from class: xQ.L
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HouseholdAddressDetailsFragment.h4(this.f194481a, (View) obj);
                    }
                });
                householdAddressDetailsFragment.W4();
                RecyclerView.D dG0 = householdAddressDetailsFragment.b4().f160150p.g0(0);
                if (dG0 != null && (view = dG0.f76114a) != null) {
                    householdAddressDetailsFragment.U4(view, TooltipConfig.INSTANCE.a());
                }
            }
            AppCompatCheckBox checkboxSelectAll = householdAddressDetailsFragment.b4().f160138d;
            Intrinsics.checkNotNullExpressionValue(checkboxSelectAll, "checkboxSelectAll");
            checkboxSelectAll.setVisibility(list2.isEmpty() ? 8 : 0);
        }
    }

    public static final Unit h4(final HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        l0Var.z0(new Function2() { // from class: xQ.O
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseholdAddressDetailsFragment.i4(this.f194484a, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit i4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, boolean z11, int i11) {
        if (z11) {
            householdAddressDetailsFragment.b4().f160136b.setProceedEnabled(false);
            householdAddressDetailsFragment.R4(i11);
        } else {
            g0 g0Var = (g0) householdAddressDetailsFragment.H1();
            Context contextRequireContext = householdAddressDetailsFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            g0Var.n0(contextRequireContext);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit j4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((g0) householdAddressDetailsFragment.H1()).g0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit k4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        g0 g0Var = (g0) householdAddressDetailsFragment.H1();
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        g0Var.k0(CollectionsKt.toList(l0Var.T()));
        return Unit.INSTANCE;
    }

    public static final void l4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, boolean z11) {
        householdAddressDetailsFragment.b4().f160149o.setVisibility(v.j(Boolean.valueOf(z11), 4));
    }

    public static /* synthetic */ void n4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = null;
        }
        if ((i11 & 2) != 0) {
            bool2 = null;
        }
        householdAddressDetailsFragment.m4(bool, bool2);
    }

    public static final Unit o4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        householdAddressDetailsFragment.p4();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit q4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, UtilityInvoiceVO invoice) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        ((g0) householdAddressDetailsFragment.H1()).j0(invoice);
        return Unit.INSTANCE;
    }

    public static final Unit r4(final HouseholdAddressDetailsFragment householdAddressDetailsFragment, List list, boolean z11, final int i11) {
        Intrinsics.checkNotNullParameter(list, "list");
        l0 l0Var = householdAddressDetailsFragment.adapter;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            l0Var = null;
        }
        householdAddressDetailsFragment.X4(list, l0Var.B0());
        householdAddressDetailsFragment.W4();
        if (!z11) {
            householdAddressDetailsFragment.b4().f160150p.post(new Runnable() { // from class: xQ.G
                @Override // java.lang.Runnable
                public final void run() {
                    HouseholdAddressDetailsFragment.s4(this.f194473a, i11);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final void s4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, int i11) {
        if (householdAddressDetailsFragment.getView() != null) {
            l0 l0Var = householdAddressDetailsFragment.adapter;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var = null;
            }
            l0Var.H0(i11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        ((g0) householdAddressDetailsFragment.H1()).g0();
        return Unit.INSTANCE;
    }

    public static final Unit u4(HouseholdAddressDetailsFragment householdAddressDetailsFragment) {
        householdAddressDetailsFragment.b1().i(FormDescriptor.HOUSEHOLD_RECOMMENDATIONS);
        return Unit.INSTANCE;
    }

    public static final Unit v4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, KP.a aVar) {
        KP.f fVar = householdAddressDetailsFragment.listControlsDelegate;
        VScrolledControlledLayoutManager vScrolledControlledLayoutManager = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listControlsDelegate");
            fVar = null;
        }
        fVar.i(false);
        VScrolledControlledLayoutManager vScrolledControlledLayoutManager2 = householdAddressDetailsFragment.layoutManager;
        if (vScrolledControlledLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        } else {
            vScrolledControlledLayoutManager = vScrolledControlledLayoutManager2;
        }
        vScrolledControlledLayoutManager.Z2(aVar != KP.a.DRAGGING);
        householdAddressDetailsFragment.S4(false);
        return Unit.INSTANCE;
    }

    public static final Unit w4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KP.f fVar = householdAddressDetailsFragment.listControlsDelegate;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listControlsDelegate");
            fVar = null;
        }
        KP.f.j(fVar, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit x4(final HouseholdAddressDetailsFragment householdAddressDetailsFragment, final String id2, String name) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        C15987s.f131562a.E(householdAddressDetailsFragment.getActivity(), name, new Function1() { // from class: xQ.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseholdAddressDetailsFragment.y4(this.f194479a, id2, ((Boolean) obj).booleanValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit y4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, String str, boolean z11) {
        if (z11) {
            l0 l0Var = householdAddressDetailsFragment.adapter;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var = null;
            }
            KP.t.e0(l0Var, str, false, 2, null);
            householdAddressDetailsFragment.g1();
            ((g0) householdAddressDetailsFragment.H1()).M(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z4(HouseholdAddressDetailsFragment householdAddressDetailsFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((g0) householdAddressDetailsFragment.H1()).i0();
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<g0> I1() {
        return g0.class;
    }

    public final void R3(List<? extends AbstractC30497c> allItems) {
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        if (arguments == null || (stringArrayList = arguments.getStringArrayList("INVOICES_IDES")) == null) {
            return;
        }
        List<? extends AbstractC30497c> list = allItems;
        ArrayList<AbstractC30497c> arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC30497c abstractC30497c = (AbstractC30497c) obj;
            if ((abstractC30497c instanceof C30501g) && stringArrayList.contains(((C30501g) abstractC30497c).getInvoice().getId())) {
                arrayList.add(obj);
            }
        }
        for (AbstractC30497c abstractC30497c2 : arrayList) {
            Intrinsics.checkNotNull(abstractC30497c2, "null cannot be cast to non-null type com.fuib.android.spot.presentation.tab.services.households.details.models.ProperInvoiceItem");
            ((C30501g) abstractC30497c2).h(true);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((AbstractC30497c) obj2).c() == EnumC30498d.INVOICE) {
                arrayList2.add(obj2);
            }
        }
        ArrayList<AbstractC30497c> arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            AbstractC30497c abstractC30497c3 = (AbstractC30497c) obj3;
            Intrinsics.checkNotNull(abstractC30497c3, "null cannot be cast to non-null type com.fuib.android.spot.presentation.tab.services.households.details.models.ProperInvoiceItem");
            if (((C30501g) abstractC30497c3).getIsChecked()) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (AbstractC30497c abstractC30497c4 : arrayList3) {
            Intrinsics.checkNotNull(abstractC30497c4, "null cannot be cast to non-null type com.fuib.android.spot.presentation.tab.services.households.details.models.ProperInvoiceItem");
            arrayList4.add(((C30501g) abstractC30497c4).getInvoice());
        }
        X4(arrayList4, arrayList2.size());
    }

    public final void S4(boolean isActive) {
        n4(this, null, Boolean.valueOf(isActive), 1, null);
        this.isDeleteIconActiveState = isActive;
    }

    public final void T3() {
        if (isAdded()) {
            b4().f160144j.requestLayout();
            LinearLayout layoutAddressInfo = b4().f160144j;
            Intrinsics.checkNotNullExpressionValue(layoutAddressInfo, "layoutAddressInfo");
            w.a(layoutAddressInfo).observe(getViewLifecycleOwner(), new InterfaceC14434H() { // from class: xQ.N
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    HouseholdAddressDetailsFragment.U3(this.f194483a, (Dimensions) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T4() {
        HouseHoldPresentation houseHoldPresentationU;
        String str;
        Date dateC;
        g0 g0Var = (g0) H1();
        Context context = getContext();
        if (context == null || (houseHoldPresentationU = g0Var.U(context)) == null) {
            return;
        }
        LinearLayout layoutAddressInfo = b4().f160144j;
        Intrinsics.checkNotNullExpressionValue(layoutAddressInfo, "layoutAddressInfo");
        layoutAddressInfo.setVisibility(8);
        MaterialCardView cardHeader = b4().f160137c;
        Intrinsics.checkNotNullExpressionValue(cardHeader, "cardHeader");
        cardHeader.setVisibility(0);
        R2(houseHoldPresentationU.getName());
        TextView textView = b4().f160158x;
        if (StringsKt.isBlank(houseHoldPresentationU.getSecondLine())) {
            str = houseHoldPresentationU.getFirstLine() + " " + houseHoldPresentationU.getCity();
        } else {
            str = houseHoldPresentationU.getFirstLine() + " " + houseHoldPresentationU.getSecondLine() + ", " + houseHoldPresentationU.getCity();
        }
        textView.setText(str);
        String reminderDate = houseHoldPresentationU.getReminderDate();
        b4().f160133B.setText(reminderDate == null ? u0._2353_hh_reminder_toggle_status_off_title : u0._2352_hh_reminder_toggle_status_on_title);
        TextView tvReminderDate = b4().f160132A;
        Intrinsics.checkNotNullExpressionValue(tvReminderDate, "tvReminderDate");
        tvReminderDate.setVisibility(reminderDate != null ? 0 : 8);
        if (reminderDate == null || (dateC = z.c(z.f156625a, reminderDate, null, 2, null)) == null) {
            return;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(dateC);
        b4().f160132A.setText(getString(u0._hh_reminder_toggle_date_tamplate, Integer.valueOf(gregorianCalendar.get(5)), getString(u0._2354_hh_reminder_toggle_scheduled_date_title), getString(u0._2355_hh_reminder_toggle_scheduled_frequency_title)));
    }

    public final void U4(View view, TooltipConfig tooltipConfig) {
        if (d4().s("HH_DETAILS_MOVE_INVOICES_TOOLTIP_ID")) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        o oVarD4 = d4();
        C7158k.a aVar = new C7158k.a(view, tooltipConfig.getMessage().d(contextRequireContext), 0, 4, (DefaultConstructorMarker) null);
        aVar.x(tooltipConfig.getTitle().d(contextRequireContext));
        Unit unit = Unit.INSTANCE;
        oVarD4.z("HH_DETAILS_MOVE_INVOICES_TOOLTIP_ID", aVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W4() {
        /*
            r10 = this;
            xQ.l0 r0 = r10.adapter
            java.lang.String r1 = "adapter"
            r2 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        Lb:
            java.util.List r0 = r0.C0()
            LP.a r3 = r10.H1()
            xQ.g0 r3 = (xQ.g0) r3
            r3.o0(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r0 = r0.iterator()
        L23:
            boolean r4 = r0.hasNext()
            r5 = 0
            if (r4 == 0) goto L3e
            java.lang.Object r4 = r0.next()
            r7 = r4
            wb.W r7 = (wb.UtilityInvoiceVO) r7
            long r7 = r7.getAmount()
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 <= 0) goto L23
            r3.add(r4)
            goto L23
        L3e:
            java.util.Iterator r0 = r3.iterator()
            r3 = r5
        L43:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L55
            java.lang.Object r7 = r0.next()
            wb.W r7 = (wb.UtilityInvoiceVO) r7
            long r7 = r7.getAmount()
            long r3 = r3 + r7
            goto L43
        L55:
            kd.s r0 = r10.b4()
            com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB r0 = r0.f160136b
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L6f
            xQ.l0 r5 = r10.adapter
            if (r5 != 0) goto L67
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r5 = r2
        L67:
            boolean r1 = r5.getHasError()
            if (r1 != 0) goto L6f
            r1 = 1
            goto L70
        L6f:
            r1 = 0
        L70:
            r0.setProceedEnabled(r1)
            kd.s r0 = r10.b4()
            com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB r0 = r0.f160136b
            java.lang.String r1 = "btnCaption"
            if (r7 <= 0) goto Lab
            java.lang.String r5 = r10.btnCaption
            if (r5 != 0) goto L85
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L86
        L85:
            r2 = r5
        L86:
            Ma.b r1 = r10.currencyFormatter
            kb.a$a r5 = kb.C21390a.INSTANCE
            kb.a r5 = r5.t()
            java.lang.String r5 = r5.w()
            java.lang.String r1 = r1.a(r5, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " "
            r3.append(r2)
            r3.append(r1)
            java.lang.String r2 = r3.toString()
            goto Lb4
        Lab:
            java.lang.String r3 = r10.btnCaption
            if (r3 != 0) goto Lb3
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto Lb4
        Lb3:
            r2 = r3
        Lb4:
            r0.setText(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.services.households.details.HouseholdAddressDetailsFragment.W4():void");
    }

    public final void X4(List<UtilityInvoiceVO> selectedInvoices, int allInvoicesCount) {
        AppCompatCheckBox checkboxSelectAll = b4().f160138d;
        Intrinsics.checkNotNullExpressionValue(checkboxSelectAll, "checkboxSelectAll");
        checkboxSelectAll.setOnCheckedChangeListener(null);
        checkboxSelectAll.setChecked(selectedInvoices.size() == allInvoicesCount);
        checkboxSelectAll.setOnCheckedChangeListener(this.checkboxSelectAllCheckListener);
    }

    public final void Z3() {
        b4().a().setAlpha(0.0f);
        getAnimationHandler().post(new Runnable() { // from class: xQ.I
            @Override // java.lang.Runnable
            public final void run() {
                HouseholdAddressDetailsFragment.a4(this.f194477a);
            }
        });
    }

    @NotNull
    public C21455s b4() {
        return (C21455s) this.contentBinding.getValue(this, f132095G1[0]);
    }

    @NotNull
    public final InterfaceC23680c c4() {
        InterfaceC23680c interfaceC23680c = this.featureConfig;
        if (interfaceC23680c != null) {
            return interfaceC23680c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureConfig");
        return null;
    }

    public final void e4() {
        w2().f159836m.setVisibility(8);
        TextView toolbarTitle = w2().f159839p;
        Intrinsics.checkNotNullExpressionValue(toolbarTitle, "toolbarTitle");
        w.g(toolbarTitle, null, null, null, 0, 7, null);
        w2().f159826c.setVisibility(8);
    }

    public final void m4(Boolean isShown, Boolean isActiveState) {
        if (isShown != null) {
            boolean zBooleanValue = isShown.booleanValue();
            ImageView imgDeleteInvoice = b4().f160142h;
            Intrinsics.checkNotNullExpressionValue(imgDeleteInvoice, "imgDeleteInvoice");
            imgDeleteInvoice.setVisibility(zBooleanValue ? 0 : 8);
            if (zBooleanValue) {
                ImageView imgDeleteInvoice2 = b4().f160142h;
                Intrinsics.checkNotNullExpressionValue(imgDeleteInvoice2, "imgDeleteInvoice");
                com.fuib.android.spot.core_ui.ext.e.b(imgDeleteInvoice2, new Function1() { // from class: xQ.J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HouseholdAddressDetailsFragment.o4(this.f194478a, (View) obj);
                    }
                });
            }
        }
        if (isActiveState != null) {
            b4().f160142h.setImageTintList(ColorStateList.valueOf(X1.a.getColor(requireContext(), isActiveState.booleanValue() ? n0.colorAccent : n0.label_tertiary_color)));
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        t tVar = this.listPaginationDelegate;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listPaginationDelegate");
            tVar = null;
        }
        RecyclerView rvInvoices = b4().f160150p;
        Intrinsics.checkNotNullExpressionValue(rvInvoices, "rvInvoices");
        tVar.d(rvInvoices);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        if (context != null) {
            InterfaceC23680c interfaceC23680cC4 = c4();
            C23687j c23687j = C23687j.f168332a;
            this.adapter = new l0(context, ((Boolean) interfaceC23680cC4.f(c23687j.U())).booleanValue(), new Function1() { // from class: xQ.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.q4(this.f194553a, (UtilityInvoiceVO) obj);
                }
            }, new Function3() { // from class: xQ.l
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HouseholdAddressDetailsFragment.r4(this.f194561a, (List) obj, ((Boolean) obj2).booleanValue(), ((Integer) obj3).intValue());
                }
            }, new Function0() { // from class: xQ.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HouseholdAddressDetailsFragment.t4(this.f194596a);
                }
            }, new Function0() { // from class: xQ.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HouseholdAddressDetailsFragment.u4(this.f194600a);
                }
            }, new Function1() { // from class: xQ.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.v4(this.f194603a, (KP.a) obj);
                }
            }, new Function1() { // from class: xQ.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.w4(this.f194610a, (String) obj);
                }
            }, new Function2() { // from class: xQ.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HouseholdAddressDetailsFragment.x4(this.f194611a, (String) obj, (String) obj2);
                }
            }, ((Boolean) c4().f(c23687j.c2())).booleanValue());
            this.layoutManager = new VScrolledControlledLayoutManager(context);
            RecyclerView recyclerView = b4().f160150p;
            l0 l0Var = this.adapter;
            l0 l0Var2 = null;
            if (l0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var = null;
            }
            recyclerView.setAdapter(l0Var);
            RecyclerView recyclerView2 = b4().f160150p;
            VScrolledControlledLayoutManager vScrolledControlledLayoutManager = this.layoutManager;
            if (vScrolledControlledLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                vScrolledControlledLayoutManager = null;
            }
            recyclerView2.setLayoutManager(vScrolledControlledLayoutManager);
            this.itemTouchHelper.m(b4().f160150p);
            r2(new Function1() { // from class: xQ.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.z4(this.f194612a, (View) obj);
                }
            });
            final DQ.a hhTemplatesRefreshTrigger = ((g0) H1()).getHhTemplatesRefreshTrigger();
            hhTemplatesRefreshTrigger.observe(getViewLifecycleOwner(), new InterfaceC14434H() { // from class: xQ.y
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    HouseholdAddressDetailsFragment.A4(hhTemplatesRefreshTrigger, this, (Boolean) obj);
                }
            });
            t tVar = new t(new Function0() { // from class: xQ.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(HouseholdAddressDetailsFragment.B4(this.f194615a));
                }
            }, new Function0() { // from class: xQ.u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(HouseholdAddressDetailsFragment.C4(this.f194605a));
                }
            }, new Function0() { // from class: xQ.F
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(HouseholdAddressDetailsFragment.D4());
                }
            }, new Function0() { // from class: xQ.Q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(HouseholdAddressDetailsFragment.E4());
                }
            }, new Function1() { // from class: xQ.T
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.F4(this.f194487a, ((Integer) obj).intValue());
                }
            });
            this.listPaginationDelegate = tVar;
            RecyclerView rvInvoices = b4().f160150p;
            Intrinsics.checkNotNullExpressionValue(rvInvoices, "rvInvoices");
            tVar.f(rvInvoices);
            l0 l0Var3 = this.adapter;
            if (l0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var3 = null;
            }
            d dVar = new d(l0Var3);
            l0 l0Var4 = this.adapter;
            if (l0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                l0Var4 = null;
            }
            e eVar = new e(l0Var4);
            l0 l0Var5 = this.adapter;
            if (l0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                l0Var2 = l0Var5;
            }
            KP.f fVar = new KP.f(null, null, dVar, eVar, new f(l0Var2), null, new Function0() { // from class: xQ.U
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HouseholdAddressDetailsFragment.G4(this.f194488a);
                }
            });
            fVar.c();
            this.listControlsDelegate = fVar;
            b4().f160138d.setOnCheckedChangeListener(this.checkboxSelectAllCheckListener);
            T4();
            e4();
            n2(new Function0() { // from class: xQ.V
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HouseholdAddressDetailsFragment.H4(this.f194489a);
                }
            });
            Q2(u0._254_hh_list_my_addresses_android);
            Resources resources = context.getResources();
            if (resources == null || (string = resources.getString(u0._1553_hh_basket_available_services_payment_button_title)) == null) {
                string = "";
            }
            this.btnCaption = string;
            this.btnProcessInvoicesText = getString(u0._167_hh_new_add_services);
            b4().f160136b.setProceedEnabled(false);
            b4().f160142h.setImageTintList(ColorStateList.valueOf(X1.a.getColor(requireContext(), n0.label_tertiary_color)));
            ExtendableFAB btnNext = b4().f160136b;
            Intrinsics.checkNotNullExpressionValue(btnNext, "btnNext");
            com.fuib.android.spot.core_ui.ext.e.b(btnNext, new Function1() { // from class: xQ.W
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.I4(this.f194490a, (View) obj);
                }
            });
            Z3();
            b4().f160147m.setOnClickListener(new View.OnClickListener() { // from class: xQ.X
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HouseholdAddressDetailsFragment.J4(this.f194491a, view2);
                }
            });
            TextView tvNoTemplatesRecommendation = b4().f160159y;
            Intrinsics.checkNotNullExpressionValue(tvNoTemplatesRecommendation, "tvNoTemplatesRecommendation");
            com.fuib.android.spot.core_ui.ext.e.b(tvNoTemplatesRecommendation, new Function1() { // from class: xQ.Y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.K4(this.f194492a, (View) obj);
                }
            });
            ((g0) H1()).W().observe(D1(), this.invoicesObserver);
            ((g0) H1()).X().observe(D1(), this.loadingObserver);
            ((g0) H1()).Q(0);
            ((g0) H1()).Y().observe(D1(), new com.fuib.android.spot.data.util.t(new Function1() { // from class: xQ.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.L4(this.f194559a, (FeatureUtilityCart.Input) obj);
                }
            }));
            ((g0) H1()).T().observe(D1(), new g(new Function1() { // from class: xQ.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.M4(this.f194580a, (String) obj);
                }
            }));
            ((g0) H1()).a0().observe(D1(), new com.fuib.android.spot.data.util.t(new Function1() { // from class: xQ.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.N4(this.f194583a, (ReminderData) obj);
                }
            }));
            ((g0) H1()).R().observe(D1(), new g(new Function1() { // from class: xQ.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.O4(this.f194587a, (String) obj);
                }
            }));
            ((g0) H1()).V().observe(D1(), new g(new Function1() { // from class: xQ.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.P4(this.f194590a, (String) obj);
                }
            }));
            ((g0) H1()).Z().b(D1(), new com.fuib.android.spot.data.util.t<>(new Function1() { // from class: xQ.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HouseholdAddressDetailsFragment.Q4(this.f194592a, (String) obj);
                }
            }));
        }
    }

    public final void p4() {
        l0 l0Var = null;
        if (this.isDeleteIconActiveState) {
            l0 l0Var2 = this.adapter;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                l0Var = l0Var2;
            }
            l0Var.U();
        } else {
            l0 l0Var3 = this.adapter;
            if (l0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                l0Var = l0Var3;
            }
            l0Var.i0();
        }
        S4(!this.isDeleteIconActiveState);
    }
}