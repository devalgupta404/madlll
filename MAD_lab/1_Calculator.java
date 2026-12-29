// ===== Program: CALCULATOR (short version) =====
// New Project -> Empty Views Activity -> Java
// activity_main.xml (drag, set id / onClick in Attributes, then magic wand "Infer Constraints"):
//   EditText (delete default text)   id = t
//   Buttons 0-9 and .                onClick = digit
//   Buttons + - * /                  onClick = operator   (button text must be exactly + - * /)
//   Button =                         onClick = equal
//   Button C                         onClick = clear
// Always type a number before pressing an operator or = (empty box crashes).

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText t;
    float a, b;
    String op = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        t = findViewById(R.id.t);
    }

    public void digit(View v) {
        t.append(((Button) v).getText());
    }

    public void operator(View v) {
        a = Float.parseFloat(t.getText().toString());
        op = ((Button) v).getText().toString();
        t.setText("");
    }

    public void equal(View v) {
        b = Float.parseFloat(t.getText().toString());
        if (op.equals("+")) t.setText("" + (a + b));
        if (op.equals("-")) t.setText("" + (a - b));
        if (op.equals("*")) t.setText("" + (a * b));
        if (op.equals("/")) t.setText("" + (a / b));
    }

    public void clear(View v) {
        t.setText("");
    }
}
