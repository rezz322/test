package com.fuib.android.spot.presentation.tab.main.deposits;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fuib.android.spot.presentation.tab.main.deposits.OpenItemComponent;
import kd.c1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mQ.OpenItemPresentation;
import org.jetbrains.annotations.NotNull;

/* compiled from: OpenItemComponent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/deposits/OpenItemComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LmQ/c;", "presentation", "", "G", "(LmQ/c;)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "Lkd/c1;", "z", "Lkd/c1;", "binding", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OpenItemComponent extends ConstraintLayout {

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final c1 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenItemComponent(@NotNull Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        c1 c1VarInflate = c1.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c1VarInflate, "inflate(...)");
        this.binding = c1VarInflate;
    }

    public static final void H(OpenItemPresentation c22814c, View view) {
        Function1<View, Unit> function1A = c22814c.a();
        Intrinsics.checkNotNull(view);
        function1A.invoke(view);
    }

    public static final void I(OpenItemPresentation c22814c, View view) {
        Function1<View, Unit> function1A = c22814c.a();
        Intrinsics.checkNotNull(view);
        function1A.invoke(view);
    }

    public final void G(@NotNull final OpenItemPresentation presentation) {
        Intrinsics.checkNotNullParameter(presentation, "presentation");
        String strD = presentation.getTitle();
        String strC = presentation.getDescription();
        String strB = presentation.getButtonText();
        this.binding.f159822d.setText(strD);
        this.binding.f159821c.setText(strC);
        this.binding.f159820b.setText(strB);
        this.binding.f159820b.setOnClickListener(new View.OnClickListener() { // from class: mQ.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OpenItemComponent.H(presentation, view);
            }
        });
        this.binding.f159823e.setOnClickListener(new View.OnClickListener() { // from class: mQ.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OpenItemComponent.I(presentation, view);
            }
        });
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        super.setOnClickListener(l11);
        this.binding.f159820b.setOnClickListener(l11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenItemComponent(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenItemComponent(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}