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

public class quiz3 extends AppCompatActivity {
    private ArrayList<Questionbundle3> questionbundle3;
    private TextView num3;
    private TextView question3;
    private RadioGroup group3;
    private RadioButton option_a3;
    private RadioButton option_b3;
    private RadioButton option_c3;
    private RadioButton option_d3;
    private Button submit3;
    private int current_number3=0;
    //
    private int tota_point3_counter=0;
    private TextView total_point3;
    //
    private TextView report_total_question3, report_question_correct3, report_question_wrong3, report_total3;
    private  int tag3=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz3);

        typecasr();
        setquizquestion();
        setitemsviews(current_number3);
        submit3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if(group3.getCheckedRadioButtonId()==-1){
                    Toast.makeText(quiz3.this, "Please select one appropraite answer", Toast.LENGTH_SHORT).show();
                }else{

                    if (correct_response()){
                        Toast.makeText(quiz3.this, "Right", Toast.LENGTH_SHORT).show();
                        tota_point3_counter+=2;
                        gonext();


                    }else {
                        Toast.makeText(quiz3.this, "Wrong", Toast.LENGTH_SHORT).show();
                        gonext();
                    }

                }


            }
        });


    }

    private void setitemsviews(int current_number3) {
        question3.setText(questionbundle3.get(current_number3).getText());
        num3.setText(Integer.toString(current_number3+1)+":");
        option_a3.setText(questionbundle3.get(current_number3).getOption_a());
        option_b3.setText(questionbundle3.get(current_number3).getOption_b());
        option_c3.setText(questionbundle3.get(current_number3).getOption_c());
        option_d3.setText(questionbundle3.get(current_number3).getOption_d());
        group3.clearCheck();
        total_point3.setText("Point :"+Integer.toString(tota_point3_counter));
    }

    private void gonext() {
        current_number3++;
        if(current_number3<questionbundle3.size()){
            setitemsviews(current_number3);

        }else {
            Toast.makeText(this, "Finished", Toast.LENGTH_SHORT).show();
            submit3.setEnabled(false);
            resultdialogbox(tag3);
        }
    }

    private void resultdialogbox(int tag3) {
        LayoutInflater layoutInflater=(LayoutInflater)this.getSystemService(LAYOUT_INFLATER_SERVICE);
        View view=layoutInflater.inflate(R.layout.dialog_box,null,false);
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setMessage("Test Report");
        builder.setView(view);
        report_total_question3=view.findViewById(R.id.total_question3);
        report_question_correct3=view.findViewById(R.id.question_correct3);
        report_question_wrong3=view.findViewById(R.id.question_wrong3);
        report_total3=view.findViewById(R.id.total3);
        report_total_question3.setText(Integer.toString(questionbundle3.size()));
        report_question_correct3.setText(Integer.toString(tota_point3_counter));
        report_question_wrong3.setText(Integer.toString(questionbundle3.size()-tota_point3_counter));
        report_total3.setText(Integer.toString(tota_point3_counter));

        Dialog dialog=builder.create();
        dialog.show();

    }

    private boolean correct_response() {
        String answer="";
        RadioButton options=findViewById(group3.getCheckedRadioButtonId());
        if(options==option_a3){
            answer="a";
        } else if (options==option_b3) {
            answer="b";

        } else if (options==option_c3) {
            answer="c";

        } else if (options==option_d3) {
            answer="d";

        }
        return questionbundle3.get(current_number3).is_answered_correct(answer);
    }



    private void setquizquestion() {
        tag3=getIntent().getIntExtra("id",0);
        switch (tag3)
        {
            case 0:
                questionbundle3.add(new Questionbundle3("P=15(P/3+P/5+7)",
                        "5", "P=7P+7","15","Option B","c"));
                questionbundle3.add(new Questionbundle3("|3x+5|=4",
                        "105", "-6","x=-1/3","None","c"));
                questionbundle3.add(new Questionbundle3("|X+4|=3X-8",
                        "12", "-2","4","6","d"));
                questionbundle3.add(new Questionbundle3(" (2-3i)+(6+2i)",
                        "0", "i+8","-i+8","None","c"));
                questionbundle3.add(new Questionbundle3("(-5+4i)+(0+0i)",
                        "5", "i","4i-5","Option C","d"));
                questionbundle3.add(new Questionbundle3(" (7-3i)-(6+2i)",
                        "-3i+2i+7-6", "-i+1","-i+8","-i+3","b"));
                questionbundle3.add(new Questionbundle3(" (x-5)(x+3)",
                        "3", "0","x=5, x=-3","x=-5, x=+3","c"));
                questionbundle3.add(new Questionbundle3(" What is 20% of 600",
                        "100", "220","-90","120","d"));
                questionbundle3.add(new Questionbundle3(" 10% of which number is 840",
                        "-8400", "845","57","None","d"));
                questionbundle3.add(new Questionbundle3(" |96-75|",
                        "19", "-19","21","32","c"));
                questionbundle3.add(new Questionbundle3(" {[5(2+3)-16/8 +7(5-4)]/15}*4",
                        "4", "16","-44","8","d"));
                questionbundle3.add(new Questionbundle3(" 1+ 1/1+1/2",
                        "5/3", "3","3/5","None","a"));
                questionbundle3.add(new Questionbundle3(" 1/5/2",
                        "2/10", "2/5","-5","All","b"));
                questionbundle3.add(new Questionbundle3(" 20/13 /10/13",
                        "16", "0","-2","2","d"));
                questionbundle3.add(new Questionbundle3(" 10/13 *7/4 *13/5",
                        "13/5", "5","13","1","d"));

                break;
        }

    }

    private void typecasr() {
        questionbundle3=new ArrayList<Questionbundle3>();
        question3=findViewById(R.id.question3);
        num3=findViewById(R.id.num3);
        group3=findViewById(R.id.group3);
        option_a3=findViewById(R.id.option_a3);
        option_b3=findViewById(R.id.option_b3);
        option_c3=findViewById(R.id.option_c3);
        total_point3=findViewById(R.id.total_point3);
        option_d3=findViewById(R.id.option_d3);
        submit3=findViewById(R.id.sumbit3);

    }
}