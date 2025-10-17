package my.app.mathassessment;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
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

public class quizA2 extends AppCompatActivity {
    private ArrayList<Questionmodel> questionmodel;
    private TextView question2;
    private TextView num2;
    private RadioGroup group2;
    private Button option_a2;
    private Button option_b2;
    private Button option_c2;
    private Button option_d2;
    private Button submit2;
    private int current_number=0;

    //
    private int total_point_counter=0;
    private TextView total_point_tv;
    //
    private TextView report_total_question2, report_question_correct2,report_question_wrong2, report_total_point2;
    private  int tag2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_a2);
       typecast();
       quizlevel();
       selectitemonview(current_number);
        submit2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(group2.getCheckedRadioButtonId()==-1){
                    Toast.makeText(quizA2.this, "Please choose one appropirate answer", Toast.LENGTH_SHORT).show();
                }else{

                    if(answer_correct()){
                        Toast.makeText(quizA2.this, "Right", Toast.LENGTH_SHORT).show();
                        total_point_counter++;
                        gonext();

                    }else {
                        Toast.makeText(quizA2.this, "Wrong", Toast.LENGTH_SHORT).show();
                        gonext();
                    }

                }

            }
        });



    }

    private void selectitemonview(int current_number) {
        question2.setText(questionmodel.get(current_number).getText_view());
        num2.setText(Integer.toString(current_number+1)+":");
        option_a2.setText(questionmodel.get(current_number).getOption_a());
        option_b2.setText(questionmodel.get(current_number).getOption_b());
        option_c2.setText(questionmodel.get(current_number).getOption_c());
        option_d2.setText(questionmodel.get(current_number).getOption_d());
        group2.clearCheck();
        total_point_tv.setText("Points:"+Integer.toString(total_point_counter));
    }

    private void gonext() {
        current_number++;
        if(current_number<questionmodel.size()){
            selectitemonview(current_number);

        }else {
            Toast.makeText(this, " quiz finished", Toast.LENGTH_SHORT).show();
            submit2.setEnabled(false);

            resultmenu(tag2);


        }
    }

    private void resultmenu(int tag2) {
        LayoutInflater layoutInflater=(LayoutInflater)this.getSystemService(LAYOUT_INFLATER_SERVICE);
        View view=layoutInflater.inflate(R.layout.result_menu, null, false);

        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setMessage("Report Test");
        builder.setView(view);
        report_total_question2=view.findViewById(R.id.total_question2);
        report_question_correct2=view.findViewById(R.id.question_correct2);
        report_question_wrong2=view.findViewById(R.id.question_wrong2);
        report_total_point2=view.findViewById(R.id.total_point2);

        report_total_question2.setText(Integer.toString(questionmodel.size()));
        report_question_correct2.setText(Integer.toString(total_point_counter));
        report_question_wrong2.setText(Integer.toString(questionmodel.size()-total_point_counter));
        report_total_point2.setText(Integer.toString(total_point_counter));
        Dialog dialog=builder.create();
        dialog.show();
    }

    private boolean answer_correct() {
        String answer="";
        RadioButton select_answer=findViewById(group2.getCheckedRadioButtonId());
        if(select_answer== option_a2){
            answer="a";
        }else if (select_answer==option_b2) {
            answer="b";

        } else if (select_answer==option_c2) {
            answer="c";

        } else if (select_answer==option_d2) {
            answer="d";

        }
        return questionmodel.get(current_number).is_answer_correct(answer);
    }

    private void quizlevel() {
        switch (tag2){
            case 0:
                questionmodel.add(new Questionmodel("5/6+3/4",
                        "5/3 ", "10", "19/12", "12", "c"));
                questionmodel.add(new Questionmodel("2/3-4/9",
                        "3 ", "9", "10/3", "3/10", "c"));
                questionmodel.add(new Questionmodel("0/4*2",
                        "8 ", "1", "0", "All", "c"));
                questionmodel.add(new Questionmodel("7^-1*9^-1",
                        "1/9 ", "1/63", "63", "Option B", "d"));
                questionmodel.add(new Questionmodel("(-10/3)(-6/5)",
                        "60/15 ", "4", "-60/15", "None", "b"));
                questionmodel.add(new Questionmodel("11/12/(-3/4)",
                        "19 ", "11", "44", "11/-19", "d"));
                questionmodel.add(new Questionmodel("3Y+(2x+5)",
                        "3Y+2X+5 ", "2x+5", "16", "None", "a"));
                questionmodel.add(new Questionmodel("(2x+Y)(3x-4Y)",
                        "5x^2-5xy ", "6x^2-8xy+3xy-4y^2", "6x^2-5xy-4y^2", "Option A", "c"));
                questionmodel.add(new Questionmodel("(3m-5n)(3m+5n)",
                        " 15mn-25n^2", "9m^2-25n^2", "9m^2+15nm", "All", "b"));
                questionmodel.add(new Questionmodel("(2x-3)(3x^2-2x+3)",
                        "6x^3-4x^2+6x-9x^2+6x-9 ", "6x^3-13x+12x-9", "6x^3-13x^2+12x^2-9", "Option A", "b"));
                questionmodel.add(new Questionmodel("2/3*4/7",
                        "21 ", "8", "25", "8/21", "d"));
                questionmodel.add(new Questionmodel("1/2+1/7",
                        "14 ", "19", "9", "9/14", "d"));
                questionmodel.add(new Questionmodel("8/9-4/5",
                        "8/9 ", "4/45", "36/45", "None", "b"));
                questionmodel.add(new Questionmodel("(-1/10)*3/8",
                        "27", "80", "-3/80", "-21", "c"));
                questionmodel.add(new Questionmodel("(5/7+9/4)",
                        "7 ", "-7", "-34", "36", "d"));
                break;

        }

    }


    private void typecast() {
        questionmodel=new ArrayList<Questionmodel>();
        question2=findViewById(R.id.question2);
        num2=findViewById(R.id.num2);
        option_a2=findViewById(R.id.option_a2);
        option_b2=findViewById(R.id.option_b2);
        option_c2=findViewById(R.id.option_c2);
        option_d2=findViewById(R.id.option_d2);
        total_point_tv=findViewById(R.id.point2);
        group2=findViewById(R.id.group2);
        submit2=findViewById(R.id.submit2);

    }
}










