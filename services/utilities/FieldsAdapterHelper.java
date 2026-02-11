package com.fuib.android.spot.presentation.tab.services.utilities;

import EQ.b0;
import EQ.r0;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l2.C21841g0;
import org.jetbrains.annotations.NotNull;
import wb.X;

/* compiled from: FieldsAdapterHelper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/FieldsAdapterHelper;", "", "a", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FieldsAdapterHelper {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FieldsAdapterHelper.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/FieldsAdapterHelper$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "view", "Lwb/X;", NetworkFieldNames.FIELDS, "", "a", "(Landroidx/recyclerview/widget/RecyclerView;Lwb/X;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(RecyclerView view, @NotNull X fields) {
            Intrinsics.checkNotNullParameter(fields, "fields");
            if (view != null) {
                final Context context = view.getContext();
                RecyclerView.p pVar = new LinearLayoutManager(context) { // from class: com.fuib.android.spot.presentation.tab.services.utilities.FieldsAdapterHelper$Companion$setupFieldListForDisplay$1$layoutManager$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.p
                    /* renamed from: B */
                    public boolean getIsVScrollAvailable() {
                        return false;
                    }
                };
                b0 b0Var = new b0();
                b0Var.R(fields);
                view.setLayoutManager(pVar);
                view.setAdapter(b0Var);
                view.setItemAnimator(null);
                view.setNestedScrollingEnabled(false);
                C21841g0.J0(view, false);
                view.setItemViewCacheSize(0);
                view.getRecycledViewPool().m(r0.GROUP.ordinal(), 1000);
            }
        }

        public Companion() {
        }
    }
}