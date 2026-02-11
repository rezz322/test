package com.fuib.android.spot.presentation.tab.services.utilities.fields.start;

import EQ.StartFieldsData;
import Ib.C8463c;
import JQ.f;
import N7.u0;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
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
import com.fuib.android.spot.presentation.tab.services.utilities.fields.start.StartFieldsFragment;
import kd.C21417Y;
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
import nY.C23336a;
import org.jetbrains.annotations.NotNull;
import wb.X;
import x00.C29676b;
import zP.FormDescriptor;

/* compiled from: StartFieldsFragment.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment;", "LJQ/f;", "<init>", "()V", "", "errorMessage", "", "C3", "(Ljava/lang/String;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Lwb/X;", NetworkFieldNames.FIELDS, "j3", "(Lwb/X;)V", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LEQ/i0;", "h3", "()Landroidx/lifecycle/LiveData;", "LzP/n;", "l1", "()LzP/n;", "Lkd/Y;", "M", "Lkotlin/properties/ReadOnlyProperty;", "A3", "()Lkd/Y;", "contentBinding", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Q", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "f3", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "commonBinding", "V", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStartFieldsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StartFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n76#2:112\n1#3:113\n*S KotlinDebug\n*F\n+ 1 StartFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment\n*L\n23#1:112\n*E\n"})
/* loaded from: classes3.dex */
public final class StartFieldsFragment extends AbstractStartFieldsFragment<f> {

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21417Y.class));

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractStartFieldsFragment.a commonBinding = new b();

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132193W = {Reflection.property1(new PropertyReference1Impl(StartFieldsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentUtilityPaymentStartFieldsBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: StartFieldsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utilities.fields.start.StartFieldsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StartFieldsFragment a() {
            return new StartFieldsFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: StartFieldsFragment.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0014"}, d2 = {"com/fuib/android/spot/presentation/tab/services/utilities/fields/start/StartFieldsFragment$b", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Landroid/view/View;", "c", "()Landroid/view/View;", "retryButton", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "d", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "extendableFab", "Landroidx/recyclerview/widget/RecyclerView;", "b", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFields", "Landroid/widget/ProgressBar;", "e", "()Landroid/widget/ProgressBar;", "progressLoadingFields", "a", "emptyFields", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements AbstractStartFieldsFragment.a {
        public b() {
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View a() {
            LinearLayout llEmpty = StartFieldsFragment.this.A3().f159766e;
            Intrinsics.checkNotNullExpressionValue(llEmpty, "llEmpty");
            return llEmpty;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public RecyclerView b() {
            RecyclerView rvFields = StartFieldsFragment.this.A3().f159769h;
            Intrinsics.checkNotNullExpressionValue(rvFields, "rvFields");
            return rvFields;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View c() {
            TextView btnRetry = StartFieldsFragment.this.A3().f159763b;
            Intrinsics.checkNotNullExpressionValue(btnRetry, "btnRetry");
            return btnRetry;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ExtendableFAB d() {
            ExtendableFAB extendableFab = StartFieldsFragment.this.A3().f159764c;
            Intrinsics.checkNotNullExpressionValue(extendableFab, "extendableFab");
            return extendableFab;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ProgressBar e() {
            ProgressBar progressLoadingFields = StartFieldsFragment.this.A3().f159767f;
            Intrinsics.checkNotNullExpressionValue(progressLoadingFields, "progressLoadingFields");
            return progressLoadingFields;
        }
    }

    /* compiled from: StartFieldsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132197a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132197a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132197a.invoke(obj);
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
            return this.f132197a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final Unit B3(StartFieldsFragment startFieldsFragment, C8463c c8463c) {
        if (c8463c != null) {
            C8463c c8463c2 = c8463c.c() ? c8463c : null;
            if (c8463c2 != null) {
                C23336a c23336a = C23336a.f166930a;
                String message = c8463c2.f22009b;
                Intrinsics.checkNotNullExpressionValue(message, "message");
                if (c23336a.a(message)) {
                    String message2 = c8463c2.f22009b;
                    Intrinsics.checkNotNullExpressionValue(message2, "message");
                    startFieldsFragment.C3(c23336a.b(message2));
                } else {
                    String message3 = c8463c2.f22009b;
                    Intrinsics.checkNotNullExpressionValue(message3, "message");
                    a.q1(startFieldsFragment, c23336a.b(message3), null, false, null, null, 30, null);
                }
                startFieldsFragment.A3().f159764c.setVisibility(0);
                startFieldsFragment.A3().f159764c.setEnabled(true);
                startFieldsFragment.A3().f159768g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.f() ? c8463c : null) != null) {
                startFieldsFragment.A3().f159764c.setVisibility(0);
                startFieldsFragment.A3().f159764c.setEnabled(true);
                startFieldsFragment.A3().f159768g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.d() ? c8463c : null) != null) {
                startFieldsFragment.A3().f159764c.setVisibility(4);
                startFieldsFragment.A3().f159764c.setEnabled(false);
                startFieldsFragment.A3().f159768g.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    private final void C3(String errorMessage) {
        C29676b c29676b = new C29676b(requireContext());
        c29676b.t(u0._xxxx_service_error_chat_dialog_title);
        c29676b.i(errorMessage);
        c29676b.p(u0.common_ok, new DialogInterface.OnClickListener() { // from class: JQ.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                StartFieldsFragment.D3(dialogInterface, i11);
            }
        });
        c29676b.j(u0._8144_payservices_error_message_show_chat_button_title, new DialogInterface.OnClickListener() { // from class: JQ.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                StartFieldsFragment.E3(this.f23403a, dialogInterface, i11);
            }
        });
        c29676b.x();
    }

    public static final void D3(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void E3(StartFieldsFragment startFieldsFragment, DialogInterface dialogInterface, int i11) {
        ((f) startFieldsFragment.H1()).R();
    }

    @NotNull
    public C21417Y A3() {
        return (C21417Y) this.contentBinding.getValue(this, f132193W[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<f> I1() {
        return f.class;
    }

    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    @NotNull
    /* renamed from: f3, reason: from getter */
    public AbstractStartFieldsFragment.a getCommonBinding() {
        return this.commonBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    @NotNull
    public LiveData<C8463c<StartFieldsData>> h3() {
        return ((f) H1()).W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    public void j3(@NotNull X fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        ((f) H1()).S(fields).observe(D1(), new c(new Function1() { // from class: JQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StartFieldsFragment.B3(this.f23402a, (C8463c) obj);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        ((f) H1()).Q();
        return super.l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((f) H1()).Y(arguments.getString("ARG_PAY_SERVICE_ID_KEY"), arguments.getString("ARG_PAY_SERVICE_NAME_KEY"), arguments.getString("ARG_PAY_SERVICE_CATEGORY_NAME_KEY"), arguments.getString("ARG_PAY_SERVICE_CATEGORY_ID_KEY"), arguments.getString("ARG_PAY_SERVICE_CATEGORY_ICON_KEY"));
        }
        super.onViewCreated(view, savedInstanceState);
    }
}