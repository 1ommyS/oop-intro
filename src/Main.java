//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void changeFamilyState(User user) {
//        user.familyState = false;
    }

    enum Color {
        WHITE("ааа"),
        RED("аааа");

        public String rus;

        Color(String rus) {
            this.rus = rus;
        }
    }

    public static void main(String[] args) {
        User misha = new User(18, "Misha", true, 75, 180, true);

        misha.introduce();

//        misha.setAge(-100);
        System.out.println(misha.getAge());

        changeFamilyState(misha);

        misha.introduce();

        User alex = new User(25, "Саша", true, 55, 160, false);

        alex.introduce();
    }
}