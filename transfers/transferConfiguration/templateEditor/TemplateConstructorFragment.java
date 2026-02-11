package com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.templateEditor;

import Ib.C8463c;
import N7.q0;
import N7.u0;
import N7.z0;
import aR.AbstractC13977h;
import aR.InterfaceC13970a;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.vo.TemplateEditFlowErrors;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.util.I;
import com.fuib.android.spot.presentation.common.widget.MorphingButton;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment;
import com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.templateEditor.TemplateConstructorFragment;
import dR.C16700b;
import j8.H;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kd.C21405L;
import kd.P0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import yb.C30751a;

/* compiled from: TemplateConstructorFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0006J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0006J!\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\tH\u0014¢\u0006\u0004\b!\u0010\u0006J\u0019\u0010\"\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0015R\u001b\u0010(\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010.\u001a\u00020)8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R&\u0010?\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040<\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010F\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040<0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment;", "LaR/h;", "T", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment;", "Lyb/a;", "<init>", "()V", "", "isEnable", "", "d4", "(Z)V", "f4", "b4", "i3", "", "Landroid/view/View;", "z3", "()Ljava/util/List;", "clickedView", "B3", "(Landroid/view/View;)V", "I3", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "j2", "()Z", "w3", "()Landroid/view/View;", "g3", "Z3", "e4", "Lkd/L;", "H", "Lkotlin/properties/ReadOnlyProperty;", "X3", "()Lkd/L;", "contentBinding", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "L", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "x3", "()Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "commonContentBinding", "LN7/z0;", "M", "LN7/z0;", "Y3", "()LN7/z0;", "setTemplateNameValidator", "(LN7/z0;)V", "templateNameValidator", "Lcom/fuib/android/spot/presentation/common/util/I;", "Q", "Lcom/fuib/android/spot/presentation/common/util/I;", "templateNameDialogWrapper", "Landroidx/lifecycle/LiveData;", "LIb/c;", "V", "Landroidx/lifecycle/LiveData;", "resultData", "W", "Z", "isSaveInProgress", "Landroidx/lifecycle/H;", "X", "Landroidx/lifecycle/H;", "proceedObserver", "LdR/b;", "Y", "LdR/b;", "checkMarkAnimator", "Lkd/P0;", "A3", "()Lkd/P0;", "layoutContentBinding", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateConstructorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateConstructorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,213:1\n76#2:214\n1863#3,2:215\n*S KotlinDebug\n*F\n+ 1 TemplateConstructorFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment\n*L\n28#1:214\n55#1:215,2\n*E\n"})
/* loaded from: classes3.dex */
public abstract class TemplateConstructorFragment<T extends AbstractC13977h> extends AbstractRequisitesFragment<C30751a, T> {

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132365Z = {Reflection.property1(new PropertyReference1Impl(TemplateConstructorFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTemplateEditorBinding;", 0))};

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public z0 templateNameValidator;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public I templateNameDialogWrapper;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<C30751a>> resultData;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public boolean isSaveInProgress;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public C16700b checkMarkAnimator;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21405L.class));

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractRequisitesFragment.a commonContentBinding = new b(this);

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<C8463c<C30751a>> proceedObserver = new InterfaceC14434H() { // from class: aR.b
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            TemplateConstructorFragment.c4(this.f68952a, (C8463c) obj);
        }
    };

