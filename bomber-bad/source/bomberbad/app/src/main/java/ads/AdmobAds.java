package ads;//package ads;
//
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import ha.gapps.game.badbomb.R;

/**
 * Created by phuct9 on 5/21/2017.
 */
public class AdmobAds {

    private AdView mAdView;
    public InterstitialAd mInterstitialAd;
    private Handler handler = new Handler();

    public AdmobAds(Activity act){
        MobileAds.initialize(act, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
            }
        });
        banner(act);
        interstitial(act);
        bannersetting(act);
    }

    private void banner(Context ctx){
        mAdView = new AdView(ctx);
        mAdView.setAdUnitId("ca-app-pub-2174730969685563/7120086668");
        mAdView.setAdSize(AdSize.BANNER);
        AdRequest.Builder builder = new AdRequest.Builder();
        mAdView.loadAd(builder.build());
        mAdView.setAdListener(new AdListener() {
            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the user is about to return
                // to the app after tapping on an ad.
            }

            @Override
            public void onAdFailedToLoad(LoadAdError adError) {
                // Code to be executed when an ad request fails.
            }

            @Override
            public void onAdImpression() {
                // Code to be executed when an impression is recorded
                // for an ad.
            }

            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when an ad opens an overlay that
                // covers the screen.
            }
        });
    }

    private void interstitial(Context ctx){
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(ctx,"ca-app-pub-2174730969685563/9366389327", adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        // The mInterstitialAd reference will be null until
                        // an ad is loaded.
                        mInterstitialAd = interstitialAd;
                        Log.i("MyDebug", "onAdLoaded");
                        mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback(){
                            @Override
                            public void onAdClicked() {
                                // Called when a click is recorded for an ad.
                                Log.d("MyDebug", "Ad was clicked.");
                            }

                            @Override
                            public void onAdDismissedFullScreenContent() {
                                // Called when ad is dismissed.
                                // Set the ad reference to null so you don't show the ad a second time.
                                Log.d("MyDebug", "Ad dismissed fullscreen content.");
                                mInterstitialAd = null;
                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                // Called when ad fails to show.
                                Log.e("MyDebug", "Ad failed to show fullscreen content.");
                                mInterstitialAd = null;
                            }

                            @Override
                            public void onAdImpression() {
                                // Called when an impression is recorded for an ad.
                                Log.d("MyDebug", "Ad recorded an impression.");
                            }

                            @Override
                            public void onAdShowedFullScreenContent() {
                                // Called when ad is shown.
                                Log.d("MyDebug", "Ad showed fullscreen content.");
                            }
                        });
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                        Log.d("MyDebug", loadAdError.toString());
                        mInterstitialAd = null;
                    }
                });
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

    public void interstitialshow(final Activity act){
     handler.post(new Runnable() {
         @Override
         public void run() {
             if (mInterstitialAd != null) {
                 mInterstitialAd.show(act);
             } else {
                 Log.d("MyDebug", "The interstitial ad wasn't ready yet.");
                 interstitial(act);
             }

         }
     });
    }

    private void bannersetting(Activity act) {
        if (mAdView!=null)
            act.addContentView(mAdView,new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }
}
