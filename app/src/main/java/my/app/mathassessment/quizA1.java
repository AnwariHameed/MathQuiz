package my.app.mathassessment;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class quizA1 extends AppCompatActivity {
    private ArrayList<Questionbar>questionbar;
    private TextView question;
    private TextView num;
    private RadioGroup group;
    private RadioButton btn1;
    private RadioButton btn2;
    private RadioButton btn3;
    private RadioButton btn4;
    Button submit;
    private int current_number=0;
    //
    private int total_counter=0;

    private TextView total_tv;
    private TextView report_total_question, report_question_correct, report_question_wrong, report_total_point;
    private int tag=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_a1);
        typcost();
        setlevelquiz();
        setitemview(current_number);
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(group.getCheckedRadioButtonId()==-1){
                    Toast.makeText(quizA1.this, "Please select one appropirate option", Toast.LENGTH_SHORT).show();
                }else{


                }if(correct_options()){
                    Toast.makeText(quizA1.this, "Right", Toast.LENGTH_SHORT).show();
                    total_counter++;

                    gonext();

                }else {
                    Toast.makeText(quizA1.this, "Wrong", Toast.LENGTH_SHORT).show();
                    gonext();
                }
            }
        });
    }

    private void gonext() {
        current_number++;
        if(current_number<questionbar.size()){
            setitemview(current_number);

        }else{
            Toast.makeText(this, "The program has been finished", Toast.LENGTH_SHORT).show();
            submit.setEnabled(false);
            test_result_dialog(tag);

        }
    }

    private void test_result_dialog(int tag) {
        LayoutInflater layoutInflater=(LayoutInflater)this.getSystemService(LAYOUT_INFLATER_SERVICE);
        View view=layoutInflater.inflate(R.layout.test_result_dialog,null,false);

        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setTitle("Test Report");
        builder.setView(view);
        report_total_question=view.findViewById(R.id.total_question);
        report_question_correct=view.findViewById(R.id.question_correct);
        report_question_wrong=view.findViewById(R.id.question_wrong);
        report_total_point=view.findViewById(R.id.total_point);
        report_total_question.setText(Integer.toString(questionbar.size()));
        report_question_correct.setText(Integer.toString(total_counter));
        report_question_wrong.setText(Integer.toString(questionbar.size()-total_counter));
        report_total_point.setText(Integer.toString(total_counter));
        Dialog dialog=builder.create();
        dialog.show();

    }

    private boolean correct_options() {
        String answer = "";
        RadioButton select_answer = findViewById(group.getCheckedRadioButtonId());
        if (select_answer == btn1) {
            answer = "a";
        } else if (select_answer == btn2) {
            answer = "b";

        } else if (select_answer == btn3) {
            answer = "c";

        } else if (select_answer == btn4) {
            answer = "d";

        }
        return questionbar.get(current_number).is_answer_correct(answer);
    }


    private void setitemview(int current_number) {
        question.setText(questionbar.get(current_number).getText_view());
        num.setText(Integer.toString(current_number+1)+":");
        btn1.setText(questionbar.get(current_number).getOption_a());
        btn2.setText(questionbar.get(current_number).getOption_b());
        btn3.setText(questionbar.get(current_number).getOption_c());
        btn4.setText(questionbar.get(current_number).getOption_d());
        group.clearCheck();
        total_tv.setText("Points : "+Integer.toString(total_counter));
    }

    private void setlevelquiz() {
        tag=getIntent().getIntExtra("child id",0);
        switch (tag){
            case 0:
                questionbar.add(new Questionbar("4+6/1*2-5 =",
                        "3","12","5","Option A","d"));
                questionbar.add((new Questionbar("3+2/1*3-5",
                        "12","-4","4","6","c")));
                questionbar.add((new Questionbar("4315 divided by 3",
                        "1500","1,438","1,439","Option A","b")));
                questionbar.add((new Questionbar("21/3*2-6+9",
                        "21","10/3","16","17","d")));
                questionbar.add((new Questionbar("2[3/(4-3)+5",
                        "15","16","9","No One","b")));
                questionbar.add((new Questionbar("12/12/3*2-4",
                        "-6","-3","3","-9","b")));
                questionbar.add((new Questionbar("2[3+2(3-1)]",
                        "18","21","14","Option B","c")));
                questionbar.add((new Questionbar("3^4",
                        "27","71","69","81","d")));
                questionbar.add((new Questionbar("5+4-8",
                        "-1","1","6","Option B","d")));
                questionbar.add((new Questionbar("52/2/13-2",
                        "0","2","10","-0","a")));
                questionbar.add((new Questionbar("5+2*6/3-2",
                        "17","8","7","-7","c")));
                questionbar.add((new Questionbar("2^0",
                        "infinite","0","2","1","d")));
                questionbar.add((new Questionbar("74 multiply by 12",
                        "750","888","900","Option B","d")));
                questionbar.add((new Questionbar("72134 divided by 10",
                        "7213","7213.4","-7213","7111","b")));
                questionbar.add((new Questionbar("3*(4+5)",
                        "21","-27","27","18","a")));
                break;

        }


    }

    private void typcost() {
        questionbar=new ArrayList<Questionbar>();
        question=findViewById(R.id.question);
        num=findViewById(R.id.num);
        group=findViewById(R.id.group);
        btn1=findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        total_tv=findViewById(R.id.total_tv);

        btn4=findViewById(R.id.btn4);
        submit=findViewById(R.id.submit);
    }
}