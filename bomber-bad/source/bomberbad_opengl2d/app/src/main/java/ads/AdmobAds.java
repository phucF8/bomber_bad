package ads;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;

import ha.gapps.game.badbomb.R;

/**
 * Created by phuct9 on 5/21/2017.
 */
public class AdmobAds {

    private AdView mAdView;
    public InterstitialAd mInterstitialAd;
    private Handler handler = new Handler();

    public AdmobAds(Activity act){
        banner(act);
        interstitial(act);
        bannersetting(act);
    }

    private void banner(Context ctx){
        mAdView = new AdView(ctx);
        mAdView.setAdUnitId(ctx.getString(R.string.admob_banner_id));
        mAdView.setAdSize(AdSize.BANNER);
        mAdView.loadAd(new AdRequest.Builder().build());
    }

    private void interstitial(Context ctx){
        mInterstitialAd = new InterstitialAd(ctx);
        mInterstitialAd.setAdUnitId(ctx.getString(R.string.admob_interstitial_id));
        mInterstitialAd.setAdListener(new AdListener() {
            @Override
            public void onAdClosed() {
            }
            @Override
            public void onAdLoaded() {
                super.onAdLoaded();
            }
            @Override
            public void onAdFailedToLoad(int i) {
                super.onAdFailedToLoad(i);
            }
        });
        interstitialLoad();
    }

    public void interstitialLoad(){
        if (mInterstitialAd!=null) {
            AdRequest.Builder builder = new AdRequest.Builder();
            builder.addTestDevice("646D49504C0C28BDCE1829C74746AFF7");
            mInterstitialAd.loadAd(builder.build());
        }
    }

    public void bannershow(){
        handler.post(new Runnable() {
            @Override
            public void run() {
                if (mAdView!=null)
                    mAdView.setVisibility(View.VISIBLE);
            }
        });
    }

    public void bannerhide(){
        handler.post(new Runnable() {
            @Override
            public void run() {
                if (mAdView!=null)
                    mAdView.setVisibility(View.GONE);
            }
        });
    }

    public void interstitialshow(){
     handler.post(new Runnable() {
         @Override
         public void run() {
             if (mInterstitialAd!=null) {
                 if (mInterstitialAd.isLoaded()) {
                     mInterstitialAd.show();//hinh nhu sau khi show thi loaded = false luon
                 }else {
                     interstitialLoad();
                 }

             }

         }
     });
    }

    private void bannersetting(Activity act) {
        if (mAdView != null) {
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT);
            p.gravity = Gravity.BOTTOM;
            act.addContentView(mAdView, p);

        }
    }
}
