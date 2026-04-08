function showRewardedAdJS(sdk, onRewarded, onClose, onError) {
    sdk.adv.showRewardedVideo({
        callbacks: {
            onRewarded: function() { onRewarded(); },
            onClose: function() { onClose(); },
            onError: function(e) { onError(e.toString()); }
        }
    });
}
