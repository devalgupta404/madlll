// ===== Program: TEXT TO SPEECH (short version) =====
// activity_main.xml:
//   EditText   id = t
//   Button     onClick = speak
// No sound? Turn up media volume. Still silent? Add in AndroidManifest.xml above <application :
//   <queries>
//       <intent>
//           <action android:name="android.intent.action.TTS_SERVICE" />
//       </intent>
//   </queries>

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText t;
    TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        t = findViewById(R.id.t);
        tts = new TextToSpeech(this, i -> { });
    }

    public void speak(View v) {
        tts.speak(t.getText().toString(),
                TextToSpeech.QUEUE_FLUSH, null, null);
    }
}
