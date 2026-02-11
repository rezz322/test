package com.fuib.android.spot.presentation.tab.services.utility_services.send_photo;

import LQ.T;
import N7.s0;
import N7.u0;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.view.result.ActivityResult;
import com.fuib.android.spot.data.util.w;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesCameraPermissionRationaleFragment;
import g.AbstractC18455c;
import g.InterfaceC18453a;
import h.g;
import h.h;
import kd.C21420a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UtilityServicesCameraPermissionRationaleFragment.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u001c0\u001c0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesCameraPermissionRationaleFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LLQ/T;", "<init>", "()V", "", "y2", "()I", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "D", "Z", "openSettings", "Lg/c;", "", "kotlin.jvm.PlatformType", "E", "Lg/c;", "requestPermission", "Landroid/content/Intent;", "H", "appSettings", "Lkd/a0;", "L", "Lkd/a0;", "binding", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUtilityServicesCameraPermissionRationaleFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtilityServicesCameraPermissionRationaleFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesCameraPermissionRationaleFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,66:1\n29#2:67\n*S KotlinDebug\n*F\n+ 1 UtilityServicesCameraPermissionRationaleFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesCameraPermissionRationaleFragment\n*L\n37#1:67\n*E\n"})
/* loaded from: classes3.dex */
public final class UtilityServicesCameraPermissionRationaleFragment extends BackdropFragment<T> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public boolean openSettings;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<String> requestPermission;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<Intent> appSettings;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public C21420a0 binding;

    public UtilityServicesCameraPermissionRationaleFragment() {
        AbstractC18455c<String> abstractC18455cRegisterForActivityResult = registerForActivityResult(new g(), new InterfaceC18453a() { // from class: MQ.a
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                UtilityServicesCameraPermissionRationaleFragment.e3(this.f30467a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermission = abstractC18455cRegisterForActivityResult;
        AbstractC18455c<Intent> abstractC18455cRegisterForActivityResult2 = registerForActivityResult(new h(), new InterfaceC18453a() { // from class: MQ.b
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                UtilityServicesCameraPermissionRationaleFragment.c3(this.f30468a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult2, "registerForActivityResult(...)");
        this.appSettings = abstractC18455cRegisterForActivityResult2;
    }

    public static final void c3(UtilityServicesCameraPermissionRationaleFragment utilityServicesCameraPermissionRationaleFragment, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (w.b(utilityServicesCameraPermissionRationaleFragment, "android.permission.CAMERA")) {
            utilityServicesCameraPermissionRationaleFragment.b1().a();
        }
    }

    public static final void d3(UtilityServicesCameraPermissionRationaleFragment utilityServicesCameraPermissionRationaleFragment, View view) {
        utilityServicesCameraPermissionRationaleFragment.requestPermission.a("android.permission.CAMERA");
    }

    public static final void e3(UtilityServicesCameraPermissionRationaleFragment utilityServicesCameraPermissionRationaleFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            utilityServicesCameraPermissionRationaleFragment.b1().a();
            return;
        }
        C21420a0 c21420a0 = null;
        if (utilityServicesCameraPermissionRationaleFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            utilityServicesCameraPermissionRationaleFragment.openSettings = false;
            C21420a0 c21420a02 = utilityServicesCameraPermissionRationaleFragment.binding;
            if (c21420a02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c21420a0 = c21420a02;
            }
            c21420a0.f159785b.setText(u0._828_mmfr28_empty_services_search_result_take_photo);
            return;
        }
        if (!utilityServicesCameraPermissionRationaleFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA") && !utilityServicesCameraPermissionRationaleFragment.openSettings) {
            utilityServicesCameraPermissionRationaleFragment.openSettings = true;
            C21420a0 c21420a03 = utilityServicesCameraPermissionRationaleFragment.binding;
            if (c21420a03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                c21420a0 = c21420a03;
            }
            c21420a0.f159785b.setText(u0._831_mmfr28_empty_services_search_result_settings_action);
            return;
        }
        if (utilityServicesCameraPermissionRationaleFragment.openSettings) {
            AbstractC18455c<Intent> abstractC18455c = utilityServicesCameraPermissionRationaleFragment.appSettings;
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + utilityServicesCameraPermissionRationaleFragment.requireContext().getPackageName()));
            abstractC18455c.a(intent);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<T> I1() {
        return T.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q2(u0._829_mmfr28_empty_services_search_result_camera_title);
        this.openSettings = !shouldShowRequestPermissionRationale("android.permission.CAMERA");
        C21420a0 c21420a0B = C21420a0.b(view);
        this.binding = c21420a0B;
        if (c21420a0B == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21420a0B = null;
        }
        c21420a0B.f159785b.setOnClickListener(new View.OnClickListener() { // from class: MQ.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtilityServicesCameraPermissionRationaleFragment.d3(this.f30469a, view2);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public int y2() {
        return s0.fragment_utility_services_camera_permission_rationale;
    }
}