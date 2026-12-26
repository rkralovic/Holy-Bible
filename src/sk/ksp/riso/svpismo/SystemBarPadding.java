package sk.ksp.riso.svpismo;

import android.view.View;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

final class SystemBarPadding {
  private SystemBarPadding() {}

  static void applyTo(View target) {
    final int initialLeft = target.getPaddingLeft();
    final int initialTop = target.getPaddingTop();
    final int initialRight = target.getPaddingRight();
    final int initialBottom = target.getPaddingBottom();

    ViewCompat.setOnApplyWindowInsetsListener(target, (view, insets) -> {
      Insets safe = insets.getInsets(WindowInsetsCompat.Type.systemBars()
          | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
      view.setPadding(initialLeft + safe.left, initialTop + safe.top,
          initialRight + safe.right, initialBottom + safe.bottom);
      return insets;
    });
    ViewCompat.requestApplyInsets(target);
  }
}
