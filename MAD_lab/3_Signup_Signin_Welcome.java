// ===== Program: SIGN UP -> SIGN IN -> WELCOME (short version) =====
// New Project -> Empty Views Activity -> Java
// Create 2 more screens: right-click package -> New -> Activity -> Empty Views Activity
//   names: Signin  and  Welcome   (Android Studio adds them to the manifest)
//
//   Screen            Drag this                      id      onClick
//   activity_main     EditText username              user
//   activity_main     EditText password              pass
//   activity_main     Button SIGN UP                         signup
//   activity_signin   EditText username              user
//   activity_signin   EditText password              pass
//   activity_signin   Button SIGN IN                         login
//   activity_welcome  TextView "Successful Login"
//
// Demo: sign up with a password like Hello@123, then 2 wrong logins disables the button.


// ---------------- MainActivity.java ----------------
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText user, pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        user = findViewById(R.id.user);
        pass = findViewById(R.id.pass);
    }

    public void signup(View v) {
        String u = user.getText().toString();
        String p = pass.getText().toString();
        if (!u.isEmpty() && p.length() >= 8
                && p.matches(".*[a-z].*")
                && p.matches(".*[A-Z].*")
                && p.matches(".*[0-9].*")
                && p.matches(".*[@#$%&*!].*")) {
            Bundle b = new Bundle();
            b.putString("u", u);
            b.putString("p", p);
            Intent i = new Intent(this, Signin.class);
            i.putExtras(b);
            startActivity(i);
        } else {
            Toast.makeText(this, "Invalid Username or Password",
                    Toast.LENGTH_LONG).show();
        }
    }
}


// ---------------- Signin.java ----------------
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {
    EditText user, pass;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);
        user = findViewById(R.id.user);
        pass = findViewById(R.id.pass);
    }

    public void login(View v) {
        String u = user.getText().toString();
        String p = pass.getText().toString();
        Bundle b = getIntent().getExtras();
        if (u.equals(b.getString("u")) && p.equals(b.getString("p"))) {
            startActivity(new Intent(this, Welcome.class));
        } else {
            count++;
            Toast.makeText(this, "Login Failed", Toast.LENGTH_LONG).show();
            if (count == 2) {
                Toast.makeText(this, "Failed Login Attempts",
                        Toast.LENGTH_LONG).show();
                v.setEnabled(false);
            }
        }
    }
}


// ---------------- Welcome.java ----------------
// Nothing to type - leave it as Android Studio created it.
