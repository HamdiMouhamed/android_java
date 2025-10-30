package com.example.tp0;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout l =new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        TextView tv1 = new TextView(this);
        tv1.setText("Hello wissem");
        TextView tv2 = new TextView(this);
        tv2.setText("bye bye wissem");
        Button b = new Button(this);
        b.setText("ok");
        LinearLayout.LayoutParams Par =
        		new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,
        				LinearLayout.LayoutParams.WRAP_CONTENT);
        b.setLayoutParams(Par);
        Button b2 = new Button(this);
        b2.setText("annuler");
        LinearLayout.LayoutParams Par2 =
        		new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,
        				LinearLayout.LayoutParams.WRAP_CONTENT);
        b.setLayoutParams(Par2);
        LinearLayout l2 =new LinearLayout(this);
        l2.setOrientation(LinearLayout.HORIZONTAL);
        l2.addView(b);
        l2.addView(b2);
        l.addView(tv1);
        l.addView(tv2);
        l.addView(l2);
        setContentView(l);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
    
}
