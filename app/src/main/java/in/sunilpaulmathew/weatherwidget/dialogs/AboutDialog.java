package in.sunilpaulmathew.weatherwidget.dialogs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;

import in.sunilpaulmathew.weatherwidget.BuildConfig;
import in.sunilpaulmathew.weatherwidget.R;

/*
 * Created by sunilpaulmathew <sunil.kde@gmail.com> on August 05, 2026
 */
public class AboutDialog extends BottomSheetDialog {

    @SuppressLint("SetTextI18n")
    public AboutDialog(Context context) {
        super(context);

        View aboutLayout = View.inflate(context, R.layout.layout_about, null);
        MaterialButton mCancelIcon = aboutLayout.findViewById(R.id.cancel_button);
        MaterialTextView mAppTile = aboutLayout.findViewById(R.id.title);
        mAppTile.setText(context.getString(R.string.app_name) + " " + BuildConfig.VERSION_NAME);

        setContentView(aboutLayout);
        aboutLayout.post(() -> {
            FrameLayout bottomSheet = findViewById(com.google.android.material.R.id.design_bottom_sheet);
            if (bottomSheet != null) {
                bottomSheet.getLayoutParams().height = ViewGroup.LayoutParams.WRAP_CONTENT;

                BottomSheetBehavior<FrameLayout> behavior = BottomSheetBehavior.from(bottomSheet);
                behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
                behavior.setSkipCollapsed(true);
                behavior.setFitToContents(true);
            }
        });

        setOnDismissListener(DialogInterface::dismiss);
        mCancelIcon.setOnClickListener(v -> dismiss());

        show();
    }

}