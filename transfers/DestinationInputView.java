package com.fuib.android.spot.presentation.tab.transfers;

import OQ.f;
import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationInputView.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/DestinationInputView;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getMaxLength", "()I", "max", "", "setMaxLength", "(I)V", "id", "", "onTextContextMenuItem", "(I)Z", "LOQ/f;", "g", "LOQ/f;", "getPasteListener", "()LOQ/f;", "setPasteListener", "(LOQ/f;)V", "pasteListener", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDestinationInputView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DestinationInputView.kt\ncom/fuib/android/spot/presentation/tab/transfers/DestinationInputView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,54:1\n13402#2,2:55\n3829#2:57\n4344#2,2:58\n1#3:60\n37#4:61\n36#4,3:62\n*S KotlinDebug\n*F\n+ 1 DestinationInputView.kt\ncom/fuib/android/spot/presentation/tab/transfers/DestinationInputView\n*L\n39#1:55,2\n48#1:57\n48#1:58,2\n51#1:61\n51#1:62,3\n*E\n"})
/* loaded from: classes3.dex */
public final class DestinationInputView extends AppCompatEditText {

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public f pasteListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationInputView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getMaxLength() {
        InputFilter[] filters = getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        for (InputFilter inputFilter : filters) {
            if (inputFilter instanceof InputFilter.LengthFilter) {
                return ((InputFilter.LengthFilter) inputFilter).getMax();
            }
        }
        return Integer.MAX_VALUE;
    }

    private final void setMaxLength(int max) {
        InputFilter[] filters = getFilters();
        Intrinsics.checkNotNullExpressionValue(filters, "getFilters(...)");
        ArrayList arrayList = new ArrayList();
        for (InputFilter inputFilter : filters) {
            if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                arrayList.add(inputFilter);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(new InputFilter.LengthFilter(max));
        setFilters((InputFilter[]) mutableList.toArray(new InputFilter[0]));
    }

    public final f getPasteListener() {
        return this.pasteListener;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        f fVar;
        int maxLength = getMaxLength();
        boolean z11 = 16908322 == id2;
        if (z11) {
            setMaxLength(Integer.MAX_VALUE);
        }
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(id2);
        if (z11) {
            setMaxLength(maxLength);
        }
        setText(getText());
        if (id2 == 16908322 && (fVar = this.pasteListener) != null) {
            fVar.onPaste();
        }
        return zOnTextContextMenuItem;
    }

    public final void setPasteListener(f fVar) {
        this.pasteListener = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationInputView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestinationInputView(@NotNull Context context, @NotNull AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}