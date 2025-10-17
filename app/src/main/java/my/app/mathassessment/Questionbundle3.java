package my.app.mathassessment;

public class Questionbundle3 {
    private String text;
    private String option_a;
    private String option_b;
    private String option_c;
    private String option_d;
    private String correct_answer;
    private boolean is_scored_given;

    public Questionbundle3(String text, String option_a, String option_b, String option_c, String option_d, String correct_answer) {
        this.text = text;
        this.option_a = option_a;
        this.option_b = option_b;
        this.option_c = option_c;
        this.option_d = option_d;
        this.correct_answer = correct_answer;
        this.is_scored_given=false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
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

    public String getCorrect_answer() {
        return correct_answer;
    }

    public void setCorrect_answer(String correct_answer) {
        this.correct_answer = correct_answer;
    }

    public boolean isIs_scored_given() {
        return is_scored_given;
    }

    public void setIs_scored_given(boolean is_scored_given) {
        this.is_scored_given = is_scored_given;
    }
    public boolean is_answered_correct(String select_item){
        return (correct_answer.equals(select_item));
    }
}
