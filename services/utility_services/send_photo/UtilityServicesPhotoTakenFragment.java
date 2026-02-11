package com.fuib.android.spot.presentation.tab.services.utility_services.send_photo;

import LQ.T;
import N7.s0;
import N7.u0;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.fuib.android.spot.data.util.t;
import com.fuib.android.spot.data.util.w;
import com.fuib.android.spot.iban_payment.FeatureIbanPayment;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoTakenFragment;
import com.huawei.hms.actions.SearchIntents;
import g.AbstractC18455c;
import g.InterfaceC18453a;
import h.g;
import h.j;
import kd.C21424c0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zP.FormDescriptor;

/* compiled from: UtilityServicesPhotoTakenFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00180\u00180\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesPhotoTakenFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LLQ/T;", "<init>", "()V", "", "y2", "()I", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lg/c;", "", "kotlin.jvm.PlatformType", "D", "Lg/c;", "requestPermission", "Landroid/net/Uri;", "E", "takePhoto", "Lkd/c0;", "H", "Lkd/c0;", "binding", "L", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UtilityServicesPhotoTakenFragment extends BackdropFragment<T> {

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<String> requestPermission;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<Uri> takePhoto;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public C21424c0 binding;

    /* compiled from: UtilityServicesPhotoTakenFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesPhotoTakenFragment$a;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "screenId", SearchIntents.EXTRA_QUERY, "Landroid/os/Bundle;", "a", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;", "ARG_TEMP_PHOTO_URI", "Ljava/lang/String;", "ARG_SEARCH_QUERY", "ARG_SCREEN_ID", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoTakenFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle a(@NotNull Uri uri, @NotNull String screenId, String query) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(screenId, "screenId");
            Bundle bundle = new Bundle();
            bundle.putParcelable("argument_temp_photo_uri", uri);
            bundle.putString("argument_screen_id", screenId);
            bundle.putString("argument_search_query", query);
            return bundle;
        }

        public Companion() {
        }
    }

    public UtilityServicesPhotoTakenFragment() {
        AbstractC18455c<String> abstractC18455cRegisterForActivityResult = registerForActivityResult(new g(), new InterfaceC18453a() { // from class: MQ.e
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                UtilityServicesPhotoTakenFragment.p3(this.f30471a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermission = abstractC18455cRegisterForActivityResult;
        AbstractC18455c<Uri> abstractC18455cRegisterForActivityResult2 = registerForActivityResult(new j(), new InterfaceC18453a() { // from class: MQ.f
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                UtilityServicesPhotoTakenFragment.q3(this.f30472a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult2, "registerForActivityResult(...)");
        this.takePhoto = abstractC18455cRegisterForActivityResult2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, ExtendableFAB extendableFAB, View view) {
        T t11 = (T) utilityServicesPhotoTakenFragment.H1();
        Context context = extendableFAB.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        t11.S(context);
    }

    public static final Unit j3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        utilityServicesPhotoTakenFragment.takePhoto.a(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit k3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (w.b(utilityServicesPhotoTakenFragment, "android.permission.CAMERA")) {
            ((T) utilityServicesPhotoTakenFragment.H1()).X();
        } else if (utilityServicesPhotoTakenFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            utilityServicesPhotoTakenFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        } else {
            utilityServicesPhotoTakenFragment.requestPermission.a("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    public static final Unit l3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C21424c0 c21424c0 = utilityServicesPhotoTakenFragment.binding;
        if (c21424c0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21424c0 = null;
        }
        c21424c0.f159818d.setImageURI(it);
        return Unit.INSTANCE;
    }

    public static final Unit m3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        utilityServicesPhotoTakenFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_PHOTO_SENT);
        return Unit.INSTANCE;
    }

    public static final Unit n3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        utilityServicesPhotoTakenFragment.b1().f(new FeatureIbanPayment.Input.Default(null, null, null, 7, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, View view) {
        ((T) utilityServicesPhotoTakenFragment.H1()).X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((T) utilityServicesPhotoTakenFragment.H1()).X();
        } else {
            if (utilityServicesPhotoTakenFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                return;
            }
            utilityServicesPhotoTakenFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q3(UtilityServicesPhotoTakenFragment utilityServicesPhotoTakenFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((T) utilityServicesPhotoTakenFragment.H1()).T();
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<T> I1() {
        return T.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q2(u0._829_mmfr28_empty_services_search_result_camera_title);
        this.binding = C21424c0.b(view);
        Bundle arguments = getArguments();
        C21424c0 c21424c0 = null;
        if (arguments != null) {
            Object obj = arguments.get("argument_temp_photo_uri");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.net.Uri");
            Uri uri = (Uri) obj;
            C21424c0 c21424c02 = this.binding;
            if (c21424c02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                c21424c02 = null;
            }
            c21424c02.f159818d.setImageURI(uri);
            ((T) H1()).W(uri);
            ((T) H1()).V(arguments.getString("argument_screen_id"), arguments.getString("argument_search_query"));
        }
        ((T) H1()).O().observe(D1(), new t(new Function1() { // from class: MQ.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UtilityServicesPhotoTakenFragment.j3(this.f30473a, (Uri) obj2);
            }
        }));
        ((T) H1()).N().observe(D1(), new t(new Function1() { // from class: MQ.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UtilityServicesPhotoTakenFragment.k3(this.f30474a, (Unit) obj2);
            }
        }));
        ((T) H1()).M().observe(D1(), new t(new Function1() { // from class: MQ.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UtilityServicesPhotoTakenFragment.l3(this.f30475a, (Uri) obj2);
            }
        }));
        ((T) H1()).L().observe(D1(), new t(new Function1() { // from class: MQ.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UtilityServicesPhotoTakenFragment.m3(this.f30476a, (Unit) obj2);
            }
        }));
        ((T) H1()).K().b(D1(), new t<>(new Function1() { // from class: MQ.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return UtilityServicesPhotoTakenFragment.n3(this.f30477a, (Unit) obj2);
            }
        }));
        C21424c0 c21424c03 = this.binding;
        if (c21424c03 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21424c03 = null;
        }
        c21424c03.f159816b.setOnClickListener(new View.OnClickListener() { // from class: MQ.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtilityServicesPhotoTakenFragment.o3(this.f30478a, view2);
            }
        });
        C21424c0 c21424c04 = this.binding;
        if (c21424c04 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21424c0 = c21424c04;
        }
        final ExtendableFAB extendableFAB = c21424c0.f159817c;
        extendableFAB.setText(u0._832_mmfr28_empty_services_search_result_photo_send_action);
        extendableFAB.setProceedEnabled(true);
        extendableFAB.setOnClickListener(new View.OnClickListener() { // from class: MQ.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtilityServicesPhotoTakenFragment.i3(this.f30479a, extendableFAB, view2);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public int y2() {
        return s0.fragment_utility_services_photo_taken;
    }
}