import os
def w(p,s):
 os.makedirs(os.path.dirname(p) or '.',exist_ok=True)
 open(p,'w').write(s)
w('settings.gradle',"rootProject.name='AnimasiRenderPro'\ninclude ':app'\n")
w('build.gradle',"plugins{id 'com.android.application' version '8.5.2' apply false}\n")
w('app/build.gradle',"""plugins{id 'com.android.application'}
android{namespace 'com.animasi.pro';compileSdk 34
defaultConfig{applicationId 'com.animasi.pro';minSdk 26;targetSdk 34;versionCode 1;versionName '1.0'}
buildTypes{release{minifyEnabled false}}}
""")
w('app/src/main/AndroidManifest.xml',"""<manifest xmlns:android="http://schemas.android.com/apk/res/android">
<application android:label="AnimasiRender Pro" android:theme="@android:style/Theme.Material.NoActionBar" android:usesCleartextTraffic="true">
<activity android:name=".MainActivity" android:exported="true" android:screenOrientation="portrait">
<intent-filter><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent-filter>
</activity></application></manifest>
""")
w('app/src/main/java/com/animasi/pro/MainActivity.java',r'''
package com.animasi.pro;
import android.app.*;import android.os.*;import android.webkit.*;import android.widget.Toast;
import android.content.*;import android.provider.MediaStore;import android.net.Uri;import android.util.Base64;
import java.io.OutputStream;
public class MainActivity extends Activity{
 WebView web;
 public class Bridge{
  @JavascriptInterface public void saveVideo(String b64,String ext){
   try{byte[] data=Base64.decode(b64,Base64.DEFAULT);
   ContentValues v=new ContentValues();
   v.put(MediaStore.Video.Media.DISPLAY_NAME,"Animasi_"+System.currentTimeMillis()+"."+ext);
   v.put(MediaStore.Video.Media.MIME_TYPE,ext.equals("mp4")?"video/mp4":"video/webm");
   v.put(MediaStore.Video.Media.RELATIVE_PATH,"Movies/AnimasiRenderPro");
   Uri uri=getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI,v);
   OutputStream o=getContentResolver().openOutputStream(uri);o.write(data);o.close();
   runOnUiThread(()->Toast.makeText(MainActivity.this,"Tersimpan di Movies/AnimasiRenderPro",Toast.LENGTH_LONG).show());
   }catch(Exception e){runOnUiThread(()->Toast.makeText(MainActivity.this
