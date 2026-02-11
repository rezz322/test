package com.fuib.android.spot.presentation.tab.services.utilities;

import EQ.K;
import EQ.M;
import EQ.StartFieldsData;
import EQ.r0;
import FQ.FieldsErrorDescriptor;
import FQ.b;
import IQ.w;
import Ib.C8463c;
import N7.u0;
import YW.ErrorDescriptionVO;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC14414m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.InterfaceC14475w;
import androidx.view.LiveData;
import cY.C15530c;
import com.fuib.android.spot.data.api.services.utility_payment.entity.FieldRestriction;
import com.fuib.android.spot.data.api.services.utility_payment.entity.UPItemType;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.utilities.AbstractStartFieldsFragment;
import com.fuib.android.spot.presentation.tab.services.utilities.fields.options.a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C21841g0;
import org.jetbrains.annotations.NotNull;
import wb.U;
import wb.X;

/* compiled from: AbstractStartFieldsFragment.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u0001SB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0018\u00010\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0006J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J;\u00104\u001a\u0002032\u0006\u0010.\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u00010*2\u0018\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*0100H\u0016¢\u0006\u0004\b4\u00105J'\u00107\u001a\u0002032\u0006\u0010.\u001a\u00020*2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020*\u0018\u000100H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0002¢\u0006\u0004\b9\u0010\u0006J\u0017\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b;\u0010\fJ\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u0006J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010\fJ\u0013\u0010>\u001a\u00020\u000e*\u00020\u0014H\u0002¢\u0006\u0004\b>\u0010?R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR&\u0010J\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8$X¤\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment;", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/a;", "T", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LEQ/M;", "<init>", "()V", "", "r3", "", "toCollapse", "m3", "(Z)V", "s3", "Lwb/X;", NetworkFieldNames.FIELDS, "j3", "(Lwb/X;)V", "Landroidx/lifecycle/LiveData;", "LIb/c;", "LEQ/i0;", "h3", "()Landroidx/lifecycle/LiveData;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G1", "()Landroid/view/View;", "M1", "O1", "", "state", "m1", "(I)V", "Landroidx/fragment/app/m;", "fragment", "", RemoteMessageConst.Notification.TAG, "x0", "(Landroidx/fragment/app/m;Ljava/lang/String;)V", NetworkFieldNames.ALIAS, NetworkFieldNames.NAME, "", "Lkotlin/Pair;", NetworkFieldNames.COUNTER_ITEM_VALUES, "LIQ/w;", "t0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LIQ/w;", "params", "G", "(Ljava/lang/String;Ljava/util/List;)LIQ/w;", "o3", "visible", "n3", "i3", "l3", "g3", "(LEQ/i0;)Lwb/X;", "LEQ/K;", "D", "LEQ/K;", "adapterEditable", "Landroidx/recyclerview/widget/LinearLayoutManager;", "E", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "H", "Landroidx/lifecycle/LiveData;", "fieldsData", "Landroidx/lifecycle/H;", "L", "Landroidx/lifecycle/H;", "fieldsObserver", "Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "f3", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "commonBinding", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractStartFieldsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractStartFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n257#2,2:242\n257#2,2:244\n257#2,2:246\n1#3:248\n*S KotlinDebug\n*F\n+ 1 AbstractStartFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment\n*L\n218#1:242,2\n219#1:244,2\n220#1:246,2\n*E\n"})
/* loaded from: classes3.dex */
public abstract class AbstractStartFieldsFragment<T extends com.fuib.android.spot.presentation.tab.services.utilities.fields.options.a> extends BackdropFragment<T> implements M {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public K adapterEditable;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager layoutManager;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<StartFieldsData>> fieldsData;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public InterfaceC14434H<C8463c<StartFieldsData>> fieldsObserver;

