package com.fuib.android.spot.presentation.tab.services.utilities.fields.invoice;

import EQ.StartFieldsData;
import HQ.d;
import Ib.C8463c;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment;
import com.fuib.android.spot.presentation.tab.services.utilities.fields.invoice.InvoiceEditFragment;
import kd.C21416X;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import wb.UtilityInvoiceVO;
import wb.X;

/* compiled from: InvoiceEditFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment;", "LHQ/d;", "<init>", "()V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Lwb/X;", NetworkFieldNames.FIELDS, "", "j3", "(Lwb/X;)V", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LEQ/i0;", "h3", "()Landroidx/lifecycle/LiveData;", "Lkd/X;", "M", "Lkotlin/properties/ReadOnlyProperty;", "y3", "()Lkd/X;", "contentBinding", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Q", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "f3", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "commonBinding", "V", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvoiceEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvoiceEditFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n76#2:62\n1#3:63\n*S KotlinDebug\n*F\n+ 1 InvoiceEditFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment\n*L\n16#1:62\n*E\n"})
/* loaded from: classes3.dex */
public final class InvoiceEditFragment extends AbstractStartFieldsFragment<d> {

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21416X.class));

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractStartFieldsFragment.a commonBinding = new b();

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132170W = {Reflection.property1(new PropertyReference1Impl(InvoiceEditFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentUtilityPaymentInvoiceEditBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: InvoiceEditFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utilities.fields.invoice.InvoiceEditFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InvoiceEditFragment a() {
            return new InvoiceEditFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: InvoiceEditFragment.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0014"}, d2 = {"com/fuib/android/spot/presentation/tab/services/utilities/fields/invoice/InvoiceEditFragment$b", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Landroid/view/View;", "c", "()Landroid/view/View;", "retryButton", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "d", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "extendableFab", "Landroidx/recyclerview/widget/RecyclerView;", "b", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFields", "Landroid/widget/ProgressBar;", "e", "()Landroid/widget/ProgressBar;", "progressLoadingFields", "a", "emptyFields", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements AbstractStartFieldsFragment.a {
        public b() {
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View a() {
            LinearLayout llEmpty = InvoiceEditFragment.this.y3().f159751e;
            Intrinsics.checkNotNullExpressionValue(llEmpty, "llEmpty");
            return llEmpty;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public RecyclerView b() {
            RecyclerView rvFields = InvoiceEditFragment.this.y3().f159754h;
            Intrinsics.checkNotNullExpressionValue(rvFields, "rvFields");
            return rvFields;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View c() {
            TextView btnRetry = InvoiceEditFragment.this.y3().f159748b;
            Intrinsics.checkNotNullExpressionValue(btnRetry, "btnRetry");
            return btnRetry;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ExtendableFAB d() {
            ExtendableFAB extendableFab = InvoiceEditFragment.this.y3().f159749c;
            Intrinsics.checkNotNullExpressionValue(extendableFab, "extendableFab");
            return extendableFab;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ProgressBar e() {
            ProgressBar progressLoadingFields = InvoiceEditFragment.this.y3().f159752f;
            Intrinsics.checkNotNullExpressionValue(progressLoadingFields, "progressLoadingFields");
            return progressLoadingFields;
        }
    }

    /* compiled from: InvoiceEditFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132174a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132174a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132174a.invoke(obj);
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
            return this.f132174a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final Unit z3(InvoiceEditFragment invoiceEditFragment, C8463c c8463c) {
        if (c8463c != null) {
            C8463c c8463c2 = c8463c.c() ? c8463c : null;
            if (c8463c2 != null) {
                a.q1(invoiceEditFragment, c8463c2.f22009b, null, false, null, null, 30, null);
                invoiceEditFragment.y3().f159749c.setVisibility(0);
                invoiceEditFragment.y3().f159749c.setEnabled(true);
                invoiceEditFragment.y3().f159753g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.f() ? c8463c : null) != null) {
                invoiceEditFragment.y3().f159749c.setVisibility(0);
                invoiceEditFragment.y3().f159749c.setEnabled(true);
                invoiceEditFragment.y3().f159753g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if (!c8463c.d()) {
                c8463c = null;
            }
            if (c8463c != null) {
                invoiceEditFragment.y3().f159749c.setVisibility(4);
                invoiceEditFragment.y3().f159749c.setEnabled(false);
                invoiceEditFragment.y3().f159753g.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<d> I1() {
        return d.class;
    }

    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    @NotNull
    /* renamed from: f3, reason: from getter */
    public AbstractStartFieldsFragment.a getCommonBinding() {
        return this.commonBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    public LiveData<C8463c<StartFieldsData>> h3() {
        return ((d) H1()).O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    public void j3(@NotNull X fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        LiveData<C8463c<UtilityInvoiceVO>> liveDataQ = ((d) H1()).Q(fields);
        if (liveDataQ != null) {
            liveDataQ.observe(D1(), new c(new Function1() { // from class: HQ.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InvoiceEditFragment.z3(this.f20399a, (C8463c) obj);
                }
            }));
        }
    }

    @NotNull
    public C21416X y3() {
        return (C21416X) this.contentBinding.getValue(this, f132170W[0]);
    }
}