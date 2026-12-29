// ===== Program: WALLPAPER (short version) =====
// New Project -> Empty Views Activity -> Java
// activity_main.xml:
//   Button "CLICK HERE TO CHANGE WALLPAPER"   onClick = change
// 1) Paste 3 pictures into res/drawable named one.jpg two.jpg three.jpg (small letters only)
// 2) AndroidManifest.xml - add just above <application :
//      <uses-permission android:name="android.permission.SET_WALLPAPER" />
// Testing: use 3000 instead of 30000, then change back. Press Home to see the wallpaper.
// For random: pics[new java.util.Random().nextInt(3)]

import android.app.WallpaperManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    int[] pics = {R.drawable.one, R.drawable.two, R.drawable.three};
    int c = 0;
    Handler h = new Handler();
    Runnable r = new Runnable() {
        public void run() {
            try {
                WallpaperManager.getInstance(getApplicationContext())
                        .setResource(pics[c % 3]);
            } catch (Exception e) { }
            c++;
            h.postDelayed(this, 30000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void change(View v) {
        h.removeCallbacks(r);
        h.post(r);
    }
}
