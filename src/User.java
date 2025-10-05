public class User {
    private int age;
    private String name;
    private boolean sex;
    private int weight;
    private int height;
    private boolean familyState;

    public User(int age, String name, boolean sex, int weight, int height, boolean familyState) {
        this.age = age;
        this.name = name;
        this.sex = sex;
        this.weight = weight;
        this.height = height;
        this.familyState = familyState;
    }

    void eat(String food) {
        System.out.printf("Кушаю %s \n", food);
        weight++;
    }

    void drinkAlko() {
        familyState = !familyState;
    }

    void introduce() {
        System.out.println(String.format(
                "Привет! Меня зовут %s, мне %d, мой пол %b, я женат %b, мой рост и вес - %d %d",
                name, age, sex, familyState, height, weight
        ));
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.err.println("эээ ты че то попутал");
            return;
        }

        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isSex() {
        return sex;
    }


    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public boolean isFamilyState() {
        return familyState;
    }

    public void setFamilyState(boolean familyState) {
        this.familyState = familyState;
    }
}
