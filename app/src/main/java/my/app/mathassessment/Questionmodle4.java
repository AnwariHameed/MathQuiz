package my.app.mathassessment;

public class Questionmodle4 {
    private String tv;
    private String option_a;
    private String option_b;
    private String option_c;
    private String option_d;
    private String answer_correct;
    private boolean is_answer_already_given;

    public Questionmodle4(String tv, String option_a, String option_b, String option_c, String option_d, String answer_correct) {
        this.tv = tv;
        this.option_a = option_a;
        this.option_b = option_b;
        this.option_c = option_c;
        this.option_d = option_d;
        this.answer_correct = answer_correct;
        this.is_answer_already_given=false;
    }

    public String getTv() {
        return tv;
    }

    public void setTv(String tv) {
        this.tv = tv;
    }

    public String getOption_a() {
        return option_a;
    }

    public void setOption_a(String option_a) {
        this.option_a = option_a;
    }

    public String getOption_b() {
        return option_b;
    }

    public void setOption_b(String option_b) {
        this.option_b = option_b;
    }

    public String getOption_c() {
        return option_c;
    }

    public void setOption_c(String option_c) {
        this.option_c = option_c;
    }

    public String getOption_d() {
        return option_d;
    }

    public void setOption_d(String option_d) {
        this.option_d = option_d;
    }

    public String getAnswer_correct() {
        return answer_correct;
    }

    public void setAnswer_correct(String answer_correct) {
        this.answer_correct = answer_correct;
    }

    public boolean isIs_answer_already_given() {
        return is_answer_already_given;
    }

    public void setIs_answer_already_given(boolean is_answer_already_given) {
        this.is_answer_already_given = is_answer_already_given;
    }
    public boolean is_answer_correct(String select_item){
        return (answer_correct.equals(select_item));
    }
}