    /* compiled from: TemplateConstructorFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TemplateEditFlowErrors.values().length];
            try {
                iArr[TemplateEditFlowErrors.NOT_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TemplateEditFlowErrors.EMPTY_TEMPLATE_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TemplateEditFlowErrors.EMPTY_SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TemplateEditFlowErrors.EMPTY_AMOUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TemplateEditFlowErrors.EMPTY_DESTINATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: TemplateConstructorFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment$b", "Lcom/fuib/android/spot/presentation/tab/transfers/transferConfiguration/base/AbstractRequisitesFragment$a;", "Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "a", "()Lcom/fuib/android/spot/presentation/common/widget/expandableFAB/ExtendableFAB;", "buttonProceed", "Landroid/view/View;", "b", "()Landroid/view/View;", "nameBg", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements AbstractRequisitesFragment.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TemplateConstructorFragment<T> f132374a;

        public b(TemplateConstructorFragment<T> templateConstructorFragment) {
            this.f132374a = templateConstructorFragment;
        }

        @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment.a
        public ExtendableFAB a() {
            ExtendableFAB buttonProceed = this.f132374a.X3().f159542e;
            Intrinsics.checkNotNullExpressionValue(buttonProceed, "buttonProceed");
            return buttonProceed;
        }

        @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment.a
        public View b() {
            View nameBg = this.f132374a.X3().f159549l;
            Intrinsics.checkNotNullExpressionValue(nameBg, "nameBg");
            return nameBg;
        }
    }

    /* compiled from: TemplateConstructorFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment$c", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TemplateConstructorFragment<T> f132375a;

        public c(TemplateConstructorFragment<T> templateConstructorFragment) {
            this.f132375a = templateConstructorFragment;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.f132375a.isSaveInProgress = false;
            try {
                FragmentActivity activity = this.f132375a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            } catch (IllegalStateException e11) {
                e11.printStackTrace();
                H.c("TemplateConstructorFragment", "activity.onBackPressed() after onSaveInstanceState when animationEnd", null, 4, null);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    /* compiled from: TemplateConstructorFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/transferConfiguration/templateEditor/TemplateConstructorFragment$d", "LaR/a;", "", NetworkFieldNames.NAME, "", "a", "(Ljava/lang/String;)V", "onDismiss", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC13970a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TemplateConstructorFragment<T> f132376a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f132377b;

        public d(TemplateConstructorFragment<T> templateConstructorFragment, View view) {
            this.f132376a = templateConstructorFragment;
            this.f132377b = view;
        }

        public static final void c(TemplateConstructorFragment templateConstructorFragment) {
            templateConstructorFragment.h1();
        }

        @Override // aR.InterfaceC13970a
        public void a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f132376a.X3().f159552o.setText(name);
            this.f132376a.H1().g1(name);
            I i11 = this.f132376a.templateNameDialogWrapper;
            if (i11 != null) {
                i11.F();
            }
        }

        @Override // aR.InterfaceC13970a
        public void onDismiss() {
            View view = this.f132377b;
            if (view != null) {
                final TemplateConstructorFragment<T> templateConstructorFragment = this.f132376a;
                view.postDelayed(new Runnable() { // from class: aR.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        TemplateConstructorFragment.d.c(templateConstructorFragment);
                    }
                }, 50L);
            }
        }
    }

    public static final void a4(View view) {
    }

    private final void b4() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.addListener(new c(this));
        objectAnimatorOfFloat.setStartDelay(2500L);
        objectAnimatorOfFloat.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c4(TemplateConstructorFragment templateConstructorFragment, C8463c res) {
        ArrayList<TemplateEditFlowErrors> arrayListC;
        ArrayList<TemplateEditFlowErrors> arrayListC2;
        Intrinsics.checkNotNullParameter(res, "res");
        boolean z11 = false;
        if (res.d()) {
            templateConstructorFragment.H3();
            templateConstructorFragment.d4(false);
        }
        if (res.f() || res.c()) {
            templateConstructorFragment.G3();
            C30751a c30751a = (C30751a) res.f22010c;
            if (c30751a == null || (arrayListC = c30751a.c()) == null || !(!arrayListC.isEmpty())) {
                if (res.c() && res.f22009b != null) {
                    C16700b c16700b = templateConstructorFragment.checkMarkAnimator;
                    if (c16700b != null) {
                        C16700b.h(c16700b, false, 1, null);
                    }
                    templateConstructorFragment.X3().f159546i.setVisibility(8);
                    templateConstructorFragment.s1(res.f22009b);
                    templateConstructorFragment.d4(true);
                }
                if (res.f()) {
                    C30751a c30751a2 = (C30751a) res.f22010c;
                    if (c30751a2 != null && c30751a2.j()) {
                        z11 = true;
                    }
                    templateConstructorFragment.o3(Boolean.valueOf(z11));
                    if (z11) {
                        return;
                    }
                    templateConstructorFragment.Z3();
                    return;
                }
                return;
            }
            templateConstructorFragment.d4(true);
            C30751a c30751a3 = (C30751a) res.f22010c;
            if (c30751a3 == null || (arrayListC2 = c30751a3.c()) == null) {
                return;
            }
            Iterator<T> it = arrayListC2.iterator();
            while (it.hasNext()) {
                int i11 = a.$EnumSwitchMapping$0[((TemplateEditFlowErrors) it.next()).ordinal()];
                if (i11 == 1) {
                    com.fuib.android.spot.presentation.common.fragment.a.q1(templateConstructorFragment, templateConstructorFragment.getString(u0.template_modification_error_no_changes), 8000L, false, null, null, 28, null);
                } else if (i11 == 2) {
                    View nameBg = templateConstructorFragment.X3().f159549l;
                    Intrinsics.checkNotNullExpressionValue(nameBg, "nameBg");
                    templateConstructorFragment.D3(nameBg);
                    com.fuib.android.spot.presentation.common.fragment.a.q1(templateConstructorFragment, templateConstructorFragment.getString(u0.template_modification_error_empty_name), null, false, null, null, 30, null);
                } else if (i11 == 3) {
                    TextView btnFrom = templateConstructorFragment.A3().f159651d;
                    Intrinsics.checkNotNullExpressionValue(btnFrom, "btnFrom");
                    templateConstructorFragment.C3(btnFrom);
                    com.fuib.android.spot.presentation.common.fragment.a.q1(templateConstructorFragment, templateConstructorFragment.getString(u0.transfer_err_empty_src), null, false, null, null, 30, null);
                } else if (i11 == 4) {
                    MotionLayout containerAmount = templateConstructorFragment.A3().f159655h;
                    Intrinsics.checkNotNullExpressionValue(containerAmount, "containerAmount");
                    templateConstructorFragment.D3(containerAmount);
                    com.fuib.android.spot.presentation.common.fragment.a.q1(templateConstructorFragment, templateConstructorFragment.getString(u0.transfer_err_empty_amount), null, false, null, null, 30, null);
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    TextView btnToAcc = templateConstructorFragment.A3().f159652e;
                    Intrinsics.checkNotNullExpressionValue(btnToAcc, "btnToAcc");
                    templateConstructorFragment.C3(btnToAcc);
                    TextView btnToCard = templateConstructorFragment.A3().f159653f;
                    Intrinsics.checkNotNullExpressionValue(btnToCard, "btnToCard");
                    templateConstructorFragment.C3(btnToCard);
                    com.fuib.android.spot.presentation.common.fragment.a.q1(templateConstructorFragment, templateConstructorFragment.getString(u0.transfer_err_empty_dst), null, false, null, null, 30, null);
                }
            }
        }
    }

    private final void d4(boolean isEnable) {
        this.isSaveInProgress = !isEnable;
        X3().f159551n.setVisibility(isEnable ? 8 : 0);
    }

    private final void f4() {
        X3().f159542e.setVisibility(4);
        X3().f159546i.setVisibility(0);
        C16700b c16700b = this.checkMarkAnimator;
        if (c16700b != null) {
            c16700b.i();
        }
        b4();
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    public P0 A3() {
        P0 content = X3().f159545h;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        return content;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    public void B3(View clickedView) {
        if (clickedView == null) {
            super.B3(clickedView);
            return;
        }
        int id2 = clickedView.getId();
        if (id2 == q0.container_template_name) {
            e4(clickedView);
        } else if (id2 == q0.btn_edit_name) {
            e4(clickedView);
        } else {
            super.B3(clickedView);
        }
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    public void I3() {
        LiveData<C8463c<C30751a>> liveData = this.resultData;
        if (liveData != null) {
            liveData.removeObserver(this.proceedObserver);
        }
        LiveData<C8463c<C30751a>> liveDataF1 = H1().f1();
        this.resultData = liveDataF1;
        if (liveDataF1 != null) {
            liveDataF1.observe(D1(), this.proceedObserver);
        }
    }

    @NotNull
    public C21405L X3() {
        return (C21405L) this.contentBinding.getValue(this, f132365Z[0]);
    }

    @NotNull
    public final z0 Y3() {
        z0 z0Var = this.templateNameValidator;
        if (z0Var != null) {
            return z0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("templateNameValidator");
        return null;
    }

    public void Z3() {
        f4();
        f3();
    }

    public final void e4(View view) {
        this.templateNameDialogWrapper = C15987s.f131562a.x(getActivity(), X3().f159552o.getText().toString(), Y3(), new d(this, view), getString(u0.continue_btn_title));
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void g3() {
        super.g3();
        f3();
    }

    @Override // com.fuib.android.spot.presentation.common.otp.OtpMainFragment
    public void i3() {
        d4(true);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public boolean j2() {
        return !this.isSaveInProgress;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment, com.fuib.android.spot.presentation.common.otp.OtpMainFragment, com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        BackdropFragment.T2(this, false, null, null, 6, null);
        R2(H1().z(getContext()));
        X3().f159552o.setText(H1().a1());
        X3().f159551n.setOnClickListener(new View.OnClickListener() { // from class: aR.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TemplateConstructorFragment.a4(view2);
            }
        });
        ConstraintLayout layoutContent = X3().f159548k;
        Intrinsics.checkNotNullExpressionValue(layoutContent, "layoutContent");
        MorphingButton fakeButtonForAnim = X3().f159546i;
        Intrinsics.checkNotNullExpressionValue(fakeButtonForAnim, "fakeButtonForAnim");
        LottieAnimationView ivCheck = X3().f159547j;
        Intrinsics.checkNotNullExpressionValue(ivCheck, "ivCheck");
        Space checkMarkAnchor = X3().f159543f;
        Intrinsics.checkNotNullExpressionValue(checkMarkAnchor, "checkMarkAnchor");
        TextView textSaveAsTemplate = X3().f159554q;
        Intrinsics.checkNotNullExpressionValue(textSaveAsTemplate, "textSaveAsTemplate");
        View textRevealMask = X3().f159553p;
        Intrinsics.checkNotNullExpressionValue(textRevealMask, "textRevealMask");
        View borderSaveAsTemplate = X3().f159540c;
        Intrinsics.checkNotNullExpressionValue(borderSaveAsTemplate, "borderSaveAsTemplate");
        this.checkMarkAnimator = new C16700b(layoutContent, fakeButtonForAnim, null, ivCheck, checkMarkAnchor, textSaveAsTemplate, textRevealMask, borderSaveAsTemplate, null, 256, null);
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    public View w3() {
        ExtendableFAB buttonProceed = X3().f159542e;
        Intrinsics.checkNotNullExpressionValue(buttonProceed, "buttonProceed");
        return buttonProceed;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    /* renamed from: x3, reason: from getter */
    public AbstractRequisitesFragment.a getCommonContentBinding() {
        return this.commonContentBinding;
    }

    @Override // com.fuib.android.spot.presentation.tab.transfers.transferConfiguration.base.AbstractRequisitesFragment
    @NotNull
    public List<View> z3() {
        return CollectionsKt.listOf((Object[]) new View[]{X3().f159544g, X3().f159541d});
    }
}