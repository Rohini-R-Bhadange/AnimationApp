package com.example.animationapp;
import android.app.*;
import android.os.*;
import android.widget.*;
import android.view.animation.*;
import android.view.*;
public class MainActivity extends Activity {
    ImageView img_logo;
    Button btn_fadein, btn_move, btn_clockwise, btn_blink, btn_slide, btn_zoom;
    Animation anim_fadein, anim_move, anim_clockwise, anim_blink, anim_slide, anim_zoom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        img_logo = findViewById(R.id.img_logo);
        btn_fadein = findViewById(R.id.btn_fadein);
        btn_move = findViewById(R.id.btn_move);
        btn_clockwise = findViewById(R.id.btn_clockwise);
        btn_blink = findViewById(R.id.btn_blink);
        btn_slide = findViewById(R.id.btn_slide);
        btn_zoom = findViewById(R.id.btn_zoom);
        btn_fadein.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                anim_fadein = AnimationUtils.loadAnimation(MainActivity.this, R.anim.fadein);
                img_logo.startAnimation(anim_fadein);
            }
        });
        btn_move.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anim_move = AnimationUtils.loadAnimation(MainActivity.this, R.anim.move);
                img_logo.startAnimation(anim_move);
            }
        });
        btn_clockwise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anim_clockwise = AnimationUtils.loadAnimation(MainActivity.this, R.anim.clockwise);
                img_logo.startAnimation(anim_clockwise);
            }
        });
        btn_blink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anim_blink = AnimationUtils.loadAnimation(MainActivity.this, R.anim.blink);
                img_logo.startAnimation(anim_blink);
            }
        });
        btn_slide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anim_slide = AnimationUtils.loadAnimation(MainActivity.this, R.anim.slide);
                img_logo.startAnimation(anim_slide);
            }
        });
        btn_zoom.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                anim_zoom = AnimationUtils.loadAnimation(MainActivity.this, R.anim.zoom);
                img_logo.startAnimation(anim_zoom);
            }
        });
    }
}
