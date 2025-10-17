package my.app.mathassessment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class quizpage extends AppCompatActivity {
Button levelA1, levelA2, levelB1, levelB2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quizpage);
        levelB2=findViewById(R.id.levelB2);
        levelB2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(quizpage.this, quizB2.class);
                startActivity(intent);
            }
        });
        levelB1=findViewById(R.id.levelB1);
        levelB1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(quizpage.this, quiz3.class);
                startActivity(intent);
            }
        });
        levelA2=findViewById(R.id.levelA2);
        levelA2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(quizpage.this, quizA2.class);
                startActivity(intent);
            }
        });
        levelA1=findViewById(R.id.levelA1);
        levelA1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(quizpage.this, quizA1.class);
                startActivity(intent);
            }
        });
    }
}