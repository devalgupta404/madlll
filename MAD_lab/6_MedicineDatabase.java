// ===== Program: MEDICINE DATABASE (short version) =====
// activity_main.xml:
//   EditText   id = name
//   EditText   id = date
//   Spinner    id = time    (entries attribute = @array/timeoftheday)
//   Button     onClick = insert
//   Button     onClick = fetch
//
// res/values/strings.xml, inside <resources> :
//   <string-array name="timeoftheday">
//       <item>Morning</item>
//       <item>Afternoon</item>
//       <item>Evening</item>
//       <item>Night</item>
//   </string-array>

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText name, date;
    Spinner time;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        name = findViewById(R.id.name);
        date = findViewById(R.id.date);
        time = findViewById(R.id.time);
        db = openOrCreateDatabase("meddb", MODE_PRIVATE, null);
        db.execSQL("create table if not exists med(name text, date text, time text)");
    }

    public void insert(View v) {
        String n = name.getText().toString();
        String d = date.getText().toString();
        String t = time.getSelectedItem().toString();
        db.execSQL("insert into med values(?,?,?)", new String[]{n, d, t});
        Toast.makeText(this, "Data Inserted", Toast.LENGTH_LONG).show();
    }

    public void fetch(View v) {
        String d = date.getText().toString();
        String t = time.getSelectedItem().toString();
        Cursor c = db.rawQuery("select name from med where date=? and time=?",
                new String[]{d, t});
        String s = "";
        while (c.moveToNext()) s = s + c.getString(0) + "\n";
        Toast.makeText(this, s, Toast.LENGTH_LONG).show();
    }
}
