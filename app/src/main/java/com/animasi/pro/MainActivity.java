package com.animasi.pro;
import android.app.*;
import android.os.*;
import android.webkit.*;
import android.widget.Toast;
import android.content.*;
import android.provider.MediaStore;
import android.net.Uri;
import android.util.Base64;
import java.io.OutputStream;
public class MainActivity extends Activity{
 WebView web;
 public class Bridge{
  @JavascriptInterface
  public void saveVideo(String b64,String ext){
   try{
    byte[] data=Base64.decode(b64,Base64.DEFAULT);
    ContentValues v=new ContentValues();
    v.put(MediaStore.Video.Media.DISPLAY_NAME,"Animasi_"+System.currentTimeMillis()+"."+ext);
    v.put(MediaStore.Video.Media.MIME_TYPE,ext.equals("mp4")?"video/mp4":"video/webm");
    v.put(MediaStore.Video.Media.RELATIVE_PATH,"Movies/AnimasiRenderPro");
    Uri uri=getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI,v);
    OutputStream o=getContentResolver().openOutputStream(uri);
    o.write(data);o.close();
    runOnUiThread(()->Toast.makeText(MainActivity.this,"Tersimpan di Movies/AnimasiRenderPro",Toast.LENGTH_LONG).show());
   }catch(Exception e){
    runOnUiThread(()->Toast.makeText(MainActivity.this,"Gagal simpan: "+e.getMessage(),Toast.LENGTH_LONG).show());
   }
  }
  @JavascriptInterface
  public void toast(String s){
   runOnUiThread(()->Toast.makeText(MainActivity.this,s,Toast.LENGTH_SHORT).show());
  }
 }
 protected void onCreate(Bundle b){
  super.onCreate(b);
  web=new WebView(this);
  setContentView(web);
  WebSettings s=web.getSettings();
  s.setJavaScriptEnabled(true);
  s.setDomStorageEnabled(true);
  s.setMediaPlaybackRequiresUserGesture(false);
  web.addJavascriptInterface(new Bridge(),"Android");
  web.loadUrl("file:///android_asset/index.html");
 }
 public void onBackPressed(){
  if(web.canGoBack())web.goBack();else super.onBackPressed();
 }
}
