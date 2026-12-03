package dialogs;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.NonNull;
import android.widget.TextView;
import ha.gapps.game.badbomb.R;

public class AdsPrepareDialog extends Dialog {

    private Handler handler = new Handler();
    private int iLoading;
    private TextView tvCount;

    public AdsPrepareDialog(@NonNull Context context) {
        super(context);
        setOwnerActivity((Activity) context);
        setCancelable(false);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ads_pre_dlg);
        tvCount = findViewById(R.id.tv_count);
        getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
    }

    @Override
    public void show() {
        super.show();
        iLoading = 2;
        count();
    }

    private void count(){
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (iLoading<=0){
                    dismiss();
                }else {
                    tvCount.setText(iLoading+"");
                    iLoading--;
                    count();
                }
            }
        },1000);
    }

}
