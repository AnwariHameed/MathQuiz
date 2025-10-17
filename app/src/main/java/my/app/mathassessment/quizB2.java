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

public class quizB2 extends AppCompatActivity {
    ArrayList<Questionmodle4>questionmodel4;
    private TextView number4;
    private TextView question4;
    private RadioGroup group4;
    private RadioButton btn1, btn2, btn3, btn4;
    private Button sumbit4;
    int tag4=0;
    int current_number;
    //
    private int point_counter;
    private TextView point4;
    //
    private TextView report_total_question4, report_question_wrong4, report_question_right4, report_total_point4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_b2);
        typecaast();
        setlevelforquiz();
        itemsonview(current_number);
        sumbit4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (group4.getCheckedRadioButtonId()==-1){
                    Toast.makeText(quizB2.this, "Please select one option", Toast.LENGTH_SHORT).show();
                }else {



                }if (correct_response()){
                    Toast.makeText(quizB2.this, "Right", Toast.LENGTH_SHORT).show();
                    point_counter++;
                    goahead();

                }else {
                    Toast.makeText(quizB2.this, "Wrong", Toast.LENGTH_SHORT).show();
                    goahead();

                }
            }
        });
    }

    private void goahead() {
        current_number++;
        if (current_number<questionmodel4.size()){
            itemsonview(current_number);

        }else {
            Toast.makeText(this, "Finished", Toast.LENGTH_SHORT).show();
            sumbit4.setEnabled(false);
            result_box4(tag4);
        }


    }

    private void result_box4(int tag4) {
        LayoutInflater inflater=(LayoutInflater)this.getSystemService(LAYOUT_INFLATER_SERVICE);
        View view=inflater.inflate(R.layout.last_dialog_box, null, false);

        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setMessage("Test Report");
        builder.setView(view);
        report_total_question4=view.findViewById(R.id.report_total_question4);
        report_question_wrong4=view.findViewById(R.id.report_question_wrong4);
        report_question_right4=view.findViewById(R.id.report_question_right4);
        report_total_point4=view.findViewById(R.id.report_total_point4);

        report_total_question4.setText(Integer.toString(questionmodel4.size()));
        report_question_right4.setText(Integer.toString(point_counter));
        report_question_wrong4.setText(Integer.toString(questionmodel4.size()-point_counter));
        report_total_point4.setText(Integer.toString(point_counter));

        Dialog dialog=builder.create();
        dialog.show();

    }

    private boolean correct_response() {
        String answer="";
        RadioButton select_response=findViewById(group4.getCheckedRadioButtonId());
        if (select_response==btn1){
            answer="a";
        } else if (select_response==btn2) {
            answer="b";

        } else if (select_response==btn3) {
            answer="c";

        } else if (select_response==btn4) {
            answer="d";

        }
        return questionmodel4.get(current_number).is_answer_correct(answer);
    }

    private void itemsonview(int current_number) {
        question4.setText(questionmodel4.get(current_number).getTv());
        number4.setText(Integer.toString(current_number+1)+ ":");
        btn1.setText(questionmodel4.get(current_number).getOption_a());
        btn2.setText(questionmodel4.get(current_number).getOption_b());
        btn3.setText(questionmodel4.get(current_number).getOption_c());
        btn4.setText(questionmodel4.get(current_number).getOption_d());
        group4.clearCheck();
        point4.setText("Point :"+Integer.toString(point_counter));
    }

    private void setlevelforquiz() {
        switch (tag4){
        case 0:
        questionmodel4.add(new Questionmodle4("10 to the power of 3x+5 =",
                "2","-5","-2^3x+5*5^3x+5","2^3x+5*5^3x+5","d"));
        questionmodel4.add(new Questionmodle4("(x+y+1)^2",
                "x^2+y^2+2","x^2+2xy+2x+y^2+2y+1","None","option A","b"));
        questionmodel4.add(new Questionmodle4("2-2=",
                "4","0","-0","1","b"));
        questionmodel4.add(new Questionmodle4("-1^7-2(-1)-5=",
                "6","1","-4","16","b"));
        questionmodel4.add(new Questionmodle4("2(2)/2^2 -4(2)+1",
                "4/3","-3","-6","All","c"));
        questionmodel4.add(new Questionmodle4("add 4x^3 -2x^2 +1 to 7x^2 +12x ",
                "4x^3 +5x^2 +12x+1","4x^3 +5^4 +12x +1","-16","9","a"));
        questionmodel4.add(new Questionmodle4("Substract 4z^6 - 3Z^2 +2Z from -10z^6 +7z^2 -8",
                "18","1","14z^6 -10z^2 -2z +8","22","c"));
        questionmodel4.add(new Questionmodle4("12Y(3Y^2-7Y^2 +1 =)",
                "35y^5-8y^3 +12","36y^5-8y^3+12","12","Option A","b"));
        questionmodel4.add(new Questionmodle4("(w^2 +2)(w^2 +w)",
                "3w^4 +w^3 +6w^2 +2w","8","-19","9","a"));
        questionmodel4.add(new Questionmodle4("(4x^6 -3x)(4x^6 -3x)=",
                "16x^12 -12x^7 -12x^7+9x^2","16x^12-24x^7+9x^2","16x^12-24x^14+9x^2","12","b"));
        break;
    }
    }



    private void typecaast() {
        questionmodel4=new ArrayList<Questionmodle4>();
        number4=findViewById(R.id.number4);
        question4=findViewById(R.id.question4);
        group4=findViewById(R.id.group4);
        btn1=findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        btn4=findViewById(R.id.btn4);
        point4=findViewById(R.id.point4);
        sumbit4=findViewById(R.id.submit4);
    }
}