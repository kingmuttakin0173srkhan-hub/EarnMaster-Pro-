package com.earnmaster.pro;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.startapp.sdk.adsbase.Ad;
import com.startapp.sdk.adsbase.adlisteners.AdEventListener;
import com.startapp.sdk.adsbase.adlisteners.AdDisplayListener;
import com.startapp.sdk.adsbase.StartAppAd;
import com.startapp.sdk.adsbase.VideoListener;
import com.getcapacitor.JSObject;

@CapacitorPlugin(name = "StartIoRewarded")
public class StartIoRewardedPlugin extends Plugin {
    private boolean adRequestInProgress = false;

    @PluginMethod
    public void showRewardedVideo(PluginCall call) {
        if (adRequestInProgress) {
            call.reject("A rewarded video request is already in progress.");
            return;
        }

        adRequestInProgress = true;
        getActivity().runOnUiThread(() -> {
            final StartAppAd rewardedAd = new StartAppAd(getActivity());
            rewardedAd.loadAd(StartAppAd.AdMode.REWARDED_VIDEO, new AdEventListener() {
                @Override
                public void onReceiveAd(@NonNull Ad ad) {
                    rewardedAd.setVideoListener(new VideoListener() {
                        @Override
                        public void onVideoCompleted() {
                            adRequestInProgress = false;
                            JSObject result = new JSObject();
                            result.put("completed", true);
                            call.resolve(result);
                        }
                    });
                    rewardedAd.showAd(new AdDisplayListener() {
                        @Override
                        public void adHidden(@NonNull Ad hiddenAd) {
                            if (adRequestInProgress) {
                                adRequestInProgress = false;
                                call.reject("The video was closed before completion; no reward was earned.");
                            }
                        }

                        @Override
                        public void adDisplayed(@NonNull Ad displayedAd) { }

                        @Override
                        public void adClicked(@NonNull Ad clickedAd) { }

                        @Override
                        public void adNotDisplayed(@NonNull Ad failedAd) {
                            if (adRequestInProgress) {
                                adRequestInProgress = false;
                                call.reject("The rewarded video could not be displayed.");
                            }
                        }
                    });
                }

                @Override
                public void onFailedToReceiveAd(@Nullable Ad ad) {
                    adRequestInProgress = false;
                    call.reject("No Start.io rewarded video is available right now.");
                }
            });
        });
    }
}
