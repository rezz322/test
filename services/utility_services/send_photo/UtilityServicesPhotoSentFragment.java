package com.fuib.android.spot.presentation.tab.services.utility_services.send_photo;

import LQ.T;
import N7.s0;
import N7.u0;
import android.os.Bundle;
import android.view.View;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.expandableFAB.ExtendableFAB;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoSentFragment;
import kd.C21422b0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zP.FormDescriptor;

/* compiled from: UtilityServicesPhotoSentFragment.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/send_photo/UtilityServicesPhotoSentFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LLQ/T;", "<init>", "()V", "", "y2", "()I", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "K2", "Lkd/b0;", "D", "Lkd/b0;", "binding", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UtilityServicesPhotoSentFragment extends BackdropFragment<T> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public C21422b0 binding;

    public static final void a3(UtilityServicesPhotoSentFragment utilityServicesPhotoSentFragment, View view) {
        utilityServicesPhotoSentFragment.b1().i(FormDescriptor.MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<T> I1() {
        return T.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void K2() {
        super.K2();
        b1().i(FormDescriptor.SERVICES_MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Q2(u0._829_mmfr28_empty_services_search_result_camera_title);
        C21422b0 c21422b0B = C21422b0.b(view);
        this.binding = c21422b0B;
        if (c21422b0B == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21422b0B = null;
        }
        ExtendableFAB extendableFAB = c21422b0B.f159799b;
        extendableFAB.setText(u0._838_mmfr28_empty_services_search_result_final_thanks_to_main);
        extendableFAB.setProceedEnabled(true);
        extendableFAB.setOnClickListener(new View.OnClickListener() { // from class: MQ.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UtilityServicesPhotoSentFragment.a3(this.f30470a, view2);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public int y2() {
        return s0.fragment_utility_services_photo_sent;
    }
}