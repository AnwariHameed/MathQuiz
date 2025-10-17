package my.app.mathassessment;

public class Questionbar {
    private String text_view;

    private String option_a;
    private String option_b;
    private String option_c;
    private String option_d;
    private String correct_option;
    private boolean is_score_alreaady_given;

    public Questionbar(String text_view, String option_a, String option_b, String option_c, String option_d, String correct_option) {
        this.text_view = text_view;
        this.option_a = option_a;
        this.option_b = option_b;
        this.option_c = option_c;
        this.option_d = option_d;
        this.correct_option = correct_option;
        this.is_score_alreaady_given = false;
    }

    public String getText_view() {
        return text_view;
    }

    public void setText_view(String text_view) {
        this.text_view = text_view;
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

    public String getCorrect_option() {
        return correct_option;
    }

    public void setCorrect_option(String correct_option) {
        this.correct_option = correct_option;
    }

    public boolean isIs_score_alreaady_given() {
        return is_score_alreaady_given;
    }

    public void setIs_score_alreaady_given(boolean is_score_alreaady_given) {
        this.is_score_alreaady_given = is_score_alreaady_given;
    }

    public boolean is_answer_correct(String select_item) {
        return (correct_option.equals(select_item));
    }
}