    /* compiled from: AbstractStartFieldsFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0014"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/AbstractStartFieldsFragment$a;", "", "Landroid/view/View;", "c", "()Landroid/view/View;", "retryButton", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "d", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "extendableFab", "Landroidx/recyclerview/widget/RecyclerView;", "b", "()Landroidx/recyclerview/widget/RecyclerView;", "rvFields", "Landroid/widget/ProgressBar;", "e", "()Landroid/widget/ProgressBar;", "progressLoadingFields", "a", "emptyFields", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        @NotNull
        View a();

        @NotNull
        RecyclerView b();

        @NotNull
        View c();

        @NotNull
        ExtendableFAB d();

        @NotNull
        ProgressBar e();
    }

    public static final void k3(AbstractStartFieldsFragment abstractStartFieldsFragment, View view) {
        view.setVisibility(4);
        abstractStartFieldsFragment.i3();
    }

    private final void m3(boolean toCollapse) {
        if (toCollapse) {
            getCommonBinding().d().Q0();
        } else {
            getCommonBinding().d().S0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p3(AbstractStartFieldsFragment abstractStartFieldsFragment, C8463c c8463c) {
        X fields;
        StartFieldsData startFieldsData;
        if (c8463c != null && c8463c.e()) {
            abstractStartFieldsFragment.n3(false);
        }
        if (c8463c == null || !c8463c.f()) {
            if (c8463c == null || !c8463c.c()) {
                return;
            }
            com.fuib.android.spot.presentation.common.fragment.a.q1(abstractStartFieldsFragment, c8463c.f22009b, null, false, null, null, 30, null);
            abstractStartFieldsFragment.l3(true);
            return;
        }
        StartFieldsData startFieldsData2 = (StartFieldsData) c8463c.f22010c;
        if (startFieldsData2 == null || (fields = startFieldsData2.getFields()) == null || fields.B()) {
            abstractStartFieldsFragment.l3(true);
            abstractStartFieldsFragment.getCommonBinding().d().setVisibility(4);
            return;
        }
        StartFieldsData startFieldsData3 = (StartFieldsData) c8463c.f22010c;
        q3(abstractStartFieldsFragment, startFieldsData3 != null ? abstractStartFieldsFragment.g3(startFieldsData3) : null);
        if (((StartFieldsData) c8463c.f22010c).getIsAutomaticProceed() && (startFieldsData = (StartFieldsData) c8463c.f22010c) != null && startFieldsData.getFields() != null) {
            abstractStartFieldsFragment.getCommonBinding().d().performClick();
        }
        ErrorDescriptionVO errorDescription = ((StartFieldsData) c8463c.f22010c).getErrorDescription();
        if (errorDescription != null) {
            abstractStartFieldsFragment.getCommonBinding().d().setProceedEnabled(false);
            abstractStartFieldsFragment.s1(errorDescription.getTitle() + "\n" + errorDescription.getDetails() + ".\n" + errorDescription.getRecommendation());
        }
    }

    public static final <T extends com.fuib.android.spot.presentation.tab.services.utilities.fields.options.a> void q3(AbstractStartFieldsFragment<T> abstractStartFieldsFragment, X x11) {
        K k11 = abstractStartFieldsFragment.adapterEditable;
        K k12 = null;
        if (k11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
            k11 = null;
        }
        if (x11 == null) {
            x11 = new X();
        }
        k11.R(x11);
        abstractStartFieldsFragment.l3(false);
        abstractStartFieldsFragment.getCommonBinding().d().setVisibility(0);
        K k13 = abstractStartFieldsFragment.adapterEditable;
        if (k13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
        } else {
            k12 = k13;
        }
        k12.n();
        abstractStartFieldsFragment.n3(false);
    }

    private final void r3() {
        String strZ = H1().z(getContext());
        Intrinsics.checkNotNullExpressionValue(strZ, "getFormTitle(...)");
        R2(strZ);
    }

    private final void s3() throws Resources.NotFoundException {
        Context context = getContext();
        if (context != null) {
            this.layoutManager = new LinearLayoutManager(context);
            K k11 = new K(getCommonBinding().b(), new Function2() { // from class: EQ.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AbstractStartFieldsFragment.u3(this.f13350a, ((Boolean) obj).booleanValue(), (EditText) obj2);
                }
            }, new Function0() { // from class: EQ.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AbstractStartFieldsFragment.w3(this.f13352a);
                }
            });
            this.adapterEditable = k11;
            k11.D0(this);
            RecyclerView recyclerViewB = getCommonBinding().b();
            LinearLayoutManager linearLayoutManager = this.layoutManager;
            K k12 = null;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                linearLayoutManager = null;
            }
            recyclerViewB.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerViewB2 = getCommonBinding().b();
            K k13 = this.adapterEditable;
            if (k13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k13 = null;
            }
            recyclerViewB2.setAdapter(k13);
            getCommonBinding().b().setItemAnimator(null);
            getCommonBinding().b().setNestedScrollingEnabled(false);
            C21841g0.J0(getCommonBinding().b(), false);
            getCommonBinding().b().setItemViewCacheSize(50);
            getCommonBinding().b().getRecycledViewPool().m(r0.GROUP.ordinal(), 1000);
            RecyclerView recyclerViewB3 = getCommonBinding().b();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C15530c.card_padding);
            K k14 = this.adapterEditable;
            if (k14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
            } else {
                k12 = k14;
            }
            recyclerViewB3.k(new b(dimensionPixelOffset, k12));
        }
        getCommonBinding().d().setProceedEnabled(true);
        getCommonBinding().d().setOnProceedClickListener(new Function1() { // from class: EQ.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractStartFieldsFragment.t3(this.f13354a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final Unit t3(AbstractStartFieldsFragment abstractStartFieldsFragment, boolean z11) {
        if (z11) {
            abstractStartFieldsFragment.h1();
            K k11 = abstractStartFieldsFragment.adapterEditable;
            K k12 = null;
            if (k11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k11 = null;
            }
            k11.E0(true);
            K k13 = abstractStartFieldsFragment.adapterEditable;
            if (k13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k13 = null;
            }
            FieldsErrorDescriptor aVarL0 = k13.l0();
            if (aVarL0.getIsShowGroupAlert()) {
                com.fuib.android.spot.presentation.common.fragment.a.q1(abstractStartFieldsFragment, abstractStartFieldsFragment.getString(u0._57_fields_group_not_selected), 5000L, false, null, null, 28, null);
            }
            Integer numA = aVarL0.getFirstErrorItemPosition();
            if (numA != null) {
                if (numA.intValue() < 0) {
                    numA = null;
                }
                if (numA != null) {
                    int iIntValue = numA.intValue();
                    LinearLayoutManager linearLayoutManager = abstractStartFieldsFragment.layoutManager;
                    if (linearLayoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                        linearLayoutManager = null;
                    }
                    if (linearLayoutManager.p2() <= iIntValue) {
                        iIntValue++;
                    }
                    abstractStartFieldsFragment.getCommonBinding().b().G1(iIntValue);
                }
            }
            if (aVarL0.b()) {
                K k14 = abstractStartFieldsFragment.adapterEditable;
                if (k14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                } else {
                    k12 = k14;
                }
                abstractStartFieldsFragment.j3(k12.i0());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit u3(final AbstractStartFieldsFragment abstractStartFieldsFragment, boolean z11, final EditText et2) {
        Intrinsics.checkNotNullParameter(et2, "et");
        et2.postDelayed(new Runnable() { // from class: EQ.g
            @Override // java.lang.Runnable
            public final void run() {
                AbstractStartFieldsFragment.v3(this.f13364a, et2);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void v3(AbstractStartFieldsFragment abstractStartFieldsFragment, EditText editText) {
        abstractStartFieldsFragment.x1(editText);
    }

    public static final Unit w3(AbstractStartFieldsFragment abstractStartFieldsFragment) {
        Context context = abstractStartFieldsFragment.getContext();
        if (context != null) {
            com.fuib.android.spot.presentation.common.fragment.a.v1(abstractStartFieldsFragment, context.getString(u0._115_fields_combobox_unable_to_select), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    @Override // EQ.M
    @NotNull
    public w G(@NotNull String alias, List<String> params) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        return H1().L(alias, params);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return getCommonBinding().d().getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    @NotNull
    /* renamed from: f3 */
    public abstract a getCommonBinding();

