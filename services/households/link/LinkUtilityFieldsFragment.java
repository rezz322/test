package com.fuib.android.spot.presentation.tab.services.households.link;

import AQ.B;
import EQ.StartFieldsData;
import Ib.C8463c;
import N7.u0;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.households.link.LinkUtilityFieldsFragment;
import com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment;
import com.fuib.android.spot.uikit.household.textInput.TextInput;
import hY.InterfaceC19442d;
import kd.C21461v;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import nY.C23336a;
import org.jetbrains.annotations.NotNull;
import wQ.C29093g;
import wb.X;
import x00.C29676b;

/* compiled from: LinkUtilityFieldsFragment.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment;", "LAQ/B;", "<init>", "()V", "Lwb/X;", NetworkFieldNames.FIELDS, "", "j3", "(Lwb/X;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LEQ/i0;", "h3", "()Landroidx/lifecycle/LiveData;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "errorMessage", "J3", "(Ljava/lang/String;)V", "Lkd/v;", "M", "Lkotlin/properties/ReadOnlyProperty;", "D3", "()Lkd/v;", "contentBinding", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Q", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "f3", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "commonBinding", "V", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkUtilityFieldsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkUtilityFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n76#2:127\n1#3:128\n*S KotlinDebug\n*F\n+ 1 LinkUtilityFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment\n*L\n23#1:127\n*E\n"})
/* loaded from: classes3.dex */
public final class LinkUtilityFieldsFragment extends AbstractStartFieldsFragment<B> {

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21461v.class));

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractStartFieldsFragment.a commonBinding = new b();

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132143W = {Reflection.property1(new PropertyReference1Impl(LinkUtilityFieldsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhLinkUtilityFieldsBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: LinkUtilityFieldsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.link.LinkUtilityFieldsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkUtilityFieldsFragment a() {
            return new LinkUtilityFieldsFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: LinkUtilityFieldsFragment.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0014"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/link/LinkUtilityFieldsFragment$b", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "Landroid/view/View;", "c", "()Landroid/view/View;", "retryButton", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "d", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "extendableFab", "Landroidx/recyclerview/widget/RecyclerView;", "b", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFields", "Landroid/widget/ProgressBar;", "e", "()Landroid/widget/ProgressBar;", "progressLoadingFields", "a", "emptyFields", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements AbstractStartFieldsFragment.a {
        public b() {
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View a() {
            LinearLayout llEmpty = LinkUtilityFieldsFragment.this.D3().f160216e;
            Intrinsics.checkNotNullExpressionValue(llEmpty, "llEmpty");
            return llEmpty;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public RecyclerView b() {
            RecyclerView rvFields = LinkUtilityFieldsFragment.this.D3().f160219h;
            Intrinsics.checkNotNullExpressionValue(rvFields, "rvFields");
            return rvFields;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public View c() {
            TextView btnRetry = LinkUtilityFieldsFragment.this.D3().f160213b;
            Intrinsics.checkNotNullExpressionValue(btnRetry, "btnRetry");
            return btnRetry;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ExtendableFAB d() {
            ExtendableFAB extendableFab = LinkUtilityFieldsFragment.this.D3().f160214c;
            Intrinsics.checkNotNullExpressionValue(extendableFab, "extendableFab");
            return extendableFab;
        }

        @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment.a
        public ProgressBar e() {
            ProgressBar progressLoadingFields = LinkUtilityFieldsFragment.this.D3().f160217f;
            Intrinsics.checkNotNullExpressionValue(progressLoadingFields, "progressLoadingFields");
            return progressLoadingFields;
        }
    }

    /* compiled from: LinkUtilityFieldsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132147a;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132147a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132147a.invoke(obj);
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
            return this.f132147a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final Unit E3(LinkUtilityFieldsFragment linkUtilityFieldsFragment, C8463c c8463c) {
        if (c8463c != null) {
            C8463c c8463c2 = c8463c.c() ? c8463c : null;
            if (c8463c2 != null) {
                C23336a c23336a = C23336a.f166930a;
                String message = c8463c2.f22009b;
                Intrinsics.checkNotNullExpressionValue(message, "message");
                if (c23336a.a(message)) {
                    String message2 = c8463c2.f22009b;
                    Intrinsics.checkNotNullExpressionValue(message2, "message");
                    linkUtilityFieldsFragment.J3(c23336a.b(message2));
                } else {
                    String message3 = c8463c2.f22009b;
                    Intrinsics.checkNotNullExpressionValue(message3, "message");
                    a.q1(linkUtilityFieldsFragment, c23336a.b(message3), null, false, null, null, 30, null);
                }
                linkUtilityFieldsFragment.D3().f160214c.setVisibility(0);
                linkUtilityFieldsFragment.D3().f160214c.setEnabled(true);
                linkUtilityFieldsFragment.D3().f160218g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.f() ? c8463c : null) != null) {
                linkUtilityFieldsFragment.D3().f160214c.setVisibility(0);
                linkUtilityFieldsFragment.D3().f160214c.setEnabled(true);
                linkUtilityFieldsFragment.D3().f160218g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.d() ? c8463c : null) != null) {
                linkUtilityFieldsFragment.D3().f160214c.setVisibility(4);
                linkUtilityFieldsFragment.D3().f160214c.setEnabled(false);
                linkUtilityFieldsFragment.D3().f160218g.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F3(final LinkUtilityFieldsFragment linkUtilityFieldsFragment, View view) {
        final TextInput textInput = linkUtilityFieldsFragment.D3().f160221j;
        InterfaceC19442d.a.c(textInput, null, linkUtilityFieldsFragment.getString(u0._253_hh_new_service_name), null, 5, null);
        InterfaceC19442d.a.c(textInput, ((B) linkUtilityFieldsFragment.H1()).z(view.getContext()), null, null, 6, null);
        textInput.setRequestKeyboard(new Function2() { // from class: AQ.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LinkUtilityFieldsFragment.H3(textInput, linkUtilityFieldsFragment, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        textInput.a(new Function1() { // from class: AQ.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LinkUtilityFieldsFragment.G3(this.f1037a, ((Boolean) obj).booleanValue());
            }
        });
        C29093g c29093g = new C29093g();
        Intrinsics.checkNotNull(textInput);
        c29093g.c(textInput);
    }

    public static final Unit G3(LinkUtilityFieldsFragment linkUtilityFieldsFragment, boolean z11) {
        if (z11) {
            InterfaceC19442d.a.a(linkUtilityFieldsFragment.D3().f160221j, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit H3(TextInput textInput, final LinkUtilityFieldsFragment linkUtilityFieldsFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: AQ.v
            @Override // java.lang.Runnable
            public final void run() {
                LinkUtilityFieldsFragment.I3(this.f1038a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void I3(LinkUtilityFieldsFragment linkUtilityFieldsFragment, EditText editText) {
        linkUtilityFieldsFragment.x1(editText);
    }

    public static final void K3(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void L3(LinkUtilityFieldsFragment linkUtilityFieldsFragment, DialogInterface dialogInterface, int i11) {
        ((B) linkUtilityFieldsFragment.H1()).O();
    }

    @NotNull
    public C21461v D3() {
        return (C21461v) this.contentBinding.getValue(this, f132143W[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<B> I1() {
        return B.class;
    }

    public final void J3(String errorMessage) {
        C29676b c29676b = new C29676b(requireContext());
        c29676b.t(u0._xxxx_service_error_chat_dialog_title);
        c29676b.i(errorMessage);
        c29676b.p(u0.common_ok, new DialogInterface.OnClickListener() { // from class: AQ.x
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LinkUtilityFieldsFragment.K3(dialogInterface, i11);
            }
        });
        c29676b.j(u0._8144_payservices_error_message_show_chat_button_title, new DialogInterface.OnClickListener() { // from class: AQ.y
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                LinkUtilityFieldsFragment.L3(this.f1041a, dialogInterface, i11);
            }
        });
        c29676b.x();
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
        return ((B) H1()).R();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment
    public void j3(@NotNull X fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        String text = D3().f160221j.getText();
        if (text == null || StringsKt.isBlank(text)) {
            s1(getString(u0.template_modification_error_empty_name));
        } else {
            ((B) H1()).P(fields, text).observe(D1(), new c(new Function1() { // from class: AQ.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LinkUtilityFieldsFragment.E3(this.f1040a, (C8463c) obj);
                }
            }));
        }
    }

    @Override // com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        F3(this, view);
        view.setAlpha(0.0f);
        view.animate().alpha(1.0f).setDuration(200L).setStartDelay(50L).setInterpolator(new DecelerateInterpolator()).start();
    }
}