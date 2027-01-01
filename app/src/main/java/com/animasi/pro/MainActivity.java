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
 ValueCallback<Uri[]> fileCb;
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
  web.setWebChromeClient(new WebChromeClient(){
   public boolean onShowFileChooser(WebView v,ValueCallback<Uri[]> cb,FileChooserParams p){
    fileCb=cb;
    Intent i=new Intent(Intent.ACTION_GET_CONTENT);
    i.setType("*/*");
    i.addCategory(Intent.CATEGORY_OPENABLE);
    startActivityForResult(Intent.createChooser(i,"Pilih file ZIP"),1);
    return true;
   }
  });
  web.loadUrl("file:///android_asset/index.html");
 }
 protected void onActivityResult(int req,int res,Intent data){
  super.onActivityResult(req,res,data);
  if(req==1&&fileCb!=null){
   Uri[] result=null;
   if(res==RESULT_OK&&data!=null&&data.getData()!=null)
    result=new Uri[]{data.getData()};
   fileCb.onReceiveValue(result);
   fileCb=null;
  }
 }
 public void onBackPressed(){
  if(web.canGoBack())web.goBack();else super.onBackPressed();
 }
}
