package com.applisto.appcloner.classes.secondary;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;
import com.applisto.appcloner.classes.secondary.util.FocusableOverlayView;
import com.applisto.appcloner.classes.secondary.util.Log;
import com.applisto.appcloner.classes.secondary.util.OnSwipeListener;
import com.applisto.appcloner.classes.secondary.util.Utils;
import java.util.Properties;
/* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
public class InAppLiveChat {
    private static final String HTML = "<!doctype html>\n<html lang=\"en\">\n<head>\n    <meta charset=\"utf-8\">\n    <title>Chat</title>\n\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0; maximum-scale=1.0; user-scalable=0;\">\n\n    <style type=\"text/css\">\n\n        html {\n            box-sizing: border-box;\n        }\n\n        *, *:before, *:after {\n            box-sizing: inherit;\n        }\n\n        body {\n            /* -webkit-touch-callout: none;\n            -webkit-user-select: none;\n            -khtml-user-select: none;\n            -moz-user-select: none;\n            -ms-user-select: none;\n            user-select: none; */\n        }\n\n        html, body {\n            height: 100%;\n            margin: 0;\n            padding: 5px;\n        }\n\n        body, input, button {\n            font-family: Roboto;\n            font-size: 15px;\n        }\n\n        button:disabled {\n            opacity: 0.5;\n            pointer-events: none;\n        }\n\n        #chat-view {\n            display: flex;\n            flex-direction: column;\n            height: 100%;\n        }\n\n        #badge-view {\n            height: 100%;\n        }\n\n        #minimize {\n            position: absolute;\n            right: 10px;\n            top: 15px;\n            border: none;\n            background: none;\n        }\n\n        #messages {\n            flex: 1;\n            overflow-y: scroll;\n            padding: 10px;\n            border: 1px solid gray;\n            border-radius: 5px;\n            margin-bottom: 10px;\n        }\n\n        .message {\n            margin-bottom: 5px;\n        }\n\n        .timestamp {\n            display: block;\n            font-size: small;\n            color: gray;\n        }\n\n        .name {\n            background-color: gray;\n            color: white;\n            border-radius: 10px;\n            margin-right: 5px;\n            padding-left: 8px;\n            padding-right: 8px;\n        }\n\n        #inputs {\n            display: inline-flex;\n            width: 100%;\n        }\n\n        input {\n            padding-left: 10px;\n            padding-right: 10px;\n            height: 30px;\n            border: 1px solid gray;\n            border-radius: 5px;\n        }\n\n        #name {\n            width: 15%;\n            min-width: 120px;\n            margin-right: 10px;\n        }\n\n        #message {\n            width: 85%;\n            margin-right: 10px;\n        }\n\n        #send {\n            border: none;\n            background: transparent;\n            cursor: pointer;\n        }\n    </style>\n</head>\n<body>\n\n<div id=\"loading-view\" style=\"height: 100%\">\n    <svg xmlns=\"http://www.w3.org/2000/svg\" xmlns:xlink=\"http://www.w3.org/1999/xlink\"\n         style=\"margin:auto; display:block\" width=\"200px\" height=\"100%\" viewBox=\"0 0 100 100\"\n         preserveAspectRatio=\"xMidYMid\">\n        <g transform=\"rotate(0 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.9166666666666666s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(30 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.8333333333333334s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(60 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.75s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(90 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.6666666666666666s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(120 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.5833333333333334s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(150 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.5s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(180 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.4166666666666667s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(210 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.3333333333333333s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(240 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.25s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(270 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.16666666666666666s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(300 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"-0.08333333333333333s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n        <g transform=\"rotate(330 50 50)\">\n            <rect x=\"48\" y=\"24\" rx=\"0\" ry=\"0\" width=\"4\" height=\"12\" fill=\"#cbcbcb\">\n                <animate attributeName=\"opacity\" values=\"1;0\" keyTimes=\"0;1\" dur=\"1s\" begin=\"0s\"\n                         repeatCount=\"indefinite\"></animate>\n            </rect>\n        </g>\n    </svg>\n</div>\n<div id=\"chat-view\" style=\"display: none\">\n    <button id=\"minimize\" title=\"Minimize\">\n        <svg style=\"width:25px; height: 25px; vertical-align: middle\" viewBox=\"0 0 24 24\">\n            <path fill=\"#000000\"\n                  d=\"M12,2C17.53,2 22,6.47 22,12C22,17.53 17.53,22 12,22C6.47,22 2,17.53 2,12C2,6.47 6.47,2 12,2M15.59,7L12,10.59L8.41,7L7,8.41L10.59,12L7,15.59L8.41,17L12,13.41L15.59,17L17,15.59L13.41,12L17,8.41L15.59,7Z\"/>\n        </svg>\n    </button>\n    <div id=\"messages\"></div>\n    <div id=\"inputs\">\n        <input id=\"name\" placeholder=\"Name\" maxlength=\"50\">\n        <input id=\"message\" placeholder=\"Message\" maxlength=\"500\" onclick=\"onPaste(this)\">\n        <button id=\"send\" title=\"Send\">\n            <svg style=\"width: 25px; height: 25px; vertical-align: middle\" viewBox=\"0 0 24 24\">\n                <path fill=\"#000000\" d=\"M2,21L23,12L2,3V10L17,12L2,14V21Z\"/>\n            </svg>\n        </button>\n    </div>\n</div>\n<div id=\"badge-view\" style=\"display: none\">\n    <svg id=\"badge-icon\" style=\"width:100%; height:100%\" viewBox=\"0 0 24 24\">\n        <path fill=\"#000000\"\n              d=\"M12,3C17.5,3 22,6.58 22,11C22,15.42 17.5,19 12,19C10.76,19 9.57,18.82 8.47,18.5C5.55,21 2,21 2,21C4.33,18.67 4.7,17.1 4.75,16.5C3.05,15.07 2,13.13 2,11C2,6.58 6.5,3 12,3Z\"/>\n    </svg>\n    <svg id=\"badge-icon-new\" style=\"width:100%; height:100%\" viewBox=\"0 0 24 24\">\n        <path fill=\"#000000\"\n              d=\"M12,3C17.5,3 22,6.58 22,11C22,15.42 17.5,19 12,19C10.76,19 9.57,18.82 8.47,18.5C5.55,21 2,21 2,21C4.33,18.67 4.7,17.1 4.75,16.5C3.05,15.07 2,13.13 2,11C2,6.58 6.5,3 12,3M11,14V16H13V14H11M11,12H13V6H11V12Z\"/>\n    </svg>\n</div>\n\n<script src=\"https://www.gstatic.com/firebasejs/7.6.0/firebase-app.js\"></script>\n<script src=\"https://www.gstatic.com/firebasejs/7.6.0/firebase-database.js\"></script>\n<script src=\"https://cdnjs.cloudflare.com/ajax/libs/crypto-js/3.1.2/rollups/aes.js\"></script>\n\n<script>\n\n    var roomName = '';\n    var encryptionKey = '';\n    var name = '';\n    try {\n        roomName = window.callback.getRoomName();\n        encryptionKey = window.callback.getEncryptionKey();\n        name = window.callback.getName();\n    } catch (e) {\n        console.error(e);\n    }\n\n    console.log('roomName: ' + roomName);\n    console.log('encryptionKey: ' + encryptionKey);\n    console.log('name: ' + name);\n\n    var loadingViewDiv = document.getElementById('loading-view');\n    var chatViewDiv = document.getElementById('chat-view');\n    var badgeViewDiv = document.getElementById('badge-view');\n    var badgeIcon = document.getElementById('badge-icon');\n    var badgeIconNew = document.getElementById('badge-icon-new');\n\n    var messagesDiv = document.getElementById('messages');\n    var nameInput = document.getElementById('name');\n    var messageInput = document.getElementById('message');\n    var minimizeButton = document.getElementById('minimize');\n    var sendButton = document.getElementById('send');\n\n    try {\n        nameInput.placeholder = window.callback.getString('label_name');\n        messageInput.placeholder = window.callback.getString('label_message');     \n    } catch (e) {\n        console.error(e);\n    }\n\n    nameInput.value = name;\n\n    var firebaseConfig = {\n        apiKey: \"AIzaSyCrO4LbeGt1giXtx8I5v2mfqgPgQSxf8X4\",\n        authDomain: \"appcloner-chat.firebaseapp.com\",\n        databaseURL: \"https://appcloner-chat.firebaseio.com\",\n        projectId: \"appcloner-chat\",\n        storageBucket: \"appcloner-chat.appspot.com\",\n        messagingSenderId: \"481301292837\",\n        appId: \"1:481301292837:web:7359c72c368fed079edccc\"\n    };\n    firebase.initializeApp(firebaseConfig);\n\n    var database = firebase.database();\n\n    function htmlEncode(str) {\n        return String(str).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/\"/g, '&quot;');\n    }\n\n    function addMessage(message) {\n        //console.log(JSON.stringify(message));\n        try {\n\n            var bottom = messagesDiv.scrollTop >= (messagesDiv.scrollHeight - messagesDiv.offsetHeight);\n\n            var date = new Date(message.timestamp).toLocaleTimeString();\n            var name = CryptoJS.AES.decrypt(message.name, encryptionKey).toString(CryptoJS.enc.Utf8);\n            var text = CryptoJS.AES.decrypt(message.text, encryptionKey).toString(CryptoJS.enc.Utf8);\n            messagesDiv.innerHTML += '<div class=\"message\" onclick=\"onCopy(this)\"><span class=\"timestamp\">' + date + '</span><span class=\"name\">' + htmlEncode(name) + '</span><span>' + htmlEncode(text) + '</span></div>';\n\n            if (bottom) {\n                messagesDiv.scrollTop = messagesDiv.scrollHeight;\n            }\n\n        } catch (e) {\n            console.error(e);\n        }\n    }\n\n    var touchtime = 0;\n\n    function onCopy(el) {\n\n        var now = new Date().getTime();\n        if (touchtime == 0) {\n            touchtime = now;\n        } else {\n            if (now - touchtime < 800) {\n                try {\n                    var str = el.getElementsByTagName('span')[2].textContent;\n                    window.callback.setClipboard(str);\n                } catch (e) {\n                    console.error(e);\n                }\n                touchtime = 0;\n            } else {\n                touchtime = now;\n            }\n        }\n    }\n\n    function onPaste(el) {\n\n        var now = new Date().getTime();\n        if (touchtime == 0) {\n            touchtime = now;\n        } else {\n            if (now - touchtime < 800) {\n                try {\n                    var str = window.callback.getClipboard();\n                    if (str) {\n                        el.value = str;\n                        onChange();\n                    }\n                } catch (e) {\n                    console.error(e);\n                }\n                touchtime = 0;\n            } else {\n                touchtime = now;\n            }\n        }\n    }\n\n    var messagesRef = database.ref('messages/' + roomName);\n    messagesRef.orderByChild('timestamp').limitToLast(100).on('child_added', function (message) {\n        addMessage(message.val());\n        badgeIcon.style.display = 'none';\n        badgeIconNew.style.display = '';\n    });\n\n    // Fetch a dummy value to hide the loading view\n    database.ref('/').once('value').then(function (snapshot) {\n        loadingViewDiv.style.display = 'none';\n        chatViewDiv.style.display = '';\n\n        messagesDiv.scrollTop = messagesDiv.scrollHeight;\n    });\n\n    var onChange = function () {\n        sendButton.disabled = !nameInput.value || !messageInput.value;\n\n        try {\n            window.callback.setName(nameInput.value);\n        } catch (e) {\n            console.error(e);\n        }\n    };\n    nameInput.onchange = onChange;\n    nameInput.onkeyup = onChange;\n    messageInput.onchange = onChange;\n    messageInput.onkeyup = onChange;\n    onChange();\n\n    var onSend = function () {\n        var name = nameInput.value;\n        var text = messageInput.value;\n        console.log('name: ' + name);\n        console.log('text: ' + text);\n        if (name && text) {\n            var newMessageKey = messagesRef.push().key;\n            name = CryptoJS.AES.encrypt(name, encryptionKey);\n            text = CryptoJS.AES.encrypt(text, encryptionKey);\n            var message = {\n                name: name.toString(),\n                text: text.toString(),\n                timestamp: Date.now()\n            };\n            //console.log(JSON.stringify(message));\n            var updates = {};\n            updates[newMessageKey] = message;\n            messagesRef.update(updates);\n            messageInput.value = '';\n            onChange();\n        }\n    };\n\n    sendButton.onclick = onSend;\n    messageInput.onkeydown = function (event) {\n        if (event.keyCode === 13) {\n            onSend();\n        }\n    };\n\n    minimizeButton.onclick = function () {\n\n        chatViewDiv.style.display = 'none';\n        badgeViewDiv.style.display = '';\n        badgeIcon.style.display = '';\n        badgeIconNew.style.display = 'none';\n        window.callback.minimize();\n    };\n\n    badgeViewDiv.onclick = function () {\n\n        chatViewDiv.style.display = '';\n        badgeViewDiv.style.display = 'none';\n        window.callback.restore();\n        messagesDiv.scrollTop = messagesDiv.scrollHeight;\n    };\n\n</script>\n\n</body>\n</html>";
    private static final String PREF_KEY_CHAT_GRAVITY = "app_cloner_chat_gravity";
    private static final String PREF_KEY_CHAT_NAME = "app_cloner_chat_name";
    private static int sGravity;
    private static boolean sMinimized;
    private static FocusableOverlayView sOverlayView;
    private static Properties sStringsProperties;
    private static final String TAG = InAppLiveChat.class.getSimpleName();
    private static Handler sHandler = new Handler();

    public static void install(final Context context, String roomName, String encryptionKey, float opacity, Properties stringsProperties) {
        String str = TAG;
        Log.i(str, "install; roomName: " + roomName + ", encryptionKey: " + encryptionKey + ", opacity: " + opacity);
        sStringsProperties = stringsProperties;
        final SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        if (TextUtils.isEmpty(encryptionKey)) {
            encryptionKey = "sdifer2314sdkjfnasdkf";
        }
        sGravity = preferences.getInt(PREF_KEY_CHAT_GRAVITY, 8388693);
        final GestureDetector detector = new GestureDetector(context, new OnSwipeListener() { // from class: com.applisto.appcloner.classes.secondary.InAppLiveChat.1
            @Override // com.applisto.appcloner.classes.secondary.util.OnSwipeListener
            protected boolean onSwipe(OnSwipeListener.Direction swipeDirection, MotionEvent e1, MotionEvent e2) {
                if (InAppLiveChat.sMinimized) {
                    int i = AnonymousClass4.$SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction[swipeDirection.ordinal()];
                    if (i == 1) {
                        InAppLiveChat.sGravity &= -81;
                        InAppLiveChat.sGravity |= 48;
                    } else if (i == 2) {
                        InAppLiveChat.sGravity &= -49;
                        InAppLiveChat.sGravity |= 80;
                    } else if (i == 3) {
                        InAppLiveChat.sGravity &= -8388614;
                        InAppLiveChat.sGravity |= 8388611;
                    } else if (i == 4) {
                        InAppLiveChat.sGravity &= -8388612;
                        InAppLiveChat.sGravity |= 8388613;
                    }
                    InAppLiveChat.sOverlayView.update();
                    preferences.edit().putInt(InAppLiveChat.PREF_KEY_CHAT_GRAVITY, InAppLiveChat.sGravity).apply();
                    return false;
                }
                return false;
            }
        });
        WebView webView = new WebView(context) { // from class: com.applisto.appcloner.classes.secondary.InAppLiveChat.2
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent ev) {
                detector.onTouchEvent(ev);
                return super.dispatchTouchEvent(ev);
            }

            @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                try {
                    loadData(InAppLiveChat.HTML, "text/html", "UTF-8");
                } catch (Exception e) {
                    Log.w(InAppLiveChat.TAG, e);
                }
            }
        };
        webView.setWebChromeClient(new WebChromeClient());
        webView.getSettings().setSupportZoom(false);
        webView.getSettings().setBuiltInZoomControls(false);
        webView.getSettings().setDefaultZoom(WebSettings.ZoomDensity.FAR);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new Callback(context, roomName, encryptionKey, preferences), "callback");
        webView.setAlpha(opacity);
        sOverlayView = new FocusableOverlayView() { // from class: com.applisto.appcloner.classes.secondary.InAppLiveChat.3
            @Override // com.applisto.appcloner.classes.secondary.util.FocusableOverlayView
            public void start() {
                boolean unused = InAppLiveChat.sMinimized = false;
                super.start();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.applisto.appcloner.classes.secondary.util.FocusableOverlayView
            public WindowManager.LayoutParams createLayoutParams() {
                WindowManager.LayoutParams params = super.createLayoutParams();
                if (InAppLiveChat.sMinimized) {
                    int size = Utils.dp2px(context, 48.0f);
                    params.width = size;
                    params.height = size;
                } else {
                    params.width = -1;
                    params.height = Utils.dp2px(context, 192.0f);
                    try {
                        Point realScreenSize = Utils.getRealScreenSize(this.mWindowManager.getDefaultDisplay());
                        int maxWidth = Utils.dp2px(context, 472.0f);
                        if (realScreenSize.x > maxWidth) {
                            params.width = maxWidth;
                        }
                    } catch (Exception e) {
                        Log.w(InAppLiveChat.TAG, e);
                    }
                }
                params.gravity = InAppLiveChat.sGravity;
                return params;
            }
        }.install(webView);
    }

    /* renamed from: com.applisto.appcloner.classes.secondary.InAppLiveChat$4  reason: invalid class name */
    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction = new int[OnSwipeListener.Direction.values().length];

        static {
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction[OnSwipeListener.Direction.UP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction[OnSwipeListener.Direction.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction[OnSwipeListener.Direction.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$applisto$appcloner$classes$secondary$util$OnSwipeListener$Direction[OnSwipeListener.Direction.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    /* loaded from: /home/ashm/xtc-z9-dump-20261227/analysis/rev/full/so_decrypted/appsettings_natives_sec_blob/classes.dex */
    private static class Callback {
        private final Context mContext;
        private final String mEncryptionKey;
        private final SharedPreferences mPreferences;
        private final String mRoomName;

        private Callback(Context context, String roomName, String encryptionKey, SharedPreferences preferences) {
            this.mContext = context;
            this.mRoomName = roomName;
            this.mEncryptionKey = encryptionKey;
            this.mPreferences = preferences;
        }

        @JavascriptInterface
        public String getRoomName() {
            return this.mRoomName;
        }

        @JavascriptInterface
        public String getEncryptionKey() {
            return this.mEncryptionKey;
        }

        @JavascriptInterface
        public String getName() {
            return this.mPreferences.getString(InAppLiveChat.PREF_KEY_CHAT_NAME, "");
        }

        @JavascriptInterface
        public void setName(String name) {
            this.mPreferences.edit().putString(InAppLiveChat.PREF_KEY_CHAT_NAME, name).apply();
        }

        @JavascriptInterface
        public void minimize() {
            Log.i(InAppLiveChat.TAG, "minimize; ");
            boolean unused = InAppLiveChat.sMinimized = true;
            InAppLiveChat.sHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$InAppLiveChat$Callback$oadrF1hD0ollZmMHOoJs2wKu8AU
                @Override // java.lang.Runnable
                public final void run() {
                    InAppLiveChat.sOverlayView.update();
                }
            });
        }

        @JavascriptInterface
        public void restore() {
            Log.i(InAppLiveChat.TAG, "restore; ");
            boolean unused = InAppLiveChat.sMinimized = false;
            InAppLiveChat.sHandler.post(new Runnable() { // from class: com.applisto.appcloner.classes.secondary.-$$Lambda$InAppLiveChat$Callback$RlTcIms87WACTFZXvCAxrG4SkOY
                @Override // java.lang.Runnable
                public final void run() {
                    InAppLiveChat.sOverlayView.update();
                }
            });
        }

        @JavascriptInterface
        public void setClipboard(String message) {
            String str = InAppLiveChat.TAG;
            Log.i(str, "setClipboard; message: " + message);
            try {
                ClipboardManager clipboardManager = (ClipboardManager) this.mContext.getSystemService("clipboard");
                clipboardManager.setText(message);
                Toast.makeText(this.mContext, InAppLiveChat.sStringsProperties.getProperty("message_copied_message"), 0).show();
            } catch (Exception e) {
                Log.w(InAppLiveChat.TAG, e);
            }
        }

        @JavascriptInterface
        public String getClipboard() {
            Log.i(InAppLiveChat.TAG, "getClipboard; ");
            try {
                ClipboardManager clipboardManager = (ClipboardManager) this.mContext.getSystemService("clipboard");
                ClipData clip = clipboardManager.getPrimaryClip();
                if (clip != null && clip.getItemCount() > 0) {
                    Toast.makeText(this.mContext, InAppLiveChat.sStringsProperties.getProperty("message_pasted_message"), 0).show();
                    return clip.getItemAt(0).coerceToText(this.mContext).toString();
                }
                return null;
            } catch (Exception e) {
                Log.w(InAppLiveChat.TAG, e);
                return null;
            }
        }

        @JavascriptInterface
        public String getString(String key) {
            return InAppLiveChat.sStringsProperties.getProperty(key);
        }
    }
}