    public final X g3(StartFieldsData startFieldsData) {
        X fields = startFieldsData.getFields();
        String categoryName = startFieldsData.getCategoryName();
        if (categoryName != null) {
            ArrayList<U> arrayListA = fields.A();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = getString(u0._xxxxx_service_category_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayListA.add(new U(string, string2, UPItemType.TEXT, FieldRestriction.f84496RO, null, null, Integer.valueOf(IntCompanionObject.MIN_VALUE), categoryName, null, null, null, 1840, null));
        }
        return fields;
    }

    public abstract LiveData<C8463c<StartFieldsData>> h3();

    public final void i3() {
        n3(true);
        LiveData<C8463c<StartFieldsData>> liveData = this.fieldsData;
        InterfaceC14434H<C8463c<StartFieldsData>> interfaceC14434H = null;
        if (liveData != null) {
            InterfaceC14434H<C8463c<StartFieldsData>> interfaceC14434H2 = this.fieldsObserver;
            if (interfaceC14434H2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fieldsObserver");
                interfaceC14434H2 = null;
            }
            liveData.removeObserver(interfaceC14434H2);
        }
        LiveData<C8463c<StartFieldsData>> liveDataH3 = h3();
        this.fieldsData = liveDataH3;
        if (liveDataH3 != null) {
            InterfaceC14475w interfaceC14475wD1 = D1();
            InterfaceC14434H<C8463c<StartFieldsData>> interfaceC14434H3 = this.fieldsObserver;
            if (interfaceC14434H3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fieldsObserver");
            } else {
                interfaceC14434H = interfaceC14434H3;
            }
            liveDataH3.observe(interfaceC14475wD1, interfaceC14434H);
        }
    }

    public abstract void j3(@NotNull X fields);

    public final void l3(boolean visible) {
        getCommonBinding().a().setVisibility(visible ? 0 : 8);
        getCommonBinding().b().setVisibility(!visible ? 0 : 8);
        getCommonBinding().c().setVisibility(visible ? 0 : 8);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            m3(true);
        } else {
            m3(false);
        }
    }

    public final void n3(boolean visible) {
        getCommonBinding().e().setVisibility(visible ? 0 : 4);
    }

    public final void o3() {
        this.fieldsObserver = new InterfaceC14434H() { // from class: EQ.f
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                AbstractStartFieldsFragment.p3(this.f13360a, (C8463c) obj);
            }
        };
        i3();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        r3();
        s3();
        o3();
        getCommonBinding().c().setOnClickListener(new View.OnClickListener() { // from class: EQ.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AbstractStartFieldsFragment.k3(this.f13349a, view2);
            }
        });
    }

    @Override // EQ.M
    @NotNull
    public w t0(@NotNull String alias, String name, @NotNull List<Pair<String, String>> values) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(values, "values");
        return H1().K(alias, name, values);
    }

    @Override // EQ.M
    public void x0(@NotNull DialogInterfaceOnCancelListenerC14414m fragment, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        fragment.h1(getChildFragmentManager(), tag);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.GRAY;
    }
}