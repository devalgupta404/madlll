// ===== Program: COUNTER (short version) =====
// New Project -> Empty Views Activity -> Java
// activity_main.xml (then magic wand "Infer Constraints"):
//   TextView (shows the number)   id = t
//   Button START                  onClick = start
//   Button STOP                   onClick = stop
// Import Handler from android.os.Handler (NOT java.util.logging).
// "new Handler()" shows strikethrough - only a warning, it still runs.

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView t;
    int c = 0;
    Handler h = new Handler();
    Runnable r = new Runnable() {
        public void run() {
            c++;
            t.setText("" + c);
            h.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        t = findViewById(R.id.t);
    }

    public void start(View v) {
        h.removeCallbacks(r);
        c = 0;
        h.post(r);
    }

    public void stop(View v) {
        h.removeCallbacks(r);
    }
}
