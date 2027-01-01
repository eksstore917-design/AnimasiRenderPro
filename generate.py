import os,shutil
def w(p,s):
 os.makedirs(os.path.dirname(p) or '.',exist_ok=True)
 open(p,'w').write(s)
w('settings.gradle',"pluginManagement{repositories{google();mavenCentral();gradlePluginPortal()}}\ndependencyResolutionManagement{repositories{google();mavenCentral()}}\nrootProject.name='AnimasiRenderPro'\ninclude ':app'\n")
w('build.gradle',"plugins{id 'com.android.application' version '8.5.2' apply false}\n")
w('app/build.gradle',"plugins{id 'com.android.application'}\nandroid{namespace 'com.animasi.pro';compileSdk 34\ndefaultConfig{applicationId 'com.animasi.pro';minSdk 26;targetSdk 34;versionCode 1;versionName '1.0'}\nbuildTypes{release{minifyEnabled false}}}\n")
w('app/src/main/AndroidManifest.xml','<manifest xmlns:android="http://schemas.android.com/apk/res/android"><application android:label="AnimasiRender Pro" android:theme="@android:style/Theme.Material.NoActionBar"><activity android:name=".MainActivity" android:exported="true"><intent-filter><action android:name="android.intent.action.MAIN"/><category android:name="android.intent.category.LAUNCHER"/></intent-filter></activity></application></manifest>')
os.makedirs('app/src/main/assets',exist_ok=True)
shutil.copy('index.html','app/src/main/assets/index.html')
print('ok')
